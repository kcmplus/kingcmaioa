import dayjs from 'dayjs';
import {
  DEMAND_TYPE_OPTIONS,
  LOG_TYPE_LABELS,
  PO_SCENE_OPTIONS,
  PURCHASE_TYPE_OPTIONS,
  SOURCE_TYPE_OPTIONS,
  displayStatus,
  labelOf,
} from './options';

export type PurchasePrintPayload = {
  info?: Recordable;
  items?: Recordable[];
  stores?: Recordable[];
  pays?: Recordable[];
  attaches?: Recordable[];
  logs?: Recordable[];
};

export type PurchasePrintOptions = {
  /** 导出 PDF：打印窗口标题带「PDF」，内容一致 */
  pdf?: boolean;
};

const COMPANY_NAME = '高玥贸易有限公司';
const COMPANY_SUB = 'KCG SUPPLY CHAIN · 供应链采购中心';

function esc(val: any) {
  if (val == null || val === '') return '';
  return String(val)
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;')
    .replace(/"/g, '&quot;')
    .replace(/'/g, '&#39;');
}

function text(val: any, fallback = '—') {
  if (val == null || val === '') return fallback;
  return esc(val);
}

function amt(val: any) {
  const n = Number(val);
  if (!Number.isFinite(n)) return '¥0.00';
  return `¥${n.toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 })}`;
}

function qty(val: any) {
  const n = Number(val);
  if (!Number.isFinite(n)) return '0';
  return n.toLocaleString('zh-CN', { maximumFractionDigits: 4 });
}

function fmtDate(val: any, withTime = false) {
  if (val == null || val === '') return '—';
  const d = dayjs(val);
  if (!d.isValid()) return String(val);
  return d.format(withTime ? 'YYYY-MM-DD HH:mm' : 'YYYY-MM-DD');
}

/** 金额转人民币大写（打印合计用） */
function upperAmount(input: number) {
  const n = Math.round((Number(input) || 0) * 100) / 100;
  if (!Number.isFinite(n)) return '';
  if (n === 0) return '零元整';
  const negative = n < 0;
  const value = Math.abs(n);
  const digits = ['零', '壹', '贰', '叁', '肆', '伍', '陆', '柒', '捌', '玖'];
  const units = ['', '拾', '佰', '仟'];
  const groups = ['', '万', '亿', '兆'];

  const intPart = Math.floor(value);
  const decPart = Math.round((value - intPart) * 100);

  let intStr = '';
  if (intPart === 0) {
    intStr = '零';
  } else {
    const s = String(intPart);
    const chunks: string[] = [];
    for (let i = s.length; i > 0; i -= 4) chunks.unshift(s.slice(Math.max(0, i - 4), i));
    chunks.forEach((chunk, ci) => {
      let chunkStr = '';
      let zero = false;
      for (let i = 0; i < chunk.length; i += 1) {
        const d = Number(chunk[i]);
        const unit = units[chunk.length - 1 - i];
        if (d === 0) {
          zero = true;
        } else {
          if (zero && chunkStr) chunkStr += '零';
          zero = false;
          chunkStr += digits[d] + unit;
        }
      }
      if (chunkStr) intStr += chunkStr + groups[chunks.length - 1 - ci];
      else if (intStr) intStr += '零';
    });
    intStr = intStr.replace(/零+/g, '零').replace(/零$/, '');
  }

  const jiao = Math.floor(decPart / 10);
  const fen = decPart % 10;
  let decStr = '';
  if (jiao === 0 && fen === 0) decStr = '元整';
  else {
    decStr = '元';
    if (jiao > 0) decStr += `${digits[jiao]}角`;
    else if (fen > 0) decStr += '零';
    if (fen > 0) decStr += `${digits[fen]}分`;
  }
  return `${negative ? '负' : ''}${intStr}${decStr}`;
}

function statusTone(status?: string) {
  switch (status) {
    case 'done':
      return 'tone-done';
    case 'closed':
      return 'tone-closed';
    case 'draft':
      return 'tone-draft';
    case 'approving':
      return 'tone-approving';
    case 'toShip':
      return 'tone-toship';
    case 'shipping':
    case 'domesticArrived':
      return 'tone-transit';
    case 'toReceive':
    case 'partial':
      return 'tone-receive';
    default:
      return 'tone-default';
  }
}

function sectionTitle(no: string, title: string, extra = '') {
  return `<div class="sec-head"><span class="sec-no">${no}</span><span class="sec-title">${esc(title)}</span>${extra ? `<span class="sec-extra">${extra}</span>` : ''}</div>`;
}

function kv(label: string, value: string, cls = '') {
  return `<div class="kv ${cls}"><span class="kv-k">${esc(label)}</span><span class="kv-v">${value}</span></div>`;
}

function buildItemsTable(items: Recordable[]) {
  if (!items.length) {
    return `<div class="empty-line">暂无商品明细</div>`;
  }
  const rows = items
    .map((it, idx) => {
      const name = it.productName || '—';
      const sub = [it.productNameEn, it.specModel].filter(Boolean).join(' · ');
      return `<tr>
        <td class="c">${idx + 1}</td>
        <td class="mono">${text(it.skuCode)}</td>
        <td class="mono">${text(it.upcCode)}</td>
        <td><div class="p-name">${esc(name)}</div>${sub ? `<div class="p-sub">${esc(sub)}</div>` : ''}</td>
        <td class="c">${text(it.baseUnit)}</td>
        <td class="r strong">${qty(it.qty)}</td>
        <td class="r">${amt(it.unitPrice)}</td>
        <td class="c">${it.taxRate == null || it.taxRate === '' ? '—' : `${esc(it.taxRate)}%`}</td>
        <td class="r strong">${amt(it.lineAmount ?? Number(it.qty || 0) * Number(it.unitPrice || 0))}</td>
        <td class="c">${qty(it.receivedQty)}</td>
        <td>${text(it.targetWarehouse)}</td>
      </tr>`;
    })
    .join('');
  return `<table class="grid items">
    <colgroup>
      <col style="width: 30px" /><col style="width: 78px" /><col style="width: 84px" />
      <col /><col style="width: 36px" /><col style="width: 54px" /><col style="width: 68px" />
      <col style="width: 44px" /><col style="width: 78px" /><col style="width: 40px" /><col style="width: 82px" />
    </colgroup>
    <thead>
      <tr>
        <th class="c">#</th><th>SKU</th><th>UPC</th><th>商品名称 / 规格</th><th class="c">单位</th>
        <th class="r">数量</th><th class="r">单价</th><th class="c">税率</th><th class="r">金额</th>
        <th class="c">已收</th><th>目标仓</th>
      </tr>
    </thead>
    <tbody>${rows}</tbody>
  </table>`;
}

function buildStoresTable(stores: Recordable[]) {
  if (!stores.length) return '';
  const rows = stores
    .map(
      (s, idx) => `<tr>
        <td class="c">${idx + 1}</td>
        <td>${esc([s.customerName, s.storeName].filter(Boolean).join(' / ') || '—')}</td>
        <td class="c">${text(s.storeRegion)}</td>
        <td class="c">${esc(labelOf(DEMAND_TYPE_OPTIONS, s.demandType))}</td>
        <td class="mono">${text(s.relatedSoNo)}</td>
        <td class="r strong">${qty(s.demandQty)}</td>
        <td>${text(s.allocWarehouse)}</td>
        <td>${text(s.lineRemark)}</td>
      </tr>`,
    )
    .join('');
  return `<table class="grid stores">
    <colgroup>
      <col style="width: 30px" /><col style="width: 190px" /><col style="width: 62px" /><col style="width: 66px" />
      <col style="width: 110px" /><col style="width: 62px" /><col style="width: 100px" /><col />
    </colgroup>
    <thead>
      <tr><th class="c">#</th><th>客户 / 门店</th><th class="c">区域</th><th class="c">需求类型</th>
      <th>关联单号</th><th class="r">需求数量</th><th>计划分配仓</th><th>备注</th></tr>
    </thead>
    <tbody>${rows}</tbody>
  </table>`;
}

function buildPaysTable(pays: Recordable[]) {
  if (!pays.length) return '';
  const rows = pays
    .map(
      (p, idx) => `<tr>
        <td class="c">${idx + 1}</td>
        <td class="mono">${text(p.payNo)}</td>
        <td class="c">${fmtDate(p.payDate)}</td>
        <td class="c">${text(p.payType)}</td>
        <td class="r strong">${amt(p.payAmount)}</td>
        <td class="c">${text(p.currency || 'CNY')}</td>
        <td class="c">${text(p.payMethod)}</td>
        <td class="c">${p.payStatus === 'paid' ? '已付款' : text(p.payStatus)}</td>
        <td>${text(p.voucherFile, '—')}</td>
      </tr>`,
    )
    .join('');
  return `<table class="grid pays">
    <colgroup>
      <col style="width: 30px" /><col style="width: 120px" /><col style="width: 76px" /><col style="width: 70px" />
      <col style="width: 76px" /><col style="width: 50px" /><col style="width: 80px" /><col style="width: 64px" /><col />
    </colgroup>
    <thead>
      <tr><th class="c">#</th><th>付款单号</th><th class="c">付款日期</th><th class="c">类型</th>
      <th class="r">金额</th><th class="c">币种</th><th class="c">方式</th><th class="c">状态</th><th>凭证</th></tr>
    </thead>
    <tbody>${rows}</tbody>
  </table>`;
}

function buildLogsTable(logs: Recordable[]) {
  if (!logs.length) return '';
  const rows = logs
    .map(
      (l) => `<tr>
        <td class="c">${esc(LOG_TYPE_LABELS[l.logType] || l.logType || '—')}</td>
        <td class="c mono">${fmtDate(l.logDate, true)}</td>
        <td class="c">${text(l.logUser)}</td>
        <td>${text(l.logRemark, '')}</td>
      </tr>`,
    )
    .join('');
  return `<table class="grid logs">
    <colgroup><col style="width: 96px" /><col style="width: 118px" /><col style="width: 90px" /><col /></colgroup>
    <thead><tr><th class="c">节点</th><th class="c">时间</th><th class="c">处理人</th><th>说明</th></tr></thead>
    <tbody>${rows}</tbody>
  </table>`;
}

function buildAttachList(attaches: Recordable[]) {
  if (!attaches.length) return '<div class="empty-line">暂无附件</div>';
  return `<ul class="attach-list">${attaches
    .map(
      (a) => `<li><span class="a-name">${text(a.fileName)}</span>
        <span class="a-meta">${[a.fileType, a.uploader, fmtDate(a.uploadTime)].filter(Boolean).map((v) => esc(v)).join(' · ')}</span></li>`,
    )
    .join('')}</ul>`;
}

function feeRows(info: Recordable) {
  return [
    { label: '货款金额', value: info.goodsAmount ?? info.totalAmount },
    { label: '供应商折扣', value: info.supplierDiscount, neg: true },
    { label: '国内提货费', value: info.domesticPickupFee },
    { label: '国内运费', value: info.domesticShipFee },
    { label: '预估头程费', value: info.firstLegFee },
    { label: '保险报关费', value: info.insuranceFee },
    { label: '其他费用', value: info.otherFee },
  ];
}

function buildDocument(payload: PurchasePrintPayload, opts: PurchasePrintOptions = {}) {
  const info = payload.info || {};
  const items = payload.items || [];
  const stores = payload.stores || [];
  const pays = payload.pays || [];
  const attaches = payload.attaches || [];
  const logs = payload.logs || [];

  const status = displayStatus(info);
  const closed = String(info.poStatus || '') === 'closed';
  const printTime = dayjs().format('YYYY-MM-DD HH:mm');
  const pendingPay = Math.max(0, Number(info.totalAmount || 0) - Number(info.paidAmount || 0));
  const totalQty = info.totalQty ?? items.reduce((s, r) => s + Number(r.qty || 0), 0);
  const hasLogistics = Boolean(
    info.shipStatus ||
      info.currentNode ||
      info.shipDate ||
      info.carrier ||
      info.trackingNo ||
      info.domesticTrackingNo ||
      info.firstLegNo ||
      info.shipMethod ||
      info.pol ||
      info.pod ||
      info.etd ||
      info.eta ||
      info.blNo,
  );
  const hasReceive = Boolean(
    info.receiveStatus ||
      info.receivedQtyTotal ||
      info.expectQty ||
      info.diffQty ||
      info.qcStatus ||
      info.qcRemark,
  );

  const feeList = feeRows(info)
    .map(
      (f) => `<div class="fee-row"><span>${esc(f.label)}</span><span class="${f.neg ? 'neg' : ''}">${
        f.neg && Number(f.value || 0) > 0 ? '-' : ''
      }${amt(f.value || 0)}</span></div>`,
    )
    .join('');

  const storeSummary = {
    stores: stores.length,
    sos: new Set(stores.map((r) => r.relatedSoNo).filter(Boolean)).size,
    qty: stores.reduce((s, r) => s + Number(r.demandQty || 0), 0),
  };

  const sections: Array<{ title: string; extra?: string; html: string; keep?: boolean }> = [
    {
      title: '基础信息',
      extra: `<span>制单时间 ${fmtDate(info.creatorTime, true)}</span><span>打印时间 ${printTime}</span>`,
      keep: true,
      html: `<div class="kv-grid cols-4">
        ${kv('采购单号', text(info.poNo))}
        ${kv('采购日期', fmtDate(info.orderDate))}
        ${kv('采购场景', esc(labelOf(PO_SCENE_OPTIONS, info.poScene)))}
        ${kv('采购类型', esc(labelOf(PURCHASE_TYPE_OPTIONS, info.purchaseType)))}
        ${kv('来源单类型', esc(labelOf(SOURCE_TYPE_OPTIONS, info.sourceType)))}
        ${kv('来源单号', text(info.sourceNo))}
        ${kv('原采购单号', text(info.originPoNo))}
        ${kv('采购组织', text(info.poOrg))}
        ${kv('采购专员', text(info.buyerName))}
        ${kv('国内仓库', text(info.consolWarehouse || info.warehouse))}
        ${kv('预计到货', fmtDate(info.expectArriveDate))}
        ${kv('币种 / 账期', `${esc(info.currency || 'CNY')} / ${esc(info.payMethod || '—')}`)}
      </div>`,
    },
    {
      title: '供应商与收货',
      keep: true,
      html: `<div class="kv-grid cols-4">
        ${kv('供应商名称', text(info.supplierName), 'wide-2')}
        ${kv('供应商编码', text(info.supplierCode))}
        ${kv('合作状态', '<span class="ok">正常合作</span>')}
        ${kv('合同编号', text(info.contractNo))}
        ${kv('收货仓库', text(info.consolWarehouse || info.warehouse))}
        ${kv('商品摘要', text(info.productSummary), 'wide-2')}
        ${kv('客户门店摘要', text(info.customerStoreSummary))}
      </div>`,
    },
    {
      title: '商品明细',
      extra: `<span>共 ${items.length} 种 · 数量合计 ${qty(totalQty)}</span>`,
      html: `${buildItemsTable(items)}
        <div class="table-total">
          <span>明细合计</span>
          <span>数量 <b>${qty(totalQty)}</b></span>
          <span>金额 <b>${amt(info.goodsAmount ?? info.totalAmount)}</b></span>
        </div>`,
    },
    {
      title: '金额与付款',
      keep: true,
      html: `<div class="money-wrap">
        <div class="money-left">${feeList}</div>
        <div class="money-right">
          <div class="money-line total"><span>采购总额</span><b>${amt(info.totalAmount)}</b></div>
          <div class="money-line"><span>已付金额</span><span>${amt(info.paidAmount)}</span></div>
          <div class="money-line"><span>待付金额</span><span class="warn">${amt(pendingPay)}</span></div>
          <div class="money-line"><span>付款状态</span><span>${esc(
            info.payStatus === 'paid' ? '已付款' : Number(info.paidAmount || 0) > 0 ? '部分付款' : '未付款',
          )}</span></div>
          <div class="money-upper">人民币（大写）：<b>${upperAmount(info.totalAmount ?? 0)}</b></div>
        </div>
      </div>`,
    },
  ];

  if (pays.length) {
    sections.push({
      title: '付款记录',
      extra: `<span>共 ${pays.length} 笔</span>`,
      html: buildPaysTable(pays),
    });
  }

  if (stores.length) {
    sections.push({
      title: '门店需求分配',
      extra: `<span>门店 ${storeSummary.stores} 家 · 销售单 ${storeSummary.sos} 张 · 需求 ${qty(storeSummary.qty)}</span>`,
      html: buildStoresTable(stores),
    });
  }

  if (hasLogistics) {
    sections.push({
      title: '物流与发运',
      keep: true,
      html: `<div class="kv-grid cols-4">
        ${kv('发货状态', text(info.shipStatus))}
        ${kv('当前节点', text(info.currentNode))}
        ${kv('供应商发货日', fmtDate(info.shipDate))}
        ${kv('承运商', text(info.carrier))}
        ${kv('国内运单号', text(info.domesticTrackingNo || info.trackingNo))}
        ${kv('头程单号', text(info.firstLegNo))}
        ${kv('运输方式', text(info.shipMethod))}
        ${kv('起运 / 目的港', `${text(info.pol)} / ${text(info.pod)}`)}
        ${kv('ETD / ETA', `${fmtDate(info.etd)} / ${fmtDate(info.eta)}`)}
        ${kv('提单号', text(info.blNo))}
        ${kv('订舱号', text(info.bookingNo))}
        ${kv('预计入库', fmtDate(info.estInboundDate))}
      </div>`,
    });
  }

  if (hasReceive) {
    sections.push({
      title: '收货与质检',
      keep: true,
      html: `<div class="kv-grid cols-4">
        ${kv('收货状态', text(info.receiveStatus))}
        ${kv('收货仓库', text(info.consolWarehouse || info.warehouse))}
        ${kv('预计日期', fmtDate(info.estInboundDate || info.expectArriveDate))}
        ${kv('应收 / 已收 / 差异', `${qty(info.expectQty ?? info.totalQty)} / ${qty(info.receivedQtyTotal)} / ${qty(info.diffQty)}`)}
        ${kv('质检状态', text(info.qcStatus))}
        ${kv('质检说明', text(info.qcRemark), 'wide-3')}
      </div>`,
    });
  }

  if (logs.length) {
    sections.push({
      title: '审批流转',
      html: buildLogsTable(logs),
    });
  }

  sections.push({
    title: '附件清单',
    extra: `<span>共 ${attaches.length} 个</span>`,
    keep: true,
    html: buildAttachList(attaches),
  });
  sections.push({
    title: '备注',
    keep: true,
    html: `<div class="remark-box">${text(info.remark, '无')}</div>`,
  });

  const body = sections
    .map(
      (s, i) =>
        `<div class="sec${s.keep ? ' keep' : ''}">${sectionTitle(
          String(i + 1).padStart(2, '0'),
          s.title,
          s.extra || '',
        )}${s.html}</div>`,
    )
    .join('');

  return `<section class="doc${closed ? ' is-closed' : ''}">
    ${closed ? '<div class="watermark">已作废</div>' : ''}

    <header class="doc-head">
      <div class="brand">
        <div class="logo">KCG</div>
        <div class="brand-txt">
          <div class="co">${COMPANY_NAME}</div>
          <div class="co-sub">${COMPANY_SUB}</div>
        </div>
      </div>
      <div class="doc-id">
        <div class="doc-title">采购订单</div>
        <div class="doc-en">PURCHASE ORDER</div>
        <div class="doc-no">${text(info.poNo)}</div>
      </div>
      <div class="doc-stamp">
        <span class="stamp ${statusTone(info.poStatus)}">${esc(status.label)}</span>
        <div class="stamp-line">场景：${esc(labelOf(PO_SCENE_OPTIONS, info.poScene))}</div>
        <div class="stamp-line">类型：${esc(labelOf(PURCHASE_TYPE_OPTIONS, info.purchaseType))}</div>
      </div>
    </header>

    <div class="doc-rule"></div>

    ${body}

    <div class="sign-wrap">
      <div class="sign-box"><span class="sign-label">制单人</span><span class="sign-line"></span></div>
      <div class="sign-box"><span class="sign-label">审核人</span><span class="sign-line"></span></div>
      <div class="sign-box"><span class="sign-label">供应商确认（盖章）</span><span class="sign-line"></span></div>
    </div>

    <footer class="doc-foot">
      <span>本单据由 KCG 供应链采购中心系统生成，打印时间 ${printTime}</span>
      <span>${text(info.poNo)}</span>
    </footer>
  </section>`;
}

export function buildPurchaseOrderHtml(payloads: PurchasePrintPayload[], opts: PurchasePrintOptions = {}) {
  const docs = payloads.map((p) => buildDocument(p, opts)).join('');
  const first = payloads[0]?.info || {};
  const title = `${opts.pdf ? '采购单' : '采购单'}-${first.poNo || dayjs().format('YYYYMMDDHHmm')}`;
  return `<!DOCTYPE html>
<html lang="zh-CN">
<head>
<meta charset="utf-8" />
<title>${esc(title)}</title>
<style>
  @page { size: A4; margin: 11mm 10mm 10mm; }
  * { box-sizing: border-box; -webkit-print-color-adjust: exact; print-color-adjust: exact; }
  html, body { margin: 0; padding: 0; }
  body {
    font-family: 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', 'Noto Sans SC', Arial, sans-serif;
    color: #1f2937;
    font-size: 11px;
    line-height: 1.55;
    background: #fff;
  }
  .doc { position: relative; padding: 0 0 6px; break-inside: auto; }
  .doc + .doc { break-before: page; page-break-before: always; }

  /* 抬头 */
  .doc-head { display: flex; align-items: flex-start; justify-content: space-between; gap: 12px; }
  .brand { display: flex; align-items: center; gap: 10px; }
  .logo {
    width: 40px; height: 40px; border-radius: 10px; background: #4f46b8; color: #fff;
    display: flex; align-items: center; justify-content: center; font-weight: 800; font-size: 12px; letter-spacing: .5px;
  }
  .co { font-size: 15px; font-weight: 700; letter-spacing: .5px; color: #111827; }
  .co-sub { font-size: 9px; color: #6b7280; letter-spacing: 1px; margin-top: 2px; }
  .doc-id { text-align: center; flex: 1; }
  .doc-title { font-size: 21px; font-weight: 700; letter-spacing: 7px; color: #111827; }
  .doc-en { font-size: 8px; letter-spacing: 3px; color: #9ca3af; margin-top: 1px; }
  .doc-no { font-size: 10px; color: #4f46b8; font-weight: 600; margin-top: 3px; letter-spacing: .4px; }
  .doc-stamp { text-align: right; min-width: 118px; }
  .stamp {
    display: inline-block; padding: 2px 10px; border-radius: 3px; font-size: 10px; font-weight: 700;
    border: 1px solid #cbd5e1; color: #374151; background: #f3f4f6; margin-bottom: 5px;
  }
  .stamp.tone-done { color: #15803d; border-color: #86efac; background: #f0fdf4; }
  .stamp.tone-closed { color: #6b7280; border-color: #d1d5db; background: #f3f4f6; }
  .stamp.tone-draft { color: #6b7280; border-color: #d1d5db; background: #f9fafb; }
  .stamp.tone-approving { color: #b45309; border-color: #fcd34d; background: #fffbeb; }
  .stamp.tone-toship { color: #b45309; border-color: #fcd34d; background: #fffbeb; }
  .stamp.tone-transit { color: #1d4ed8; border-color: #93c5fd; background: #eff6ff; }
  .stamp.tone-receive { color: #b91c1c; border-color: #fca5a5; background: #fef2f2; }
  .stamp-line { font-size: 9px; color: #6b7280; line-height: 1.6; }

  .doc-rule { height: 2px; background: #4f46b8; margin: 9px 0 4px; border-radius: 1px; }

  /* 区块标题 */
  .sec-head { display: flex; align-items: baseline; gap: 7px; margin: 12px 0 6px; break-after: avoid; page-break-after: avoid; }
  .sec.keep { break-inside: avoid; page-break-inside: avoid; }
  .sec-no {
    font-size: 9px; font-weight: 700; color: #4f46b8; background: #eef0fb;
    border-radius: 3px; padding: 1px 5px; letter-spacing: .5px;
  }
  .sec-title { font-size: 11.5px; font-weight: 700; color: #111827; letter-spacing: .4px; }
  .sec-extra { margin-left: auto; font-size: 9px; color: #6b7280; display: flex; gap: 10px; }

  /* 键值区 */
  .kv-grid { display: grid; gap: 0; border: 1px solid #dbe0ea; border-radius: 4px; overflow: hidden; }
  .kv-grid.cols-4 { grid-template-columns: repeat(4, 1fr); }
  .kv { display: flex; border-bottom: 1px solid #eef1f6; border-right: 1px solid #eef1f6; min-height: 26px; break-inside: avoid; }
  .kv-k {
    width: 70px; flex: 0 0 70px; background: #f7f8fb; color: #6b7280; font-size: 10px;
    padding: 5px 6px; display: flex; align-items: center;
  }
  .kv-v { flex: 1; padding: 5px 7px; color: #111827; font-size: 10.5px; display: flex; align-items: center; word-break: break-all; }
  .kv.wide-2 { grid-column: span 2; }
  .kv.wide-2 .kv-k { width: 88px; flex-basis: 88px; }
  .kv.wide-3 { grid-column: span 3; }
  .ok { color: #15803d; }

  .sub-sec { font-size: 10px; font-weight: 700; color: #4b5563; margin: 9px 0 4px; }

  /* 表格 */
  table.grid { width: 100%; border-collapse: collapse; table-layout: fixed; border: 1px solid #dbe0ea; }
  table.grid th {
    background: #f2f3f9; color: #374151; font-size: 10px; font-weight: 700;
    padding: 5px 4px; border: 1px solid #e1e5ef; text-align: left; white-space: nowrap;
  }
  table.grid td {
    padding: 4.5px 4px; border: 1px solid #e8ecf3; font-size: 10px; color: #111827;
    vertical-align: top; word-break: break-all;
  }
  table.grid tbody tr:nth-child(even) td { background: #fcfcfe; }
  table.grid tr { break-inside: avoid; page-break-inside: avoid; }
  table.grid thead { display: table-header-group; }
  .c { text-align: center !important; }
  .r { text-align: right !important; }
  .strong { font-weight: 700; }
  .mono { font-family: 'SFMono-Regular', Consolas, 'Liberation Mono', monospace; letter-spacing: .2px; }
  .p-name { font-weight: 600; }
  .p-sub { color: #6b7280; font-size: 9px; margin-top: 1px; }
  .table-total {
    display: flex; justify-content: flex-end; gap: 18px; background: #f7f8fc;
    border: 1px solid #dbe0ea; border-top: 0; padding: 5px 10px; font-size: 10px; color: #374151;
  }
  .table-total b { color: #4f46b8; font-size: 10.5px; }

  /* 金额 */
  .money-wrap { display: flex; gap: 10px; align-items: stretch; }
  .money-left { flex: 1.15; border: 1px solid #dbe0ea; border-radius: 4px; padding: 4px 10px; }
  .fee-row { display: flex; justify-content: space-between; padding: 2.5px 0; font-size: 10px; color: #4b5563; border-bottom: 1px dashed #f0f2f7; }
  .fee-row:last-child { border-bottom: 0; }
  .fee-row .neg { color: #b91c1c; }
  .money-right { flex: 1; border: 1px solid #dbe0ea; border-radius: 4px; padding: 6px 10px; background: #fbfbfe; }
  .money-line { display: flex; justify-content: space-between; padding: 2.5px 0; font-size: 10px; color: #4b5563; }
  .money-line.total { border-bottom: 1px solid #e5e7eb; margin-bottom: 3px; padding-bottom: 5px; }
  .money-line.total b { color: #4f46b8; font-size: 15px; }
  .money-line .warn { color: #b45309; font-weight: 700; }
  .money-upper { margin-top: 5px; border-top: 1px dashed #e5e7eb; padding-top: 5px; font-size: 9.5px; color: #6b7280; }
  .money-upper b { color: #111827; }

  .attach-list { margin: 0; padding: 0 0 0 2px; list-style: none; border: 1px solid #dbe0ea; border-radius: 4px; }
  .attach-list li { display: flex; justify-content: space-between; gap: 10px; padding: 4px 8px; border-bottom: 1px dashed #eef1f6; font-size: 9.5px; }
  .attach-list li:last-child { border-bottom: 0; }
  .a-name { color: #111827; }
  .a-meta { color: #6b7280; }

  .remark-box {
    border: 1px solid #dbe0ea; border-radius: 4px; background: #fcfcfe;
    padding: 7px 10px; font-size: 10px; color: #374151; line-height: 1.7; min-height: 34px;
    white-space: pre-wrap; word-break: break-all;
  }
  .empty-line { border: 1px dashed #dbe0ea; border-radius: 4px; padding: 8px; text-align: center; color: #9ca3af; font-size: 9.5px; }

  /* 签章 */
  .sign-wrap { display: flex; gap: 12px; margin-top: 14px; break-inside: avoid; }
  .sign-box { flex: 1; border: 1px solid #dbe0ea; border-radius: 4px; padding: 7px 10px 22px; }
  .sign-label { font-size: 9.5px; color: #6b7280; }
  .sign-line { display: block; margin-top: 14px; border-bottom: 1px solid #d1d5db; }

  .doc-foot {
    display: flex; justify-content: space-between; gap: 12px; margin-top: 10px; padding-top: 5px;
    border-top: 1px solid #e5e7eb; color: #9ca3af; font-size: 8.5px;
  }

  /* 作废水印 */
  .watermark {
    position: fixed; inset: 0; display: flex; align-items: center; justify-content: center;
    font-size: 96px; font-weight: 800; color: rgba(185, 28, 28, 0.10);
    letter-spacing: 18px; transform: rotate(-24deg); pointer-events: none; z-index: 0;
  }

  @media print {
    body { background: #fff; }
    .doc { page-break-inside: auto; }
    table.grid tr, .kv, .kv-grid, .sec.keep, .money-wrap, .attach-list, .remark-box, .sign-wrap {
      break-inside: avoid; page-break-inside: avoid;
    }
  }
</style>
</head>
<body>
${docs}
</body>
</html>`;
}

function printHtml(html: string) {
  const iframe = document.createElement('iframe');
  iframe.setAttribute('aria-hidden', 'true');
  iframe.style.cssText =
    'position:fixed;right:0;bottom:0;width:0;height:0;border:0;visibility:hidden;';
  document.body.appendChild(iframe);
  const win = iframe.contentWindow;
  const doc = win?.document;
  if (!win || !doc) {
    iframe.remove();
    return;
  }
  doc.open();
  doc.write(html);
  doc.close();
  const run = () => {
    try {
      win.focus();
      win.print();
    } finally {
      setTimeout(() => iframe.remove(), 1200);
    }
  };
  // 等字体与布局就绪再唤起打印，避免首屏空白
  setTimeout(run, 350);
}

/** 打印单张采购单（导出 PDF 走同一版式，打印窗口选择「另存为 PDF」即可） */
export function printPurchaseOrder(payload: PurchasePrintPayload, opts: PurchasePrintOptions = {}) {
  printHtml(buildPurchaseOrderHtml([payload], opts));
}

/** 批量打印：每张采购单独立分页 */
export function printPurchaseOrders(payloads: PurchasePrintPayload[], opts: PurchasePrintOptions = {}) {
  if (!payloads.length) return;
  printHtml(buildPurchaseOrderHtml(payloads, opts));
}

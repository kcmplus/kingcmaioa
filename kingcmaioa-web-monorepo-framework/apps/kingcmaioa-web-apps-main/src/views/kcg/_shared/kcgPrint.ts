/**
 * KCG 供应链单据打印
 * 使用隐藏 iframe 打印，不跳转页面、不依赖打印设计器。
 * 抬头 Logo 取自 /kcg/golden-treasure-logo.png（高玥貿易横幅终版）。
 * 销售发票 Invoice 与 Credit Memo 共用 BusinessDoc 版式；Rep = 门店销售员（订单 ordererName）。
 */

type Dict = Record<string, any>;

export type PrintOpts = { pdf?: boolean };

const GT = {
  cn: '高玥貿易（紐約）有限公司',
  en: 'GOLDEN TREASURE NY, INC.',
  address: '2067 86TH STREET BROOKLYN, NY, 11214',
  tel: 'TEL: +1 718-737-6985',
  remit: 'GOLDEN TREASURE NY, INC.',
  remitAddr: '2067 86TH STREET BROOKLYN, NY, 11214, USA',
};

function logoUrl(): string {
  if (typeof window === 'undefined') return '/kcg/golden-treasure-logo.png';
  return `${window.location.origin}/kcg/golden-treasure-logo.png`;
}

function logoBanner(maxWidth = '100%'): string {
  return `<img class="gt-logo" src="${logoUrl()}" alt="${esc(GT.en)}" style="max-width:${maxWidth};height:auto;display:block;" />`;
}

function esc(v: any): string {
  if (v === null || v === undefined || v === '') return '—';
  return String(v).replaceAll('&', '&amp;').replaceAll('<', '&lt;').replaceAll('>', '&gt;').replaceAll('"', '&quot;');
}

function money(v: any): string {
  const n = Number(v || 0);
  return n.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

function qty(v: any): string {
  const n = Number(v || 0);
  return Number.isInteger(n) ? String(n) : n.toFixed(2);
}

function fmtDate(v: any): string {
  if (!v) return '—';
  const d = new Date(v);
  if (Number.isNaN(d.getTime())) return esc(String(v).slice(0, 10));
  return d.toISOString().slice(0, 10);
}

function shortDate(v: any): string {
  if (!v) return '—';
  const d = new Date(v);
  if (Number.isNaN(d.getTime())) return esc(String(v).slice(0, 10));
  return `${d.getMonth() + 1}/${d.getDate()}/${d.getFullYear()}`;
}

function usd(v: number): string {
  const n = Number(v || 0);
  return `${n < 0 ? '-$' : '$'}${Math.abs(n).toFixed(2)}`;
}

function rateText(v: number): string {
  const n = Number(v || 0);
  const s = n.toFixed(3);
  return s.endsWith('0') ? n.toFixed(2) : s;
}

function addr(parts: any[]): string {
  return parts.filter((x) => x !== null && x !== undefined && String(x).trim() !== '').join(', ');
}

function blank(v: any): string {
  if (v === null || v === undefined || String(v).trim() === '') return '';
  return esc(v);
}

function openHtmlPrint(title: string, body: string, css: string, page = 'letter') {
  const iframe = document.createElement('iframe');
  iframe.style.position = 'fixed';
  iframe.style.right = '0';
  iframe.style.bottom = '0';
  iframe.style.width = '0';
  iframe.style.height = '0';
  iframe.style.border = '0';
  iframe.setAttribute('aria-hidden', 'true');
  document.body.append(iframe);
  const doc = iframe.contentWindow?.document;
  if (!doc) {
    iframe.remove();
    return;
  }
  doc.open();
  doc.write(`<!doctype html><html><head><meta charset="utf-8"><title>${esc(title)}</title><style>
    @page { size: ${page}; margin: 0.4in; }
    * { box-sizing: border-box; }
    html, body { margin: 0; padding: 0; }
    body { color: #000; font-family: 'Microsoft YaHei', 'Segoe UI', Arial, sans-serif; font-size: 12px; }
    img.gt-logo { -webkit-print-color-adjust: exact; print-color-adjust: exact; }
    ${css}
  </style></head><body>${body}</body></html>`);
  doc.close();
  const win = iframe.contentWindow;
  const done = () => {
    try {
      win?.focus();
      win?.print();
    } finally {
      setTimeout(() => {
        if (iframe.parentNode) iframe.remove();
      }, 60_000);
    }
  };
  // 等 logo 图片加载后再打印，避免空白抬头
  const imgs = [...doc.images];
  if (!imgs.length) {
    setTimeout(done, 160);
    return;
  }
  let left = imgs.length;
  const tick = () => {
    left -= 1;
    if (left <= 0) setTimeout(done, 80);
  };
  imgs.forEach((img) => {
    if (img.complete) tick();
    else {
      img.addEventListener('load', tick);
      img.addEventListener('error', tick);
    }
  });
  setTimeout(done, 2500);
}

function printCss(): string {
  return `
    .doc { padding: 0 2mm; }
    .doc-head {
      display: flex;
      justify-content: space-between;
      align-items: flex-start;
      gap: 16px;
      padding-bottom: 10px;
      border-bottom: 2px solid #111827;
    }
    .seller-name { font-size: 16px; font-weight: 800; letter-spacing: 0.3px; }
    .seller-meta { margin-top: 3px; color: #4b5563; font-size: 11px; }
    .doc-title-wrap { text-align: right; }
    .doc-title { font-size: 22px; font-weight: 800; letter-spacing: 2px; }
    .doc-copy { margin-top: 4px; font-size: 11px; color: #6b7280; }
    .doc-copy b { color: #111827; }
    .info {
      display: grid;
      grid-template-columns: repeat(2, minmax(0, 1fr));
      gap: 4px 24px;
      margin: 12px 0;
      padding: 10px 12px;
      border: 1px solid #d1d5db;
      border-radius: 4px;
    }
    .info-row { display: flex; gap: 8px; min-width: 0; }
    .info-row .k { flex: 0 0 74px; color: #6b7280; }
    .info-row .v { font-weight: 600; word-break: break-word; }
    .info-row.span2 { grid-column: 1 / -1; }
    table { width: 100%; border-collapse: collapse; }
    th, td { border: 1px solid #9ca3af; padding: 6px 7px; vertical-align: top; }
    th { background: #f3f4f6; font-weight: 700; font-size: 11px; }
    td.num, th.num { text-align: right; }
    .empty { height: 16px; }
    .total-row td { font-weight: 800; background: #f9fafb; }
    .sign {
      display: flex;
      justify-content: space-between;
      gap: 24px;
      margin-top: 26px;
    }
    .sign-item { flex: 1; }
    .sign-line { margin-top: 26px; padding-top: 4px; border-top: 1px solid #111827; color: #374151; }
    .note { margin-top: 12px; font-size: 11px; color: #4b5563; }
    .note b { color: #111827; }
  `;
}

function docHeader(title: string, copyLabel?: string): string {
  return `
    <div class="doc-head">
      <div style="max-width:62%">${logoBanner('3.6in')}</div>
      <div class="doc-title-wrap">
        <div class="doc-title">${esc(title)}</div>
        ${copyLabel ? `<div class="doc-copy">${copyLabel}</div>` : ''}
      </div>
    </div>
  `;
}

function infoRow(k: string, v: any, span2 = false): string {
  return `<div class="info-row${span2 ? ' span2' : ''}"><div class="k">${esc(k)}</div><div class="v">${esc(v)}</div></div>`;
}

function openPrint(title: string, body: string) {
  openHtmlPrint(title, body, printCss(), 'A4');
}

/** 仓库拣货单：一式两份，一份仓库留档、一份随货作为送货签收联 */
export function printPickList(data: { company?: Dict; lines: Dict[]; out: Dict; store?: Dict }) {
  const out = data?.out || {};
  const lines = data?.lines || [];
  const store = data?.store || {};
  const shipTo = out.shipAddress || addr([store.address, store.city, store.state]);
  const copies = [
    { label: '<b>第1联</b> 仓库留档', footerNote: '本联由仓库留存，用于拣货、复核与归档。' },
    { label: '<b>第2联</b> 随货送签（代送货单）', footerNote: '本联随货同行，客户签收后作为送货凭证交回。' },
  ];
  const body = copies
    .map((c) => {
      const rows = lines.length
        ? lines
            .map(
              (l, i) => `
                <tr>
                  <td class="num">${i + 1}</td>
                  <td>${esc(l.skuCode)}</td>
                  <td>${esc(l.productName)}</td>
                  <td>${esc(l.baseUnit)}</td>
                  <td class="num">${qty(l.orderQty)}</td>
                  <td></td>
                  <td>${esc(l.batchNo)}</td>
                  <td></td>
                </tr>`,
            )
            .join('')
        : '<tr><td colspan="8" class="empty"></td></tr>';
      return `
        <div class="copy doc" style="${copies.indexOf(c) > 0 ? 'page-break-before:always' : ''}">
          ${docHeader('仓库拣货单', c.label)}
          <div class="info">
            ${infoRow('拣货单号', out.outNo)}
            ${infoRow('门店订单', out.soNo)}
            ${infoRow('客户/门店', `${out.companyName || ''} / ${out.storeName || ''}`)}
            ${infoRow('送货地址', shipTo, true)}
          </div>
          <table>
            <thead>
              <tr>
                <th style="width:32px" class="num">#</th>
                <th style="width:110px">SKU</th>
                <th>商品</th>
                <th style="width:52px">单位</th>
                <th style="width:64px" class="num">订量</th>
                <th style="width:64px" class="num">实拣</th>
                <th style="width:100px">批次</th>
                <th style="width:80px">备注</th>
              </tr>
            </thead>
            <tbody>${rows}</tbody>
          </table>
          <div class="note">${c.footerNote}</div>
          <div class="sign">
            <div class="sign-item"><div class="sign-line">拣货人</div></div>
            <div class="sign-item"><div class="sign-line">复核人</div></div>
            <div class="sign-item"><div class="sign-line">签收人</div></div>
          </div>
        </div>`;
    })
    .join('');
  openPrint('仓库拣货单', body);
}

/* ===================== Credit Memo（旧版式 + 新 Logo） ===================== */

interface BusinessDocLine {
  item: string;
  description: string;
  qty: number;
  rate: number;
  amount: number;
}

interface BusinessDocFooter {
  label: string;
  value: number;
}

interface BusinessDocModel {
  title: string;
  noLabel: string;
  no: string;
  date: string;
  customer: string[];
  rep: string;
  accountNo: string;
  project: string;
  lines: BusinessDocLine[];
  footer: BusinessDocFooter[];
}

function businessDocCss(): string {
  return `
    .memo { width: 100%; max-width: 7.1in; margin: 0 auto; font-family: 'Microsoft YaHei', Arial, sans-serif; color: #000; font-size: 12px; }
    .memo table { border-collapse: collapse; }
    .memo-top { width: 100%; }
    .memo-top > tbody > tr > td { vertical-align: top; padding: 0; }
    .memo-title { text-align: center; font-family: 'Segoe UI', Arial, sans-serif; font-size: 22px; font-weight: 800; line-height: 1.1; }
    .memo-meta { margin: 5px auto 0; width: 2.2in; }
    .memo-meta td { border: 1px solid #000; padding: 2px 4px; text-align: center; font-size: 11px; height: 20px; }
    .memo-mid { width: 100%; margin-top: 10px; }
    .memo-mid > tbody > tr > td { vertical-align: top; padding: 0; }
    .memo-customer-label { display: inline-block; border: 1px solid #000; border-bottom: none; padding: 1px 8px; font-size: 11px; background: #fff; }
    .memo-customer { width: 3.55in; min-height: 1.05in; border: 1px solid #000; padding: 5px 7px; line-height: 1.55; font-size: 12px; }
    .memo-customer .name { font-weight: 700; }
    .memo-rep { width: 2.75in; margin-left: auto; }
    .memo-rep td { border: 1px solid #000; padding: 2px 4px; text-align: center; font-size: 11px; height: 20px; }
    .memo-items { width: 100%; margin-top: 12px; table-layout: fixed; }
    .memo-items th, .memo-items td { border: 1px solid #000; padding: 4px 5px; font-size: 12px; vertical-align: top; }
    .memo-items th { text-align: center; font-weight: 700; height: 22px; }
    .memo-items td.num { text-align: right; white-space: nowrap; font-family: 'Times New Roman', 'Microsoft YaHei', serif; }
    .memo-foot td { border: 1px solid #000; padding: 3px 6px; }
    .memo-foot .label { text-align: right; font-weight: 700; }
    .memo-foot .value { text-align: right; font-family: 'Times New Roman', serif; white-space: nowrap; }
    .memo-sign { display: flex; justify-content: flex-end; gap: 0.5in; margin-top: 0.45in; font-size: 11px; }
    .memo-sign .line { width: 1.7in; padding-top: 2px; border-top: 1px solid #000; text-align: center; }
  `;
}

function renderBusinessDoc(model: BusinessDocModel): string {
  const rows = model.lines.length
    ? model.lines
        .map(
          (l) => `
            <tr>
              <td>${esc(l.item)}</td>
              <td>${esc(l.description)}</td>
              <td class="num">${l.qty}</td>
              <td class="num">${rateText(l.rate)}</td>
              <td class="num">${usd(l.amount)}</td>
            </tr>`,
        )
        .join('')
    : '<tr><td colspan="5" style="height: 1.6in"></td></tr>';
  const foot = model.footer.map((f) => `<tr><td colspan="4" class="label">${esc(f.label)}</td><td class="value">${usd(f.value)}</td></tr>`).join('');
  return `
    <div class="memo">
      <table class="memo-top">
        <tbody>
          <tr>
            <td style="width: 58%">${logoBanner('3.9in')}</td>
            <td style="width: 42%">
              <div class="memo-title">${esc(model.title)}</div>
              <table class="memo-meta">
                <tbody>
                  <tr><td>Date</td><td>${esc(model.noLabel)}</td></tr>
                  <tr><td>${esc(model.date)}</td><td>${esc(model.no)}</td></tr>
                </tbody>
              </table>
            </td>
          </tr>
        </tbody>
      </table>
      <table class="memo-mid">
        <tbody>
          <tr>
            <td style="width: 58%">
              <div class="memo-customer-label">Customer</div>
              <div class="memo-customer">
                ${model.customer
                  .filter((x) => String(x || '').trim())
                  .map((x, i) => `<div class="${i === 0 ? 'name' : ''}">${esc(x)}</div>`)
                  .join('')}
              </div>
            </td>
            <td style="width: 42%">
              <table class="memo-rep">
                <tbody>
                  <tr><td>Rep</td><td>Account #</td><td>Project</td></tr>
                  <tr><td>${esc(model.rep)}</td><td>${esc(model.accountNo)}</td><td>${esc(model.project)}</td></tr>
                </tbody>
              </table>
            </td>
          </tr>
        </tbody>
      </table>
      <table class="memo-items">
        <colgroup>
          <col style="width: 17%" /><col style="width: 43%" /><col style="width: 12%" /><col style="width: 12%" /><col style="width: 16%" />
        </colgroup>
        <thead><tr><th>Item</th><th>Description</th><th>Qty</th><th>Rate</th><th>Amount</th></tr></thead>
        <tbody>${rows}</tbody>
        <tfoot class="memo-foot">${foot}</tfoot>
      </table>
      <div class="memo-sign">
        <div class="line">Prepared By</div>
        <div class="line">Approved By</div>
      </div>
    </div>
  `;
}

function openBusinessPrint(title: string, model: BusinessDocModel) {
  openHtmlPrint(title, `<div class="memo-wrap">${renderBusinessDoc(model)}</div>`, businessDocCss(), 'letter');
}

function downloadWord(title: string, model: BusinessDocModel) {
  const html = `<!DOCTYPE html>
<html xmlns:o="urn:schemas-microsoft-com:office:office" xmlns:w="urn:schemas-microsoft-com:office:word" xmlns="http://www.w3.org/TR/REC-html40">
<head>
<meta charset="utf-8" />
<title>${esc(title)}</title>
<!--[if gte mso 9]><xml><w:WordDocument><w:View>Print</w:View><w:Zoom>100</w:Zoom></w:WordDocument></xml><![endif]-->
<style>
  @page WordSection1 { size: 8.5in 11.0in; margin: 0.4in 0.4in 0.4in 0.4in; }
  div.WordSection1 { page: WordSection1; }
  ${businessDocCss()}
</style>
</head>
<body><div class="WordSection1">${renderBusinessDoc(model)}</div></body>
</html>`;
  const blob = new Blob(['\uFEFF', html], { type: 'application/msword;charset=utf-8' });
  const url = URL.createObjectURL(blob);
  const a = document.createElement('a');
  const safeNo = String(model.no || title).replaceAll(/[\\/:*?"<>|]/g, '-');
  a.href = url;
  a.download = `${safeNo}.doc`;
  document.body.append(a);
  a.click();
  a.remove();
  setTimeout(() => URL.revokeObjectURL(url), 10_000);
}

function buildCreditMemoModel(data: { cm?: Dict; company?: Dict; lines?: Dict[]; store?: Dict }): BusinessDocModel {
  const cm = data.cm || {};
  const company = data.company || {};
  const store = data.store || {};
  const lines = data.lines || [];
  const customer = [
    store.storeName || cm.storeName || company.companyName || cm.companyName,
    addr([store.address, store.city, store.state]) || company.billAddress,
    store.storePhone ? `Tel:${store.storePhone}` : company.contactPhone ? `Tel:${company.contactPhone}` : '',
  ];
  let total = 0;
  const docLines = lines.map((l) => {
    const qtyVal = -Math.abs(Number(l.creditQty || 0));
    const amountVal = -Math.abs(Number(l.amount || 0));
    total += amountVal;
    return {
      item: l.skuCode || l.productId || '—',
      description: l.productName || '—',
      qty: qtyVal,
      rate: Number(l.unitPrice || 0),
      amount: amountVal,
    };
  });
  return {
    title: 'Credit Memo',
    noLabel: 'Credit No.',
    no: cm.cmNo || '—',
    date: shortDate(cm.confirmTime || cm.creatorTime),
    customer,
    rep: 'DH',
    accountNo: company.accountNo || '',
    project: '',
    lines: docLines,
    footer: [
      { label: 'Total', value: total },
      { label: 'Invoices', value: 0 },
      { label: 'Balance Credit', value: total },
    ],
  };
}

export function printCreditMemo(data: { cm?: Dict; company?: Dict; lines?: Dict[]; store?: Dict }) {
  openBusinessPrint('Credit Memo', buildCreditMemoModel(data));
}

export function exportCreditMemoWord(data: { cm?: Dict; company?: Dict; lines?: Dict[]; store?: Dict }) {
  downloadWord('Credit Memo', buildCreditMemoModel(data));
}

/* ===================== KCG-04 Packing List / 送货单 ===================== */

function packingCss(): string {
  return `
    .pl { width: 100%; max-width: 10.5in; margin: 0 auto; font-size: 11px; }
    .pl-title { text-align: center; font-size: 22px; font-weight: 800; letter-spacing: 6px; margin: 6px 0 0; }
    .pl-sub { text-align: center; font-size: 13px; font-weight: 700; margin-bottom: 8px; }
    .pl-meta { width: 100%; margin-bottom: 6px; }
    .pl-meta td { padding: 2px 4px; vertical-align: top; }
    .pl-meta .r { text-align: right; white-space: nowrap; }
    .pl table.grid { width: 100%; border-collapse: collapse; table-layout: fixed; }
    .pl table.grid th, .pl table.grid td { border: 1px solid #000; padding: 3px 4px; vertical-align: middle; }
    .pl table.grid th { text-align: center; font-weight: 700; background: #f5f5f5; font-size: 10px; }
    .pl .num { text-align: right; }
    .pl .c { text-align: center; }
    .pl .sec { margin-top: 10px; font-weight: 800; border-bottom: 1px solid #000; padding-bottom: 2px; }
    .pl .terms { margin-top: 8px; font-size: 9px; line-height: 1.45; color: #222; }
    .pl .sign-box td { height: 42px; }
  `;
}

function renderPackingList(data: { company?: Dict; delivery?: Dict; lines?: Dict[]; store?: Dict }): string {
  const d = data.delivery || {};
  const company = data.company || {};
  const store = data.store || {};
  const lines = data.lines || [];
  const consignee = d.storeName || store.storeName || d.companyName || company.companyName || '';
  const address = d.shipAddress || addr([store.address, store.city, store.state]) || company.shipAddress || '';
  const tel = store.storePhone || company.contactPhone || '';
  const email = store.email || company.email || '';
  const contact = store.contactName || company.contactName || d.signerName || '';
  let totalCtn = 0;
  let totalQty = 0;
  const rows = (lines.length ? lines : [{}]).map((l, i) => {
    const ctn = Number(l.boxCount || 0);
    const q = Number(l.shipQty || 0);
    totalCtn += ctn;
    totalQty += q;
    return `
      <tr>
        <td class="c">${lines.length ? i + 1 : ''}</td>
        <td>${blank(l.productName)}</td>
        <td>${blank(l.skuCode)}</td>
        <td class="num">${lines.length ? qty(ctn) : ''}</td>
        <td class="num">${lines.length ? qty(q) : ''}</td>
        <td>${blank(l.batchNo)}</td>
        <td>${blank(l.expiryDate)}</td>
        <td></td>
        <td></td>
      </tr>`;
  }).join('');
  // 保底空行
  const pad = Math.max(0, 8 - Math.max(lines.length, 1));
  const pads = Array.from({ length: pad })
    .map(
      () =>
        `<tr><td class="c">&nbsp;</td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td></tr>`,
    )
    .join('');
  return `
    <div class="pl">
      ${logoBanner('100%')}
      <div class="pl-title">送  貨  單</div>
      <div class="pl-sub">DELIVERY NOTE / PACKING LIST</div>
      <table class="pl-meta">
        <tr>
          <td style="width:58%">收貨方名稱 Consignee Name：<b>${esc(consignee)}</b></td>
          <td class="r">採購訂單號 PO Number：<b>${esc(d.soNo || '')}</b></td>
        </tr>
        <tr>
          <td>收貨地址 Delivery Address：${esc(address)}</td>
          <td class="r">送貨日期 Delivery Date：<b>${esc(shortDate(d.shipDate || d.creatorTime))}</b></td>
        </tr>
        <tr>
          <td>聯繫人 Contact：${esc(contact)}　　聯繫電話 Tel：${esc(tel)}</td>
          <td class="r">郵箱 Email：${esc(email)}</td>
        </tr>
        <tr>
          <td colspan="2">送貨單號 Delivery No.：<b>${esc(d.deliveryNo || '')}</b>　　來源倉：${esc(d.warehouseName || '')}</td>
        </tr>
      </table>
      <div class="sec">商品明細 Goods Details</div>
      <table class="grid">
        <colgroup>
          <col style="width:4%" /><col style="width:22%" /><col style="width:12%" /><col style="width:7%" />
          <col style="width:9%" /><col style="width:14%" /><col style="width:11%" /><col style="width:10%" /><col style="width:11%" />
        </colgroup>
        <thead>
          <tr>
            <th>序號<br/>No.</th>
            <th>品名<br/>Product</th>
            <th>商品編碼<br/>SKU</th>
            <th>箱數<br/>CTN</th>
            <th>總數量<br/>Total Qty</th>
            <th>批號/生產日期<br/>Lot / Prod. Date</th>
            <th>保質期<br/>Best Before</th>
            <th>有效期<br/>Validity</th>
            <th>備註<br/>Remarks</th>
          </tr>
        </thead>
        <tbody>
          ${rows}${pads}
          <tr>
            <td colspan="3" style="font-weight:700">合計 Total</td>
            <td class="num">${qty(totalCtn || d.boxCount || 0)}</td>
            <td class="num">${qty(totalQty || d.totalQty || 0)}</td>
            <td colspan="4"></td>
          </tr>
        </tbody>
      </table>
      <div class="sec">退貨登記明細 Return Order Details</div>
      <table class="grid">
        <thead>
          <tr>
            <th style="width:14%">退貨序號 RMA No.</th>
            <th style="width:8%">箱數 CTN</th>
            <th style="width:18%">異常狀態 Status</th>
            <th style="width:12%">1、破損 Damaged</th>
            <th style="width:12%">2、短缺 Shortage</th>
            <th style="width:16%">3、有效期問題 Validity</th>
            <th style="width:10%">4、其他 Other</th>
            <th>備註 Remarks</th>
          </tr>
        </thead>
        <tbody>
          <tr><td style="height:28px"></td><td></td><td></td><td class="c">□</td><td class="c">□</td><td class="c">□</td><td class="c">□</td><td></td></tr>
          <tr><td style="height:28px"></td><td></td><td></td><td class="c">□</td><td class="c">□</td><td class="c">□</td><td class="c">□</td><td></td></tr>
        </tbody>
      </table>
      <div class="sec">交付與簽收 Delivery & Signature</div>
      <table class="grid sign-box">
        <tr>
          <th style="width:20%">發貨日期 Ship Date</th>
          <td style="width:13%">${blank(shortDate(d.shipDate))}</td>
          <th style="width:20%">收貨日期 Receive Date</th>
          <td style="width:13%">${blank(shortDate(d.signTime))}</td>
          <th style="width:18%">簽收確認 Received</th>
          <td>${blank(d.signerName)}</td>
        </tr>
        <tr>
          <td colspan="3" style="height:56px;vertical-align:bottom">發貨人 Shipper：簽字/蓋章 Signature & Stamp<br/><br/>日期 Date：____________</td>
          <td colspan="3" style="vertical-align:bottom">承運人 Carrier：簽字/蓋章 Signature & Stamp<br/><br/>日期 Date：____________</td>
        </tr>
      </table>
      <div class="sec">備註與條款 Notes & Terms</div>
      <div class="terms">
        1、清點驗收：收貨方應在簽收時核對品名、數量與包裝，如有破損、短缺或差異，可在上述商品明細表更正，簽名確認無誤。
        Inventory check: The consignee shall check product name, quantity and packaging upon signing. Any damage/shortage may be corrected on this sheet.<br/>
        2、單據效力：本送貨單隨貨交付，作為對賬與收貨核驗憑據；如與採購訂單不符，以雙方書面確認為准。
        This delivery note is delivered with the goods and serves as evidence for reconciliation and receipt verification.
      </div>
    </div>
  `;
}

/** 送货单（KCG-04 Packing List）打印 */
export function printDelivery(data: { company?: Dict; delivery: Dict; invoice?: Dict; lines: Dict[]; store?: Dict }, opts: PrintOpts = {}) {
  const title = opts.pdf ? `PackingList-${data.delivery?.deliveryNo || ''} PDF` : `送货单 ${data.delivery?.deliveryNo || ''}`;
  openHtmlPrint(title, renderPackingList(data), packingCss(), 'letter landscape');
}

/** 送货单：导出 PDF（打印对话框选「另存为 PDF」） */
export function exportDeliveryPdf(data: { company?: Dict; delivery: Dict; invoice?: Dict; lines: Dict[]; store?: Dict }) {
  printDelivery(data, { pdf: true });
}

/** 兼容旧入口：导出 Word 改为导出 PDF 版式 */
export function exportDeliveryWord(data: { company?: Dict; delivery: Dict; invoice?: Dict; lines: Dict[]; store?: Dict }) {
  exportDeliveryPdf(data);
}

/* ===================== KCG-02 Return Order / 退货单 ===================== */

function returnCss(): string {
  return `
    .ro { width: 100%; max-width: 7.2in; margin: 0 auto; font-size: 12px; }
    .ro-head { width: 100%; margin-bottom: 8px; }
    .ro-head td { vertical-align: top; }
    .ro-title { text-align: center; font-size: 20px; font-weight: 800; letter-spacing: 2px; }
    .ro-meta { margin: 6px auto 0; width: 2.4in; }
    .ro-meta td { border: 1px solid #000; padding: 3px 5px; text-align: center; font-size: 11px; }
    .ro-bill { margin-top: 8px; }
    .ro-bill .lab { display: inline-block; border: 1px solid #000; border-bottom: none; padding: 1px 8px; font-size: 11px; }
    .ro-bill .box { border: 1px solid #000; min-height: 0.95in; padding: 6px 8px; line-height: 1.5; }
    .ro-acct { margin: 8px 0 4px; text-align: right; }
    .ro table.items { width: 100%; border-collapse: collapse; table-layout: fixed; }
    .ro table.items th, .ro table.items td { border: 1px solid #000; padding: 4px 5px; }
    .ro table.items th { text-align: center; background: #f5f5f5; }
    .ro .num { text-align: right; font-family: 'Times New Roman', serif; }
    .ro .foot td { border: 1px solid #000; padding: 4px 6px; font-weight: 700; }
  `;
}

function renderReturnOrder(data: { company?: Dict; lines?: Dict[]; rtn?: Dict; store?: Dict }): string {
  const rtn = data.rtn || {};
  const company = data.company || {};
  const store = data.store || {};
  const lines = data.lines || [];
  const billTo = [
    rtn.companyName || company.companyName,
    rtn.storeName || store.storeName,
    addr([store.address, store.city, store.state]) || company.billAddress || '',
  ].filter((x) => String(x || '').trim());
  let total = 0;
  const bodyRows = (lines.length ? lines : Array.from({ length: 8 }).map(() => ({}))).map((l) => {
    const amount = Number(l.amount || Number(l.returnQty || 0) * Number(l.unitPrice || 0) || 0);
    if (lines.length) total += amount;
    return `
      <tr>
        <td>${blank(l.skuCode)}</td>
        <td class="num">${l.returnQty != null ? qty(l.returnQty) : ''}</td>
        <td>${blank(l.productName)}</td>
        <td class="num">${l.unitPrice != null ? rateText(Number(l.unitPrice || 0)) : ''}</td>
        <td class="num">${l.returnQty != null || l.amount != null ? usd(amount) : ''}</td>
      </tr>`;
  });
  const pad = Math.max(0, 12 - bodyRows.length);
  for (let i = 0; i < pad; i += 1) {
    bodyRows.push('<tr><td style="height:18px"></td><td></td><td></td><td></td><td></td></tr>');
  }
  const invoiceAmt = Number(rtn.invoiceAmount || 0);
  const net = total || Number(rtn.totalAmount || 0);
  return `
    <div class="ro">
      <table class="ro-head">
        <tr>
          <td style="width:58%">${logoBanner('3.9in')}</td>
          <td style="width:42%">
            <div class="ro-title">退貨單<br/>Return Order</div>
            <table class="ro-meta">
              <tr><td>日期 Date</td><td>退貨單號 RMA No</td></tr>
              <tr><td>${esc(shortDate(rtn.creatorTime || rtn.inspectTime))}</td><td>${esc(rtn.rtnNo || '')}</td></tr>
            </table>
          </td>
        </tr>
      </table>
      <div class="ro-bill">
        <div class="lab">帳單地址 BILL TO</div>
        <div class="box">${billTo.map((x) => `<div>${esc(x)}</div>`).join('')}</div>
      </div>
      <div class="ro-acct">客戶編號 Account #：<b>${esc(company.accountNo || '')}</b>
       　　 原訂單：${esc(rtn.soNo || '')}　發票：${esc(rtn.invoiceNo || '')}</div>
      <table class="items">
        <colgroup>
          <col style="width:16%" /><col style="width:10%" /><col style="width:42%" /><col style="width:14%" /><col style="width:18%" />
        </colgroup>
        <thead>
          <tr>
            <th>編號 Item</th>
            <th>數量 Qty</th>
            <th>貨品描述 Description</th>
            <th>單價 Rate</th>
            <th>金額 Amount</th>
          </tr>
        </thead>
        <tbody>${bodyRows.join('')}</tbody>
        <tfoot class="foot">
          <tr><td colspan="4" style="text-align:right">合計 Total</td><td class="num">${usd(net)}</td></tr>
          <tr><td colspan="4" style="text-align:right">發票金額 Invoices</td><td class="num">${usd(invoiceAmt)}</td></tr>
          <tr><td colspan="4" style="text-align:right">抵扣餘額 Net Balance</td><td class="num">${usd(net)}</td></tr>
        </tfoot>
      </table>
      <div style="margin-top:10px;font-size:11px;color:#333">原因 Reason：${esc(rtn.reason || '')}<br/>備註 Remark：${esc(rtn.remark || '')}</div>
    </div>
  `;
}

/** 退货单（KCG-02 Return Order）打印 */
export function printReturn(data: { company?: Dict; lines: Dict[]; rtn: Dict; store?: Dict }, opts: PrintOpts = {}) {
  const title = opts.pdf ? `ReturnOrder-${data.rtn?.rtnNo || ''} PDF` : `退货单 ${data.rtn?.rtnNo || ''}`;
  openHtmlPrint(title, renderReturnOrder(data), returnCss(), 'letter');
}

export function exportReturnPdf(data: { company?: Dict; lines: Dict[]; rtn: Dict; store?: Dict }) {
  printReturn(data, { pdf: true });
}

/* ===================== KCG-03 Statement / 结算单 ===================== */

function statementCss(): string {
  return `
    .st { width: 100%; max-width: 7.2in; margin: 0 auto; font-size: 12px; }
    .st-head { width: 100%; }
    .st-head td { vertical-align: top; }
    .st-title { text-align: center; font-size: 20px; font-weight: 800; letter-spacing: 3px; }
    .st-meta { margin-top: 8px; width: 100%; }
    .st-meta td { border: 1px solid #000; padding: 4px 6px; }
    .st-sec { margin-top: 12px; font-weight: 800; }
    .st-box { border: 1px solid #000; min-height: 0.9in; padding: 6px 8px; line-height: 1.5; margin-top: 2px; }
    .st-due { margin-top: 10px; text-align: right; }
    .st-due .lab { font-weight: 800; margin-right: 12px; }
    .st-due .val { display: inline-block; min-width: 1.6in; border: 1px solid #000; padding: 4px 8px; text-align: right; font-weight: 800; }
    .st table.lines { width: 100%; border-collapse: collapse; margin-top: 8px; table-layout: fixed; }
    .st table.lines th, .st table.lines td { border: 1px solid #000; padding: 4px 5px; }
    .st table.lines th { background: #f5f5f5; text-align: center; }
    .st .num { text-align: right; font-family: 'Times New Roman', serif; }
    .st table.aging { width: 100%; border-collapse: collapse; margin-top: 12px; }
    .st table.aging th, .st table.aging td { border: 1px solid #000; padding: 5px 4px; text-align: center; font-size: 10px; }
    .st .hint { margin-top: 8px; font-size: 10px; color: #333; line-height: 1.45; }
  `;
}

function calcAging(lines: Dict[], statementDate: any, closingBalance: number) {
  const buckets = { current: 0, d1: 0, d31: 0, d61: 0, over90: 0 };
  const base = statementDate ? new Date(statementDate) : new Date();
  const baseTime = Number.isNaN(base.getTime()) ? Date.now() : base.getTime();
  let invoiceSum = 0;
  for (const l of lines) {
    if (l.docType !== 'invoice') continue;
    const amt = Number(l.debitAmount || 0);
    invoiceSum += amt;
    const d = l.lineDate ? new Date(l.lineDate) : null;
    const days = d && !Number.isNaN(d.getTime()) ? Math.floor((baseTime - d.getTime()) / 86_400_000) : 0;
    if (days <= 30) buckets.current += amt;
    else if (days <= 60) buckets.d1 += amt;
    else if (days <= 90) buckets.d31 += amt;
    else if (days <= 120) buckets.d61 += amt;
    else buckets.over90 += amt;
  }
  const due = Number(closingBalance || 0);
  // 若无发票明细，整笔放入 CURRENT
  if (invoiceSum <= 0) {
    buckets.current = due;
    return buckets;
  }
  // 按发票账龄比例分摊期末余额（贷项/收款已反映在 closingBalance）
  const scale = due / invoiceSum;
  buckets.current = Number((buckets.current * scale).toFixed(2));
  buckets.d1 = Number((buckets.d1 * scale).toFixed(2));
  buckets.d31 = Number((buckets.d31 * scale).toFixed(2));
  buckets.d61 = Number((buckets.d61 * scale).toFixed(2));
  buckets.over90 = Number((due - buckets.current - buckets.d1 - buckets.d31 - buckets.d61).toFixed(2));
  return buckets;
}

function renderStatement(data: { statement?: Dict; lines?: Dict[]; company?: Dict }): string {
  const st = data.statement || {};
  const company = data.company || {};
  const lines = data.lines || [];
  const amountDue = Number(st.closingBalance ?? st.invoiceAmount ?? 0);
  const aging = calcAging(lines, st.statementDate, amountDue);
  const docTypeMap: Record<string, string> = {
    invoice: 'Invoice',
    credit_memo: 'Credit Memo',
    payment: 'Payment',
  };
  const txRows = (lines.length ? lines : Array.from({ length: 8 }).map(() => ({}))).map((l) => {
    const debit = Number(l.debitAmount || 0);
    const credit = Number(l.creditAmount || 0);
    const amount = debit - credit;
    const label = l.docNo ? `${docTypeMap[l.docType] || l.docType || ''} ${l.docNo}` : '';
    return `
      <tr>
        <td>${l.lineDate ? esc(shortDate(l.lineDate)) : ''}</td>
        <td>${blank(label)}</td>
        <td class="num">${l.docNo != null ? usd(amount) : ''}</td>
        <td class="num">${l.balance != null ? usd(Number(l.balance || 0)) : ''}</td>
      </tr>`;
  });
  const pad = Math.max(0, 10 - txRows.length);
  for (let i = 0; i < pad; i += 1) {
    txRows.push('<tr><td style="height:18px"></td><td></td><td></td><td></td></tr>');
  }
  const billTo = [st.companyName || company.companyName, company.billAddress || '', company.contactPhone ? `Tel: ${company.contactPhone}` : '']
    .filter((x) => String(x || '').trim())
    .map((x) => `<div>${esc(x)}</div>`)
    .join('');
  return `
    <div class="st">
      <table class="st-head">
        <tr>
          <td style="width:62%">${logoBanner('4.2in')}</td>
          <td style="width:38%">
            <div class="st-title">結算單 STATEMENT</div>
            <table class="st-meta">
              <tr><td style="width:48%">帳單日期<br/>Statement Date</td><td><b>${esc(shortDate(st.statementDate || st.creatorTime))}</b></td></tr>
              <tr><td>帳號 Account #</td><td><b>${esc(company.accountNo || st.companyId || '')}</b></td></tr>
              <tr><td>結算單號</td><td><b>${esc(st.statementNo || '')}</b></td></tr>
              <tr><td>帳期</td><td><b>${esc(st.billPeriod || '')}</b></td></tr>
            </table>
          </td>
        </tr>
      </table>
      <div style="display:flex;gap:16px;margin-top:10px">
        <div style="flex:1">
          <div class="st-sec">客戶帳單 Bill To</div>
          <div class="st-box">${billTo || '&nbsp;'}</div>
        </div>
        <div style="flex:1">
          <div class="st-sec">匯款給 Remit Payment To</div>
          <div class="st-box">
            <div><b>${esc(GT.remit)}</b></div>
            <div>${esc(GT.remitAddr)}</div>
            <div>${esc(GT.tel)}</div>
          </div>
        </div>
      </div>
      <div class="hint">為確保順利入賬，請將本對帳單副本隨付款一併寄回至：To ensure proper credit, please return a copy of this statement with your payment to the remit address above.</div>
      <div class="st-due"><span class="lab">交易總額 Amount Due</span><span class="val">${usd(amountDue)}</span></div>
      <table class="lines">
        <colgroup>
          <col style="width:16%" /><col style="width:44%" /><col style="width:20%" /><col style="width:20%" />
        </colgroup>
        <thead>
          <tr>
            <th>日期 Date</th>
            <th>交易 Transaction</th>
            <th>金額 Amount</th>
            <th>餘額 Balance</th>
          </tr>
        </thead>
        <tbody>${txRows.join('')}</tbody>
      </table>
      <table class="aging">
        <thead>
          <tr>
            <th>未到期金額 CURRENT</th>
            <th>1-30天逾期<br/>1-30 DAYS PAST DUE</th>
            <th>31-60逾期<br/>31-60 DAYS PAST DUE</th>
            <th>61-90逾期<br/>61-90 DAYS PAST DUE</th>
            <th>超過90天逾期<br/>OVER 90 DAYS PAST DUE</th>
            <th>交易總額<br/>Amount Due</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td>${usd(aging.current)}</td>
            <td>${usd(aging.d1)}</td>
            <td>${usd(aging.d31)}</td>
            <td>${usd(aging.d61)}</td>
            <td>${usd(aging.over90)}</td>
            <td><b>${usd(amountDue)}</b></td>
          </tr>
        </tbody>
      </table>
    </div>
  `;
}

/** 结算单（KCG-03 Statement）打印 */
export function printStatement(data: { statement: Dict; lines?: Dict[]; company?: Dict }, opts: PrintOpts = {}) {
  const title = opts.pdf ? `Statement-${data.statement?.statementNo || ''} PDF` : `结算单 ${data.statement?.statementNo || ''}`;
  openHtmlPrint(title, renderStatement(data), statementCss(), 'letter');
}

export function exportStatementPdf(data: { statement: Dict; lines?: Dict[]; company?: Dict }) {
  printStatement(data, { pdf: true });
}

/* ===================== 销售发票（KCG-01 Invoice，与 Credit Memo 同版式） ===================== */

function buildInvoiceModel(data: {
  company?: Dict;
  invoice: Dict;
  lines: Dict[];
  store?: Dict;
  so?: Dict;
  salesRep?: string;
}): BusinessDocModel {
  const inv = data?.invoice || {};
  const lines = data?.lines || [];
  const company = data?.company || {};
  const store = data?.store || {};
  const so = data?.so || {};
  const billAddr = company.billAddress || company.shipAddress || addr([store.address, store.city, store.state]);
  const shipAddr = inv.shipAddress || addr([store.address, store.city, store.state]);
  const customer = [
    company.companyName || inv.companyName || store.storeName || inv.storeName,
    billAddr,
    store.storeName && store.storeName !== (company.companyName || inv.companyName)
      ? `Ship To: ${store.storeName}${shipAddr ? ` / ${shipAddr}` : ''}`
      : shipAddr && shipAddr !== billAddr
        ? `Ship To: ${shipAddr}`
        : '',
    store.storePhone ? `Tel:${store.storePhone}` : company.contactPhone ? `Tel:${company.contactPhone}` : '',
  ];
  let total = 0;
  const docLines = lines.map((l) => {
    const qtyVal = Number(l.qty || 0);
    const rate = Number(l.unitPrice || 0);
    const amountVal = Number(l.amount != null ? l.amount : qtyVal * rate);
    total += amountVal;
    const unit = l.baseUnit ? ` (${l.baseUnit})` : '';
    return {
      item: l.skuCode || l.productId || '—',
      description: `${l.productName || '—'}${unit}`,
      qty: qtyVal,
      rate,
      amount: amountVal,
    };
  });
  if (!docLines.length && Number(inv.totalAmount || 0)) {
    total = Number(inv.totalAmount || 0);
  } else if (!total && Number(inv.totalAmount || 0)) {
    total = Number(inv.totalAmount || 0);
  }
  const paidStatuses = new Set(['cleared', 'paid', 'settled', 'closed']);
  const paid = paidStatuses.has(String(inv.paymentStatus || '').toLowerCase()) ? total : 0;
  const balance = Number((total - paid).toFixed(2));
  // Rep = 门店销售员（订单下单人 ordererName）
  const rep =
    data.salesRep ||
    so.ordererName ||
    inv.ordererName ||
    inv.salesRep ||
    store.salesName ||
    '';
  return {
    title: 'Invoice',
    noLabel: 'Invoice No.',
    no: inv.invoiceNo || '—',
    date: shortDate(inv.invoiceDate || inv.creatorTime),
    customer,
    rep,
    accountNo: company.accountNo || store.accountNo || '',
    project: inv.soNo || so.soNo || '',
    lines: docLines,
    footer: [
      { label: 'Total', value: total },
      { label: 'Payments/Credits', value: paid },
      { label: 'Balance Due', value: balance },
    ],
  };
}

/** 销售发票打印（浏览器打印 / 另存为 PDF） */
export function printInvoice(
  data: { company?: Dict; invoice: Dict; lines: Dict[]; store?: Dict; so?: Dict; salesRep?: string },
  opts: PrintOpts = {},
) {
  const model = buildInvoiceModel(data);
  const title = opts.pdf ? `Invoice-${model.no} PDF` : `销售发票 ${model.no}`;
  openBusinessPrint(title, model);
}

export function exportInvoicePdf(data: {
  company?: Dict;
  invoice: Dict;
  lines: Dict[];
  store?: Dict;
  so?: Dict;
  salesRep?: string;
}) {
  printInvoice(data, { pdf: true });
}

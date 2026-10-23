/**
 * KCG 供应链单据打印
 * 使用隐藏 iframe 打印，不跳转页面、不依赖打印设计器。
 * 销售方抬头如需调整，只需修改 SELLER 常量。
 */

type Dict = Record<string, any>;

const SELLER = {
  name: 'KCG Supply Chain',
  address: '',
  phone: '',
  email: '',
};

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

function fmtTime(v?: any): string {
  const d = v ? new Date(v) : new Date();
  if (Number.isNaN(d.getTime())) return '—';
  return d.toLocaleString('zh-CN', { hour12: false });
}

function printCss(): string {
  return `
    @page { size: A4; margin: 10mm; }
    * { box-sizing: border-box; }
    html, body { margin: 0; padding: 0; }
    body {
      font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Arial, 'Microsoft YaHei', sans-serif;
      color: #111827;
      font-size: 12px;
      line-height: 1.5;
    }
    .copy + .copy { page-break-before: always; }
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
    .stamp { margin-top: 22px; text-align: right; color: #6b7280; font-size: 11px; }
  `;
}

function openPrint(title: string, body: string) {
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
  doc.write(`<!doctype html><html><head><meta charset="utf-8"><title>${esc(title)}</title><style>${printCss()}</style></head><body>${body}</body></html>`);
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
  if (doc.readyState === 'complete') {
    setTimeout(done, 120);
  } else {
    iframe.addEventListener('load', () => setTimeout(done, 120));
  }
}

function docHeader(title: string, copyLabel?: string): string {
  return `
    <div class="doc-head">
      <div>
        <div class="seller-name">${esc(SELLER.name)}</div>
        <div class="seller-meta">
          ${SELLER.address ? `<div>${esc(SELLER.address)}</div>` : ''}
          ${SELLER.phone || SELLER.email ? `<div>${esc([SELLER.phone, SELLER.email].filter(Boolean).join(' · '))}</div>` : ''}
        </div>
      </div>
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

function addr(parts: any[]): string {
  return parts.filter((x) => x !== null && x !== undefined && String(x).trim() !== '').join(', ');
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
        <div class="copy doc">
          ${docHeader('仓库拣货单', c.label)}
          <div class="info">
            ${infoRow('拣货单号', out.outNo)}
            ${infoRow('门店订单', out.soNo)}
            ${infoRow('出库仓', out.warehouseName || out.warehouseCode)}
            ${infoRow('门店', out.storeName)}
            ${infoRow('Ship To', shipTo, true)}
            ${infoRow('打印时间', fmtTime())}
          </div>
          <table>
            <thead>
              <tr>
                <th style="width:32px" class="num">#</th>
                <th style="width:110px">SKU</th>
                <th>商品</th>
                <th style="width:52px">单位</th>
                <th style="width:64px" class="num">订购数量</th>
                <th style="width:64px" class="num">实拣数量</th>
                <th style="width:96px">批次</th>
                <th style="width:96px">备注</th>
              </tr>
            </thead>
            <tbody>${rows}</tbody>
          </table>
          <div class="note">${c.footerNote}</div>
          <div class="sign">
            <div class="sign-item"><div class="sign-line">拣货人</div></div>
            <div class="sign-item"><div class="sign-line">复核人</div></div>
            <div class="sign-item"><div class="sign-line">送货人</div></div>
            <div class="sign-item"><div class="sign-line">客户签收 / 日期</div></div>
          </div>
        </div>
      `;
    })
    .join('');
  openPrint('仓库拣货单', body);
}

/* ============================================================
 * 英文单据模版：送货单 / Credit Memo
 * 布局对齐客户提供的 Word 模版（固定抬头 + Date/No + Customer + Rep + Item 表）
 * ============================================================ */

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

const MEMO_HEADER = {
  en: "Lin's Waka Int'l Corp",
  cn: '林氏國際貿易有限公司',
  address: '229 Robbins Lane Syosset NY 11791',
  tel: 'Tel:516-261-9521 Fax:516-261-9522',
};

function usd(v: number): string {
  const n = Number(v || 0);
  return `${n < 0 ? '-$' : '$'}${Math.abs(n).toFixed(2)}`;
}

function rateText(v: number): string {
  const n = Number(v || 0);
  const s = n.toFixed(3);
  return s.endsWith('0') ? n.toFixed(2) : s;
}

function shortDate(v: any): string {
  if (!v) return '—';
  const d = new Date(v);
  if (Number.isNaN(d.getTime())) return esc(String(v).slice(0, 10));
  return `${d.getMonth() + 1}/${d.getDate()}/${d.getFullYear()}`;
}

function businessDocCss(): string {
  return `
    .memo { width: 100%; max-width: 7.1in; margin: 0 auto; font-family: 'Comic Sans MS', 'Microsoft YaHei', Arial, sans-serif; color: #000; font-size: 12px; }
    .memo table { border-collapse: collapse; }
    .memo-top { width: 100%; }
    .memo-top > tbody > tr > td { vertical-align: top; padding: 0; }
    .logo-box { border: 2px solid #000; padding: 5px 10px; width: 3.95in; }
    .logo-en { font-family: 'Segoe Script', 'Brush Script MT', 'Comic Sans MS', cursive; font-size: 18px; line-height: 1.15; }
    .logo-cn { margin-top: 1px; font-family: 'PMingLiU', 'MingLiU', 'SimSun', serif; font-size: 15px; font-weight: 700; letter-spacing: 1px; }
    .logo-line { margin-top: 2px; font-family: 'Comic Sans MS', 'Microsoft YaHei', Arial, sans-serif; font-size: 11px; }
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
    .memo-items td.item { font-family: 'Comic Sans MS', 'Microsoft YaHei', Arial, sans-serif; }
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
              <td class="item">${esc(l.item)}</td>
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
            <td style="width: 58%">
              <div class="logo-box">
                <div class="logo-en">${esc(MEMO_HEADER.en)}</div>
                <div class="logo-cn">${esc(MEMO_HEADER.cn)}</div>
                <div class="logo-line">${esc(MEMO_HEADER.address)}</div>
                <div class="logo-line">${esc(MEMO_HEADER.tel)}</div>
              </div>
            </td>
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
          <col style="width: 17%" />
          <col style="width: 43%" />
          <col style="width: 12%" />
          <col style="width: 12%" />
          <col style="width: 16%" />
        </colgroup>
        <thead>
          <tr><th>Item</th><th>Description</th><th>Qty</th><th>Rate</th><th>Amount</th></tr>
        </thead>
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
  const body = `<div class="memo-wrap">${renderBusinessDoc(model)}</div>`;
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
    @page { size: letter; margin: 0.4in; }
    html, body { margin: 0; padding: 0; }
    body { padding: 0; }
    ${businessDocCss()}
  </style></head><body>${body}</body></html>`);
  doc.close();
  const win = iframe.contentWindow;
  const done = () => {
    try {
      win?.focus();
      win?.print();
    } finally {
      setTimeout(() => iframe.remove(), 60_000);
    }
  };
  if (doc.readyState === 'complete') {
    setTimeout(done, 120);
  } else {
    iframe.addEventListener('load', () => setTimeout(done, 120));
  }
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
    accountNo: company.accountNo || 'TL030',
    project: '',
    lines: docLines,
    footer: [
      { label: 'Total', value: total },
      { label: 'Invoices', value: 0 },
      { label: 'Balance Credit', value: total },
    ],
  };
}

function buildDeliveryModel(data: { company?: Dict; delivery?: Dict; lines?: Dict[]; store?: Dict }): BusinessDocModel {
  const d = data.delivery || {};
  const company = data.company || {};
  const store = data.store || {};
  const lines = data.lines || [];
  const customer = [
    d.storeName || store.storeName || d.companyName || company.companyName,
    d.shipAddress || addr([store.address, store.city, store.state]) || company.billAddress,
    store.storePhone ? `Tel:${store.storePhone}` : company.contactPhone ? `Tel:${company.contactPhone}` : '',
  ];
  let total = 0;
  const docLines = lines.map((l) => {
    const qtyVal = Number(l.shipQty || 0);
    const rateVal = Number(l.unitPrice || 0);
    const amountVal = qtyVal * rateVal;
    total += amountVal;
    return {
      item: l.skuCode || l.productId || '—',
      description: l.productName || '—',
      qty: qtyVal,
      rate: rateVal,
      amount: amountVal,
    };
  });
  return {
    title: 'Delivery Note',
    noLabel: 'Delivery No.',
    no: d.deliveryNo || '—',
    date: shortDate(d.shipDate || d.creatorTime),
    customer,
    rep: 'DH',
    accountNo: company.accountNo || 'TL030',
    project: '',
    lines: docLines,
    footer: [{ label: 'Total', value: total }],
  };
}

/** Credit Memo：按客户 Word 模版打印 */
export function printCreditMemo(data: { cm?: Dict; company?: Dict; lines?: Dict[]; store?: Dict }) {
  const model = buildCreditMemoModel(data);
  openBusinessPrint(model.title, model);
}

/** Credit Memo：按客户 Word 模版导出 Word（.doc，可用 Word 打开后另存为 .docx） */
export function exportCreditMemoWord(data: { cm?: Dict; company?: Dict; lines?: Dict[]; store?: Dict }) {
  const model = buildCreditMemoModel(data);
  downloadWord(model.title, model);
}

/** 送货单：按客户 Word 模版打印 */
export function printDelivery(data: { company?: Dict; delivery: Dict; invoice?: Dict; lines: Dict[]; store?: Dict }) {
  const model = buildDeliveryModel(data);
  openBusinessPrint(model.title, model);
}

/** 送货单：导出 Word */
export function exportDeliveryWord(data: { company?: Dict; delivery: Dict; invoice?: Dict; lines: Dict[]; store?: Dict }) {
  const model = buildDeliveryModel(data);
  downloadWord(model.title, model);
}

/** 销售发票：客服/财务对账使用 */
export function printInvoice(data: { company?: Dict; invoice: Dict; lines: Dict[]; store?: Dict }) {
  const inv = data?.invoice || {};
  const lines = data?.lines || [];
  const company = data?.company || {};
  const store = data?.store || {};
  let total = 0;
  const rows = lines.length
    ? lines
        .map((l, i) => {
          const amount = Number(l.amount || Number(l.qty || 0) * Number(l.unitPrice || 0));
          total += amount;
          return `
            <tr>
              <td class="num">${i + 1}</td>
              <td>${esc(l.skuCode)}</td>
              <td>${esc(l.productName)}</td>
              <td class="num">${qty(l.qty)}</td>
              <td>${esc(l.baseUnit)}</td>
              <td class="num">USD ${money(l.unitPrice)}</td>
              <td class="num">USD ${money(amount)}</td>
            </tr>`;
        })
        .join('')
    : '<tr><td colspan="7" class="empty"></td></tr>';
  const billTo = company.billAddress || company.shipAddress || '';
  const shipTo = inv.shipAddress || addr([store.address, store.city, store.state]);
  const body = `
    <div class="doc">
      ${docHeader('销售发票', 'INVOICE')}
      <div class="info">
        ${infoRow('发票号', inv.invoiceNo)}
        ${infoRow('开票日期', fmtDate(inv.invoiceDate))}
        ${infoRow('到期日', fmtDate(inv.dueDate))}
        ${infoRow('订单号', inv.soNo)}
        ${infoRow('送货单号', inv.deliveryNo)}
        ${infoRow('账期', inv.paymentTerm)}
        ${infoRow('Bill To', company.companyName || inv.companyName, true)}
        ${infoRow('账单地址', billTo, true)}
        ${infoRow('EIN', company.ein)}
        ${infoRow('Ship To', shipTo, true)}
      </div>
      <table>
        <thead>
          <tr>
            <th style="width:32px" class="num">#</th>
            <th style="width:110px">SKU</th>
            <th>商品</th>
            <th style="width:64px" class="num">数量</th>
            <th style="width:52px">单位</th>
            <th style="width:86px" class="num">单价</th>
            <th style="width:96px" class="num">金额</th>
          </tr>
        </thead>
        <tbody>
          ${rows}
          <tr class="total-row">
            <td colspan="3">合计 Total</td>
            <td class="num">${qty(lines.reduce((s, l) => s + Number(l.qty || 0), 0))}</td>
            <td colspan="2"></td>
            <td class="num">USD ${money(total || inv.totalAmount)}</td>
          </tr>
        </tbody>
      </table>
      <div class="note">
        税备注：${esc(lines.find((l) => l.taxRemark)?.taxRemark || '按交易规则')}<br />
        付款方式：${esc(inv.tradeMethod)} / ${esc(inv.paymentTerm)}；请在到期日前完成付款。
      </div>
      <div class="sign">
        <div class="sign-item"><div class="sign-line">开票人</div></div>
        <div class="sign-item"><div class="sign-line">财务复核</div></div>
        <div class="sign-item"><div class="sign-line">客户签收</div></div>
      </div>
    </div>
  `;
  openPrint('销售发票', body);
}

/** 门店售后/退货单 */
export function printReturn(data: { company?: Dict; lines: Dict[]; rtn: Dict; store?: Dict }) {
  const rtn = data?.rtn || {};
  const lines = data?.lines || [];
  const dispositionMap: Record<string, string> = {
    pending: '待验收',
    sellable: '可售回库',
    damaged: '不可售·损耗',
  };
  let total = 0;
  const rows = lines.length
    ? lines
        .map((l, i) => {
          const amount = Number(l.amount || 0);
          total += amount;
          return `
            <tr>
              <td class="num">${i + 1}</td>
              <td>${esc(l.skuCode)}</td>
              <td>${esc(l.productName)}</td>
              <td class="num">${qty(l.shippedQty)}</td>
              <td class="num">${qty(l.returnQty)}</td>
              <td class="num">USD ${money(l.unitPrice)}</td>
              <td class="num">USD ${money(amount)}</td>
              <td>${esc(dispositionMap[l.disposition] || l.disposition)}</td>
            </tr>`;
        })
        .join('')
    : '<tr><td colspan="8" class="empty"></td></tr>';
  const body = `
    <div class="doc">
      ${docHeader('门店售后单', 'RETURN')}
      <div class="info">
        ${infoRow('售后单号', rtn.rtnNo)}
        ${infoRow('原订单号', rtn.soNo)}
        ${infoRow('送货单号', rtn.deliveryNo)}
        ${infoRow('发票号', rtn.invoiceNo)}
        ${infoRow('客户公司', rtn.companyName)}
        ${infoRow('门店', rtn.storeName)}
        ${infoRow('状态', rtn.status)}
        ${infoRow('Credit Memo', rtn.creditMemoNo)}
        ${infoRow('问题描述', rtn.reason, true)}
        ${infoRow('备注', rtn.remark, true)}
      </div>
      <table>
        <thead>
          <tr>
            <th style="width:32px" class="num">#</th>
            <th style="width:110px">SKU</th>
            <th>商品</th>
            <th style="width:64px" class="num">已发数量</th>
            <th style="width:64px" class="num">退货数量</th>
            <th style="width:78px" class="num">单价</th>
            <th style="width:88px" class="num">金额</th>
            <th style="width:88px">处置</th>
          </tr>
        </thead>
        <tbody>
          ${rows}
          <tr class="total-row">
            <td colspan="4">合计</td>
            <td class="num">${qty(lines.reduce((s, l) => s + Number(l.returnQty || 0), 0))}</td>
            <td colspan="2"></td>
            <td class="num">USD ${money(total || rtn.totalAmount)}</td>
          </tr>
        </tbody>
      </table>
      <div class="sign">
        <div class="sign-item"><div class="sign-line">申请人</div></div>
        <div class="sign-item"><div class="sign-line">仓库验收人</div></div>
        <div class="sign-item"><div class="sign-line">日期</div></div>
      </div>
    </div>
  `;
  openPrint('门店售后单', body);
}

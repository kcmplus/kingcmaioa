<script lang="ts" setup>
import { kcgUi } from '#/locales/kcg-ui';
import { computed, onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import dayjs from 'dayjs';

import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';

import {
  CarOutlined,
  CheckCircleOutlined,
  CheckOutlined,
  ClockCircleOutlined,
  DownOutlined,
  FileTextOutlined,
  InboxOutlined,
  PlusOutlined,
  PrinterOutlined,
  RollbackOutlined,
  SearchOutlined,
  ShoppingOutlined,
} from '@ant-design/icons-vue';

import { getCreditMemoDetail } from '#/api/kcg/finance';
import {
  auditSo,
  createReturn,
  getMyStores,
  getSalesStaff,
  getSoDetail,
  getSoKpi,
  getSoList,
  deleteSo,
  batchDeleteSo,
  updateSoOrderDate,
} from '#/api/kcg/storeSales';

import KcgListPager from '../../_shared/KcgListPager.vue';
import { exportDeliveryPdf, exportInvoicePdf, printDelivery, printInvoice, printPickList, printReturn } from '../../_shared/kcgPrint';
import CreditMemoDetail from '../../finance/creditMemo/CreditMemoDetail.vue';
import VxDatePicker from '../../productCenter/VxDatePicker.vue';
import { lb, storePhotoSrc, tradeMap } from '../helper/labels';

defineOptions({ name: 'KcgStoreOrder' });

const router = useRouter();
const route = useRoute();
const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const loading = ref(false);
const auditing = ref(false);
const stores = ref<Recordable[]>([]);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const detail = reactive<Recordable>({
  so: {},
  lines: [],
  lineViews: [],
  docs: { out: undefined, delivery: undefined, invoice: undefined, statement: undefined, returns: [] as Recordable[] },
});
const auditOpinion = ref('');
const [registerDetail, { openModal: openDetail, closeModal: closeDetail }] = useModal();
const [registerAfterSales, { openModal: openAfterSalesModal, closeModal: closeAfterSalesModal, setModalProps: setAfterSalesProps }] = useModal();
const [registerRelated, { openModal: openRelatedModal, closeModal: closeRelatedModal }] = useModal();
/** 详情内可编辑的下单日期 */
const detailOrderDate = ref('');
const savingOrderDate = ref(false);
const related = reactive<Recordable>({
  so: {},
  docs: { out: undefined, delivery: undefined, invoice: undefined, statement: undefined, returns: [] as Recordable[] },
  active: 'out',
});
const relatedLoading = ref(false);
const [registerCm, { openModal: openCmModal }] = useModal();
const cmDetail = reactive<Recordable>({ cm: {}, lines: [] });
const afterSales = reactive({
  reason: '包装破损',
  remark: '',
  photoFiles: [] as Recordable[],
  lines: [] as Recordable[],
});

const query = reactive({
  storeId: undefined as string | undefined,
  status: 'all' as string,
  keyword: '',
  /** 可选：按某负责人缩小门店列表；默认关闭=展示权限范围内全部关联门店 */
  filterByOwner: false,
  ownerId: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const staff = ref<Recordable[]>([]);

const kpi = reactive({ all: 0, pending_audit: 0, pending_ship: 0, shipped: 0, completed: 0 });

const kpiCards = computed(() => [
  { key: 'all', label: '全部订单', value: kpi.all, icon: FileTextOutlined, tone: 'purple' },
  { key: 'pending_audit', label: '待审核', value: kpi.pending_audit, icon: ClockCircleOutlined, tone: 'orange' },
  { key: 'pending_ship', label: '待发货', value: kpi.pending_ship, icon: ShoppingOutlined, tone: 'gold' },
  { key: 'shipped', label: '已发货', value: kpi.shipped, icon: CarOutlined, tone: 'blue' },
  { key: 'completed', label: '已完成', value: kpi.completed, icon: CheckCircleOutlined, tone: 'green' },
]);

const statusMap: Recordable = {
  pending_audit: '待审核',
  pending_ship: '待发货',
  shipped: '已发货',
  completed: '已完成',
  cancelled: '已取消',
};

const columns = [
  { title: '下单日期', key: 'creatorTime', width: 120 },
  { title: '创建人', key: 'ordererName', width: 110 },
  { title: '商品概况', dataIndex: 'productSummary', key: 'productSummary' },
  { title: '订购数量', dataIndex: 'totalQty', key: 'totalQty', width: 100 },
  { title: '订单金额', key: 'totalAmount', width: 120 },
  { title: '状态', key: 'status', width: 100 },
  { title: '关联单据', key: 'links', width: 230 },
  { title: '订单号', dataIndex: 'soNo', key: 'soNo', width: 160 },
  { title: '操作', key: 'action', width: 200, fixed: 'right' },
];

const canAudit = computed(() => detail.so?.status === 'pending_audit');
const canAfterSales = computed(() => ['completed', 'shipped'].includes(detail.so?.status));
const docStatusMap: Recordable = {
  pending_pick: '待拣货',
  shipped: '已出库',
  cancelled: '已作废',
  draft: '待出库',
  pending_sign: '待签收',
  signed: '已签收',
  open: '待付款',
  not_due: '未到期',
  paid: '已付款',
  pending_inspect: '待验收',
  confirmed: '已确认',
  rejected: '已驳回',
  pending_send: '待发送',
  pending_confirm: '待确认',
};
const docColumns = [
  { title: '单据类型', key: 'type', width: 130 },
  { title: '单号', key: 'no', width: 190 },
  { title: '状态', key: 'status', width: 100 },
  { title: '数量/金额', dataIndex: 'summary', key: 'summary' },
  { title: '操作', key: 'action', width: 320 },
];

function docChipClass(status = '') {
  if (['confirmed', 'paid', 'signed'].includes(status)) return 'green';
  if (['cancelled', 'rejected'].includes(status)) return 'grey';
  if (['open', 'pending_sign', 'shipped'].includes(status)) return 'blue';
  return 'orange';
}
const docs = computed<Recordable>(() => detail.docs || {});
const docRows = computed<Recordable[]>(() => {
  const rows: Recordable[] = [];
  const out = docs.value.out;
  if (out?.out) {
    rows.push({
      key: 'pick',
      kind: 'pick',
      tabKey: 'out',
      type: '仓库拣货单',
      no: out.out.outNo,
      status: out.out.status,
      summary: `订购 ${Number(out.out.totalQty || 0)}`,
    });
  }
  const delivery = docs.value.delivery;
  if (delivery?.delivery) {
    rows.push({
      key: 'delivery',
      kind: 'delivery',
      tabKey: 'delivery',
      type: '送货单',
      no: delivery.delivery.deliveryNo,
      status: delivery.delivery.status,
      summary: `实发 ${Number(delivery.delivery.totalQty || 0)} / ${Number(delivery.delivery.boxCount || 0)} 箱`,
    });
  }
  const invoice = docs.value.invoice;
  if (invoice?.invoice) {
    rows.push({
      key: 'invoice',
      kind: 'invoice',
      tabKey: 'invoice',
      type: '销售发票',
      no: invoice.invoice.invoiceNo,
      status: invoice.invoice.paymentStatus,
      summary: `USD ${Number(invoice.invoice.totalAmount || 0).toFixed(2)}`,
    });
  }
  (docs.value.returns || []).forEach((rv: Recordable) => {
    if (!rv?.rtn) return;
    const cmNo = rv.rtn.creditMemoNo;
    rows.push({
      key: `rtn-${rv.rtn.id}`,
      kind: 'return',
      tabKey: `return-${rv.rtn.id}`,
      type: '售后单',
      no: rv.rtn.rtnNo,
      status: rv.rtn.status,
      summary: `退货 ${Number(rv.rtn.totalQty || 0)}${cmNo ? ` · 贷项 ${cmNo}` : ''}`,
      cmId: rv.rtn.creditMemoId,
      cmNo,
      raw: rv,
    });
  });
  const statement = docs.value.statement;
  if (statement?.statement) {
    const st = statement.statement;
    rows.push({
      key: 'statement',
      kind: 'statement',
      tabKey: 'statement',
      type: '客户结算单',
      no: st.statementNo,
      status: st.status,
      summary: `账期 ${st.billPeriod || '—'} · 本期应收 USD ${Number(st.invoiceAmount || 0).toFixed(2)}`,
    });
  }
  return rows;
});
const stepCurrent = computed(() => {
  const deliveryStatus = docs.value.delivery?.delivery?.status;
  if (deliveryStatus === 'signed') return 4;
  if (detail.so?.status === 'shipped') return 3;
  if (docs.value.out?.out?.status === 'shipped') return 2;
  if (detail.so?.auditStatus === 'passed') return 1;
  return 0;
});

function relNum(v: any): string {
  const n = Number(v || 0);
  return Number.isInteger(n) ? String(n) : n.toFixed(2);
}

function relMoney(v: any): string {
  return `USD ${Number(v || 0).toFixed(2)}`;
}

function buildOutRelTab(payload: Recordable): Recordable {
  const out = payload?.out || {};
  const lines = payload?.lines || [];
  return {
    key: 'out',
    kind: 'out',
    label: '仓库拣货单',
    icon: InboxOutlined,
    no: out.outNo || '—',
    status: out.status,
    statusText: docStatusMap[out.status] || out.status || '—',
    chip: docChipClass(out.status),
    subtitle: `${out.warehouseName || out.warehouseCode || '—'} · ${out.storeName || '—'}`,
    metrics: [
      { label: '订购数量', value: relNum(out.totalQty) },
      { label: '箱数', value: relNum(out.boxCount) },
      { label: '出库日期', value: fmtDate(out.shipDate) },
    ],
    fields: [
      { label: '来源订单', value: out.soNo || '—' },
      { label: '门店', value: out.storeName || '—' },
      { label: '出库仓', value: out.warehouseName || out.warehouseCode || '—' },
      { label: '送货单', value: out.deliveryNo || '—' },
      { label: '收货地址', value: out.shipAddress || '—', span: 2 },
    ],
    columns: [
      { title: 'SKU', dataIndex: 'sku', key: 'sku', width: 150 },
      { title: '商品', dataIndex: 'product', key: 'product' },
      { title: '订购', dataIndex: 'orderQty', key: 'orderQty', width: 70, align: 'right' as const },
      { title: '实发', dataIndex: 'shipQty', key: 'shipQty', width: 70, align: 'right' as const },
      { title: '单价', dataIndex: 'rate', key: 'rate', width: 90, align: 'right' as const },
      { title: '金额', dataIndex: 'amount', key: 'amount', width: 110, align: 'right' as const },
    ],
    rows: lines.map((l: Recordable, i: number) => ({
      key: l.id || i,
      sku: l.skuCode || l.productId || '—',
      product: l.productName || '—',
      orderQty: relNum(l.orderQty),
      shipQty: relNum(l.shipQty),
      rate: Number(l.unitPrice || 0).toFixed(2),
      amount: relMoney(l.amount),
    })),
    summary: `共 ${lines.length} 行 · 订购 ${relNum(out.totalQty)} 件 · 箱数 ${relNum(out.boxCount)}`,
  };
}

function buildDeliveryRelTab(payload: Recordable): Recordable {
  const d = payload?.delivery || {};
  const lines = payload?.lines || [];
  return {
    key: 'delivery',
    kind: 'delivery',
    label: '送货单',
    icon: CarOutlined,
    no: d.deliveryNo || '—',
    status: d.status,
    statusText: docStatusMap[d.status] || d.status || '—',
    chip: docChipClass(d.status),
    subtitle: `${d.storeName || '—'} · 发货 ${fmtDate(d.shipDate)}`,
    metrics: [
      { label: '实发数量', value: relNum(d.totalQty) },
      { label: '箱数', value: relNum(d.boxCount) },
      { label: '签收数量', value: d.signedQty ? relNum(d.signedQty) : '—' },
    ],
    fields: [
      { label: '来源出库单', value: d.outNo || '—' },
      { label: '门店订单', value: d.soNo || '—' },
      { label: '门店', value: d.storeName || '—' },
      { label: '签收人', value: d.signerName || '—' },
      { label: '发票号', value: d.invoiceNo || '—' },
      { label: '收货地址', value: d.shipAddress || '—', span: 2 },
    ],
    columns: [
      { title: 'SKU', dataIndex: 'sku', key: 'sku', width: 150 },
      { title: '商品', dataIndex: 'product', key: 'product' },
      { title: '实发', dataIndex: 'shipQty', key: 'shipQty', width: 70, align: 'right' as const },
      { title: '批次', dataIndex: 'batchNo', key: 'batchNo', width: 110 },
      { title: '单价', dataIndex: 'rate', key: 'rate', width: 90, align: 'right' as const },
      { title: '金额', dataIndex: 'amount', key: 'amount', width: 110, align: 'right' as const },
    ],
    rows: lines.map((l: Recordable, i: number) => ({
      key: l.id || i,
      sku: l.skuCode || l.productId || '—',
      product: l.productName || '—',
      shipQty: relNum(l.shipQty),
      batchNo: l.batchNo || '—',
      rate: Number(l.unitPrice || 0).toFixed(2),
      amount: relMoney(Number(l.shipQty || 0) * Number(l.unitPrice || 0)),
    })),
    summary: `共 ${lines.length} 行 · 实发 ${relNum(d.totalQty)} 件 · ${relNum(d.boxCount)} 箱`,
  };
}

function buildInvoiceRelTab(payload: Recordable): Recordable {
  const inv = payload?.invoice || {};
  const lines = payload?.lines || [];
  return {
    key: 'invoice',
    kind: 'invoice',
    label: '销售发票',
    icon: FileTextOutlined,
    no: inv.invoiceNo || '—',
    status: inv.paymentStatus,
    statusText: docStatusMap[inv.paymentStatus] || inv.paymentStatus || '—',
    chip: docChipClass(inv.paymentStatus),
    subtitle: `开票 ${fmtDate(inv.invoiceDate)} · 到期 ${fmtDate(inv.dueDate)}`,
    metrics: [
      { label: '发票金额', value: relMoney(inv.totalAmount) },
      { label: '账期', value: inv.paymentTerm || '—' },
      { label: '送货单', value: inv.deliveryNo || '—' },
    ],
    fields: [
      { label: '销售订单', value: inv.soNo || '—' },
      { label: '客户公司', value: inv.companyName || '—' },
      { label: '门店', value: inv.storeName || '—' },
      { label: '交易方式', value: inv.tradeMethod || '—' },
      { label: '发票号', value: inv.invoiceNo || '—' },
      { label: '到期日', value: fmtDate(inv.dueDate) },
    ],
    columns: [
      { title: 'SKU', dataIndex: 'sku', key: 'sku', width: 150 },
      { title: '商品', dataIndex: 'product', key: 'product' },
      { title: '数量', dataIndex: 'qty', key: 'qty', width: 70, align: 'right' as const },
      { title: '单价', dataIndex: 'rate', key: 'rate', width: 90, align: 'right' as const },
      { title: '金额', dataIndex: 'amount', key: 'amount', width: 110, align: 'right' as const },
    ],
    rows: lines.map((l: Recordable, i: number) => ({
      key: l.id || i,
      sku: l.skuCode || l.productId || '—',
      product: l.productName || '—',
      qty: relNum(l.qty),
      rate: Number(l.unitPrice || 0).toFixed(2),
      amount: relMoney(l.amount),
    })),
    summary: `共 ${lines.length} 行 · 发票金额 ${relMoney(inv.totalAmount)}`,
  };
}

function buildReturnRelTab(payload: Recordable): Recordable {
  const rtn = payload?.rtn || {};
  const lines = payload?.lines || [];
  const dispositionMap: Recordable = { pending: '待验收', sellable: '可售回库', damaged: '不可售损耗' };
  return {
    key: `return-${rtn.id || rtn.rtnNo}`,
    kind: 'return',
    label: '售后单',
    icon: RollbackOutlined,
    no: rtn.rtnNo || '—',
    status: rtn.status,
    statusText: docStatusMap[rtn.status] || rtn.status || '—',
    chip: docChipClass(rtn.status),
    subtitle: `${rtn.reason || '—'} · ${fmtDate(rtn.creatorTime)}`,
    raw: payload,
    metrics: [
      { label: '退货数量', value: relNum(rtn.totalQty) },
      { label: '贷项金额', value: relMoney(rtn.totalAmount) },
      { label: 'Credit Memo', value: rtn.creditMemoNo || '—' },
    ],
    fields: [
      { label: '原订单', value: rtn.soNo || '—' },
      { label: '送货单', value: rtn.deliveryNo || '—' },
      { label: '发票号', value: rtn.invoiceNo || '—' },
      { label: '门店', value: rtn.storeName || '—' },
      { label: '问题描述', value: rtn.reason || '—', span: 2 },
      { label: '备注', value: rtn.remark || '—', span: 2 },
    ],
    columns: [
      { title: 'SKU', dataIndex: 'sku', key: 'sku', width: 150 },
      { title: '商品', dataIndex: 'product', key: 'product' },
      { title: '退货', dataIndex: 'returnQty', key: 'returnQty', width: 70, align: 'right' as const },
      { title: '单价', dataIndex: 'rate', key: 'rate', width: 90, align: 'right' as const },
      { title: '金额', dataIndex: 'amount', key: 'amount', width: 110, align: 'right' as const },
      { title: '处置', dataIndex: 'disposition', key: 'disposition', width: 100 },
    ],
    rows: lines.map((l: Recordable, i: number) => ({
      key: l.id || i,
      sku: l.skuCode || l.productId || '—',
      product: l.productName || '—',
      returnQty: relNum(l.returnQty),
      rate: Number(l.unitPrice || 0).toFixed(2),
      amount: relMoney(l.amount),
      disposition: dispositionMap[l.disposition] || l.disposition || '—',
    })),
    summary: `共 ${lines.length} 行 · 退货 ${relNum(rtn.totalQty)} 件 · 贷项 ${relMoney(rtn.totalAmount)}`,
  };
}

const STATEMENT_DOC_TYPE: Recordable = {
  invoice: '销售发票',
  credit_memo: 'Credit Memo',
  payment: '收款',
  opening: '期初',
};

function buildStatementRelTab(payload: Recordable): Recordable {
  const st = payload?.statement || {};
  const lines = payload?.lines || [];
  const statusText = docStatusMap[st.status] || st.status || '—';
  return {
    key: 'statement',
    kind: 'statement',
    label: '客户结算单',
    icon: FileTextOutlined,
    no: st.statementNo || '—',
    status: st.status,
    statusText,
    chip: docChipClass(st.status),
    subtitle: `账期 ${st.billPeriod || '—'} · ${st.companyName || '—'}`,
    metrics: [
      { label: '本期应收', value: relMoney(st.invoiceAmount) },
      { label: '发票数', value: relNum(st.invoiceCount) },
      { label: '对账状态', value: statusText },
    ],
    fields: [
      { label: '结算单号', value: st.statementNo || '—' },
      { label: '客户公司', value: st.companyName || '—' },
      { label: '账期', value: st.billPeriod || '—' },
      { label: '结算日期', value: fmtDate(st.statementDate) },
      { label: '期初余额', value: relMoney(st.openingBalance) },
      { label: '期末余额', value: relMoney(st.closingBalance) },
    ],
    columns: [
      { title: '日期', dataIndex: 'date', key: 'date', width: 110 },
      { title: '单据类型', dataIndex: 'docType', key: 'docType', width: 120 },
      { title: '单号', dataIndex: 'docNo', key: 'docNo', width: 170 },
      { title: '借方', dataIndex: 'debit', key: 'debit', width: 110, align: 'right' as const },
      { title: '贷方', dataIndex: 'credit', key: 'credit', width: 110, align: 'right' as const },
      { title: '余额', dataIndex: 'balance', key: 'balance', width: 110, align: 'right' as const },
    ],
    rows: lines.map((l: Recordable, i: number) => ({
      key: l.id || i,
      date: fmtDate(l.lineDate),
      docType: STATEMENT_DOC_TYPE[l.docType] || l.docType || '—',
      docNo: l.docNo || '—',
      debit: l.debitAmount != null ? relMoney(l.debitAmount) : '—',
      credit: l.creditAmount != null ? relMoney(l.creditAmount) : '—',
      balance: l.balance != null ? relMoney(l.balance) : '—',
    })),
    summary: `共 ${lines.length} 行 · 本期应收 ${relMoney(st.invoiceAmount)}`,
  };
}

const relatedTabs = computed<Recordable[]>(() => {
  const d = related.docs || {};
  const tabs: Recordable[] = [];
  if (d.out?.out) tabs.push(buildOutRelTab(d.out));
  if (d.delivery?.delivery) tabs.push(buildDeliveryRelTab(d.delivery));
  if (d.invoice?.invoice) tabs.push(buildInvoiceRelTab(d.invoice));
  (d.returns || []).forEach((rv: Recordable) => {
    if (rv?.rtn) tabs.push(buildReturnRelTab(rv));
  });
  if (d.statement?.statement) tabs.push(buildStatementRelTab(d.statement));
  return tabs;
});

async function openRelatedDocs(row: Recordable, key: string) {
  related.so = row;
  related.docs = { out: undefined, delivery: undefined, invoice: undefined, statement: undefined, returns: [] };
  related.active = key;
  relatedLoading.value = true;
  openRelatedModal(true);
  try {
    const res = await getSoDetail(row.id);
    const data = unwrap(res);
    related.so = data.so || row;
    related.docs = data.docs || { out: undefined, delivery: undefined, invoice: undefined, statement: undefined, returns: [] };
    if (!relatedTabs.value.some((t) => t.key === related.active)) {
      related.active = relatedTabs.value[0]?.key || 'out';
    }
  } finally {
    relatedLoading.value = false;
  }
}

function openRelatedFromDetail(row: Recordable) {
  openRelatedDocs(detail.so, row.tabKey || row.key);
}

function openRelatedDocPage(tab: Recordable) {
  if (!tab?.kind) return;
  const d = related.docs || {};
  let path = '';
  let query: Recordable = {};
  if (tab.kind === 'out' && d.out?.out?.id) {
    path = '/kcg/storeMgmt/salesOut/index';
    query = { outId: d.out.out.id };
  } else if (tab.kind === 'delivery' && d.delivery?.delivery?.id) {
    path = '/kcg/storeMgmt/delivery/index';
    query = { deliveryId: d.delivery.delivery.id };
  } else if (tab.kind === 'invoice' && d.invoice?.invoice?.id) {
    path = '/kcg/finance/invoice/index';
    query = { id: d.invoice.invoice.id };
  } else if (tab.kind === 'return' && tab.raw?.rtn?.id) {
    path = '/kcg/storeMgmt/storeReturn/index';
    query = { id: tab.raw.rtn.id };
  } else if (tab.kind === 'statement' && d.statement?.statement?.id) {
    path = '/kcg/finance/statement/index';
    query = { id: d.statement.statement.id };
  }
  if (!path) return;
  closeRelatedModal();
  router.push({ path, query });
}

function printRelatedDoc(tab: Recordable) {
  if (!tab?.kind) return;
  const d = related.docs || {};
  if (tab.kind === 'out' && d.out?.out) {
    printPickList({ out: d.out.out, lines: d.out.lines || [], company: d.company, store: d.store });
  } else if (tab.kind === 'delivery' && d.delivery?.delivery) {
    printDelivery({
      delivery: d.delivery.delivery,
      lines: d.delivery.lines || [],
      company: d.company,
      store: d.store,
      invoice: d.invoice?.invoice,
    });
  } else if (tab.kind === 'invoice' && d.invoice?.invoice) {
    printInvoice({
      invoice: d.invoice.invoice,
      lines: d.invoice.lines || [],
      company: d.invoice.company || d.company,
      store: d.invoice.store || d.store,
      so: d.invoice.so || detail.so || related.so,
      salesRep: d.invoice.salesRep || detail.so?.ordererName || related.so?.ordererName,
      delivery: d.invoice.delivery || d.delivery?.delivery,
      shipDate: d.invoice.shipDate || d.delivery?.delivery?.shipDate,
    });
  } else if (tab.kind === 'return' && tab.raw?.rtn) {
    printReturn({ rtn: tab.raw.rtn, lines: tab.raw.lines || [], company: d.company, store: d.store });
  }
}

const tradeLabel = computed(() => {
  const method = lb(tradeMap, detail.so?.tradeMethod);
  const term = detail.so?.paymentTerm || '';
  return [method, term].filter(Boolean).join(' / ') || '—';
});

const afterSalesHint = computed(() => {
  const rs = (docs.value.returns || []) as Recordable[];
  if (!rs.length) return '单据随门店订单生成并归集';
  const confirmed = rs.filter((r) => r.rtn?.status === 'confirmed').length;
  const cmCount = rs.filter((r) => r.rtn?.creditMemoId).length;
  return [kcgUi('售后 {0} 单', [rs.length]), confirmed ? kcgUi('已验收 {0}', [confirmed]) : '', cmCount ? kcgUi('贷项单 {0} 张', [cmCount]) : ''].filter(Boolean).join(' · ');
});

function unwrap(res: any) {
  return res?.data ?? res ?? {};
}

function storeKey(s: Recordable) {
  return s?.id || s?.storeId;
}

function storeCover(s: Recordable) {
  return storePhotoSrc(s?.storefrontUrl);
}

function storeAddress(s: Recordable) {
  const parts = [s?.city, s?.state].filter(Boolean).join(', ');
  return parts || s?.address || '—';
}

function selectStore(s: Recordable) {
  query.storeId = storeKey(s);
}

const currentStore = computed(() => stores.value.find((s) => storeKey(s) === query.storeId));

const storePickerOpen = ref(false);
const storeKeyword = ref('');

const filteredStores = computed(() => {
  const kw = storeKeyword.value.trim().toLowerCase();
  if (!kw) return stores.value;
  return stores.value.filter((s) => {
    const hay = [s.storeName, s.storeNo, s.city, s.state, s.address, s.companyName].filter(Boolean).join(' ').toLowerCase();
    return hay.includes(kw);
  });
});

function pickStore(s: Recordable) {
  selectStore(s);
  storePickerOpen.value = false;
  storeKeyword.value = '';
}

const currentOwner = computed(() => staff.value.find((s) => s.id === query.ownerId));
const ownerPickerOpen = ref(false);
const ownerKeyword = ref('');

const filteredStaff = computed(() => {
  const kw = ownerKeyword.value.trim().toLowerCase();
  if (!kw) return staff.value;
  return staff.value.filter((s) => [s.realName, s.account, s.positionName].filter(Boolean).join(' ').toLowerCase().includes(kw));
});

function ownerAvatar(s: Recordable) {
  return storePhotoSrc(s?.headIcon);
}

function pickOwner(s: Recordable) {
  query.ownerId = s.id;
  ownerPickerOpen.value = false;
  ownerKeyword.value = '';
}

async function loadStaff() {
  try {
    const res = await getSalesStaff();
    const data = unwrap(res);
    staff.value = Array.isArray(data) ? data : [];
  } catch {
    staff.value = [];
  }
  if (staff.value.length) {
    const exists = staff.value.some((s) => s.id === query.ownerId);
    if (!exists) {
      // 优先本人；若本人名下无店，则落到有门店的负责人，避免转让后下拉空白
      const self = staff.value.find((s) => s.isSelf);
      const withStore = staff.value.find((s) => Number(s.storeCount || 0) > 0);
      query.ownerId = (self && Number(self.storeCount || 0) > 0 ? self.id : undefined)
        || withStore?.id
        || self?.id
        || staff.value[0]?.id;
    }
  }
}

function fmtDate(v: any) {
  if (!v) return '—';
  const d = dayjs(v);
  if (!d.isValid()) return String(v).slice(0, 10);
  return d.format('YYYY-MM-DD');
}

const canEditDetailOrderDate = computed(
  () => !!detail.so?.id && detail.so?.status !== 'cancelled',
);

const detailOrderDateDirty = computed(() => {
  if (!canEditDetailOrderDate.value || !detailOrderDate.value) return false;
  const cur = fmtDate(detail.so?.creatorTime);
  return detailOrderDate.value !== (cur === '—' ? '' : cur);
});

function syncDetailOrderDate() {
  const d = fmtDate(detail.so?.creatorTime);
  detailOrderDate.value = d === '—' ? dayjs().format('YYYY-MM-DD') : d;
}

async function saveDetailOrderDate() {
  if (!detail.so?.id || !canEditDetailOrderDate.value) return;
  if (!detailOrderDate.value) {
    createMessage.warning('请选择下单日期');
    return;
  }
  savingOrderDate.value = true;
  try {
    const soId = detail.so.id;
    await updateSoOrderDate(soId, { orderDate: detailOrderDate.value });
    createMessage.success('下单日期已更新（关联出库/送货/发票日期已同步）');
    await loadDetail(soId);
    await refresh();
  } catch (e: any) {
    createMessage.error(e?.message || '更新失败');
  } finally {
    savingOrderDate.value = false;
  }
}

function statusLabel(row: Recordable) {
  if (row?.status === 'cancelled' && row?.auditStatus === 'rejected') return '已驳回';
  return statusMap[row?.status] || row?.status || '—';
}

function statusClass(row: Recordable) {
  if (row?.status === 'cancelled' && row?.auditStatus === 'rejected') return 'st-rejected';
  return `st-${row?.status || 'draft'}`;
}

function onKpiClick(key: string) {
  query.status = key;
  query.currentPage = 1;
  refresh();
}

function onSearch() {
  query.currentPage = 1;
  refresh();
}

function onReset() {
  query.keyword = '';
  query.status = 'all';
  query.currentPage = 1;
  refresh();
}

async function loadStores() {
  // 默认：权限范围内全部关联门店；勾选「按负责人」时再按负责人收窄
  const ownerId = query.filterByOwner ? query.ownerId : undefined;
  const res = await getMyStores(false, ownerId);
  const data = unwrap(res);
  stores.value = Array.isArray(data) ? data : [];
  const exists = stores.value.some((s) => storeKey(s) === query.storeId);
  if (!exists) {
    query.storeId = stores.value.length ? storeKey(stores.value[0]!) : undefined;
  }
}

async function loadKpi() {
  const res = await getSoKpi({
    storeId: query.storeId,
    onlyMine: false,
    // 已选门店时订单只跟门店走；未选时可用负责人缩小统计范围
    ownerId: query.storeId ? undefined : query.filterByOwner ? query.ownerId : undefined,
  });
  Object.assign(kpi, unwrap(res) || {});
}

async function loadData() {
  loading.value = true;
  try {
    const res = await getSoList({
      storeId: query.storeId,
      keyword: query.keyword,
      status: query.status === 'all' ? undefined : query.status,
      ownerId: query.storeId ? undefined : query.filterByOwner ? query.ownerId : undefined,
      onlyMine: false,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
    });
    const payload = unwrap(res);
    list.value = payload.list || [];
    total.value = Number(payload.pagination?.total ?? list.value.length) || 0;
  } finally {
    loading.value = false;
  }
}

async function refresh() {
  await loadKpi();
  await loadData();
}

async function loadDetail(id: string) {
  const res = await getSoDetail(id);
  const data = unwrap(res);
  detail.so = data.so || {};
  detail.lines = data.lines || [];
  detail.lineViews = data.lineViews || [];
  detail.docs = data.docs || { out: undefined, delivery: undefined, invoice: undefined, returns: [] };
  auditOpinion.value = detail.so.auditOpinion || '';
  syncDetailOrderDate();
}

function printPick() {
  const out = docs.value.out;
  if (!out?.out) return;
  printPickList({ out: out.out, lines: out.lines || [], company: docs.value.company, store: docs.value.store });
}

function printDeliveryDoc() {
  const delivery = docs.value.delivery;
  if (!delivery?.delivery) return;
  printDelivery({
    delivery: delivery.delivery,
    lines: delivery.lines || [],
    company: docs.value.company,
    store: docs.value.store,
    invoice: docs.value.invoice?.invoice,
  });
}

function exportDeliveryDoc() {
  const delivery = docs.value.delivery;
  if (!delivery?.delivery) return;
  exportDeliveryPdf({
    delivery: delivery.delivery,
    lines: delivery.lines || [],
    company: docs.value.company,
    store: docs.value.store,
    invoice: docs.value.invoice?.invoice,
  });
  createMessage.info('已打开打印窗口，选择「另存为 PDF」即可导出');
}

function invoicePrintPayload() {
  const invoice = docs.value.invoice;
  return {
    invoice: invoice?.invoice,
    lines: invoice?.lines || [],
    company: invoice?.company || docs.value.company,
    store: invoice?.store || docs.value.store,
    so: invoice?.so || detail.so || related.so,
    salesRep: invoice?.salesRep || detail.so?.ordererName || related.so?.ordererName,
    delivery: invoice?.delivery || docs.value.delivery?.delivery,
    shipDate: invoice?.shipDate || docs.value.delivery?.delivery?.shipDate,
  };
}

function printInvoiceDoc() {
  if (!docs.value.invoice?.invoice) return;
  printInvoice(invoicePrintPayload());
}

function exportInvoiceDoc() {
  if (!docs.value.invoice?.invoice) return;
  exportInvoicePdf(invoicePrintPayload());
  createMessage.info('已打开打印窗口，选择「另存为 PDF」即可导出');
}

function printReturnDoc(raw: Recordable) {
  if (!raw?.rtn) return;
  printReturn({ rtn: raw.rtn, lines: raw.lines || [], company: docs.value.company, store: docs.value.store });
}

async function openCmDetail(cmId: string) {
  if (!cmId) return;
  const res = await getCreditMemoDetail(cmId);
  const data = unwrap(res);
  cmDetail.cm = data.creditMemo || {};
  cmDetail.lines = data.lines || [];
  openCmModal(true);
}

function goPick() {
  const outId = docs.value.out?.out?.id;
  closeDetail();
  router.push({ path: '/kcg/storeMgmt/salesOut/index', query: outId ? { outId } : {} });
}

function goDelivery() {
  const deliveryId = docs.value.delivery?.delivery?.id;
  closeDetail();
  router.push({ path: '/kcg/storeMgmt/delivery/index', query: deliveryId ? { deliveryId } : {} });
}

function openAfterSales() {
  afterSales.reason = '包装破损';
  afterSales.remark = '';
  afterSales.photoFiles = [];
  afterSales.lines = (detail.lines || []).map((l: Recordable) => ({
    soLineId: l.id,
    skuCode: l.skuCode,
    productName: l.productName,
    shippedQty: Number(l.shippedQty || 0),
    returnedQty: Number(l.returnedQty || 0),
    unitPrice: Number(l.unitPrice || 0),
    returnQty: 0,
  }));
  openAfterSalesModal(true);
}

async function submitAfterSales() {
  const items = afterSales.lines.filter((l) => Number(l.returnQty) > 0).map((l) => ({ soLineId: l.soLineId, returnQty: l.returnQty }));
  if (!items.length) {
    createMessage.warning('请填写售后/退货数量');
    return;
  }
  setAfterSalesProps({ confirmLoading: true });
  try {
    const photoUrls = afterSales.photoFiles
      .map((f: Recordable) => f?.url || f?.fileUrl)
      .filter(Boolean)
      .join(',');
    await createReturn({
      soId: detail.so.id,
      reason: afterSales.reason,
      remark: afterSales.remark,
      photoUrls,
      items,
    });
    createMessage.success('售后单已提交，可在关联单据中查看进度');
    closeAfterSalesModal();
    await loadDetail(detail.so.id);
    await refresh();
  } finally {
    setAfterSalesProps({ confirmLoading: false });
  }
}

async function showDetail(row: Recordable) {
  await loadDetail(row.id);
  openDetail(true);
}

async function doAudit(action: 'pass' | 'reject') {
  if (!detail.so?.id || !canAudit.value) return;
  if (action === 'reject' && !String(auditOpinion.value || '').trim()) {
    createMessage.warning('驳回请填写审核意见');
    return;
  }
  createConfirm({
    iconType: 'warning',
    title: action === 'reject' ? '驳回订单' : '审核通过',
    content:
      action === 'reject'
        ? '驳回后订单关闭并释放库存占用，门店需重新下单。'
        : '审核通过后将自动生成仓库拣货单与送货单，仓库按拣货单拣货、确认出库后按实发开票。',
    onOk: async () => {
      auditing.value = true;
      try {
        await auditSo(detail.so.id, {
          action,
          opinion: String(auditOpinion.value || '').trim() || undefined,
        });
        createMessage.success(action === 'reject' ? '已驳回，库存占用已释放' : '审核通过，已生成仓库拣货单与送货单');
        await loadDetail(detail.so.id);
        await refresh();
        if (action === 'reject') {
          closeDetail();
        }
      } finally {
        auditing.value = false;
      }
    },
  });
}

watch(
  () => [query.ownerId, query.filterByOwner],
  async () => {
    query.currentPage = 1;
    await loadStores();
    await refresh();
  },
);

watch(
  () => query.storeId,
  () => {
    query.currentPage = 1;
    refresh();
  },
);

async function openFromQuery() {
  const soId = String(route.query.soId || '').trim();
  const soNo = String(route.query.soNo || '').trim();
  if (!soId && !soNo) return;
  try {
    if (soId) {
      await loadDetail(soId);
      openDetail(true);
    } else {
      query.keyword = soNo;
      query.currentPage = 1;
      await loadData();
      const hit = (list.value || []).find((x: Recordable) => String(x.soNo || '') === soNo) || list.value?.[0];
      if (hit?.id) {
        await loadDetail(hit.id);
        openDetail(true);
      } else {
        createMessage.warning(`未找到门店订单 ${soNo}`);
      }
    }
  } finally {
    router.replace({ path: route.path, query: {} });
  }
}

watch(
  () => [route.query.soId, route.query.soNo],
  () => {
    if (route.query.soId || route.query.soNo) openFromQuery();
  },
);


function pickDelId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || '').trim();
}
function onDelete(row: Recordable) {
  const id = pickDelId(row);
  if (!id) return;
  createConfirm({
    iconType: 'warning',
    title: '确认删除',
    content: '确认删除该记录？删除后不可恢复。',
    onOk: async () => {
      await deleteSo(id);
      createMessage.success('已删除');
      selectedRowKeys.value = selectedRowKeys.value.filter((k) => k !== id);
      loadData();
    },
  });
}
function onBatchDelete() {
  if (!selectedRowKeys.value.length) return;
  createConfirm({
    iconType: 'warning',
    title: '批量删除',
    content: `确认删除选中的 ${selectedRowKeys.value.length} 条记录？删除后不可恢复。`,
    onOk: async () => {
      await batchDeleteSo([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

onMounted(async () => {
  await loadStaff();
  await loadStores();
  await refresh();
  await openFromQuery();
});
</script>

<template>
  <div class="kcg-list-page is-fixed">
    <div class="kcg-head">
      <div>
        <div class="kcg-title">门店订单</div>
        <div class="kcg-subtitle">进货下单 → 审核 → 出库发货；待审核订单可在此通过或驳回</div>
      </div>
      <div class="kcg-head-actions">
        <a-button type="primary" class="kcg-btn-primary" @click="router.push('/kcg/storeMgmt/storePo/index')"> <PlusOutlined /> 新建进货单 </a-button>
      </div>
    </div>

    <div class="kcg-kpi">
      <div v-for="card in kpiCards" :key="card.key" class="kcg-kpi-card" :class="{ active: query.status === card.key }" @click="onKpiClick(card.key)">
        <div class="kcg-kpi-icon" :class="`tone-${card.tone}`">
          <component :is="card.icon" />
        </div>
        <div class="kcg-kpi-body">
          <div class="kcg-kpi-label">{{ card.label }}</div>
          <div class="kcg-kpi-value">{{ card.value }}</div>
        </div>
      </div>
    </div>

    <div class="kcg-filter">
      <div class="kcg-store-bar">
        <div class="kcg-store-bar-head">
          <a-checkbox v-model:checked="query.filterByOwner">按负责人筛选门店（可选）</a-checkbox>
          <a-dropdown v-if="query.filterByOwner" v-model:open="ownerPickerOpen" :trigger="['click']" placement="bottomLeft">
            <button type="button" class="kcg-store-trigger kcg-owner-trigger" :disabled="!staff.length">
              <span class="kcg-store-trigger-avatar kcg-owner-avatar">
                <img v-if="currentOwner && ownerAvatar(currentOwner)" :src="ownerAvatar(currentOwner)" alt="" />
                <span v-else>{{ (currentOwner?.realName || '销').slice(0, 1) }}</span>
              </span>
              <span class="kcg-store-trigger-text">
                <span class="kcg-store-trigger-name">{{ currentOwner?.realName || '选择销售人员' }}</span>
                <span class="kcg-store-trigger-meta">
                  {{ currentOwner ? currentOwner.positionName || currentOwner.account || '销售' : '暂无可切换人员' }}
                </span>
              </span>
              <DownOutlined class="kcg-store-trigger-arrow" :class="{ open: ownerPickerOpen }" />
            </button>
            <template #overlay>
              <div class="kcg-store-picker" @click.stop>
                <a-input v-model:value="ownerKeyword" allow-clear class="kcg-store-picker-search" placeholder="搜索销售人员">
                  <template #prefix><SearchOutlined /></template>
                </a-input>
                <div class="kcg-store-picker-list">
                  <div v-for="s in filteredStaff" :key="s.id" class="kcg-store-option" :class="{ active: s.id === query.ownerId }" @click="pickOwner(s)">
                    <span class="kcg-store-option-avatar">
                      <img v-if="ownerAvatar(s)" :src="ownerAvatar(s)" alt="" />
                      <span v-else>{{ (s.realName || '销').slice(0, 1) }}</span>
                    </span>
                    <span class="kcg-store-option-body">
                      <span class="kcg-store-option-name">
                        {{ s.realName || s.account || '未命名' }}
                        <b v-if="s.isSelf" class="kcg-owner-self">我</b>
                      </span>
                      <span class="kcg-store-option-meta">
                        {{
                          [
                            s.positionName,
                            s.account,
                            `${Number(s.storeCount || 0)} 家门店`,
                          ]
                            .filter(Boolean)
                            .join(' · ')
                        }}
                      </span>
                    </span>
                    <CheckOutlined v-if="s.id === query.ownerId" class="kcg-store-option-check" />
                  </div>
                  <div v-if="!filteredStaff.length" class="kcg-store-picker-empty">没有可切换的销售人员</div>
                </div>
              </div>
            </template>
          </a-dropdown>
          <a-dropdown v-model:open="storePickerOpen" :trigger="['click']" placement="bottomLeft" overlay-class-name="kcg-store-picker-dropdown">
            <button type="button" class="kcg-store-trigger" :disabled="!stores.length">
              <span class="kcg-store-trigger-avatar">
                <img v-if="currentStore && storeCover(currentStore)" :src="storeCover(currentStore)" alt="" />
                <span v-else>{{ (currentStore?.storeName || 'S').slice(0, 1) }}</span>
              </span>
              <span class="kcg-store-trigger-text">
                <span class="kcg-store-trigger-name">{{ currentStore?.storeName || '选择门店' }}</span>
                <span class="kcg-store-trigger-meta">
                  {{ currentStore ? `门店代码 ${currentStore.storeNo || '—'}` : '暂无可下单门店' }}
                </span>
              </span>
              <DownOutlined class="kcg-store-trigger-arrow" :class="{ open: storePickerOpen }" />
            </button>
            <template #overlay>
              <div class="kcg-store-picker" @click.stop>
                <a-input v-model:value="storeKeyword" allow-clear class="kcg-store-picker-search" placeholder="搜索门店名称 / 代码 / 城市">
                  <template #prefix><SearchOutlined /></template>
                </a-input>
                <div class="kcg-store-picker-list">
                  <div
                    v-for="s in filteredStores"
                    :key="storeKey(s)"
                    class="kcg-store-option"
                    :class="{ active: storeKey(s) === query.storeId }"
                    @click="pickStore(s)">
                    <span class="kcg-store-option-avatar">
                      <img v-if="storeCover(s)" :src="storeCover(s)" alt="" />
                      <span v-else>{{ (s.storeName || 'S').slice(0, 1) }}</span>
                    </span>
                    <span class="kcg-store-option-body">
                      <span class="kcg-store-option-name">
                        {{ s.storeName || '未命名门店' }}
                        <b class="kcg-store-option-count">{{ s.orderCount || 0 }} 单</b>
                      </span>
                      <span class="kcg-store-option-meta"> 门店代码 {{ s.storeNo || '—' }} · {{ storeAddress(s) }} </span>
                    </span>
                    <CheckOutlined v-if="storeKey(s) === query.storeId" class="kcg-store-option-check" />
                  </div>
                  <div v-if="!filteredStores.length" class="kcg-store-picker-empty">没有匹配的门店</div>
                </div>
              </div>
            </template>
          </a-dropdown>
          <span v-if="currentStore" class="kcg-store-bar-addr">{{ storeAddress(currentStore) }}</span>
        </div>
      </div>
      <div class="kcg-filter-row">
        <a-input v-model:value="query.keyword" allow-clear class="kcg-filter-keyword" placeholder="订单号 / 商品名称" @press-enter="onSearch">
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <div class="kcg-filter-actions">
          <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" class="kcg-btn-primary" @click="onSearch"><SearchOutlined /> 查询</a-button>
          <a-button @click="onReset">重置</a-button>
        </div>
      </div>
    </div>

    <div class="kcg-table-card">
      <div v-if="currentStore" class="kcg-table-title">{{ currentStore.storeName }} 的订单</div>
      <div class="kcg-table-scroll">
        <a-table :columns="columns" :data-source="list" :loading="loading" row-key="id" :pagination="false" size="middle" :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'creatorTime'">{{ fmtDate(record.creatorTime) }}</template>
            <template v-else-if="column.key === 'ordererName'">{{ record.ordererName || '—' }}</template>
            <template v-else-if="column.key === 'totalAmount'">
              <span class="kcg-money">USD {{ Number(record.totalAmount || 0).toFixed(2) }}</span>
            </template>
            <template v-else-if="column.key === 'status'">
              <span class="kcg-status" :class="statusClass(record)">{{ statusLabel(record) }}</span>
            </template>
            <template v-else-if="column.key === 'soNo'">
              <a class="kcg-link" @click.prevent="showDetail(record)">{{ record.soNo || '—' }}</a>
            </template>
            <template v-else-if="column.key === 'links'">
              <div class="so-rel-links">
                <button
                  v-if="record.outNo"
                  type="button"
                  class="so-rel-chip is-out"
                  :title="`查看出库单 ${record.outNo}`"
                  @click.stop="openRelatedDocs(record, 'out')">
                  <InboxOutlined />
                  <span>出库</span>
                  <em>{{ record.outNo }}</em>
                </button>
                <button
                  v-if="record.deliveryNo"
                  type="button"
                  class="so-rel-chip is-delivery"
                  :title="`查看送货单 ${record.deliveryNo}`"
                  @click.stop="openRelatedDocs(record, 'delivery')">
                  <CarOutlined />
                  <span>送货</span>
                  <em>{{ record.deliveryNo }}</em>
                </button>
                <button
                  v-if="record.invoiceNo"
                  type="button"
                  class="so-rel-chip is-invoice"
                  :title="`查看发票 ${record.invoiceNo}`"
                  @click.stop="openRelatedDocs(record, 'invoice')">
                  <FileTextOutlined />
                  <span>发票</span>
                  <em>{{ record.invoiceNo }}</em>
                </button>
                <span v-if="!record.outNo && !record.deliveryNo && !record.invoiceNo" class="so-rel-empty">—</span>
              </div>
            </template>
            <template v-else-if="column.key === 'action'">
              <div class="kcg-ops">
                <a @click.prevent="showDetail(record)">详情</a>
                <a v-if="record.status === 'pending_audit'" @click.prevent="showDetail(record)">审核</a>
                <a v-if="record.status === 'pending_ship'" @click.prevent="showDetail(record)">出库</a>
                <a v-if="['shipped', 'completed'].includes(record.status)" @click.prevent="showDetail(record)"> 售后 </a>
              <a v-if="btn('btn_remove')" class="kcg-danger" style="color:#dc2626;margin-left:8px" @click.prevent="onDelete(record)">删除</a>
            </div>
            </template>
          </template>
        </a-table>
      </div>
      <KcgListPager v-model:current="query.currentPage" v-model:page-size="query.pageSize" :total="total" @change="loadData" />
    </div>

    <BasicModal @register="registerDetail" title="门店订单详情" :width="1000" :centered="true" :footer="null" :destroy-on-close="true" :mask-closable="false">
      <div class="kcg-dv">
        <div class="kcg-dv-head">
          <div style="min-width: 0">
            <div class="kcg-dv-no">{{ detail.so.soNo || '—' }}</div>
            <div class="kcg-dv-sub">
              <span
                >门店：<b>{{ detail.so.storeName || '—' }}</b></span
              >
              <span
                >客户公司：<b>{{ detail.so.companyName || '—' }}</b></span
              >
              <span
                >下单日期：<b>{{ fmtDate(detail.so.creatorTime) }}</b></span
              >
            </div>
          </div>
          <span class="kcg-status" :class="statusClass(detail.so)">{{ statusLabel(detail.so) }}</span>
        </div>

        <div class="so-steps">
          <a-steps size="small" :current="stepCurrent">
            <a-step title="已下单" />
            <a-step title="已审核" />
            <a-step title="拣货出库" />
            <a-step title="已发货" />
            <a-step title="已签收" />
          </a-steps>
        </div>
        <div class="kcg-dv-stats">
          <div class="kcg-dv-stat">
            <div class="l">订单金额</div>
            <div class="n money">USD {{ Number(detail.so.totalAmount || 0).toFixed(2) }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">订购数量</div>
            <div class="n">{{ detail.so.totalQty ?? 0 }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">明细行数</div>
            <div class="n">{{ (detail.lines || []).length }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">交易方式</div>
            <div class="n" style="font-size: 14px">{{ tradeLabel }}</div>
          </div>
        </div>

        <div class="kcg-dv-section">
          <div class="kcg-dv-title">订单信息</div>
          <div class="kcg-dv-grid cols-2">
            <div class="kcg-dv-cell">
              <div class="k">客户公司</div>
              <div class="v">{{ detail.so.companyName || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">门店</div>
              <div class="v">{{ detail.so.storeName || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">出库仓</div>
              <div class="v">{{ detail.so.warehouseName || detail.so.warehouseCode || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">交易方式 / 账期</div>
              <div class="v">{{ tradeLabel }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">下单日期</div>
              <div v-if="canEditDetailOrderDate" class="v so-detail-order-date">
                <VxDatePicker v-model="detailOrderDate" format="YYYY-MM-DD" placeholder="选择下单日期" />
                <a-button
                  type="primary"
                  size="small"
                  class="kcg-btn-primary"
                  :loading="savingOrderDate"
                  :disabled="!detailOrderDateDirty"
                  @click="saveDetailOrderDate"
                >
                  保存
                </a-button>
              </div>
              <div v-else class="v">{{ fmtDate(detail.so.creatorTime) }}</div>
            </div>
            <div class="kcg-dv-cell span2">
              <div class="k">Ship To</div>
              <div class="v">{{ detail.so.shipAddress || '—' }}</div>
            </div>
          </div>
        </div>

        <div class="kcg-dv-section">
          <div class="kcg-dv-title">
            商品明细
            <span class="hint">共 {{ (detail.lines || []).length }} 行</span>
          </div>
          <a-table
            class="kcg-dv-table"
            size="small"
            row-key="id"
            :pagination="false"
            :data-source="detail.lines"
            :scroll="{ x: 560 }"
            :columns="[
              { title: 'SKU', dataIndex: 'skuCode', width: 160 },
              { title: '商品', dataIndex: 'productName' },
              { title: '数量', dataIndex: 'orderQty', width: 90, align: 'right' },
              { title: '单价', key: 'unitPrice', width: 110, align: 'right' },
              { title: '金额', key: 'amount', width: 110, align: 'right' },
            ]">
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'skuCode'">
                <span class="mono">{{ record.skuCode || '—' }}</span>
              </template>
              <template v-else-if="column.key === 'orderQty'">
                <b>{{ record.orderQty ?? 0 }}</b>
              </template>
              <template v-else-if="column.key === 'unitPrice'"> USD {{ Number(record.unitPrice || 0).toFixed(2) }} </template>
              <template v-else-if="column.key === 'amount'">
                <b style="color: #7c6bf0">USD {{ Number(record.amount || 0).toFixed(2) }}</b>
              </template>
            </template>
          </a-table>
          <template v-if="canAudit">
            <div class="kcg-dv-title" style="margin-top: 18px">订单审核</div>
            <div class="kcg-dv-note" style="margin: 0 0 10px">通过后订单进入<b>待发货</b>并自动生成仓库拣货单与送货单；驳回将关闭订单并释放库存占用。</div>
            <a-textarea v-model:value="auditOpinion" :rows="3" placeholder="审核意见（驳回时必填）" />
            <div class="kcg-dv-actions">
              <a-button danger :loading="auditing" @click="doAudit('reject')">驳回订单</a-button>
              <a-button type="primary" class="kcg-btn-primary" :loading="auditing" @click="doAudit('pass')">审核通过</a-button>
            </div>
          </template>
          <template v-else-if="detail.so.auditStatus">
            <div class="kcg-dv-title" style="margin-top: 18px">审核记录</div>
            <div class="kcg-dv-grid cols-2">
              <div class="kcg-dv-cell">
                <div class="k">审核结果</div>
                <div class="v">
                  <span class="kcg-dv-chip" :class="detail.so.auditStatus === 'passed' ? 'green' : 'red'">
                    {{ detail.so.auditStatus === 'passed' ? '已通过' : detail.so.auditStatus === 'rejected' ? '已驳回' : detail.so.auditStatus }}
                  </span>
                </div>
              </div>
              <div class="kcg-dv-cell">
                <div class="k">审核时间</div>
                <div class="v">{{ fmtDate(detail.so.auditTime) }}</div>
              </div>
              <div class="kcg-dv-cell span2">
                <div class="k">审核意见</div>
                <div class="v">{{ detail.so.auditOpinion || '—' }}</div>
              </div>
            </div>
          </template>
        </div>

        <div v-if="detail.so.auditStatus === 'passed'" class="kcg-dv-section">
          <div class="kcg-dv-title">
            关联单据
            <span class="hint">{{ afterSalesHint }}</span>
          </div>
          <a-table class="kcg-dv-table" size="small" row-key="key" :pagination="false" :data-source="docRows" :columns="docColumns">
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'type'">
                <span class="doc-type">{{ record.type }}</span>
              </template>
              <template v-else-if="column.key === 'no'">
                <a class="kcg-link mono" @click.prevent="openRelatedFromDetail(record)">{{ record.no || '—' }}</a>
              </template>
              <template v-else-if="column.key === 'status'">
                <span class="kcg-dv-chip" :class="docChipClass(record.status)">
                  {{ docStatusMap[record.status] || record.status || '—' }}
                </span>
              </template>
              <template v-else-if="column.key === 'action'">
                <div class="kcg-ops">
                  <a @click.prevent="openRelatedFromDetail(record)">详情</a>
                  <a v-if="record.kind === 'pick'" @click.prevent="printPick">打印一式两份</a>
                  <a v-if="record.kind === 'delivery'" @click.prevent="printDeliveryDoc">打印送货单</a>
                  <a v-if="record.kind === 'delivery'" @click.prevent="exportDeliveryDoc">导出 PDF</a>
                  <a v-if="record.kind === 'invoice'" @click.prevent="printInvoiceDoc">打印发票</a>
                  <a v-if="record.kind === 'invoice'" @click.prevent="exportInvoiceDoc">导出 PDF</a>
                  <a v-if="record.kind === 'return'" @click.prevent="printReturnDoc(record.raw)">打印售后单</a>
                  <a v-if="record.kind === 'return' && record.cmId" @click.prevent="openCmDetail(record.cmId)">查看贷项单</a>
                  <a v-if="record.kind === 'pick' && docs.out?.out?.status === 'pending_pick'" @click.prevent="goPick"> 去拣货 </a>
                  <a v-if="record.kind === 'delivery' && docs.delivery?.delivery?.status === 'pending_sign'" @click.prevent="goDelivery"> 去签收 </a>
                </div>
              </template>
            </template>
          </a-table>
          <div v-if="canAfterSales" class="kcg-dv-actions">
            <span class="lead">已发货订单如出现包装破损、临期、少发等问题，可在此发起售后。</span>
            <a-button type="primary" class="kcg-btn-primary" @click="openAfterSales">发起售后</a-button>
          </div>
          <div v-else-if="detail.so.status === 'pending_ship'" class="kcg-dv-note">
            拣货单与送货单已自动生成：仓库按拣货单拣货，确认出库后送货单按实发数量更新并生成发票。
          </div>
        </div>
      </div>
    </BasicModal>

    <BasicModal
      @register="registerAfterSales"
      title="发起售后"
      :width="920"
      :centered="true"
      show-ok-btn
      ok-text="提交售后"
      :destroy-on-close="true"
      @ok="submitAfterSales">
      <a-form layout="vertical">
        <a-row :gutter="12">
          <a-col :span="12">
            <a-form-item label="问题类型" required>
              <a-select
                v-model:value="afterSales.reason"
                :options="[
                  { value: '包装破损', label: '包装破损' },
                  { value: '临期/过期', label: '临期/过期' },
                  { value: '质量问题', label: '质量问题' },
                  { value: '少发/错发', label: '少发/错发' },
                  { value: '其他', label: '其他' },
                ]" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="凭证图片/附件">
              <kingcmaioa-upload-file
                v-model:value="afterSales.photoFiles"
                show-type="dragger"
                :limit="5"
                accept="image/*,.pdf"
                tip-text="上传问题照片或凭证" />
            </a-form-item>
          </a-col>
        </a-row>
        <a-form-item label="问题描述">
          <a-textarea v-model:value="afterSales.remark" :rows="3" placeholder="请描述问题、影响数量与期望处理方式" />
        </a-form-item>
      </a-form>
      <a-table
        class="kcg-dv-table"
        size="small"
        row-key="soLineId"
        :pagination="false"
        :data-source="afterSales.lines"
        :columns="[
          { title: 'SKU', dataIndex: 'skuCode', width: 150 },
          { title: '商品', dataIndex: 'productName' },
          { title: '已发', dataIndex: 'shippedQty', width: 70, align: 'right' },
          { title: '已退', dataIndex: 'returnedQty', width: 70, align: 'right' },
          { title: '本次售后数量', key: 'returnQty', width: 130 },
        ]">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'returnQty'">
            <a-input-number
              v-model:value="record.returnQty"
              :min="0"
              :max="Math.max(0, Number(record.shippedQty || 0) - Number(record.returnedQty || 0))"
              size="small"
              style="width: 100%" />
          </template>
        </template>
      </a-table>
      <div class="kcg-dv-note" style="margin-top: 12px">提交后生成售后单，仓库验收后按可售回库或不可售损耗处理，并自动生成 Credit Memo。</div>
    </BasicModal>

    <BasicModal @register="registerCm" title="Credit Memo 详情" :width="1000" :centered="true" :footer="null" :destroy-on-close="true" :mask-closable="false">
      <CreditMemoDetail :cm="cmDetail.cm" :lines="cmDetail.lines" :show-confirm="false" />
    </BasicModal>

    <BasicModal @register="registerRelated" title="关联单据" :width="1120" :centered="true" :footer="null" :destroy-on-close="true" :mask-closable="false">
      <a-spin :spinning="relatedLoading">
        <div class="rel-docs">
          <div class="rel-docs-head">
            <div class="rel-docs-head-main">
              <div class="rel-docs-so">{{ related.so.soNo || '—' }}</div>
              <span class="kcg-status" :class="statusClass(related.so)">{{ statusLabel(related.so) }}</span>
            </div>
            <div class="rel-docs-head-sub">
              <span
                >门店 <b>{{ related.so.storeName || '—' }}</b></span
              >
              <span
                >客户 <b>{{ related.so.companyName || '—' }}</b></span
              >
              <span
                >下单 <b>{{ fmtDate(related.so.creatorTime) }}</b></span
              >
            </div>
          </div>

          <div v-if="relatedTabs.length" class="rel-docs-body">
            <a-tabs v-model:active-key="related.active" tab-position="left" class="rel-tabs">
              <a-tab-pane v-for="tab in relatedTabs" :key="tab.key">
                <template #tab>
                  <span class="rel-tab">
                    <span class="rel-tab-icon"><component :is="tab.icon" /></span>
                    <span class="rel-tab-text">
                      <b>{{ tab.label }}</b>
                      <small>{{ tab.no }}</small>
                    </span>
                  </span>
                </template>
                <div class="rel-doc-panel">
                  <div class="rel-doc-head">
                    <div>
                      <div class="rel-doc-title">
                        {{ tab.label }} <span class="rel-doc-no">{{ tab.no }}</span>
                      </div>
                      <div class="rel-doc-sub">{{ tab.subtitle }}</div>
                    </div>
                    <div class="rel-doc-head-actions">
                      <span class="kcg-dv-chip" :class="tab.chip">{{ tab.statusText }}</span>
                      <a-button size="small" @click="openRelatedDocPage(tab)">打开管理页</a-button>
                      <a-button v-if="tab.kind !== 'statement'" size="small" @click="printRelatedDoc(tab)"><PrinterOutlined /> 打印</a-button>
                    </div>
                  </div>

                  <div class="rel-metrics">
                    <div v-for="m in tab.metrics" :key="m.label" class="rel-metric">
                      <span>{{ m.label }}</span>
                      <b>{{ m.value }}</b>
                    </div>
                  </div>

                  <div class="rel-fields">
                    <div v-for="f in tab.fields" :key="f.label" class="rel-field" :class="{ span2: f.span === 2 }">
                      <span>{{ f.label }}</span>
                      <div>{{ f.value || '—' }}</div>
                    </div>
                  </div>

                  <a-table
                    class="rel-table"
                    size="small"
                    row-key="key"
                    :pagination="false"
                    :columns="tab.columns"
                    :data-source="tab.rows"
                    :scroll="{ x: 720 }" />
                  <div class="rel-summary">{{ tab.summary }}</div>
                </div>
              </a-tab-pane>
            </a-tabs>
          </div>

          <div v-else-if="!relatedLoading" class="rel-empty">
            <FileTextOutlined />
            <div>暂未生成关联单据</div>
            <span>审核通过后会自动生成仓库拣货单与送货单，确认出库后会生成发票。</span>
          </div>
        </div>
      </a-spin>
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-list-page.scss';
@import '../../_shared/kcg-detail.scss';

.so-detail {
  --so-primary: #7c6bf0;
  color: #374151;
}

.so-detail-head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 12px;
  margin-bottom: 14px;
}

.so-no {
  font-size: 18px;
  font-weight: 700;
  color: #111827;
  line-height: 1.3;
}

.so-store {
  margin-top: 4px;
  color: #6b7280;
  font-size: 13px;
}

.so-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 12px 16px;
  padding: 12px 14px;
  background: #faf9ff;
  border: 1px solid #ebe9f1;
  border-radius: 10px;
}

.so-field label {
  display: block;
  margin-bottom: 4px;
  font-size: 12px;
  color: #8b86a5;
}

.so-field > div {
  font-size: 13px;
  color: #1f2937;
  word-break: break-word;
}

.so-span2 {
  grid-column: span 2;
}

.so-audit {
  margin-top: 16px;
  padding: 14px 16px;
  background: #fff;
  border: 1px solid #ebe9f1;
  border-radius: 10px;
}

.so-audit-title {
  font-weight: 600;
  color: #1f2937;
}

.so-audit-tip {
  margin-top: 6px;
  font-size: 12px;
  color: #6b7280;
  line-height: 1.5;
}

.so-audit-actions {
  margin-top: 12px;
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  flex-wrap: wrap;
}

.so-btn-ok {
  background: #1f9d57 !important;
  border-color: #1f9d57 !important;
  color: #fff !important;
}

.so-btn-ok:hover {
  background: #188a4b !important;
  border-color: #188a4b !important;
  color: #fff !important;
}

.so-steps {
  margin: -2px 0 14px;
  padding: 12px 16px;
  background: #fff;
  border: 1px solid #ebe9f1;
  border-radius: 12px;
}

.doc-type {
  font-weight: 600;
  color: #374151;
}

.kcg-store-bar-head {
  display: flex;
  align-items: center;
  gap: 14px;
  flex-wrap: wrap;
}

.kcg-store-trigger {
  display: inline-flex;
  align-items: center;
  gap: 10px;
  min-width: 260px;
  max-width: 420px;
  padding: 6px 12px 6px 6px;
  background: #fff;
  border: 1px solid var(--kcg-primary-border, #d9d0ff);
  border-radius: 10px;
  cursor: pointer;
  text-align: left;
  transition:
    border-color 0.15s,
    box-shadow 0.15s;
}

.kcg-store-trigger:hover:not(:disabled),
.kcg-store-trigger:focus-visible {
  border-color: var(--kcg-primary, #7c6bf0);
  box-shadow: 0 0 0 2px rgba(124, 107, 240, 0.14);
  outline: none;
}

.kcg-store-trigger:disabled {
  cursor: not-allowed;
  opacity: 0.6;
}

.kcg-store-trigger-avatar {
  flex-shrink: 0;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 34px;
  height: 34px;
  border-radius: 8px;
  overflow: hidden;
  font-size: 15px;
  font-weight: 700;
  color: #fff;
  background: linear-gradient(135deg, #b9adf7 0%, #7c6bf0 100%);
}

.kcg-store-trigger-avatar img {
  display: block;
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.kcg-store-trigger-text {
  display: flex;
  flex-direction: column;
  min-width: 0;
  flex: 1;
}

.kcg-store-trigger-name {
  font-size: 13px;
  font-weight: 600;
  color: #1f2937;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.kcg-store-trigger-meta {
  margin-top: 1px;
  font-size: 12px;
  color: #9ca3af;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.kcg-store-trigger-arrow {
  flex-shrink: 0;
  font-size: 12px;
  color: #9ca3af;
  transition: transform 0.15s;
}

.kcg-store-trigger-arrow.open {
  transform: rotate(180deg);
}

.kcg-store-bar-addr {
  font-size: 12px;
  color: #9ca3af;
}

.kcg-owner-trigger {
  min-width: 200px;
  max-width: 320px;
}

.kcg-owner-avatar {
  background: linear-gradient(135deg, #7c6bf0 0%, #4c3fd0 100%);
}

.kcg-owner-self {
  flex-shrink: 0;
  padding: 0 6px;
  border-radius: 999px;
  font-size: 11px;
  font-weight: 600;
  color: #7c6bf0;
  background: #efeaff;
}

.kcg-store-bar-tip {
  font-size: 12px;
  color: #9ca3af;
}

.kcg-table-title {
  flex-shrink: 0;
  padding: 12px 14px 6px;
  font-size: 14px;
  font-weight: 600;
  color: #1f2937;
}

.so-detail-order-date {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
}

.so-detail-order-date :deep(.ant-picker),
.so-detail-order-date :deep(.kingcmaioa-date-picker) {
  min-width: 160px;
  flex: 1;
}

.so-rel-links {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  align-items: center;
}

.so-rel-chip {
  display: inline-flex;
  align-items: center;
  gap: 5px;
  max-width: 100%;
  height: 24px;
  padding: 0 8px;
  border: 1px solid transparent;
  border-radius: 999px;
  font-size: 12px;
  line-height: 1;
  cursor: pointer;
  transition: all 0.16s ease;
  background: transparent;
}

.so-rel-chip:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 10px rgba(31, 41, 55, 0.08);
}

.so-rel-chip span {
  font-weight: 600;
  white-space: nowrap;
}

.so-rel-chip em {
  max-width: 112px;
  overflow: hidden;
  font-family: 'SFMono-Regular', Consolas, monospace;
  font-size: 11px;
  font-style: normal;
  text-overflow: ellipsis;
  white-space: nowrap;
  opacity: 0.85;
}

.so-rel-chip.is-out {
  color: #2563eb;
  background: #eef4ff;
  border-color: #dbe7ff;
}
.so-rel-chip.is-out:hover {
  border-color: #9db9ff;
}

.so-rel-chip.is-delivery {
  color: #15803d;
  background: #ecfdf3;
  border-color: #d1fae0;
}
.so-rel-chip.is-delivery:hover {
  border-color: #86efac;
}

.so-rel-chip.is-invoice {
  color: #7c3aed;
  background: #f5f0ff;
  border-color: #e9ddff;
}
.so-rel-chip.is-invoice:hover {
  border-color: #c4b5fd;
}

.so-rel-empty {
  color: #c0c4cc;
}

.rel-docs {
  min-height: 420px;
}

.rel-docs-head {
  padding: 14px 18px;
  margin-bottom: 12px;
  border: 1px solid #ebe9f1;
  border-radius: 14px;
  background: linear-gradient(135deg, #faf9ff 0%, #f4f2ff 100%);
}

.rel-docs-head-main {
  display: flex;
  align-items: center;
  gap: 10px;
}

.rel-docs-so {
  font-size: 18px;
  font-weight: 700;
  color: #1f2937;
  font-variant-numeric: tabular-nums;
}

.rel-docs-head-sub {
  display: flex;
  flex-wrap: wrap;
  gap: 18px;
  margin-top: 6px;
  font-size: 12px;
  color: #6b7280;
}

.rel-docs-head-sub b {
  margin-left: 4px;
  color: #374151;
}

.rel-docs-body :deep(.ant-tabs-left > .ant-tabs-nav) {
  width: 230px;
  padding-right: 12px;
}

.rel-docs-body :deep(.ant-tabs-left > .ant-tabs-content-holder) {
  padding-left: 18px;
  border-left: 1px solid #f0eef7;
}

.rel-tabs {
  min-height: 420px;
}

.rel-tab {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 3px 0;
  text-align: left;
}

.rel-tab-icon {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 30px;
  height: 30px;
  border-radius: 9px;
  font-size: 14px;
  color: #6d5ce7;
  background: #f1edff;
}

.rel-tab-text {
  display: flex;
  flex-direction: column;
  min-width: 0;
}

.rel-tab-text b {
  font-size: 13px;
  color: #374151;
}

.rel-tab-text small {
  max-width: 150px;
  overflow: hidden;
  font-family: 'SFMono-Regular', Consolas, monospace;
  font-size: 11px;
  color: #9ca3af;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.rel-doc-panel {
  padding: 2px 2px 8px;
}

.rel-doc-head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 16px;
}

.rel-doc-title {
  font-size: 16px;
  font-weight: 700;
  color: #1f2937;
}

.rel-doc-no {
  margin-left: 6px;
  font-family: 'SFMono-Regular', Consolas, monospace;
  font-size: 13px;
  font-weight: 500;
  color: #6d5ce7;
}

.rel-doc-sub {
  margin-top: 3px;
  font-size: 12px;
  color: #9ca3af;
}

.rel-doc-head-actions {
  display: flex;
  align-items: center;
  gap: 8px;
}

.rel-metrics {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 10px;
  margin: 14px 0;
}

.rel-metric {
  padding: 10px 14px;
  border: 1px solid #f0eef7;
  border-radius: 12px;
  background: #fbfaff;
}

.rel-metric span {
  display: block;
  font-size: 12px;
  color: #9ca3af;
}

.rel-metric b {
  display: block;
  margin-top: 3px;
  font-size: 16px;
  color: #1f2937;
  font-variant-numeric: tabular-nums;
}

.rel-fields {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 1px;
  overflow: hidden;
  margin-bottom: 14px;
  border: 1px solid #f0eef7;
  border-radius: 12px;
  background: #f0eef7;
}

.rel-field {
  display: flex;
  gap: 12px;
  padding: 9px 12px;
  background: #fff;
  font-size: 13px;
}

.rel-field.span2 {
  grid-column: 1 / -1;
}

.rel-field > span {
  flex: 0 0 76px;
  color: #9ca3af;
}

.rel-field > div {
  flex: 1;
  min-width: 0;
  color: #374151;
  word-break: break-word;
}

.rel-summary {
  margin-top: 10px;
  padding: 8px 12px;
  border-radius: 10px;
  font-size: 12px;
  color: #6b7280;
  background: #fbfaff;
}

.rel-empty {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 320px;
  color: #c0c4cc;
  text-align: center;
}

.rel-empty > svg {
  font-size: 40px;
  margin-bottom: 12px;
}

.rel-empty > div {
  font-size: 15px;
  font-weight: 600;
  color: #6b7280;
}

.rel-empty > span {
  margin-top: 6px;
  font-size: 12px;
}
</style>

<!-- 门店下拉浮层 teleport 到 body，需用非 scoped 样式 -->
<style lang="scss">
.kcg-store-picker-dropdown {
  padding-top: 6px;
}

.kcg-store-picker {
  width: 400px;
  max-width: calc(100vw - 48px);
  padding: 10px;
  background: #fff;
  border: 1px solid #ede9fe;
  border-radius: 12px;
  box-shadow: 0 12px 32px rgba(15, 23, 42, 0.14);
}

.kcg-store-picker-search {
  margin-bottom: 8px;
}

.kcg-store-picker-list {
  max-height: 300px;
  overflow-y: auto;
}

.kcg-store-option {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 8px 10px;
  border-radius: 8px;
  cursor: pointer;
  transition: background 0.12s;
}

.kcg-store-option + .kcg-store-option {
  margin-top: 2px;
}

.kcg-store-option:hover {
  background: #f5f3ff;
}

.kcg-store-option.active {
  background: #efeaff;
}

.kcg-store-option-avatar {
  flex-shrink: 0;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 34px;
  height: 34px;
  border-radius: 8px;
  overflow: hidden;
  font-size: 15px;
  font-weight: 700;
  color: #fff;
  background: linear-gradient(135deg, #b9adf7 0%, #7c6bf0 100%);
}

.kcg-store-option-avatar img {
  display: block;
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.kcg-store-option-body {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
}

.kcg-store-option-name {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  font-weight: 600;
  color: #1f2937;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.kcg-store-option-count {
  flex-shrink: 0;
  padding: 0 6px;
  border: 1px solid #ddd6fe;
  border-radius: 999px;
  font-size: 11px;
  font-weight: 600;
  color: #7c6bf0;
  background: #fff;
}

.kcg-store-option-meta {
  margin-top: 2px;
  font-size: 12px;
  color: #9ca3af;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.kcg-store-option-check {
  flex-shrink: 0;
  font-size: 14px;
  color: #7c6bf0;
}

.kcg-store-picker-empty {
  padding: 24px 0;
  text-align: center;
  font-size: 13px;
  color: #9ca3af;
}
</style>

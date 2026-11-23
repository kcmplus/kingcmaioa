<script lang="ts" setup>
import { computed, onMounted, ref, watch } from 'vue';
import { SearchOutlined } from '@ant-design/icons-vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import { useI18n } from '@vben/locales';
import {
  approvePass,
  getInfo,
  invalidate,
  markArrive,
  markArriveDomestic,
  submitApprove,
  update,
} from '#/api/kcg/purchaseCenter';
import LogisticsFlowModal from './LogisticsFlowModal.vue';
import ReceiveModal from './ReceiveModal.vue';
import { warehouseOptions } from '#/api/kcg/warehouseMgmt';
import {
  DEMAND_TYPE_OPTIONS,
  LOG_TYPE_LABELS,
  PAY_METHOD_OPTIONS,
  PO_SCENE_OPTIONS,
  PURCHASE_TYPE_OPTIONS,
  WAREHOUSE_OPTIONS,
  displayStatus,
  labelOf,
  money,
} from './helper/options';
import { printPurchaseOrder } from './helper/printOrder';

// 规则：查看/编辑用内容区子页面（左侧菜单栏保留），点返回回到列表，不用全屏弹层
const props = defineProps<{
  id: string;
  record?: Recordable;
  autoEdit?: boolean;
}>();
const emit = defineEmits(['back', 'replenish', 'changed', 'openReceipt', 'openReceiptList']);
const { createMessage, createConfirm } = useMessage();
const { t } = useI18n();
const acting = ref(false);
const flowRef = ref<{ openShipModal: (row: Recordable) => void }>();
const receiveRef = ref<{ openReceiveModal: (row: Recordable) => void }>();
const domesticWhOptions = ref<{ label: string; value: string; id?: string }[]>([...WAREHOUSE_OPTIONS]);

async function loadWarehouseOptions() {
  try {
    const cn = await warehouseOptions('domestic');
    const cnList = (cn?.data || cn || []) as any[];
    if (cnList.length) {
      domesticWhOptions.value = cnList.map((r) => ({
        label: r.label || r.whName,
        value: r.value || r.whName,
        id: r.id,
      }));
    }
  } catch {
    /* 接口失败时保留本地兜底 */
  }
}

function onDomesticWhChange(name?: string) {
  const hit = domesticWhOptions.value.find((o) => o.value === name);
  editForm.value.consolWarehouse = name;
  editForm.value.domesticWarehouseId = hit?.id || '';
  editForm.value.warehouse = name;
}

const info = ref<Recordable>({});
const tableItem = ref<Recordable[]>([]);
// 需求1：商品明细关键词搜索 + 分页（商品可能很多）
const itemKeyword = ref('');
const itemPage = ref(1);
const itemPageSize = ref(10);
const filteredItems = computed(() => {
  const kw = itemKeyword.value.trim().toLowerCase();
  if (!kw) return tableItem.value;
  return tableItem.value.filter((r: Recordable) =>
    [r.skuCode, r.upcCode, r.productName, r.specModel, r.targetWarehouse]
      .some((v) => String(v ?? '').toLowerCase().includes(kw)),
  );
});
const pagedItems = computed(() => {
  const start = (itemPage.value - 1) * itemPageSize.value;
  return filteredItems.value.slice(start, start + itemPageSize.value);
});
function onItemSearch() {
  itemPage.value = 1;
}
function onItemPageChange(page: number, size: number) {
  if (size !== itemPageSize.value) {
    itemPageSize.value = size;
    itemPage.value = 1;
  } else {
    itemPage.value = page;
  }
}
const tableStore = ref<Recordable[]>([]);
const tablePay = ref<Recordable[]>([]);
const tableAttach = ref<Recordable[]>([]);
const tableLog = ref<Recordable[]>([]);

const title = computed(() => (
  info.value.poNo
    ? `${t('kcg.purchaseCenter.detail.title')} · ${info.value.poNo}`
    : t('kcg.purchaseCenter.detail.title')
));
const sceneKeys: Record<string, string> = {
  clue: 'sceneClue',
  safety: 'sceneSafety',
  salesOos: 'sceneSalesOos',
  newProduct: 'sceneNewProduct',
  direct: 'sceneDirect',
  regular: 'sceneRegular',
};
const purchaseTypeKeys: Record<string, string> = {
  domestic: 'purchaseDomestic',
  usLocal: 'purchaseUsLocal',
};
const statusKeys: Record<string, string> = {
  draft: 'statusDraft',
  approving: 'statusApproving',
  toShip: 'statusToShip',
  shipping: 'statusShipping',
  domesticArrived: 'statusDomesticArrived',
  toReceive: 'statusToReceive',
  partial: 'statusPartial',
  done: 'statusDone',
  closed: 'statusClosed',
};
const demandTypeKeys: Record<string, string> = {
  store: 'demandTypeStore',
  sales: 'demandTypeSales',
  safety: 'demandTypeSafety',
  newProduct: 'demandTypeNewProduct',
};
const logTypeKeys: Record<string, string> = {
  draft: 'logDraft',
  submit: 'logSubmit',
  approve_sup: 'logSupervisorApproval',
  approve_fin: 'logFinanceApproval',
  place: 'logPurchasePlaced',
  ship: 'logSupplierShipped',
  transit: 'logInTransit',
  arrive_cn: 'logArrivedDomestic',
  arrive: 'logArrived',
  receive: 'logReceived',
  done: 'logCompleted',
  close: 'logClosed',
};
const payMethodKeys: Record<string, string> = {
  '月结30天': 'payMonthly30',
  '月结60天': 'payMonthly60',
  '货到付款': 'payOnDelivery',
  '预付全款': 'payPrepaid',
};
function translatedLabel(
  value: string | undefined,
  labels: Record<string, string>,
  namespace: 'list' | 'detail',
  options: any[],
) {
  const key = value ? labels[value] : undefined;
  return key
    ? t(`kcg.purchaseCenter.${namespace}.${key}`)
    : labelOf(options, value);
}
const purchaseStatus = computed(() => {
  const status = String(info.value.poStatus || '');
  return {
    label: statusKeys[status]
      ? t(`kcg.purchaseCenter.list.${statusKeys[status]}`)
      : displayStatus(info.value).label,
    color: displayStatus(info.value).color,
  };
});
const payMethodOptions = computed(() =>
  PAY_METHOD_OPTIONS.map((option) => ({
    ...option,
    label: payMethodKeys[option.value] ? t(`kcg.purchaseCenter.detail.${payMethodKeys[option.value]}`) : option.label,
  })),
);
const pendingPay = computed(() => {
  const total = Number(info.value.totalAmount || 0);
  const paid = Number(info.value.paidAmount || 0);
  return Math.max(0, total - paid);
});
const storeSummary = computed(() => ({
  stores: tableStore.value.length,
  sos: new Set(tableStore.value.map((r) => r.relatedSoNo).filter(Boolean)).size,
  qty: tableStore.value.reduce((s, r) => s + Number(r.demandQty || 0), 0),
}));

/** 商品统一配料表：优先读采购明细自带的 unifiedRecipe，兼容商品库字段 */
function ingredientUrl(row: Recordable) {
  const f = row.unifiedRecipe || row.unifiedRecipeUrl || row.unifiedIngredientFile || row.ingredientFile || row.unifiedIngredientUrl;
  if (!f) return '';
  try {
    const list = typeof f === 'string' ? JSON.parse(f) : f;
    if (Array.isArray(list)) return list[0]?.url || '';
    return typeof f === 'string' && f.startsWith('http') ? f : '';
  } catch {
    return typeof f === 'string' && f.startsWith('http') ? f : '';
  }
}
function hasIngredient(row: Recordable) {
  if (row.hasUnifiedIngredient === false) return false;
  if (row.hasUnifiedIngredient === true) return true;
  if (row.unifiedIngredientStatus === 'uploaded' || row.unifiedIngredientStatus === 'audited' || row.unifiedIngredientStatus === 'passed') return true;
  return !!ingredientUrl(row) || ingredientFiles(row).length > 0;
}
/** 配料表全部文件（支持多文件预览） */
function ingredientFiles(row: Recordable) {
  const f = row.unifiedRecipe || row.unifiedIngredientFile || row.ingredientFile || row.unifiedRecipeUrl || row.unifiedIngredientUrl;
  const out: { name: string; url: string }[] = [];
  if (!f) return out;
  try {
    const list = typeof f === 'string' ? JSON.parse(f) : f;
    if (Array.isArray(list)) {
      list.forEach((it: any, i: number) => {
        const url = it?.url || it?.fileUrl || (typeof it === 'string' ? it : '');
        if (url && String(url).startsWith('http')) out.push({ name: it?.name || it?.fileName || `配料表${i + 1}`, url: String(url) });
      });
      return out;
    }
  } catch { /* 非 JSON 则走单 URL */ }
  const u = ingredientUrl(row);
  if (u) out.push({ name: '配料表', url: u });
  return out;
}
const previewVisible = ref(false);
const previewFile = ref<{ name: string; url: string }>({ name: '', url: '' });
function isImage(url: string) {
  return /\.(png|jpe?g|gif|webp|bmp|svg)(\?|#|$)/i.test(url);
}
function openPreview(f: { name: string; url: string }) {
  previewFile.value = f;
  previewVisible.value = true;
}

// 规则：采购数量、单价只读展示，编辑态也不允许改
const itemColumns = computed(() => [
  { title: t('kcg.purchaseCenter.detail.sku'), dataIndex: 'skuCode', width: 110 },
  { title: t('kcg.purchaseCenter.detail.upc'), dataIndex: 'upcCode', width: 110 },
  { title: t('kcg.purchaseCenter.detail.productName'), dataIndex: 'productName', width: 140 },
  { title: t('kcg.purchaseCenter.detail.unit'), dataIndex: 'baseUnit', width: 60 },
  { title: t('kcg.purchaseCenter.detail.ingredientSheet'), dataIndex: 'unifiedIngredient', width: 150 },
  { title: t('kcg.purchaseCenter.detail.quantity'), dataIndex: 'qty', width: 90 },
  { title: t('kcg.purchaseCenter.detail.unitPrice'), dataIndex: 'unitPrice', width: 90 },
  { title: t('kcg.purchaseCenter.detail.taxRate'), dataIndex: 'taxRate', width: 70 },
  { title: t('kcg.purchaseCenter.detail.lineAmount'), dataIndex: 'lineAmount', width: 100 },
  { title: t('kcg.purchaseCenter.detail.received'), dataIndex: 'receivedQty', width: 70 },
  { title: t('kcg.purchaseCenter.detail.targetWarehouse'), dataIndex: 'targetWarehouse', width: 110 },
]);

/** 后端附件行 → 上传组件列表 */
function toUploadList(rows: Recordable[] = []) {
  return (rows || [])
    .map((r, i) => {
      const url = r.fileUrl || r.url || '';
      if (!url) return null;
      return {
        fileId: r.id || r.fileId || `att-${i}`,
        name: r.fileName || r.name || 'file',
        url,
      };
    })
    .filter(Boolean);
}

/** 上传组件列表 → 后端附件行 */
function fromUploadList(list: any[] = []) {
  return (list || [])
    .map((f) => {
      const url = f.url || f.fileUrl || f.response?.url || f.response?.data?.url || '';
      if (!url) return null;
      const name = f.name || f.fileName || 'file';
      const ext = name.includes('.') ? String(name.split('.').pop()).toLowerCase() : '';
      return {
        id: f.fileId || f.id,
        fileName: name,
        fileType: ext,
        fileUrl: url,
        uploader: f.uploader,
        uploadTime: f.uploadTime,
      };
    })
    .filter(Boolean);
}
const feeRows = computed(() => [
  { label: t('kcg.purchaseCenter.detail.goodsAmount'), value: info.value.goodsAmount ?? info.value.totalAmount },
  { label: t('kcg.purchaseCenter.detail.supplierDiscount'), value: info.value.supplierDiscount, neg: true },
  { label: t('kcg.purchaseCenter.detail.pickupFee'), value: info.value.domesticPickupFee },
  { label: t('kcg.purchaseCenter.detail.domesticFreight'), value: info.value.domesticShipFee },
  { label: t('kcg.purchaseCenter.detail.insurance'), value: info.value.insuranceFee },
  { label: t('kcg.purchaseCenter.detail.otherFees'), value: info.value.otherFee },
]);

const logisticsSteps = computed(() => {
  const st = info.value.poStatus;
  const idxMap: Record<string, number> = {
    toShip: 0,
    shipping: 1,
    domesticArrived: 2,
    toReceive: 2,
    partial: 2,
    done: 3,
  };
  const current = idxMap[st] ?? -1;
  return [
    { key: 'ship', label: t('kcg.purchaseCenter.detail.shipStep') },
    { key: 'cnTransit', label: t('kcg.purchaseCenter.detail.transitStep') },
    { key: 'cnArrive', label: t('kcg.purchaseCenter.detail.arrivedStep') },
    { key: 'inbound', label: t('kcg.purchaseCenter.detail.inboundStep') },
  ].map((s, idx) => ({
    ...s,
    done: current > idx || st === 'done',
    active: current === idx && st !== 'done',
  }));
});

function fmt(val: any, withTime = false) {  if (val == null || val === '') return '—';
  const d = dayjs(val);
  if (!d.isValid()) return String(val);
  return withTime ? d.format('YYYY-MM-DD HH:mm') : d.format('YYYY-MM-DD');
}

function payStatusLabel() {
  const st = info.value.payStatus;
  if (st === 'paid') return t('kcg.purchaseCenter.detail.paid');
  if (st === 'partial' || pendingPay.value > 0 && Number(info.value.paidAmount || 0) > 0) {
    return t('kcg.purchaseCenter.detail.partiallyPaid');
  }
  return t('kcg.purchaseCenter.detail.unpaid');
}

const shipmentStatusKeys: Record<string, string> = {
  pending: 'shipPending',
  toShip: 'shipPending',
  shipped: 'shipShipped',
  shipping: 'shipInTransit',
  in_transit: 'shipInTransit',
  arrived: 'shipArrived',
  done: 'shipArrived',
};
const receivingStatusKeys: Record<string, string> = {
  pending: 'receivePending',
  partial: 'receivePartial',
  received: 'receiveReceived',
  done: 'receiveDone',
};
const qualityStatusKeys: Record<string, string> = {
  pending: 'qualityPending',
  passed: 'qualityPassed',
  qualified: 'qualityPassed',
  failed: 'qualityFailed',
  rejected: 'qualityFailed',
};
function statusText(value: unknown, keys: Record<string, string>) {
  const raw = String(value ?? '').trim();
  if (!raw) return '—';
  const key = keys[raw];
  return key ? t(`kcg.purchaseCenter.detail.${key}`) : raw;
}

function payMethodText(value: unknown) {
  const raw = String(value ?? '').trim();
  const key = payMethodKeys[raw];
  return key ? t(`kcg.purchaseCenter.detail.${key}`) : raw || '—';
}

async function init(data: Recordable) {
  info.value = { ...(data?.record || {}) };
  tableItem.value = [];
  tableStore.value = [];
  tablePay.value = [];
  tableAttach.value = [];
  tableLog.value = [];
  const id = data?.id || info.value.id;
  if (!id) return;
  try {
    const res = await getInfo(id);
    const detail = res?.data || res || {};
    info.value = { ...info.value, ...detail, id: detail.id || id };
    tableItem.value = detail.tableItem || [];
    tableStore.value = detail.tableStore || [];
    tablePay.value = detail.tablePay || [];
    tableAttach.value = detail.tableAttach || [];
    attachFileList.value = toUploadList(tableAttach.value);
    tableLog.value = detail.tableLog || [];
    if (data?.autoEdit) setTimeout(() => openEdit(), 300);
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.purchaseCenter.detail.loadFailed'));
  }
}

/** 查看页展示「订单补货」：已关闭除外（后端补货不限制原单状态） */
const canReplenish = computed(() => {
  const id = info.value.id || info.value.f_id;
  const st = String(info.value.poStatus || '');
  return !!id && st !== 'closed';
});
// 后端 update 仅允许草稿；编辑/保存草稿按钮与之一致
const isDraft = computed(() => info.value.poStatus === 'draft');
const hasStore = computed(() => tableStore.value.length > 0);
const hasPay = computed(() => tablePay.value.length > 0 || Number(info.value.paidAmount || 0) > 0);
const hasAttach = computed(() => tableAttach.value.length > 0);
const hasLogistics = computed(() =>
  Boolean(
    info.value.shipStatus || info.value.currentNode || info.value.shipDate || info.value.carrier ||
    info.value.trackingNo || info.value.domesticTrackingNo,
  ),
);
const hasFees = computed(() =>
  ['supplierDiscount', 'domesticPickupFee', 'domesticShipFee', 'insuranceFee', 'otherFee']
    .some((k) => Number(info.value[k] || 0) !== 0),
);
const editing = ref(false);
const editForm = ref<Recordable>({});
// 规则：附件用平台上传组件；编辑态与 tableAttach 双向转换后随草稿一起保存
const attachFileList = ref<any[]>([]);
function openEdit() {
  if (!isDraft.value) return createMessage.warning(t('kcg.purchaseCenter.detail.draftOnlyEdit'));
  editForm.value = {
    supplierName: info.value.supplierName || '',
    supplierCode: info.value.supplierCode || '',
    buyerName: info.value.buyerName || '',
    warehouse: info.value.warehouse || info.value.consolWarehouse || undefined,
    consolWarehouse: info.value.consolWarehouse || info.value.warehouse || undefined,
    domesticWarehouseId: info.value.domesticWarehouseId || '',
    payMethod: info.value.payMethod || undefined,
    currency: info.value.currency || 'CNY',
    expectArriveDate: info.value.expectArriveDate || undefined,
    remark: info.value.remark || '',
    supplierDiscount: Number(info.value.supplierDiscount || 0),
    domesticPickupFee: Number(info.value.domesticPickupFee || 0),
    domesticShipFee: Number(info.value.domesticShipFee || 0),
    insuranceFee: Number(info.value.insuranceFee || 0),
    otherFee: Number(info.value.otherFee || 0),
  };
  attachFileList.value = toUploadList(tableAttach.value);
  editing.value = true;
}
function cancelEdit() {
  editing.value = false;
  reloadDetail();
}
/** 进入编辑前先把当前详情灌进 editForm（底部「保存草稿」未点编辑时也能直接存） */
function ensureEditForm() {
  // 编辑中表单/附件已是用户最新输入，不要覆盖
  if (editing.value) return;
  editForm.value = {
    supplierName: info.value.supplierName || '',
    supplierCode: info.value.supplierCode || '',
    buyerName: info.value.buyerName || '',
    warehouse: info.value.consolWarehouse || info.value.warehouse || undefined,
    consolWarehouse: info.value.consolWarehouse || info.value.warehouse || undefined,
    domesticWarehouseId: info.value.domesticWarehouseId || '',
    payMethod: info.value.payMethod || undefined,
    currency: 'CNY',
    expectArriveDate: info.value.expectArriveDate || undefined,
    remark: info.value.remark || '',
    supplierDiscount: Number(info.value.supplierDiscount || 0),
    domesticPickupFee: Number(info.value.domesticPickupFee || 0),
    domesticShipFee: Number(info.value.domesticShipFee || 0),
    insuranceFee: Number(info.value.insuranceFee || 0),
    otherFee: Number(info.value.otherFee || 0),
  };
  attachFileList.value = toUploadList(tableAttach.value);
}

/** 保存草稿：业务字段 + 附件 + 备注，状态保持 draft */
async function saveDraft() {
  if (!isDraft.value) return createMessage.warning(t('kcg.purchaseCenter.detail.draftOnlySave'));
  ensureEditForm();
  try {
    acting.value = true;
    const items = tableItem.value.map((r: Recordable) => ({
      ...r,
      // 数量/单价沿用原值，不允许前端改写
      lineAmount: Number(r.qty || 0) * Number(r.unitPrice || 0),
      targetWarehouse: editForm.value.consolWarehouse || editForm.value.warehouse || r.targetWarehouse,
    }));
    const attaches = fromUploadList(attachFileList.value);
    await update({
      id: info.value.id,
      ...info.value,
      ...editForm.value,
      poStatus: 'draft',
      tableItem: items,
      tableStore: tableStore.value,
      tablePay: tablePay.value,
      tableAttach: attaches,
    });
    createMessage.success(t('kcg.purchaseCenter.detail.saveSuccess'));
    editing.value = false;
    await reloadDetail();
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.purchaseCenter.detail.saveFailed'));
  } finally {
    acting.value = false;
  }
}

async function reloadDetail() {
  const id = info.value.id;
  if (!id) return;
  const res = await getInfo(id);
  const detail = res?.data || res || {};
  info.value = { ...info.value, ...detail, id: detail.id || id };
  tableItem.value = detail.tableItem || [];
  tableStore.value = detail.tableStore || [];
  tablePay.value = detail.tablePay || [];
  tableAttach.value = detail.tableAttach || [];
  attachFileList.value = toUploadList(tableAttach.value);
  tableLog.value = detail.tableLog || [];
  emit('changed', { id, ...info.value });
}

function runAction(title: string, content: string, api: () => Promise<any>, okMsg: string) {
  createConfirm({
    iconType: 'warning',
    title,
    content,
    onOk: async () => {
      acting.value = true;
      try {
        await api();
        createMessage.success(okMsg);
        await reloadDetail();
      } catch (e: any) {
        createMessage.error(e?.message || t('kcg.purchaseCenter.detail.operationFailed'));
        throw e;
      } finally {
        acting.value = false;
      }
    },
  });
}

function onReplenish() {
  if (!canReplenish.value) {
    createMessage.warning(t('kcg.purchaseCenter.detail.closedCannotReplenish'));
    return;
  }
  emit('replenish', { id: info.value.id || info.value.f_id, ...info.value });
}

/** 打印/导出共用一份完整单据版式（A4），数据取当前详情 */
function printPayload() {
  return {
    info: info.value,
    items: tableItem.value,
    stores: tableStore.value,
    pays: tablePay.value,
    attaches: tableAttach.value,
    logs: tableLog.value,
  };
}

function onExport() {
  printPurchaseOrder(printPayload(), { pdf: true });
  createMessage.info(t('kcg.purchaseCenter.detail.exportHint'));
}

function onPrint() {
  printPurchaseOrder(printPayload());
}

function onViewLogistics() {
  const el = document.getElementById('pc-logistics');
  el?.scrollIntoView({ behavior: 'smooth' });
}

function onSubmit() {
  runAction(t('kcg.purchaseCenter.detail.submit'), t('kcg.purchaseCenter.detail.submitConfirm', { poNo: info.value.poNo || '' }), () => submitApprove(info.value.id), t('kcg.purchaseCenter.detail.submitted'));
}
function onApprove() {
  runAction(t('kcg.purchaseCenter.detail.approve'), t('kcg.purchaseCenter.detail.approveConfirm', { poNo: info.value.poNo || '' }), () => approvePass(info.value.id), t('kcg.purchaseCenter.detail.approved'));
}
function onInvalidate() {
  runAction(t('kcg.purchaseCenter.detail.void'), t('kcg.purchaseCenter.detail.voidConfirm', { poNo: info.value.poNo || '' }), () => invalidate(info.value.id), t('kcg.purchaseCenter.detail.voided'));
}
function onShip() {
  flowRef.value?.openShipModal(info.value);
}
function onArriveDomestic() {
  runAction(t('kcg.purchaseCenter.detail.confirmDomesticArrival'), t('kcg.purchaseCenter.detail.arrivalConfirm'), () => markArriveDomestic(info.value.id), t('kcg.purchaseCenter.detail.domesticArrived'));
}
function onArrive() {
  runAction(t('kcg.purchaseCenter.detail.confirmArrival'), t('kcg.purchaseCenter.detail.arrivalConfirm'), () => markArrive(info.value.id), t('kcg.purchaseCenter.detail.arrived'));
}
function onReceive() {
  receiveRef.value?.openReceiveModal(info.value);
}

/** 已到国内仓/待收货时，详情页右上角出现「创建国内收货单」入口 */
const canCreateReceipt = computed(() => {
  const st = String(info.value.poStatus || '');
  return ['domesticArrived', 'toReceive', 'partial'].includes(st);
});

const receipts = computed<any[]>(() => {
  const rows = info.value.receipts || info.value.tableReceipt || [];
  return Array.isArray(rows) ? rows : [];
});

function openReceipt() {
  receiveRef.value?.openReceiveModal(info.value);
}

function goReceipt(row: any) {
  const id = row?.id || row?.f_id;
  if (id) emit('openReceipt', { id, row });
}

function goReceiptList() {
  emit('openReceiptList');
}
async function onReceiveDone() {
  await reloadDetail();
  emit('changed');
}
async function onFlowDone() {
  await reloadDetail();
  emit('changed');
}

/** 返回列表（保留左侧菜单的子页面切换） */
function goBack() {
  emit('back');
}

onMounted(() => {
  loadWarehouseOptions();
  init({ id: props.id, record: props.record || {}, autoEdit: props.autoEdit });
});
watch(
  () => [props.id, props.autoEdit] as const,
  () => init({ id: props.id, record: props.record || {}, autoEdit: props.autoEdit }),
);
</script>

<template>
  <div class="pc-subpage">
    <div class="pc-subpage-bar">
      <a-button @click="goBack">{{ t('kcg.purchaseCenter.detail.back') }}</a-button>
      <span class="pc-subpage-title">{{ editing ? t('kcg.purchaseCenter.detail.editTitle') : title }}</span>
    </div>
    <div class="pd">
      <div class="pd-scroll">
      <div class="pd-head">
        <div>
          <div class="pd-po-row">
            <span class="pd-po">{{ info.poNo || '—' }}</span>
            <a-tag color="purple">{{ translatedLabel(info.purchaseType, purchaseTypeKeys, 'list', PURCHASE_TYPE_OPTIONS) }}</a-tag>
            <a-tag>{{ translatedLabel(info.poScene, sceneKeys, 'list', PO_SCENE_OPTIONS) }}</a-tag>
            <a-tag :color="purchaseStatus.color">{{ purchaseStatus.label }}</a-tag>
          </div>
          <div class="pd-meta">
            {{ t('kcg.purchaseCenter.detail.createdAt') }} {{ fmt(info.creatorTime, true) }}　{{ t('kcg.purchaseCenter.detail.updatedAt') }} {{ fmt(info.lastModifyTime, true) }}
          </div>
        </div>
        <div class="pd-actions">
          <template v-if="!editing">
            <a-button v-if="isDraft" type="primary" @click="openEdit">{{ t('kcg.purchaseCenter.detail.edit') }}</a-button>
          </template>
          <template v-else>
            <a-button @click="cancelEdit">{{ t('kcg.purchaseCenter.detail.cancel') }}</a-button>
            <a-button type="primary" :loading="acting" @click="saveDraft">{{ t('kcg.purchaseCenter.detail.saveDraft') }}</a-button>
          </template>
          <a-button @click="onExport">{{ t('kcg.purchaseCenter.detail.exportPdf') }}</a-button>
          <a-button @click="onPrint">{{ t('kcg.purchaseCenter.detail.printReceipt') }}</a-button>
          <a-button v-if="canReplenish" type="primary" class="pd-green" :loading="acting" @click="onReplenish">
            + {{ t('kcg.purchaseCenter.detail.replenish') }}
          </a-button>
        </div>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.basic') }}</div>
        <a-row :gutter="[12, 14]">
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.poNo') }}</span><span class="v link">{{ info.poNo || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.scene') }}</span><span class="v">{{ translatedLabel(info.poScene, sceneKeys, 'list', PO_SCENE_OPTIONS) }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.orderDate') }}</span><span class="v">{{ fmt(info.orderDate) }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.currency') }}</span><span class="v">CNY</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.paymentTerms') }}</span><span class="v"><a-select v-if="editing" v-model:value="editForm.payMethod" :options="payMethodOptions" allow-clear style="width:100%" /><template v-else>{{ payMethodText(info.payMethod) }}</template></span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.purchaseType') }}</span><span class="v">{{ translatedLabel(info.purchaseType, purchaseTypeKeys, 'list', PURCHASE_TYPE_OPTIONS) }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.orderStatus') }}</span><span class="v"><a-tag :color="purchaseStatus.color">{{ purchaseStatus.label }}</a-tag></span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.sourceNo') }}</span><span class="v link">{{ info.sourceNo || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.originPoNo') }}</span><span class="v link">{{ info.originPoNo || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.buyer') }}</span><span class="v"><a-input v-if="editing" v-model:value="editForm.buyerName" /><template v-else>{{ info.buyerName || '—' }}</template></span></a-col>
          <a-col :span="6">
            <span class="k">{{ t('kcg.purchaseCenter.detail.warehouse') }}</span>
            <span class="v">
              <a-select
                v-if="editing"
                v-model:value="editForm.consolWarehouse"
                :options="domesticWhOptions"
                allow-clear
                :placeholder="t('kcg.purchaseCenter.detail.receivingWarehouse')"
                style="width: 100%"
                @change="onDomesticWhChange"
              />
              <template v-else>{{ info.consolWarehouse || info.warehouse || '—' }}</template>
            </span>
          </a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.expectedArrival') }}</span><span class="v">{{ fmt(info.expectArriveDate) }}</span></a-col>
          <a-col :span="12"><span class="k">{{ t('kcg.purchaseCenter.detail.purchaseNotes') }}</span><span class="v"><a-textarea v-if="editing" v-model:value="editForm.remark" :rows="2" /><template v-else>{{ info.remark || '—' }}</template></span></a-col>
        </a-row>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.supplier') }}</div>
        <a-row :gutter="[12, 14]">
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.supplierCode') }}</span><span class="v">{{ info.supplierCode || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.supplierName') }}</span><span class="v"><a-input v-if="editing" v-model:value="editForm.supplierName" /><template v-else>{{ info.supplierName || '—' }}</template></span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.cooperationStatus') }}</span><span class="v"><a-tag color="success">{{ t('kcg.purchaseCenter.detail.active') }}</a-tag></span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.contract') }}</span><span class="v link">{{ info.contractNo || info.contractFiles || '—' }}</span></a-col>
        </a-row>
      </div>

      <div v-if="hasStore" class="pd-card">
        <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.storeDemand') }}</div>
        <div class="pd-summary">
          <div class="tone-purple"><b>{{ storeSummary.stores }}</b><span>{{ t('kcg.purchaseCenter.detail.storeCount') }}</span></div>
          <div class="tone-green"><b>{{ storeSummary.sos }}</b><span>{{ t('kcg.purchaseCenter.detail.salesOrderCount') }}</span></div>
          <div class="tone-orange"><b>{{ storeSummary.qty }}</b><span>{{ t('kcg.purchaseCenter.detail.demandQuantity') }}</span></div>
        </div>
        <a-table
          size="small"
          row-key="id"
          :pagination="false"
          :data-source="tableStore"
          :columns="[
            { title: t('kcg.purchaseCenter.detail.customerStore'), dataIndex: 'storeName' },
            { title: t('kcg.purchaseCenter.detail.region'), dataIndex: 'storeRegion', width: 100 },
            { title: t('kcg.purchaseCenter.detail.demandType'), dataIndex: 'demandType', width: 110 },
            { title: t('kcg.purchaseCenter.detail.relatedOrderNo'), dataIndex: 'relatedSoNo', width: 150 },
            { title: t('kcg.purchaseCenter.detail.quantity'), dataIndex: 'demandQty', width: 100 },
            { title: t('kcg.purchaseCenter.detail.plannedWarehouse'), dataIndex: 'allocWarehouse', width: 140 },
            { title: t('kcg.purchaseCenter.detail.remark'), dataIndex: 'lineRemark' },
          ]"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.dataIndex === 'storeName'">
              {{ record.customerName ? `${record.customerName} / ` : '' }}{{ record.storeName || '—' }}
            </template>
            <template v-else-if="column.dataIndex === 'demandType'">
              {{ translatedLabel(record.demandType, demandTypeKeys, 'detail', DEMAND_TYPE_OPTIONS) }}
            </template>
            <template v-else-if="column.dataIndex === 'relatedSoNo'">
              <span class="link">{{ record.relatedSoNo || '—' }}</span>
            </template>
          </template>
        </a-table>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.items') }}</div>
        <div class="pd-item-toolbar">
          <a-input
            v-model:value="itemKeyword"
            allow-clear
            :placeholder="t('kcg.purchaseCenter.detail.searchItemsPlaceholder')"
            style="max-width: 320px"
            @press-enter="onItemSearch"
            @change="onItemSearch"
          >
            <template #prefix><SearchOutlined /></template>
          </a-input>
          <span class="pd-item-count">{{ t('kcg.purchaseCenter.detail.itemsCount', { count: filteredItems.length }) }}</span>
        </div>
        <a-table
          size="small"
          row-key="id"
          :pagination="false"
          :scroll="{ x: 1100 }"
          :data-source="pagedItems"
          :columns="itemColumns"
        >
          <template #bodyCell="{ column, record }">
            <!-- 规则：采购数量、单价只读，编辑态也不可改 -->
            <template v-if="column.dataIndex === 'qty'">{{ record.qty }}</template>
            <template v-else-if="column.dataIndex === 'unitPrice'">{{ money(record.unitPrice) }}</template>
            <template v-else-if="column.dataIndex === 'lineAmount'">
              {{ money(Number(record.qty || 0) * Number(record.unitPrice || 0)) }}
            </template>
            <template v-else-if="column.dataIndex === 'targetWarehouse'">
              {{ record.targetWarehouse || info.consolWarehouse || info.warehouse || '—' }}
            </template>
            <template v-else-if="column.dataIndex === 'unifiedIngredient'">
              <template v-if="hasIngredient(record)">
                <a-tag color="success">{{ t('kcg.purchaseCenter.detail.hasIngredient') }}</a-tag>
                <template v-if="ingredientFiles(record).length">
                  <a-button
                    v-for="(f, fi) in ingredientFiles(record)"
                    :key="fi"
                    type="link"
                    size="small"
                    @click="openPreview(f)"
                  >
                    {{ ingredientFiles(record).length > 1 ? t('kcg.purchaseCenter.detail.previewNumber', { number: fi + 1 }) : t('kcg.purchaseCenter.detail.preview') }}
                  </a-button>
                </template>
                <a
                  v-else-if="ingredientUrl(record)"
                  :href="ingredientUrl(record)"
                  target="_blank"
                  style="margin-left: 6px"
                >{{ t('kcg.purchaseCenter.detail.preview') }}</a>
              </template>
              <a-tag v-else color="error">{{ t('kcg.purchaseCenter.detail.missingIngredient') }}</a-tag>
            </template>
          </template>
        </a-table>
        <a-modal v-model:open="previewVisible" :title="previewFile.name || t('kcg.purchaseCenter.detail.ingredientPreview')" :footer="null" width="860px" destroyOnClose>
          <div style="text-align: center">
            <img v-if="previewFile.url && isImage(previewFile.url)" :src="previewFile.url" style="max-width: 100%; border-radius: 8px" />
            <iframe v-else-if="previewFile.url" :src="previewFile.url" style="width: 100%; height: 70vh; border: 0; border-radius: 8px" />
            <div v-else style="color: #999">{{ t('kcg.purchaseCenter.detail.noPreviewFile') }}</div>
            <div style="margin-top: 12px">
              <a-button type="link" :href="previewFile.url" target="_blank">{{ t('kcg.purchaseCenter.detail.openOrDownload') }}</a-button>
            </div>
          </div>
        </a-modal>
        <div class="pd-item-foot">
          {{ t('kcg.purchaseCenter.detail.filteredItemSummary', { count: filteredItems.length, pageCount: pagedItems.length, quantity: info.totalQty || 0 }) }}，{{ t('kcg.purchaseCenter.detail.amount') }}
          <b>{{ money(info.goodsAmount ?? info.totalAmount) }}</b>
        </div>
        <div class="pd-item-pagebar">
          <a-pagination
            v-model:current="itemPage"
            v-model:page-size="itemPageSize"
            :total="filteredItems.length"
            show-size-changer
            :page-size-options="['10', '20', '50']"
            size="small"
            @change="onItemPageChange"
          />
        </div>
      </div>

      <div v-if="hasFees || hasPay || editing" class="pd-card">
        <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.fees') }} <span v-if="editing" style="font-size:12px;color:#8b93a7;font-weight:400">{{ t('kcg.purchaseCenter.detail.feeEditHint') }}</span></div>
        <div v-if="editing" class="pd-fee-grid">
          <div>
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.supplierDiscount') }}</span><a-input-number v-model:value="editForm.supplierDiscount" :min="0" style="width:140px" /></div>
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.pickupFee') }}</span><a-input-number v-model:value="editForm.domesticPickupFee" :min="0" style="width:140px" /></div>
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.domesticFreight') }}</span><a-input-number v-model:value="editForm.domesticShipFee" :min="0" style="width:140px" /></div>
          </div>
          <div>
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.insurance') }}</span><a-input-number v-model:value="editForm.insuranceFee" :min="0" style="width:140px" /></div>
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.otherFees') }}</span><a-input-number v-model:value="editForm.otherFee" :min="0" style="width:140px" /></div>
          </div>
          <div class="pd-fee-pay">
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.paidAmount') }}</span><b>{{ money(info.paidAmount) }}</b></div>
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.pendingAmount') }}</span><b>{{ money(pendingPay) }}</b></div>
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.paymentStatus') }}</span><a-tag color="orange">{{ payStatusLabel() }}</a-tag></div>
            <div class="pd-note">{{ t('kcg.purchaseCenter.detail.paymentReadOnlyHint') }}</div>
          </div>
        </div>
        <div v-else class="pd-fee-grid">
          <div>
            <div v-for="row in feeRows.slice(0, 5)" :key="row.label" class="pd-fee-row">
              <span>{{ row.label }}</span>
              <span :class="{ neg: row.neg }">{{ row.neg && Number(row.value || 0) > 0 ? '-' : '' }}{{ money(row.value || 0) }}</span>
            </div>
          </div>
          <div>
            <div v-for="row in feeRows.slice(5)" :key="row.label" class="pd-fee-row">
              <span>{{ row.label }}</span>
              <span>{{ money(row.value || 0) }}</span>
            </div>
            <div class="pd-fee-total">
              <span>{{ t('kcg.purchaseCenter.detail.totalAmount') }}</span>
              <b>{{ money(info.totalAmount) }}</b>
            </div>
          </div>
          <div class="pd-fee-pay">
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.paidAmount') }}</span><b>{{ money(info.paidAmount) }}</b></div>
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.pendingAmount') }}</span><b>{{ money(pendingPay) }}</b></div>
            <div class="pd-fee-row"><span>{{ t('kcg.purchaseCenter.detail.paymentStatus') }}</span><a-tag color="orange">{{ payStatusLabel() }}</a-tag></div>
            <div class="pd-note">{{ t('kcg.purchaseCenter.detail.feeEstimateHint') }}</div>
          </div>
        </div>
      </div>

      <div v-if="hasPay" class="pd-card">
        <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.payments') }}</div>
        <a-table
          size="small"
          row-key="id"
          :pagination="false"
          :data-source="tablePay"
          :locale="{ emptyText: t('kcg.purchaseCenter.detail.noPayments') }"
          :columns="[
            { title: t('kcg.purchaseCenter.detail.paymentNo'), dataIndex: 'payNo' },
            { title: t('kcg.purchaseCenter.detail.paymentDate'), dataIndex: 'payDate', width: 120 },
            { title: t('kcg.purchaseCenter.detail.type'), dataIndex: 'payType', width: 100 },
            { title: t('kcg.purchaseCenter.detail.paymentAmount'), dataIndex: 'payAmount', width: 110 },
            { title: t('kcg.purchaseCenter.detail.currency'), dataIndex: 'currency', width: 80 },
            { title: t('kcg.purchaseCenter.detail.method'), dataIndex: 'payMethod', width: 110 },
            { title: t('kcg.purchaseCenter.detail.paymentStatus'), dataIndex: 'payStatus', width: 90 },
            { title: t('kcg.purchaseCenter.detail.voucher'), dataIndex: 'voucherFile' },
          ]"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.dataIndex === 'payNo'"><span class="link">{{ record.payNo || '—' }}</span></template>
            <template v-else-if="column.dataIndex === 'payDate'">{{ fmt(record.payDate) }}</template>
            <template v-else-if="column.dataIndex === 'payAmount'">{{ money(record.payAmount) }}</template>
            <template v-else-if="column.dataIndex === 'payStatus'">
              <a-tag :color="record.payStatus === 'paid' ? 'success' : 'default'">{{ record.payStatus === 'paid' ? t('kcg.purchaseCenter.detail.paid') : record.payStatus === 'partial' ? t('kcg.purchaseCenter.detail.partiallyPaid') : (record.payStatus || '—') }}</a-tag>
            </template>
          </template>
        </a-table>
      </div>

      <div v-if="hasLogistics" id="pc-logistics" class="pd-card">
        <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.logistics') }}</div>
        <div class="pd-logi-group-title">{{ t('kcg.purchaseCenter.detail.domesticShipping') }}</div>
        <a-row :gutter="[12, 14]">
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.shipmentStatus') }}</span><span class="v"><a-tag color="success">{{ statusText(info.shipStatus, shipmentStatusKeys) }}</a-tag></span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.supplierShipDate') }}</span><span class="v">{{ fmt(info.shipDate) }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.trackingNo') }}</span><span class="v link">{{ info.domesticTrackingNo || info.trackingNo || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.carrier') }}</span><span class="v">{{ info.carrier || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.receivingWarehouse') }}</span><span class="v">{{ info.consolWarehouse || info.warehouse || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">{{ t('kcg.purchaseCenter.detail.currentNode') }}</span><span class="v"><a-tag color="purple">{{ info.currentNode || '—' }}</a-tag></span></a-col>
        </a-row>
        <div class="pd-steps">
          <div
            v-for="(s, idx) in logisticsSteps"
            :key="s.key"
            class="pd-step"
            :class="{ done: s.done, active: s.active }"
          >
            <div class="dot" />
            <div class="pd-step-label">{{ s.label }}</div>
          </div>
        </div>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.receiving') }}</div>
        <div class="pd-receive">
          <div class="pd-receive-left">
            <a-row :gutter="[12, 14]">
              <a-col :span="12"><span class="k">{{ t('kcg.purchaseCenter.detail.receiveStatus') }}</span><span class="v"><a-tag color="orange">{{ statusText(info.receiveStatus || 'pending', receivingStatusKeys) }}</a-tag></span></a-col>
              <a-col :span="12"><span class="k">{{ t('kcg.purchaseCenter.detail.warehouse') }}</span><span class="v">{{ info.consolWarehouse || info.warehouse || '—' }}</span></a-col>
              <a-col :span="12"><span class="k">{{ t('kcg.purchaseCenter.detail.expectedDate') }}</span><span class="v">{{ fmt(info.estInboundDate || info.expectArriveDate) }}</span></a-col>
              <a-col :span="12"><span class="k">{{ t('kcg.purchaseCenter.detail.expectedQuantity') }}</span><span class="v">{{ info.expectQty ?? info.totalQty ?? 0 }}</span></a-col>
              <a-col :span="12"><span class="k">{{ t('kcg.purchaseCenter.detail.receivedQuantity') }}</span><span class="v">{{ info.receivedQtyTotal ?? 0 }}</span></a-col>
              <a-col :span="12"><span class="k">{{ t('kcg.purchaseCenter.detail.difference') }}</span><span class="v">{{ info.diffQty ?? 0 }}</span></a-col>
              <a-col :span="12"><span class="k">{{ t('kcg.purchaseCenter.detail.inspectionStatus') }}</span><span class="v">{{ statusText(info.qcStatus || 'pending', qualityStatusKeys) }}</span></a-col>
              <a-col :span="12"><span class="k">{{ t('kcg.purchaseCenter.detail.inspectionNotes') }}</span><span class="v">{{ info.qcRemark || t('kcg.purchaseCenter.detail.noExceptions') }}</span></a-col>
            </a-row>
          </div>
          <div class="pd-receive-right">
            <template v-if="canCreateReceipt">
              <div class="pd-receive-cta">
                <div class="pd-receive-cta-text">
              {{ t('kcg.purchaseCenter.detail.receiptReadyHint') }}
                </div>
                <a-button type="primary" class="pd-cta-btn" @click="openReceipt">
                  {{ t('kcg.purchaseCenter.detail.createReceipt') }}
                </a-button>
              </div>
            </template>
            <template v-else-if="receipts.length">
              <div class="pd-receipt-list">
                <div class="pd-receipt-head">
                  {{ t('kcg.purchaseCenter.detail.receiptCount', { count: receipts.length }) }}
                  <a class="pd-link" @click="goReceiptList">{{ t('kcg.purchaseCenter.detail.viewAll') }}</a>
                </div>
                <div v-for="(r, i) in receipts.slice(0, 3)" :key="i" class="pd-receipt-row">
                  <span class="pd-receipt-no">{{ r.receiptNo || r.id || '-' }}</span>
                  <span class="pd-receipt-qty">{{ t('kcg.purchaseCenter.detail.actualReceived', { count: r.receivedQty ?? 0 }) }}</span>
                  <a class="pd-link" @click="goReceipt(r)">{{ t('kcg.purchaseCenter.detail.view') }}</a>
                </div>
              </div>
            </template>
            <template v-else>
              <div class="pd-receive-placeholder">{{ t('kcg.purchaseCenter.detail.receiptHint') }}</div>
            </template>
          </div>
        </div>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.approvals') }}</div>
        <a-steps progress-dot :current="Math.max(0, tableLog.length - 1)" size="small">
          <a-step
            v-for="log in tableLog"
            :key="log.id"
            :title="logTypeKeys[log.logType] ? t(`kcg.purchaseCenter.detail.${logTypeKeys[log.logType]}`) : LOG_TYPE_LABELS[log.logType] || log.logType"
            :description="`${fmt(log.logDate, true)} ${log.logUser || ''} ${log.logRemark || ''}`"
          />
        </a-steps>
        <div v-if="!tableLog.length" class="pd-empty">{{ t('kcg.purchaseCenter.detail.noApprovalSteps') }}</div>
      </div>

      <div class="pd-card">
        <div class="pd-attach-grid">
          <div>
            <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.attachmentsNotes') }}</div>
            <!-- 编辑态：可上传/删除附件；查看态：只读列表 -->
            <div v-if="editing" class="pd-upload-wrap">
              <kingcmaioa-upload-file
                v-model:value="attachFileList"
                show-type="dragger"
                :limit="10"
                :file-size="20"
                size-unit="MB"
                accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.zip"
                :tip-text="t('kcg.purchaseCenter.detail.uploadTip')"
              />
            </div>
            <a-table
              v-else
              size="small"
              row-key="id"
              :pagination="false"
              :data-source="tableAttach"
              :locale="{ emptyText: t('kcg.purchaseCenter.detail.noAttachments') }"
              :columns="[
                { title: t('kcg.purchaseCenter.detail.fileName'), dataIndex: 'fileName' },
                { title: t('kcg.purchaseCenter.detail.fileType'), dataIndex: 'fileType', width: 90 },
                { title: t('kcg.purchaseCenter.detail.uploadedBy'), dataIndex: 'uploader', width: 90 },
                { title: t('kcg.purchaseCenter.detail.uploadedAt'), dataIndex: 'uploadTime', width: 140 },
                { title: t('kcg.purchaseCenter.detail.actions'), key: 'op', width: 110 },
              ]"
            >
              <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'uploadTime'">{{ fmt(record.uploadTime, true) }}</template>
                <template v-else-if="column.key === 'op'">
                  <template v-if="record.fileUrl">
                    <a :href="record.fileUrl" target="_blank">{{ t('kcg.purchaseCenter.detail.preview') }}</a>
                    <a :href="record.fileUrl" target="_blank" style="margin-left: 8px">{{ t('kcg.purchaseCenter.detail.download') }}</a>
                  </template>
                  <span v-else>—</span>
                </template>
              </template>
            </a-table>
          </div>
          <div>
            <div class="pd-card-title">{{ t('kcg.purchaseCenter.detail.notes') }}</div>
            <a-textarea
              v-if="editing"
              v-model:value="editForm.remark"
              :rows="5"
              :placeholder="t('kcg.purchaseCenter.detail.purchaseNotesPlaceholder')"
              allow-clear
            />
            <div v-else class="pd-remark-box">{{ info.remark || '—' }}</div>
          </div>
        </div>
      </div>
      </div>

      <div class="pd-bottom">
        <a-button @click="goBack">{{ t('kcg.purchaseCenter.detail.close') }}</a-button>
        <div class="pd-bottom-right">
          <a-button v-if="isDraft" type="primary" class="pd-primary" :loading="acting" @click="saveDraft">
            {{ t('kcg.purchaseCenter.detail.saveDraft') }}
          </a-button>
          <a-button v-if="info.poStatus === 'draft'" type="primary" class="pd-primary" :loading="acting" @click="onSubmit">
            {{ t('kcg.purchaseCenter.detail.submit') }}
          </a-button>
          <a-button v-if="info.poStatus === 'approving'" type="primary" class="pd-primary" :loading="acting" @click="onApprove">
            {{ t('kcg.purchaseCenter.detail.approve') }}
          </a-button>
          <a-button
            v-if="info.poStatus === 'draft' || info.poStatus === 'approving'"
            danger
            :loading="acting"
            @click="onInvalidate"
          >
            {{ t('kcg.purchaseCenter.detail.void') }}
          </a-button>
          <a-button v-if="info.poStatus === 'toShip'" type="primary" class="pd-primary" :loading="acting" @click="onShip">
            {{ t('kcg.purchaseCenter.list.confirmShip') }}
          </a-button>
          <a-button
            v-if="info.poStatus === 'shipping'"
            type="primary"
            class="pd-primary"
            :loading="acting"
            @click="onArriveDomestic"
          >
            {{ t('kcg.purchaseCenter.detail.confirmDomesticArrival') }}
          </a-button>
          <a-button
            v-if="info.poStatus === 'toReceive' || info.poStatus === 'partial' || info.poStatus === 'domesticArrived'"
            type="primary"
            class="pd-primary"
            :loading="acting"
            @click="onReceive"
          >
            {{ t('kcg.purchaseCenter.detail.confirmReceive') }}
          </a-button>
          <a-button @click="onExport">{{ t('kcg.purchaseCenter.detail.exportPdf') }}</a-button>
          <a-button @click="onPrint">{{ t('kcg.purchaseCenter.detail.printReceipt') }}</a-button>
          <a-button @click="onViewLogistics">{{ t('kcg.purchaseCenter.detail.viewLogistics') }}</a-button>
          <div v-if="canReplenish" class="pd-replenish">
            <a-button type="primary" class="pd-green" :loading="acting" @click="onReplenish">{{ t('kcg.purchaseCenter.detail.replenish') }}</a-button>
            <div class="pd-replenish-tip">{{ t('kcg.purchaseCenter.detail.replenishHint') }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
  <LogisticsFlowModal ref="flowRef" @done="onFlowDone" />
  <ReceiveModal ref="receiveRef" @done="onReceiveDone" />
</template>

<style scoped>
/* 子页面：随内容撑开，由 .app-main 滚动，避免底部裁切 */
.pc-subpage {
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  background: #f5f5f9;
  padding: 16px 16px 28px;
  -webkit-overflow-scrolling: touch;
}
.pc-subpage-bar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
}
.pc-subpage-title {
  font-size: 16px;
  font-weight: 600;
}
.pd-upload-wrap {
  margin-bottom: 8px;
}
.pd-upload-wrap :deep(.ant-upload-drag) {
  border-color: var(--pc-border, #d9d0ff);
  background: #faf9ff;
}
.pd {
  --pc-primary: #7c6bf0;
  --pc-soft: #efeaff;
  --pc-border: #d9d0ff;
  background: #f5f6fa;
}
.pd-scroll {
  /* 不再嵌套 overflow:auto，随 .pc-subpage / .app-main 一起滚 */
  overflow: visible;
  padding: 4px 16px 28px;
}
.pd-head {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  margin-bottom: 12px;
  background: #fff;
  border: 1px solid #e8eaf0;
  border-radius: 8px;
  padding: 16px 18px;
}
.pd-po-row {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px;
}
.pd-po {
  font-size: 22px;
  font-weight: 700;
  color: var(--pc-primary);
  margin-right: 4px;
}
.pd-meta {
  margin-top: 8px;
  color: #9ca3af;
  font-size: 12px;
}
.pd-actions {
  display: flex;
  gap: 8px;
  flex-shrink: 0;
}
.pd-green {
  background: #16a34a !important;
  border-color: #16a34a !important;
}
.pd-primary {
  background: var(--pc-primary) !important;
  border-color: var(--pc-primary) !important;
}
.pd-card {
  background: #fff;
  border: 1px solid #e8eaf0;
  border-radius: 8px;
  padding: 16px 18px;
  margin-bottom: 12px;
}
.pd-card-title {
  font-weight: 700;
  margin-bottom: 14px;
  color: #1f2937;
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 15px;
}
.pd-card-title::before {
  content: '';
  width: 3px;
  height: 14px;
  background: var(--pc-primary);
  border-radius: 2px;
}
.pd-card :deep(.ant-table-thead > tr > th) {
  background: #f8f7fc !important;
}
.k {
  display: block;
  color: #9ca3af;
  font-size: 12px;
  margin-bottom: 4px;
}
.v {
  color: #1f2937;
  font-size: 13px;
}
.link {
  color: var(--pc-primary);
}
.pd-summary {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 12px;
  margin-bottom: 14px;
}
.pd-summary > div {
  border-radius: 8px;
  padding: 12px 14px;
  display: flex;
  flex-direction: column;
  gap: 4px;
}
.pd-summary .tone-purple { background: #efeaff; border: 1px solid #d9d0ff; }
.pd-summary .tone-green { background: #ecfdf5; border: 1px solid #a7f3d0; }
.pd-summary .tone-orange { background: #fff7ed; border: 1px solid #fed7aa; }
.pd-summary b {
  font-size: 22px;
  line-height: 1.1;
}
.tone-purple b { color: #7c6bf0; }
.tone-green b { color: #16a34a; }
.tone-orange b { color: #ea580c; }
.pd-summary span {
  color: #6b7280;
  font-size: 12px;
}
.pd-item-foot {
  margin-top: 10px;
  color: #5b4db8;
  background: var(--pc-soft);
  border: 1px solid var(--pc-border);
  border-radius: 6px;
  padding: 8px 12px;
  font-size: 13px;
}
.pd-item-foot b {
  color: var(--pc-primary);
}
.pd-item-toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 10px;
}
.pd-item-count {
  color: #6b7280;
  font-size: 12px;
}
.pd-item-pagebar {
  display: flex;
  justify-content: flex-end;
  padding: 10px 2px 0;
}
.pd-logi-group-title {
  font-weight: 600;
  color: #374151;
  font-size: 13px;
  margin: 4px 0 10px;
  padding-left: 8px;
  border-left: 3px solid var(--pc-primary);
}
.pd-logi-group-title + .ant-row {
  margin-bottom: 14px;
}
.pd-fee-grid {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  gap: 20px;
}
.pd-fee-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 7px 0;
  color: #4b5563;
  font-size: 13px;
}
.pd-fee-row .neg { color: #dc2626; }
.pd-fee-total {
  display: flex;
  justify-content: space-between;
  margin-top: 8px;
  padding-top: 10px;
  border-top: 1px solid #e5e7eb;
  font-size: 15px;
}
.pd-fee-total b {
  color: var(--pc-primary);
  font-size: 18px;
}
.pd-fee-pay {
  background: #fafafa;
  border: 1px solid #eee;
  border-radius: 8px;
  padding: 12px 14px;
}
.pd-note {
  margin-top: 8px;
  color: #9ca3af;
  font-size: 12px;
  line-height: 1.5;
}
.pd-steps {
  display: flex;
  gap: 0;
  margin-top: 20px;
  padding: 0 8px;
}
.pd-step {
  flex: 1;
  text-align: center;
  color: #9ca3af;
  font-size: 12px;
  position: relative;
}
.pd-step:not(:last-child)::after {
  content: '';
  position: absolute;
  top: 5px;
  left: 50%;
  width: 100%;
  height: 2px;
  background: #e5e7eb;
  z-index: 0;
}
.pd-step .dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: #d1d5db;
  margin: 0 auto 8px;
  position: relative;
  z-index: 1;
}
.pd-step.done { color: var(--pc-primary); }
.pd-step.done .dot { background: var(--pc-primary); }
.pd-step.done:not(:last-child)::after { background: var(--pc-primary); }
.pd-step.active { color: var(--pc-primary); font-weight: 600; }
.pd-step.active .dot {
  background: #fff;
  border: 3px solid var(--pc-primary);
  box-shadow: 0 0 0 3px rgba(124, 107, 240, 0.15);
}
.pd-receive {
  display: grid;
  grid-template-columns: 1.4fr 1fr;
  gap: 16px;
}
.pd-receive-right {
  min-height: 120px;
}
.pd-receive-placeholder {
  height: 100%;
  min-height: 120px;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  padding: 16px;
  background: #f9fafb;
  border: 1px dashed #d1d5db;
  border-radius: 8px;
  color: #6b7280;
  font-size: 13px;
}
.pd-receive-cta {
  height: 100%;
  min-height: 120px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 12px;
  padding: 16px;
  text-align: center;
  background: #faf8ff;
  border: 1px dashed #c9bdf7;
  border-radius: 8px;
}
.pd-receive-cta-text { color: #6b6785; font-size: 13px; line-height: 1.6; }
.pd-cta-btn { background: #6d5ef0 !important; border-color: #6d5ef0 !important; }

.pd-receipt-list { border: 1px solid #ece7f8; border-radius: 8px; overflow: hidden; }
.pd-receipt-head {
  display: flex; align-items: center; justify-content: space-between;
  padding: 9px 12px; background: #faf8ff; font-size: 12.5px; font-weight: 600; color: #4c4763;
}
.pd-receipt-row {
  display: flex; align-items: center; gap: 12px;
  padding: 9px 12px; border-top: 1px solid #f3effc; font-size: 12.5px;
}
.pd-receipt-no { flex: 1; color: #2f2b3d; font-weight: 600; }
.pd-receipt-qty { color: #8d8aa3; }
.pd-link { color: #6d5ef0; cursor: pointer; font-size: 12.5px; }

.pd-attach-grid {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 16px;
}
.pd-remark-box {
  min-height: 140px;
  background: #fafafa;
  border: 1px solid #e8eaf0;
  border-radius: 8px;
  padding: 12px 14px;
  color: #374151;
  font-size: 13px;
  line-height: 1.6;
}
.pd-bottom {
  display: flex;
  gap: 8px;
  align-items: flex-start;
  justify-content: space-between;
  flex-wrap: wrap;
  flex-shrink: 0;
  background: #fff;
  padding: 12px 16px;
  border-top: 1px solid #e8eaf0;
  box-shadow: 0 -2px 8px rgba(15, 23, 42, 0.04);
}
.pd-bottom-right {
  display: flex;
  gap: 8px;
  align-items: flex-start;
  flex-wrap: wrap;
  justify-content: flex-end;
}
.pd-replenish {
  text-align: right;
}
.pd-replenish-tip {
  margin-top: 4px;
  font-size: 12px;
  color: #9ca3af;
  max-width: 240px;
}
.pd-empty {
  color: #9ca3af;
}
</style>

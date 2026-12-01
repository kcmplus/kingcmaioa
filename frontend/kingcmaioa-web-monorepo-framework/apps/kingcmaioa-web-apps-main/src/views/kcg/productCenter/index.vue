<script lang="ts" setup>
import { computed, nextTick, onActivated, onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { SearchOutlined } from '@ant-design/icons-vue';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import { usePopup } from '@kingcmaioa/ui/popup';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import {
  batchDelete,
  batchLinkSupplier,
  del,
  exportData,
  exportTemplate,
  getClueOrders,
  getList,
  getRecycleCapabilities,
  getStoreOrders,
  getSupplierOptions,
  getSupplierQuotes,
  importData,
  moveToRecycleBin,
  restoreFromRecycleBin,
  syncCluePool,
} from '#/api/kcg/productCenter';
import Form from './Form.vue';
import Detail from './Detail.vue';
import VxSelect from './VxSelect.vue';
import KcgListPager from '../_shared/KcgListPager.vue';
import { prepareImageUrls } from '#/utils/kingcmaioa';
import KcgLazyImg from '../_shared/KcgLazyImg.vue';
import {
  BRAND_OPTIONS,
  CATEGORY1_OPTIONS,
  CLUE_SYNC_OPTIONS,
  INGREDIENT_STATUS_OPTIONS,
  KCG_DICT_CODES,
  PRODUCT_AUDIT_STATUS_OPTIONS,
  PRODUCT_STATUS_OPTIONS,
  STOCK_LOCATION_OPTIONS,
  SUPPLIER_DOC_STATUS_OPTIONS,
  firstImageUrl,
  parseImages,
  pickMediaPath,
  labelOf,
  loadDictOptions,
  optionStyleOf,
  withStyleFallback,
  type DictOption,
} from './helper/options';

defineOptions({ name: 'KcgProductCenter' });

const route = useRoute();
const router = useRouter();
const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth([
  'btn_remove',
  'btn_batchRemove',
  'btn_submitAudit',
  'btn_audit',
  'btn_submitSupplierAudit',
  'btn_auditSupplier',
]);

const loading = ref(false);
const list = ref<any[]>([]);
const total = ref(0);
const selectedRowKeys = ref<string[]>([]);
const activeTab = ref('all');
const canPermanentDelete = ref(false);
const canBatchPermanentDelete = ref(false);

/**
  * 顶部标签：状态维度（全部/已启用/已停用）与补货商品库同步维度（已同步/未同步）互斥切换。
 * 每个标签自带维度参数，切到哪个维度就只下发该维度的条件。
 */
const TABS = [
  { key: 'all', label: '全部商品', dim: 'status' },
  { key: 'draft', label: '草稿', dim: 'status' },
  { key: 'enabled', label: '已启用', dim: 'status' },
  { key: 'disabled', label: '已停用', dim: 'status' },
  { key: 'clueSynced', label: '已同步', dim: 'clue' },
  { key: 'clueUnsynced', label: '未同步', dim: 'clue' },
  { key: 'recycle', label: '回收站', dim: 'recycle' },
] as const;
const counts = reactive<Record<string, number>>({
  all: 0, enabled: 0, disabled: 0, clueSynced: 0, clueUnsynced: 0, recycle: 0,
});

const brandOptions = ref<DictOption[]>(withStyleFallback(BRAND_OPTIONS));
const categoryOptions = ref<DictOption[]>(withStyleFallback(CATEGORY1_OPTIONS));
const statusOptions = ref<DictOption[]>(withStyleFallback(PRODUCT_STATUS_OPTIONS));
const ingredientOptions = ref<DictOption[]>(INGREDIENT_STATUS_OPTIONS);
const clueOptions = ref<DictOption[]>(CLUE_SYNC_OPTIONS);
const supplierDocOptions = ref<DictOption[]>(SUPPLIER_DOC_STATUS_OPTIONS);
const stockLocationOptions = ref<DictOption[]>(STOCK_LOCATION_OPTIONS);

const [registerForm, { openPopup: openFormPopup }] = usePopup();
const [registerDetail, { openPopup: openDetailPopup }] = usePopup();
/** 弹层打开时隐藏列表，避免滚到底露出底层表格 */
const formOpen = ref(false);
const detailOpen = ref(false);
const popupOpen = computed(() => formOpen.value || detailOpen.value);
function onFormOpenChange(v: boolean) { formOpen.value = v; }
function onDetailOpenChange(v: boolean) { detailOpen.value = v; }
const [registerLinkModal, { openModal: openLinkModal, closeModal: closeLinkModal }] = useModal();
const [registerBizModal, { openModal: openBizModal }] = useModal();

const supplierOptions = ref<{ label: string; value: string }[]>([]);
const linkForm = reactive({
  supplierId: undefined as string | undefined,
  setAsDefault: false,
});
const linkSubmitting = ref(false);
const importInput = ref<HTMLInputElement | null>(null);
const bizModal = reactive({
  title: '',
  type: '' as 'quotes' | 'clue' | 'store' | '',
  loading: false,
  rows: [] as any[],
  productName: '',
});

const quoteColumns = [
  { title: '供应商', dataIndex: 'supplierName', key: 'supplierName', width: 160 },
  { title: '编码', dataIndex: 'supplierCode', key: 'supplierCode', width: 110 },
  { title: '默认', key: 'isDefault', width: 70 },
  { title: '采购价', key: 'price', width: 120 },
  { title: '币种', dataIndex: 'currency', key: 'currency', width: 70 },
  { title: '装箱数', dataIndex: 'supplierCaseQty', key: 'supplierCaseQty', width: 80 },
  { title: 'MOQ(箱)', dataIndex: 'moq', key: 'moq', width: 90 },
  { title: '交期(天)', dataIndex: 'leadTimeDays', key: 'leadTimeDays', width: 90 },
  { title: '报价有效期', key: 'expiry', width: 120 },
];
const clueColumns = [
  { title: '需求单号', dataIndex: 'orderNo', key: 'orderNo', width: 140 },
  { title: '状态', dataIndex: 'auditStatus', key: 'auditStatus', width: 100 },
  { title: '数量', dataIndex: 'qty', key: 'qty', width: 90 },
  { title: '供应商', dataIndex: 'supplierName', key: 'supplierName', width: 140 },
  { title: '创建人', dataIndex: 'creatorName', key: 'creatorName', width: 100 },
  { title: '创建时间', dataIndex: 'creatorTime', key: 'creatorTime', width: 160 },
];
const storeColumns = [
  { title: '门店单号', dataIndex: 'orderNo', key: 'orderNo', width: 140 },
  { title: '门店', dataIndex: 'storeName', key: 'storeName', width: 140 },
  { title: '状态', dataIndex: 'status', key: 'status', width: 90 },
  { title: '数量', dataIndex: 'qty', key: 'qty', width: 80 },
  { title: '售价', dataIndex: 'salePrice', key: 'salePrice', width: 90 },
  { title: '行金额', dataIndex: 'lineAmount', key: 'lineAmount', width: 100 },
  { title: '创建时间', dataIndex: 'creatorTime', key: 'creatorTime', width: 160 },
];

function downloadBase64(name: string, base64: string, contentType = 'text/csv;charset=utf-8') {
  const bin = atob(base64);
  const arr = new Uint8Array(bin.length);
  for (let i = 0; i < bin.length; i++) arr[i] = bin.charCodeAt(i);
  const blob = new Blob([arr], { type: contentType });
  const url = URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = name || 'download.csv';
  a.click();
  URL.revokeObjectURL(url);
}

const query = reactive({
  keyword: '',
  brand: undefined as string | undefined,
  category: undefined as string | undefined,
  supplierId: undefined as string | undefined,
  ingredient: undefined as string | undefined,
  supplierDocStatus: undefined as string | undefined,
  status: undefined as string | undefined,
  productAuditStatus: undefined as string | undefined,
  supplierAuditStatus: undefined as string | undefined,
  clue: undefined as string | undefined,
  stockLocation: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

/** 与 kcg-pages.html 列表字段/分组一致；操作列单独固定右侧 */
const columns = [
  {
    title: '商品主档',
    children: [
      { title: '序号', key: 'index', width: 56, align: 'center' as const },
      { title: '图片', key: 'thumb', width: 64 },
      { title: '系统商品ID', key: 'kcgId', width: 120 },
      { title: '商品条码', dataIndex: 'barcode', key: 'barcode', width: 140 },
      { title: '商品名称', key: 'productName', width: 180 },
      { title: '规格', dataIndex: 'specModel', key: 'specModel', width: 110 },
      { title: '品牌', key: 'brand', width: 110 },
      { title: '分类', key: 'category', width: 120 },
    ],
  },
  {
    title: '单件包装参数',
    children: [
      { title: '净重 / 毛重', key: 'weight', width: 120 },
      { title: '单件尺寸 cm', key: 'size', width: 130 },
    ],
  },
  {
    title: '供应商供货汇总',
    children: [
      { title: '默认供应商', key: 'supplier', width: 160 },
      { title: '采购报价', key: 'price', width: 150 },
      { title: '产品效期承诺', key: 'shelfLife', width: 150 },
      { title: '报价有效期', key: 'priceExpiry', width: 140 },
    ],
  },
  {
    title: '合规资料',
    children: [
      { title: '统一配料表', key: 'ingredient', width: 130 },
      { title: '供应商资料', key: 'supplierDoc', width: 150 },
    ],
  },
  {
    title: '库存（只读）',
    children: [
      { title: '国内仓', key: 'domesticStock', width: 90 },
      { title: '头程在途', key: 'transitStock', width: 90 },
      { title: '美国仓', key: 'usStock', width: 90 },
    ],
  },
  {
    title: '关联业务（只读）',
    children: [
      { title: '需求单', key: 'clueOrder', width: 140 },
      { title: '门店订单', key: 'storeOrder', width: 140 },
    ],
  },
  {
    title: '状态',
    children: [
      { title: '商品状态', key: 'productStatus', width: 100 },
      { title: '供应商审核', key: 'supplierAuditStatus', width: 110 },
      { title: '内部审核', key: 'productAuditStatus', width: 100 },
      { title: '补货商品库', key: 'clueSyncStatus', width: 120 },
    ],
  },
  { title: '操作', key: 'action', width: 140, fixed: 'right' as const },
];

const tableScrollX = computed(() => {
  let sum = 60; // selection
  const walk = (cols: any[]) => {
    cols.forEach((c) => {
      if (c.children?.length) walk(c.children);
      else sum += Number(c.width) || 100;
    });
  };
  walk(columns);
  return sum;
});

function pickId(row: any = {}) { return row.id || row.f_id || ''; }
function tagOf(opts: DictOption[], v?: string) {
  const s = optionStyleOf(opts, v);
  return { color: s.tone || s.color, background: s.soft };
}
function nestedLabel(options: any[], value?: string) {
  if (!value) return '';
  for (const option of options || []) {
    if (option.value === value) return option.label;
    const child = nestedLabel(option.children || [], value);
    if (child) return child;
  }
  return value;
}
const statusTag = (v?: string) => tagOf(statusOptions.value, v || 'enabled');
const ingredientTag = (v?: string) => tagOf(ingredientOptions.value, v || 'auditing');
const clueTag = (v?: any) => tagOf(clueOptions.value, v ? '1' : '0');

function rowIndex(i: number) {
  return (query.currentPage - 1) * query.pageSize + i + 1;
}
function thumbStyle(name?: string) {
  const palettes = [
    { background: '#fdf3e0', color: '#c07a1d' },
    { background: '#f1edfd', color: '#6d5ef0' },
    { background: '#e8f7ee', color: '#15803d' },
    { background: '#fdeaea', color: '#c0392b' },
    { background: '#e2f3ee', color: '#1d7a63' },
  ];
  const code = String(name || '?').charCodeAt(0) || 0;
  return palettes[code % palettes.length];
}
/** 列表只取缩略图地址，避免每行重复解析并抢占带宽 */
function rowThumb(record: Recordable) {
  return firstImageUrl(record.productImages || record.mainImage);
}
function fmtWeight(r: any) {
  const n = r.netWeight ?? '-';
  const g = r.grossWeight ?? '-';
  return `${n} / ${g} kg`;
}
function fmtSize(r: any) {
  if (r.lengthCm == null && r.widthCm == null && r.heightCm == null) return '-';
  return `${r.lengthCm ?? '-'} × ${r.widthCm ?? '-'} × ${r.heightCm ?? '-'}`;
}
function fmtPrice(r: any) {
  return r.priceRangeCny || (r.purchasePrice != null ? `${r.currency || 'CNY'} ${r.purchasePrice}` : '-');
}
function fmtPriceSub(r: any) {
  return r.priceRangeUsd || (r.supplierCount > 1 ? `${r.supplierCount} 家报价` : '');
}
function fmtShelf(r: any) {
  return r.shelfLifePromise || (r.shelfLifeDays != null ? `保质期 ${r.shelfLifeDays} 天` : '-');
}
function fmtShelfSub(r: any) {
  return r.remainShelfPromise || '';
}
function fmtPriceExpiry(r: any) {
  return r.priceExpiryDate || r.priceExpiryText || '-';
}
function fmtDoc(r: any) {
  const n = r.supplierDocN ?? r.supplierCount ?? 0;
  return n ? `国内 ${n} 家一致` : '-';
}
function fmtDocSub(r: any) {
  const n = r.supplierDocUsN ?? r.supplierDocN ?? 0;
  return n ? `美国 ${n} 家标签核验` : '查看供货文件';
}
function fmtOrder(count: any, qty: any, unit = '盒') {
  return `${count ?? 0} 单 / ${qty ?? 0} ${unit}`;
}

async function loadFilterDicts() {
  await Promise.all([
    loadDictOptions(KCG_DICT_CODES.brand, BRAND_OPTIONS).then((d) => { brandOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.category, CATEGORY1_OPTIONS).then((d) => { categoryOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.productStatus, PRODUCT_STATUS_OPTIONS).then((d) => {
      // BUG-P12：字典若缺中文草稿标签，本地 PRODUCT_STATUS_OPTIONS 优先保底
      statusOptions.value = withStyleFallback([...(PRODUCT_STATUS_OPTIONS || []), ...(d || [])]);
    }),
  ]);
}

/** 供应商下拉：名称优先，避免窄筛选项只露出 SUP 编码 */
function mapSupplierOption(s: any) {
  const id = String(s?.id || s?.f_id || s?.fId || '').trim();
  const name = String(s?.supplierName || s?.suppliername || s?.name || '').trim();
  const code = String(s?.supplierCode || s?.suppliercode || s?.code || '').trim();
  const label = name ? (code ? `${name}（${code}）` : name) : (code || id);
  return { label, value: id };
}

async function loadSupplierOptions() {
  try {
    const r: any = await getSupplierOptions();
    const rows = r?.data || r || [];
    supplierOptions.value = (Array.isArray(rows) ? rows : [])
      .map(mapSupplierOption)
      .filter((o) => o.value);
  } catch {
    supplierOptions.value = [];
  }
}

async function loadRecycleCapabilities() {
  try {
    const res: any = await getRecycleCapabilities();
    const capabilities = res?.data || res || {};
    canPermanentDelete.value = Boolean(capabilities.canPermanentDelete);
    canBatchPermanentDelete.value = Boolean(capabilities.canBatchPermanentDelete);
  } catch {
    canPermanentDelete.value = false;
    canBatchPermanentDelete.value = false;
  }
}

function baseParams() {
  return {
    keyword: query.keyword || undefined,
    brand: query.brand || undefined,
    category: query.category || undefined,
    category1: query.category || undefined,
    supplierId: query.supplierId || undefined,
    ingredient: query.ingredient || undefined,
    unifiedIngredientStatus: query.ingredient || undefined,
    supplierDocStatus: query.supplierDocStatus || undefined,
    productAuditStatus: query.productAuditStatus || undefined,
    supplierAuditStatus: query.supplierAuditStatus || undefined,
    clue: query.clue || undefined,
    stockLocation: query.stockLocation || undefined,
    currentPage: query.currentPage,
    pageSize: query.pageSize,
  };
}

/**
 * 当前标签对应的筛选条件。
 * 状态标签沿用商品状态字段；同步标签走后端 clue 参数（未同步由后端一并匹配 NULL）。
 */
function tabParams(key: string) {
  if (key === 'recycle') {
    return { status: undefined, productStatus: undefined, clue: undefined, recycleStatus: 1 };
  }
  if (key === 'clueSynced') return { status: undefined, productStatus: undefined, clue: '1' };
  if (key === 'clueUnsynced') return { status: undefined, productStatus: undefined, clue: '0' };
  const status = key === 'all' ? undefined : key;
  return { status, productStatus: status, clue: undefined, recycleStatus: 0 };
}

async function loadCounts() {
  const jobs = TABS.map(async (t) => {
    try {
      const res = await getList({
        ...baseParams(),
        ...tabParams(t.key),
        currentPage: 1,
        pageSize: 1,
      });
      const payload = (res as any)?.data || (res as any) || {};
      counts[t.key] = Number(payload?.pagination?.total ?? payload?.total ?? 0) || 0;
    } catch {
      counts[t.key] = 0;
    }
  });
  await Promise.all(jobs);
}

async function loadData() {
  loading.value = true;
  try {
    const res = await getList({
      ...baseParams(),
      ...tabParams(activeTab.value),
    }).catch(() => null);
    const payload = (res as any)?.data || (res as any) || {};
    const rows = Array.isArray(payload.list) ? payload.list : [];
    void prepareImageUrls(rows.map((row: Recordable) => pickMediaPath(parseImages(row.productImages || row.mainImage)[0])));
    list.value = rows;
    const pg = payload?.pagination || {};
    total.value = Number(pg.total ?? payload?.total ?? list.value.length) || 0;
    counts[activeTab.value] = total.value;
  } finally {
    loading.value = false;
  }
  loadCounts();
}

function onSearch() { query.currentPage = 1; loadData(); }
function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.pageSize = pageSize;
    query.currentPage = 1;
  } else {
    query.currentPage = page;
  }
  loadData();
}
function onReset() {
  query.keyword = '';
  query.brand = undefined;
  query.category = undefined;
  query.supplierId = undefined;
  query.ingredient = undefined;
  query.supplierDocStatus = undefined;
  query.status = undefined;
  query.productAuditStatus = undefined;
  query.supplierAuditStatus = undefined;
  query.clue = undefined;
  query.stockLocation = undefined;
  onSearch();
}
function onAdd() { openFormPopup(true, {}); }
function onEdit(row: any) { openFormPopup(true, { id: pickId(row), record: { ...row } }); }
/** 新建时条码命中既有商品：直接打开该商品详情去关联供应商 */
function onDupProduct(payload: { id: string }) {
  if (payload?.id) onDetail({ id: payload.id });
}
function onDetail(row: any) { openDetailPopup(true, { id: pickId(row), record: { ...row } }); }
function onDelete(row: any) {
  createConfirm({
    iconType: 'warning',
    title: '放回回收站',
    content: `确认将「${row.productName || row.skuCode || pickId(row)}」放回回收站吗？之后可以恢复。`,
    onOk: async () => {
      const id = pickId(row);
      if (id) await moveToRecycleBin([id]);
      selectedRowKeys.value = [];
      createMessage.success('已放入回收站');
      loadData();
    },
  });
}
function onBatchDelete() {
  if (!selectedRowKeys.value.length) return createMessage.warning('请先勾选商品');
  createConfirm({
    iconType: 'warning',
    title: '批量放回回收站',
    content: `确认将选中的 ${selectedRowKeys.value.length} 件商品放回回收站吗？之后可以恢复。`,
    onOk: async () => {
      await moveToRecycleBin([...selectedRowKeys.value]);
      selectedRowKeys.value = [];
      createMessage.success('已放入回收站');
      loadData();
    },
  });
}
function onRestore(row: any) {
  const id = pickId(row);
  if (!id) return;
  createConfirm({
    iconType: 'warning',
    title: '恢复商品',
    content: `确认将「${row.productName || row.skuCode || id}」恢复到商品库吗？`,
    onOk: async () => {
      await restoreFromRecycleBin([id]);
      selectedRowKeys.value = [];
      createMessage.success('商品已恢复');
      loadData();
    },
  });
}
function onBatchRestore() {
  if (!selectedRowKeys.value.length) return createMessage.warning('请先勾选商品');
  createConfirm({
    iconType: 'warning',
    title: '批量恢复',
    content: `确认恢复选中的 ${selectedRowKeys.value.length} 件商品吗？`,
    onOk: async () => {
      await restoreFromRecycleBin([...selectedRowKeys.value]);
      selectedRowKeys.value = [];
      createMessage.success('商品已恢复');
      loadData();
    },
  });
}
function onPermanentDelete(row?: any) {
  const ids = row ? [pickId(row)].filter(Boolean) : [...selectedRowKeys.value];
  if (!ids.length) return createMessage.warning('请先勾选商品');
  createConfirm({
    iconType: 'warning',
    title: '永久删除商品',
    content: `确认永久删除选中的 ${ids.length} 件商品吗？此操作不可恢复。`,
    onOk: async () => {
      if (row) await del(ids[0]);
      else await batchDelete(ids);
      selectedRowKeys.value = [];
      createMessage.success('商品已永久删除');
      loadData();
    },
  });
}
async function onSyncClue() {
  if (!selectedRowKeys.value.length) return createMessage.warning('请先勾选商品');
  try {
    const r: any = await syncCluePool(selectedRowKeys.value);
    const data = r?.data || r || {};
    const msg = data.message || r?.msg || '已同步补货商品库';
    const fails = data.fail || [];
    if (fails.length) {
      createMessage.warning(
        msg + '；失败: ' + fails.map((f: any) => (f.sku || f.id) + ':' + f.reason).join(';').slice(0, 300),
      );
    } else {
      createMessage.success(msg);
    }
    selectedRowKeys.value = [];
    loadData();
  } catch (e: any) {
    createMessage.error(e?.message || '同步补货商品库失败');
  }
}

function onBatchLink() {
  if (!selectedRowKeys.value.length) return createMessage.warning('请先勾选商品');
  linkForm.supplierId = undefined;
  linkForm.setAsDefault = false;
  if (!supplierOptions.value.length) loadSupplierOptions();
  openLinkModal(true);
}

async function confirmBatchLink() {
  if (!linkForm.supplierId) {
    createMessage.warning('请选择供应商');
    return;
  }
  linkSubmitting.value = true;
  try {
    const res: any = await batchLinkSupplier({
      productIds: [...selectedRowKeys.value],
      supplierId: linkForm.supplierId,
      setAsDefault: linkForm.setAsDefault,
    });
    const data = res?.data || res || {};
    const msg = data.message || `成功关联 ${data.linked ?? 0} 件，跳过 ${data.skipped ?? 0} 件`;
    if (Number(data.failed || 0) > 0) createMessage.warning(msg);
    else createMessage.success(msg);
    closeLinkModal();
    selectedRowKeys.value = [];
    loadData();
  } catch (e: any) {
    createMessage.error(e?.message || '批量关联失败');
  } finally {
    linkSubmitting.value = false;
  }
}

async function onExport() {
  try {
    const res: any = await exportData({
      ids: selectedRowKeys.value.length ? [...selectedRowKeys.value] : undefined,
      query: selectedRowKeys.value.length ? undefined : {
        ...baseParams(),
        ...tabParams(activeTab.value),
        currentPage: 1,
        pageSize: 5000,
      },
    });
    const data = res?.data || res || {};
    if (!data.base64) return createMessage.error('导出失败：无文件内容');
    downloadBase64(data.name || '商品导出.csv', data.base64, data.contentType);
    createMessage.success('导出成功');
  } catch (e: any) {
    createMessage.error(e?.message || '导出失败');
  }
}

async function onDownloadTemplate() {
  try {
    const res: any = await exportTemplate();
    const data = res?.data || res || {};
    if (!data.base64) return createMessage.error('模板下载失败');
    downloadBase64(data.name || '商品导入模板.csv', data.base64, data.contentType);
  } catch (e: any) {
    createMessage.error(e?.message || '模板下载失败');
  }
}

function onImportClick() {
  importInput.value?.click();
}

async function onImportFile(ev: Event) {
  const input = ev.target as HTMLInputElement;
  const file = input.files?.[0];
  input.value = '';
  if (!file) return;
  try {
    const res: any = await importData(file);
    const data = res?.data || res || {};
    const msg = data.message || res?.msg || '导入完成';
    if (Number(data.failed || 0) > 0) createMessage.warning(msg);
    else createMessage.success(msg);
    loadData();
  } catch (e: any) {
    createMessage.error(e?.message || '导入失败');
  }
}

async function openBizList(type: 'quotes' | 'clue' | 'store', record: any) {
  const id = pickId(record);
  if (!id) return;
  bizModal.type = type;
  bizModal.productName = record.productName || record.skuCode || id;
  bizModal.rows = [];
  bizModal.loading = true;
  openBizModal(true);
  try {
    const api = type === 'quotes' ? getSupplierQuotes : type === 'clue' ? getClueOrders : getStoreOrders;
    const res: any = await api(id);
    bizModal.rows = Array.isArray(res?.data) ? res.data : (Array.isArray(res) ? res : []);
  } catch (e: any) {
    createMessage.error(e?.message || '加载失败');
  } finally {
    bizModal.loading = false;
  }
}

/** 从采购单「去上传配料表」等入口带 ?edit=id 或 sessionStorage 进入时，自动打开商品编辑 */
function tryOpenEditFromRoute() {
  const q = route.query.edit;
  const fromQuery = Array.isArray(q) ? q[0] : q;
  const fromSession = sessionStorage.getItem('kcg_product_edit_id');
  const id = String(fromQuery || fromSession || '').trim();
  if (!id) return;
  sessionStorage.removeItem('kcg_product_edit_id');
  nextTick(() => {
    openFormPopup(true, { id });
    if (fromQuery) {
      const nextQuery = { ...route.query };
      delete nextQuery.edit;
      router.replace({ path: route.path, query: nextQuery }).catch(() => {});
    }
  });
}

onMounted(() => {
  loadFilterDicts();
  loadSupplierOptions();
  loadRecycleCapabilities();
  loadData();
  tryOpenEditFromRoute();
});
onActivated(() => { tryOpenEditFromRoute(); });
watch(() => route.query.edit, (v) => { if (v) tryOpenEditFromRoute(); });
</script>

<template>
  <div class="kingcmaioa-content-wrapper kcg-page" :class="{ 'kcg-has-popup': popupOpen }">
    <div v-show="!popupOpen" class="kingcmaioa-content-wrapper-center kcg-list-layer">
    <div class="kcg-card kcg-toolbar">
      <div class="kcg-f">
        <label>关键词</label>
        <a-input v-model:value="query.keyword" placeholder="名称 / kcg ID / 条码" @press-enter="onSearch">
          <template #prefix><SearchOutlined /></template>
        </a-input>
      </div>
      <div class="kcg-f"><label>品牌</label><VxSelect v-model="query.brand" placeholder="全部品牌" :options="brandOptions" allow-clear /></div>
      <div class="kcg-f"><label>分类</label><VxSelect v-model="query.category" placeholder="全部分类" :options="categoryOptions" allow-clear /></div>
      <div class="kcg-f">
        <label>供应商</label>
        <VxSelect
          v-model="query.supplierId"
          placeholder="默认/任意供应商"
          :options="supplierOptions"
          allow-clear
          :dropdown-match-select-width="false"
          :dropdown-style="{ minWidth: '360px' }"
        />
      </div>
      <div class="kcg-f"><label>统一配料</label><VxSelect v-model="query.ingredient" placeholder="全部状态" :options="ingredientOptions" allow-clear /></div>
      <div class="kcg-f"><label>供应商资料</label><VxSelect v-model="query.supplierDocStatus" placeholder="全部状态" :options="supplierDocOptions" allow-clear /></div>
      <div class="kcg-f"><label>商品状态</label><VxSelect v-model="query.status" placeholder="全部状态" :options="statusOptions" allow-clear /></div>
      <div class="kcg-f"><label>供应商审核</label><VxSelect v-model="query.supplierAuditStatus" placeholder="全部状态" :options="PRODUCT_AUDIT_STATUS_OPTIONS" allow-clear /></div>
      <div class="kcg-f"><label>内部审核</label><VxSelect v-model="query.productAuditStatus" placeholder="全部状态" :options="PRODUCT_AUDIT_STATUS_OPTIONS" allow-clear /></div>
      <div class="kcg-f"><label>补货商品库</label><VxSelect v-model="query.clue" placeholder="全部状态" :options="clueOptions" allow-clear /></div>
      <div class="kcg-f"><label>库存位置</label><VxSelect v-model="query.stockLocation" placeholder="全部位置" :options="stockLocationOptions" allow-clear /></div>
      <div class="kcg-actions">
        <a-button type="primary" @click="onSearch">查询</a-button>
        <a-button @click="onReset">重置</a-button>
      </div>
    </div>

    <div class="kcg-card kcg-tabs">
      <div class="kcg-tab-list">
        <button
          v-for="t in TABS"
          :key="t.key"
          class="kcg-tab"
          :class="{ active: activeTab === t.key }"
          @click="activeTab = t.key; selectedRowKeys = []; onSearch();"
        >
          {{ t.label }}（{{ counts[t.key] ?? 0 }}）
        </button>
      </div>
      <div class="kcg-actions head">
        <a-button v-if="activeTab !== 'recycle'" type="primary" :disabled="!selectedRowKeys.length" @click="onBatchLink">批量关联供应商</a-button>
        <a-button v-if="activeTab !== 'recycle'" :disabled="!selectedRowKeys.length" @click="onSyncClue">同步补货商品库</a-button>
        <a-button
          v-if="activeTab === 'recycle'"
          :disabled="!selectedRowKeys.length"
          @click="onBatchRestore"
        >批量恢复</a-button>
        <a-button v-else danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量放回回收站</a-button>
        <a-button
          v-if="activeTab === 'recycle' && canBatchPermanentDelete && btn('btn_batchRemove')"
          danger
          :disabled="!selectedRowKeys.length"
          @click="onPermanentDelete()"
        >永久删除</a-button>
        <template v-if="activeTab !== 'recycle'">
          <a-button @click="onImportClick">⇧ 导入</a-button>
          <a-button @click="onDownloadTemplate">模板</a-button>
          <a-button @click="onExport">⇩ 导出</a-button>
          <a-button type="primary" @click="onAdd">＋ 新建商品</a-button>
          <input ref="importInput" type="file" accept=".csv,text/csv" style="display:none" @change="onImportFile" />
        </template>
      </div>
    </div>

    <div class="kcg-card kcg-table-card">
      <div class="kcg-tbl-head">
        <div class="left"><b>商品总表</b><span class="gray">共 {{ total }} 件商品</span></div>
        <div class="right">已选 {{ selectedRowKeys.length }} 件商品</div>
      </div>

      <div class="kcg-table-scroll">
      <a-table
        class="kcg-list-table"
        :columns="columns"
        :data-source="list"
        :loading="loading"
        :pagination="false"
        row-key="id"
        size="middle"
        bordered
        :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }"
        :scroll="{ x: tableScrollX }"
      >
        <template #bodyCell="{ column, record, index }">
          <template v-if="column.key === 'index'">
            <span class="gray">{{ rowIndex(index) }}</span>
          </template>
          <template v-else-if="column.key === 'thumb'">
            <div class="kcg-thumb" :style="rowThumb(record) ? undefined : thumbStyle(record.productName)">
              <KcgLazyImg v-if="rowThumb(record)" :src="rowThumb(record)" :resolve-src="() => rowThumb(record)" alt="" />
              <span v-else>{{ (record.productName || '?').slice(0, 1) }}</span>
            </div>
          </template>
          <template v-else-if="column.key === 'kcgId'">
            <a class="kcg-link strong cell-clip" :title="record.kcgId || record.skuCode || '-'" @click="onDetail(record)">{{ record.kcgId || record.skuCode || '-' }}</a>
          </template>
          <template v-else-if="column.key === 'productName'">
            <span class="strong cell-clip" :title="record.productName || '-'">{{ record.productName || '-' }}</span>
          </template>
          <template v-else-if="column.key === 'brand'">
            {{ labelOf(brandOptions, record.brand) }}
          </template>
          <template v-else-if="column.key === 'category'">
            {{ nestedLabel(categoryOptions, record.category1) }}<template v-if="record.category2"> / {{ nestedLabel(categoryOptions, record.category2) }}</template>
          </template>
          <template v-else-if="column.key === 'weight'">{{ fmtWeight(record) }}</template>
          <template v-else-if="column.key === 'size'">{{ fmtSize(record) }}</template>
          <template v-else-if="column.key === 'supplier'">
            <a class="kcg-link" @click="openBizList('quotes', record)">{{ record.defaultSupplierName || '-' }}</a>
            <span class="cell-sub">共 {{ record.supplierCount || 0 }} 家供货</span>
          </template>
          <template v-else-if="column.key === 'price'">
            <span class="price">{{ fmtPrice(record) }}</span>
            <a v-if="fmtPriceSub(record)" class="cell-sub kcg-link" @click="openBizList('quotes', record)">{{ fmtPriceSub(record) }}</a>
          </template>
          <template v-else-if="column.key === 'shelfLife'">
            <span class="strong">{{ fmtShelf(record) }}</span>
            <span v-if="fmtShelfSub(record)" class="cell-sub">{{ fmtShelfSub(record) }}</span>
          </template>
          <template v-else-if="column.key === 'priceExpiry'">
            <span class="strong">{{ fmtPriceExpiry(record) }}</span>
            <a class="cell-sub kcg-link" @click="openBizList('quotes', record)">查看各家报价</a>
          </template>
          <template v-else-if="column.key === 'ingredient'">
            <span class="kcg-tag" :style="ingredientTag(record.unifiedIngredientStatus)">
              {{ labelOf(ingredientOptions, record.unifiedIngredientStatus || 'auditing') }}
            </span>
          </template>
          <template v-else-if="column.key === 'supplierDoc'">
            <span class="strong">{{ fmtDoc(record) }}</span>
            <a class="cell-sub kcg-link" @click="openBizList('quotes', record)">{{ fmtDocSub(record) }}</a>
          </template>
          <template v-else-if="column.key === 'domesticStock'">{{ record.domesticStock ?? 0 }}</template>
          <template v-else-if="column.key === 'transitStock'">{{ record.transitStock ?? 0 }}</template>
          <template v-else-if="column.key === 'usStock'">{{ record.usStock ?? 0 }}</template>
          <template v-else-if="column.key === 'clueOrder'">
            <span class="price">{{ fmtOrder(record.clueOrderCount, record.clueOrderQty) }}</span>
            <a class="cell-sub kcg-link" @click="openBizList('clue', record)">查看需求单</a>
          </template>
          <template v-else-if="column.key === 'storeOrder'">
            <span class="price">{{ fmtOrder(record.storeOrderCount, record.storeOrderQty) }}</span>
            <a class="cell-sub kcg-link" @click="openBizList('store', record)">查看门店单</a>
          </template>
          <template v-else-if="column.key === 'productStatus'">
            <span class="kcg-tag" :style="statusTag(record.productStatus)">
              {{ labelOf(PRODUCT_STATUS_OPTIONS, record.productStatus || 'enabled') || labelOf(statusOptions, record.productStatus || 'enabled') }}
            </span>
          </template>
          <template v-else-if="column.key === 'supplierAuditStatus'">
            <span class="kcg-tag" :style="tagOf(PRODUCT_AUDIT_STATUS_OPTIONS, record.supplierAuditStatus || 'draft')">
              {{ labelOf(PRODUCT_AUDIT_STATUS_OPTIONS, record.supplierAuditStatus || 'draft') }}
            </span>
          </template>
          <template v-else-if="column.key === 'productAuditStatus'">
            <span class="kcg-tag" :style="tagOf(PRODUCT_AUDIT_STATUS_OPTIONS, record.productAuditStatus || 'draft')">
              {{ labelOf(PRODUCT_AUDIT_STATUS_OPTIONS, record.productAuditStatus || 'draft') }}
            </span>
          </template>
          <template v-else-if="column.key === 'clueSyncStatus'">
            <span class="kcg-tag" :style="clueTag(record.clueSyncStatus)">
              {{ record.clueSyncStatus ? '已同步' : '未同步' }}
            </span>
          </template>
          <template v-else-if="column.key === 'action'">
            <div class="kcg-actions wrap">
              <template v-if="activeTab === 'recycle'">
                <a class="kcg-link" @click="onRestore(record)">恢复</a>
                <a v-if="canPermanentDelete && btn('btn_remove')" class="kcg-danger" @click="onPermanentDelete(record)">永久删除</a>
              </template>
              <template v-else>
                <a class="kcg-link" @click="onDetail(record)">详情</a>
                <a class="kcg-link" @click="onEdit(record)">编辑</a>
                <a class="kcg-danger" @click="onDelete(record)">放回回收站</a>
              </template>
            </div>
          </template>
        </template>
      </a-table>
      </div>

      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
    </div>
    </div>

    <Form @register="registerForm" @reload="loadData" @open-change="onFormOpenChange" @dup="onDupProduct" />
    <Detail
      @register="registerDetail"
      @edit="(id: string) => openFormPopup(true, { id })"
      @open-change="onDetailOpenChange"
      @audited="loadData"
    />

    <BasicModal
      @register="registerLinkModal"
      title="批量关联供应商"
      :width="520"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      :confirm-loading="linkSubmitting"
      show-ok-btn
      ok-text="确定关联"
      @ok="confirmBatchLink"
    >
      <p style="margin-bottom: 14px; color: #52657d">
        已选 <b style="color: #6d5ef0">{{ selectedRowKeys.length }}</b> 件商品，将为这些商品追加同一供应商（已关联的会自动跳过）。
      </p>
      <div class="kcg-link-field">
        <label>选择供应商</label>
        <VxSelect
          v-model="linkForm.supplierId"
          :options="supplierOptions"
          placeholder="请选择要关联的供应商"
          allow-clear
          style="width: 100%"
          :dropdown-match-select-width="false"
          :dropdown-style="{ minWidth: '360px' }"
        />
      </div>
      <div class="kcg-link-field" style="margin-top: 14px">
        <a-checkbox v-model:checked="linkForm.setAsDefault">设为默认供应商（覆盖原默认）</a-checkbox>
      </div>
      <div class="kcg-link-tip">未勾选时：若商品尚无默认供应商，将自动设为默认；已有默认则仅追加关联。</div>
    </BasicModal>

    <BasicModal
      @register="registerBizModal"
      :title="`${bizModal.type === 'quotes' ? '各家供应商报价' : bizModal.type === 'clue' ? '相关需求单' : '相关门店订单'} · ${bizModal.productName}`"
      :width="860"
      :centered="true"
      :footer="null"
      :destroy-on-close="true"
    >
      <a-table
        size="small"
        :loading="bizModal.loading"
        :columns="bizModal.type === 'quotes' ? quoteColumns : bizModal.type === 'clue' ? clueColumns : storeColumns"
        :data-source="bizModal.rows"
        :pagination="false"
        :row-key="(r: any) => r.id || r.orderId || `${r.orderNo}-${r.qty}`"
        bordered
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'isDefault'">
            {{ Number(record.isDefaultSupplier) === 1 ? '是' : '否' }}
          </template>
          <template v-else-if="column.key === 'price'">
            {{ record.supplierPurchasePrice != null ? record.supplierPurchasePrice : '-' }}
          </template>
          <template v-else-if="column.key === 'expiry'">
            {{ record.priceExpiryDate || '-' }}
          </template>
        </template>
      </a-table>
      <div v-if="!bizModal.loading && !bizModal.rows.length" class="kcg-link-tip" style="text-align:center;padding:20px 0">暂无数据</div>
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import './helper/vx-select.scss';
.kcg-page {
  /* 叠 kingcmaioa-content-wrapper：保证首次进入就有确定高度，表格区可滚动 */
  flex-direction: column;
  padding: 18px 20px 12px;
  background: #f4f2fb !important;
  box-sizing: border-box;
  gap: 0;
}
.kcg-page.kcg-has-popup { padding: 0; background: #f4f2fb !important; }
.kcg-list-layer {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  background: transparent !important;
  height: 100%;
}
/* 筛选项固定两行：5 列 × 2 行，所有输入框等宽，末格放查询按钮 */
.kcg-toolbar {
  display: grid;
  grid-template-columns: repeat(5, minmax(0, 1fr));
  align-items: center;
  gap: 12px;
  padding: 14px 18px;
  margin-bottom: 12px;
  flex-shrink: 0;
}
.kcg-toolbar .kcg-f { display: flex; align-items: center; gap: 6px; min-width: 0; }
.kcg-toolbar .kcg-f :deep(.ant-input-affix-wrapper),
.kcg-toolbar .kcg-f :deep(.ant-input),
.kcg-toolbar .kcg-f :deep(.vx-select) {
  flex: 1; min-width: 0; width: auto !important; max-width: none; overflow: hidden;
}
.kcg-toolbar .kcg-f :deep(.ant-input-affix-wrapper) { padding-inline-end: 8px; }
.kcg-toolbar .kcg-f :deep(.ant-input),
.kcg-toolbar .kcg-f :deep(input.ant-input),
.kcg-toolbar .kcg-f :deep(input::placeholder) {
  overflow: hidden; text-overflow: ellipsis; white-space: nowrap;
}
.kcg-toolbar label { font-size: 12px; color: #52657d; font-weight: 600; white-space: nowrap; flex-shrink: 0; }
.kcg-toolbar .kcg-actions { display: flex; gap: 8px; justify-content: flex-end; align-self: center; }
/* 窄屏减为 4 列，仍保持两行以内 */
@media (max-width: 1280px) {
  .kcg-toolbar { grid-template-columns: repeat(4, minmax(0, 1fr)); }
}
.kcg-card { background: #fff; border: 1px solid #e3ddf7; border-radius: 10px; }
.kcg-tabs { display: flex; align-items: flex-start; gap: 10px; padding: 10px 14px; margin-bottom: 12px; overflow: hidden; flex-shrink: 0; }
.kcg-tab-list { display: flex; align-items: center; gap: 6px; overflow-x: auto; flex: 1 1 auto; min-width: 0; padding-top: 2px; }
.kcg-tabs .kcg-actions.head { margin-left: auto; flex: 0 1 auto; flex-wrap: wrap; justify-content: flex-end; row-gap: 8px; max-width: 68%; }
.kcg-tabs .kcg-actions.head :deep(.ant-btn) { flex: 0 0 auto; }
.kcg-tab { height: 50px; border: 0; background: transparent; padding: 0 16px; color: #42546c; font-weight: 600; font-size: 14px; border-bottom: 3px solid transparent; cursor: pointer; white-space: nowrap; }
.kcg-tab.active { color: #6d5ef0; border-bottom-color: #6d5ef0; }
.kcg-table-card {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  padding: 14px;
  overflow: hidden;
}
.kcg-tbl-head { display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 12px; flex-shrink: 0; }
.kcg-table-scroll {
  flex: 1;
  min-height: 0;
  overflow: auto;
  overscroll-behavior: contain;
}
.kcg-table-card > :deep(.kcg-pager) {
  flex-shrink: 0;
}
.kcg-tbl-head .left { display: flex; align-items: baseline; gap: 10px; }
.kcg-tbl-head b { font-size: 15px; color: #2f2b3d; }
.kcg-tbl-head .gray, .gray { color: #a5a3b8; font-size: 12px; }
.kcg-tbl-head .right { color: #6d5ef0; font-size: 12.5px; }

.kcg-tag { display: inline-flex; align-items: center; min-height: 24px; padding: 3px 9px; border-radius: 6px; font-weight: 700; font-size: 12px; white-space: nowrap; }
.kcg-thumb {
  width: 38px; height: 38px; border-radius: 8px; overflow: hidden;
  display: flex; align-items: center; justify-content: center;
  font-weight: 700; font-size: 14px; background: #f1edfd; color: #6d5ef0;
}
.kcg-thumb img { width: 100%; height: 100%; object-fit: cover; }
.strong { font-weight: 600; color: #2f2b3d; }
.price { color: #6d5ef0; font-weight: 700; }
.cell-sub { display: block; color: #a5a3b8; font-size: 11.5px; margin-top: 3px; font-weight: 400; }
.kcg-actions { display: flex; align-items: center; gap: 6px; }
.kcg-danger { color: #ea5455; cursor: pointer; white-space: nowrap; }
.kcg-actions.wrap { flex-wrap: wrap; row-gap: 4px; min-width: 0; }
.kcg-actions.wrap .kcg-link,
.kcg-actions.wrap .kcg-danger { overflow: hidden; text-overflow: ellipsis; }
.kcg-link { color: #6d5ef0; cursor: pointer; white-space: nowrap; }
.kcg-pagination {
  display: flex; align-items: flex-end; justify-content: space-between; gap: 12px;
  padding: 12px 4px 2px; margin-top: 4px; border-top: 1px solid #efeafb; flex-wrap: wrap;
}
.kcg-page-info { color: #2f2b3d; font-size: 13px; font-weight: 600; }
.kcg-page-info .gray { font-weight: 400; margin-top: 4px; }
.kcg-link-field { display: flex; flex-direction: column; gap: 8px; }
.kcg-link-field > label { font-size: 13px; font-weight: 600; color: #31455f; }
.kcg-link-tip { margin-top: 10px; font-size: 12px; color: #a5a3b8; line-height: 1.5; }

:deep(.kcg-list-table .ant-table-thead > tr > th) {
  background: #f7f9fc !important;
  color: #4b5563;
  font-weight: 600;
  font-size: 12.5px;
  white-space: nowrap;
  text-align: center;
}
:deep(.kcg-list-table .ant-table-thead > tr:first-child > th) {
  background: #eff3f9 !important;
  color: #2f2b3d;
  font-weight: 700;
}
:deep(.kcg-list-table .ant-table-tbody > tr > td) {
  font-size: 12.5px;
  vertical-align: middle;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  max-width: 0;
}
:deep(.kcg-list-table .ant-table-tbody > tr > td .cell-clip),
:deep(.kcg-list-table .ant-table-tbody > tr > td .strong),
:deep(.kcg-list-table .ant-table-tbody > tr > td .cell-sub) {
  min-width: 0;
  max-width: 100%;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
:deep(.kcg-list-table .ant-table-cell-fix-right) {
  background: #fff;
  box-shadow: -4px 0 8px rgba(0, 0, 0, 0.06);
}
</style>

<style lang="scss">
.ant-pagination-item-active { border-color: #6d5ef0; }
.ant-pagination-item-active a { color: #6d5ef0; }

/* sticky pager: ensure pager stays visible while table body scrolls */
.kcg-page .kcg-table-card > .kcg-pager {
  flex-shrink: 0;
}
</style>

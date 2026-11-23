<script lang="ts" setup>
import { computed, onActivated, onMounted, reactive, ref, watch } from 'vue';
import { useRoute } from 'vue-router';
import {
  CheckCircleOutlined,
  ClockCircleOutlined,
  DownOutlined,
  ExportOutlined,
  FileTextOutlined,
  FormOutlined,
  InboxOutlined,
  PrinterOutlined,
  SearchOutlined,
  SettingOutlined,
  ShoppingOutlined,
  CarOutlined,
} from '@ant-design/icons-vue';
import dayjs from 'dayjs';
import { useGo, useMessage } from '@kingcmaioa/hooks';
import { usePopup } from '@kingcmaioa/ui/popup';
import { useI18n } from '@vben/locales';
import {
  approvePass,
  batchDelete,
  del,
  getInfo,
  getKpi,
  getList,
  invalidate,
  markArrive,
  markArriveDomestic,
  submitApprove,
} from '#/api/kcg/purchaseCenter';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import { createFromClueOrders } from '#/api/kcg/purchaseCenter';
import Detail from './Detail.vue';
import LogisticsFlowModal from './LogisticsFlowModal.vue';
import ReceiveModal from './ReceiveModal.vue';
import ReplenishForm from './ReplenishForm.vue';
import KcgListPager from '../_shared/KcgListPager.vue';
import {
  DOMESTIC_TOSHIP_IN,
  PO_SCENE_OPTIONS,
  PURCHASE_TYPE_OPTIONS,
  PO_STATUS_OPTIONS,
  WAREHOUSE_OPTIONS,
  labelOf,
  money,
} from './helper/options';
import { printPurchaseOrder, printPurchaseOrders } from './helper/printOrder';

defineOptions({ name: 'KcgPurchaseCenter' });

const { createMessage, createConfirm } = useMessage();
const go = useGo();
const { t } = useI18n();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);
const loading = ref(false);
const list = ref<Recordable[]>([]);
const total = ref(0);
const selectedRowKeys = ref<string[]>([]);
const activeStatus = ref<string>('all');
const flowRef = ref<{ openShipModal: (row: Recordable) => void }>();
const receiveRef = ref<{ openReceiveModal: (row: Recordable) => void }>();

const kpi = reactive({
  all: 0,
  draft: 0,
  domesticToShip: 0,
  firstLegShipping: 0,
  done: 0,
});

const query = reactive({
  keyword: '',
  poScene: undefined as string | undefined,
  sourceType: undefined as string | undefined,
  purchaseType: undefined as string | undefined,
  supplierName: undefined as string | undefined,
  warehouse: undefined as string | undefined,
  poStatus: undefined as string | undefined,
  buyerName: undefined as string | undefined,
  customerStore: undefined as string | undefined,
  dateRange: undefined as any,
  currentPage: 1,
  pageSize: 10,
  sidx: 'creatorTime',
  sort: 'desc',
});

// 补货仍用弹层；详情/编辑走内容区子页面（保留左侧菜单）
const [registerReplenish, { openPopup: openReplenishPopup }] = usePopup();
const panel = ref<'list' | 'detail'>('list');
const detailCtx = ref<{ id: string; record?: Recordable; autoEdit?: boolean } | null>(null);

const sceneTranslationKeys: Record<string, string> = {
  clue: 'sceneClue',
  safety: 'sceneSafety',
  salesOos: 'sceneSalesOos',
  newProduct: 'sceneNewProduct',
  direct: 'sceneDirect',
  regular: 'sceneRegular',
};
const purchaseTypeTranslationKeys: Record<string, string> = {
  domestic: 'purchaseDomestic',
  usLocal: 'purchaseUsLocal',
};
const statusTranslationKeys: Record<string, string> = {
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

function localizedEnumLabel(value: string | undefined, options: any[], keyMap: Record<string, string>) {
  const key = value ? keyMap[value] : undefined;
  return key
    ? t(`kcg.purchaseCenter.list.${key}`)
    : labelOf(options, value);
}

const purchaseStatusOptions = computed(() =>
  PO_STATUS_OPTIONS.map((option) => ({
    ...option,
    label: localizedEnumLabel(option.value, PO_STATUS_OPTIONS, statusTranslationKeys),
  })),
);
const warehouseOptions = WAREHOUSE_OPTIONS;

const kpiCards = computed(() => [
  { key: 'all', label: t('kcg.purchaseCenter.list.kpiAll'), value: kpi.all, icon: FileTextOutlined, tone: 'purple' },
  { key: 'draft', label: t('kcg.purchaseCenter.list.kpiDraft'), value: kpi.draft, icon: FormOutlined, tone: 'gray' },
  { key: 'domesticToShip', label: t('kcg.purchaseCenter.list.kpiToShip'), value: kpi.domesticToShip, icon: ShoppingOutlined, tone: 'blue' },
  { key: 'firstLegShipping', label: t('kcg.purchaseCenter.list.kpiInTransit'), value: kpi.firstLegShipping, icon: CarOutlined, tone: 'cyan' },
  { key: 'done', label: t('kcg.purchaseCenter.list.kpiDone'), value: kpi.done, icon: CheckCircleOutlined, tone: 'green' },
]);

const columns = computed(() => [
  { title: t('kcg.purchaseCenter.list.columnPoNo'), dataIndex: 'poNo', key: 'poNo', width: 168, fixed: 'left' },
  { title: t('kcg.purchaseCenter.list.columnSourceNo'), dataIndex: 'sourceNo', key: 'sourceNo', width: 140 },
  { title: t('kcg.purchaseCenter.list.columnScene'), dataIndex: 'poScene', key: 'poScene', width: 120 },
  { title: t('kcg.purchaseCenter.list.columnType'), dataIndex: 'purchaseType', key: 'purchaseType', width: 110 },
  { title: t('kcg.purchaseCenter.list.columnSupplier'), dataIndex: 'supplierName', key: 'supplierName', width: 150 },
  { title: t('kcg.purchaseCenter.list.columnProductSummary'), dataIndex: 'productSummary', key: 'productSummary', width: 90 },
  { title: t('kcg.purchaseCenter.list.columnQuantity'), dataIndex: 'totalQty', key: 'totalQty', width: 90 },
  { title: t('kcg.purchaseCenter.list.columnAmount'), dataIndex: 'totalAmount', key: 'totalAmount', width: 110 },
  { title: t('kcg.purchaseCenter.list.columnWarehouse'), dataIndex: 'consolWarehouse', key: 'consolWarehouse', width: 130 },
  { title: t('kcg.purchaseCenter.list.columnArrival'), dataIndex: 'expectArriveDate', key: 'expectArriveDate', width: 110 },
  { title: t('kcg.purchaseCenter.list.columnStatus'), dataIndex: 'poStatus', key: 'poStatus', width: 100 },
  { title: t('kcg.purchaseCenter.list.columnBuyer'), dataIndex: 'buyerName', key: 'buyerName', width: 90 },
  { title: t('kcg.purchaseCenter.list.columnActions'), key: 'action', width: 220, fixed: 'right' },
]);

function pickId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || '').trim();
}

function fmtDate(val: any) {
  if (!val) return '—';
  const d = dayjs(val);
  return d.isValid() ? d.format('YYYY-MM-DD') : String(val);
}

/** 按状态决定主操作 / 次要操作 */
function rowActions(row: Recordable) {
  const st = row.poStatus;
  const primary: { key: string; label: string; type?: 'success' | 'danger' | 'primary' }[] = [
    { key: 'view', label: t('kcg.purchaseCenter.list.view') },
  ];
  const more: { key: string; label: string; danger?: boolean }[] = [];

  if (st === 'draft') {
    primary.push({ key: 'edit', label: t('kcg.purchaseCenter.list.edit'), type: 'primary' });
    primary.push({ key: 'submit', label: t('kcg.purchaseCenter.list.submitApproval'), type: 'primary' });
    more.push({ key: 'invalidate', label: t('kcg.purchaseCenter.list.invalidate'), danger: true });
  } else if (st === 'approving') {
    primary.push({ key: 'edit', label: t('kcg.purchaseCenter.list.edit'), type: 'primary' });
    primary.push({ key: 'approve', label: t('kcg.purchaseCenter.list.approve'), type: 'primary' });
    more.push({ key: 'invalidate', label: t('kcg.purchaseCenter.list.invalidate'), danger: true });
  } else if (st === 'toShip') {
    primary.push({ key: 'ship', label: t('kcg.purchaseCenter.list.confirmShip'), type: 'primary' });
  } else if (st === 'shipping') {
    primary.push({ key: 'arriveDomestic', label: t('kcg.purchaseCenter.list.confirmDomesticArrival'), type: 'primary' });
    more.push({ key: 'logistics', label: t('kcg.purchaseCenter.list.viewLogistics') });
  } else if (st === 'toReceive' || st === 'partial' || st === 'domesticArrived') {
    primary.push({ key: 'receive', label: t('kcg.purchaseCenter.list.confirmReceive'), type: 'primary' });
  } else if (st === 'done') {
    // 仅查看 + 打印；补货请进详情发起
  }
  // closed: 仅查看
  more.push({ key: 'print', label: t('kcg.purchaseCenter.list.print') });
  if (btn('btn_remove')) more.push({ key: 'delete', label: t('kcg.purchaseCenter.list.delete'), danger: true });
  return { primary, more };
}

async function loadKpi() {
  try {
    const res = await getKpi();
    const data = res?.data || res || {};
    Object.assign(kpi, {
      all: Number(data.all || 0),
      draft: Number(data.draft || 0),
      domesticToShip: Number(data.domesticToShip ?? data.toShip ?? 0),
      firstLegShipping: Number(data.firstLegShipping ?? data.shipping ?? 0),
      done: Number(data.done || 0),
    });
  } catch {
    /* ignore */
  }
}

async function loadData() {
  loading.value = true;
  try {
    const body: Recordable = {
      keyword: query.keyword,
      poScene: query.poScene,
      sourceType: query.sourceType,
      purchaseType: query.purchaseType,
      supplierName: query.supplierName,
      warehouse: query.warehouse,
      buyerName: query.buyerName,
      customerStore: query.customerStore,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
      sidx: query.sidx,
      sort: query.sort,
    };
    if (activeStatus.value === 'domesticToShip') {
      body.poStatusIn = DOMESTIC_TOSHIP_IN;
    } else if (activeStatus.value === 'firstLegShipping') {
      body.poStatusIn = 'shipping';
    } else if (activeStatus.value !== 'all') {
      body.poStatus = activeStatus.value;
    } else if (query.poStatus) {
      body.poStatus = query.poStatus;
    }
    if (query.dateRange?.length === 2) {
      body.startDate = dayjs(query.dateRange[0]).format('YYYY-MM-DD');
      body.endDate = dayjs(query.dateRange[1]).format('YYYY-MM-DD');
    }
    const res = await getList(body);
    const payload = res?.data || res || {};
    list.value = (payload.list || []).map((row: Recordable) => ({ ...row, id: pickId(row) }));
    total.value = Number(payload.pagination?.total || payload.total || list.value.length);
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.purchaseCenter.list.loadFailed'));
  } finally {
    loading.value = false;
  }
}

function onSearch() {
  query.currentPage = 1;
  loadData();
}

function onReset() {
  query.keyword = '';
  query.poScene = undefined;
  query.sourceType = undefined;
  query.purchaseType = undefined;
  query.supplierName = undefined;
  query.warehouse = undefined;
  query.poStatus = undefined;
  query.buyerName = undefined;
  query.customerStore = undefined;
  query.dateRange = undefined;
  activeStatus.value = 'all';
  query.currentPage = 1;
  loadData();
  loadKpi();
}

function onKpiClick(key: string) {
  activeStatus.value = key;
  query.poStatus = undefined;
  query.currentPage = 1;
  loadData();
}

function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.currentPage = 1;
    query.pageSize = pageSize;
  } else {
    query.currentPage = page;
  }
  loadData();
}

function onDetail(row: Recordable, autoEdit = false) {
  // 规则：切换到详情子页面，不盖住左侧菜单栏
  detailCtx.value = { id: pickId(row), record: { ...row }, autoEdit };
  panel.value = 'detail';
}

function onDetailBack() {
  panel.value = 'list';
  detailCtx.value = null;
  loadData();
  loadKpi();
}

function onReplenish(row: Recordable) {
  openReplenishPopup(true, { id: pickId(row), record: { ...row } });
}

function runWithConfirm(title: string, content: string, fn: () => Promise<void>) {
  createConfirm({
    iconType: 'warning',
    title,
    content,
    onOk: async () => {
      try {
        await fn();
        loadData();
        loadKpi();
      } catch (e: any) {
        createMessage.error(e?.message || t('kcg.purchaseCenter.list.operationFailed'));
        throw e;
      }
    },
  });
}

function onBatchDelete() {
  if (!selectedRowKeys.value.length) return;
  createConfirm({
    iconType: 'warning',
    title: t('kcg.purchaseCenter.list.batchDeleteTitle'),
    content: t('kcg.purchaseCenter.list.batchDeleteConfirm', { count: selectedRowKeys.value.length }),
    onOk: async () => {
      await batchDelete([...selectedRowKeys.value]);
      createMessage.success(t('kcg.purchaseCenter.list.deleted'));
      selectedRowKeys.value = [];
      loadData();
      loadKpi();
    },
  });
}

async function handleAction(key: string, row: Recordable) {
  const id = pickId(row);
  switch (key) {
    case 'edit':
      onDetail(row, true);
      break;
    case 'view':
    case 'logistics':
      onDetail(row);
      break;
    case 'replenish':
      onReplenish(row);
      break;
    case 'submit':
      runWithConfirm(t('kcg.purchaseCenter.list.submitConfirmTitle'), t('kcg.purchaseCenter.list.submitConfirm', { poNo: row.poNo || '' }), async () => {
        await submitApprove(id);
        createMessage.success(t('kcg.purchaseCenter.list.submitted'));
      });
      break;
    case 'approve':
      runWithConfirm(t('kcg.purchaseCenter.list.approveConfirmTitle'), t('kcg.purchaseCenter.list.approveConfirm', { poNo: row.poNo || '' }), async () => {
        await approvePass(id);
        createMessage.success(t('kcg.purchaseCenter.list.approved'));
      });
      break;
    case 'delete':
      runWithConfirm(t('kcg.purchaseCenter.list.deleteConfirmTitle'), t('kcg.purchaseCenter.list.deleteConfirm', { poNo: row.poNo || '' }), async () => {
        await del(id);
        createMessage.success(t('kcg.purchaseCenter.list.deleted'));
        selectedRowKeys.value = selectedRowKeys.value.filter((k) => k !== id);
        loadData();
        loadKpi();
      });
      break;
    case 'invalidate':
      runWithConfirm(t('kcg.purchaseCenter.list.voidConfirmTitle'), t('kcg.purchaseCenter.list.voidConfirm', { poNo: row.poNo || '' }), async () => {
        await invalidate(id);
        createMessage.success(t('kcg.purchaseCenter.list.voided'));
      });
      break;
    case 'ship':
      flowRef.value?.openShipModal(row);
      break;
    case 'arriveDomestic':
      runWithConfirm(t('kcg.purchaseCenter.list.confirmDomesticArrival'), t('kcg.purchaseCenter.list.domesticArrivalConfirm'), async () => {
        await markArriveDomestic(id);
        createMessage.success(t('kcg.purchaseCenter.list.domesticArrived'));
      });
      break;
    case 'arrive':
      runWithConfirm(t('kcg.purchaseCenter.list.confirmReceive'), t('kcg.purchaseCenter.list.arrivalConfirm'), async () => {
        await markArrive(id);
        createMessage.success(t('kcg.purchaseCenter.list.arrived'));
      });
      break;
    case 'receive':
      receiveRef.value?.openReceiveModal(row);
      break;
    case 'print':
      await printRow(row);
      break;
    default:
      break;
  }
}

function onExport() {
  const rows =
    selectedRowKeys.value.length > 0
      ? list.value.filter((r) => selectedRowKeys.value.includes(pickId(r)))
      : list.value;
  if (!rows.length) {
    createMessage.warning(t('kcg.purchaseCenter.list.noExportRows'));
    return;
  }
  const header = [
    t('kcg.purchaseCenter.list.columnPoNo'),
    t('kcg.purchaseCenter.list.columnSourceNo'),
    t('kcg.purchaseCenter.list.columnScene'),
    t('kcg.purchaseCenter.list.columnType'),
    t('kcg.purchaseCenter.list.columnSupplier'),
    t('kcg.purchaseCenter.list.columnQuantity'),
    t('kcg.purchaseCenter.list.columnAmount'),
    t('kcg.purchaseCenter.list.columnWarehouse'),
    t('kcg.purchaseCenter.list.columnStatus'),
    t('kcg.purchaseCenter.list.columnBuyer'),
  ];
  const lines = rows.map((r) =>
    [
      r.poNo,
      r.sourceNo,
      localizedEnumLabel(r.poScene, PO_SCENE_OPTIONS, sceneTranslationKeys),
      localizedEnumLabel(r.purchaseType, PURCHASE_TYPE_OPTIONS, purchaseTypeTranslationKeys),
      r.supplierName,
      r.totalQty,
      r.totalAmount,
      r.warehouse,
      localizedEnumLabel(r.poStatus, PO_STATUS_OPTIONS, statusTranslationKeys),
      r.buyerName,
    ]
      .map((v) => `"${String(v ?? '').replaceAll('"', '""')}"`)
      .join(','),
  );
  const bom = '\uFEFF';
  const blob = new Blob([bom + header.join(',') + '\n' + lines.join('\n')], {
    type: 'text/csv;charset=utf-8;',
  });
  const a = document.createElement('a');
  a.href = URL.createObjectURL(blob);
  a.download = `purchase-orders_${dayjs().format('YYYYMMDD_HHmmss')}.csv`;
  a.click();
  URL.revokeObjectURL(a.href);
  createMessage.success(
    selectedRowKeys.value.length
      ? t('kcg.purchaseCenter.list.exportSelected', { count: rows.length })
      : t('kcg.purchaseCenter.list.exportCurrent', { count: rows.length }),
  );
}

function onFieldSetting() {
  createMessage.info(t('kcg.purchaseCenter.list.fieldSettingsHint'));
}

/** 拉取单张采购单完整数据（打印用） */
async function fetchPrintPayload(row: Recordable) {
  const id = pickId(row);
  const res = await getInfo(id);
  const detail = res?.data || res || {};
  return {
    info: { ...row, ...detail, id: detail.id || id },
    items: detail.tableItem || [],
    stores: detail.tableStore || [],
    pays: detail.tablePay || [],
    attaches: detail.tableAttach || [],
    logs: detail.tableLog || [],
  };
}

/** 表格行「打印」：直接生成完整回单，不再借助页面 window.print */
async function printRow(row: Recordable) {
  try {
    const payload = await fetchPrintPayload(row);
    printPurchaseOrder(payload);
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.purchaseCenter.list.printFailed'));
  }
}

function onPrintSelected() {
  if (!selectedRowKeys.value.length) {
    createMessage.warning(t('kcg.purchaseCenter.list.printSelect'));
    return;
  }
  const rows = list.value.filter((r) => selectedRowKeys.value.includes(pickId(r)));
  if (!rows.length) {
    createMessage.warning(t('kcg.purchaseCenter.list.printSelect'));
    return;
  }
  printMany(rows);
}

/** 批量打印：多张采购单各自分页 */
async function printMany(rows: Recordable[]) {
  try {
    const payloads = await Promise.all(rows.map((r) => fetchPrintPayload(r)));
    printPurchaseOrders(payloads);
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.purchaseCenter.list.printFailed'));
  }
}

function onReloaded() {
  loadData();
  loadKpi();
}

function onDetailChanged() {
  loadData();
  loadKpi();
}

onMounted(async () => {
  if (route.query.poNo) query.keyword = String(route.query.poNo);
  await Promise.all([loadKpi(), loadData()]);
});
// 菜单切换复用组件时 onMounted 不再触发，靠 activated + 路由监听保证每次点菜单都刷新
const route = useRoute();
function resetToList() {
  if (panel.value !== 'list') {
    panel.value = 'list';
    detailCtx.value = null;
  }
}
onActivated(async () => {
  resetToList();
  await Promise.all([loadKpi(), loadData()]);
});
watch(
  () => route.fullPath,
  async () => {
    resetToList();
    query.keyword = route.query.poNo ? String(route.query.poNo) : '';
    query.currentPage = 1;
    await Promise.all([loadKpi(), loadData()]);
  },
);
</script>

<template>
  <!-- 详情/编辑：内容区子页面，左侧菜单仍在 -->
  <Detail
    v-if="panel === 'detail' && detailCtx"
    :id="detailCtx.id"
    :record="detailCtx.record"
    :auto-edit="!!detailCtx.autoEdit"
    @back="onDetailBack"
    @replenish="onReplenish"
    @changed="onDetailChanged"
  />
  <div v-else class="pc-page">
    <!-- 标题区：左标题右按钮 -->
    <div class="pc-head">
      <div class="pc-title">{{ t('kcg.purchaseCenter.list.title') }}</div>
      <div class="pc-head-actions">
          <a-button type="primary" @click="go('/kcg/sellingProducts/index')">{{ t('kcg.purchaseCenter.directCreate') }}</a-button>
        <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">{{ t('kcg.purchaseCenter.list.batchDelete') }}</a-button>
        <a-button @click="onExport"><ExportOutlined /> {{ t('kcg.purchaseCenter.list.batchExport') }}</a-button>
        <a-button @click="onPrintSelected"><PrinterOutlined /> {{ t('kcg.purchaseCenter.list.printSelected') }}</a-button>
        <a-button @click="onFieldSetting"><SettingOutlined /> {{ t('kcg.purchaseCenter.list.fieldSettings') }}</a-button>
      </div>
    </div>

    <!-- KPI：图标 + 文案 + 数字 -->
    <div class="pc-kpi">
      <div
        v-for="card in kpiCards"
        :key="card.key"
        class="pc-kpi-card"
        :class="[`tone-${card.tone}`, { active: activeStatus === card.key }]"
        @click="onKpiClick(card.key)"
      >
        <div class="pc-kpi-icon" :class="`tone-${card.tone}`">
          <component :is="card.icon" />
        </div>
        <div class="pc-kpi-body">
          <div class="pc-kpi-label">{{ card.label }}</div>
          <div class="pc-kpi-value">{{ card.value }}</div>
        </div>
      </div>
    </div>

    <!-- 筛选：关键词 / 供应商 / 国内仓库 / 采购状态 + 查询重置，同一行 -->
    <div class="pc-filter">
      <div class="pc-filter-row">
        <a-input
          v-model:value="query.keyword"
          allow-clear
          class="pc-filter-keyword"
          :placeholder="t('kcg.purchaseCenter.list.keywordPlaceholder')"
          @press-enter="onSearch"
        >
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-input
          v-model:value="query.supplierName"
          allow-clear
          class="pc-filter-item"
          :placeholder="t('kcg.purchaseCenter.list.supplierPlaceholder')"
        />
        <a-select
          v-model:value="query.warehouse"
          allow-clear
          class="pc-filter-item"
          :placeholder="t('kcg.purchaseCenter.list.warehousePlaceholder')"
          :options="warehouseOptions"
        />
        <a-select
          v-model:value="query.poStatus"
          allow-clear
          class="pc-filter-item"
          :placeholder="t('kcg.purchaseCenter.list.statusPlaceholder')"
          :options="purchaseStatusOptions"
        />
        <div class="pc-filter-actions">
          <a-button type="primary" class="pc-btn-primary" @click="onSearch"><SearchOutlined /> {{ t('kcg.purchaseCenter.list.search') }}</a-button>
          <a-button @click="onReset">{{ t('kcg.purchaseCenter.list.reset') }}</a-button>
        </div>
      </div>
    </div>

    <!-- 表格卡片 -->
    <div class="pc-table-wrap">
      <a-table
        row-key="id"
        size="middle"
        :loading="loading"
        :columns="columns"
        :data-source="list"
        :pagination="false"
        :scroll="{ x: 1780 }"
        :row-selection="{ selectedRowKeys, onChange: (keys) => (selectedRowKeys = keys as string[]) }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'poNo'">
            <a class="pc-po-link" @click.prevent="onDetail(record)">{{ record.poNo || '—' }}</a>
          </template>
          <template v-else-if="column.key === 'sourceNo'">{{ record.sourceNo || '—' }}</template>
          <template v-else-if="column.key === 'poScene'">{{ localizedEnumLabel(record.poScene, PO_SCENE_OPTIONS, sceneTranslationKeys) }}</template>
          <template v-else-if="column.key === 'purchaseType'">{{ localizedEnumLabel(record.purchaseType, PURCHASE_TYPE_OPTIONS, purchaseTypeTranslationKeys) }}</template>
          <template v-else-if="column.key === 'totalAmount'">
            <span class="pc-money">{{ money(record.totalAmount) }}</span>
          </template>
          <template v-else-if="column.key === 'expectArriveDate'">{{ fmtDate(record.expectArriveDate) }}</template>
          <template v-else-if="column.key === 'poStatus'">
            <span class="pc-status" :class="`st-${record.poStatus || 'draft'}`">{{ localizedEnumLabel(record.poStatus, PO_STATUS_OPTIONS, statusTranslationKeys) }}</span>
          </template>
          <template v-else-if="column.key === 'action'">
            <div class="pc-ops">
              <a class="pc-link" @click.prevent="handleAction('view', record)">{{ t('kcg.purchaseCenter.list.view') }}</a>
              <template v-for="act in rowActions(record).primary.filter((a) => a.key !== 'view')" :key="act.key">
                <a class="pc-link" @click.prevent="handleAction(act.key, record)">{{ act.label }}</a>
              </template>
              <a-dropdown v-if="rowActions(record).more.length">
                <a class="pc-link" @click.prevent>{{ t('kcg.purchaseCenter.list.more') }} <DownOutlined /></a>
                <template #overlay>
                  <a-menu @click="({ key }) => handleAction(String(key), record)">
                    <a-menu-item v-for="m in rowActions(record).more" :key="m.key" :danger="m.danger">{{ m.label }}</a-menu-item>
                  </a-menu>
                </template>
              </a-dropdown>
            </div>
          </template>
          <template v-else>{{ record[column.dataIndex] ?? '—' }}</template>
        </template>
      </a-table>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
    </div>

  </div>
  <ReplenishForm @register="registerReplenish" @reload="onReloaded" />
  <LogisticsFlowModal ref="flowRef" @done="onReloaded" />
  <ReceiveModal ref="receiveRef" @done="onReloaded" />
</template>

<style scoped>
.pc-page {
  --pc-primary: #7c6bf0;
  --pc-primary-soft: #efeaff;
  --pc-primary-border: #d9d0ff;
  --pc-bg: #f3f4f8;
  --pc-card: #fff;
  --pc-text: #1f2937;
  --pc-muted: #6b7280;
  padding: 20px 20px 14px;
  background: var(--pc-bg);
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 0;
  overflow: hidden;
  box-sizing: border-box;
}
.pc-page > .pc-head,
.pc-page > .pc-kpi,
.pc-page > .pc-filter {
  flex-shrink: 0;
}
.pc-page > .pc-table-wrap {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}
.pc-page > .pc-table-wrap > :deep(.ant-table-wrapper) {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.pc-page > .pc-table-wrap > .kcg-pager {
  flex-shrink: 0;
}
.pc-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  gap: 16px;
}
.pc-title {
  font-size: 24px;
  font-weight: 700;
  color: var(--pc-text);
  line-height: 1.2;
}
.pc-head-actions {
  display: flex;
  gap: 8px;
  flex-shrink: 0;
}
.pc-btn-primary {
  background: var(--pc-primary) !important;
  border-color: var(--pc-primary) !important;
}
.pc-kpi {
  display: grid;
  grid-template-columns: repeat(5, minmax(0, 1fr));
  gap: 12px;
  margin-bottom: 16px;
}
.pc-kpi-card {
  display: flex;
  align-items: center;
  gap: 10px;
  background: var(--pc-card);
  border: 1px solid #e8eaf0;
  border-radius: 10px;
  padding: 14px 12px;
  cursor: pointer;
  box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04);
  transition: all 0.15s;
}
.pc-kpi-card:hover,
.pc-kpi-card.active {
  border-color: var(--pc-primary-border);
  box-shadow: 0 4px 12px rgba(124, 107, 240, 0.12);
}
.pc-kpi-card.active {
  background: var(--pc-primary-soft);
}
.pc-kpi-icon {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  flex-shrink: 0;
}
.pc-kpi-icon.tone-purple { background: #efeaff; color: #7c6bf0; }
.pc-kpi-icon.tone-gray { background: #f3f4f6; color: #6b7280; }
.pc-kpi-icon.tone-orange { background: #fff7ed; color: #ea580c; }
.pc-kpi-icon.tone-blue { background: #eff6ff; color: #2563eb; }
.pc-kpi-icon.tone-gold { background: #fffbeb; color: #d97706; }
.pc-kpi-icon.tone-cyan { background: #ecfeff; color: #0891b2; }
.pc-kpi-icon.tone-pink { background: #fdf2f8; color: #db2777; }
.pc-kpi-icon.tone-green { background: #ecfdf5; color: #16a34a; }
.pc-kpi-body { min-width: 0; }
.pc-kpi-label {
  color: var(--pc-muted);
  font-size: 12px;
  white-space: nowrap;
}
.pc-kpi-value {
  margin-top: 2px;
  font-size: 22px;
  font-weight: 700;
  color: var(--pc-text);
  line-height: 1.1;
}
.pc-filter {
  background: var(--pc-card);
  border: 1px solid #e8eaf0;
  border-radius: 10px;
  padding: 12px 14px;
  margin-bottom: 16px;
  box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04);
}
.pc-filter-row {
  display: flex;
  align-items: center;
  flex-wrap: nowrap;
  gap: 8px;
  min-width: 0;
}
.pc-filter-keyword {
  flex: 1.4 1 0;
  min-width: 180px;
}
.pc-filter-item {
  flex: 1 1 0;
  min-width: 120px;
}
.pc-filter-actions {
  display: flex;
  gap: 8px;
  flex-shrink: 0;
  margin-left: auto;
}
.pc-table-wrap {
  background: var(--pc-card);
  border: 1px solid #e8eaf0;
  border-radius: 10px;
  padding: 4px 4px 0;
  box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04);
  overflow: hidden;
}
.pc-table-wrap :deep(.ant-table-thead > tr > th) {
  background: #f8f7fc !important;
  color: #374151;
  font-weight: 600;
}
.pc-po-link {
  color: var(--pc-primary);
  font-weight: 600;
}
.pc-money {
  font-variant-numeric: tabular-nums;
  font-weight: 600;
}
.pc-ops {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 6px 8px;
}
.pc-link {
  color: var(--pc-primary);
  white-space: nowrap;
}
.pc-btn-replenish {
  background: #16a34a !important;
  border-color: #16a34a !important;
  color: #fff !important;
  border-radius: 4px;
  font-size: 12px;
  height: 24px;
  padding: 0 8px;
}
.pc-status {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 999px;
  font-size: 12px;
  line-height: 18px;
  background: #f3f4f6;
  color: #4b5563;
}
.pc-status.st-draft { background: #f3f4f6; color: #6b7280; }
.pc-status.st-approving { background: #fff7ed; color: #ea580c; }
.pc-status.st-toShip { background: #fffbeb; color: #d97706; }
.pc-status.st-shipping { background: #efeaff; color: #6d5bd0; }
.pc-status.st-toReceive,
.pc-status.st-domesticArrived,
.pc-status.st-partial { background: #fdf2f8; color: #db2777; }
.pc-status.st-done { background: #ecfdf5; color: #16a34a; }
.pc-status.st-closed { background: #f3f4f6; color: #9ca3af; }
.pc-pagebar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 12px 14px;
  color: var(--pc-muted);
  border-top: 1px solid #f0f1f5;
}
.pc-pagebar-left { font-size: 13px; }
.pc-selected { margin-left: 10px; color: var(--pc-primary); }
@media (max-width: 1100px) {
  .pc-kpi { grid-template-columns: repeat(5, minmax(0, 1fr)); }
  .pc-filter-row { flex-wrap: wrap; }
  .pc-filter-keyword,
  .pc-filter-item { min-width: 140px; }
  .pc-filter-actions { margin-left: 0; }
}
@media (max-width: 720px) {
  .pc-kpi { grid-template-columns: repeat(2, minmax(0, 1fr)); }
}
</style>

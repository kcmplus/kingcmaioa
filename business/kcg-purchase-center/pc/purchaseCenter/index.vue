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
  displayStatus,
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

const kpiCards = computed(() => [
  { key: 'all', label: '全部采购单', value: kpi.all, icon: FileTextOutlined, tone: 'purple' },
  { key: 'draft', label: '草稿', value: kpi.draft, icon: FormOutlined, tone: 'gray' },
  { key: 'domesticToShip', label: '待发货', value: kpi.domesticToShip, icon: ShoppingOutlined, tone: 'blue' },
  { key: 'firstLegShipping', label: '国内在途', value: kpi.firstLegShipping, icon: CarOutlined, tone: 'cyan' },
  { key: 'done', label: '已完成', value: kpi.done, icon: CheckCircleOutlined, tone: 'green' },
]);

const columns = [
  { title: '采购单号', dataIndex: 'poNo', key: 'poNo', width: 168, fixed: 'left' },
  { title: '来源单号', dataIndex: 'sourceNo', key: 'sourceNo', width: 140 },
  { title: '采购场景', dataIndex: 'poScene', key: 'poScene', width: 120 },
  { title: '采购类型', dataIndex: 'purchaseType', key: 'purchaseType', width: 110 },
  { title: '供应商', dataIndex: 'supplierName', key: 'supplierName', width: 150 },
  { title: '商品摘要', dataIndex: 'productSummary', key: 'productSummary', width: 90 },
  { title: '采购数量', dataIndex: 'totalQty', key: 'totalQty', width: 90 },
  { title: '采购金额', dataIndex: 'totalAmount', key: 'totalAmount', width: 110 },
  { title: '国内仓库', dataIndex: 'consolWarehouse', key: 'consolWarehouse', width: 130 },
  { title: '预计到货', dataIndex: 'expectArriveDate', key: 'expectArriveDate', width: 110 },
  { title: '当前状态', dataIndex: 'poStatus', key: 'poStatus', width: 100 },
  { title: '采购专员', dataIndex: 'buyerName', key: 'buyerName', width: 90 },
  { title: '操作', key: 'action', width: 220, fixed: 'right' },
];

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
    { key: 'view', label: '详情' },
  ];
  const more: { key: string; label: string; danger?: boolean }[] = [];

  if (st === 'draft') {
    primary.push({ key: 'edit', label: '编辑', type: 'primary' });
    primary.push({ key: 'submit', label: '提交审批', type: 'primary' });
    more.push({ key: 'invalidate', label: '作废', danger: true });
  } else if (st === 'approving') {
    primary.push({ key: 'edit', label: '编辑', type: 'primary' });
    primary.push({ key: 'approve', label: '审批通过', type: 'primary' });
    more.push({ key: 'invalidate', label: '作废', danger: true });
  } else if (st === 'toShip') {
    primary.push({ key: 'ship', label: '确认发货', type: 'primary' });
  } else if (st === 'shipping') {
    primary.push({ key: 'arriveDomestic', label: '确认到达国内仓', type: 'primary' });
    more.push({ key: 'logistics', label: '查看物流' });
  } else if (st === 'toReceive' || st === 'partial' || st === 'domesticArrived') {
    primary.push({ key: 'receive', label: '确认收货', type: 'primary' });
  } else if (st === 'done') {
    // 仅查看 + 打印；补货请进详情发起
  }
  // closed: 仅查看
  more.push({ key: 'print', label: '打印' });
  if (btn('btn_remove')) more.push({ key: 'delete', label: '删除', danger: true });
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
    createMessage.error(e?.message || '加载采购单失败');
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
        createMessage.error(e?.message || '操作失败');
        throw e;
      }
    },
  });
}

function onBatchDelete() {
  if (!selectedRowKeys.value.length) return;
  createConfirm({
    iconType: 'warning',
    title: '批量删除',
    content: `确认删除选中的 ${selectedRowKeys.value.length} 条采购单？删除后不可恢复。`,
    onOk: async () => {
      await batchDelete([...selectedRowKeys.value]);
      createMessage.success('已删除');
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
      runWithConfirm('提交审批', `确认提交采购单 ${row.poNo || ''} 进入审批？`, async () => {
        await submitApprove(id);
        createMessage.success('已提交审批');
      });
      break;
    case 'approve':
      runWithConfirm('审批通过', `确认通过采购单 ${row.poNo || ''}？通过后进入待发货。`, async () => {
        await approvePass(id);
        createMessage.success('审批通过');
      });
      break;
    case 'delete':
      runWithConfirm('删除采购单', `确认删除采购单 ${row.poNo || ''}？删除后不可恢复。`, async () => {
        await del(id);
        createMessage.success('已删除');
        selectedRowKeys.value = selectedRowKeys.value.filter((k) => k !== id);
        loadData();
        loadKpi();
      });
      break;
    case 'invalidate':
      runWithConfirm('作废采购单', `作废后不可恢复业务流转，确认作废 ${row.poNo || ''}？`, async () => {
        await invalidate(id);
        createMessage.success('已作废');
      });
      break;
    case 'ship':
      flowRef.value?.openShipModal(row);
      break;
    case 'arriveDomestic':
      runWithConfirm('确认到达国内仓', `确认货物已到达国内仓库？状态将变为待收货。`, async () => {
        await markArriveDomestic(id);
        createMessage.success('已到达国内仓库');
      });
      break;
    case 'arrive':
      runWithConfirm('确认到货', `确认货物已到达国内仓库？状态将变为待收货。`, async () => {
        await markArrive(id);
        createMessage.success('已到货');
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
    createMessage.warning('当前没有可导出的数据');
    return;
  }
  const header = ['采购单号', '来源单号', '采购场景', '采购类型', '供应商', '数量', '金额', '仓库', '状态', '采购专员'];
  const lines = rows.map((r) =>
    [
      r.poNo,
      r.sourceNo,
      labelOf(PO_SCENE_OPTIONS, r.poScene),
      labelOf(PURCHASE_TYPE_OPTIONS, r.purchaseType),
      r.supplierName,
      r.totalQty,
      r.totalAmount,
      r.warehouse,
      displayStatus(r).label,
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
  a.download = `采购单_${dayjs().format('YYYYMMDD_HHmmss')}.csv`;
  a.click();
  URL.revokeObjectURL(a.href);
  createMessage.success(
    selectedRowKeys.value.length ? `已导出选中 ${rows.length} 条` : `已导出当前页 ${rows.length} 条`,
  );
}

function onFieldSetting() {
  createMessage.info('字段设置可按业务需要扩展列显隐');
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
    createMessage.error(e?.message || '生成打印单据失败');
  }
}

function onPrintSelected() {
  if (!selectedRowKeys.value.length) {
    createMessage.warning('请先勾选要打印的采购单');
    return;
  }
  const rows = list.value.filter((r) => selectedRowKeys.value.includes(pickId(r)));
  if (!rows.length) {
    createMessage.warning('请先勾选要打印的采购单');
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
    createMessage.error(e?.message || '生成打印单据失败');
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
      <div class="pc-title">采购单</div>
      <div class="pc-head-actions">
          <a-button type="primary" @click="go('/kcg/sellingProducts/index')">{{ t('kcg.purchaseCenter.directCreate') }}</a-button>
        <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button @click="onExport"><ExportOutlined /> 批量导出</a-button>
        <a-button @click="onPrintSelected"><PrinterOutlined /> 打印采购单</a-button>
        <a-button @click="onFieldSetting"><SettingOutlined /> 字段设置</a-button>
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
          placeholder="采购单号 / 来源单号 / SKU / 商品 / 供应商"
          @press-enter="onSearch"
        >
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-input
          v-model:value="query.supplierName"
          allow-clear
          class="pc-filter-item"
          placeholder="供应商"
        />
        <a-select
          v-model:value="query.warehouse"
          allow-clear
          class="pc-filter-item"
          placeholder="国内仓库"
          :options="WAREHOUSE_OPTIONS"
        />
        <a-select
          v-model:value="query.poStatus"
          allow-clear
          class="pc-filter-item"
          placeholder="采购状态"
          :options="PO_STATUS_OPTIONS"
        />
        <div class="pc-filter-actions">
          <a-button type="primary" class="pc-btn-primary" @click="onSearch"><SearchOutlined /> 查询</a-button>
          <a-button @click="onReset">重置</a-button>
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
          <template v-else-if="column.key === 'poScene'">{{ labelOf(PO_SCENE_OPTIONS, record.poScene) }}</template>
          <template v-else-if="column.key === 'purchaseType'">{{ labelOf(PURCHASE_TYPE_OPTIONS, record.purchaseType) }}</template>
          <template v-else-if="column.key === 'totalAmount'">
            <span class="pc-money">{{ money(record.totalAmount) }}</span>
          </template>
          <template v-else-if="column.key === 'expectArriveDate'">{{ fmtDate(record.expectArriveDate) }}</template>
          <template v-else-if="column.key === 'poStatus'">
            <span class="pc-status" :class="`st-${record.poStatus || 'draft'}`">{{ displayStatus(record).label }}</span>
          </template>
          <template v-else-if="column.key === 'action'">
            <div class="pc-ops">
              <a class="pc-link" @click.prevent="handleAction('view', record)">详情</a>
              <template v-for="act in rowActions(record).primary.filter((a) => a.key !== 'view')" :key="act.key">
                <a class="pc-link" @click.prevent="handleAction(act.key, record)">{{ act.label }}</a>
              </template>
              <a-dropdown v-if="rowActions(record).more.length">
                <a class="pc-link" @click.prevent>更多 <DownOutlined /></a>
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

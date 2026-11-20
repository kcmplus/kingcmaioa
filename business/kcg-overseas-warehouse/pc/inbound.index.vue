<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import {
  CheckCircleOutlined,
  ClockCircleOutlined,
  FileTextOutlined,
  PlusOutlined,
  SearchOutlined,
  CalculatorOutlined,
} from '@ant-design/icons-vue';
import { Modal } from 'ant-design-vue';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import {
  arrivedShipOptions,
  batchDelete,
  createFromFirstMile,
  del,
  getKpi,
  getList,
} from '#/api/kcg/overseasInbound';
import { warehouseOptions } from '#/api/kcg/overseasWarehouse';
import Alloc from './Alloc.vue';
import KcgListPager from '../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgOverseasInbound' });

const route = useRoute();
const router = useRouter();
const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);
const loading = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);
const total = ref(0);
const activeStatus = ref('all');
const panel = ref<'list' | 'alloc'>('list');
const allocId = ref('');
const createOpen = ref(false);
const shipOpts = ref<Recordable[]>([]);
const selectedShipId = ref<string>();
const creating = ref(false);
const whOpts = ref<{ label: string; value: string }[]>([]);

const kpi = reactive({
  all: 0,
  pending_accept: 0,
  pending_alloc: 0,
  inbounded: 0,
});

const query = reactive({
  keyword: '',
  status: undefined as string | undefined,
  warehouseCode: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const kpiCards = computed(() => [
  { key: 'all', label: '全部入库单', value: kpi.all, icon: FileTextOutlined, tone: 'purple' },
  { key: 'pending_accept', label: '待验收', value: kpi.pending_accept, icon: ClockCircleOutlined, tone: 'orange' },
  { key: 'pending_alloc', label: '待分摊', value: kpi.pending_alloc, icon: CalculatorOutlined, tone: 'blue' },
  { key: 'inbounded', label: '已完成', value: kpi.inbounded, icon: CheckCircleOutlined, tone: 'green' },
]);

const columns = [
  { title: '入库单号', dataIndex: 'inboundNo', key: 'inboundNo', width: 170 },
  { title: '来源头程', dataIndex: 'shipNo', key: 'shipNo', width: 150 },
  { title: '美国仓', dataIndex: 'warehouseName', key: 'warehouseName', width: 140 },
  { title: '到仓箱数', dataIndex: 'boxCount', key: 'boxCount', width: 100 },
  { title: '实收商品', dataIndex: 'actualQtyTotal', key: 'actualQtyTotal', width: 100 },
  { title: '费用分摊', key: 'allocStatus', width: 110 },
  { title: '入库状态', dataIndex: 'status', key: 'status', width: 110 },
  { title: '操作', key: 'action', width: 160, fixed: 'right' },
];

const STATUS_LABEL: Recordable = {
  pending_accept: '待验收',
  pending_alloc: '待分摊',
  inbounded: '已入库',
};

const ALLOC_LABEL: Recordable = {
  pending: '待计算',
  done: '已完成',
};

function pickId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || '').trim();
}

function statusColor(st: string) {
  if (st === 'pending_accept') return 'orange';
  if (st === 'pending_alloc') return 'gold';
  if (st === 'inbounded') return 'green';
  return 'default';
}

function allocLabel(row: Recordable) {
  if (row.status === 'pending_accept') return '待到仓';
  if (row.allocStatus === 'done' || row.status === 'inbounded') return '已完成';
  return '待计算';
}

async function loadKpi() {
  try {
    const res: any = await getKpi();
    const data = res?.data || res || {};
    kpi.all = Number(data.all || 0);
    kpi.pending_accept = Number(data.pending_accept || 0);
    kpi.pending_alloc = Number(data.pending_alloc || 0);
    kpi.inbounded = Number(data.inbounded || 0);
  } catch {
    /* ignore */
  }
}

async function reload() {
  loading.value = true;
  try {
    const res: any = await getList({
      keyword: query.keyword || undefined,
      status: activeStatus.value === 'all' ? query.status : activeStatus.value,
      warehouseCode: query.warehouseCode,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
    });
    const data = res?.data || res || {};
    list.value = data.list || [];
    total.value = Number(data.pagination?.total ?? data.total ?? list.value.length);
    await loadKpi();
  } catch (e: any) {
    createMessage.error(e?.message || '加载失败');
  } finally {
    loading.value = false;
  }
}

function onKpiClick(key: string) {
  activeStatus.value = key;
  query.currentPage = 1;
  reload();
}

function goAlloc(row: Recordable) {
  allocId.value = pickId(row);
  panel.value = 'alloc';
}

function backList() {
  panel.value = 'list';
  allocId.value = '';
  reload();
}

async function openCreate() {
  selectedShipId.value = undefined;
  createOpen.value = true;
  try {
    const res: any = await arrivedShipOptions();
    shipOpts.value = res?.data || res || [];
  } catch {
    shipOpts.value = [];
  }
}

async function doCreate() {
  if (!selectedShipId.value) {
    createMessage.warning('请选择已到仓的头程单');
    return;
  }
  creating.value = true;
  try {
    const res: any = await createFromFirstMile(selectedShipId.value);
    const data = res?.data || res || {};
    createMessage.success(data.existed ? '已存在入库单，正在打开' : '已生成入库验收单');
    createOpen.value = false;
    allocId.value = String(data.id || '');
    panel.value = 'alloc';
  } catch (e: any) {
    createMessage.error(e?.message || '创建失败');
  } finally {
    creating.value = false;
  }
}

function rowActions(row: Recordable) {
  const st = row.status;
  if (st === 'pending_alloc') {
    return [{ key: 'alloc', label: '办理分摊', tone: 'primary' }];
  }
  if (st === 'pending_accept') {
    return [{ key: 'accept', label: '验收', tone: 'warning' }];
  }
  return [{ key: 'view', label: '详情', tone: 'link' }];
}

function onAction(key: string, row: Recordable) {
  goAlloc(row);
}


function pickDelId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || '').trim();
}
function onDelete(row: Recordable) {
  const id = pickDelId(row);
  if (!id) return;
  createConfirm({
    iconType: 'warning',
    title: '确认删除',
    content: '确认删除该入库单？删除后不可恢复。',
    onOk: async () => {
      await del(id);
      createMessage.success('已删除');
      selectedRowKeys.value = selectedRowKeys.value.filter((k) => k !== id);
      reload();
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
      await batchDelete([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      reload();
    },
  });
}

onMounted(async () => {
  try {
    const res: any = await warehouseOptions();
    const arr = res?.data || res || [];
    whOpts.value = (Array.isArray(arr) ? arr : [])
      .map((x: any) => ({
        label: x.warehouseName || x.whName || x.label || x.name,
        value: x.warehouseCode || x.whCode || x.code || x.value,
      }))
      .filter((x) => !!x.value);
  } catch {
    whOpts.value = [];
  }
  const qid = String(route.query.id || '').trim();
  if (qid) {
    allocId.value = qid;
    panel.value = 'alloc';
    router.replace({ query: { ...route.query, id: undefined } });
  }
  reload();
});
</script>

<template>
  <div class="oi-page">
    <Alloc v-if="panel === 'alloc'" :id="allocId" @back="backList" @done="backList" />

    <template v-else>
      <div class="oi-kpi">
        <div
          v-for="card in kpiCards"
          :key="card.key"
          class="oi-kpi-card"
          :class="[`tone-${card.tone}`, { active: activeStatus === card.key }]"
          @click="onKpiClick(card.key)"
        >
          <div class="oi-kpi-icon" :class="`tone-${card.tone}`">
            <component :is="card.icon" />
          </div>
          <div class="oi-kpi-body">
            <div class="oi-kpi-label">{{ card.label }}</div>
            <div class="oi-kpi-value">{{ card.value }}</div>
          </div>
        </div>
      </div>

      <div class="oi-filter">
        <a-input
          v-model:value="query.keyword"
          allow-clear
          placeholder="头程单号 / 入库单号"
          style="width: 240px"
          @press-enter="reload"
        >
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-select
          v-model:value="query.status"
          allow-clear
          placeholder="入库状态"
          style="width: 140px"
          :options="[
            { label: '待验收', value: 'pending_accept' },
            { label: '待分摊', value: 'pending_alloc' },
            { label: '已入库', value: 'inbounded' },
          ]"
        />
        <a-select
          v-model:value="query.warehouseCode"
          allow-clear
          placeholder="美国仓库"
          style="width: 180px"
          :options="whOpts"
        />
        <a-button type="primary" @click="reload">查询</a-button>
        <a-button type="primary" class="oi-btn-create" @click="openCreate">
          <template #icon><PlusOutlined /></template>
          新建入库验收
        </a-button>
      </div>

      <a-table
        :columns="columns"
        :data-source="list"
        :loading="loading"
        :pagination="false"
        row-key="id"
        size="middle"
        :scroll="{ x: 1100 }"
       :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'inboundNo'">
            <a class="oi-link" @click="goAlloc(record)">{{ record.inboundNo }}</a>
          </template>
          <template v-else-if="column.key === 'boxCount'">
            {{ record.boxCount != null ? `${record.boxCount} 箱` : '—' }}
          </template>
          <template v-else-if="column.key === 'actualQtyTotal'">
            {{ record.actualQtyTotal != null ? `${record.actualQtyTotal} 件` : '—' }}
          </template>
          <template v-else-if="column.key === 'allocStatus'">
            <a-tag :color="record.allocStatus === 'done' || record.status === 'inbounded' ? 'green' : 'default'">
              {{ allocLabel(record) }}
            </a-tag>
          </template>
          <template v-else-if="column.key === 'status'">
            <a-tag :color="statusColor(record.status)">
              {{ STATUS_LABEL[record.status] || record.status }}
            </a-tag>
          </template>
          <template v-else-if="column.key === 'action'">
            <a-space>
              <a
                v-for="act in rowActions(record)"
                :key="act.key"
                :class="['oi-act', act.tone]"
                @click="onAction(act.key, record)"
              >{{ act.label }}</a>
              <a v-if="btn('btn_remove')" class="oi-act danger" style="color:#dc2626" @click="onDelete(record)">删除</a>
            </a-space>
          </template>
        </template>
      </a-table>

      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="reload"
      />
    </template>

    <Modal
      v-model:open="createOpen"
      title="新建入库验收"
      :confirm-loading="creating"
      ok-text="生成入库单"
      @ok="doCreate"
    >
      <p class="mb-2">选择已到仓且尚未生成入库单的头程：</p>
      <a-select
        v-model:value="selectedShipId"
        show-search
        option-filter-prop="label"
        placeholder="选择头程单"
        style="width: 100%"
        :options="shipOpts.map((s) => ({
          label: `${s.shipNo} · ${s.toWarehouse || s.toWarehouseCode || ''}`,
          value: s.id,
        }))"
      />
    </Modal>
  </div>
</template>

<style scoped>
.oi-page {
  --oi-primary: #7c6bf0;
  --oi-primary-soft: #efeaff;
  --oi-primary-border: #d9d0ff;
  --oi-bg: #f3f4f8;
  --oi-card: #fff;
  --oi-text: #1f2937;
  --oi-muted: #6b7280;
  padding: 20px 20px 28px;
  background: var(--oi-bg);
  min-height: 100%;
}
.oi-kpi {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 12px;
  margin-bottom: 16px;
}
.oi-kpi-card {
  display: flex;
  align-items: center;
  gap: 10px;
  background: var(--oi-card);
  border: 1px solid #e8eaf0;
  border-radius: 10px;
  padding: 14px 12px;
  cursor: pointer;
  box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04);
  transition: all 0.15s;
}
.oi-kpi-card:hover,
.oi-kpi-card.active {
  border-color: var(--oi-primary-border);
  box-shadow: 0 4px 12px rgba(124, 107, 240, 0.12);
}
.oi-kpi-card.active {
  background: var(--oi-primary-soft);
}
.oi-kpi-icon {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  flex-shrink: 0;
}
.oi-kpi-icon.tone-purple { background: #efeaff; color: #7c6bf0; }
.oi-kpi-icon.tone-orange { background: #fff7ed; color: #ea580c; }
.oi-kpi-icon.tone-blue { background: #eff6ff; color: #2563eb; }
.oi-kpi-icon.tone-green { background: #ecfdf5; color: #16a34a; }
.oi-kpi-body { min-width: 0; }
.oi-kpi-label {
  color: var(--oi-muted);
  font-size: 12px;
  white-space: nowrap;
}
.oi-kpi-value {
  margin-top: 2px;
  font-size: 22px;
  font-weight: 700;
  color: var(--oi-text);
  line-height: 1.1;
}
.oi-filter {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  align-items: center;
  margin-bottom: 12px;
  padding: 12px 14px;
  background: var(--oi-card);
  border-radius: 10px;
  border: 1px solid #e8eaf0;
  box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04);
}
.oi-btn-create {
  margin-left: auto;
  background: var(--oi-primary) !important;
  border-color: var(--oi-primary) !important;
}
.oi-link { color: #7367f0; cursor: pointer; }
.oi-act { cursor: pointer; font-size: 13px; }
.oi-act.link { color: #7367f0; }
.oi-act.primary { color: #1677ff; font-weight: 600; }
.oi-act.warning { color: #d97706; font-weight: 600; }
.oi-pager { margin-top: 12px; display: flex; justify-content: flex-end; }
.mb-2 { margin-bottom: 8px; color: #4b5563; }
@media (max-width: 720px) {
  .oi-kpi { grid-template-columns: repeat(2, minmax(0, 1fr)); }
  .oi-btn-create { margin-left: 0; }
}

/* sticky pager shell (aligned with customerCenter) */
.oi-page {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 0;
  overflow: hidden;
  box-sizing: border-box;
}
.oi-page > .oi-head,
.oi-page > .oi-kpi,
.oi-page > .oi-filter {
  flex-shrink: 0;
}
.oi-page > :deep(.ant-table-wrapper) {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.oi-page > .kcg-pager {
  flex-shrink: 0;
}

</style>

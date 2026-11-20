<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import {
  CheckCircleOutlined,
  ClockCircleOutlined,
  FileTextOutlined,
  SearchOutlined,
  SyncOutlined,
} from '@ant-design/icons-vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import KcgListPager from '../_shared/KcgListPager.vue';
import { getDetail, getKpi, getList, updateLines, updateStatus,  del, batchDelete } from '#/api/kcg/inboundException';

defineOptions({ name: 'KcgInboundException' });

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const loading = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const activeStatus = ref('all');
const detailLines = ref<Recordable[]>([]);
const current = reactive<Recordable>({});

const [registerDetail, { openModal: openDetail, closeModal: closeDetail, setModalProps }] = useModal();

const kpi = reactive({
  all: 0,
  open: 0,
  processing: 0,
  closed: 0,
});

const query = reactive({
  keyword: '',
  bizType: undefined as string | undefined,
  warehouseCode: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const kpiCards = computed(() => [
  { key: 'all', label: '全部异常单', value: kpi.all, icon: FileTextOutlined, tone: 'purple' },
  { key: 'open', label: '待处理', value: kpi.open, icon: ClockCircleOutlined, tone: 'orange' },
  { key: 'processing', label: '处理中', value: kpi.processing, icon: SyncOutlined, tone: 'blue' },
  { key: 'closed', label: '已关闭', value: kpi.closed, icon: CheckCircleOutlined, tone: 'green' },
]);

const columns = [
  { title: '异常单号', dataIndex: 'exceptionNo', key: 'exceptionNo', width: 160 },
  { title: '业务类型', key: 'bizType', width: 100 },
  { title: '业务单号', dataIndex: 'bizNo', key: 'bizNo', width: 150 },
  { title: '入库单号', dataIndex: 'inboundNo', key: 'inboundNo', width: 150 },
  { title: '仓库', dataIndex: 'warehouseName', key: 'warehouseName', width: 140 },
  { title: '破损', dataIndex: 'totalDamageQty', key: 'totalDamageQty', width: 80 },
  { title: '丢件', dataIndex: 'totalLostQty', key: 'totalLostQty', width: 80 },
  { title: '状态', key: 'status', width: 100 },
  { title: '操作', key: 'action', width: 160, fixed: 'right' },
];

const lineColumns = [
  { title: '商品', dataIndex: 'productName', key: 'productName', width: 160 },
  { title: 'SKU', dataIndex: 'skuCode', key: 'skuCode', width: 110 },
  { title: '应收', dataIndex: 'expectQty', key: 'expectQty', width: 70 },
  { title: '完好', dataIndex: 'intactQty', key: 'intactQty', width: 70 },
  { title: '破损', dataIndex: 'damageQty', key: 'damageQty', width: 70 },
  { title: '丢件', dataIndex: 'lostQty', key: 'lostQty', width: 70 },
  { title: '责任方', key: 'responsibility', width: 130 },
  { title: '原因备注', key: 'reasonRemark', width: 180 },
];

const RESP_OPTS = [
  { label: '未知', value: 'unknown' },
  { label: '供应商', value: 'supplier' },
  { label: '承运商', value: 'carrier' },
  { label: '仓库', value: 'warehouse' },
];

const BIZ_LABEL: Recordable = { purchase: '采购收货', first_mile: '头程入库', domestic_inbound: '国内仓入库' };
const STATUS_LABEL: Recordable = {
  open: '待处理',
  processing: '处理中',
  closed: '已关闭',
  cancelled: '已作废',
};

function pickId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || '').trim();
}

function statusColor(st: string) {
  if (st === 'open') return 'orange';
  if (st === 'processing') return 'blue';
  if (st === 'closed') return 'green';
  return 'default';
}

const detailReadonly = computed(
  () => current.status === 'closed' || current.status === 'cancelled',
);

async function loadKpi() {
  try {
    const res: any = await getKpi();
    const data = res?.data || res || {};
    kpi.all = Number(data.all || 0);
    kpi.open = Number(data.open || 0);
    kpi.processing = Number(data.processing || 0);
    kpi.closed = Number(data.closed || 0);
  } catch {
    /* ignore */
  }
}

async function reload() {
  loading.value = true;
  try {
    const res: any = await getList({
      keyword: query.keyword || undefined,
      status: activeStatus.value === 'all' ? undefined : activeStatus.value,
      bizType: query.bizType,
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

function onSearch() {
  query.currentPage = 1;
  reload();
}

function onPageChange(page: number, pageSize: number) {
  query.currentPage = page;
  query.pageSize = pageSize;
  reload();
}

async function openDetailModal(row: Recordable) {
  const id = pickId(row);
  if (!id) return;
  try {
    const res: any = await getDetail(id);
    const data = res?.data || res || {};
    const exc = data.exception || data || {};
    Object.keys(current).forEach((k) => delete current[k]);
    Object.assign(current, exc);
    detailLines.value = (data.lines || exc.lines || []).map((x: any) => ({ ...x }));
    openDetail(true);
  } catch (e: any) {
    createMessage.error(e?.message || '加载详情失败');
  }
}

async function onSaveLines() {
  if (!current.id || detailReadonly.value) return;
  setModalProps({ confirmLoading: true });
  try {
    await updateLines(
      current.id,
      detailLines.value.map((r) => ({
        id: r.id,
        responsibility: r.responsibility || 'unknown',
        reasonRemark: r.reasonRemark || '',
        reasonCode: r.reasonCode || '',
      })),
    );
    createMessage.success('已保存责任方与原因');
    await openDetailModal(current);
    reload();
  } catch (e: any) {
    createMessage.error(e?.message || '保存失败');
  } finally {
    setModalProps({ confirmLoading: false });
  }
}

function onAdvance(status: string) {
  if (!current.id) return;
  const title =
    status === 'processing' ? '开始处理' : status === 'closed' ? '关闭异常单' : '更新状态';
  createConfirm({
    iconType: 'warning',
    title,
    content:
      status === 'closed'
        ? '关闭前须为所有明细指定责任方（不可为未知）。确定关闭？'
        : '确认推进状态？',
    onOk: async () => {
      try {
        if (!detailReadonly.value) {
          await updateLines(
            current.id,
            detailLines.value.map((r) => ({
              id: r.id,
              responsibility: r.responsibility || 'unknown',
              reasonRemark: r.reasonRemark || '',
            })),
          );
        }
        await updateStatus(current.id, { status });
        createMessage.success('状态已更新');
        closeDetail();
        reload();
      } catch (e: any) {
        createMessage.error(e?.message || '操作失败');
      }
    },
  });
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
    content: '确认删除该记录？删除后不可恢复。',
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

onMounted(reload);
</script>

<template>
  <div class="exc-page">
    <div class="exc-kpi">
      <div
        v-for="card in kpiCards"
        :key="card.key"
        class="exc-kpi-card"
        :class="[`tone-${card.tone}`, { active: activeStatus === card.key }]"
        @click="onKpiClick(card.key)"
      >
        <div class="exc-kpi-icon" :class="`tone-${card.tone}`">
          <component :is="card.icon" />
        </div>
        <div class="exc-kpi-body">
          <div class="exc-kpi-label">{{ card.label }}</div>
          <div class="exc-kpi-value">{{ card.value }}</div>
        </div>
      </div>
    </div>

    <div class="toolbar">
      <a-input
        v-model:value="query.keyword"
        allow-clear
        placeholder="异常单号 / 业务单号 / 入库单号"
        style="width: 260px"
        @press-enter="onSearch"
      >
        <template #prefix><SearchOutlined /></template>
      </a-input>
      <a-select
        v-model:value="query.bizType"
        allow-clear
        placeholder="业务类型"
        style="width: 140px"
        :options="[
          { label: '采购收货', value: 'purchase' },
          { label: '头程入库', value: 'first_mile' },
          { label: '国内仓入库', value: 'domestic_inbound' },
        ]"
      />
      <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" @click="onSearch">查询</a-button>
    </div>

    <a-spin :spinning="loading">
      <a-table
        :columns="columns"
        :data-source="list"
        :pagination="false"
        row-key="id"
        size="middle"
        :scroll="{ x: 1100 }"
       :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'bizType'">
            {{ BIZ_LABEL[record.bizType] || record.bizType }}
          </template>
          <template v-else-if="column.key === 'status'">
            <a-tag :color="statusColor(record.status)">
              {{ STATUS_LABEL[record.status] || record.status }}
            </a-tag>
          </template>
          <template v-else-if="column.key === 'action'">
            <a-button type="link" size="small" @click="openDetailModal(record)">处理</a-button>
            <a v-if="btn('btn_remove')" style="color:#dc2626;margin-left:8px" @click.prevent="onDelete(record)">删除</a>
          </template>
        </template>
      </a-table>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
    </a-spin>

    <BasicModal
      @register="registerDetail"
      :title="`异常单 ${current.exceptionNo || ''}`"
      :width="960"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      :show-ok-btn="!detailReadonly"
      ok-text="保存责任方"
      @ok="onSaveLines"
    >
      <div class="detail-meta">
        <span>业务：{{ BIZ_LABEL[current.bizType] || current.bizType }} / {{ current.bizNo || '—' }}</span>
        <span>仓库：{{ current.warehouseName || current.warehouseCode || '—' }}</span>
        <a-tag :color="statusColor(current.status)">{{ STATUS_LABEL[current.status] || current.status }}</a-tag>
      </div>
      <a-table
        :columns="lineColumns"
        :data-source="detailLines"
        :pagination="false"
        row-key="id"
        size="small"
        :scroll="{ x: 900, y: 360 }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'responsibility'">
            <a-select
              v-model:value="record.responsibility"
              :disabled="detailReadonly"
              :options="RESP_OPTS"
              style="width: 100%"
            />
          </template>
          <template v-else-if="column.key === 'reasonRemark'">
            <a-input v-model:value="record.reasonRemark" :disabled="detailReadonly" allow-clear />
          </template>
        </template>
      </a-table>
      <div v-if="!detailReadonly" class="detail-actions">
        <a-button v-if="current.status === 'open'" @click="onAdvance('processing')">开始处理</a-button>
        <a-button type="primary" danger @click="onAdvance('closed')">关闭结案</a-button>
      </div>
    </BasicModal>
  </div>
</template>

<style scoped>
.exc-page {
  --exc-primary: #7c6bf0;
  --exc-primary-soft: #efeaff;
  --exc-primary-border: #d9d0ff;
  --exc-bg: #f3f4f8;
  --exc-card: #fff;
  --exc-text: #1f2937;
  --exc-muted: #6b7280;
  padding: 20px 20px 24px;
  background: var(--exc-bg);
  min-height: 100%;
}
.exc-kpi {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 12px;
  margin-bottom: 16px;
}
.exc-kpi-card {
  display: flex;
  align-items: center;
  gap: 10px;
  background: var(--exc-card);
  border: 1px solid #e8eaf0;
  border-radius: 10px;
  padding: 14px 12px;
  cursor: pointer;
  box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04);
  transition: all 0.15s;
}
.exc-kpi-card:hover,
.exc-kpi-card.active {
  border-color: var(--exc-primary-border);
  box-shadow: 0 4px 12px rgba(124, 107, 240, 0.12);
}
.exc-kpi-card.active {
  background: var(--exc-primary-soft);
}
.exc-kpi-icon {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  flex-shrink: 0;
}
.exc-kpi-icon.tone-purple { background: #efeaff; color: #7c6bf0; }
.exc-kpi-icon.tone-orange { background: #fff7ed; color: #ea580c; }
.exc-kpi-icon.tone-blue { background: #eff6ff; color: #2563eb; }
.exc-kpi-icon.tone-green { background: #ecfdf5; color: #16a34a; }
.exc-kpi-body { min-width: 0; }
.exc-kpi-label {
  color: var(--exc-muted);
  font-size: 12px;
  white-space: nowrap;
}
.exc-kpi-value {
  margin-top: 2px;
  font-size: 22px;
  font-weight: 700;
  color: var(--exc-text);
  line-height: 1.1;
}
.toolbar { display: flex; gap: 8px; margin-bottom: 12px; flex-wrap: wrap; }
.pager { margin-top: 12px; display: flex; justify-content: flex-end; }
.detail-meta {
  display: flex; gap: 16px; align-items: center; margin-bottom: 12px; flex-wrap: wrap;
  color: #374151; font-size: 13px;
}
.detail-actions { margin-top: 14px; display: flex; gap: 8px; justify-content: flex-end; }
@media (max-width: 720px) {
  .exc-kpi { grid-template-columns: repeat(2, minmax(0, 1fr)); }
}

/* sticky pager shell (aligned with customerCenter) */
.exc-page {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 0;
  overflow: hidden;
  box-sizing: border-box;
}
.exc-page .kcg-table-card {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.exc-page .kcg-pager {
  flex-shrink: 0;
}

</style>

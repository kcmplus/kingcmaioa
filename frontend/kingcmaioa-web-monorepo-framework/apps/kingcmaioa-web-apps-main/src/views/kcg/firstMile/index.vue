<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import {
  CarOutlined,
  CheckCircleOutlined,
  FileTextOutlined,
  InboxOutlined,
  PlusOutlined,
  SearchOutlined,
  ShoppingOutlined,
} from '@ant-design/icons-vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { cancelFirstMile, confirmInbound, getKpi, getList, markArrive, markPacked, markShip, del, batchDelete } from '#/api/kcg/firstMile';
import { warehouseOptions } from '#/api/kcg/warehouseMgmt';
import Create from './Create.vue';
import Detail from './Detail.vue';
import { displayStatus, statusColor } from './helper/options';
import KcgListPager from '../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgFirstMile' });

const router = useRouter();
const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const loading = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const activeStatus = ref('all');
const panel = ref<'list' | 'create' | 'detail'>('list');
const detailId = ref('');
const overseasOpts = ref<{ label: string; value: string }[]>([]);

const kpi = reactive({
  all: 0,
  pending_pack: 0,
  pending_ship: 0,
  in_transit: 0,
  arrived: 0,
});

const query = reactive({
  keyword: '',
  status: undefined as string | undefined,
  toWarehouseCode: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const packForm = reactive({
  boxCount: undefined as number | undefined,
  grossWeight: undefined as number | undefined,
  firstLegFee: undefined as number | undefined,
  blNo: '',
  forwarder: '',
  pol: '',
  pod: '',
  etd: undefined as string | undefined,
  eta: undefined as string | undefined,
});
const packTargetId = ref('');
const [registerPackModal, { openModal: openPackModal, closeModal: closePackModal }] = useModal();

const shipForm = reactive({
  blNo: '',
  forwarder: '',
  pol: '',
  pod: '',
  etd: undefined as string | undefined,
  eta: undefined as string | undefined,
  firstLegFee: undefined as number | undefined,
});
const shipTargetId = ref('');
const [registerShipModal, { openModal: openShipModal, closeModal: closeShipModal }] = useModal();

const statusTabs = computed(() => [
  { key: 'all', label: '全部头程单', value: kpi.all, icon: FileTextOutlined, tone: 'purple' },
  { key: 'pending_pack', label: '待装箱', value: kpi.pending_pack, icon: InboxOutlined, tone: 'gray' },
  { key: 'pending_ship', label: '待发运', value: kpi.pending_ship, icon: ShoppingOutlined, tone: 'blue' },
  { key: 'in_transit', label: '在途', value: kpi.in_transit, icon: CarOutlined, tone: 'cyan' },
  { key: 'arrived', label: '已到仓', value: kpi.arrived, icon: CheckCircleOutlined, tone: 'green' },
]);

const columns = [
  { title: '头程单号', dataIndex: 'shipNo', key: 'shipNo', width: 150 },
  { title: '采购单来源', dataIndex: 'poSummary', key: 'poSummary', width: 180 },
  { title: '箱数', dataIndex: 'boxCount', key: 'boxCount', width: 80 },
  { title: '毛重', dataIndex: 'grossWeight', key: 'grossWeight', width: 90 },
  { title: '头程费用', dataIndex: 'firstLegFee', key: 'firstLegFee', width: 110 },
  { title: '路线', key: 'route', width: 200 },
  { title: '状态', dataIndex: 'status', key: 'status', width: 120 },
  { title: '预计到仓', dataIndex: 'eta', key: 'eta', width: 120 },
  { title: '操作', key: 'action', width: 260, fixed: 'right' },
];

function pickId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || '').trim();
}

function fmtDate(val: any) {
  if (!val) return '—';
  const d = dayjs(val);
  return d.isValid() ? d.format('YYYY-MM-DD') : String(val);
}

function feeText(row: Recordable) {
  if (row.status === 'pending_pack' || row.firstLegFee == null || row.firstLegFee === '') return '待确认';
  return `USD ${row.firstLegFee}`;
}

async function loadKpi() {
  try {
    const res: any = await getKpi();
    const data = res?.data || res || {};
    Object.assign(kpi, {
      all: Number(data.all || 0),
      pending_pack: Number(data.pending_pack || 0),
      pending_ship: Number(data.pending_ship || 0),
      in_transit: Number(data.in_transit || 0),
      arrived: Number(data.arrived || 0),
    });
  } catch {
    /* ignore */
  }
}

async function loadList() {
  loading.value = true;
  try {
    const body: Recordable = {
      keyword: query.keyword || undefined,
      toWarehouseCode: query.toWarehouseCode || undefined,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
    };
    if (activeStatus.value !== 'all') body.status = activeStatus.value;
    const res: any = await getList(body);
    const data = res?.data || res || {};
    list.value = data.list || [];
    total.value = Number(data.pagination?.total ?? data.total ?? list.value.length);
  } catch (e: any) {
    createMessage.error(e?.message || '加载失败');
  } finally {
    loading.value = false;
  }
}

async function reload() {
  await Promise.all([loadKpi(), loadList()]);
}

function onTab(key: string) {
  activeStatus.value = key;
  query.currentPage = 1;
  loadList();
}

function onSearch() {
  query.currentPage = 1;
  loadList();
}

function onReset() {
  query.keyword = '';
  query.toWarehouseCode = undefined;
  query.currentPage = 1;
  activeStatus.value = 'all';
  loadList();
}

function goCreate() {
  panel.value = 'create';
}

function goDetail(row: Recordable) {
  detailId.value = pickId(row);
  panel.value = 'detail';
}

function backList() {
  panel.value = 'list';
  detailId.value = '';
  reload();
}

function fillDate(v: any) {
  if (!v) return undefined;
  const d = dayjs(v);
  return d.isValid() ? d.format('YYYY-MM-DD') : undefined;
}

function openPack(row: Recordable) {
  packTargetId.value = pickId(row);
  packForm.boxCount = row.boxCount;
  packForm.grossWeight = row.grossWeight;
  packForm.firstLegFee = row.firstLegFee;
  packForm.blNo = row.blNo || '';
  packForm.forwarder = row.forwarder || '';
  packForm.pol = row.pol || '';
  packForm.pod = row.pod || '';
  packForm.etd = fillDate(row.etd);
  packForm.eta = fillDate(row.eta);
  openPackModal(true);
}

async function submitPack() {
  try {
    await markPacked(packTargetId.value, { ...packForm });
    createMessage.success('已确认装箱');
    closePackModal();
    reload();
  } catch (e: any) {
    createMessage.error(e?.message || '操作失败');
  }
}

function openShip(row: Recordable) {
  shipTargetId.value = pickId(row);
  shipForm.blNo = row.blNo || '';
  shipForm.forwarder = row.forwarder || '';
  shipForm.pol = row.pol || '';
  shipForm.pod = row.pod || '';
  shipForm.etd = fillDate(row.etd);
  shipForm.eta = fillDate(row.eta);
  shipForm.firstLegFee = row.firstLegFee;
  openShipModal(true);
}

async function submitShip() {
  try {
    await markShip(shipTargetId.value, { ...shipForm });
    createMessage.success('已发运');
    closeShipModal();
    reload();
  } catch (e: any) {
    createMessage.error(e?.message || '操作失败');
  }
}

function doAction(key: string, row: Recordable) {
  const id = pickId(row);
  if (key === 'delete') {
    onDelete(row);
    return;
  }
  if (key === 'detail') {
    goDetail(row);
    return;
  }
  if (key === 'pack') {
    openPack(row);
    return;
  }
  if (key === 'ship') {
    openShip(row);
    return;
  }
  if (key === 'inbound') {
    createConfirm({
      iconType: 'warning',
      title: '办理入库验收',
      content: '将生成国外入库单，确认分摊后才增加可售库存。继续？',
      onOk: async () => {
        try {
          const res: any = await confirmInbound(id);
          const data = res?.data || res || {};
          createMessage.success('已生成入库单，请完成验收与分摊');
          if (data.id) {
            router.push({ path: '/kcg/inbound/index', query: { id: String(data.id) } });
          } else {
            reload();
          }
        } catch (e: any) {
          createMessage.error(e?.message || '操作失败');
        }
      },
    });
    return;
  }
  const map: Recordable = {
    arrive: () => markArrive(id),
    cancel: () => cancelFirstMile(id),
  };
  const labels: Recordable = {
    arrive: '确认标记已到仓？（不会增加国外仓可用库存）',
    cancel: '作废后将释放锁定库存，确定？',
  };
  createConfirm({
    iconType: 'warning',
    title: '确认操作',
    content: labels[key] || '确定执行？',
    onOk: async () => {
      try {
        await map[key]();
        createMessage.success('操作成功');
        reload();
      } catch (e: any) {
        createMessage.error(e?.message || '操作失败');
      }
    },
  });
}

function rowActions(row: Recordable) {
  const st = row.status;
  const acts: { key: string; label: string; tone?: string }[] = [
    { key: 'detail', label: '详情', tone: 'link' },
  ];
  if (st === 'pending_pack') {
    acts.push({ key: 'pack', label: '确认装箱', tone: 'primary' });
    acts.push({ key: 'cancel', label: '作废', tone: 'danger' });
  } else if (st === 'pending_ship') {
    acts.push({ key: 'ship', label: '确认发运', tone: 'primary' });
    acts.push({ key: 'cancel', label: '作废', tone: 'danger' });
  } else if (st === 'in_transit') {
    acts.push({ key: 'arrive', label: '确认到仓', tone: 'warning' });
  } else if (st === 'arrived') {
    acts.push({ key: 'inbound', label: '办理入库验收', tone: 'success' });
  }
  if (btn('btn_remove')) {
    acts.push({ key: 'delete', label: '删除', tone: 'danger' });
  }
  return acts;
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
      loadList();
      loadKpi();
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
      loadList();
      loadKpi();
    },
  });
}

onMounted(async () => {
  try {
    const res: any = await warehouseOptions('overseas');
    const arr = res?.data || res || [];
    overseasOpts.value = (Array.isArray(arr) ? arr : [])
      .map((x: any) => ({
        label: x.whName || x.label || x.name,
        value: x.whCode || x.code || x.value,
      }))
      .filter((x) => !!x.value);
  } catch {
    overseasOpts.value = [];
  }
  reload();
});
</script>

<template>
  <!-- 长表单/详情勿塞进列表壳 overflow:hidden，否则底部滚不动 -->
  <Create v-if="panel === 'create'" @back="backList" @done="backList" />
  <Detail v-else-if="panel === 'detail'" :id="detailId" @back="backList" @changed="reload" />
  <div v-else class="fm-page">
      <div class="fm-kpi">
        <div
          v-for="t in statusTabs"
          :key="t.key"
          class="fm-kpi-card"
          :class="[`tone-${t.tone}`, { active: activeStatus === t.key }]"
          @click="onTab(t.key)"
        >
          <div class="fm-kpi-icon" :class="`tone-${t.tone}`">
            <component :is="t.icon" />
          </div>
          <div class="fm-kpi-body">
            <div class="fm-kpi-label">{{ t.label }}</div>
            <div class="fm-kpi-value">{{ t.value }}</div>
          </div>
        </div>
      </div>

      <div class="fm-search">
        <a-input
          v-model:value="query.keyword"
          allow-clear
          placeholder="头程单号 / 采购单"
          class="fm-search-input"
          @press-enter="onSearch"
        />
        <a-select
          v-model:value="query.toWarehouseCode"
          allow-clear
          placeholder="目的仓"
          class="fm-search-select"
          :options="overseasOpts"
          show-search
          option-filter-prop="label"
        />
        <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" @click="onSearch">
          <SearchOutlined /> 查询
        </a-button>
        <a-button @click="onReset">重置</a-button>
        <a-button type="primary" class="fm-create-btn" @click="goCreate">
          <PlusOutlined /> 创建头程单
        </a-button>
      </div>

      <a-table
        :columns="columns"
        :data-source="list"
        :loading="loading"
        :pagination="false"
        row-key="id"
        size="middle"
        :scroll="{ x: 1200 }"
       :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'shipNo'">
            <a @click="goDetail(record)">{{ record.shipNo }}</a>
          </template>
          <template v-else-if="column.key === 'poSummary'">
            {{ record.poSummary || '—' }}
          </template>
          <template v-else-if="column.key === 'boxCount'">
            {{ record.boxCount != null ? `${record.boxCount} 箱` : '—' }}
          </template>
          <template v-else-if="column.key === 'grossWeight'">
            {{ record.grossWeight != null ? `${record.grossWeight} kg` : '—' }}
          </template>
          <template v-else-if="column.key === 'firstLegFee'">
            {{ feeText(record) }}
          </template>
          <template v-else-if="column.key === 'route'">
            {{ record.fromWarehouse || '—' }} → {{ record.toWarehouse || '—' }}
          </template>
          <template v-else-if="column.key === 'status'">
            <a-tag :color="statusColor(record.status)">{{ displayStatus(record) }}</a-tag>
          </template>
          <template v-else-if="column.key === 'eta'">
            {{ fmtDate(record.eta) }}
          </template>
          <template v-else-if="column.key === 'action'">
            <div class="fm-ops">
              <a-button
                v-for="act in rowActions(record)"
                :key="act.key"
                type="link"
                size="small"
                :class="[`fm-op-${act.tone || 'link'}`]"
                @click="doAction(act.key, record)"
              >{{ act.label }}</a-button>
            </div>
          </template>
        </template>
      </a-table>

      <div class="fm-foot">
        <span class="fm-tip">待装箱时不展示落地成本；箱数、毛重与货代报价确认后再填头程费用。</span>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="loadList"
      />
      </div>
  </div>

  <BasicModal
      @register="registerPackModal"
      title="确认装箱"
      :width="640"
      :centered="true"
      :mask-closable="false"
      show-ok-btn
      ok-text="确认装箱"
      @ok="submitPack"
    >
      <a-form layout="vertical" class="fm-modal-form">
        <a-row :gutter="12">
          <a-col :span="8"><a-form-item label="箱数"><a-input-number v-model:value="packForm.boxCount" :min="0" style="width: 100%" /></a-form-item></a-col>
          <a-col :span="8"><a-form-item label="毛重(kg)"><a-input-number v-model:value="packForm.grossWeight" :min="0" :precision="3" style="width: 100%" /></a-form-item></a-col>
          <a-col :span="8"><a-form-item label="头程费用"><a-input-number v-model:value="packForm.firstLegFee" :min="0" :precision="2" style="width: 100%" /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="货代"><a-input v-model:value="packForm.forwarder" allow-clear placeholder="货代公司" /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="运单 / 提单号"><a-input v-model:value="packForm.blNo" allow-clear /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="起运港 POL"><a-input v-model:value="packForm.pol" allow-clear /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="目的港 POD"><a-input v-model:value="packForm.pod" allow-clear /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="预计开船 ETD"><a-date-picker v-model:value="packForm.etd" value-format="YYYY-MM-DD" style="width: 100%" /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="预计到仓 ETA"><a-date-picker v-model:value="packForm.eta" value-format="YYYY-MM-DD" style="width: 100%" /></a-form-item></a-col>
        </a-row>
      </a-form>
    </BasicModal>

    <BasicModal
      @register="registerShipModal"
      title="确认发运"
      :width="640"
      :centered="true"
      :mask-closable="false"
      show-ok-btn
      ok-text="确认发运"
      @ok="submitShip"
    >
      <a-alert
        type="warning"
        show-icon
        message="确认后将扣减国内仓锁定库存，状态变为「在途」。请完善物流信息。"
        style="margin-bottom: 12px"
      />
      <a-form layout="vertical" class="fm-modal-form">
        <a-row :gutter="12">
          <a-col :span="12"><a-form-item label="货代"><a-input v-model:value="shipForm.forwarder" allow-clear /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="运单 / 提单号"><a-input v-model:value="shipForm.blNo" allow-clear /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="起运港 POL"><a-input v-model:value="shipForm.pol" allow-clear /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="目的港 POD"><a-input v-model:value="shipForm.pod" allow-clear /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="预计开船 ETD"><a-date-picker v-model:value="shipForm.etd" value-format="YYYY-MM-DD" style="width: 100%" /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="预计到仓 ETA"><a-date-picker v-model:value="shipForm.eta" value-format="YYYY-MM-DD" style="width: 100%" /></a-form-item></a-col>
          <a-col :span="12"><a-form-item label="头程费用"><a-input-number v-model:value="shipForm.firstLegFee" :min="0" :precision="2" style="width: 100%" /></a-form-item></a-col>
        </a-row>
      </a-form>
  </BasicModal>
</template>

<style scoped>
.fm-page { padding: 16px 20px; background: #f5f5f9; min-height: 100%; }

.fm-kpi {
  display: grid;
  grid-template-columns: repeat(5, minmax(0, 1fr));
  gap: 12px;
  margin-bottom: 16px;
}
.fm-kpi-card {
  display: flex;
  align-items: center;
  gap: 10px;
  background: #fff;
  border: 1px solid #e8eaf0;
  border-radius: 10px;
  padding: 14px 12px;
  cursor: pointer;
  box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04);
  transition: all 0.15s;
}
.fm-kpi-card:hover,
.fm-kpi-card.active {
  border-color: #d9d0ff;
  box-shadow: 0 4px 12px rgba(124, 107, 240, 0.12);
}
.fm-kpi-card.active {
  background: #efeaff;
}
.fm-kpi-icon {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  flex-shrink: 0;
}
.fm-kpi-icon.tone-purple { background: #efeaff; color: #7c6bf0; }
.fm-kpi-icon.tone-gray { background: #f3f4f6; color: #6b7280; }
.fm-kpi-icon.tone-blue { background: #eff6ff; color: #2563eb; }
.fm-kpi-icon.tone-cyan { background: #ecfeff; color: #0891b2; }
.fm-kpi-icon.tone-green { background: #ecfdf5; color: #16a34a; }
.fm-kpi-body { min-width: 0; }
.fm-kpi-label { font-size: 12px; color: #6b7280; white-space: nowrap; }
.fm-kpi-value { margin-top: 2px; font-size: 22px; font-weight: 700; color: #1f2937; line-height: 1.1; }

.fm-search {
  display: flex;
  align-items: center;
  gap: 10px;
  background: #fff;
  border: 1px solid #eef0f4;
  border-radius: 10px;
  padding: 12px 14px;
  margin-bottom: 12px;
  box-shadow: 0 1px 2px rgba(16, 24, 40, 0.03);
}
.fm-search-input { width: 240px; flex: 0 0 240px; }
.fm-search-select { width: 180px; flex: 0 0 180px; }
.fm-create-btn { margin-left: auto; }

.fm-foot { display: flex; justify-content: space-between; align-items: center; margin-top: 12px; gap: 12px; flex-wrap: wrap; }
.fm-tip { color: #98a2b3; font-size: 12px; }
.fm-ops { display: flex; flex-wrap: wrap; gap: 0 2px; align-items: center; }
.fm-ops :deep(.ant-btn-link) { padding: 0 6px; height: auto; font-weight: 500; }
.fm-op-link { color: #1677ff !important; }
.fm-op-primary { color: #1677ff !important; }
.fm-op-success { color: #16a34a !important; }
.fm-op-warning { color: #d97706 !important; }
.fm-op-danger { color: #f5222d !important; }
.fm-modal-form :deep(.ant-form-item) { margin-bottom: 10px; }
:deep(.ant-table) { background: #fff; border-radius: 8px; }

@media (max-width: 1100px) {
  .fm-kpi { grid-template-columns: repeat(5, minmax(0, 1fr)); }
}
@media (max-width: 720px) {
  .fm-kpi { grid-template-columns: repeat(2, 1fr); }
  .fm-search { flex-wrap: wrap; }
  .fm-create-btn { margin-left: 0; }
}

/* sticky pager shell (aligned with customerCenter) */
.fm-page {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 0;
  overflow: hidden;
  box-sizing: border-box;
}
.fm-page .kcg-table-card {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.fm-page .kcg-pager {
  flex-shrink: 0;
}

</style>

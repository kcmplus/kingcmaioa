<script lang="ts" setup>
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import { onActivated, onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import {
  batchDeleteStore,
  deleteStore,
  getStoreList,
  getStoreStats,
  transferStoreOwner,
} from '#/api/kcg/storeMgmt';
import { lb, storePhotoSrc, tradeMap } from '../helper/labels';
import KcgListPager from '../../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgStoreProfileList' });
const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const router = useRouter();
const route = useRoute();
const loading = ref(false);
const list = ref<any[]>([]);
const selectedRowKeys = ref<string[]>([]);
const transferSaving = ref(false);
const transferTarget = ref<any>(null);
const transferOwnerId = ref<string | undefined>(undefined);
const [registerTransferModal, { openModal: openTransferModal, closeModal: closeTransferModal }] = useModal();

const total = ref(0);
const stats = reactive({ total: 0, tradeable: 0 });

const query = reactive({
  keyword: (route.query.keyword as string) || '',
  companyId: (route.query.companyId as string) || undefined,
  customerId: (route.query.customerId as string) || undefined,
  currentPage: 1,
  pageSize: 10,
});

/** 开户/授信在客户公司办理，门店列表只展示门店本身 */
const columns = [
  { title: '门店编号', key: 'storeNo', width: 120 },
  { title: '招牌图', key: 'storefront', width: 88 },
  { title: '门店名称', dataIndex: 'storeName', key: 'storeName', width: 180 },
  { title: '归属客户', key: 'customer', width: 160 },
  { title: '负责人', key: 'owner', width: 120 },
  { title: '位置', key: 'loc', width: 120 },
  { title: '订单数', key: 'orderCount', width: 80 },
  { title: '经营状态', key: 'bizStatus', width: 100 },
  { title: '交易方式', key: 'tradeMethod', width: 110 },
  { title: '操作', key: 'action', width: 220, fixed: 'right' as const },
];

function unwrapList(res: any) {
  const payload = res?.data || res || {};
  const rows = payload.list || [];
  const page = payload.pagination || {};
  return { list: rows, total: Number(page.total ?? rows.length) || 0 };
}

function nextOf(row: any) {
  if (!row.customerId) {
    return { text: '关联客户', path: `/kcg/storeMgmt/store/form?id=${row.id}` };
  }
  return { text: '详情', path: `/kcg/storeMgmt/store/detail?id=${row.id}` };
}

function tradeLabel(row: any) {
  if (row.tradeMethod === 'credit' && row.creditLimit != null) {
    return `$${Number(row.creditLimit).toLocaleString()} 额度`;
  }
  return lb(tradeMap, row.tradeMethod);
}

function bizLabel(row: any) {
  const m: Record<string, string> = { open: '营业中', preparing: '筹备中', closed: '已关闭' };
  return m[String(row.bizStatus || '')] || row.bizStatus || '—';
}

function openCustomer(row: any) {
  if (!row?.customerId) return;
  router.push(`/kcg/customerCenter?openId=${row.customerId}`);
}

async function loadStats() {
  try {
    const res: any = await getStoreStats();
    const s = res?.data || res || {};
    stats.total = Number(s.total || 0);
    stats.tradeable = Number(s.tradeable || 0);
  } catch {
    /* ignore */
  }
}

async function loadData() {
  loading.value = true;
  try {
    const res = await getStoreList({ ...query });
    const data = unwrapList(res);
    list.value = data.list;
    total.value = data.total;
  } catch {
    list.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
}

function onPageChange(page: number, pageSize: number) {
  query.currentPage = page;
  query.pageSize = pageSize;
  loadData();
}

/** 从 URL 同步筛选条件（从「关联门店」等入口进入时携带 customerId / companyId / keyword） */
let lastRouteKey = '';
function syncQueryFromRoute(force = false) {
  const q = route.query;
  const key = `${q.customerId || ''}|${q.companyId || ''}|${q.keyword || ''}`;
  if (!force && key === lastRouteKey) return false;
  lastRouteKey = key;
  query.keyword = (q.keyword as string) || '';
  query.companyId = (q.companyId as string) || undefined;
  query.customerId = (q.customerId as string) || undefined;
  query.currentPage = 1;
  return true;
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
      await deleteStore(id);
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
      await batchDeleteStore([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

function openTransfer(row: Recordable) {
  const id = pickDelId(row);
  if (!id) return;
  transferTarget.value = row;
  transferOwnerId.value = undefined;
  openTransferModal(true);
}

async function submitTransfer() {
  const id = pickDelId(transferTarget.value || {});
  const ownerId = String(transferOwnerId.value || '').trim();
  if (!id) return;
  if (!ownerId) {
    createMessage.error('请选择新的负责人');
    return;
  }
  if (ownerId === String(transferTarget.value?.creatorUserId || '')) {
    createMessage.warning('新负责人与当前负责人相同');
    return;
  }
  transferSaving.value = true;
  try {
    await transferStoreOwner(id, ownerId);
    createMessage.success('负责人及该门店关联订单/发票等已一并转让');
    closeTransferModal();
    loadData();
  } catch (e: any) {
    createMessage.error(e?.message || e?.msg || '转让失败');
  } finally {
    transferSaving.value = false;
  }
}

onMounted(() => {
  loadStats();
  syncQueryFromRoute(true);
  loadData();
});

/** 标签页缓存：切回本页或被再次导航（query 变化）时，重新同步筛选条件并刷新 */
onActivated(() => {
  if (syncQueryFromRoute()) loadData();
});

watch(
  () => [route.query.customerId, route.query.companyId, route.query.keyword],
  () => {
    if (syncQueryFromRoute()) loadData();
  },
);
</script>

<template>
  <div class="vx-page">
    <div class="vx-card vx-toolbar">
      <div class="vx-filters">
        <a-input v-model:value="query.keyword" allow-clear placeholder="名称 / 编号 / 城市" style="width: 240px" @press-enter="loadData" />
        <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" class="vx-primary" @click="() => { query.currentPage = 1; loadData(); }">查询</a-button>
        <a-tag v-if="query.customerId" closable color="purple" @close="() => { query.customerId = undefined; loadData(); }">按客户筛选中</a-tag>
        <a-tag v-if="query.companyId" closable color="blue" @close="() => { query.companyId = undefined; loadData(); }">按客户公司筛选中</a-tag>
      </div>
      <div class="vx-actions">
        <a-button @click="router.push('/kcg/customerCenter')">客户开户 / 授信</a-button>
        <a-button
          type="primary"
          class="vx-primary"
          @click="router.push(query.customerId ? `/kcg/storeMgmt/store/form?customerId=${query.customerId}` : '/kcg/storeMgmt/store/form')"
        >+ 新增门店</a-button>
      </div>
    </div>

    <div class="vx-kpi">
      <div class="k"><div class="l">全部门店</div><div class="n">{{ stats.total }}</div></div>
      <div class="k"><div class="l">可交易</div><div class="n">{{ stats.tradeable }}</div></div>
    </div>

    <div class="vx-card">
      <a-table :columns="columns" :data-source="list" :loading="loading" row-key="id" :pagination="false" :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'action'">
            <a-space :size="8">
              <a class="vx-link" @click="router.push(nextOf(record).path)">{{ nextOf(record).text }}</a>
              <a
                v-if="nextOf(record).text !== '详情'"
                class="vx-link"
                @click="router.push(`/kcg/storeMgmt/store/detail?id=${record.id}`)"
              >详情</a>
              <a class="vx-link" @click.prevent="openTransfer(record)">转让负责人</a>
              <a v-if="btn('btn_remove')" style="color:#dc2626" @click.prevent="onDelete(record)">删除</a>
            </a-space>
          </template>
          <template v-else-if="column.key === 'owner'">
            <kingcmaioa-user-select v-if="record.creatorUserId" :value="record.creatorUserId" disabled />
            <span v-else class="vx-muted">未设置</span>
          </template>
          <template v-else-if="column.key === 'storeNo'">
            <a class="vx-link" @click="router.push(`/kcg/storeMgmt/store/detail?id=${record.id}`)">{{ record.storeNo || '-' }}</a>
          </template>
          <template v-else-if="column.key === 'storefront'">
            <div class="vx-thumb" @click="router.push(`/kcg/storeMgmt/store/detail?id=${record.id}`)">
              <img v-if="record.storefrontUrl" :src="storePhotoSrc(record.storefrontUrl)" alt="" />
              <span v-else class="vx-muted">无图</span>
            </div>
          </template>
          <template v-else-if="column.key === 'customer'">
            <a v-if="record.customerId" class="vx-link" @click="openCustomer(record)">
              {{ record.customerLegalName || record.customerApplyNo || '查看客户' }}
            </a>
            <span v-else class="vx-muted">未关联</span>
            <div v-if="record.customerApplyNo" class="vx-sub">{{ record.customerApplyNo }}</div>
          </template>
          <template v-else-if="column.key === 'loc'">{{ [record.state, record.city].filter(Boolean).join(' / ') || '-' }}</template>
          <template v-else-if="column.key === 'orderCount'">
            <b>{{ record.orderCount ?? 0 }}</b>
          </template>
          <template v-else-if="column.key === 'bizStatus'">{{ bizLabel(record) }}</template>
          <template v-else-if="column.key === 'tradeMethod'">{{ tradeLabel(record) }}</template>
        </template>
</a-table>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
    </div>

    <BasicModal
      @register="registerTransferModal"
      title="转让门店负责人"
      :width="480"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      :confirm-loading="transferSaving"
      show-ok-btn
      ok-text="确认转让"
      @ok="submitTransfer"
    >
      <div class="vx-transfer-tip">
        转让后，该门店将归属新负责人；原负责人在「门店订单」中将不再看到此店，新负责人可对其下单。
      </div>
      <a-form layout="vertical">
        <a-form-item label="当前门店">
          <b>{{ transferTarget?.storeName || '—' }}</b>
          <span class="vx-muted" style="margin-left: 8px">{{ transferTarget?.storeNo || '' }}</span>
        </a-form-item>
        <a-form-item label="当前负责人">
          <kingcmaioa-user-select
            v-if="transferTarget?.creatorUserId"
            :value="transferTarget.creatorUserId"
            disabled
          />
          <span v-else class="vx-muted">未设置</span>
        </a-form-item>
        <a-form-item label="新负责人" required>
          <kingcmaioa-user-select v-model:value="transferOwnerId" placeholder="请选择新的负责人" />
        </a-form-item>
      </a-form>
    </BasicModal>
  </div>
</template>

<style scoped>
.vx-page {
  --vx-primary: #8b7cf6;
  --vx-primary-soft: #ede9fe;
  --vx-primary-dark: #6d5ae6;
  --vx-border: #e8e0ff;
  min-height: 100%;
  padding: 16px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
}
.vx-toolbar { display: flex; justify-content: space-between; align-items: center; gap: 12px; flex-wrap: wrap; }
.vx-actions { display: flex; gap: 8px; }
.vx-kpi { display: grid; grid-template-columns: repeat(4, 1fr); gap: 12px; margin-bottom: 12px; }
.vx-kpi .k { background: #fff; border: 1px solid var(--vx-border); border-left: 4px solid var(--vx-primary); border-radius: 10px; padding: 14px 16px; }
.vx-kpi .l { font-size: 13px; color: #8b86a5; }
.vx-kpi .n { font-size: 24px; font-weight: 800; color: var(--vx-primary-dark); margin-top: 4px; }
.vx-card { background: #fff; border: 1px solid var(--vx-border); border-radius: 12px; padding: 16px 18px; margin-bottom: 12px; box-shadow: 0 2px 12px rgba(109, 90, 230, 0.04); }
.vx-filters { display: flex; flex-wrap: wrap; gap: 8px; align-items: center; flex: 1; }
.vx-primary { background: var(--vx-primary) !important; border-color: var(--vx-primary) !important; }
.vx-link { color: var(--vx-primary-dark); cursor: pointer; }
.vx-sub { font-size: 12px; color: #9a95b0; }
.vx-muted { color: #9a95b0; }
.vx-tag { display: inline-block; padding: 2px 10px; border-radius: 999px; font-size: 12px; background: var(--vx-primary-soft); color: var(--vx-primary-dark); }
.vx-tag.opened { background: #e8f8ef; color: #1f9d57; }
.vx-tag.auditing { background: #fff4e5; color: #d48806; }
.vx-tag.rejected { background: #ffecec; color: #cf1322; }
.vx-pager { display: flex; justify-content: flex-end; margin-top: 12px; }
.vx-thumb {
  width: 56px; height: 40px; border-radius: 6px; overflow: hidden; background: var(--vx-primary-soft);
  display: flex; align-items: center; justify-content: center; cursor: pointer; border: 1px solid var(--vx-border);
}
.vx-thumb img { width: 100%; height: 100%; object-fit: cover; }

/* sticky pager shell (aligned with customerCenter) */
.vx-page {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 0;
  overflow: hidden;
  box-sizing: border-box;
}
.vx-page .kcg-table-card {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.vx-page .kcg-pager {
  flex-shrink: 0;
}
.vx-transfer-tip {
  margin-bottom: 14px;
  padding: 10px 12px;
  border-radius: 8px;
  background: #f7f5ff;
  border: 1px solid var(--vx-border);
  color: #6b6688;
  font-size: 13px;
  line-height: 1.5;
}

</style>

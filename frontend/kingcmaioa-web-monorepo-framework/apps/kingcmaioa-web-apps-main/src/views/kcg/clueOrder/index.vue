<script lang="ts" setup>
/**
 * 需求单列表 — 勾选已通过且未完全采购的需求单，进入按供应商创建采购单
 */
import { computed, onActivated, onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useGo, useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import { usePopup } from '@kingcmaioa/ui/popup';
import { clueAudit, clueList, deleteClueOrder, batchDeleteClueOrders } from '#/api/kcg/purchaseCenter';
import ProductDetail from '#/views/kcg/productCenter/Detail.vue';
import Detail from './Detail.vue';
import CreateFromClue from './CreateFromClue.vue';
import CreateForm from './create.vue';
import KcgListPager from '../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgClueOrderList' });

const SELECT_KEY = 'kcg_clue_po_select';
const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const go = useGo();
const route = useRoute();
const router = useRouter();
const loading = ref(false);
const submitting = ref(false);
const list = ref<any[]>([]);
const total = ref(0);
const selectedRowKeys = ref<string[]>([]);
const counts = reactive({ all: 0, pending: 0, audited: 0, merged: 0 });
const activeTab = ref('all');
const detailId = ref('');
const [registerProductDetail, { openPopup: openProductDetail }] = usePopup();

const query = reactive({
  keyword: '',
  creatorName: undefined as string | undefined,
  auditStatus: undefined as string | undefined,
  purchaseLink: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const tabs = computed(() => [
  { key: 'all', label: '全部', count: counts.all },
  { key: 'pending', label: '待审核', count: counts.pending },
  { key: 'audited', label: '已通过', count: counts.audited },
  { key: 'merged', label: '已采购', count: counts.merged },
]);

const columns = [
  { title: '需求单号', key: 'orderNo', width: 150 },
  { title: '申请人', dataIndex: 'creatorName', key: 'creator', width: 110 },
  { title: '商品摘要', key: 'productSummary', width: 240 },
  { title: '供应商数', key: 'supplierCount', width: 90 },
  { title: '未采购量', key: 'remainQty', width: 100 },
  { title: '审核状态', key: 'status', width: 90 },
  { title: '采购状态', key: 'buyStatus', width: 100 },
  { title: '操作', key: 'action', width: 160, fixed: 'right' as const },
];

const selectedRows = computed(() =>
  list.value.filter((r) => selectedRowKeys.value.includes(String(r.id || r.f_id))),
);

const selectedSummary = computed(() => {
  const rows = selectedRows.value.filter((r) => isApprovedOpen(r));
  let qty = 0;
  const skuSet = new Set<string>();
  for (const r of rows) {
    qty += Number(r.remainQty ?? r.totalQty ?? 0);
    String(r.productSummary || '')
      .split(/[,，、\s]+/)
      .map((s) => s.trim())
      .filter(Boolean)
      .forEach((s) => skuSet.add(s));
  }
  return { count: rows.length, qty, skuCount: skuSet.size || rows.reduce((n, r) => n + Number(r.skuCount || 0), 0) };
});

function statusLabel(s?: string) {
  const v = String(s || '');
  if (v === 'audited' || v === 'approved') return '已通过';
  if (v === 'merged') return '已采购';
  if (v === 'rejected') return '已驳回';
  if (['pending', 'sales_pending', 'purchase_pending'].includes(v)) return '待审核';
  return v || '-';
}

function statusClass(s?: string) {
  const v = String(s || '');
  if (v === 'audited' || v === 'approved') return 'ok';
  if (v === 'merged') return 'merged';
  if (v === 'rejected') return 'bad';
  return 'pending';
}

function buyStatus(row: any) {
  const st = String(row.auditStatus || '');
  if (!['audited', 'approved', 'merged'].includes(st)) return { label: '不可采购', cls: 'bad' };
  if (st === 'merged') return { label: '已采购', cls: 'merged' };
  const remain = Number(row.remainQty ?? row.totalQty ?? 0);
  const total = Number(row.totalQty ?? 0);
  if (remain <= 0) return { label: '已采购', cls: 'merged' };
  if (total > 0 && remain < total) return { label: '部分采购', cls: 'part' };
  return { label: '未采购', cls: 'none' };
}

function isPending(row: any) {
  return ['pending', 'sales_pending', 'purchase_pending'].includes(String(row.auditStatus || ''));
}

function isApprovedOpen(row: any) {
  const st = String(row.auditStatus || '');
  if (!['audited', 'approved'].includes(st)) return false;
  // 字段缺失时仍允许勾选，避免全部灰掉；仅明确无剩余量时禁用
  if (row.remainQty == null && row.totalQty == null) return true;
  const remain = Number(row.remainQty ?? row.totalQty ?? 0);
  return Number.isFinite(remain) && remain > 0;
}

/** 待审核可勾选审核；已通过且有未采购量可勾选创建采购单；已采购/已驳回禁用 */
function isSelectable(row: any) {
  return isPending(row) || isApprovedOpen(row);
}

const showCreate = ref(false);
const showCreateForm = ref(false);
function closeCreate() {
  showCreate.value = false;
  showCreateForm.value = false;
  selectedRowKeys.value = [];
  loadData();
}

async function loadData() {
  loading.value = true;
  try {
    const status = activeTab.value === 'all' ? query.auditStatus : activeTab.value;
    const res: any = await clueList({
      keyword: query.keyword || undefined,
      creatorName: query.creatorName || undefined,
      auditStatus: status || undefined,
      purchaseLink: query.purchaseLink || undefined,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
    });
    const data = res?.data || res || {};
    list.value = Array.isArray(data.list) ? data.list : Array.isArray(data) ? data : [];
    total.value = Number(data.total ?? data.pagination?.total ?? list.value.length);
    const c = data.counts || {};
    counts.all = Number(c.all || 0);
    counts.pending = Number(c.pending || 0);
    counts.audited = Number(c.audited || 0);
    counts.merged = Number(c.merged || 0);
  } catch (e: any) {
    list.value = [];
    total.value = 0;
    createMessage.error(e?.message || '加载失败');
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
  query.creatorName = undefined;
  query.auditStatus = undefined;
  query.purchaseLink = undefined;
  query.currentPage = 1;
  activeTab.value = 'all';
  selectedRowKeys.value = [];
  loadData();
}

function onTab(key: string) {
  activeTab.value = key;
  selectedRowKeys.value = [];
  query.currentPage = 1;
  if (key === 'audited') {
    query.auditStatus = 'audited';
    query.purchaseLink = 'none';
  } else if (key === 'merged') {
    query.auditStatus = 'merged';
    query.purchaseLink = undefined;
  } else if (key === 'pending') {
    query.auditStatus = 'pending';
    query.purchaseLink = undefined;
  } else {
    query.auditStatus = undefined;
    query.purchaseLink = undefined;
  }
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

function onAdd() {
  // 新建需求单：先进入需求池选品
  go('/kcg/sellingProducts/index');
}

function onDetail(row: any) {
  detailId.value = String(row.id || row.f_id || '');
}

function closeDetail() {
  detailId.value = '';
  loadData();
}

function productsOf(row: any) {
  if (Array.isArray(row?.products) && row.products.length) return row.products;
  const text = String(row?.productSummary || '').trim();
  if (!text) return [];
  return text
    .split(/[、,，]/)
    .map((s) => s.trim())
    .filter(Boolean)
    .map((name) => ({ productName: name }));
}

function onProductClick(p: any, e?: Event) {
  e?.stopPropagation?.();
  const id = p?.productId || p?.id;
  if (!id) {
    createMessage.warning('暂无商品ID，无法打开详情');
    return;
  }
  openProductDetail(true, { id: String(id) });
}

function onSelectChange(keys: string[]) {
  selectedRowKeys.value = keys.map(String);
}

async function onApprove(pass: boolean) {
  if (!selectedRowKeys.value.length) return createMessage.warning('请先勾选需求单');
  const rows = selectedRows.value;
  const invalid = rows.filter((r) => !isPending(r));
  if (invalid.length) {
    return createMessage.warning('只能勾选「待审核」需求单进行审核');
  }
  submitting.value = true;
  try {
    for (const id of selectedRowKeys.value) {
      await clueAudit({ id, level: 1, pass, opinion: pass ? '通过' : '驳回' });
    }
    createMessage.success(pass ? '审核通过' : '已驳回');
    selectedRowKeys.value = [];
    loadData();
  } catch (e: any) {
    createMessage.error(e?.message || '审核失败');
  } finally {
    submitting.value = false;
  }
}

function onGenPurchase() {
  if (!selectedRowKeys.value.length) return createMessage.warning('请勾选已通过订单');
  const rows = selectedRows.value;
  const invalid = rows.filter((r) => !isApprovedOpen(r));
  if (invalid.length) {
    return createMessage.warning('只能勾选「已通过」且仍有未采购数量的需求单');
  }
  sessionStorage.setItem(SELECT_KEY, JSON.stringify([...selectedRowKeys.value]));
  // 修复404：CreateFromClue 未在后端菜单注册独立路由，改用内容区子页面内嵌，不再 go 跳转
  showCreateForm.value = false;
  showCreate.value = true;
}

/** 从需求池「下一步：创建需求单」进入时打开内嵌新建页（兼容 keep-alive / 已打开标签） */
function tryOpenCreateFromPool() {
  try {
    const fromStorage = sessionStorage.getItem('kcg_clue_auto_create') === '1';
    const fromQuery = route.query.create === '1' || route.query.autoCreate === '1';
    if (!fromStorage && !fromQuery) return false;
    if (fromStorage) sessionStorage.removeItem('kcg_clue_auto_create');
    showCreate.value = false;
    showCreateForm.value = true;
    if (fromQuery) {
      const nextQuery = { ...route.query } as Record<string, any>;
      delete nextQuery.create;
      delete nextQuery.autoCreate;
      router.replace({ path: route.path, query: nextQuery }).catch(() => {});
    }
    return true;
  } catch {
    return false;
  }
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
      await deleteClueOrder(id);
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
      await batchDeleteClueOrders([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

onMounted(() => {
  if (!tryOpenCreateFromPool()) loadData();
});

onActivated(() => {
  tryOpenCreateFromPool();
});

watch(
  () => [route.query.create, route.query.autoCreate],
  () => {
    tryOpenCreateFromPool();
  },
);
</script>

<template>
  <CreateFromClue v-if="showCreate" @back="closeCreate" @done="closeCreate" />
  <div v-else-if="showCreateForm" class="cl-subpage">
    <a-button class="cl-back" @click="closeCreate">← 返回需求单</a-button>
    <CreateForm :key="'clue-create'" @back="closeCreate" @done="closeCreate" />
  </div>
  <Detail v-else-if="detailId" :id="detailId" @back="closeDetail" @changed="loadData" @copied="closeDetail" />
  <div v-else class="cl-page">
    <div class="cl-head">
      <h1 class="cl-title">需求单列表</h1>
      <div class="cl-head-actions">
        <a-button :loading="submitting" @click="onApprove(true)">审核通过</a-button>
        <a-button danger :loading="submitting" @click="onApprove(false)">驳回</a-button>
        <a-button @click="onAdd">+ 新建需求单</a-button>
        <a-button type="primary" class="cl-gen" :disabled="!selectedRowKeys.length" @click="onGenPurchase">
          创建采购单（已选 {{ selectedRowKeys.length }}）
        </a-button>
      </div>
    </div>

    <div class="cl-tabs">
      <button
        v-for="t in tabs"
        :key="t.key"
        type="button"
        class="cl-tab"
        :class="{ active: activeTab === t.key }"
        @click="onTab(t.key)"
      >
        {{ t.label }} {{ t.count }}
      </button>
    </div>

    <section class="cl-card cl-toolbar">
      <div class="cl-f">
        <label>关键词搜索</label>
        <a-input
          v-model:value="query.keyword"
          allow-clear
          placeholder="需求单号 / 商品"
          style="width: 220px"
          @press-enter="onSearch"
        />
      </div>
      <div class="cl-f">
        <label>审核状态</label>
        <a-select
          v-model:value="query.auditStatus"
          allow-clear
          placeholder="全部"
          style="width: 140px"
          :options="[
            { label: '全部', value: 'all' },
            { label: '待审核', value: 'pending' },
            { label: '已通过', value: 'audited' },
            { label: '已采购', value: 'merged' },
            { label: '已驳回', value: 'rejected' },
          ]"
        />
      </div>
      <div class="cl-f">
        <label>采购状态</label>
        <a-select
          v-model:value="query.purchaseLink"
          allow-clear
          placeholder="全部"
          style="width: 150px"
          :options="[
            { label: '全部', value: 'all' },
            { label: '未完全采购', value: 'none' },
            { label: '已采购', value: 'merged' },
          ]"
        />
      </div>
      <div class="cl-f-actions">
        <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" @click="onSearch">查询</a-button>
        <a-button @click="onReset">重置</a-button>
      </div>
    </section>

    <section class="cl-card">
      <a-table
        :columns="columns"
        :data-source="list"
        :loading="loading"
        :pagination="false"
        row-key="id"
        bordered
        size="middle"
        :row-selection="{
          selectedRowKeys,
          onChange: onSelectChange,
          getCheckboxProps: (record: any) => ({ disabled: !isSelectable(record) }),
        }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'orderNo'">
            <a class="cl-link" @click="onDetail(record)">{{ record.orderNo }}</a>
          </template>
          <template v-else-if="column.key === 'productSummary'">
            <template v-if="productsOf(record).length">
              <template v-for="(p, i) in productsOf(record)" :key="`${p.productId || p.productName}-${i}`">
                <a
                  v-if="p.productId"
                  class="cl-link"
                  @click="onProductClick(p, $event)"
                >{{ p.productName || p.skuCode || p.productId }}</a>
                <span v-else>{{ p.productName || '-' }}</span>
                <span v-if="i < productsOf(record).length - 1">、</span>
              </template>
            </template>
            <span v-else>{{ record.productSummary || `${record.skuCount ?? 0} 款` }}</span>
          </template>
          <template v-else-if="column.key === 'supplierCount'">{{ record.supplierCount ?? 0 }} 家</template>
          <template v-else-if="column.key === 'remainQty'">{{ record.remainQty ?? record.totalQty ?? 0 }} 件</template>
          <template v-else-if="column.key === 'status'">
            <span class="cl-st" :class="statusClass(record.auditStatus)">{{ statusLabel(record.auditStatus) }}</span>
          </template>
          <template v-else-if="column.key === 'buyStatus'">
            <span class="cl-st" :class="buyStatus(record).cls">{{ buyStatus(record).label }}</span>
          </template>
          <template v-else-if="column.key === 'action'">
            <a class="cl-link" @click="onDetail(record)">详情</a>
              <a v-if="btn('btn_remove')" class="kcg-danger" style="color:#dc2626;margin-left:8px" @click.prevent="onDelete(record)">删除</a>
          </template>
        </template>
      </a-table>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
      <div v-if="selectedSummary.count" class="cl-banner">
        已勾选 <b>{{ selectedSummary.count }}</b> 条审核通过的需求单 · 共
        <b>{{ selectedSummary.skuCount }}</b> 款商品、<b>{{ selectedSummary.qty }}</b> 件需求；下一步在创建采购单页按供货商归类。
      </div>
      <p v-else class="cl-note">同一商品可来自多笔已通过需求单；创建时按供应商拆成多张采购单。</p>
    </section>

    <ProductDetail @register="registerProductDetail" />
  </div>
</template>

<style scoped>
/* 列表壳：固定高度、内部表格滚动；禁止套在新建/详情等长表单上 */
.cl-page {
  --p: #2f6bff;
  --g: #28c76f;
  height: 100%;
  min-height: 0;
  padding: 16px 20px 14px;
  background: #f5f7fb;
  color: #1e3a5f;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  box-sizing: border-box;
}
/*
 * 内嵌长表单：不要 height:100% + 嵌套 overflow-y:auto（易裁切且滚不动）。
 * 随内容撑开，由布局层 .app-main 滚动。
 */
.cl-subpage {
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 16px 20px 0;
  background: #f5f7fb;
}
.cl-subpage .cl-back {
  margin-bottom: 12px;
}
/* 内嵌时去掉子页重复外边距，避免双层 padding */
.cl-subpage :deep(.cl-page) {
  min-height: 0;
  padding: 0 0 28px;
  background: transparent;
}
.cl-page > .cl-head,
.cl-page > .cl-tabs,
.cl-page > .cl-toolbar,
.cl-page > .cl-banner,
.cl-page > .cl-note {
  flex-shrink: 0;
}
.cl-page > section.cl-toolbar {
  flex-shrink: 0;
}
.cl-page > section.cl-card:not(.cl-toolbar) {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  margin-bottom: 0;
}
.cl-page > section.cl-card:not(.cl-toolbar) > :deep(.ant-table-wrapper) {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.cl-page > section.cl-card:not(.cl-toolbar) > .kcg-pager,
.cl-page > section.cl-card:not(.cl-toolbar) > .cl-banner,
.cl-page > section.cl-card:not(.cl-toolbar) > .cl-note {
  flex-shrink: 0;
}
.cl-head { display: flex; justify-content: space-between; align-items: center; gap: 16px; margin-bottom: 14px; }
.cl-head-actions { display: flex; gap: 8px; flex-shrink: 0; align-items: center; }
.cl-title { margin: 0; font-size: 22px; font-weight: 700; color: #1f2937; }
.cl-gen {
  background: var(--g) !important;
  border-color: var(--g) !important;
  font-weight: 600 !important;
}
.cl-tabs { display: flex; gap: 8px; flex-wrap: wrap; margin-bottom: 12px; }
.cl-tab {
  border: 0; background: transparent; padding: 8px 14px; cursor: pointer;
  color: #5b6478; font-weight: 600; border-bottom: 2px solid transparent;
}
.cl-tab.active { color: var(--p); border-bottom-color: var(--p); }
.cl-card {
  background: #fff; border: 1px solid #e8ecf3; border-radius: 12px;
  padding: 16px 18px; margin-bottom: 14px;
}
.cl-sec { font-size: 15px; font-weight: 700; margin-bottom: 12px; }
.cl-toolbar {
  display: flex; align-items: center; gap: 12px;
  flex-wrap: nowrap; overflow-x: auto; padding: 12px 16px;
}
.cl-toolbar .cl-f { display: flex; align-items: center; gap: 6px; flex-shrink: 0; }
.cl-toolbar label { font-size: 12px; color: #52657d; font-weight: 600; white-space: nowrap; flex-shrink: 0; }
.cl-toolbar .cl-f-actions { display: flex; gap: 8px; flex-shrink: 0; margin-left: auto; }
.cl-pagebar {
  display: flex; justify-content: space-between; align-items: center; gap: 12px;
  margin-top: 12px; flex-wrap: wrap;
}
.cl-pagebar-left { font-size: 13px; color: #6b7280; }
.cl-selected { margin-left: 10px; color: var(--p); font-weight: 600; }
.cl-link { color: var(--p); cursor: pointer; }
.cl-st {
  display: inline-flex; align-items: center; height: 22px; padding: 0 8px; border-radius: 6px;
  font-size: 12px; font-weight: 650;
}
.cl-st.ok { background: #e8f8ef; color: #1f9d57; }
.cl-st.pending { background: #fff4e5; color: #d97706; }
.cl-st.merged { background: #eef4ff; color: #2f6bff; }
.cl-st.part { background: #fff4e5; color: #d97706; }
.cl-st.none { background: #f3f4f6; color: #6b7280; }
.cl-st.bad { background: #fdeaea; color: #ea5455; }
.cl-note { margin: 12px 0 0; font-size: 12px; color: #8b93a7; }
.cl-banner {
  margin-top: 12px; padding: 12px 14px; border-radius: 10px;
  background: #eefaf3; border: 1px solid #ccefdc; color: #1f9d57; font-size: 13px; line-height: 1.5;
}
.cl-banner b { color: #14804a; }
@media (max-width: 900px) {
  .cl-head, .cl-pagebar { flex-direction: column; align-items: flex-start; }
}
</style>

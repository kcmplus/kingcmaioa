<script lang="ts" setup>
/**
 * 销售线索列表 — 轻量填表（手填商品，不绑商品库）
 */
import { onMounted, reactive, ref } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import KcgListPager from '../_shared/KcgListPager.vue';
import { batchDelete, del, getList } from '#/api/kcg/salesLead';
import { firstImageUrl, formatTime } from '#/views/kcg/productCenter/helper/options';
import Form from './Form.vue';
import Detail from './Detail.vue';

defineOptions({ name: 'KcgSalesLeadList' });

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_add', 'btn_edit', 'btn_remove', 'btn_batchRemove']);

const loading = ref(false);
const list = ref<any[]>([]);
const total = ref(0);
const selectedRowKeys = ref<string[]>([]);
const formRef = ref<InstanceType<typeof Form>>();
const detailRef = ref<InstanceType<typeof Detail>>();

const query = reactive({
  keyword: '',
  currentPage: 1,
  pageSize: 10,
});

const columns = [
  { title: '线索单号', key: 'leadNo', width: 160 },
  { title: '商品名称', dataIndex: 'productName', key: 'productName', ellipsis: true },
  { title: '规格', dataIndex: 'spec', key: 'spec', width: 140, ellipsis: true },
  { title: '价格', key: 'price', width: 100 },
  { title: '照片', key: 'photo', width: 72 },
  { title: '备注说明', dataIndex: 'remark', key: 'remark', ellipsis: true },
  { title: '创建时间', key: 'creatorTime', width: 160 },
  { title: '操作', key: 'action', width: 160, fixed: 'right' as const },
];

function money(v: any) {
  if (v == null || v === '') return '-';
  const n = Number(v);
  return Number.isFinite(n) ? n.toFixed(2) : '-';
}

function pickId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || '').trim();
}

async function loadData() {
  loading.value = true;
  try {
    const res: any = await getList({
      keyword: query.keyword || undefined,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
    }).catch(() => null);
    const payload = res?.data || res || {};
    const rows = payload.list || [];
    list.value = (Array.isArray(rows) ? rows : []).map((r: any) => {
      const id = r?.id || r?.f_id || '';
      return id && !r.id ? { ...r, id } : r;
    });
    const pg = payload?.pagination || {};
    total.value = Number(pg.total ?? payload?.total ?? payload?.totalCount ?? list.value.length) || 0;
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
  query.currentPage = 1;
  loadData();
}

function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.pageSize = pageSize;
    query.currentPage = 1;
  } else {
    query.currentPage = page;
  }
  loadData();
}

function onSelectChange(keys: string[]) {
  selectedRowKeys.value = keys;
}

function onAdd() {
  formRef.value?.open();
}

function onEdit(row: Recordable) {
  formRef.value?.open(row);
}

function onDetail(row: Recordable) {
  detailRef.value?.open(row);
}

function onDelete(row: Recordable) {
  const id = pickId(row);
  if (!id) return;
  createConfirm({
    iconType: 'warning',
    title: '确认删除',
    content: `确认删除线索 ${row.leadNo || id}？删除后不可恢复。`,
    onOk: async () => {
      await del(id);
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
    content: `确认删除选中的 ${selectedRowKeys.value.length} 条销售线索？删除后不可恢复。`,
    onOk: async () => {
      await batchDelete([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

onMounted(() => loadData());
</script>

<template>
  <div class="sl-page">
    <div class="sl-head">
      <h1 class="sl-title">销售线索</h1>
      <div class="sl-head-actions">
        <a-button type="primary" @click="onAdd">+ 新增销售线索</a-button>
      </div>
    </div>

    <section class="sl-card sl-toolbar">
      <div class="sl-f">
        <label>关键词搜索</label>
        <a-input
          v-model:value="query.keyword"
          allow-clear
          placeholder="线索单号 / 商品名称 / 规格 / 备注"
          style="width: 280px"
          @press-enter="onSearch"
        />
      </div>
      <div class="sl-f-actions">
        <a-button
          v-if="btn('btn_batchRemove')"
          danger
          :disabled="!selectedRowKeys.length"
          @click="onBatchDelete"
        >批量删除</a-button>
        <a-button type="primary" @click="onSearch">查询</a-button>
        <a-button @click="onReset">重置</a-button>
      </div>
    </section>

    <section class="sl-card">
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
        }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'leadNo'">
            <a class="sl-link" @click="onDetail(record)">{{ record.leadNo || '-' }}</a>
          </template>
          <template v-else-if="column.key === 'price'">{{ money(record.price) }}</template>
          <template v-else-if="column.key === 'photo'">
            <img
              v-if="firstImageUrl(record.photoFiles)"
              class="sl-thumb"
              :src="firstImageUrl(record.photoFiles)"
              alt=""
            />
            <span v-else class="sl-muted">—</span>
          </template>
          <template v-else-if="column.key === 'creatorTime'">
            {{ formatTime(record.creatorTime) }}
          </template>
          <template v-else-if="column.key === 'action'">
            <a class="sl-link" @click="onDetail(record)">详情</a>
            <a
              v-if="btn('btn_edit')"
              class="sl-link"
              style="margin-left: 8px"
              @click="onEdit(record)"
            >编辑</a>
            <a
              v-if="btn('btn_remove')"
              class="kcg-danger"
              style="color: #dc2626; margin-left: 8px"
              @click.prevent="onDelete(record)"
            >删除</a>
          </template>
        </template>
      </a-table>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
      <p class="sl-note">手填商品信息，不绑定商品库；后续可在采购单流程中勾选线索整单带入。</p>
    </section>

    <Form ref="formRef" @done="loadData" />
    <Detail ref="detailRef" />
  </div>
</template>

<style scoped>
.sl-page {
  --p: #2f6bff;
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
.sl-page > .sl-head,
.sl-page > .sl-toolbar,
.sl-page > .sl-note {
  flex-shrink: 0;
}
.sl-page > section.sl-card:not(.sl-toolbar) {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  margin-bottom: 0;
}
.sl-page > section.sl-card:not(.sl-toolbar) > :deep(.ant-table-wrapper) {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.sl-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 16px;
  margin-bottom: 14px;
}
.sl-head-actions { display: flex; gap: 8px; flex-shrink: 0; align-items: center; }
.sl-title { margin: 0; font-size: 22px; font-weight: 700; color: #1f2937; }
.sl-card {
  background: #fff;
  border: 1px solid #e8ecf3;
  border-radius: 12px;
  padding: 16px 18px;
  margin-bottom: 14px;
}
.sl-toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: nowrap;
  overflow-x: auto;
  padding: 12px 16px;
}
.sl-toolbar .sl-f { display: flex; align-items: center; gap: 6px; flex-shrink: 0; }
.sl-toolbar label {
  font-size: 12px; color: #52657d; font-weight: 600; white-space: nowrap; flex-shrink: 0;
}
.sl-toolbar .sl-f-actions { display: flex; gap: 8px; flex-shrink: 0; margin-left: auto; }
.sl-link { color: var(--p); cursor: pointer; }
.sl-thumb {
  width: 40px; height: 40px; object-fit: cover; border-radius: 6px;
  border: 1px solid #e8ecf3; vertical-align: middle;
}
.sl-muted { color: #9ca3af; }
.sl-note { margin: 12px 0 0; font-size: 12px; color: #8b93a7; }
</style>

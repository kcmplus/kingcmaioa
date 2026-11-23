<script lang="ts" setup>
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import { onMounted, reactive, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { getCreditList, deleteCredit, batchDeleteCredit } from '#/api/kcg/storeMgmt';
import { applyStatusMap, lb } from '../helper/labels';
import KcgListPager from '../../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgCreditList' });
const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const router = useRouter();
const route = useRoute();
const loading = ref(false);
const list = ref<any[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const query = reactive({
  keyword: (route.query.keyword as string) || '',
  status: undefined as string | undefined,
  customerId: (route.query.customerId as string) || undefined,
  storeId: (route.query.storeId as string) || undefined,
  currentPage: 1,
  pageSize: 10,
});
const statusOpts = Object.entries(applyStatusMap).map(([value, label]) => ({ value, label }));

function unwrap(res: any) {
  const payload = res?.data || res || {};
  return { list: payload.list || [], total: Number(payload.pagination?.total ?? (payload.list || []).length) || 0 };
}

async function load() {
  loading.value = true;
  try {
    const r = unwrap(await getCreditList({ ...query }));
    list.value = (r.list || []).map((row: any) => ({ ...row, id: row.id || row.f_id }));
    total.value = r.total;
  } catch {
    list.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
}

function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.currentPage = 1;
    query.pageSize = pageSize;
  } else {
    query.currentPage = page;
  }
  load();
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
      await deleteCredit(id);
      createMessage.success('已删除');
      selectedRowKeys.value = selectedRowKeys.value.filter((k) => k !== id);
      load();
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
      await batchDeleteCredit([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      load();
    },
  });
}

onMounted(load);
</script>

<template>
  <div class="vx-page">
    <div class="vx-card vx-toolbar">
      <div class="vx-filters">
        <a-input v-model:value="query.keyword" allow-clear placeholder="申请编号 / 原因" style="width: 240px" @press-enter="load" />
        <a-select v-model:value="query.status" allow-clear placeholder="状态" :options="statusOpts" style="width: 150px" />
        <a-button type="primary" class="vx-primary" @click="() => { query.currentPage = 1; load(); }">查询</a-button>
      </div>
      <div class="vx-actions">
        <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button @click="router.push('/kcg/storeMgmt/store/index')">门店管理</a-button>
        <a-button type="primary" class="vx-primary" @click="router.push('/kcg/customerCenter')">去客户公司授信</a-button>
      </div>
    </div>
    <a-alert
      type="info"
      show-icon
      style="margin-bottom: 12px"
      message="授信已改到客户公司办理（$5,000 / 门店）"
      description="门店不再单独申请授信。请到「客户管理」编辑客户档案 →「银行与信用」，额度按门店数 × $5,000。本页仅保留历史授信记录查询。"
    />
    <div class="vx-card">
      <a-table :data-source="list" :loading="loading" row-key="id" :pagination="false" :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
        <a-table-column title="申请编号" data-index="applyNo" :width="150" />
        <a-table-column title="门店编号" :width="120">
          <template #default="{ record }">
            <a v-if="record.storeId" class="vx-link" @click="router.push(`/kcg/storeMgmt/store/detail?id=${record.storeId}`)">
              {{ record.storeNo || '查看门店' }}
            </a>
            <span v-else>-</span>
          </template>
        </a-table-column>
        <a-table-column title="适用门店" data-index="storeName" />
        <a-table-column title="归属客户" :width="160">
          <template #default="{ record }">
            <a v-if="record.customerId" class="vx-link" @click="router.push(`/kcg/customerCenter?openId=${record.customerId}`)">
              {{ record.customerLegalName || '查看客户' }}
            </a>
            <span v-else class="vx-muted">-</span>
          </template>
        </a-table-column>
        <a-table-column title="申请额度" :width="120">
          <template #default="{ record }">${{ record.applyLimit ?? '-' }}</template>
        </a-table-column>
        <a-table-column title="申请账期" data-index="applyTerm" :width="100" />
        <a-table-column title="状态" :width="100">
          <template #default="{ record }">
            <span class="vx-tag" :class="record.status">{{ lb(applyStatusMap, record.status) }}</span>
          </template>
        </a-table-column>
        <a-table-column title="申请时间" data-index="applyTime" :width="170" />
        <a-table-column title="操作" :width="200" fixed="right">
          <template #default="{ record }">
            <a class="vx-link" @click="router.push(`/kcg/storeMgmt/credit/detail?id=${record.id}`)">详情</a>
            <a
              v-if="record.status === 'pending'"
              class="vx-link"
              style="margin-left: 8px"
              @click="router.push(`/kcg/storeMgmt/credit/audit?id=${record.id}`)"
            >审核</a>
            <a
              v-if="btn('btn_remove')"
              style="color:#dc2626;margin-left:8px"
              @click.prevent="onDelete(record)"
            >删除</a>
          </template>
        </a-table-column>
      </a-table>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
    </div>
  </div>
</template>

<style scoped>
.vx-page{--vx-primary:#8b7cf6;--vx-primary-soft:#ede9fe;--vx-border:#e8e0ff;min-height:100%;padding:16px 20px 28px;background:linear-gradient(180deg,#f7f5ff,#faf8ff);color:#4b4664}
.vx-toolbar{display:flex;justify-content:space-between;align-items:center;gap:12px;flex-wrap:wrap}
.vx-actions{display:flex;gap:8px}
.vx-card{background:#fff;border:1px solid var(--vx-border);border-radius:12px;padding:16px 18px;margin-bottom:12px}
.vx-filters{display:flex;gap:8px;flex-wrap:wrap;align-items:center;flex:1}.vx-primary{background:var(--vx-primary)!important;border-color:var(--vx-primary)!important}
.vx-link{color:#6d5ae6;cursor:pointer}.vx-muted{color:#9a95b0}
.vx-tag{display:inline-block;padding:2px 10px;border-radius:999px;font-size:12px;background:var(--vx-primary-soft);color:#6d5ae6}
.vx-tag.pending{background:#fff4e5;color:#d48806}
.vx-tag.approved{background:#e7f7ee;color:#1f9d57}
.vx-tag.rejected{background:#ffecec;color:#cf1322}
.vx-tag.returned{background:#fff1f0;color:#d46b08}
.vx-tag.draft{background:#f2f3f7;color:#6b7280}
.vx-pager{display:flex;justify-content:flex-end;margin-top:12px}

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

</style>

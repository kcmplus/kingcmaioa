<script lang="ts" setup>
import { onActivated, onMounted, reactive, ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';

import { ReloadOutlined, SearchOutlined } from '@ant-design/icons-vue';

import { confirmCreditMemo, getCreditMemoDetail, getCreditMemoList, deleteCreditMemo, batchDeleteCreditMemo } from '#/api/kcg/finance';

import KcgListPager from '../../_shared/KcgListPager.vue';
import { exportCreditMemoWord, printCreditMemo } from '../../_shared/kcgPrint';
import CreditMemoDetail from './CreditMemoDetail.vue';

defineOptions({ name: 'KcgCreditMemo' });

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const loading = ref(false);
const confirming = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const detail = reactive<Recordable>({ creditMemo: {}, lines: [], company: {}, store: {} });
const [registerDetail, { openModal }] = useModal();

const query = reactive({
  keyword: '',
  status: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const statusMap: Recordable = { pending_audit: '待确认', confirmed: '已确认' };
const sourceMap: Recordable = { return: '退货', adj: '货损差价' };

const columns = [
  { title: 'Credit Memo', dataIndex: 'cmNo', key: 'cmNo', width: 150 },
  { title: '客户公司', dataIndex: 'companyName', key: 'companyName', width: 160 },
  { title: '来源类型', key: 'sourceType', width: 100 },
  { title: '来源单据', dataIndex: 'sourceNo', key: 'sourceNo', width: 140 },
  { title: '原发票', dataIndex: 'invoiceNo', key: 'invoiceNo', width: 140 },
  { title: '贷项金额', key: 'totalAmount', width: 120 },
  { title: '状态', key: 'status', width: 100 },
  { title: '操作', key: 'action', width: 160, fixed: 'right' },
];

function unwrap(res: any) {
  return res?.data ?? res ?? {};
}

function onSearch() {
  query.currentPage = 1;
  loadData();
}

function onReset() {
  query.keyword = '';
  query.status = undefined;
  query.currentPage = 1;
  loadData();
}

async function loadData() {
  loading.value = true;
  try {
    const res = await getCreditMemoList({ ...query });
    const payload = unwrap(res);
    list.value = payload.list || [];
    total.value = Number(payload.pagination?.total ?? list.value.length) || 0;
  } finally {
    loading.value = false;
  }
}

async function loadDetail(id: string) {
  const res = await getCreditMemoDetail(id);
  const data = unwrap(res);
  detail.creditMemo = data.creditMemo || {};
  detail.lines = data.lines || [];
  detail.company = data.company || {};
  detail.store = data.store || {};
}

function printMemo() {
  printCreditMemo({
    cm: detail.creditMemo,
    lines: detail.lines,
    company: detail.company,
    store: detail.store,
  });
}

function exportMemoWord() {
  exportCreditMemoWord({
    cm: detail.creditMemo,
    lines: detail.lines,
    company: detail.company,
    store: detail.store,
  });
}

async function showDetail(row: Recordable) {
  await loadDetail(row.id);
  openModal(true);
}

function doConfirm() {
  const cm = detail.creditMemo;
  if (!cm?.id || cm.status === 'confirmed') return;
  createConfirm({
    iconType: 'warning',
    title: '确认贷项单',
    content: `确认后 ${cm.cmNo} 将生效并抵扣客户下期应收，金额 ${cm.currency || 'USD'} ${Number(cm.totalAmount || 0).toFixed(2)}。`,
    onOk: async () => {
      confirming.value = true;
      try {
        await confirmCreditMemo(cm.id);
        createMessage.success('贷项单已确认');
        await loadDetail(cm.id);
        await loadData();
      } finally {
        confirming.value = false;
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
      await deleteCreditMemo(id);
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
      await batchDeleteCreditMemo([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

onMounted(loadData);

// 标签页缓存场景下，切回本页时 onMounted 不会再执行，需在激活时重新拉取
let firstActivated = true;
onActivated(() => {
  if (firstActivated) {
    firstActivated = false;
    return;
  }
  loadData();
});
</script>

<template>
  <div class="kcg-list-page is-fixed">
    <div class="kcg-head">
      <div>
        <div class="kcg-title">Credit Memo</div>
        <div class="kcg-subtitle">退货验收或差价调整形成独立贷项单，不覆盖原发票金额</div>
      </div>
    </div>

    <div class="kcg-filter">
      <div class="kcg-filter-row">
        <a-input v-model:value="query.keyword" allow-clear class="kcg-filter-keyword" placeholder="贷项单 / 原发票" @press-enter="onSearch">
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-select
          v-model:value="query.status"
          allow-clear
          class="kcg-filter-item"
          placeholder="处理状态"
          :options="Object.entries(statusMap).map(([value, label]) => ({ value, label }))" />
        <div class="kcg-filter-actions">
          <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" class="kcg-btn-primary" @click="onSearch"><SearchOutlined /> 查询</a-button>
          <a-button @click="loadData"><ReloadOutlined /> 刷新</a-button>
          <a-button @click="onReset">重置</a-button>
        </div>
      </div>
    </div>

    <div class="kcg-table-card">
      <div class="kcg-table-scroll">
        <a-table :columns="columns" :data-source="list" :loading="loading" row-key="id" :pagination="false" size="middle" :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'cmNo'">
              <a class="kcg-link" @click.prevent="showDetail(record)">{{ record.cmNo || '—' }}</a>
            </template>
            <template v-else-if="column.key === 'sourceType'">
              <span class="cm-source" :class="record.sourceType === 'adj' ? 'adj' : 'return'">
                {{ sourceMap[record.sourceType] || record.sourceType || '—' }}
              </span>
            </template>
            <template v-else-if="column.key === 'totalAmount'">
              <span class="kcg-money">{{ record.currency || 'USD' }} {{ Number(record.totalAmount || 0).toFixed(2) }}</span>
            </template>
            <template v-else-if="column.key === 'status'">
              <span class="kcg-status" :class="`st-${record.status || 'pending_audit'}`">
                {{ statusMap[record.status] || record.status }}
              </span>
            </template>
            <template v-else-if="column.key === 'action'">
              <div class="kcg-ops">
                <a @click.prevent="showDetail(record)">详情</a>
              <a v-if="btn('btn_remove')" class="kcg-danger" style="color:#dc2626;margin-left:8px" @click.prevent="onDelete(record)">删除</a>
            </div>
            </template>
          </template>
        </a-table>
      </div>
      <KcgListPager v-model:current="query.currentPage" v-model:page-size="query.pageSize" :total="total" @change="loadData" />
    </div>

    <BasicModal
      @register="registerDetail"
      title="Credit Memo 详情"
      :width="1000"
      :centered="true"
      :footer="null"
      :destroy-on-close="true"
      :mask-closable="false">
      <div class="cm-toolbar">
        <a-button size="small" @click="printMemo">打印 Credit Memo</a-button>
        <a-button size="small" type="primary" class="kcg-btn-primary" @click="exportMemoWord">导出 Word</a-button>
      </div>
      <CreditMemoDetail :cm="detail.creditMemo" :lines="detail.lines" :confirming="confirming" @confirm="doConfirm" />
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-list-page.scss';

.cm-toolbar {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  margin-bottom: 10px;
}

.cm-source {
  display: inline-flex;
  align-items: center;
  height: 22px;
  padding: 0 8px;
  border-radius: 999px;
  font-size: 12px;
  font-weight: 600;
}
.cm-source.return {
  color: #2563eb;
  background: #e8f1ff;
}
.cm-source.adj {
  color: #b7791f;
  background: #fff8e1;
}
</style>

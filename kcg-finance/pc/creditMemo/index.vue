<script lang="ts" setup>
import { onMounted, reactive, ref } from 'vue';
import { SearchOutlined } from '@ant-design/icons-vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { getCreditMemoDetail, getCreditMemoList } from '#/api/kcg/finance';
import KcgListPager from '../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgCreditMemo' });

const loading = ref(false);
const list = ref<Recordable[]>([]);
const total = ref(0);
const detail = reactive<Recordable>({ creditMemo: {}, lines: [] });
const [registerDetail, { openModal }] = useModal();

const query = reactive({
  keyword: '',
  status: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const statusMap: Recordable = { pending_audit: '待审核', confirmed: '已确认' };
const sourceMap: Recordable = { return: '退货', adj: '货损差价' };

const columns = [
  { title: 'Credit Memo', dataIndex: 'cmNo', key: 'cmNo', width: 150 },
  { title: '客户公司', dataIndex: 'companyName', key: 'companyName', width: 160 },
  { title: '来源类型', key: 'sourceType', width: 100 },
  { title: '来源单据', dataIndex: 'sourceNo', key: 'sourceNo', width: 140 },
  { title: '原发票', dataIndex: 'invoiceNo', key: 'invoiceNo', width: 140 },
  { title: '贷项金额', key: 'totalAmount', width: 120 },
  { title: '状态', key: 'status', width: 100 },
  { title: '操作', key: 'action', width: 100, fixed: 'right' },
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

async function showDetail(row: Recordable) {
  const res = await getCreditMemoDetail(row.id);
  const data = unwrap(res);
  detail.creditMemo = data.creditMemo || {};
  detail.lines = data.lines || [];
  openModal(true);
}

onMounted(loadData);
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
        <a-input
          v-model:value="query.keyword"
          allow-clear
          class="kcg-filter-keyword"
          placeholder="贷项单 / 原发票"
          @press-enter="onSearch"
        >
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-select
          v-model:value="query.status"
          allow-clear
          class="kcg-filter-item"
          placeholder="处理状态"
          :options="Object.entries(statusMap).map(([value, label]) => ({ value, label }))"
        />
        <div class="kcg-filter-actions">
          <a-button type="primary" class="kcg-btn-primary" @click="onSearch"><SearchOutlined /> 查询</a-button>
          <a-button @click="onReset">重置</a-button>
        </div>
      </div>
    </div>

    <div class="kcg-table-card">
      <div class="kcg-table-scroll">
      <a-table :columns="columns" :data-source="list" :loading="loading" row-key="id" :pagination="false" size="middle">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'cmNo'">
            <a class="kcg-link" @click.prevent="showDetail(record)">{{ record.cmNo || '—' }}</a>
          </template>
          <template v-else-if="column.key === 'sourceType'">{{ sourceMap[record.sourceType] || record.sourceType }}</template>
          <template v-else-if="column.key === 'totalAmount'">
            <span class="kcg-money">USD {{ Number(record.totalAmount || 0).toFixed(2) }}</span>
          </template>
          <template v-else-if="column.key === 'status'">
            <span class="kcg-status" :class="`st-${record.status || 'draft'}`">
              {{ statusMap[record.status] || record.status }}
            </span>
          </template>
          <template v-else-if="column.key === 'action'">
            <div class="kcg-ops">
              <a @click.prevent="showDetail(record)">详情</a>
            </div>
          </template>
        </template>
      </a-table>
      </div>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="loadData"
      />
    </div>

    <BasicModal @register="registerDetail" title="Credit Memo 详情" :width="900" :centered="true" :footer="null" :destroy-on-close="true">
      <div class="kcg-detail-meta">
        <span>贷项单：{{ detail.creditMemo.cmNo || '—' }}</span>
        <span>原发票：{{ detail.creditMemo.invoiceNo || '—' }}</span>
        <span class="kcg-status" :class="`st-${detail.creditMemo.status || 'draft'}`">
          {{ statusMap[detail.creditMemo.status] || detail.creditMemo.status }}
        </span>
      </div>
      <a-descriptions bordered size="small" :column="2">
        <a-descriptions-item label="贷项单号">{{ detail.creditMemo.cmNo }}</a-descriptions-item>
        <a-descriptions-item label="状态">
          <span class="kcg-status" :class="`st-${detail.creditMemo.status || 'draft'}`">
            {{ statusMap[detail.creditMemo.status] || detail.creditMemo.status }}
          </span>
        </a-descriptions-item>
        <a-descriptions-item label="客户公司">{{ detail.creditMemo.companyName }}</a-descriptions-item>
        <a-descriptions-item label="门店">{{ detail.creditMemo.storeName }}</a-descriptions-item>
        <a-descriptions-item label="来源退货">{{ detail.creditMemo.sourceNo }}</a-descriptions-item>
        <a-descriptions-item label="原发票">{{ detail.creditMemo.invoiceNo }}</a-descriptions-item>
        <a-descriptions-item label="库存处理">{{ detail.creditMemo.inventoryHandle }}</a-descriptions-item>
        <a-descriptions-item label="账务处理">{{ detail.creditMemo.accountingHandle }}</a-descriptions-item>
        <a-descriptions-item label="贷项金额">
          <span class="kcg-money">USD {{ Number(detail.creditMemo.totalAmount || 0).toFixed(2) }}</span>
        </a-descriptions-item>
        <a-descriptions-item label="模板">{{ detail.creditMemo.templateCode || 'KCG-05' }}</a-descriptions-item>
      </a-descriptions>
      <a-table
        style="margin-top: 12px"
        size="small"
        row-key="id"
        :pagination="false"
        :data-source="detail.lines"
        :columns="[
          { title: 'SKU', dataIndex: 'skuCode' },
          { title: '商品', dataIndex: 'productName' },
          { title: '原发数量', dataIndex: 'shippedQty' },
          { title: '贷项数量', dataIndex: 'creditQty' },
          { title: '单价', dataIndex: 'unitPrice' },
          { title: '金额', dataIndex: 'amount' },
          { title: '原因', dataIndex: 'reason' },
        ]"
      />
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import '../_shared/kcg-list-page.scss';
</style>

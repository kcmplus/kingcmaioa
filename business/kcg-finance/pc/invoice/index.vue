<script lang="ts" setup>
import { onActivated, onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { ReloadOutlined, SearchOutlined } from '@ant-design/icons-vue';
import dayjs from 'dayjs';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import { createPayment, getInvoiceDetail, getInvoiceList, deleteInvoice, batchDeleteInvoice } from '#/api/kcg/finance';
import KcgListPager from '../../_shared/KcgListPager.vue';
import { exportInvoicePdf, printInvoice } from '../../_shared/kcgPrint';
import SalesInvoiceDetail from './SalesInvoiceDetail.vue';

defineOptions({ name: 'KcgSalesInvoice' });

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const route = useRoute();
const router = useRouter();
const loading = ref(false);
const paying = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const detail = reactive<Recordable>({
  invoice: {},
  lines: [],
  company: {},
  store: {},
  so: {},
  salesRep: '',
  delivery: {},
  shipDate: '',
});
const payAmount = ref<number>(0);
const payDate = ref<string>(dayjs().format('YYYY-MM-DD'));
const [registerDetail, { openModal }] = useModal();

const query = reactive({
  keyword: '',
  status: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const payMap: Recordable = {
  open: '待收款',
  not_due: '未到期',
  pending_clear: '待核销',
  cleared: '已核销',
};

const columns = [
  { title: '发票号', dataIndex: 'invoiceNo', key: 'invoiceNo', width: 150 },
  { title: '销售订单', dataIndex: 'soNo', key: 'soNo', width: 150 },
  { title: '送货单', dataIndex: 'deliveryNo', key: 'deliveryNo', width: 140 },
  { title: 'Bill To', dataIndex: 'companyName', key: 'companyName', width: 180 },
  { title: '金额', key: 'totalAmount', width: 120 },
  { title: '到期日', key: 'dueDate', width: 120 },
  { title: '收款状态', key: 'paymentStatus', width: 100 },
  { title: '操作', key: 'action', width: 200, fixed: 'right' },
];

function unwrap(res: any) {
  return res?.data ?? res ?? {};
}

function fmtDate(v: any) {
  if (!v) return '—';
  const d = new Date(v);
  if (Number.isNaN(d.getTime())) return String(v).slice(0, 10);
  return d.toISOString().slice(0, 10);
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
    const res = await getInvoiceList({ ...query });
    const payload = unwrap(res);
    list.value = payload.list || [];
    total.value = Number(payload.pagination?.total ?? list.value.length) || 0;
  } finally {
    loading.value = false;
  }
}

async function loadDetail(id: string) {
  const res = await getInvoiceDetail(id);
  const data = unwrap(res);
  detail.invoice = data.invoice || {};
  detail.lines = data.lines || [];
  detail.company = data.company || {};
  detail.store = data.store || {};
  detail.so = data.so || {};
  detail.salesRep = data.salesRep || data.so?.ordererName || '';
  detail.delivery = data.delivery || {};
  detail.shipDate = data.shipDate || data.delivery?.shipDate || '';
  payAmount.value = Number(detail.invoice.totalAmount || 0);
  payDate.value = dayjs().format('YYYY-MM-DD');
}

async function showDetail(row: Recordable) {
  await loadDetail(row.id);
  openModal(true);
}

function invoicePrintPayload() {
  return {
    invoice: detail.invoice,
    lines: detail.lines || [],
    company: detail.company,
    store: detail.store,
    so: detail.so,
    salesRep: detail.salesRep,
    delivery: detail.delivery,
    shipDate: detail.shipDate,
  };
}

function printInvoiceDoc() {
  if (!detail.invoice?.invoiceNo) return;
  printInvoice(invoicePrintPayload());
}

function exportInvoiceDoc() {
  if (!detail.invoice?.invoiceNo) return;
  exportInvoicePdf(invoicePrintPayload());
  createMessage.info('已打开打印窗口，选择「另存为 PDF」即可导出');
}

/** 列表操作：加载发票详情后下载（导出 PDF） */
async function downloadInvoice(row: Recordable) {
  if (!row?.id) return;
  try {
    await loadDetail(row.id);
    if (!detail.invoice?.invoiceNo) {
      createMessage.warning('发票数据不完整，无法下载');
      return;
    }
    exportInvoicePdf(invoicePrintPayload());
    createMessage.info('已打开打印窗口，选择「另存为 PDF」即可下载');
  } catch (e: any) {
    createMessage.error(e?.message || '加载发票失败');
  }
}

function doPay() {
  const inv = detail.invoice;
  if (!inv?.id) return;
  if (!payAmount.value || payAmount.value <= 0) {
    createMessage.warning('请输入本次收款金额');
    return;
  }
  if (!payDate.value) {
    createMessage.warning('请选择到账日期');
    return;
  }
  createConfirm({
    iconType: 'warning',
    title: '登记收款',
    content: `为发票 ${inv.invoiceNo} 登记收款 ${inv.currency || 'USD'} ${Number(
      payAmount.value,
    ).toFixed(2)}（到账日期 ${payDate.value}）。`,
    onOk: async () => {
      paying.value = true;
      try {
        await createPayment({
          companyId: inv.companyId,
          amount: payAmount.value,
          invoiceId: inv.id,
          invoiceNo: inv.invoiceNo,
          payDate: payDate.value,
        });
        createMessage.success('收款已登记');
        await loadDetail(inv.id);
        await loadData();
      } finally {
        paying.value = false;
      }
    },
  });
}

function goSo(inv: Recordable) {
  if (!inv?.soId && !inv?.soNo) return;
  router.push({ path: '/kcg/storeMgmt/storeOrder/index', query: inv.soId ? { soId: inv.soId } : { soNo: inv.soNo } });
}

function goDelivery(inv: Recordable) {
  if (!inv?.deliveryId && !inv?.deliveryNo) return;
  router.push({
    path: '/kcg/storeMgmt/delivery/index',
    query: inv.deliveryId ? { deliveryId: inv.deliveryId } : { deliveryNo: inv.deliveryNo },
  });
}

async function openFromQuery() {
  const id = String(route.query.id || '').trim();
  const no = String(route.query.no || '').trim();
  if (!id && !no) return;
  try {
    if (id) {
      await showDetail({ id });
    } else {
      query.keyword = no;
      query.currentPage = 1;
      await loadData();
      const hit = (list.value || []).find((x: Recordable) => String(x.invoiceNo || '') === no) || list.value?.[0];
      if (hit?.id) await showDetail(hit);
    }
  } finally {
    router.replace({ path: route.path, query: {} });
  }
}

watch(
  () => [route.query.id, route.query.no],
  () => {
    if (route.query.id || route.query.no) openFromQuery();
  },
);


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
      await deleteInvoice(id);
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
      await batchDeleteInvoice([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

onMounted(async () => {
  await loadData();
  await openFromQuery();
});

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
        <div class="kcg-title">销售发票</div>
        <div class="kcg-subtitle">销售发票关联门店订单与实发送货单；退货差额由 Credit Memo 单独抵扣</div>
      </div>
    </div>

    <div class="kcg-filter">
      <div class="kcg-filter-row">
        <a-input
          v-model:value="query.keyword"
          allow-clear
          class="kcg-filter-keyword"
          placeholder="发票号 / 订单"
          @press-enter="onSearch"
        >
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-select
          v-model:value="query.status"
          allow-clear
          class="kcg-filter-item"
          placeholder="收款状态"
          :options="Object.entries(payMap).map(([value, label]) => ({ value, label }))"
        />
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
          <template v-if="column.key === 'invoiceNo'">
            <a class="kcg-link" @click.prevent="showDetail(record)">{{ record.invoiceNo || '—' }}</a>
          </template>
          <template v-else-if="column.key === 'soNo'">
            <a v-if="record.soNo" class="kcg-link" @click.prevent="goSo(record)">{{ record.soNo }}</a>
            <span v-else>—</span>
          </template>
          <template v-else-if="column.key === 'deliveryNo'">
            <a v-if="record.deliveryNo" class="kcg-link" @click.prevent="goDelivery(record)">{{ record.deliveryNo }}</a>
            <span v-else>—</span>
          </template>
          <template v-else-if="column.key === 'totalAmount'">
            <span class="kcg-money">{{ record.currency || 'USD' }} {{ Number(record.totalAmount || 0).toFixed(2) }}</span>
          </template>
          <template v-else-if="column.key === 'dueDate'">{{ fmtDate(record.dueDate) }}</template>
          <template v-else-if="column.key === 'paymentStatus'">
            <span class="kcg-status" :class="`st-${record.paymentStatus || 'open'}`">
              {{ payMap[record.paymentStatus] || record.paymentStatus }}
            </span>
          </template>
          <template v-else-if="column.key === 'action'">
            <div class="kcg-ops">
              <a @click.prevent="showDetail(record)">详情</a>
              <a style="margin-left:8px" @click.prevent="downloadInvoice(record)">下载发票</a>
              <a v-if="btn('btn_remove')" class="kcg-danger" style="color:#dc2626;margin-left:8px" @click.prevent="onDelete(record)">删除</a>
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

    <BasicModal
      @register="registerDetail"
      title="销售发票详情"
      :width="1000"
      :centered="true"
      :footer="null"
      :destroy-on-close="true"
      :mask-closable="false"
    >
      <SalesInvoiceDetail
        :invoice="detail.invoice"
        :lines="detail.lines"
        :company="detail.company"
        :store="detail.store"
        v-model:pay-amount="payAmount"
        v-model:pay-date="payDate"
        :pay-loading="paying"
        @submit-pay="doPay"
        @print="printInvoiceDoc"
        @export-pdf="exportInvoiceDoc"
        @open-so="goSo"
        @open-delivery="goDelivery"
      />
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-list-page.scss';
@import '../../_shared/kcg-detail.scss';
</style>

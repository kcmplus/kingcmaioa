<script lang="ts" setup>
import { onActivated, onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { PlusOutlined, ReloadOutlined, SearchOutlined } from '@ant-design/icons-vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import {
  generateStatement,
  getCreditMemoDetail,
  getInvoiceDetail,
  getStatementDetail,
  getStatementList,
  updateStatementStatus,
} from '#/api/kcg/finance';
import { getCompanyList } from '#/api/kcg/storeMgmt';
import KcgListPager from '../../_shared/KcgListPager.vue';
import CustStatementDetail from './CustStatementDetail.vue';
import SalesInvoiceDetail from '../invoice/SalesInvoiceDetail.vue';
import CreditMemoDetail from '../creditMemo/CreditMemoDetail.vue';

defineOptions({ name: 'KcgCustStatement' });

const { createMessage, createConfirm } = useMessage();
const route = useRoute();
const router = useRouter();
const loading = ref(false);
const list = ref<Recordable[]>([]);
const total = ref(0);
const companies = ref<Recordable[]>([]);
const detail = reactive<Recordable>({ statement: {}, lines: [], invoiceSoMap: {} });
const genForm = reactive({ companyId: undefined as string | undefined, billPeriod: '' });
const refDoc = reactive<Recordable>({ title: '', kind: '', data: { lines: [] } });
const [registerDetail, { openModal: openDetail, closeModal: closeDetailModal }] = useModal();
const [registerGen, { openModal: openGen, closeModal: closeGen }] = useModal();
const [registerRef, { openModal: openRefModal, closeModal: closeRefModal }] = useModal();

const query = reactive({
  keyword: '',
  status: undefined as string | undefined,
  billPeriod: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const statusMap: Recordable = {
  pending_send: '待发送',
  pending_confirm: '待确认',
  confirmed: '已确认',
};

const columns = [
  { title: '结算单号', dataIndex: 'statementNo', key: 'statementNo', width: 150 },
  { title: '客户公司', dataIndex: 'companyName', key: 'companyName', width: 180 },
  { title: '账期', dataIndex: 'billPeriod', key: 'billPeriod', width: 100 },
  { title: '发票数', dataIndex: 'invoiceCount', key: 'invoiceCount', width: 80 },
  { title: 'Credit Memo', dataIndex: 'cmCount', key: 'cmCount', width: 110 },
  { title: '本期应收', key: 'invoiceAmount', width: 120 },
  { title: '对账状态', key: 'status', width: 100 },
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
  query.billPeriod = undefined;
  query.currentPage = 1;
  loadData();
}

async function loadCompanies() {
  try {
    const res = await getCompanyList({ currentPage: 1, pageSize: 200 });
    const payload = unwrap(res);
    companies.value = payload.list || [];
  } catch {
    companies.value = [];
  }
}

async function loadData() {
  loading.value = true;
  try {
    const res = await getStatementList({ ...query });
    const payload = unwrap(res);
    list.value = payload.list || [];
    total.value = Number(payload.pagination?.total ?? list.value.length) || 0;
  } finally {
    loading.value = false;
  }
}

async function loadDetail(id: string) {
  const res = await getStatementDetail(id);
  const data = unwrap(res);
  detail.statement = data.statement || {};
  detail.lines = data.lines || [];
  detail.invoiceSoMap = data.invoiceSoMap || {};
}

async function showDetail(row: Recordable) {
  await loadDetail(row.id);
  openDetail(true);
}

function goSoFromLine(ref: Recordable) {
  if (!ref?.soId && !ref?.soNo) return;
  closeDetailModal();
  router.push({ path: '/kcg/storeMgmt/storeOrder/index', query: ref.soId ? { soId: ref.soId } : { soNo: ref.soNo } });
}

async function doGenerate() {
  if (!genForm.companyId || !genForm.billPeriod) {
    createMessage.warning('请选择客户公司与账期');
    return;
  }
  const res = await generateStatement({
    companyId: genForm.companyId,
    billPeriod: genForm.billPeriod,
  });
  createMessage.success('结算单已生成');
  closeGen();
  await loadData();
  const data = unwrap(res);
  if (data?.statement?.id) await showDetail(data.statement);
}

function nextStatusLabel(status?: string) {
  if (status === 'pending_send') return '标记已发送（进入待确认）';
  if (status === 'pending_confirm') return '客户确认（对账锁定）';
  return '';
}

function doMarkSent() {
  createConfirm({
    iconType: 'warning',
    title: '标记已发送',
    content: `将结算单 ${detail.statement.statementNo} 发送客户对账，进入「待确认」。`,
    onOk: async () => {
      await updateStatementStatus(detail.statement.id, 'pending_confirm');
      createMessage.success('已发送，等待客户确认');
      await loadDetail(detail.statement.id);
      await loadData();
    },
  });
}

function doConfirm() {
  createConfirm({
    iconType: 'warning',
    title: '客户确认',
    content: `确认结算单 ${detail.statement.statementNo} 无误，本期对账锁定。`,
    onOk: async () => {
      await updateStatementStatus(detail.statement.id, 'confirmed');
      createMessage.success('对账已确认');
      await loadDetail(detail.statement.id);
      await loadData();
    },
  });
}

function doRecall() {
  createConfirm({
    iconType: 'warning',
    title: '撤回重发',
    content: `将结算单 ${detail.statement.statementNo} 退回「待发送」，可重新对账。`,
    onOk: async () => {
      await updateStatementStatus(detail.statement.id, 'pending_send');
      createMessage.success('已撤回，可重新发送');
      await loadDetail(detail.statement.id);
      await loadData();
    },
  });
}

async function openRefInvoice(id: string) {
  const res = await getInvoiceDetail(id);
  const data = unwrap(res);
  refDoc.title = `销售发票 ${data.invoice?.invoiceNo || ''}`;
  refDoc.kind = 'invoice';
  refDoc.data = data || { lines: [] };
  openRefModal(true);
}

async function openRefCreditMemo(id: string) {
  const res = await getCreditMemoDetail(id);
  const data = unwrap(res);
  refDoc.title = `Credit Memo ${data.creditMemo?.cmNo || ''}`;
  refDoc.kind = 'credit_memo';
  refDoc.data = data || { lines: [] };
  openRefModal(true);
}

function goSoByInvoice(inv: Recordable) {
  if (!inv?.soId && !inv?.soNo) return;
  closeRefModal();
  router.push({ path: '/kcg/storeMgmt/storeOrder/index', query: inv.soId ? { soId: inv.soId } : { soNo: inv.soNo } });
}

function goDeliveryByInvoice(inv: Recordable) {
  if (!inv?.deliveryId && !inv?.deliveryNo) return;
  closeRefModal();
  router.push({ path: '/kcg/storeMgmt/delivery/index', query: inv.deliveryId ? { id: inv.deliveryId } : { no: inv.deliveryNo } });
}

async function openFromQuery() {
  const id = String(route.query.id || '').trim();
  const soNo = String(route.query.soNo || '').trim();
  if (!id && !soNo) return;
  try {
    if (id) {
      await showDetail({ id });
      return;
    }
    query.keyword = soNo;
    query.currentPage = 1;
    await loadData();
    const hit = (list.value || [])[0];
    if (hit?.id) {
      await showDetail(hit);
    } else {
      createMessage.info('该门店订单暂未生成结算单');
    }
  } finally {
    router.replace({ path: route.path, query: {} });
  }
}

watch(
  () => [route.query.id, route.query.soNo],
  () => {
    if (route.query.id || route.query.soNo) openFromQuery();
  },
);

onMounted(async () => {
  await loadCompanies();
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
        <div class="kcg-title">客户结算单</div>
        <div class="kcg-subtitle">按客户公司与账期汇总发票、贷项与收款；门店为交易来源，公司为结算主体</div>
      </div>
      <div class="kcg-head-actions">
        <a-button type="primary" class="kcg-btn-primary" @click="openGen(true)">
          <PlusOutlined /> 生成结算单
        </a-button>
      </div>
    </div>

    <div class="kcg-filter">
      <div class="kcg-filter-row">
        <a-input
          v-model:value="query.keyword"
          allow-clear
          class="kcg-filter-keyword"
          placeholder="结算单号 / 客户 / 门店订单号"
          @press-enter="onSearch"
        >
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-input v-model:value="query.billPeriod" allow-clear class="kcg-filter-item" placeholder="账期 yyyy-MM" />
        <a-select
          v-model:value="query.status"
          allow-clear
          class="kcg-filter-item"
          placeholder="对账状态"
          :options="Object.entries(statusMap).map(([value, label]) => ({ value, label }))"
        />
        <div class="kcg-filter-actions">
          <a-button type="primary" class="kcg-btn-primary" @click="onSearch"><SearchOutlined /> 查询</a-button>
          <a-button @click="loadData"><ReloadOutlined /> 刷新</a-button>
          <a-button @click="onReset">重置</a-button>
        </div>
      </div>
    </div>

    <div class="kcg-table-card">
      <div class="kcg-table-scroll">
      <a-table :columns="columns" :data-source="list" :loading="loading" row-key="id" :pagination="false" size="middle">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'statementNo'">
            <a class="kcg-link" @click.prevent="showDetail(record)">{{ record.statementNo || '—' }}</a>
          </template>
          <template v-else-if="column.key === 'invoiceAmount'">
            <span class="kcg-money">USD {{ Number(record.invoiceAmount || 0).toFixed(2) }}</span>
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

    <BasicModal @register="registerGen" title="生成结算单" :width="480" :centered="true" show-ok-btn ok-text="生成" @ok="doGenerate">
      <a-form layout="vertical">
        <a-form-item label="客户公司" required>
          <a-select
            v-model:value="genForm.companyId"
            show-search
            option-filter-prop="label"
            :options="companies.map((c) => ({ value: c.id, label: c.companyName }))"
            placeholder="选择客户公司"
          />
        </a-form-item>
        <a-form-item label="账期" required>
          <a-input v-model:value="genForm.billPeriod" placeholder="yyyy-MM，如 2026-11" />
        </a-form-item>
      </a-form>
      <div class="kcg-dv-note">
        同一客户同一账期只会生成一张结算单；已生成的会直接打开已有单据。
        贷项仅计入<b>已确认</b>的 Credit Memo。
      </div>
    </BasicModal>

    <BasicModal
      @register="registerDetail"
      title="客户结算单详情"
      :width="1100"
      :centered="true"
      :footer="null"
      :destroy-on-close="true"
      :mask-closable="false"
    >
      <CustStatementDetail
        :statement="detail.statement"
        :lines="detail.lines"
        :invoice-so-map="detail.invoiceSoMap"
        @mark-sent="doMarkSent"
        @confirm="doConfirm"
        @recall="doRecall"
        @open-invoice="openRefInvoice"
        @open-credit-memo="openRefCreditMemo"
        @open-so="goSoFromLine"
      />
      <div class="kcg-detail-actions" style="margin-top: 12px; text-align: right">
        <span v-if="nextStatusLabel(detail.statement.status)" style="margin-right: 8px; color: #8b86a5">
          下一步：{{ nextStatusLabel(detail.statement.status) }}
        </span>
      </div>
    </BasicModal>

    <BasicModal
      @register="registerRef"
      :title="refDoc.title || '单据详情'"
      :width="1000"
      :centered="true"
      :footer="null"
      :destroy-on-close="true"
      :mask-closable="false"
    >
      <SalesInvoiceDetail
        v-if="refDoc.kind === 'invoice'"
        :invoice="refDoc.data.invoice"
        :lines="refDoc.data.lines"
        :company="refDoc.data.company"
        :store="refDoc.data.store"
        :show-pay="false"
        @open-so="goSoByInvoice"
        @open-delivery="goDeliveryByInvoice"
      />
      <CreditMemoDetail
        v-else-if="refDoc.kind === 'credit_memo'"
        :cm="refDoc.data.creditMemo"
        :lines="refDoc.data.lines"
        :show-confirm="false"
      />
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-list-page.scss';
@import '../../_shared/kcg-detail.scss';
</style>

<script lang="ts" setup>
import { computed, onActivated, onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { PlusOutlined, ReloadOutlined, SearchOutlined } from '@ant-design/icons-vue';
import dayjs from 'dayjs';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import {
  generateStatement,
  previewStatement,
  getCreditMemoDetail,
  getInvoiceDetail,
  getStatementDetail,
  getStatementList,
  updateStatementStatus,
  deleteStatement,
  batchDeleteStatement,
} from '#/api/kcg/finance';
import { getCompanyList } from '#/api/kcg/storeMgmt';
import KcgListPager from '../../_shared/KcgListPager.vue';
import CustStatementDetail from './CustStatementDetail.vue';
import SalesInvoiceDetail from '../invoice/SalesInvoiceDetail.vue';
import CreditMemoDetail from '../creditMemo/CreditMemoDetail.vue';
import { exportStatementPdf, printStatement } from '../../_shared/kcgPrint';

defineOptions({ name: 'KcgCustStatement' });

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const route = useRoute();
const router = useRouter();
const loading = ref(false);
const generating = ref(false);
const previewLoading = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const companies = ref<Recordable[]>([]);
const detail = reactive<Recordable>({ statement: {}, lines: [], invoiceSoMap: {} });
const genForm = reactive({
  companyId: undefined as string | undefined,
  billPeriod: dayjs().format('YYYY-MM') as string | undefined,
});
const preview = reactive<Recordable>({
  empty: true,
  invoiceCount: 0,
  cmCount: 0,
  paymentCount: 0,
  invoiceAmount: 0,
  cmAmount: 0,
  paymentAmount: 0,
  openingBalance: 0,
  closingBalance: 0,
});
const refDoc = reactive<Recordable>({ title: '', kind: '', data: { lines: [] } });
const [registerDetail, { openModal: openDetail, closeModal: closeDetailModal }] = useModal();
const [registerGen, { openModal: openGenModal, closeModal: closeGen }] = useModal();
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
  { title: '操作', key: 'action', width: 160, fixed: 'right' },
];

function unwrap(res: any) {
  return res?.data ?? res ?? {};
}

/** kingcmaioa-date-picker 用时间戳；业务侧账期用 YYYY-MM 字符串 */
function periodToTs(period?: string | null) {
  if (!period) return undefined;
  const d = dayjs(`${period}-01`);
  return d.isValid() ? d.valueOf() : undefined;
}
function tsToPeriod(ts: number | null | undefined) {
  if (ts == null || ts === undefined) return undefined;
  return dayjs(ts).format('YYYY-MM');
}

const queryBillPeriodTs = computed(() => periodToTs(query.billPeriod));
const genBillPeriodTs = computed(() => periodToTs(genForm.billPeriod));

function onQueryBillPeriodChange(ts: number | null) {
  query.billPeriod = tsToPeriod(ts);
}
function onGenBillPeriodChange(ts: number | null) {
  genForm.billPeriod = tsToPeriod(ts);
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

function printStatementDoc() {
  if (!detail.statement?.statementNo) return;
  printStatement({ statement: detail.statement, lines: detail.lines || [] });
}

function exportStatementDoc() {
  if (!detail.statement?.statementNo) return;
  exportStatementPdf({ statement: detail.statement, lines: detail.lines || [] });
  createMessage.info('已打开打印窗口，选择「另存为 PDF」即可导出');
}

function goSoFromLine(ref: Recordable) {
  if (!ref?.soId && !ref?.soNo) return;
  closeDetailModal();
  router.push({ path: '/kcg/storeMgmt/storeOrder/index', query: ref.soId ? { soId: ref.soId } : { soNo: ref.soNo } });
}

function resetPreview() {
  preview.empty = true;
  preview.invoiceCount = 0;
  preview.cmCount = 0;
  preview.paymentCount = 0;
  preview.invoiceAmount = 0;
  preview.cmAmount = 0;
  preview.paymentAmount = 0;
  preview.openingBalance = 0;
  preview.closingBalance = 0;
}

async function loadPreview() {
  if (!genForm.companyId || !genForm.billPeriod) {
    resetPreview();
    return;
  }
  previewLoading.value = true;
  try {
    const res = await previewStatement({
      companyId: genForm.companyId,
      billPeriod: genForm.billPeriod,
    });
    const data = unwrap(res);
    preview.empty = !!data.empty;
    preview.invoiceCount = Number(data.invoiceCount || 0);
    preview.cmCount = Number(data.cmCount || 0);
    preview.paymentCount = Number(data.paymentCount || 0);
    preview.invoiceAmount = Number(data.invoiceAmount || 0);
    preview.cmAmount = Number(data.cmAmount || 0);
    preview.paymentAmount = Number(data.paymentAmount || 0);
    preview.openingBalance = Number(data.openingBalance || 0);
    preview.closingBalance = Number(data.closingBalance || 0);
  } catch {
    resetPreview();
  } finally {
    previewLoading.value = false;
  }
}

function openGen() {
  genForm.companyId = undefined;
  genForm.billPeriod = dayjs().format('YYYY-MM');
  resetPreview();
  openGenModal(true);
}

watch(
  () => [genForm.companyId, genForm.billPeriod],
  () => {
    loadPreview();
  },
);

async function doGenerate() {
  if (!genForm.companyId || !genForm.billPeriod) {
    createMessage.warning('请选择客户公司与账期');
    return;
  }
  if (preview.empty) {
    createMessage.warning(`该客户在账期 ${genForm.billPeriod} 无可汇总单据`);
    return;
  }
  generating.value = true;
  try {
    const res = await generateStatement({
      companyId: genForm.companyId,
      billPeriod: genForm.billPeriod,
    });
    const data = unwrap(res);
    const lines = data?.lines || [];
    if (!data?.statement?.id) {
      createMessage.error('结算单生成失败');
      return;
    }
    if (!lines.length) {
      createMessage.warning('结算单已生成，但明细为空，请核对账期与源单据');
    } else {
      createMessage.success('结算单已生成');
    }
    closeGen();
    await loadData();
    await showDetail(data.statement);
  } catch (e: any) {
    const msg = e?.response?.data?.msg || e?.message || '结算单生成失败';
    createMessage.error(msg);
  } finally {
    generating.value = false;
  }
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
  router.push({
    path: '/kcg/storeMgmt/delivery/index',
    query: inv.deliveryId ? { deliveryId: inv.deliveryId } : { deliveryNo: inv.deliveryNo },
  });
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
      await deleteStatement(id);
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
      await batchDeleteStatement([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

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
        <a-button type="primary" class="kcg-btn-primary" @click="openGen">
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
        <kingcmaioa-date-picker
          :value="queryBillPeriodTs"
          format="YYYY-MM"
          allow-clear
          class="kcg-filter-item"
          placeholder="账期"
          style="width: 160px"
          @update:value="onQueryBillPeriodChange"
          @change="onQueryBillPeriodChange"
        />
        <a-select
          v-model:value="query.status"
          allow-clear
          class="kcg-filter-item"
          placeholder="对账状态"
          :options="Object.entries(statusMap).map(([value, label]) => ({ value, label }))"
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
      @register="registerGen"
      title="生成结算单"
      :width="520"
      :centered="true"
      show-ok-btn
      ok-text="生成"
      :ok-button-props="{ loading: generating, disabled: preview.empty || previewLoading }"
      @ok="doGenerate"
    >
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
          <kingcmaioa-date-picker
            :value="genBillPeriodTs"
            format="YYYY-MM"
            allow-clear
            style="width: 100%"
            placeholder="选择账期月份"
            @update:value="onGenBillPeriodChange"
            @change="onGenBillPeriodChange"
          />
        </a-form-item>
      </a-form>
      <div v-if="genForm.companyId && genForm.billPeriod" class="kcg-dv-note" style="margin-top: 4px">
        <div v-if="previewLoading">正在预览可汇总单据…</div>
        <template v-else-if="preview.empty">
          该客户在账期 <b>{{ genForm.billPeriod }}</b> 无可汇总单据（发票/贷项/收款均为空），请更换账期或确认源单据。
        </template>
        <template v-else>
          预览：发票 <b>{{ preview.invoiceCount }}</b> 张（USD {{ Number(preview.invoiceAmount || 0).toFixed(2) }}）
          · 贷项 <b>{{ preview.cmCount }}</b>
          · 收款 <b>{{ preview.paymentCount }}</b>
          · 期初 USD {{ Number(preview.openingBalance || 0).toFixed(2) }}
          · 预计期末 USD {{ Number(preview.closingBalance || 0).toFixed(2) }}
        </template>
      </div>
      <div class="kcg-dv-note">
        同一客户同一账期只会生成一张结算单；待发送/待确认可重算，已确认保持快照。
        贷项仅计入<b>已确认</b>的 Credit Memo；期初自动承上期期末。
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
        @print="printStatementDoc"
        @export-pdf="exportStatementDoc"
      />
      <div class="kcg-detail-actions" style="margin-top: 12px; text-align: right">
        <span v-if="nextStatusLabel(detail.statement.status)" style="margin-right: 8px; color: #8b86a5">
          下一步：{{ nextStatusLabel(detail.statement.status) }}
        </span>
      </div>
    </BasicModal>

    <BasicModal
      @register="registerRef"
      :title="refDoc.kind === 'invoice' ? `销售发票 ${refDoc.data.invoice?.invoiceNo || ''}` : refDoc.title || '单据详情'"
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

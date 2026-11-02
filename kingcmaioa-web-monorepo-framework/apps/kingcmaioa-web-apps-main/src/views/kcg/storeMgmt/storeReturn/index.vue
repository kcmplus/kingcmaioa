<script lang="ts" setup>
import { onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { PlusOutlined, SearchOutlined } from '@ant-design/icons-vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import KcgListPager from '../../_shared/KcgListPager.vue';
import { exportReturnPdf, printReturn } from '../../_shared/kcgPrint';
import { getCreditMemoDetail } from '#/api/kcg/finance';
import CreditMemoDetail from '../../finance/creditMemo/CreditMemoDetail.vue';
import { createReturn, getReturnDetail, getReturnList, getSoDetail, getSoList, inspectReturn,  deleteReturn, batchDeleteReturn } from '#/api/kcg/storeSales';

defineOptions({ name: 'KcgStoreReturn' });

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const route = useRoute();
const router = useRouter();
const loading = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const detail = reactive<Recordable>({ rtn: {}, lines: [] as Recordable[] });
const createForm = reactive({
  soId: undefined as string | undefined,
  reason: '',
  soOptions: [] as Recordable[],
  soLines: [] as Recordable[],
});
const [registerDetail, { openModal: openDetail }] = useModal();
const [registerCreate, { openModal: openCreate, closeModal: closeCreate }] = useModal();
const [registerCm, { openModal: openCmModal }] = useModal();
const cmDetail = reactive<Recordable>({ cm: {}, lines: [] });

const query = reactive({
  keyword: '',
  status: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const statusMap: Recordable = {
  pending_inspect: '待验收',
  confirmed: '已确认',
  rejected: '已驳回',
};

const columns = [
  { title: '售后单号', dataIndex: 'rtnNo', key: 'rtnNo', width: 150 },
  { title: '原销售订单', dataIndex: 'soNo', key: 'soNo', width: 150 },
  { title: '门店', dataIndex: 'storeName', key: 'storeName', width: 140 },
  { title: '原因', dataIndex: 'reason', key: 'reason' },
  { title: '申请数量', dataIndex: 'totalQty', key: 'totalQty', width: 90 },
  { title: '验收结果', key: 'status', width: 100 },
  { title: 'Credit Memo', dataIndex: 'creditMemoNo', key: 'creditMemoNo', width: 140 },
  { title: '操作', key: 'action', width: 160, fixed: 'right' },
];

function printReturnDoc() {
  if (!detail.rtn?.rtnNo) return;
  printReturn({ rtn: detail.rtn, lines: detail.lines || [] });
}

function exportReturnDoc() {
  if (!detail.rtn?.rtnNo) return;
  exportReturnPdf({ rtn: detail.rtn, lines: detail.lines || [] });
  createMessage.info('已打开打印窗口，选择「另存为 PDF」即可导出');
}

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
    const res = await getReturnList({ ...query });
    const payload = unwrap(res);
    list.value = payload.list || [];
    total.value = Number(payload.pagination?.total ?? list.value.length) || 0;
  } finally {
    loading.value = false;
  }
}

async function openCreateModal() {
  const res = await getSoList({ status: undefined, currentPage: 1, pageSize: 50 });
  const payload = unwrap(res);
  createForm.soOptions = (payload.list || []).filter((x: Recordable) =>
    ['shipped', 'completed'].includes(x.status),
  );
  createForm.soId = undefined;
  createForm.reason = '';
  createForm.soLines = [];
  openCreate(true);
}

async function onSoChange(soId: string) {
  if (!soId) return;
  const res = await getSoDetail(soId);
  const data = unwrap(res);
  createForm.soLines = (data.lines || []).map((l: Recordable) => ({
    soLineId: l.id,
    skuCode: l.skuCode,
    productName: l.productName,
    shippedQty: l.shippedQty,
    returnedQty: l.returnedQty || 0,
    unitPrice: l.unitPrice,
    returnQty: 0,
  }));
}

async function submitCreate() {
  const items = createForm.soLines
    .filter((l) => Number(l.returnQty) > 0)
    .map((l) => ({ soLineId: l.soLineId, returnQty: l.returnQty }));
  if (!createForm.soId || !items.length) {
    createMessage.warning('请选择订单并填写退货数量');
    return;
  }
  await createReturn({ soId: createForm.soId, reason: createForm.reason, items });
  createMessage.success('退货单已创建');
  closeCreate();
  await loadData();
}

async function showDetail(row: Recordable) {
  const res = await getReturnDetail(row.id);
  const data = unwrap(res);
  detail.rtn = data.rtn || {};
  detail.lines = (data.lines || []).map((l: Recordable) => ({
    ...l,
    disposition: l.disposition === 'pending' ? 'sellable' : l.disposition || 'sellable',
  }));
  openDetail(true);
}

async function doInspect() {
  const res = await inspectReturn(detail.rtn.id, {
    action: 'pass',
    lines: detail.lines.map((l: Recordable) => ({ id: l.id, disposition: l.disposition })),
  });
  const data = unwrap(res);
  createMessage.success(`验收完成，Credit Memo ${data?.creditMemo?.cmNo || detail.rtn.creditMemoNo || ''}`);
  await showDetail(detail.rtn);
  await loadData();
}

async function openCmDetail(record: Recordable) {
  const cmId = record?.creditMemoId || detail.rtn?.creditMemoId;
  if (!cmId) return;
  const res = await getCreditMemoDetail(cmId);
  const data = unwrap(res);
  cmDetail.cm = data.creditMemo || {};
  cmDetail.lines = data.lines || [];
  openCmModal(true);
}

function goSo(record: Recordable) {
  const soId = record?.soId || detail.rtn?.soId;
  const soNo = record?.soNo || detail.rtn?.soNo;
  if (!soId && !soNo) return;
  router.push({ path: '/kcg/storeMgmt/storeOrder/index', query: soId ? { soId } : { soNo } });
}

function goDelivery(record: Recordable) {
  const id = record?.deliveryId || detail.rtn?.deliveryId;
  const no = record?.deliveryNo || detail.rtn?.deliveryNo;
  if (!id && !no) return;
  router.push({
    path: '/kcg/storeMgmt/delivery/index',
    query: id ? { deliveryId: id } : { deliveryNo: no },
  });
}

function goInvoice(record: Recordable) {
  const id = record?.invoiceId || detail.rtn?.invoiceId;
  if (!id) return;
  router.push({ path: '/kcg/finance/invoice/index', query: { id } });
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
      const hit = (list.value || []).find((x: Recordable) => String(x.rtnNo || '') === no) || list.value?.[0];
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
      await deleteReturn(id);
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
      await batchDeleteReturn([...selectedRowKeys.value]);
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
</script>

<template>
  <div class="kcg-list-page is-fixed">
    <div class="kcg-head">
      <div>
        <div class="kcg-title">门店售后</div>
        <div class="kcg-subtitle">已发货订单可发起售后；仓库验收后回库或记损耗，并自动生成 Credit Memo</div>
      </div>
      <div class="kcg-head-actions">
        <a-button type="primary" class="kcg-btn-primary" @click="openCreateModal">
          <PlusOutlined /> 发起售后
        </a-button>
      </div>
    </div>

    <div class="kcg-filter">
      <div class="kcg-filter-row">
        <a-input
          v-model:value="query.keyword"
          allow-clear
          class="kcg-filter-keyword"
          placeholder="退货单 / 原订单"
          @press-enter="onSearch"
        >
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-select
          v-model:value="query.status"
          allow-clear
          class="kcg-filter-item"
          placeholder="退货状态"
          :options="[
            { value: 'pending_inspect', label: '待验收' },
            { value: 'confirmed', label: '已确认' },
            { value: 'rejected', label: '已驳回' },
          ]"
        />
        <div class="kcg-filter-actions">
          <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" class="kcg-btn-primary" @click="onSearch"><SearchOutlined /> 查询</a-button>
          <a-button @click="onReset">重置</a-button>
        </div>
      </div>
    </div>

    <div class="kcg-table-card">
      <div class="kcg-table-scroll">
      <a-table :columns="columns" :data-source="list" :loading="loading" row-key="id" :pagination="false" size="middle" :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'rtnNo'">
            <a class="kcg-link" @click.prevent="showDetail(record)">{{ record.rtnNo || '—' }}</a>
          </template>
          <template v-else-if="column.key === 'soNo'">
            <a v-if="record.soNo" class="kcg-link" @click.prevent="goSo(record)">{{ record.soNo }}</a>
            <span v-else>—</span>
          </template>
          <template v-else-if="column.key === 'status'">
            <span class="kcg-status" :class="`st-${record.status || 'draft'}`">
              {{ statusMap[record.status] || record.status }}
            </span>
          </template>
          <template v-else-if="column.key === 'creditMemoNo'">
            <a v-if="record.creditMemoNo" class="kcg-link" @click.prevent="openCmDetail(record)">
              {{ record.creditMemoNo }}
            </a>
            <span v-else>—</span>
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

    <BasicModal @register="registerCreate" title="发起售后" :width="800" :centered="true" show-ok-btn ok-text="提交" @ok="submitCreate">
      <a-form layout="vertical">
        <a-form-item label="原销售订单" required>
          <a-select
            v-model:value="createForm.soId"
            placeholder="选择已发货订单"
            :options="createForm.soOptions.map((s) => ({ value: s.id, label: `${s.soNo} · ${s.storeName}` }))"
            @change="onSoChange"
          />
        </a-form-item>
        <a-form-item label="退货原因">
          <a-input v-model:value="createForm.reason" placeholder="如：包装破损 / 过期" />
        </a-form-item>
      </a-form>
      <a-table
        size="small"
        row-key="soLineId"
        :pagination="false"
        :data-source="createForm.soLines"
        :columns="[
          { title: 'SKU', dataIndex: 'skuCode' },
          { title: '商品', dataIndex: 'productName' },
          { title: '已发', dataIndex: 'shippedQty', width: 70 },
          { title: '已退', dataIndex: 'returnedQty', width: 70 },
          { title: '本次退货', key: 'returnQty', width: 110 },
        ]"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'returnQty'">
            <a-input-number
              v-model:value="record.returnQty"
              :min="0"
              :max="Math.max(0, Number(record.shippedQty || 0) - Number(record.returnedQty || 0))"
              size="small"
            />
          </template>
        </template>
      </a-table>
    </BasicModal>

    <BasicModal @register="registerDetail" title="售后单详情" :width="900" :centered="true" :footer="null" :destroy-on-close="true">
      <div class="kcg-detail-meta">
        <span>售后单：{{ detail.rtn.rtnNo || '—' }}</span>
        <span>原订单：{{ detail.rtn.soNo || '—' }}</span>
        <span class="kcg-status" :class="`st-${detail.rtn.status || 'draft'}`">
          {{ statusMap[detail.rtn.status] || detail.rtn.status }}
        </span>
        <a-button size="small" style="margin-left: auto" @click="printReturnDoc">打印退货单</a-button>
        <a-button size="small" @click="exportReturnDoc">导出 PDF</a-button>
      </div>
      <a-descriptions bordered size="small" :column="2">
        <a-descriptions-item label="退货单号">{{ detail.rtn.rtnNo }}</a-descriptions-item>
        <a-descriptions-item label="状态">
          <span class="kcg-status" :class="`st-${detail.rtn.status || 'draft'}`">
            {{ statusMap[detail.rtn.status] || detail.rtn.status }}
          </span>
        </a-descriptions-item>
        <a-descriptions-item label="原订单">
          <a v-if="detail.rtn.soNo" class="kcg-link" @click.prevent="goSo(detail.rtn)">{{ detail.rtn.soNo }}</a>
          <span v-else>—</span>
        </a-descriptions-item>
        <a-descriptions-item label="送货单">
          <a v-if="detail.rtn.deliveryNo" class="kcg-link" @click.prevent="goDelivery(detail.rtn)">{{ detail.rtn.deliveryNo }}</a>
          <span v-else>—</span>
        </a-descriptions-item>
        <a-descriptions-item label="发票号">
          <a v-if="detail.rtn.invoiceNo" class="kcg-link" @click.prevent="goInvoice(detail.rtn)">{{ detail.rtn.invoiceNo }}</a>
          <span v-else>—</span>
        </a-descriptions-item>
        <a-descriptions-item label="客户/门店" :span="2">{{ detail.rtn.companyName }} / {{ detail.rtn.storeName }}</a-descriptions-item>
        <a-descriptions-item label="原因">{{ detail.rtn.reason || '—' }}</a-descriptions-item>
        <a-descriptions-item label="Credit Memo">{{ detail.rtn.creditMemoNo || '验收后生成' }}</a-descriptions-item>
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
          { title: '退货数量', dataIndex: 'returnQty' },
          { title: '金额', dataIndex: 'amount' },
          { title: '处置', key: 'disposition', width: 140 },
        ]"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'disposition'">
            <a-select
              v-model:value="record.disposition"
              size="small"
              style="width: 120px"
              :disabled="detail.rtn.status !== 'pending_inspect'"
              :options="[
                { value: 'sellable', label: '可售回库' },
                { value: 'damaged', label: '不可售·损耗' },
              ]"
            />
          </template>
        </template>
      </a-table>
      <div class="kcg-detail-actions">
        <a-button v-if="detail.rtn.status === 'pending_inspect'" type="primary" class="kcg-btn-primary" @click="doInspect">
          提交仓库验收
        </a-button>
      </div>
    </BasicModal>

    <BasicModal
      @register="registerCm"
      title="Credit Memo 详情"
      :width="1000"
      :centered="true"
      :footer="null"
      :destroy-on-close="true"
      :mask-closable="false"
    >
      <CreditMemoDetail :cm="cmDetail.cm" :lines="cmDetail.lines" :show-confirm="false" />
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-list-page.scss';
@import '../../_shared/kcg-detail.scss';
</style>

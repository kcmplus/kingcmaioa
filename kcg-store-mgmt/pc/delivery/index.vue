<script lang="ts" setup>
import { computed, onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';

import { SearchOutlined } from '@ant-design/icons-vue';

import { getDeliveryDetail, getDeliveryList, signDelivery, deleteDelivery, batchDeleteDelivery } from '#/api/kcg/storeSales';

import KcgListPager from '../../_shared/KcgListPager.vue';
import { exportDeliveryPdf, printDelivery } from '../../_shared/kcgPrint';

defineOptions({ name: 'KcgStoreDelivery' });

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const route = useRoute();
const router = useRouter();
const loading = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const detail = reactive<Recordable>({ delivery: {}, lines: [] });
const signerName = ref('');
const [registerDetail, { openModal }] = useModal();

const query = reactive({
  keyword: '',
  status: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const statusMap: Recordable = { draft: '待出库', pending_sign: '待签收', signed: '已签收', cancelled: '已作废' };

/** 送货件数合计 */
const deliveryQty = computed(() => (detail.lines || []).reduce((s, l: Recordable) => s + Number(l.shipQty || 0), 0));

const columns = [
  { title: '送货单号', dataIndex: 'deliveryNo', key: 'deliveryNo', width: 150 },
  { title: '来源出库单', dataIndex: 'outNo', key: 'outNo', width: 150 },
  { title: '门店订单', dataIndex: 'soNo', key: 'soNo', width: 150 },
  { title: '客户/门店', key: 'cust', width: 180 },
  { title: '箱数', dataIndex: 'boxCount', key: 'boxCount', width: 70 },
  { title: '件数', dataIndex: 'totalQty', key: 'totalQty', width: 80 },
  { title: '签收状态', key: 'status', width: 100 },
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
    const res = await getDeliveryList({ ...query });
    const payload = unwrap(res);
    list.value = payload.list || [];
    total.value = Number(payload.pagination?.total ?? list.value.length) || 0;
  } finally {
    loading.value = false;
  }
}

async function showDetail(row: Recordable) {
  const res = await getDeliveryDetail(row.id);
  const data = unwrap(res);
  detail.delivery = data.delivery || {};
  detail.lines = data.lines || [];
  signerName.value = detail.delivery.signerName || '';
  openModal(true);
}

function printDeliveryDoc() {
  if (!detail.delivery?.deliveryNo) return;
  printDelivery({
    delivery: detail.delivery,
    lines: detail.lines || [],
    store: { address: detail.delivery.shipAddress },
  });
}

function exportDeliveryDoc() {
  if (!detail.delivery?.deliveryNo) return;
  exportDeliveryPdf({
    delivery: detail.delivery,
    lines: detail.lines || [],
    store: { address: detail.delivery.shipAddress },
  });
  createMessage.info('已打开打印窗口，选择「另存为 PDF」即可导出');
}

async function printRow(record: Recordable) {
  const res = await getDeliveryDetail(record.id);
  const data = unwrap(res);
  if (!data?.delivery) return;
  printDelivery({
    delivery: data.delivery,
    lines: data.lines || [],
    store: { address: data.delivery.shipAddress },
  });
}

async function doSign() {
  if (!signerName.value) {
    createMessage.warning('请填写签收人');
    return;
  }
  await signDelivery(detail.delivery.id, { signerName: signerName.value });
  createMessage.success('已签收');
  await showDetail(detail.delivery);
  await loadData();
}

function goSo(record: Recordable) {
  const soId = record?.soId || detail.delivery?.soId;
  const soNo = record?.soNo || detail.delivery?.soNo;
  if (!soId && !soNo) return;
  router.push({ path: '/kcg/storeMgmt/storeOrder/index', query: soId ? { soId } : { soNo } });
}

function isSelfRoute() {
  return String(route.path || '').includes('/storeMgmt/delivery');
}

function goOut(record: Recordable) {
  const id = record?.outId || detail.delivery?.outId;
  const no = record?.outNo || detail.delivery?.outNo;
  if (!id && !no) return;
  // 使用专用 query，避免与送货页共用 id 时 keep-alive 误拉送货详情
  router.push({
    path: '/kcg/storeMgmt/salesOut/index',
    query: id ? { outId: id } : { outNo: no },
  });
}

function goInvoice(record: Recordable) {
  const id = record?.invoiceId || detail.delivery?.invoiceId;
  if (!id) return;
  router.push({ path: '/kcg/finance/invoice/index', query: { id } });
}

async function openFromQuery() {
  // keep-alive 下其它页改 query 也会触发 watch，必须先确认仍在送货页
  if (!isSelfRoute()) return;
  const id = String(route.query.deliveryId || route.query.id || '').trim();
  const no = String(route.query.deliveryNo || route.query.no || '').trim();
  if (!id && !no) return;
  try {
    if (id) {
      await showDetail({ id });
    } else {
      query.keyword = no;
      query.currentPage = 1;
      await loadData();
      const hit = (list.value || []).find((x: Recordable) => String(x.deliveryNo || '') === no) || list.value?.[0];
      if (hit?.id) await showDetail(hit);
    }
  } finally {
    if (isSelfRoute()) router.replace({ path: route.path, query: {} });
  }
}

watch(
  () => [route.path, route.query.deliveryId, route.query.deliveryNo, route.query.id, route.query.no],
  () => {
    if (!isSelfRoute()) return;
    if (route.query.deliveryId || route.query.deliveryNo || route.query.id || route.query.no) openFromQuery();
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
      await deleteDelivery(id);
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
      await batchDeleteDelivery([...selectedRowKeys.value]);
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
        <div class="kcg-title">送货单</div>
        <div class="kcg-subtitle">审核通过即生成，确认出库后按实发数量更新；用于门店核货签收与后续开票</div>
      </div>
    </div>

    <div class="kcg-filter">
      <div class="kcg-filter-row">
        <a-input v-model:value="query.keyword" allow-clear class="kcg-filter-keyword" placeholder="送货单号 / 订单号" @press-enter="onSearch">
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-select
          v-model:value="query.status"
          allow-clear
          class="kcg-filter-item"
          placeholder="签收状态"
          :options="[
            { value: 'draft', label: '待出库' },
            { value: 'pending_sign', label: '待签收' },
            { value: 'signed', label: '已签收' },
            { value: 'cancelled', label: '已作废' },
          ]" />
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
            <template v-if="column.key === 'deliveryNo'">
              <a class="kcg-link" @click.prevent="showDetail(record)">{{ record.deliveryNo || '—' }}</a>
            </template>
            <template v-else-if="column.key === 'outNo'">
              <a v-if="record.outNo" class="kcg-link" @click.prevent="goOut(record)">{{ record.outNo }}</a>
              <span v-else>—</span>
            </template>
            <template v-else-if="column.key === 'soNo'">
              <a v-if="record.soNo" class="kcg-link" @click.prevent="goSo(record)">{{ record.soNo }}</a>
              <span v-else>—</span>
            </template>
            <template v-else-if="column.key === 'cust'">{{ record.companyName }} / {{ record.storeName }}</template>
            <template v-else-if="column.key === 'status'">
              <span class="kcg-status" :class="`st-${record.status === 'signed' ? 'signed' : record.status || 'draft'}`">
                {{ statusMap[record.status] || record.status }}
              </span>
            </template>
            <template v-else-if="column.key === 'action'">
              <div class="kcg-ops">
                <a @click.prevent="showDetail(record)">{{ record.status === 'pending_sign' ? '签收' : '详情' }}</a>
                <a @click.prevent="printRow(record)">打印</a>
              <a v-if="btn('btn_remove')" class="kcg-danger" style="color:#dc2626;margin-left:8px" @click.prevent="onDelete(record)">删除</a>
            </div>
            </template>
          </template>
        </a-table>
      </div>
      <KcgListPager v-model:current="query.currentPage" v-model:page-size="query.pageSize" :total="total" @change="loadData" />
    </div>

    <BasicModal @register="registerDetail" title="送货单详情" :width="980" :centered="true" :footer="null" :destroy-on-close="true" :mask-closable="false">
      <div class="kcg-dv">
        <div class="kcg-dv-head">
          <div style="min-width: 0">
            <div class="kcg-dv-no">{{ detail.delivery.deliveryNo || '—' }}</div>
            <div class="kcg-dv-sub">
              <span
                >销售订单：<a v-if="detail.delivery.soNo" class="kcg-link" @click.prevent="goSo(detail.delivery)">{{ detail.delivery.soNo }}</a><b v-else>—</b></span
              >
              <span
                >来源出库单：<a v-if="detail.delivery.outNo" class="kcg-link" @click.prevent="goOut(detail.delivery)">{{ detail.delivery.outNo }}</a><b v-else>—</b></span
              >
              <span
                >来源仓：<b>{{ detail.delivery.warehouseName || '—' }}</b></span
              >
              <span v-if="detail.delivery.invoiceNo"
                >发票：<a class="kcg-link" @click.prevent="goInvoice(detail.delivery)">{{ detail.delivery.invoiceNo }}</a></span
              >
            </div>
          </div>
          <div style="display: flex; align-items: center; gap: 8px">
            <a-button size="small" @click="printDeliveryDoc">打印送货单</a-button>
            <a-button size="small" @click="exportDeliveryDoc">导出 PDF</a-button>
            <span class="kcg-status" :class="`st-${detail.delivery.status === 'signed' ? 'signed' : detail.delivery.status || 'draft'}`">
              {{ statusMap[detail.delivery.status] || detail.delivery.status || '—' }}
            </span>
          </div>
        </div>

        <div class="kcg-dv-stats">
          <div class="kcg-dv-stat">
            <div class="l">送货件数</div>
            <div class="n">{{ deliveryQty }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">明细行数</div>
            <div class="n">{{ (detail.lines || []).length }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">签收状态</div>
            <div class="n" style="font-size: 15px">
              {{ detail.delivery.status === 'signed' ? detail.delivery.signerName || '已签收' : '待签收' }}
            </div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">单据模板</div>
            <div class="n" style="font-size: 15px">{{ detail.delivery.templateCode || 'KCG-04' }}</div>
          </div>
        </div>

        <div class="kcg-dv-section">
          <div class="kcg-dv-title">送货信息</div>
          <div class="kcg-dv-grid cols-2">
            <div class="kcg-dv-cell">
              <div class="k">送货单号</div>
              <div class="v mono">{{ detail.delivery.deliveryNo || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">销售订单</div>
              <div class="v mono">
                <a v-if="detail.delivery.soNo" class="kcg-link" @click.prevent="goSo(detail.delivery)">{{ detail.delivery.soNo }}</a>
                <span v-else>—</span>
              </div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">门店</div>
              <div class="v">{{ detail.delivery.storeName || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">来源仓</div>
              <div class="v">{{ detail.delivery.warehouseName || '—' }}</div>
            </div>
            <div class="kcg-dv-cell span2">
              <div class="k">Ship To</div>
              <div class="v">{{ detail.delivery.shipAddress || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">发票号</div>
              <div class="v mono">
                <a v-if="detail.delivery.invoiceNo" class="kcg-link" @click.prevent="goInvoice(detail.delivery)">{{ detail.delivery.invoiceNo }}</a>
                <span v-else>—</span>
              </div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">签收人</div>
              <div class="v">{{ detail.delivery.signerName || '—' }}</div>
            </div>
          </div>
        </div>

        <div class="kcg-dv-section">
          <div class="kcg-dv-title">
            送货明细
            <span class="hint">共 {{ (detail.lines || []).length }} 行，实发数量继承自销售出库单</span>
          </div>
          <a-table
            class="kcg-dv-table"
            size="small"
            row-key="id"
            :pagination="false"
            :data-source="detail.lines"
            :scroll="{ x: 560 }"
            :columns="[
              { title: 'SKU', dataIndex: 'skuCode', width: 150 },
              { title: '商品', dataIndex: 'productName' },
              { title: '批次', dataIndex: 'batchNo', width: 130 },
              { title: '实发', dataIndex: 'shipQty', width: 90, align: 'right' },
              { title: '到期日', dataIndex: 'expiryDate', width: 110 },
            ]">
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'skuCode'">
                <span class="mono">{{ record.skuCode || '—' }}</span>
              </template>
              <template v-else-if="column.key === 'shipQty'">
                <b>{{ record.shipQty ?? 0 }}</b>
              </template>
            </template>
          </a-table>

          <div class="kcg-dv-actions">
            <template v-if="detail.delivery.status === 'pending_sign'">
              <span class="lead">
                签收人
                <a-input v-model:value="signerName" placeholder="请输入签收人姓名" style="width: 200px" />
              </span>
              <a-button type="primary" class="kcg-btn-primary" @click="doSign">确认签收</a-button>
            </template>
            <span v-else class="lead">
              {{ detail.delivery.status === 'draft' ? '仓库尚未确认出库，确认后即可签收。' : '该送货单已签收，无需重复操作。' }}
            </span>
          </div>
        </div>

        <div v-if="detail.delivery.status === 'signed'" class="kcg-dv-note">
          已由 <b>{{ detail.delivery.signerName || '—' }}</b> 签收。签收后本单据不可再修改，如需调整请在销售订单侧发起。
        </div>
      </div>
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-list-page.scss';
@import '../../_shared/kcg-detail.scss';
</style>

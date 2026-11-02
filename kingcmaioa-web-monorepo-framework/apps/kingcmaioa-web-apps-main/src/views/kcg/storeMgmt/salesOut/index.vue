<script lang="ts" setup>
import { computed, onMounted, reactive, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { SearchOutlined } from '@ant-design/icons-vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import { confirmOut, getOutDetail, getOutList, deleteOut, batchDeleteOut } from '#/api/kcg/storeSales';
import KcgListPager from '../../_shared/KcgListPager.vue';
import { printPickList } from '../../_shared/kcgPrint';

defineOptions({ name: 'KcgStoreSalesOut' });

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const route = useRoute();
const router = useRouter();
const loading = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const detail = reactive<Recordable>({ out: {}, lines: [] as Recordable[] });
const boxCount = ref<number>(0);
const [registerDetail, { openModal }] = useModal();

const query = reactive({
  keyword: '',
  status: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const statusMap: Recordable = { pending_pick: '待拣货', shipped: '已出库', cancelled: '已作废' };

/** 实发件数合计：出库确认前随明细编辑实时变化 */
const shippedQty = computed(() =>
  (detail.lines || []).reduce((s, l: Recordable) => s + Number(l.shipQty || 0), 0),
);

const columns = [
  { title: '出库单号', dataIndex: 'outNo', key: 'outNo', width: 150 },
  { title: '来源门店订单', dataIndex: 'soNo', key: 'soNo', width: 150 },
  { title: '客户/门店', key: 'cust', width: 180 },
  { title: '出库仓', dataIndex: 'warehouseName', key: 'warehouseName', width: 140 },
  { title: '件数', dataIndex: 'totalQty', key: 'totalQty', width: 80 },
  { title: '状态', key: 'status', width: 100 },
  { title: '送货单', dataIndex: 'deliveryNo', key: 'deliveryNo', width: 140 },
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
    const res = await getOutList({ ...query });
    const payload = unwrap(res);
    list.value = payload.list || [];
    total.value = Number(payload.pagination?.total ?? list.value.length) || 0;
  } finally {
    loading.value = false;
  }
}

async function showDetail(row: Recordable) {
  const res = await getOutDetail(row.id);
  const data = unwrap(res);
  detail.out = data.out || {};
  detail.lines = (data.lines || []).map((l: Recordable) => ({
    ...l,
    shipQty: l.shipQty ?? l.orderQty,
    pickQty: l.pickQty ?? l.orderQty,
  }));
  boxCount.value = Number(detail.out.boxCount || 0);
  openModal(true);
}

function printPick() {
  if (!detail.out?.outNo) return;
  printPickList({
    out: { ...detail.out, totalQty: shippedQty.value },
    lines: detail.lines,
    store: { address: detail.out.shipAddress },
  });
}

async function printRow(record: Recordable) {
  const res = await getOutDetail(record.id);
  const data = unwrap(res);
  if (!data?.out) return;
  printPickList({
    out: data.out,
    lines: data.lines || [],
    store: { address: data.out.shipAddress },
  });
}

async function doConfirm() {
  const res = await confirmOut(detail.out.id, {
    boxCount: boxCount.value || undefined,
    lines: detail.lines.map((l: Recordable) => ({
      id: l.id,
      shipQty: l.shipQty,
      pickQty: l.pickQty,
      batchNo: l.batchNo,
      expiryDate: l.expiryDate,
    })),
  });
  const data = unwrap(res);
  createMessage.success(`已出库，送货单 ${data?.delivery?.deliveryNo || ''}，发票 ${data?.invoice?.invoiceNo || ''}`);
  await showDetail(detail.out);
  await loadData();
}

function goSo(record: Recordable) {
  const soId = record?.soId;
  const soNo = record?.soNo;
  if (!soId && !soNo) return;
  router.push({ path: '/kcg/storeMgmt/storeOrder/index', query: soId ? { soId } : { soNo } });
}

function isSelfRoute() {
  return String(route.path || '').includes('/storeMgmt/salesOut');
}

function goDelivery(record: Recordable) {
  const id = record?.deliveryId || detail.out?.deliveryId;
  const no = record?.deliveryNo || detail.out?.deliveryNo;
  if (!id && !no) return;
  // 使用专用 query，避免与出库页共用 id 时 keep-alive 误拉出库详情
  router.push({
    path: '/kcg/storeMgmt/delivery/index',
    query: id ? { deliveryId: id } : { deliveryNo: no },
  });
}

async function openFromQuery() {
  // keep-alive 下其它页改 query 也会触发 watch，必须先确认仍在出库页
  if (!isSelfRoute()) return;
  const id = String(route.query.outId || route.query.id || '').trim();
  const no = String(route.query.outNo || route.query.no || '').trim();
  if (!id && !no) return;
  try {
    if (id) {
      await showDetail({ id });
    } else if (no) {
      query.keyword = no;
      query.currentPage = 1;
      await loadData();
      const hit = (list.value || []).find((x: Recordable) => String(x.outNo || '') === no) || list.value?.[0];
      if (hit?.id) await showDetail(hit);
    }
  } finally {
    if (isSelfRoute()) router.replace({ path: route.path, query: {} });
  }
}

watch(
  () => [route.path, route.query.outId, route.query.outNo, route.query.id, route.query.no],
  () => {
    if (!isSelfRoute()) return;
    if (route.query.outId || route.query.outNo || route.query.id || route.query.no) openFromQuery();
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
      await deleteOut(id);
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
      await batchDeleteOut([...selectedRowKeys.value]);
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
        <div class="kcg-title">仓库拣货单</div>
        <div class="kcg-subtitle">门店订单审核通过后自动生成；仓库按单拣货，确认出库后更新送货单并按实发开票</div>
      </div>
    </div>

    <div class="kcg-filter">
      <div class="kcg-filter-row">
        <a-input
          v-model:value="query.keyword"
          allow-clear
          class="kcg-filter-keyword"
          placeholder="出库单 / 门店订单"
          @press-enter="onSearch"
        >
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-select
          v-model:value="query.status"
          allow-clear
          class="kcg-filter-item"
          placeholder="出库状态"
          :options="[
            { value: 'pending_pick', label: '待拣货' },
            { value: 'shipped', label: '已出库' },
            { value: 'cancelled', label: '已作废' },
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
          <template v-if="column.key === 'outNo'">
            <a class="kcg-link" @click.prevent="showDetail(record)">{{ record.outNo || '—' }}</a>
          </template>
          <template v-else-if="column.key === 'soNo'">
            <a v-if="record.soNo" class="kcg-link" @click.prevent="goSo(record)">{{ record.soNo }}</a>
            <span v-else>—</span>
          </template>
          <template v-else-if="column.key === 'deliveryNo'">
            <a v-if="record.deliveryNo" class="kcg-link" @click.prevent="goDelivery(record)">{{ record.deliveryNo }}</a>
            <span v-else>—</span>
          </template>
          <template v-else-if="column.key === 'cust'">{{ record.companyName }} / {{ record.storeName }}</template>
          <template v-else-if="column.key === 'status'">
            <span class="kcg-status" :class="`st-${record.status || 'draft'}`">
              {{ statusMap[record.status] || record.status }}
            </span>
          </template>
          <template v-else-if="column.key === 'action'">
            <div class="kcg-ops">
              <a @click.prevent="showDetail(record)">详情</a>
              <a @click.prevent="printRow(record)">打印</a>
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

<BasicModal @register="registerDetail" title="销售出库详情" :width="1000" :centered="true" :footer="null" :destroy-on-close="true" :mask-closable="false">
      <div class="kcg-dv">
        <div class="kcg-dv-head">
          <div style="min-width: 0">
            <div class="kcg-dv-no">{{ detail.out.outNo || '—' }}</div>
            <div class="kcg-dv-sub">
              <span>来源订单：<a v-if="detail.out.soNo" class="kcg-link" @click.prevent="goSo(detail.out)">{{ detail.out.soNo }}</a><b v-else>—</b></span>
              <span>出库仓：<b>{{ detail.out.warehouseName || detail.out.warehouseCode || '—' }}</b></span>
              <span v-if="detail.out.deliveryNo">送货单：<a class="kcg-link" @click.prevent="goDelivery(detail.out)">{{ detail.out.deliveryNo }}</a></span>
            </div>
          </div>
          <div style="display: flex; align-items: center; gap: 8px">
            <a-button size="small" @click="printPick">打印拣货单（一式两份）</a-button>
            <span class="kcg-status" :class="`st-${detail.out.status || 'draft'}`">
              {{ statusMap[detail.out.status] || detail.out.status || '—' }}
            </span>
          </div>
        </div>

        <div class="kcg-dv-stats">
          <div class="kcg-dv-stat">
            <div class="l">订购件数</div>
            <div class="n">{{ detail.out.totalQty ?? 0 }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">实发件数</div>
            <div class="n">{{ shippedQty }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">明细行数</div>
            <div class="n">{{ (detail.lines || []).length }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">包装箱数</div>
            <div class="n">{{ boxCount ?? 0 }}</div>
          </div>
        </div>

        <div class="kcg-dv-section">
          <div class="kcg-dv-title">出库信息</div>
          <div class="kcg-dv-grid cols-2">
            <div class="kcg-dv-cell">
              <div class="k">出库单号</div>
              <div class="v mono">{{ detail.out.outNo || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">来源门店订单</div>
              <div class="v mono">
                <a v-if="detail.out.soNo" class="kcg-link" @click.prevent="goSo(detail.out)">{{ detail.out.soNo }}</a>
                <span v-else>—</span>
              </div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">出库仓</div>
              <div class="v">{{ detail.out.warehouseName || detail.out.warehouseCode || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">状态</div>
              <div class="v">
                <span class="kcg-dv-chip" :class="detail.out.status === 'shipped' ? 'green' : 'orange'">
                  {{ statusMap[detail.out.status] || detail.out.status || '—' }}
                </span>
              </div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">门店</div>
              <div class="v">{{ detail.out.storeName || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">Ship To</div>
              <div class="v">{{ detail.out.shipAddress || '—' }}</div>
            </div>
          </div>
        </div>

        <div class="kcg-dv-section">
          <div class="kcg-dv-title">
            出库明细
            <span class="hint">{{ detail.out.status === 'pending_pick' ? '待拣货，可直接修改实发数量与批次' : '已出库，以下为最终发货明细' }}</span>
          </div>
          <a-table
            class="kcg-dv-table"
            size="small"
            row-key="id"
            :pagination="false"
            :data-source="detail.lines"
            :scroll="{ x: 640 }"
            :columns="[
              { title: 'SKU', dataIndex: 'skuCode', width: 140 },
              { title: '商品', dataIndex: 'productName' },
              { title: '订购', dataIndex: 'orderQty', width: 80, align: 'right' },
              { title: '实发', key: 'shipQty', width: 110 },
              { title: '批次', key: 'batchNo', width: 130 },
              { title: '到期日', key: 'expiryDate', width: 130 },
            ]"
          >
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'skuCode'">
                <span class="mono">{{ record.skuCode || '—' }}</span>
              </template>
              <template v-else-if="column.key === 'orderQty'">
                <b>{{ record.orderQty ?? 0 }}</b>
              </template>
              <template v-else-if="column.key === 'shipQty'">
                <a-input-number v-model:value="record.shipQty" :min="0" :max="Number(record.orderQty)" size="small" style="width: 100%" :disabled="detail.out.status !== 'pending_pick'" />
              </template>
              <template v-else-if="column.key === 'batchNo'">
                <a-input v-model:value="record.batchNo" size="small" :disabled="detail.out.status !== 'pending_pick'" />
              </template>
              <template v-else-if="column.key === 'expiryDate'">
                <a-input v-model:value="record.expiryDate" size="small" placeholder="YYYY-MM" :disabled="detail.out.status !== 'pending_pick'" />
              </template>
            </template>
          </a-table>

          <div class="kcg-dv-actions">
            <span class="lead">
              包装箱数
              <a-input-number v-model:value="boxCount" :min="0" style="width: 120px" :disabled="detail.out.status !== 'pending_pick'" />
            </span>
            <a-button v-if="detail.out.status === 'pending_pick'" type="primary" class="kcg-btn-primary" @click="doConfirm">
              确认出库（更新送货单并开票）
            </a-button>
            <a-button v-else disabled>已出库，无需操作</a-button>
          </div>
        </div>

        <div class="kcg-dv-note">
          出库时扣减锁定库存；送货单继承实发明细；发票按实发数量自动生成。
        </div>
      </div>
    </BasicModal>

  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-list-page.scss';
@import '../../_shared/kcg-detail.scss';
</style>

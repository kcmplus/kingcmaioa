<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import dayjs, { type Dayjs } from 'dayjs';
import { ReloadOutlined, SearchOutlined } from '@ant-design/icons-vue';
import { useMessage } from '@kingcmaioa/hooks';
import { getSalesFlow } from '#/api/kcg/portal';
import { getMyStores, getSalesStaff } from '#/api/kcg/storeSales';
import KcgListPager from '../../_shared/KcgListPager.vue';
import { normalizeSalesFlowResponse } from './helper/normalize';

defineOptions({ name: 'KcgSalesFlowDashboard' });

const router = useRouter();
const { createMessage } = useMessage();
const loading = ref(false);
const list = ref<Recordable[]>([]);
const staffOptions = ref<{ label: string; value: string }[]>([]);
const storeOptions = ref<{ label: string; value: string }[]>([]);
const data = ref(normalizeSalesFlowResponse({}));

const query = reactive({
  keyword: '',
  salesId: undefined as string | undefined,
  storeId: undefined as string | undefined,
  invoiceStatus: '',
  paymentStatus: '',
  currentPage: 1,
  pageSize: 20,
  start: dayjs().subtract(29, 'day').startOf('day').valueOf(),
  end: dayjs().endOf('day').valueOf(),
});

const dateRange = computed<Dayjs[]>({
  get() {
    return [dayjs(query.start), dayjs(query.end)];
  },
  set(value) {
    if (!value || value.length < 2) return;
    query.start = value[0].startOf('day').valueOf();
    query.end = value[1].endOf('day').valueOf();
  },
});

const invoiceStatusOptions = [
  { label: '全部开票状态', value: '' },
  { label: '待开票', value: 'not_invoiced' },
  { label: '部分开票', value: 'partial' },
  { label: '已开票', value: 'invoiced' },
];

const paymentStatusOptions = [
  { label: '全部收款状态', value: '' },
  { label: '待收款', value: 'open' },
  { label: '未到期', value: 'not_due' },
  { label: '待核销', value: 'pending_clear' },
  { label: '已核销', value: 'cleared' },
];

const pagination = computed(() => data.value.pagination);

function unwrap(value: any) {
  return value?.data ?? value ?? {};
}

function unwrapList(value: any) {
  const result = unwrap(value);
  return Array.isArray(result) ? result : Array.isArray(result?.list) ? result.list : [];
}

async function loadFilterOptions() {
  const [staffResult, storeResult] = await Promise.allSettled([getSalesStaff(), getMyStores(false)]);
  if (staffResult.status === 'fulfilled') {
    staffOptions.value = unwrapList(staffResult.value)
      .map((item: Recordable) => ({
        label: String(item.realName || item.userName || item.account || item.id || ''),
        value: String(item.id || ''),
      }))
      .filter((item: Recordable) => item.value);
  }
  if (storeResult.status === 'fulfilled') {
    storeOptions.value = unwrapList(storeResult.value)
      .map((item: Recordable) => ({
        label: String(item.storeName || item.storeNo || item.id || ''),
        value: String(item.id || ''),
      }))
      .filter((item: Recordable) => item.value);
  }
}

async function loadData() {
  loading.value = true;
  try {
    const response = await getSalesFlow({
      ...query,
      keyword: query.keyword.trim() || undefined,
      salesId: query.salesId || undefined,
      storeId: query.storeId || undefined,
      invoiceStatus: (query.invoiceStatus || undefined) as any,
      paymentStatus: (query.paymentStatus || undefined) as any,
    });
    data.value = normalizeSalesFlowResponse(unwrap(response));
    list.value = data.value.list;
  } catch (error: any) {
    createMessage.error(error?.message || '加载商品流向失败');
    data.value = normalizeSalesFlowResponse({});
    list.value = [];
  } finally {
    loading.value = false;
  }
}

function search() {
  query.currentPage = 1;
  loadData();
}

function reset() {
  query.keyword = '';
  query.salesId = undefined;
  query.storeId = undefined;
  query.invoiceStatus = '';
  query.paymentStatus = '';
  query.currentPage = 1;
  query.start = dayjs().subtract(29, 'day').startOf('day').valueOf();
  query.end = dayjs().endOf('day').valueOf();
  loadData();
}

function percent(value: number, rows: Recordable[], key: string) {
  const maximum = Math.max(1, ...rows.map((row) => Number(row[key]) || 0));
  return `${Math.max(5, Math.round(((Number(value) || 0) / maximum) * 100))}%`;
}

function amount(value: unknown) {
  return (Number(value) || 0).toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

function invoiceLabel(value: string) {
  return ({
    not_invoiced: '待开票',
    partial: '部分开票',
    invoiced: '已开票',
  } as Recordable)[value] || value || '待开票';
}

function paymentLabel(value: string) {
  return ({
    open: '待收款',
    not_due: '未到期',
    pending_clear: '待核销',
    cleared: '已核销',
  } as Recordable)[value] || value || '暂无发票';
}

function invoiceNumbers(value?: string) {
  return (value || '').split(/\s*,\s*/).filter(Boolean);
}

function goOrder(row: Recordable) {
  if (!row.soId && !row.soNo) return;
  router.push({
    path: '/kcg/storeMgmt/storeOrder/index',
    query: row.soId ? { soId: row.soId } : { soNo: row.soNo },
  });
}

function goInvoice(invoiceNo: string) {
  if (!invoiceNo) return;
  router.push({ path: '/kcg/finance/invoice/index', query: { no: invoiceNo } });
}

onMounted(async () => {
  await Promise.all([loadFilterOptions(), loadData()]);
});
</script>

<template>
  <div class="sales-flow">
    <header class="flow-header">
      <div>
        <div class="flow-kicker">KCG · SALES TRACE</div>
        <h1>商品流向看板</h1>
        <p>从实际出库追踪商品、销售人员、门店与发票回款状态</p>
      </div>
      <div class="flow-header__note">
        <span class="signal" />
        <span>按确认出库日期统计</span>
      </div>
    </header>

    <section class="filter-panel">
      <div class="filter-panel__grid">
        <a-range-picker
          v-model:value="dateRange"
          class="date-filter"
          :allow-clear="false"
          :placeholder="['开始日期', '结束日期']"
          format="YYYY-MM-DD" />
        <a-input
          v-model:value="query.keyword"
          allow-clear
          placeholder="商品 / SKU / 订单 / 门店"
          @press-enter="search">
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-select
          v-model:value="query.salesId"
          allow-clear
          show-search
          option-filter-prop="label"
          placeholder="全部销售人员"
          :options="staffOptions" />
        <a-select
          v-model:value="query.storeId"
          allow-clear
          show-search
          option-filter-prop="label"
          placeholder="全部门店"
          :options="storeOptions" />
        <a-select v-model:value="query.invoiceStatus" :options="invoiceStatusOptions" />
        <a-select v-model:value="query.paymentStatus" :options="paymentStatusOptions" />
      </div>
      <div class="filter-panel__actions">
        <span>数量按商品基本单位分别统计；金额按发票币种展示</span>
        <div>
          <a-button @click="reset">重置</a-button>
          <a-button @click="loadData"><ReloadOutlined /> 刷新</a-button>
          <a-button type="primary" @click="search"><SearchOutlined /> 查询</a-button>
        </div>
      </div>
    </section>

    <section class="metric-grid">
      <article class="metric-card metric-card--orders">
        <div class="metric-card__label">销售订单</div>
        <div class="metric-card__value">{{ data.summary.orderCount.toLocaleString() }}</div>
        <div class="metric-card__hint">统计范围内的已出库订单</div>
      </article>
      <article class="metric-card metric-card--products">
        <div class="metric-card__label">流转商品 SKU</div>
        <div class="metric-card__value">{{ data.summary.productCount.toLocaleString() }}</div>
        <div class="metric-card__hint">依据实际出库商品行去重</div>
      </article>
      <article class="metric-card metric-card--stores">
        <div class="metric-card__label">到货门店</div>
        <div class="metric-card__value">{{ data.summary.storeCount.toLocaleString() }}</div>
        <div class="metric-card__hint">按当前可见门店权限统计</div>
      </article>
      <article class="metric-card metric-card--invoice">
        <div class="metric-card__label">发票金额 / 待开票金额</div>
        <div v-if="data.currencies.length" class="currency-metrics">
          <div v-for="row in data.currencies" :key="row.currency" class="currency-metrics__row">
            <strong>{{ row.currency }} {{ amount(row.invoiceAmount) }}</strong>
            <span>待开 {{ amount(row.pendingInvoiceAmount) }}</span>
          </div>
        </div>
        <div v-else class="metric-card__value">—</div>
        <div class="metric-card__hint">已开票金额与未开票出库金额分开展示</div>
      </article>
    </section>

    <section v-if="data.units.length" class="unit-strip">
      <div class="unit-strip__title">出库数量概览 <span>按商品基本单位分组，不跨单位相加</span></div>
      <div class="unit-strip__items">
        <div v-for="unit in data.units" :key="unit.unit" class="unit-chip">
          <strong>{{ unit.shippedQty.toLocaleString() }} {{ unit.unit }}</strong>
          <span>已出库</span>
          <i>·</i>
          <span>退货 {{ unit.returnedQty.toLocaleString() }}</span>
          <i>·</i>
          <span>净销售 {{ unit.netSoldQty.toLocaleString() }}</span>
        </div>
      </div>
    </section>

    <section class="ranking-grid">
      <article class="ranking-card">
        <div class="section-heading">
          <div><span class="section-index">01</span><h2>商品流转</h2></div>
          <span>按出库量</span>
        </div>
        <div v-if="data.products.length" class="ranking-list">
          <div v-for="item in data.products" :key="item.id || item.skuCode" class="ranking-row">
            <div class="ranking-row__title"><strong>{{ item.name || '—' }}</strong><span>{{ item.skuCode || '—' }}</span></div>
            <div class="ranking-bar"><i :style="{ width: percent(item.shippedQty, data.products, 'shippedQty') }" /></div>
            <div class="ranking-row__value">{{ item.shippedQty.toLocaleString() }} {{ item.unit || '' }}</div>
          </div>
        </div>
        <a-empty v-else description="暂无出库商品" :image="false" />
      </article>

      <article class="ranking-card">
        <div class="section-heading">
          <div><span class="section-index section-index--amber">02</span><h2>销售人员</h2></div>
          <span>按订单数</span>
        </div>
        <div v-if="data.sellers.length" class="ranking-list">
          <div v-for="item in data.sellers" :key="item.id" class="ranking-row">
            <div class="ranking-row__title"><strong>{{ item.name || '—' }}</strong><span>{{ item.orderCount }} 笔订单</span></div>
            <div class="ranking-bar ranking-bar--amber"><i :style="{ width: percent(item.orderCount, data.sellers, 'orderCount') }" /></div>
            <div class="ranking-row__value">{{ item.orderCount }}</div>
          </div>
        </div>
        <a-empty v-else description="暂无销售记录" :image="false" />
      </article>

      <article class="ranking-card">
        <div class="section-heading">
          <div><span class="section-index section-index--green">03</span><h2>门店去向</h2></div>
          <span>按订单数</span>
        </div>
        <div v-if="data.stores.length" class="ranking-list">
          <div v-for="item in data.stores" :key="item.id" class="ranking-row">
            <div class="ranking-row__title"><strong>{{ item.name || '—' }}</strong><span>{{ item.orderCount }} 笔订单</span></div>
            <div class="ranking-bar ranking-bar--green"><i :style="{ width: percent(item.orderCount, data.stores, 'orderCount') }" /></div>
            <div class="ranking-row__value">{{ item.orderCount }}</div>
          </div>
        </div>
        <a-empty v-else description="暂无门店流向" :image="false" />
      </article>
    </section>

    <section class="detail-panel">
      <div class="detail-panel__header">
        <div>
          <div class="section-heading section-heading--table">
            <div><span class="section-index">04</span><h2>商品流向明细</h2></div>
          </div>
          <p>订单商品按 SKU 汇总；可继续打开销售订单或对应发票查看单据</p>
        </div>
        <span class="result-count">共 {{ pagination.total.toLocaleString() }} 条</span>
      </div>
      <div class="table-scroll">
        <a-table
          :columns="[
            { title: '商品 / SKU', key: 'product', fixed: 'left', width: 220 },
            { title: '销售人员', dataIndex: 'salesName', key: 'sales', width: 120 },
            { title: '门店', dataIndex: 'storeName', key: 'store', width: 160 },
            { title: '订单号', key: 'soNo', width: 150 },
            { title: '出库 / 送货单', key: 'outNos', width: 200 },
            { title: '出库 / 签收 / 退货 / 净销售', key: 'quantity', width: 230 },
            { title: '出库日期', key: 'shipDate', width: 110 },
            { title: '发票号', key: 'invoiceNos', width: 190 },
            { title: '发票金额', key: 'invoiceAmount', width: 140 },
            { title: '开票状态', key: 'invoiceStatus', width: 110 },
            { title: '收款状态', key: 'paymentStatus', width: 110 },
          ]"
          :data-source="list"
          :loading="loading"
          :pagination="false"
          :scroll="{ x: 1700 }"
          row-key="flowKey"
          size="middle">
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'product'">
              <div class="product-cell"><strong>{{ record.productName || '—' }}</strong><span>{{ record.skuCode || '—' }}</span></div>
            </template>
            <template v-else-if="column.key === 'soNo'">
              <a class="flow-link" @click.prevent="goOrder(record)">{{ record.soNo || '—' }}</a>
            </template>
            <template v-else-if="column.key === 'outNos'">
              <div>{{ record.outNos || '—' }}</div>
              <small>{{ record.deliveryNos || '' }}</small>
            </template>
            <template v-else-if="column.key === 'quantity'">
              <div class="quantity-cell">
                <strong>{{ record.shippedQty.toLocaleString() }} {{ record.baseUnit || '' }}</strong>
                <span>签收 {{ record.signedQty.toLocaleString() }}</span>
                <span>退货 {{ record.returnedQty.toLocaleString() }}</span>
                <span>净销售 {{ record.netSoldQty.toLocaleString() }}</span>
              </div>
            </template>
            <template v-else-if="column.key === 'shipDate'">
              {{ record.shipDate ? dayjs(record.shipDate).format('YYYY-MM-DD') : '—' }}
            </template>
            <template v-else-if="column.key === 'invoiceNos'">
              <div v-if="invoiceNumbers(record.invoiceNos).length" class="invoice-links">
                <a v-for="invoiceNo in invoiceNumbers(record.invoiceNos)" :key="invoiceNo" class="flow-link" @click.prevent="goInvoice(invoiceNo)">{{ invoiceNo }}</a>
              </div>
              <span v-else>—</span>
            </template>
            <template v-else-if="column.key === 'invoiceAmount'">
              {{ record.invoiceCurrency || record.salesCurrency || 'USD' }} {{ amount(record.invoiceAmount) }}
            </template>
            <template v-else-if="column.key === 'invoiceStatus'">
              <span class="state-pill" :class="`state-pill--${record.invoiceStatus || 'not_invoiced'}`">{{ invoiceLabel(record.invoiceStatus) }}</span>
            </template>
            <template v-else-if="column.key === 'paymentStatus'">
              <span>{{ paymentLabel(record.paymentStatus) }}</span>
            </template>
          </template>
        </a-table>
      </div>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="pagination.total"
        @change="loadData" />
    </section>
  </div>
</template>

<style scoped lang="scss">
.sales-flow {
  min-height: 100%;
  padding: 22px;
  background: #f3f6f8;
  color: #1d2d36;
}

.flow-header {
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  gap: 20px;
  margin-bottom: 18px;

  h1 { margin: 4px 0; font-size: 26px; font-weight: 750; letter-spacing: -0.03em; }
  p { margin: 0; color: #71818a; font-size: 13px; }
}

.flow-kicker { color: #167d78; font-size: 11px; font-weight: 800; letter-spacing: 0.14em; }
.flow-header__note { display: flex; align-items: center; gap: 8px; padding: 8px 12px; border: 1px solid #dce6e6; border-radius: 20px; color: #51666e; background: #fff; font-size: 12px; }
.signal { width: 7px; height: 7px; border-radius: 50%; background: #1b9a84; box-shadow: 0 0 0 4px #e0f3ed; }

.filter-panel, .ranking-card, .detail-panel, .unit-strip {
  border: 1px solid #e1e8ea;
  border-radius: 12px;
  background: #fff;
  box-shadow: 0 5px 18px rgb(23 53 61 / 4%);
}

.filter-panel { padding: 14px 16px 12px; margin-bottom: 14px; }
.filter-panel__grid { display: grid; grid-template-columns: minmax(220px, 1.1fr) minmax(220px, 1.2fr) repeat(4, minmax(145px, 0.8fr)); gap: 9px; }
.filter-panel__actions { display: flex; align-items: center; justify-content: space-between; gap: 12px; margin-top: 12px; color: #839198; font-size: 11px; }
.filter-panel__actions > div { display: flex; gap: 8px; }
.date-filter { width: 100%; }

.metric-grid { display: grid; grid-template-columns: repeat(4, minmax(0, 1fr)); gap: 12px; margin-bottom: 12px; }
.metric-card { position: relative; min-height: 122px; padding: 17px 18px; overflow: hidden; border: 1px solid #e1e8ea; border-radius: 12px; background: #fff; }
.metric-card::after { position: absolute; right: -14px; bottom: -30px; width: 100px; height: 100px; border: 1px solid rgb(22 125 120 / 12%); border-radius: 50%; content: ''; }
.metric-card--orders { border-top: 3px solid #167d78; }
.metric-card--products { border-top: 3px solid #3577a8; }
.metric-card--stores { border-top: 3px solid #b77b35; }
.metric-card--invoice { border-top: 3px solid #61727c; }
.metric-card__label { color: #75858c; font-size: 12px; }
.metric-card__value { margin-top: 8px; font-size: 27px; line-height: 1.1; font-weight: 760; color: #21333b; }
.metric-card__hint { margin-top: 9px; color: #98a4a9; font-size: 10px; }
.currency-metrics { margin-top: 7px; }
.currency-metrics__row { display: flex; align-items: baseline; gap: 12px; white-space: nowrap; }
.currency-metrics__row strong { font-size: 17px; color: #21333b; }
.currency-metrics__row span { color: #a1652d; font-size: 11px; }

.unit-strip { padding: 12px 16px; margin-bottom: 14px; }
.unit-strip__title { color: #33454d; font-size: 12px; font-weight: 700; }
.unit-strip__title span { margin-left: 8px; color: #9aa5aa; font-size: 10px; font-weight: 400; }
.unit-strip__items { display: flex; flex-wrap: wrap; gap: 8px; margin-top: 9px; }
.unit-chip { display: flex; align-items: baseline; gap: 6px; padding: 7px 10px; border-radius: 7px; background: #f3f7f7; color: #73838a; font-size: 10px; }
.unit-chip strong { color: #167d78; font-size: 12px; }
.unit-chip i { color: #bbc4c7; font-style: normal; }

.ranking-grid { display: grid; grid-template-columns: repeat(3, minmax(0, 1fr)); gap: 12px; margin-bottom: 14px; }
.ranking-card { min-height: 250px; padding: 14px 16px; }
.section-heading { display: flex; align-items: center; justify-content: space-between; margin-bottom: 12px; }
.section-heading > div { display: flex; align-items: center; gap: 9px; }
.section-heading h2 { margin: 0; color: #2a3c44; font-size: 14px; font-weight: 700; }
.section-heading > span { color: #9aa5aa; font-size: 10px; }
.section-index { display: inline-flex; align-items: center; justify-content: center; width: 24px; height: 24px; border-radius: 7px; background: #e5f4f1; color: #167d78; font-size: 10px; font-weight: 800; }
.section-index--amber { background: #fbf1e4; color: #b77b35; }
.section-index--green { background: #e9f4e9; color: #598460; }
.ranking-list { display: flex; flex-direction: column; gap: 12px; }
.ranking-row__title { display: flex; justify-content: space-between; gap: 8px; margin-bottom: 5px; font-size: 11px; }
.ranking-row__title strong { overflow: hidden; color: #3a4b52; font-weight: 650; text-overflow: ellipsis; white-space: nowrap; }
.ranking-row__title span { color: #9ca8ad; white-space: nowrap; }
.ranking-bar { height: 5px; overflow: hidden; border-radius: 8px; background: #edf2f2; }
.ranking-bar i { display: block; height: 100%; border-radius: inherit; background: #178b81; }
.ranking-bar--amber i { background: #c18a47; }
.ranking-bar--green i { background: #6a9a70; }
.ranking-row__value { margin-top: 3px; color: #7b898f; font-size: 10px; text-align: right; }

.detail-panel { padding: 16px 16px 4px; }
.detail-panel__header { display: flex; justify-content: space-between; align-items: center; gap: 12px; margin-bottom: 10px; }
.detail-panel__header p { margin: 4px 0 0 33px; color: #98a4a9; font-size: 10px; }
.section-heading--table { justify-content: flex-start; margin: 0; }
.result-count { padding: 5px 9px; border-radius: 15px; background: #f1f5f5; color: #738188; font-size: 10px; }
.table-scroll { overflow-x: auto; }
.product-cell, .quantity-cell { display: flex; flex-direction: column; gap: 3px; }
.product-cell strong, .quantity-cell strong { color: #34464d; font-size: 11px; }
.product-cell span, .quantity-cell span, .table-scroll small { color: #909da2; font-size: 10px; }
.flow-link { color: #147a76; font-size: 11px; }
.flow-link:hover { color: #0c5f5b; text-decoration: underline; }
.invoice-links { display: flex; flex-direction: column; gap: 3px; }
.state-pill { display: inline-block; padding: 3px 8px; border-radius: 12px; background: #edf3f4; color: #5e737a; font-size: 10px; white-space: nowrap; }
.state-pill--invoiced { background: #e8f4eb; color: #43794c; }
.state-pill--partial { background: #fff3e1; color: #9a692c; }
.state-pill--not_invoiced { background: #f8eaea; color: #a05050; }

@media (max-width: 1200px) {
  .filter-panel__grid { grid-template-columns: repeat(3, minmax(0, 1fr)); }
  .ranking-grid { grid-template-columns: 1fr; }
}
@media (max-width: 760px) {
  .sales-flow { padding: 12px; }
  .flow-header { align-items: flex-start; flex-direction: column; }
  .filter-panel__grid { grid-template-columns: 1fr; }
  .filter-panel__actions { align-items: flex-start; flex-direction: column; }
  .metric-grid { grid-template-columns: repeat(2, minmax(0, 1fr)); }
  .metric-card { padding: 13px; }
  .currency-metrics__row { align-items: flex-start; flex-direction: column; gap: 0; }
}
</style>

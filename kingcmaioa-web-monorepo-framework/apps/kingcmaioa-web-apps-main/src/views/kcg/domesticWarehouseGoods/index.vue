<script lang="ts" setup>
/**
 * 国内仓库商品：顶栏筛选 + 商品视图(列表默认/卡片)/采购单视图；详情可按采购单追溯库存
 * 布局样式对齐「供应链商品中心」
 */
import { computed, onMounted, reactive, ref } from 'vue';
import { SearchOutlined } from '@ant-design/icons-vue';
import { Collapse, Spin as ASpin, Table as ATable } from 'ant-design-vue';
import { usePopup } from '@kingcmaioa/ui/popup';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import { warehouseOptions as fetchWarehouseOptions } from '#/api/kcg/warehouseMgmt';
import { getList, getListByPo, del, batchDelete } from '#/api/kcg/domesticWarehouse';
import { formatTime } from '#/views/kcg/productCenter/helper/options';
import VxSelect from '#/views/kcg/productCenter/VxSelect.vue';
import Detail from './Detail.vue';
import { firstImageUrl, qtyText } from './helper/utils';
import KcgListPager from '../_shared/KcgListPager.vue';

const ACollapse = Collapse;
const ACollapsePanel = Collapse.Panel;

defineOptions({ name: 'KcgDomesticWarehouseGoods' });

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const loading = ref(false);
const viewMode = ref<'product' | 'po'>('product');
/** 默认列表，可切换卡片 */
const displayMode = ref<'card' | 'list'>('list');
const stockList = ref<Recordable[]>([]);
const poList = ref<Recordable[]>([]);
const total = ref(0);
const expandedPoKeys = ref<string[]>([]);
const whOptions = ref<{ label: string; value: string }[]>([]);

const query = reactive({
  warehouseCode: undefined as string | undefined,
  keyword: '',
  poNo: '',
  currentPage: 1,
  pageSize: 10,
});

const [registerDetail, { openPopup: openDetailPopup }] = usePopup();
const detailOpen = ref(false);
const popupOpen = computed(() => detailOpen.value);
function onDetailOpenChange(v: boolean) { detailOpen.value = v; }

const warehouseLabel = computed(
  () => whOptions.value.find((w) => w.value === query.warehouseCode)?.label || '全部仓库',
);

const warehouseSelectOptions = computed(() => whOptions.value);

const VIEW_TABS = [
  { key: 'product', label: '商品视图' },
  { key: 'po', label: '采购单视图' },
];

const productColumns = [
  { title: '序号', key: 'index', width: 56, align: 'center' as const },
  { title: '图片', key: 'img', width: 64 },
  { title: 'SKU', key: 'skuCode', width: 140 },
  { title: '商品名称', key: 'productName', width: 200 },
  { title: '品牌', dataIndex: 'brand', key: 'brand', width: 110 },
  { title: '可用库存', key: 'availableQty', width: 100 },
  { title: '累计到货', key: 'receivedQty', width: 100 },
  { title: '最近采购单', key: 'latestPoNo', width: 160 },
  { title: '关联单数', key: 'poCount', width: 90 },
  { title: '仓库', dataIndex: 'warehouseName', key: 'warehouseName', width: 140 },
  { title: '操作', key: 'action', width: 160, fixed: 'right' as const },
];

const tableScrollX = computed(() => {
  let sum = 0;
  productColumns.forEach((c) => {
    sum += Number(c.width) || 100;
  });
  return sum;
});

function rowIndex(i: number) {
  return (query.currentPage - 1) * query.pageSize + i + 1;
}

function thumbStyle(name?: string) {
  const palettes = [
    { background: '#fdf3e0', color: '#c07a1d' },
    { background: '#f1edfd', color: '#6d5ef0' },
    { background: '#e8f7ee', color: '#15803d' },
    { background: '#fdeaea', color: '#c0392b' },
    { background: '#e2f3ee', color: '#1d7a63' },
  ];
  const code = String(name || '?').charCodeAt(0) || 0;
  return palettes[code % palettes.length];
}

async function loadWarehouses() {
  try {
    const res = await fetchWarehouseOptions('domestic');
    const list = res?.data || res || [];
    if (Array.isArray(list) && list.length) {
      whOptions.value = list.map((x: any) => ({
        label: x.whName || x.label,
        value: x.whCode || x.value,
      }));
    }
  } catch {
    whOptions.value = [];
  }
}

async function loadData() {
  if (viewMode.value === 'product') await loadProductList();
  else await loadPoList();
}

async function loadProductList() {
  loading.value = true;
  try {
    const res = await getList({
      warehouseCode: query.warehouseCode || undefined,
      keyword: query.keyword || undefined,
      poNo: query.poNo || undefined,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
    });
    const data = res?.data || res || {};
    stockList.value = data.list || [];
    total.value = Number(data.pagination?.total ?? data.total ?? stockList.value.length);
  } catch (e: any) {
    createMessage.error(e?.message || '加载国内仓库存失败');
    stockList.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
}

async function loadPoList() {
  loading.value = true;
  try {
    const res = await getListByPo({
      warehouseCode: query.warehouseCode || undefined,
      keyword: query.keyword || undefined,
      poNo: query.poNo || undefined,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
    });
    const data = res?.data || res || {};
    poList.value = data.list || [];
    total.value = Number(data.pagination?.total ?? data.total ?? poList.value.length);
    expandedPoKeys.value = poList.value.slice(0, 5).map((r) => String(r.poNo));
  } catch (e: any) {
    createMessage.error(e?.message || '加载采购单库存失败');
    poList.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
}

function onSearch() {
  query.currentPage = 1;
  loadData();
}

function onReset() {
  query.warehouseCode = undefined;
  query.keyword = '';
  query.poNo = '';
  query.currentPage = 1;
  loadData();
}

function onViewChange(mode: 'product' | 'po') {
  if (viewMode.value === mode) return;
  viewMode.value = mode;
  query.currentPage = 1;
  loadData();
}

function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.pageSize = pageSize;
    query.currentPage = 1;
  } else {
    query.currentPage = page;
  }
  loadData();
}

function openProductDetail(row: Recordable) {
  const warehouseCode = String(row.warehouseCode || query.warehouseCode || '').trim();
  const productId = String(row.productId || '').trim();
  if (!warehouseCode) {
    createMessage.warning('缺少仓库信息');
    return;
  }
  if (!productId) {
    createMessage.warning('缺少商品信息');
    return;
  }
  openDetailPopup(true, { warehouseCode, productId, record: { ...row } });
}

function thumb(row: Recordable) {
  return firstImageUrl(row.productImages || row.mainImage);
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
      await del(id);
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
      await batchDelete([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

onMounted(async () => {
  await loadWarehouses();
  await loadData();
});
</script>

<template>
  <div class="kcg-page" :class="{ 'kcg-has-popup': popupOpen }">
    <div v-show="!popupOpen" class="kcg-list-layer">
    <div class="kcg-card kcg-toolbar">
      <div class="kcg-f keyword">
        <label>关键词</label>
        <a-input v-model:value="query.keyword" placeholder="SKU / 品名 / 条码 / 品牌" allow-clear @press-enter="onSearch">
          <template #prefix><SearchOutlined /></template>
        </a-input>
      </div>
      <div class="kcg-f wide">
        <label>仓库</label>
        <VxSelect
          v-model="query.warehouseCode"
          placeholder="全部仓库"
          :options="warehouseSelectOptions"
          allow-clear
        />
      </div>
      <div class="kcg-f">
        <label>采购单号</label>
        <a-input v-model:value="query.poNo" placeholder="采购单号" allow-clear @press-enter="onSearch" />
      </div>
      <div class="kcg-actions">
        <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" @click="onSearch">查询</a-button>
        <a-button @click="onReset">重置</a-button>
      </div>
    </div>

    <div class="kcg-card kcg-tabs">
      <div class="kcg-tab-list">
        <button
          v-for="t in VIEW_TABS"
          :key="t.key"
          type="button"
          class="kcg-tab"
          :class="{ active: viewMode === t.key }"
          @click="onViewChange(t.key as 'product' | 'po')"
        >
          {{ t.label }}
        </button>
      </div>
      <div class="kcg-actions head">
        <div v-if="viewMode === 'product'" class="kcg-display">
          <button type="button" :class="{ active: displayMode === 'list' }" title="列表展示" @click="displayMode = 'list'">
            ☰ 列表
          </button>
          <button type="button" :class="{ active: displayMode === 'card' }" title="卡片展示" @click="displayMode = 'card'">
            ▦ 卡片
          </button>
        </div>
      </div>
    </div>

    <div class="kcg-card kcg-table-card">
      <div class="kcg-tbl-head">
        <div class="left">
          <b>{{ viewMode === 'product' ? '国内仓库商品' : '采购单库存' }}</b>
          <span class="gray">{{ warehouseLabel }} · 确认收货后自动入账 · 共 {{ total }} {{ viewMode === 'product' ? '件商品' : '个采购单' }}</span>
        </div>
        <div class="right">{{ viewMode === 'product' && displayMode === 'list' ? '列表模式' : viewMode === 'product' ? '卡片模式' : '采购单视图' }}</div>
      </div>

      <ASpin :spinning="loading">
        <!-- 商品视图：列表（默认） -->
        <div v-if="viewMode === 'product' && displayMode === 'list'">
          <ATable
            class="kcg-list-table"
            :columns="productColumns"
            :data-source="stockList"
            :pagination="false"
            row-key="id"
            size="middle"
            bordered
            :scroll="{ x: tableScrollX }"
            :custom-row="(record) => ({ onClick: () => openProductDetail(record), style: { cursor: 'pointer' } })"
          >
            <template #bodyCell="{ column, record, index }">
              <template v-if="column.key === 'index'">
                <span class="gray">{{ rowIndex(index) }}</span>
              </template>
              <template v-else-if="column.key === 'img'">
                <div class="kcg-thumb" :style="thumb(record) ? undefined : thumbStyle(record.productName)">
                  <img v-if="thumb(record)" :src="thumb(record)" alt="" />
                  <span v-else>{{ (record.productName || '?').slice(0, 1) }}</span>
                </div>
              </template>
              <template v-else-if="column.key === 'skuCode'">
                <a class="kcg-link strong" @click.stop="openProductDetail(record)">{{ record.skuCode || record.productId || '-' }}</a>
              </template>
              <template v-else-if="column.key === 'productName'">
                <span class="strong">{{ record.productName || '-' }}</span>
              </template>
              <template v-else-if="column.key === 'availableQty'">
                <span class="price">{{ qtyText(record.availableQty) }}</span>
              </template>
              <template v-else-if="column.key === 'receivedQty'">{{ qtyText(record.receivedQty) }}</template>
              <template v-else-if="column.key === 'latestPoNo'">
                <span class="strong">{{ record.latestPoNo || '-' }}</span>
              </template>
              <template v-else-if="column.key === 'poCount'">{{ record.poCount ?? 0 }}</template>
              <template v-else-if="column.key === 'action'">
                <a class="kcg-link" @click.stop="openProductDetail(record)">详情</a>
              <a v-if="btn('btn_remove')" class="kcg-danger" style="color:#dc2626;margin-left:8px" @click.prevent="onDelete(record)">删除</a>
              </template>
            </template>
          </ATable>
          <div v-if="!stockList.length && !loading" class="kcg-empty">暂无商品</div>
        </div>

        <!-- 商品视图：卡片 -->
        <div v-else-if="viewMode === 'product' && displayMode === 'card'" class="kcg-cards">
          <div
            v-for="row in stockList"
            :key="row.id || `${row.warehouseCode}-${row.productId}`"
            class="kcg-goods-card"
            @click="openProductDetail(row)"
          >
            <div class="kcg-card-img" :style="thumb(row) ? undefined : thumbStyle(row.productName)">
              <img v-if="thumb(row)" :src="thumb(row)" alt="" />
              <span v-else>{{ (row.productName || '?').slice(0, 1) }}</span>
              <span class="kcg-card-wh">{{ row.warehouseName || '' }}</span>
            </div>
            <div class="kcg-card-body">
              <div class="kcg-card-name" :title="row.productName">{{ row.productName || '-' }}</div>
              <div class="kcg-card-sku">{{ row.skuCode || row.productId }} · {{ row.brand || '无品牌' }}</div>
              <div class="kcg-card-nums">
                <span>可用 <b>{{ qtyText(row.availableQty) }}</b></span>
                <span class="gray">累计 {{ qtyText(row.receivedQty) }}</span>
              </div>
              <div class="kcg-card-foot">
                <span class="kcg-link">{{ row.latestPoNo || '-' }}</span>
                <span class="gray">{{ row.poCount ?? 0 }} 单</span>
              </div>
            </div>
          </div>
          <div v-if="!stockList.length" class="kcg-empty">暂无商品</div>
        </div>

        <!-- 采购单视图 -->
        <div v-else class="kcg-po-wrap">
          <ACollapse v-model:activeKey="expandedPoKeys">
            <ACollapsePanel v-for="group in poList" :key="String(group.poNo)">
              <template #header>
                <div class="kcg-po-head">
                  <span class="strong">{{ group.poNo }}</span>
                  <span class="gray">收货 {{ formatTime(group.receiveTime) }}</span>
                  <span>SKU {{ group.skuCount }}</span>
                  <span class="price">库存合计 {{ qtyText(group.totalQty) }}</span>
                </div>
              </template>
              <div class="kcg-po-items">
                <div
                  v-for="item in group.items || []"
                  :key="`${group.poNo}-${item.productId}`"
                  class="kcg-po-item"
                  @click="openProductDetail(item)"
                >
                  <div class="kcg-thumb" :style="thumb(item) ? undefined : thumbStyle(item.productName)">
                    <img v-if="thumb(item)" :src="thumb(item)" alt="" />
                    <span v-else>{{ (item.productName || '?').slice(0, 1) }}</span>
                  </div>
                  <div class="kcg-po-meta">
                    <div class="strong">{{ item.productName || '-' }}</div>
                    <div class="gray">{{ item.skuCode || item.productId }}</div>
                  </div>
                  <div class="kcg-po-nums">
                    <div>本单剩余 <b class="price">{{ qtyText(item.remainQty) }}</b></div>
                    <div class="gray">本单入库 {{ qtyText(item.receivedQty) }} · 仓内总计 {{ qtyText(item.availableQty) }}</div>
                  </div>
                </div>
              </div>
            </ACollapsePanel>
          </ACollapse>
          <div v-if="!poList.length" class="kcg-empty">暂无采购单库存数据</div>
        </div>
      </ASpin>

      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
    </div>
    </div>

    <Detail @register="registerDetail" @open-change="onDetailOpenChange" />
  </div>
</template>

<style scoped lang="scss">
@import './helper/vx-select.scss';

.kcg-page { position: relative; padding: 18px 20px 30px; background: #f4f2fb; min-height: 100%; }
.kcg-page.kcg-has-popup { height: 100%; min-height: calc(100vh - 120px); max-height: 100%; overflow: hidden; padding: 0; background: #f4f2fb; }
.kcg-list-layer { min-height: 100%; }
.kcg-card { background: #fff; border: 1px solid #e3ddf7; border-radius: 10px; }
.kcg-toolbar {
  display: flex; align-items: center; gap: 10px; padding: 14px 18px; margin-bottom: 12px;
  flex-wrap: nowrap; overflow-x: auto;
}
.kcg-toolbar .kcg-f { display: flex; align-items: center; gap: 6px; flex-shrink: 0; overflow: hidden; }
.kcg-toolbar .kcg-f :deep(.ant-input-affix-wrapper),
.kcg-toolbar .kcg-f :deep(.ant-input),
.kcg-toolbar .kcg-f :deep(.vx-select) {
  width: 160px !important; min-width: 160px; max-width: 160px; overflow: hidden;
}
.kcg-toolbar .kcg-f.keyword :deep(.ant-input-affix-wrapper) {
  width: 220px !important; min-width: 220px; max-width: 220px;
}
.kcg-toolbar .kcg-f.wide :deep(.vx-select) {
  width: 180px !important; min-width: 180px; max-width: 180px;
}
.kcg-toolbar label { font-size: 12px; color: #52657d; font-weight: 600; white-space: nowrap; flex-shrink: 0; }
.kcg-toolbar .kcg-actions { display: flex; gap: 8px; flex-shrink: 0; margin-left: auto; }

.kcg-tabs { display: flex; align-items: center; gap: 6px; padding: 0 14px; margin-bottom: 12px; overflow: hidden; }
.kcg-tab-list { display: flex; align-items: center; gap: 6px; overflow-x: auto; flex: 1; min-width: 0; }
.kcg-tabs .kcg-actions.head { margin-left: auto; flex-shrink: 0; }
.kcg-tab {
  height: 62px; border: 0; background: transparent; padding: 0 18px; color: #42546c;
  font-weight: 600; font-size: 14px; border-bottom: 3px solid transparent; cursor: pointer; white-space: nowrap;
}
.kcg-tab.active { color: #6d5ef0; border-bottom-color: #6d5ef0; }

.kcg-display {
  display: inline-flex; background: #f1edfd; border-radius: 8px; padding: 2px; gap: 2px;
}
.kcg-display button {
  border: 0; background: transparent; padding: 6px 12px; border-radius: 6px; cursor: pointer;
  font-size: 13px; color: #42546c;
}
.kcg-display button.active {
  background: #fff; color: #6d5ef0; font-weight: 700; box-shadow: 0 1px 2px rgba(109, 94, 240, 0.16);
}

.kcg-table-card { padding: 14px; }
.kcg-tbl-head { display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 12px; }
.kcg-tbl-head .left { display: flex; align-items: baseline; gap: 10px; flex-wrap: wrap; }
.kcg-tbl-head b { font-size: 15px; color: #2f2b3d; }
.kcg-tbl-head .gray, .gray { color: #a5a3b8; font-size: 12px; }
.kcg-tbl-head .right { color: #6d5ef0; font-size: 12.5px; }

.kcg-thumb {
  width: 38px; height: 38px; border-radius: 8px; overflow: hidden;
  display: flex; align-items: center; justify-content: center;
  font-weight: 700; font-size: 14px; background: #f1edfd; color: #6d5ef0;
}
.kcg-thumb img { width: 100%; height: 100%; object-fit: cover; }
.strong { font-weight: 600; color: #2f2b3d; }
.price { color: #6d5ef0; font-weight: 700; }
.kcg-link { color: #6d5ef0; cursor: pointer; white-space: nowrap; }
.kcg-actions { display: flex; align-items: center; gap: 6px; }

.kcg-cards {
  display: grid; grid-template-columns: repeat(auto-fill, minmax(200px, 1fr)); gap: 12px; min-height: 200px;
}
.kcg-goods-card {
  background: #fff; border: 1px solid #e3ddf7; border-radius: 10px; overflow: hidden;
  cursor: pointer; transition: box-shadow 0.15s, transform 0.15s;
}
.kcg-goods-card:hover { box-shadow: 0 6px 18px rgba(109, 94, 240, 0.15); transform: translateY(-1px); }
.kcg-card-img {
  position: relative; aspect-ratio: 1/1; background: #f1edfd;
  display: flex; align-items: center; justify-content: center; color: #6d5ef0;
  font-weight: 700; font-size: 28px; overflow: hidden;
}
.kcg-card-img img { width: 100%; height: 100%; object-fit: cover; }
.kcg-card-wh {
  position: absolute; left: 8px; bottom: 8px; background: rgba(47, 43, 61, 0.65);
  color: #fff; font-size: 11px; padding: 2px 8px; border-radius: 4px;
}
.kcg-card-body { padding: 10px 12px 12px; }
.kcg-card-name {
  font-size: 14px; font-weight: 600; color: #2f2b3d;
  white-space: nowrap; overflow: hidden; text-overflow: ellipsis;
}
.kcg-card-sku {
  font-size: 12px; color: #a5a3b8; margin-top: 2px;
  white-space: nowrap; overflow: hidden; text-overflow: ellipsis;
}
.kcg-card-nums {
  display: flex; justify-content: space-between; align-items: baseline; margin-top: 8px; font-size: 13px;
}
.kcg-card-nums b { color: #6d5ef0; font-size: 16px; }
.kcg-card-foot { display: flex; justify-content: space-between; margin-top: 6px; font-size: 12px; }

.kcg-po-wrap { min-height: 200px; }
.kcg-po-head { display: flex; flex-wrap: wrap; gap: 16px; align-items: center; }
.kcg-po-items { display: flex; flex-direction: column; gap: 8px; }
.kcg-po-item {
  display: flex; align-items: center; gap: 12px; padding: 10px 12px;
  border: 1px solid #efeafb; border-radius: 8px; cursor: pointer;
}
.kcg-po-item:hover { background: #f8f6ff; }
.kcg-po-meta { flex: 1; min-width: 0; }
.kcg-po-nums { text-align: right; white-space: nowrap; }

.kcg-empty {
  padding: 48px; text-align: center; color: #a5a3b8; grid-column: 1/-1;
}
.kcg-pagination {
  display: flex; align-items: flex-end; justify-content: space-between; gap: 12px;
  padding: 12px 4px 2px; margin-top: 4px; border-top: 1px solid #efeafb; flex-wrap: wrap;
}
.kcg-page-info { color: #2f2b3d; font-size: 13px; font-weight: 600; }
.kcg-page-info .gray { font-weight: 400; margin-top: 4px; }

:deep(.kcg-list-table .ant-table-thead > tr > th) {
  background: #f7f9fc !important; color: #4b5563; font-weight: 600;
  font-size: 12.5px; white-space: nowrap; text-align: center;
}
:deep(.kcg-list-table .ant-table-tbody > tr > td) {
  font-size: 12.5px; vertical-align: middle; white-space: nowrap;
}
:deep(.kcg-list-table .ant-table-cell-fix-right) {
  background: #fff; box-shadow: -4px 0 8px rgba(0, 0, 0, 0.06);
}
</style>

<style lang="scss">
.ant-pagination-item-active { border-color: #6d5ef0; }
.ant-pagination-item-active a { color: #6d5ef0; }

/* sticky pager shell (aligned with customerCenter) */
.kcg-page {
  display: flex !important;
  flex-direction: column;
  height: 100% !important;
  min-height: 0 !important;
  overflow: hidden !important;
  box-sizing: border-box;
  padding-bottom: 12px !important;
}
.kcg-page > .kcg-list-layer {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}
.kcg-page .kcg-table-card {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  overflow: hidden !important;
}
.kcg-page .kcg-table-card > :deep(.ant-spin-nested-loading),
.kcg-page .kcg-table-card > :deep(.ant-table-wrapper) {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.kcg-page .kcg-table-card > .kcg-pager {
  flex-shrink: 0;
}

</style>

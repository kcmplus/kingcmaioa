<script lang="ts" setup>
/**
 * 国外仓库商品详情：内容区全屏 Popup（保留左侧菜单）
 * 含库存概览 / 采购单追溯 / 出库锁定 / 入库流水，明细支持搜索与分页（与国内仓一致）
 */
import { computed, nextTick, reactive, ref } from 'vue';
import { SearchOutlined } from '@ant-design/icons-vue';
import { Modal, Pagination, Table as ATable } from 'ant-design-vue';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { useMessage } from '@kingcmaioa/hooks';
import { getDetail } from '#/api/kcg/overseasWarehouse';
import { formatTime } from '#/views/kcg/productCenter/helper/options';
import { firstImageUrl, qtyText } from './helper/utils';

defineOptions({ name: 'KcgOverseasWarehouseGoodsDetail' });
const emit = defineEmits(['register', 'openChange']);
function onPopupOpenChange(open: boolean) {
  emit('openChange', open);
}

const { createMessage } = useMessage();

const DETAIL_TABS = [
  { key: 'overview', label: '库存概览', sec: 's-overview' },
  { key: 'po', label: '采购单追溯', sec: 's-po' },
  { key: 'outbound', label: '出库 / 锁定', sec: 's-outbound' },
  { key: 'inbound', label: '入库流水', sec: 's-inbound' },
];

const inboundTypeLabel: Recordable = {
  receive: '采购入库',
  first_mile_in: '头程入库',
  manual_in: '手工入库',
  return_in: '退货回库',
};
const outboundTypeLabel: Recordable = {
  lock: '锁定',
  unlock: '解锁',
  outbound: '出库',
  return_loss: '损耗',
  manual_out: '手工出库',
};

const INBOUND_TYPE_OPTIONS = [
  { label: '全部类型', value: '' },
  { label: '采购入库', value: 'receive' },
  { label: '头程入库', value: 'first_mile_in' },
  { label: '手工入库', value: 'manual_in' },
  { label: '退货回库', value: 'return_in' },
];
const OUTBOUND_TYPE_OPTIONS = [
  { label: '全部类型', value: '' },
  { label: '锁定', value: 'lock' },
  { label: '解锁', value: 'unlock' },
  { label: '出库', value: 'outbound' },
  { label: '损耗', value: 'return_loss' },
  { label: '手工出库', value: 'manual_out' },
];

const activeTab = ref('overview');
const stock = ref<Recordable>({});
const totalAvailable = ref(0);
const totalReceived = ref(0);
const totalLock = ref(0);
const allInboundList = ref<Recordable[]>([]);
const allOutboundList = ref<Recordable[]>([]);
const allPoList = ref<Recordable[]>([]);

/** 顶部状态卡点击后弹出的明细弹窗 */
type KpiMode = 'available' | 'received' | 'lock' | 'inbound';
const kpiModal = reactive({
  open: false,
  mode: 'available' as KpiMode,
  title: '',
  desc: '',
});

const inQuery = reactive({ keyword: '', changeType: '' as string, currentPage: 1, pageSize: 10 });
const poQuery = reactive({ keyword: '', currentPage: 1, pageSize: 10 });
const outQuery = reactive({ keyword: '', changeType: '' as string, currentPage: 1, pageSize: 10 });

const title = computed(() =>
  stock.value.productName ? `库存详情 · ${stock.value.productName}` : '国外仓库商品详情',
);
const initials = computed(() => String(stock.value.productName || '品').trim().slice(0, 2));
const thumbUrl = computed(() => firstImageUrl(stock.value.productImages || stock.value.mainImage));

const inboundColumns = [
  { title: '序号', key: 'index', width: 56, align: 'center' as const },
  { title: '类型', key: 'changeType', width: 110 },
  { title: '业务单号', dataIndex: 'bizNo', key: 'bizNo', width: 170 },
  { title: '入库数量', key: 'changeQty', width: 100 },
  { title: '变动后可用', key: 'afterQty', width: 110 },
  { title: '备注', dataIndex: 'remark', key: 'remark', ellipsis: true },
  { title: '时间', key: 'creatorTime', width: 170 },
];

const poColumns = [
  { title: '序号', key: 'index', width: 56, align: 'center' as const },
  { title: '采购单号', dataIndex: 'poNo', key: 'poNo', width: 180 },
  { title: '入库数量', key: 'receivedQty', width: 110 },
  { title: '剩余库存', key: 'remainQty', width: 110 },
  { title: '最近变动', key: 'receiveTime', width: 180 },
];

const outboundColumns = [
  { title: '序号', key: 'index', width: 56, align: 'center' as const },
  { title: '类型', key: 'changeType', width: 90 },
  { title: '业务单号', dataIndex: 'bizNo', key: 'bizNo', width: 160 },
  { title: '变动数量', key: 'changeQty', width: 100 },
  { title: '变动后可用', key: 'afterQty', width: 110 },
  { title: '备注', dataIndex: 'remark', key: 'remark', ellipsis: true },
  { title: '时间', key: 'creatorTime', width: 170 },
];

function matchText(row: Recordable, kw: string, fields: string[]) {
  if (!kw) return true;
  const k = kw.trim().toLowerCase();
  return fields.some((f) => String(row[f] ?? '').toLowerCase().includes(k));
}

const filteredInboundList = computed(() =>
  allInboundList.value.filter((r) => {
    if (inQuery.changeType && String(r.changeType) !== inQuery.changeType) return false;
    if (!inQuery.keyword) return true;
    const kw = inQuery.keyword.trim().toLowerCase();
    const typeLabel = String(inboundTypeLabel[r.changeType] || r.changeType || '').toLowerCase();
    return (
      matchText(r, inQuery.keyword, ['bizNo', 'remark', 'changeType']) ||
      typeLabel.includes(kw)
    );
  }),
);
const inboundTotal = computed(() => filteredInboundList.value.length);
const pagedInboundList = computed(() => {
  const start = (inQuery.currentPage - 1) * inQuery.pageSize;
  return filteredInboundList.value.slice(start, start + inQuery.pageSize);
});

const filteredPoList = computed(() =>
  allPoList.value.filter((r) => matchText(r, poQuery.keyword, ['poNo'])),
);
const poTotal = computed(() => filteredPoList.value.length);
const pagedPoList = computed(() => {
  const start = (poQuery.currentPage - 1) * poQuery.pageSize;
  return filteredPoList.value.slice(start, start + poQuery.pageSize);
});

const filteredOutboundList = computed(() =>
  allOutboundList.value.filter((r) => {
    if (outQuery.changeType && String(r.changeType) !== outQuery.changeType) return false;
    if (!outQuery.keyword) return true;
    const kw = outQuery.keyword.trim().toLowerCase();
    const typeLabel = String(outboundTypeLabel[r.changeType] || r.changeType || '').toLowerCase();
    return (
      matchText(r, outQuery.keyword, ['bizNo', 'remark', 'changeType']) ||
      typeLabel.includes(kw)
    );
  }),
);
const outboundTotal = computed(() => filteredOutboundList.value.length);
const pagedOutboundList = computed(() => {
  const start = (outQuery.currentPage - 1) * outQuery.pageSize;
  return filteredOutboundList.value.slice(start, start + outQuery.pageSize);
});
const outboundMessage = computed(() =>
  allOutboundList.value.length ? '' : '暂无出库/锁定记录',
);

const kpiPoColumns = [
  { title: '采购单号', dataIndex: 'poNo', key: 'poNo', width: 200 },
  { title: '入库数量', dataIndex: 'receivedQty', key: 'receivedQty', width: 120 },
  { title: '剩余库存', dataIndex: 'remainQty', key: 'remainQty', width: 120 },
  { title: '最近变动', dataIndex: 'receiveTime', key: 'receiveTime', width: 180 },
];
const kpiInboundColumns = [
  { title: '类型', dataIndex: 'typeLabel', key: 'typeLabel', width: 110 },
  { title: '业务单号', dataIndex: 'bizNo', key: 'bizNo', width: 180 },
  { title: '入库数量', dataIndex: 'changeQty', key: 'changeQty', width: 110 },
  { title: '变动后可用', dataIndex: 'afterQty', key: 'afterQty', width: 110 },
  { title: '备注', dataIndex: 'remark', key: 'remark', ellipsis: true },
  { title: '时间', dataIndex: 'creatorTime', key: 'creatorTime', width: 180 },
];
const kpiOutboundColumns = [
  { title: '类型', dataIndex: 'typeLabel', key: 'typeLabel', width: 110 },
  { title: '业务单号', dataIndex: 'bizNo', key: 'bizNo', width: 180 },
  { title: '变动数量', dataIndex: 'changeQty', key: 'changeQty', width: 100 },
  { title: '锁定余额', dataIndex: 'lockBalance', key: 'lockBalance', width: 100 },
  { title: '变动后可用', dataIndex: 'afterQty', key: 'afterQty', width: 110 },
  { title: '备注', dataIndex: 'remark', key: 'remark', ellipsis: true },
  { title: '时间', dataIndex: 'creatorTime', key: 'creatorTime', width: 170 },
];

const kpiColumns = computed(() => {
  if (kpiModal.mode === 'available') return kpiPoColumns;
  if (kpiModal.mode === 'received' || kpiModal.mode === 'inbound') return kpiInboundColumns;
  return kpiOutboundColumns;
});

const kpiRows = computed(() => {
  if (kpiModal.mode === 'available') {
    return allPoList.value.map((r, i) => ({
      __raw: r,
      __key: i,
      poNo: r.poNo || '-',
      receivedQty: qtyText(r.receivedQty),
      remainQty: qtyText(r.remainQty),
      receiveTime: formatTime(r.receiveTime),
    }));
  }
  if (kpiModal.mode === 'received' || kpiModal.mode === 'inbound') {
    return allInboundList.value.map((r, i) => ({
      __raw: r,
      __key: i,
      typeLabel: inboundTypeLabel[r.changeType] || r.changeType || '-',
      bizNo: r.bizNo || '-',
      changeQty: qtyText(Math.abs(Number(r.changeQty) || 0)),
      afterQty: qtyText(r.afterQty),
      remark: r.remark || '',
      creatorTime: formatTime(r.creatorTime),
    }));
  }
  return buildLockLedger();
});

const kpiPagination = {
  pageSize: 10,
  showSizeChanger: true,
  showQuickJumper: true,
  pageSizeOptions: ['10', '20', '50'],
  showTotal: (total: number) => `共 ${total} 条`,
};

/** 锁定中：按时间正序生成台账，逐行给出「锁定余额」，避免把已出库的锁定误读为现存锁定 */
function buildLockLedger() {
  const related = allOutboundList.value
    .filter((r) => r.changeType === 'lock' || r.changeType === 'unlock' || r.changeType === 'outbound')
    .slice()
    .sort((a, b) => new Date(a.creatorTime).getTime() - new Date(b.creatorTime).getTime());
  let balance = 0;
  let idx = 0;
  return related.map((r) => {
    const q = Math.abs(Number(r.changeQty) || 0);
    if (r.changeType === 'lock') balance += q;
    else if (r.changeType === 'unlock') balance -= q;
    else if (r.changeType === 'outbound') balance -= q;
    const row = {
      __raw: r,
      __key: idx++,
      typeLabel: outboundTypeLabel[r.changeType] || r.changeType || '-',
      bizNo: r.bizNo || '-',
      changeQty: qtyText(r.changeQty),
      lockBalance: qtyText(balance),
      afterQty: qtyText(r.afterQty),
      remark: r.remark || '',
      creatorTime: formatTime(r.creatorTime),
    };
    return row;
  });
}

/** 明细汇总：与顶部状态数值做对账，验证「明细 = 外面」 */
const kpiSummary = computed(() => {
  if (kpiModal.mode === 'available') {
    const poRemain = allPoList.value.reduce((s, r) => s + (Number(r.remainQty) || 0), 0);
    const outboundQty = allOutboundList.value
      .filter((r) => r.changeType === 'outbound')
      .reduce((s, r) => s + Math.abs(Number(r.changeQty) || 0), 0);
    const lock = totalLock.value;
    const available = totalAvailable.value;
    return {
      kind: 'available' as const,
      poRemain,
      lock,
      outbound: outboundQty,
      available,
      diff: available - (poRemain - lock - outboundQty),
    };
  }
  if (kpiModal.mode === 'received') {
    const inboundSum = allInboundList.value.reduce((s, r) => s + Math.abs(Number(r.changeQty) || 0), 0);
    return {
      kind: 'received' as const,
      inboundSum,
      received: totalReceived.value,
      count: allInboundList.value.length,
      diff: totalReceived.value - inboundSum,
    };
  }
  if (kpiModal.mode === 'inbound') {
    const inboundSum = allInboundList.value.reduce((s, r) => s + Math.abs(Number(r.changeQty) || 0), 0);
    return { kind: 'inbound' as const, inboundSum, count: allInboundList.value.length };
  }
  let lockSum = 0;
  let unlockSum = 0;
  let outboundSum = 0;
  allOutboundList.value.forEach((r) => {
    const q = Math.abs(Number(r.changeQty) || 0);
    if (r.changeType === 'lock') lockSum += q;
    else if (r.changeType === 'unlock') unlockSum += q;
    else if (r.changeType === 'outbound') outboundSum += q;
  });
  const net = lockSum - unlockSum - outboundSum;
  return {
    kind: 'lock' as const,
    lockSum,
    unlockSum,
    outboundSum,
    net,
    lock: totalLock.value,
    diff: totalLock.value - net,
  };
});

const kpiDetail = reactive({
  open: false,
  mode: 'available' as KpiMode,
  typeLabel: '',
  raw: {} as Recordable,
});

function openRowDetail(row: Recordable) {
  if (!row || !row.__raw) return;
  kpiDetail.mode = kpiModal.mode;
  kpiDetail.typeLabel = row.typeLabel || '';
  kpiDetail.raw = row.__raw;
  kpiDetail.open = true;
}

function openKpi(mode: KpiMode) {
  kpiModal.mode = mode;
  const meta: Record<KpiMode, { title: string; desc: string }> = {
    available: {
      title: '可用库存明细',
      desc: '可用 = 采购单剩余 − 锁定中 − 已出库；点击任意记录可查看该单据具体明细',
    },
    received: {
      title: '累计到货明细',
      desc: '累计到货 = 采购 / 头程 / 手工 / 退货入库流水合计；点击任意记录可查看该单据具体明细',
    },
    lock: {
      title: '锁定中明细',
      desc: '按时间顺序展示锁定台账，「锁定余额」为每次变动后的现存锁定量，最后一行即当前锁定；点击可查看单据明细',
    },
    inbound: {
      title: '入库流水明细',
      desc: '入库流水 = 采购 / 头程 / 手工 / 退货入库记录；点击任意记录可查看该单据具体明细',
    },
  };
  kpiModal.title = meta[mode].title;
  kpiModal.desc = meta[mode].desc;
  kpiModal.open = true;
}

const [registerPopup, { changeLoading, closePopup }] = usePopupInner(init);

function resetFilters() {
  inQuery.keyword = '';
  inQuery.changeType = '';
  inQuery.currentPage = 1;
  inQuery.pageSize = 10;
  poQuery.keyword = '';
  poQuery.currentPage = 1;
  poQuery.pageSize = 10;
  outQuery.keyword = '';
  outQuery.changeType = '';
  outQuery.currentPage = 1;
  outQuery.pageSize = 10;
  activeTab.value = 'overview';
}

async function init(data: { warehouseCode?: string; productId?: string; record?: Recordable } = {}) {
  resetFilters();
  const warehouseCode = String(data.warehouseCode || data.record?.warehouseCode || '').trim();
  const productId = String(data.productId || data.record?.productId || '').trim();
  if (data.record) stock.value = { ...data.record };
  else stock.value = {};

  if (!warehouseCode || !productId) {
    createMessage.warning('缺少仓库或商品信息');
    return;
  }

  changeLoading(true);
  try {
    const res = await getDetail({ warehouseCode, productId });
    const payload = (res as any)?.data || res || {};
    stock.value = payload.stock || data.record || {};
    totalAvailable.value = Number(payload.totalAvailable ?? payload.stock?.availableQty ?? 0);
    totalReceived.value = Number(payload.totalReceived ?? payload.stock?.receivedQty ?? 0);
    totalLock.value = Number(payload.totalLock ?? payload.stock?.lockQty ?? 0);
    allInboundList.value = Array.isArray(payload.inboundList) ? payload.inboundList : [];
    allOutboundList.value = Array.isArray(payload.outboundList) ? payload.outboundList : [];
    allPoList.value = Array.isArray(payload.poList) ? payload.poList : [];
  } catch (e: any) {
    createMessage.error(e?.message || '加载商品详情失败');
    closePopup();
  } finally {
    changeLoading(false);
  }
}

function scrollTo(key: string) {
  activeTab.value = key;
  const tab = DETAIL_TABS.find((t) => t.key === key);
  nextTick(() => {
    document.getElementById(tab?.sec || '')?.scrollIntoView({ behavior: 'smooth', block: 'start' });
  });
}

function onInSearch() {
  inQuery.currentPage = 1;
}
function onInReset() {
  inQuery.keyword = '';
  inQuery.changeType = '';
  inQuery.currentPage = 1;
}
function onInPage(page: number, pageSize: number) {
  if (pageSize !== inQuery.pageSize) {
    inQuery.pageSize = pageSize;
    inQuery.currentPage = 1;
  } else {
    inQuery.currentPage = page;
  }
}

function onPoSearch() {
  poQuery.currentPage = 1;
}
function onPoReset() {
  poQuery.keyword = '';
  poQuery.currentPage = 1;
}
function onPoPage(page: number, pageSize: number) {
  if (pageSize !== poQuery.pageSize) {
    poQuery.pageSize = pageSize;
    poQuery.currentPage = 1;
  } else {
    poQuery.currentPage = page;
  }
}

function onOutSearch() {
  outQuery.currentPage = 1;
}
function onOutReset() {
  outQuery.keyword = '';
  outQuery.changeType = '';
  outQuery.currentPage = 1;
}
function onOutPage(page: number, pageSize: number) {
  if (pageSize !== outQuery.pageSize) {
    outQuery.pageSize = pageSize;
    outQuery.currentPage = 1;
  } else {
    outQuery.currentPage = page;
  }
}

function rowIndex(page: number, size: number, i: number) {
  return (page - 1) * size + i + 1;
}
</script>

<template>
  <BasicPopup
    class="full-popup"
    v-bind="$attrs"
    @register="registerPopup"
    @open-change="onPopupOpenChange"
    :title="title"
    :show-ok-btn="false"
    destroy-on-close
  >
    <div class="kcg-detail">
      <div class="kcg-shell">
        <aside class="kcg-nav">
          <div class="kcg-nav-label">页面分区</div>
          <button
            v-for="(tab, i) in DETAIL_TABS"
            :key="tab.key"
            type="button"
            class="kcg-step"
            :class="{ on: activeTab === tab.key }"
            @click="scrollTo(tab.key)"
          >
            <span class="no">{{ i + 1 }}</span>{{ tab.label }}
          </button>
        </aside>

        <div class="kcg-body">
          <section id="s-overview" class="kcg-card" @mouseenter="activeTab = 'overview'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">库存概览</div>
              <div class="kcg-sec-hint">头程确认入库后入账</div>
            </div>
            <div class="prod-row">
              <div class="prod-thumb">
                <img v-if="thumbUrl" :src="thumbUrl" alt="" />
                <i v-else>{{ initials }}</i>
              </div>
              <div class="prod-main">
                <div class="prod-title">{{ stock.productName || '-' }}</div>
                <div class="prod-sub">
                  SKU {{ stock.skuCode || stock.productId || '-' }}
                  · {{ stock.brand || '无品牌' }}
                  · {{ stock.warehouseName || stock.warehouseCode || '-' }}
                </div>
                <div class="prod-meta">
                  <span>商品 ID：{{ stock.productId || '-' }}</span>
                  <span>仓库编码：{{ stock.warehouseCode || '-' }}</span>
                  <span v-if="stock.barcode">条码：{{ stock.barcode }}</span>
                  <span v-if="stock.specModel">规格：{{ stock.specModel }}</span>
                </div>
              </div>
            </div>
            <div class="kpi-grid">
              <button type="button" class="kpi" @click="openKpi('available')">
                <label>总可用库存 <span class="kpi-link">查看明细 ›</span></label>
                <b>{{ qtyText(totalAvailable) }}</b>
              </button>
              <button type="button" class="kpi" @click="openKpi('lock')">
                <label>锁定中 <span class="kpi-link">查看明细 ›</span></label>
                <b class="warn">{{ qtyText(totalLock) }}</b>
              </button>
              <button type="button" class="kpi" @click="openKpi('received')">
                <label>累计到货 <span class="kpi-link">查看明细 ›</span></label>
                <b>{{ qtyText(totalReceived) }}</b>
              </button>
              <button type="button" class="kpi" @click="openKpi('inbound')">
                <label>入库流水 <span class="kpi-link">查看明细 ›</span></label>
                <b>{{ allInboundList.length }}</b>
              </button>
            </div>
          </section>

          <section id="s-po" class="kcg-card" @mouseenter="activeTab = 'po'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">采购单追溯</div>
              <div class="kcg-sec-hint">共 {{ allPoList.length }} 条 · 筛选后 {{ poTotal }} 条</div>
            </div>
            <div class="sec-toolbar">
              <a-input
                v-model:value="poQuery.keyword"
                allow-clear
                placeholder="搜索采购单号"
                style="width: 240px"
                @press-enter="onPoSearch"
              >
                <template #prefix><SearchOutlined /></template>
              </a-input>
              <a-button type="primary" @click="onPoSearch">查询</a-button>
              <a-button @click="onPoReset">重置</a-button>
            </div>
            <ATable
              class="kcg-list-table"
              :columns="poColumns"
              :data-source="pagedPoList"
              :pagination="false"
              :row-key="(r: any) => r.poNo || r.id"
              size="middle"
              bordered
              :locale="{ emptyText: '暂无采购单入库记录' }"
            >
              <template #bodyCell="{ column, record, index }">
                <template v-if="column.key === 'index'">
                  <span class="gray">{{ rowIndex(poQuery.currentPage, poQuery.pageSize, index) }}</span>
                </template>
                <template v-else-if="column.key === 'receivedQty'">{{ qtyText(record.receivedQty) }}</template>
                <template v-else-if="column.key === 'remainQty'">
                  <span class="price">{{ qtyText(record.remainQty) }}</span>
                </template>
                <template v-else-if="column.key === 'receiveTime'">{{ formatTime(record.receiveTime) }}</template>
              </template>
            </ATable>
            <div class="sec-pager">
              <span class="gray">本页 {{ pagedPoList.length }} 条</span>
              <Pagination
                v-model:current="poQuery.currentPage"
                v-model:page-size="poQuery.pageSize"
                :total="poTotal"
                :show-size-changer="true"
                :show-quick-jumper="true"
                :page-size-options="['10', '20', '50']"
                size="small"
                @change="onPoPage"
              />
            </div>
          </section>

          <section id="s-outbound" class="kcg-card" @mouseenter="activeTab = 'outbound'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">出库 / 锁定明细</div>
              <div class="kcg-sec-hint">共 {{ allOutboundList.length }} 条 · 筛选后 {{ outboundTotal }} 条</div>
            </div>
            <div v-if="outboundMessage" class="tip">{{ outboundMessage }}</div>
            <div class="sec-toolbar">
              <a-input
                v-model:value="outQuery.keyword"
                allow-clear
                placeholder="业务单号 / 备注 / 类型"
                style="width: 240px"
                @press-enter="onOutSearch"
              >
                <template #prefix><SearchOutlined /></template>
              </a-input>
              <a-select
                v-model:value="outQuery.changeType"
                style="width: 150px"
                :options="OUTBOUND_TYPE_OPTIONS"
                @change="onOutSearch"
              />
              <a-button type="primary" @click="onOutSearch">查询</a-button>
              <a-button @click="onOutReset">重置</a-button>
            </div>
            <ATable
              class="kcg-list-table"
              :columns="outboundColumns"
              :data-source="pagedOutboundList"
              :pagination="false"
              :row-key="(r: any, i: number) => r.id || `${r.bizNo}-${r.creatorTime}-${i}`"
              size="middle"
              bordered
              :locale="{ emptyText: '暂无出库/锁定记录' }"
            >
              <template #bodyCell="{ column, record, index }">
                <template v-if="column.key === 'index'">
                  <span class="gray">{{ rowIndex(outQuery.currentPage, outQuery.pageSize, index) }}</span>
                </template>
                <template v-else-if="column.key === 'changeType'">
                  <span class="kcg-tag" :class="record.changeType">{{ outboundTypeLabel[record.changeType] || record.changeType }}</span>
                </template>
                <template v-else-if="column.key === 'changeQty'">{{ qtyText(record.changeQty) }}</template>
                <template v-else-if="column.key === 'afterQty'">
                  <span class="price">{{ qtyText(record.afterQty) }}</span>
                </template>
                <template v-else-if="column.key === 'creatorTime'">{{ formatTime(record.creatorTime) }}</template>
              </template>
            </ATable>
            <div class="sec-pager">
              <span class="gray">本页 {{ pagedOutboundList.length }} 条</span>
              <Pagination
                v-model:current="outQuery.currentPage"
                v-model:page-size="outQuery.pageSize"
                :total="outboundTotal"
                :show-size-changer="true"
                :show-quick-jumper="true"
                :page-size-options="['10', '20', '50']"
                size="small"
                @change="onOutPage"
              />
            </div>
          </section>

          <section id="s-inbound" class="kcg-card" @mouseenter="activeTab = 'inbound'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">入库流水（头程 / 采购）</div>
              <div class="kcg-sec-hint">共 {{ allInboundList.length }} 条 · 筛选后 {{ inboundTotal }} 条</div>
            </div>
            <div class="sec-toolbar">
              <a-input
                v-model:value="inQuery.keyword"
                allow-clear
                placeholder="业务单号 / 备注 / 类型"
                style="width: 240px"
                @press-enter="onInSearch"
              >
                <template #prefix><SearchOutlined /></template>
              </a-input>
              <a-select
                v-model:value="inQuery.changeType"
                style="width: 150px"
                :options="INBOUND_TYPE_OPTIONS"
                @change="onInSearch"
              />
              <a-button type="primary" @click="onInSearch">查询</a-button>
              <a-button @click="onInReset">重置</a-button>
            </div>
            <ATable
              class="kcg-list-table"
              :columns="inboundColumns"
              :data-source="pagedInboundList"
              :pagination="false"
              :row-key="(r: any, i: number) => r.id || `${r.bizNo}-${r.creatorTime}-${i}`"
              size="middle"
              bordered
              :locale="{ emptyText: '暂无入库记录' }"
            >
              <template #bodyCell="{ column, record, index }">
                <template v-if="column.key === 'index'">
                  <span class="gray">{{ rowIndex(inQuery.currentPage, inQuery.pageSize, index) }}</span>
                </template>
                <template v-else-if="column.key === 'changeType'">
                  <span class="kcg-tag">{{ inboundTypeLabel[record.changeType] || record.changeType }}</span>
                </template>
                <template v-else-if="column.key === 'changeQty'">
                  <span class="price">{{ qtyText(record.changeQty) }}</span>
                </template>
                <template v-else-if="column.key === 'afterQty'">{{ qtyText(record.afterQty) }}</template>
                <template v-else-if="column.key === 'creatorTime'">{{ formatTime(record.creatorTime) }}</template>
              </template>
            </ATable>
            <div class="sec-pager">
              <span class="gray">本页 {{ pagedInboundList.length }} 条</span>
              <Pagination
                v-model:current="inQuery.currentPage"
                v-model:page-size="inQuery.pageSize"
                :total="inboundTotal"
                :show-size-changer="true"
                :show-quick-jumper="true"
                :page-size-options="['10', '20', '50']"
                size="small"
                @change="onInPage"
              />
            </div>
          </section>
        </div>
      </div>
    </div>

    <Modal
      v-model:open="kpiModal.open"
      :title="kpiModal.title"
      :footer="null"
      :width="920"
      :z-index="1100"
      centered
      destroy-on-close
    >
      <div class="kpi-modal">
        <div class="kpi-modal-desc">{{ kpiModal.desc }}</div>

        <!-- 明细汇总对账 -->
        <div v-if="kpiSummary.kind === 'available'" class="kpi-sum">
          <span>采购单剩余 <b>{{ qtyText(kpiSummary.poRemain) }}</b></span>
          <i>−</i>
          <span>锁定中 <b class="warn">{{ qtyText(kpiSummary.lock) }}</b></span>
          <i>−</i>
          <span>已出库 <b>{{ qtyText(kpiSummary.outbound) }}</b></span>
          <i>=</i>
          <span>当前可用 <b class="ok">{{ qtyText(kpiSummary.available) }}</b></span>
          <em v-if="Math.abs(kpiSummary.diff) > 0.001" class="mismatch">
            （流水与库存记录差 {{ qtyText(kpiSummary.diff) }}，含手工调整/历史数据差异）
          </em>
        </div>
        <div v-else-if="kpiSummary.kind === 'received'" class="kpi-sum">
          <span>明细合计 <b>{{ qtyText(kpiSummary.inboundSum) }}</b></span>
          <i>=</i>
          <span>累计到货 <b class="ok">{{ qtyText(kpiSummary.received) }}</b></span>
          <span class="gray">（{{ kpiSummary.count }} 条入库流水）</span>
          <em v-if="Math.abs(kpiSummary.diff) > 0.001" class="mismatch">
            （差 {{ qtyText(kpiSummary.diff) }}，历史数据可能存在差异）
          </em>
        </div>
        <div v-else-if="kpiSummary.kind === 'inbound'" class="kpi-sum">
          <span>入库合计 <b>{{ qtyText(kpiSummary.inboundSum) }}</b></span>
          <span class="gray">（{{ kpiSummary.count }} 条入库流水）</span>
        </div>
        <div v-else class="kpi-sum">
          <span>累计锁定 <b>{{ qtyText(kpiSummary.lockSum) }}</b></span>
          <i>−</i>
          <span>解锁 <b>{{ qtyText(kpiSummary.unlockSum) }}</b></span>
          <i>−</i>
          <span>已出库 <b>{{ qtyText(kpiSummary.outboundSum) }}</b></span>
          <i>=</i>
          <span>当前锁定 <b class="warn">{{ qtyText(kpiSummary.lock) }}</b></span>
          <em v-if="Math.abs(kpiSummary.diff) > 0.001" class="mismatch">
            （差 {{ qtyText(kpiSummary.diff) }}，含手工调整/历史数据差异）
          </em>
        </div>

        <ATable
          class="kcg-list-table kpi-detail-table"
          :key="kpiModal.mode"
          :columns="kpiColumns"
          :data-source="kpiRows"
          :pagination="kpiPagination"
          :row-key="(r: any) => r.__key"
          :custom-row="(row: any) => ({ onClick: () => openRowDetail(row), style: { cursor: 'pointer' } })"
          size="small"
          bordered
          :scroll="{ y: 420 }"
          :locale="{ emptyText: '暂无明细数据' }"
        />
        <div class="kpi-modal-tip">点击任意一行可查看该单据的具体信息</div>
      </div>
    </Modal>

    <!-- 单条记录详情（下钻） -->
    <Modal
      v-model:open="kpiDetail.open"
      title="记录详情"
      :footer="null"
      :width="560"
      :z-index="1200"
      centered
    >
      <div class="rec-grid">
        <template v-if="kpiDetail.mode === 'available'">
          <div class="rec-row"><label>采购单号</label><span>{{ kpiDetail.raw.poNo || '-' }}</span></div>
          <div class="rec-row"><label>入库数量</label><span>{{ qtyText(kpiDetail.raw.receivedQty) }}</span></div>
          <div class="rec-row"><label>剩余库存</label><span class="strong">{{ qtyText(kpiDetail.raw.remainQty) }}</span></div>
          <div class="rec-row"><label>最近变动</label><span>{{ formatTime(kpiDetail.raw.receiveTime) }}</span></div>
          <div class="rec-row"><label>业务ID</label><span>{{ kpiDetail.raw.poId || '-' }}</span></div>
        </template>
        <template v-else>
          <div class="rec-row"><label>类型</label><span>{{ kpiDetail.typeLabel || kpiDetail.raw.changeType || '-' }}</span></div>
          <div class="rec-row"><label>变动数量</label><span class="strong">{{ qtyText(kpiDetail.raw.changeQty) }}</span></div>
          <div class="rec-row"><label>变动前可用</label><span>{{ qtyText(kpiDetail.raw.beforeQty) }}</span></div>
          <div class="rec-row"><label>变动后可用</label><span>{{ qtyText(kpiDetail.raw.afterQty) }}</span></div>
          <div class="rec-row"><label>业务单号</label><span>{{ kpiDetail.raw.bizNo || '-' }}</span></div>
          <div class="rec-row"><label>业务ID</label><span>{{ kpiDetail.raw.bizId || '-' }}</span></div>
          <div class="rec-row"><label>备注</label><span>{{ kpiDetail.raw.remark || '-' }}</span></div>
          <div class="rec-row"><label>时间</label><span>{{ formatTime(kpiDetail.raw.creatorTime) }}</span></div>
        </template>
      </div>
    </Modal>
  </BasicPopup>
</template>

<style scoped lang="scss">
$purple: #6d5ef0;
$purple-soft: #efeafb;
$purple-border: #e3ddf7;
$bg: #f4f2fb;

.kcg-detail { background: $bg; padding: 16px 18px 24px; min-height: 100%; }
.kcg-shell { display: grid; grid-template-columns: 190px 1fr; gap: 14px; align-items: start; }
.kcg-nav {
  background: #fff; border: 1px solid $purple-border; border-radius: 10px; padding: 14px 12px;
  position: sticky; top: 0; max-height: calc(100vh - 160px); overflow-y: auto;
}
.kcg-nav-label { font-size: 12px; color: #a5a3b8; padding: 2px 8px 10px; font-weight: 600; }
.kcg-step {
  width: 100%; display: flex; align-items: center; gap: 8px; padding: 9px 10px; border: 0;
  border-radius: 7px; background: transparent; color: #52657d; font-size: 13px; font-weight: 600;
  cursor: pointer; text-align: left;
}
.kcg-step .no {
  width: 18px; height: 18px; border-radius: 50%; border: 1px solid #c3ccda; color: #a5a3b8;
  font-size: 11px; display: inline-flex; align-items: center; justify-content: center; flex-shrink: 0;
}
.kcg-step.on { background: $purple-soft; color: $purple; }
.kcg-step.on .no { background: $purple; border-color: $purple; color: #fff; }
.kcg-body { min-width: 0; }

.kcg-card {
  background: #fff; border: 1px solid $purple-border; border-radius: 12px;
  padding: 18px 20px; margin-bottom: 14px;
}
.kcg-sec-head { display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 16px; gap: 12px; }
.kcg-sec-title {
  display: flex; align-items: center; gap: 8px; font-size: 15px; font-weight: 700; color: #2f2b3d;
  &::before { content: ""; width: 3px; height: 15px; background: $purple; border-radius: 2px; }
}
.kcg-sec-hint { font-size: 11.5px; color: #a5a3b8; }

.prod-row { display: flex; gap: 16px; align-items: flex-start; margin-bottom: 16px; }
.prod-thumb {
  width: 80px; height: 80px; border-radius: 16px; overflow: hidden; flex-shrink: 0;
  background: linear-gradient(135deg, #7b6cf0, #a855f7); color: #fff; font-size: 22px; font-weight: 800;
  display: grid; place-items: center;
}
.prod-thumb img { width: 100%; height: 100%; object-fit: cover; }
.prod-thumb i { font-style: normal; }
.prod-main { min-width: 0; flex: 1; }
.prod-title { font-size: 20px; font-weight: 800; color: #2f2b3d; }
.prod-sub { color: #8d8aa3; font-size: 13px; margin-top: 4px; }
.prod-meta {
  display: flex; flex-wrap: wrap; gap: 8px 16px; margin-top: 10px;
  font-size: 12px; color: #52657d;
}

.kpi-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 12px; }
.kpi {
  display: block; width: 100%; text-align: left; cursor: pointer; font: inherit;
  background: #f7f9fc; border: 1px solid #efeafb; border-radius: 10px; padding: 14px 16px;
  transition: border-color 0.15s, box-shadow 0.15s, background 0.15s;
  label { display: flex; align-items: center; justify-content: space-between; gap: 6px;
    font-size: 12px; color: #8d8aa3; margin-bottom: 6px; }
  b { font-size: 22px; color: $purple; font-weight: 800; }
  b.warn { color: #e67e22; }
  &:hover { background: #f1edfd; border-color: #c9bff5; box-shadow: 0 4px 14px rgba(109, 94, 240, 0.14); }
}
.kpi-link { font-size: 11px; color: $purple; font-weight: 600; opacity: 0.75; }
.kpi:hover .kpi-link { opacity: 1; }
.kpi-modal-desc {
  margin-bottom: 12px; padding: 8px 12px; background: #f1edfd; border-radius: 8px;
  color: #52657d; font-size: 13px;
}
.kpi-sum {
  display: flex; flex-wrap: wrap; align-items: center; gap: 8px; margin-bottom: 12px;
  padding: 10px 12px; background: #f7f9fc; border: 1px solid #efeafb; border-radius: 8px;
  font-size: 13px; color: #52657d;
  span { display: inline-flex; align-items: baseline; gap: 4px; }
  b { font-size: 16px; color: #2f2b3d; font-weight: 800; }
  b.warn { color: #e67e22; }
  b.ok { color: #15803d; }
  i { font-style: normal; color: #a5a3b8; font-weight: 700; }
  .gray { color: #a5a3b8; font-size: 12px; }
  .mismatch { width: 100%; font-style: normal; font-size: 12px; color: #e67e22; }
}
.kpi-modal-tip { margin-top: 8px; font-size: 12px; color: #a5a3b8; }
:deep(.kpi-detail-table .ant-table-tbody > tr:hover > td) { background: #f1edfd !important; }
.rec-grid { display: flex; flex-direction: column; }
.rec-row {
  display: grid; grid-template-columns: 120px 1fr; gap: 10px; padding: 9px 4px;
  border-bottom: 1px dashed #efeafb; font-size: 13px;
  label { color: #8d8aa3; }
  span { color: #2f2b3d; word-break: break-all; }
  .strong { font-weight: 700; color: $purple; }
}

.sec-toolbar { display: flex; flex-wrap: wrap; gap: 8px; align-items: center; margin-bottom: 12px; }
.sec-pager {
  display: flex; justify-content: space-between; align-items: center; gap: 12px;
  margin-top: 12px; padding-top: 10px; border-top: 1px solid #efeafb; flex-wrap: wrap;
}
.gray { color: #a5a3b8; font-size: 12px; }
.price { color: $purple; font-weight: 700; }
.kcg-tag {
  display: inline-flex; align-items: center; min-height: 24px; padding: 2px 8px;
  border-radius: 6px; font-weight: 700; font-size: 12px;
  background: rgba(109, 94, 240, 0.12); color: $purple;
}
.kcg-tag.lock { background: rgba(230, 126, 34, 0.12); color: #e67e22; }
.kcg-tag.unlock { background: rgba(21, 128, 61, 0.12); color: #15803d; }
.kcg-tag.outbound { background: rgba(37, 99, 235, 0.12); color: #2563eb; }
.kcg-tag.return_loss { background: rgba(220, 38, 38, 0.12); color: #dc2626; }
.tip {
  margin-bottom: 10px; padding: 8px 12px; background: #fff7e6; border: 1px solid #ffe0a3;
  border-radius: 8px; font-size: 12px; color: #b26a00;
}

:deep(.kcg-list-table .ant-table-thead > tr > th) {
  background: #f7f9fc !important; color: #4b5563; font-weight: 600; font-size: 12.5px; text-align: center;
}
:deep(.kcg-list-table .ant-table-tbody > tr > td) {
  font-size: 12.5px; vertical-align: middle;
}

@media (max-width: 1100px) {
  .kcg-shell { grid-template-columns: 1fr; }
  .kcg-nav { position: static; display: flex; flex-wrap: wrap; gap: 6px; max-height: none; }
  .kcg-nav-label { width: 100%; }
  .kpi-grid { grid-template-columns: repeat(2, 1fr); }
}
</style>

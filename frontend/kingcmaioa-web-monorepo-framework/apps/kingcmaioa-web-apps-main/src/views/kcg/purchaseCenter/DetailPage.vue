<script lang="ts" setup>
import { computed, onMounted, ref } from 'vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import {
  approvePass,
  getInfo,
  invalidate,
  markArrive,
  markShip,
  submitApprove,
} from '#/api/kcg/purchaseCenter';
import ReceiveModal from './ReceiveModal.vue';
import {
  DEMAND_TYPE_OPTIONS,
  LOG_TYPE_LABELS,
  PO_SCENE_OPTIONS,
  PURCHASE_TYPE_OPTIONS,
  SOURCE_TYPE_OPTIONS,
  displayStatus,
  labelOf,
  money,
} from './helper/options';
import { printPurchaseOrder } from './helper/printOrder';

const props = defineProps<{ id: string; record?: Recordable }>();
const emit = defineEmits(['back', 'replenish', 'changed', 'reload']);
const { createMessage, createConfirm } = useMessage();
const acting = ref(false);

const info = ref<Recordable>({});
const tableItem = ref<Recordable[]>([]);
const tableStore = ref<Recordable[]>([]);
const tablePay = ref<Recordable[]>([]);
const tableAttach = ref<Recordable[]>([]);
const tableLog = ref<Recordable[]>([]);

const title = computed(() => (info.value.poNo ? `采购单详情 · ${info.value.poNo}` : '采购单详情'));
const pendingPay = computed(() => {
  const total = Number(info.value.totalAmount || 0);
  const paid = Number(info.value.paidAmount || 0);
  return Math.max(0, total - paid);
});
const storeSummary = computed(() => ({
  stores: tableStore.value.length,
  sos: new Set(tableStore.value.map((r) => r.relatedSoNo).filter(Boolean)).size,
  qty: tableStore.value.reduce((s, r) => s + Number(r.demandQty || 0), 0),
}));

const feeRows = computed(() => [
  { label: '货款', value: info.value.goodsAmount ?? info.value.totalAmount },
  { label: '供应商折扣', value: info.value.supplierDiscount, neg: true },
  { label: '国内提货费', value: info.value.domesticPickupFee },
  { label: '国内运费', value: info.value.domesticShipFee },
  { label: '预估头程费', value: info.value.firstLegFee },
  { label: '保险报关费', value: info.value.insuranceFee },
  { label: '其他费用', value: info.value.otherFee },
]);

const logisticsSteps = [
  { key: 'ready', label: '供应商备货' },
  { key: 'ship', label: '已发货' },
  { key: 'depart', label: '已开船' },
  { key: 'arrive', label: '到港' },
  { key: 'inbound', label: '入库' },
];

function fmt(val: any, withTime = false) {
  if (val == null || val === '') return '—';
  const d = dayjs(val);
  if (!d.isValid()) return String(val);
  return withTime ? d.format('YYYY-MM-DD HH:mm') : d.format('YYYY-MM-DD');
}

function payStatusLabel() {
  const st = info.value.payStatus;
  if (st === 'paid') return '已付款';
  if (st === 'partial' || pendingPay.value > 0 && Number(info.value.paidAmount || 0) > 0) return '部分付款';
  return '未付款';
}

async function init(data: Recordable) {
  info.value = { ...(data?.record || {}) };
  tableItem.value = [];
  tableStore.value = [];
  tablePay.value = [];
  tableAttach.value = [];
  tableLog.value = [];
  const id = data?.id || info.value.id;
  if (!id) return;
  try {
    const res = await getInfo(id);
    const detail = res?.data || res || {};
    info.value = { ...info.value, ...detail, id: detail.id || id };
    tableItem.value = detail.tableItem || [];
    tableStore.value = detail.tableStore || [];
    tablePay.value = detail.tablePay || [];
    tableAttach.value = detail.tableAttach || [];
    tableLog.value = detail.tableLog || [];
  } catch (e: any) {
    createMessage.error(e?.message || '加载详情失败');
  }
}

/** 查看页展示「订单补货」：已关闭除外（后端补货不限制原单状态） */
const canReplenish = computed(() => {
  const id = info.value.id || info.value.f_id;
  const st = String(info.value.poStatus || '');
  return !!id && st !== 'closed';
});

async function reloadDetail() {
  const id = info.value.id;
  if (!id) return;
  const res = await getInfo(id);
  const detail = res?.data || res || {};
  info.value = { ...info.value, ...detail, id: detail.id || id };
  tableItem.value = detail.tableItem || [];
  tableStore.value = detail.tableStore || [];
  tablePay.value = detail.tablePay || [];
  tableAttach.value = detail.tableAttach || [];
  tableLog.value = detail.tableLog || [];
  emit('changed', { id, ...info.value });
}

function runAction(title: string, content: string, api: () => Promise<any>, okMsg: string) {
  createConfirm({
    iconType: 'warning',
    title,
    content,
    onOk: async () => {
      acting.value = true;
      try {
        await api();
        createMessage.success(okMsg);
        await reloadDetail();
      } catch (e: any) {
        createMessage.error(e?.message || '操作失败');
        throw e;
      } finally {
        acting.value = false;
      }
    },
  });
}

function onReplenish() {
  if (!canReplenish.value) {
    createMessage.warning('已关闭订单不可补货');
    return;
  }
  emit('replenish', { id: info.value.id || info.value.f_id, ...info.value });
}

function printPayload() {
  return {
    info: info.value,
    items: tableItem.value,
    stores: tableStore.value,
    pays: tablePay.value,
    attaches: tableAttach.value,
    logs: tableLog.value,
  };
}

function onExport() {
  printPurchaseOrder(printPayload(), { pdf: true });
  createMessage.info('已打开打印窗口，选择「另存为 PDF」即可导出');
}

function onPrint() {
  printPurchaseOrder(printPayload());
}

function onViewLogistics() {
  const el = document.getElementById('pc-logistics');
  el?.scrollIntoView({ behavior: 'smooth' });
}

function onSubmit() {
  runAction('提交审批', `确认提交 ${info.value.poNo || ''}？`, () => submitApprove(info.value.id), '已提交审批');
}
function onApprove() {
  runAction('审批通过', `确认通过 ${info.value.poNo || ''}？`, () => approvePass(info.value.id), '审批通过');
}
function onInvalidate() {
  runAction('作废', `确认作废 ${info.value.poNo || ''}？`, () => invalidate(info.value.id), '已作废');
}
function onShip() {
  runAction('确认发货', '状态将变为运输中', () => markShip(info.value.id), '已确认发货');
}
function onArrive() {
  runAction('确认到仓', '状态将变为待收货', () => markArrive(info.value.id), '已确认到仓');
}
const receiveRef = ref<{ openReceiveModal: (row: Recordable) => void }>();
function onReceive() {
  receiveRef.value?.openReceiveModal(info.value);
}
async function onReceiveDone() {
  await reloadDetail();
  emit('changed');
  emit('reload');
}

onMounted(() => init({ id: props.id, record: props.record || {} }));
</script>

<template>
  <div class="pc-subpage">
    <div class="pc-subpage-bar">
      <a-button @click="emit('back')">返回</a-button>
      <span class="pc-subpage-title">采购单详情</span>
    </div>
    <div class="pd">
      <div class="pd-scroll">
      <div class="pd-head">
        <div>
          <div class="pd-po-row">
            <span class="pd-po">{{ info.poNo || '—' }}</span>
            <a-tag color="purple">{{ labelOf(PURCHASE_TYPE_OPTIONS, info.purchaseType) }}</a-tag>
            <a-tag>{{ labelOf(PO_SCENE_OPTIONS, info.poScene) }}</a-tag>
            <a-tag :color="displayStatus(info).color">{{ displayStatus(info).label }}</a-tag>
          </div>
          <div class="pd-meta">
            创建时间 {{ fmt(info.creatorTime, true) }}　更新时间 {{ fmt(info.lastModifyTime, true) }}
          </div>
        </div>
        <div class="pd-actions">
          <a-button @click="onExport">导出PDF</a-button>
          <a-button @click="onPrint">打印回单</a-button>
          <a-button v-if="canReplenish" type="primary" class="pd-green" :loading="acting" @click="onReplenish">
            + 订单补货
          </a-button>
        </div>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">采购基本信息</div>
        <div class="pd-grid5">
          <div><span class="k">采购单号</span><span class="v link">{{ info.poNo || '—' }}</span></div>
          <div><span class="k">采购场景</span><span class="v">{{ labelOf(PO_SCENE_OPTIONS, info.poScene) }}</span></div>
          <div><span class="k">来源单类型</span><span class="v">{{ labelOf(SOURCE_TYPE_OPTIONS, info.sourceType) }}</span></div>
          <div><span class="k">采购组织</span><span class="v">{{ info.poOrg || '—' }}</span></div>
          <div><span class="k">采购日期</span><span class="v">{{ fmt(info.orderDate) }}</span></div>
          <div><span class="k">币种</span><span class="v">{{ info.currency || 'CNY' }}</span></div>
          <div><span class="k">账期</span><span class="v">{{ info.payMethod || '—' }}</span></div>
          <div><span class="k">采购类型</span><span class="v">{{ labelOf(PURCHASE_TYPE_OPTIONS, info.purchaseType) }}</span></div>
          <div><span class="k">订单状态</span><span class="v"><a-tag :color="displayStatus(info).color">{{ displayStatus(info).label }}</a-tag></span></div>
          <div><span class="k">来源单号</span><span class="v link">{{ info.sourceNo || '—' }}</span></div>
          <div><span class="k">原采购单号</span><span class="v link">{{ info.originPoNo || '—' }}</span></div>
          <div><span class="k">采购专员</span><span class="v">{{ info.buyerName || '—' }}</span></div>
          <div><span class="k">目标仓库</span><span class="v">{{ info.warehouse || '—' }}</span></div>
          <div><span class="k">预计到货</span><span class="v">{{ fmt(info.expectArriveDate) }}</span></div>
          <div><span class="k">采购备注</span><span class="v">{{ info.remark || '—' }}</span></div>
        </div>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">供应商信息</div>
        <a-row :gutter="[12, 14]">
          <a-col :span="6"><span class="k">供应商编码</span><span class="v">{{ info.supplierCode || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">供应商名称</span><span class="v">{{ info.supplierName || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">合作状态</span><span class="v"><a-tag color="success">正常合作</a-tag></span></a-col>
          <a-col :span="6"><span class="k">合同附件</span><span class="v link">{{ info.contractNo || info.contractFiles || '—' }}</span></a-col>
        </a-row>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">关联业务与门店需求</div>
        <div class="pd-summary">
          <div class="tone-purple"><b>{{ storeSummary.stores }}</b><span>关联门店（家）</span></div>
          <div class="tone-green"><b>{{ storeSummary.sos }}</b><span>关联销售订单（张）</span></div>
          <div class="tone-orange"><b>{{ storeSummary.qty }}</b><span>需求总量（箱）</span></div>
        </div>
        <a-table
          size="small"
          row-key="id"
          :pagination="false"
          :data-source="tableStore"
          :columns="[
            { title: '客户/门店', dataIndex: 'storeName' },
            { title: '区域', dataIndex: 'storeRegion', width: 100 },
            { title: '需求类型', dataIndex: 'demandType', width: 110 },
            { title: '关联单号', dataIndex: 'relatedSoNo', width: 150 },
            { title: '需求数量', dataIndex: 'demandQty', width: 100 },
            { title: '计划分配仓', dataIndex: 'allocWarehouse', width: 140 },
            { title: '备注', dataIndex: 'lineRemark' },
          ]"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.dataIndex === 'storeName'">
              {{ record.customerName ? `${record.customerName} / ` : '' }}{{ record.storeName || '—' }}
            </template>
            <template v-else-if="column.dataIndex === 'demandType'">
              {{ labelOf(DEMAND_TYPE_OPTIONS, record.demandType) }}
            </template>
            <template v-else-if="column.dataIndex === 'relatedSoNo'">
              <span class="link">{{ record.relatedSoNo || '—' }}</span>
            </template>
          </template>
        </a-table>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">采购商品明细</div>
        <a-table
          size="small"
          row-key="id"
          :pagination="false"
          :scroll="{ x: 1100 }"
          :data-source="tableItem"
          :columns="[
            { title: 'SKU', dataIndex: 'skuCode', width: 110 },
            { title: 'UPC', dataIndex: 'upcCode', width: 110 },
            { title: '商品名称', dataIndex: 'productName', width: 140 },
            { title: '英文名', dataIndex: 'productNameEn', width: 120 },
            { title: '规格', dataIndex: 'specModel', width: 90 },
            { title: '单位', dataIndex: 'baseUnit', width: 60 },
            { title: '采购数量', dataIndex: 'qty', width: 90 },
            { title: '单价', dataIndex: 'unitPrice', width: 90 },
            { title: '税率', dataIndex: 'taxRate', width: 70 },
            { title: '含税金额', dataIndex: 'lineAmount', width: 100 },
            { title: '已收', dataIndex: 'receivedQty', width: 70 },
            { title: '目标仓', dataIndex: 'targetWarehouse', width: 110 },
          ]"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.dataIndex === 'unitPrice' || column.dataIndex === 'lineAmount'">
              {{ money(record[column.dataIndex]) }}
            </template>
            <template v-else-if="column.dataIndex === 'targetWarehouse'">
              {{ record.targetWarehouse || info.warehouse || '—' }}
            </template>
          </template>
        </a-table>
        <div class="pd-item-foot">
          共 {{ tableItem.length }} 种商品，数量 {{ info.totalQty || 0 }}，金额
          <b>{{ money(info.goodsAmount ?? info.totalAmount) }}</b>
        </div>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">价格与费用明细</div>
        <div class="pd-fee-grid">
          <div>
            <div v-for="row in feeRows.slice(0, 5)" :key="row.label" class="pd-fee-row">
              <span>{{ row.label }}</span>
              <span :class="{ neg: row.neg }">{{ row.neg && Number(row.value || 0) > 0 ? '-' : '' }}{{ money(row.value || 0) }}</span>
            </div>
          </div>
          <div>
            <div v-for="row in feeRows.slice(5)" :key="row.label" class="pd-fee-row">
              <span>{{ row.label }}</span>
              <span>{{ money(row.value || 0) }}</span>
            </div>
            <div class="pd-fee-total">
              <span>采购总额</span>
              <b>{{ money(info.totalAmount) }}</b>
            </div>
          </div>
          <div class="pd-fee-pay">
            <div class="pd-fee-row"><span>已付金额</span><b>{{ money(info.paidAmount) }}</b></div>
            <div class="pd-fee-row"><span>待付金额</span><b>{{ money(pendingPay) }}</b></div>
            <div class="pd-fee-row"><span>付款状态</span><a-tag color="orange">{{ payStatusLabel() }}</a-tag></div>
            <div class="pd-note">头程费用为预估值，结算后按实际成本更新。</div>
          </div>
        </div>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">付款记录</div>
        <a-table
          size="small"
          row-key="id"
          :pagination="false"
          :data-source="tablePay"
          :locale="{ emptyText: '暂无付款记录' }"
          :columns="[
            { title: '付款单号', dataIndex: 'payNo' },
            { title: '付款日期', dataIndex: 'payDate', width: 120 },
            { title: '类型', dataIndex: 'payType', width: 100 },
            { title: '金额', dataIndex: 'payAmount', width: 110 },
            { title: '币种', dataIndex: 'currency', width: 80 },
            { title: '方式', dataIndex: 'payMethod', width: 110 },
            { title: '状态', dataIndex: 'payStatus', width: 90 },
            { title: '凭证', dataIndex: 'voucherFile' },
          ]"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.dataIndex === 'payNo'"><span class="link">{{ record.payNo || '—' }}</span></template>
            <template v-else-if="column.dataIndex === 'payDate'">{{ fmt(record.payDate) }}</template>
            <template v-else-if="column.dataIndex === 'payAmount'">{{ money(record.payAmount) }}</template>
            <template v-else-if="column.dataIndex === 'payStatus'">
              <a-tag :color="record.payStatus === 'paid' ? 'success' : 'default'">{{ record.payStatus === 'paid' ? '已付款' : (record.payStatus || '—') }}</a-tag>
            </template>
          </template>
        </a-table>
      </div>

      <div id="pc-logistics" class="pd-card">
        <div class="pd-card-title">发货与头程物流</div>
        <a-row :gutter="[12, 14]">
          <a-col :span="6"><span class="k">发货状态</span><span class="v"><a-tag color="success">{{ info.shipStatus || '—' }}</a-tag></span></a-col>
          <a-col :span="6"><span class="k">当前节点</span><span class="v"><a-tag color="purple">{{ info.currentNode || '—' }}</a-tag></span></a-col>
          <a-col :span="6"><span class="k">供应商发货日</span><span class="v">{{ fmt(info.shipDate) }}</span></a-col>
          <a-col :span="6"><span class="k">国内运单</span><span class="v link">{{ info.domesticTrackingNo || info.trackingNo || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">承运商</span><span class="v">{{ info.carrier || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">头程单号</span><span class="v link">{{ info.firstLegNo || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">运输方式</span><span class="v">{{ info.shipMethod || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">起运/目的港</span><span class="v">{{ info.pol || '—' }} / {{ info.pod || '—' }}</span></a-col>
          <a-col :span="6"><span class="k">ETD</span><span class="v">{{ fmt(info.etd) }}</span></a-col>
          <a-col :span="6"><span class="k">ETA</span><span class="v">{{ fmt(info.eta) }}</span></a-col>
          <a-col :span="6"><span class="k">预计入库</span><span class="v">{{ fmt(info.estInboundDate) }}</span></a-col>
          <a-col :span="6"><span class="k">提单号</span><span class="v">{{ info.blNo || '—' }}</span></a-col>
        </a-row>
        <div class="pd-steps">
          <div
            v-for="(s, idx) in logisticsSteps"
            :key="s.key"
            class="pd-step"
            :class="{ done: idx < 2 && info.shipStatus, active: idx === 2 && info.shipStatus }"
          >
            <div class="dot" />
            <div class="pd-step-label">{{ s.label }}</div>
          </div>
        </div>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">收货与质检</div>
        <div class="pd-receive">
          <div class="pd-receive-left">
            <a-row :gutter="[12, 14]">
              <a-col :span="12"><span class="k">收货状态</span><span class="v"><a-tag color="orange">{{ info.receiveStatus || 'pending' }}</a-tag></span></a-col>
              <a-col :span="12"><span class="k">收货仓库</span><span class="v">{{ info.warehouse || '—' }}</span></a-col>
              <a-col :span="12"><span class="k">预计日期</span><span class="v">{{ fmt(info.estInboundDate || info.expectArriveDate) }}</span></a-col>
              <a-col :span="12"><span class="k">应收数量</span><span class="v">{{ info.expectQty ?? info.totalQty ?? 0 }}</span></a-col>
              <a-col :span="12"><span class="k">已收数量</span><span class="v">{{ info.receivedQtyTotal ?? 0 }}</span></a-col>
              <a-col :span="12"><span class="k">差异</span><span class="v">{{ info.diffQty ?? 0 }}</span></a-col>
              <a-col :span="12"><span class="k">质检状态</span><span class="v">{{ info.qcStatus || 'pending' }}</span></a-col>
              <a-col :span="12"><span class="k">质检说明</span><span class="v">{{ info.qcRemark || '无异常记录' }}</span></a-col>
            </a-row>
          </div>
          <div class="pd-receive-right">
            <div class="pd-receive-placeholder">仓库到货后将创建收货单，并登记批次/效期信息。</div>
          </div>
        </div>
      </div>

      <div class="pd-card">
        <div class="pd-card-title">审批记录</div>
        <a-steps progress-dot :current="Math.max(0, tableLog.length - 1)" size="small">
          <a-step
            v-for="log in tableLog"
            :key="log.id"
            :title="LOG_TYPE_LABELS[log.logType] || log.logType"
            :description="`${fmt(log.logDate, true)} ${log.logUser || ''} ${log.logRemark || ''}`"
          />
        </a-steps>
        <div v-if="!tableLog.length" class="pd-empty">暂无审批节点</div>
      </div>

      <div class="pd-card">
        <div class="pd-attach-grid">
          <div>
            <div class="pd-card-title">附件与备注</div>
            <a-table
              size="small"
              row-key="id"
              :pagination="false"
              :data-source="tableAttach"
              :locale="{ emptyText: '暂无附件' }"
              :columns="[
                { title: '文件名称', dataIndex: 'fileName' },
                { title: '文件类型', dataIndex: 'fileType', width: 90 },
                { title: '上传人', dataIndex: 'uploader', width: 90 },
                { title: '上传时间', dataIndex: 'uploadTime', width: 140 },
                { title: '操作', key: 'op', width: 110 },
              ]"
            >
              <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'uploadTime'">{{ fmt(record.uploadTime, true) }}</template>
                <template v-else-if="column.key === 'op'">
                  <template v-if="record.fileUrl">
                    <a :href="record.fileUrl" target="_blank">预览</a>
                    <a :href="record.fileUrl" target="_blank" style="margin-left: 8px">下载</a>
                  </template>
                  <span v-else>—</span>
                </template>
              </template>
            </a-table>
          </div>
          <div>
            <div class="pd-card-title">备注</div>
            <div class="pd-remark-box">{{ info.remark || '门店需求优先分配；到港后按门店计划转运。' }}</div>
          </div>
        </div>
      </div>
      </div>

      <div class="pd-bottom">
        <a-button @click="emit('back')">关闭</a-button>
        <div class="pd-bottom-right">
          <a-button v-if="info.poStatus === 'draft'" type="primary" class="pd-primary" :loading="acting" @click="onSubmit">
            提交审批
          </a-button>
          <a-button v-if="info.poStatus === 'approving'" type="primary" class="pd-primary" :loading="acting" @click="onApprove">
            审批通过
          </a-button>
          <a-button
            v-if="info.poStatus === 'draft' || info.poStatus === 'approving'"
            danger
            :loading="acting"
            @click="onInvalidate"
          >
            作废
          </a-button>
          <a-button v-if="info.poStatus === 'toShip'" type="primary" class="pd-primary" :loading="acting" @click="onShip">
            确认发货
          </a-button>
          <a-button
            v-if="info.poStatus === 'shipping' || info.poStatus === 'firstLeg'"
            type="primary"
            class="pd-primary"
            :loading="acting"
            @click="onArrive"
          >
            确认到仓
          </a-button>
          <a-button
            v-if="info.poStatus === 'toReceive' || info.poStatus === 'partial'"
            type="primary"
            class="pd-primary"
            :loading="acting"
            @click="onReceive"
          >
            确认收货
          </a-button>
          <a-button @click="onExport">导出PDF</a-button>
          <a-button @click="onPrint">打印采购单</a-button>
          <a-button @click="onViewLogistics">查看头程物流</a-button>
          <div v-if="canReplenish" class="pd-replenish">
            <a-button type="primary" class="pd-green" :loading="acting" @click="onReplenish">订单补货</a-button>
          </div>
        </div>
      </div>
    </div>
  </div>
  <ReceiveModal ref="receiveRef" @done="onReceiveDone" />
</template>

<style scoped>
.pd {
  --pc-primary: #7c6bf0;
  --pc-soft: #efeaff;
  --pc-border: #d9d0ff;
  background: #f5f6fa;
}
.pd-scroll {
  overflow: visible;
  padding: 4px 16px 28px;
}
.pd-head {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  margin-bottom: 12px;
  background: #fff;
  border: 1px solid #e8eaf0;
  border-radius: 8px;
  padding: 16px 18px;
}
.pd-po-row {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px;
}
.pd-po {
  font-size: 22px;
  font-weight: 700;
  color: var(--pc-primary);
  margin-right: 4px;
}
.pd-meta {
  margin-top: 8px;
  color: #9ca3af;
  font-size: 12px;
}
.pd-actions {
  display: flex;
  gap: 8px;
  flex-shrink: 0;
}
.pd-green {
  background: #16a34a !important;
  border-color: #16a34a !important;
}
.pd-primary {
  background: var(--pc-primary) !important;
  border-color: var(--pc-primary) !important;
}
.pd-card {
  background: #fff;
  border: 1px solid #e8eaf0;
  border-radius: 8px;
  padding: 16px 18px;
  margin-bottom: 12px;
}
.pd-card-title {
  font-weight: 700;
  margin-bottom: 14px;
  color: #1f2937;
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 15px;
}
.pd-card-title::before {
  content: '';
  width: 3px;
  height: 14px;
  background: var(--pc-primary);
  border-radius: 2px;
}
.pd-card :deep(.ant-table-thead > tr > th) {
  background: #f8f7fc !important;
}
.k {
  display: block;
  color: #9ca3af;
  font-size: 12px;
  margin-bottom: 4px;
}
.pd-grid5 {
  display: grid;
  grid-template-columns: repeat(5, minmax(0, 1fr));
  gap: 14px 12px;
}
.pd-grid5 .v {
  display: block;
  min-width: 0;
  overflow: hidden;
  text-overflow: ellipsis;
}
.v {
  color: #1f2937;
  font-size: 13px;
}
.link {
  color: var(--pc-primary);
}
.pd-summary {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 12px;
  margin-bottom: 14px;
}
.pd-summary > div {
  border-radius: 8px;
  padding: 12px 14px;
  display: flex;
  flex-direction: column;
  gap: 4px;
}
.pd-summary .tone-purple { background: #efeaff; border: 1px solid #d9d0ff; }
.pd-summary .tone-green { background: #ecfdf5; border: 1px solid #a7f3d0; }
.pd-summary .tone-orange { background: #fff7ed; border: 1px solid #fed7aa; }
.pd-summary b {
  font-size: 22px;
  line-height: 1.1;
}
.tone-purple b { color: #7c6bf0; }
.tone-green b { color: #16a34a; }
.tone-orange b { color: #ea580c; }
.pd-summary span {
  color: #6b7280;
  font-size: 12px;
}
.pd-item-foot {
  margin-top: 10px;
  color: #5b4db8;
  background: var(--pc-soft);
  border: 1px solid var(--pc-border);
  border-radius: 6px;
  padding: 8px 12px;
  font-size: 13px;
}
.pd-item-foot b {
  color: var(--pc-primary);
}
.pd-fee-grid {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  gap: 20px;
}
.pd-fee-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 7px 0;
  color: #4b5563;
  font-size: 13px;
}
.pd-fee-row .neg { color: #dc2626; }
.pd-fee-total {
  display: flex;
  justify-content: space-between;
  margin-top: 8px;
  padding-top: 10px;
  border-top: 1px solid #e5e7eb;
  font-size: 15px;
}
.pd-fee-total b {
  color: var(--pc-primary);
  font-size: 18px;
}
.pd-fee-pay {
  background: #fafafa;
  border: 1px solid #eee;
  border-radius: 8px;
  padding: 12px 14px;
}
.pd-note {
  margin-top: 8px;
  color: #9ca3af;
  font-size: 12px;
  line-height: 1.5;
}
.pd-steps {
  display: flex;
  gap: 0;
  margin-top: 20px;
  padding: 0 8px;
}
.pd-step {
  flex: 1;
  text-align: center;
  color: #9ca3af;
  font-size: 12px;
  position: relative;
}
.pd-step:not(:last-child)::after {
  content: '';
  position: absolute;
  top: 5px;
  left: 50%;
  width: 100%;
  height: 2px;
  background: #e5e7eb;
  z-index: 0;
}
.pd-step .dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: #d1d5db;
  margin: 0 auto 8px;
  position: relative;
  z-index: 1;
}
.pd-step.done { color: var(--pc-primary); }
.pd-step.done .dot { background: var(--pc-primary); }
.pd-step.done:not(:last-child)::after { background: var(--pc-primary); }
.pd-step.active { color: var(--pc-primary); font-weight: 600; }
.pd-step.active .dot {
  background: #fff;
  border: 3px solid var(--pc-primary);
  box-shadow: 0 0 0 3px rgba(124, 107, 240, 0.15);
}
.pd-receive {
  display: grid;
  grid-template-columns: 1.4fr 1fr;
  gap: 16px;
}
.pd-receive-right {
  min-height: 120px;
}
.pd-receive-placeholder {
  height: 100%;
  min-height: 120px;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  padding: 16px;
  background: #f9fafb;
  border: 1px dashed #d1d5db;
  border-radius: 8px;
  color: #6b7280;
  font-size: 13px;
}
.pd-attach-grid {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 16px;
}
.pd-remark-box {
  min-height: 140px;
  background: #fafafa;
  border: 1px solid #e8eaf0;
  border-radius: 8px;
  padding: 12px 14px;
  color: #374151;
  font-size: 13px;
  line-height: 1.6;
}
.pd-bottom {
  display: flex;
  gap: 8px;
  align-items: flex-start;
  justify-content: space-between;
  flex-wrap: wrap;
  flex-shrink: 0;
  background: #fff;
  padding: 12px 16px;
  border-top: 1px solid #e8eaf0;
  box-shadow: 0 -2px 8px rgba(15, 23, 42, 0.04);
}
.pd-bottom-right {
  display: flex;
  gap: 8px;
  align-items: flex-start;
  flex-wrap: wrap;
  justify-content: flex-end;
}
.pd-replenish {
  text-align: right;
}
.pd-empty {
  color: #9ca3af;
}
</style>

<style scoped>
.pc-subpage {
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  background: #f5f5f9;
  padding: 16px 16px 28px;
  -webkit-overflow-scrolling: touch;
}
.pc-subpage-bar { display: flex; align-items: center; gap: 12px; margin-bottom: 12px; }
.pc-subpage-title { font-size: 16px; font-weight: 600; }
</style>

<script lang="ts" setup>
import { kcgUi } from '#/locales/kcg-ui';
import { computed, onMounted, reactive, ref } from 'vue';
import {
  ArrowLeftOutlined,
  DeleteOutlined,
  InboxOutlined,
  PlusOutlined,
  SearchOutlined,
  ShoppingCartOutlined,
} from '@ant-design/icons-vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { createFirstMile, poOptions, productOptions } from '#/api/kcg/firstMile';
import { warehouseOptions } from '#/api/kcg/warehouseMgmt';
import { SHIP_METHOD_OPTIONS } from './helper/options';

defineOptions({ name: 'KcgFirstMileCreate' });
const emit = defineEmits(['back', 'done']);
const { createMessage } = useMessage();

const submitting = ref(false);
const domesticOpts = ref<{ label: string; value: string }[]>([]);
const overseasOpts = ref<{ label: string; value: string }[]>([]);
const allPoList = ref<Recordable[]>([]);
const selectedPoIds = ref<string[]>([]);
const draftPoIds = ref<string[]>([]);
const modalWarehouseCode = ref<string>('all');
const poLoading = ref(false);
const productPickList = ref<Recordable[]>([]);
const productKeyword = ref('');
const productLoading = ref(false);
const attachFileList = ref<any[]>([]);

const form = reactive({
  toWarehouseCode: undefined as string | undefined,
  shipMethod: undefined as string | undefined,
  packingRemark: '',
  logisticsRemark: '',
  blNo: '',
  forwarder: '',
  pol: '',
  pod: '',
  etd: undefined as string | undefined,
  eta: undefined as string | undefined,
});

const lines = ref<Recordable[]>([]);

const [registerPoModal, { openModal: openPoModal, closeModal: closePoModal }] = useModal();
const [registerProdModal, { openModal: openProdModal, closeModal: closeProdModal }] = useModal();

const warehouseNameMap = computed(() => {
  const map: Record<string, string> = {};
  for (const o of domesticOpts.value) map[o.value] = o.label;
  return map;
});

const lineColumns = [
  { title: 'SKU', dataIndex: 'skuCode', width: 130, ellipsis: true },
  { title: '商品名称', dataIndex: 'productName', width: 220, ellipsis: true },
  { title: '发货仓', dataIndex: 'warehouseName', width: 140, ellipsis: true },
  { title: '采购单', dataIndex: 'purchaseNo', width: 150, ellipsis: true },
  { title: '可用上限', key: 'max', width: 100, align: 'right' as const },
  { title: '发货数量', key: 'qty', width: 130 },
  { title: '操作', key: 'action', width: 72, align: 'center' as const },
];

const poTableColumns = [
  { title: '采购单号', dataIndex: 'poNo', width: 150 },
  { title: '供应商', dataIndex: 'supplierName' },
  { title: '可发商品', key: 'itemCount', width: 80 },
  { title: '涉及仓库', key: 'warehouses', width: 150 },
];

function mapOpts(res: any) {
  const arr = res?.data || res || [];
  return (Array.isArray(arr) ? arr : [])
    .map((x: any) => ({
      label: x.whName || x.label || x.name,
      value: x.whCode || x.code || x.value,
    }))
    .filter((x) => !!x.value);
}

function allWarehouseCodesParam() {
  return domesticOpts.value.map((x) => x.value).join(',') || 'all';
}

function poWarehouseCodes(po: Recordable): string[] {
  const codes = new Set<string>();
  for (const item of po.items || []) {
    if (item.warehouseCode) codes.add(item.warehouseCode);
  }
  return [...codes];
}

function poWarehouseLabels(po: Recordable): string {
  return poWarehouseCodes(po)
    .map((c) => warehouseNameMap.value[c] || c)
    .join('、') || '—';
}

const filteredPoList = computed(() => {
  const code = modalWarehouseCode.value;
  if (!code || code === 'all') return allPoList.value;
  return allPoList.value.filter((po) =>
    (po.items || []).some((it: any) => it.warehouseCode === code),
  );
});

const selectedPoSummary = computed(() =>
  allPoList.value.filter((p) => selectedPoIds.value.includes(p.id)),
);

const poRowSelection = computed(() => ({
  selectedRowKeys: draftPoIds.value,
  onChange: (keys: string[]) => {
    const visibleIds = new Set(filteredPoList.value.map((p) => p.id));
    const kept = draftPoIds.value.filter((id) => !visibleIds.has(id));
    draftPoIds.value = [...kept, ...keys];
  },
}));

function findOccupiedLine(productId: string, warehouseCode: string) {
  return lines.value.find(
    (l) => l.productId === productId && (l.fromWarehouseCode || '') === (warehouseCode || ''),
  );
}

function productPickBlocked(p: Recordable): { blocked: boolean; reason: string } {
  const hit = findOccupiedLine(p.productId, p.warehouseCode || '');
  if (!hit) return { blocked: false, reason: '' };
  if (hit.purchaseId) {
    return { blocked: true, reason: kcgUi('已在采购单 {0} 中', [hit.purchaseNo || '']) };
  }
  return { blocked: true, reason: kcgUi('已添加') };
}

const availablePickCount = computed(
  () => productPickList.value.filter((p) => !productPickBlocked(p).blocked).length,
);

async function loadWarehouses() {
  const [d, o] = await Promise.all([warehouseOptions('domestic'), warehouseOptions('overseas')]);
  domesticOpts.value = mapOpts(d);
  overseasOpts.value = mapOpts(o);
}

async function loadAllPoOptions() {
  poLoading.value = true;
  try {
    const res: any = await poOptions(allWarehouseCodesParam());
    allPoList.value = res?.data || res || [];
  } catch (e: any) {
    createMessage.error(e?.message || '加载采购单失败');
    allPoList.value = [];
  } finally {
    poLoading.value = false;
  }
}

async function openSelectPo() {
  modalWarehouseCode.value = 'all';
  draftPoIds.value = [...selectedPoIds.value];
  await loadAllPoOptions();
  openPoModal(true);
}

function onConfirmPo() {
  applyPoSelection(draftPoIds.value);
  closePoModal();
}

function applyPoSelection(ids: string[]) {
  selectedPoIds.value = [...ids];
  const idSet = new Set(ids);
  lines.value = lines.value.filter((l) => !l.purchaseId || idSet.has(l.purchaseId));
  for (const po of allPoList.value) {
    if (!idSet.has(po.id)) continue;
    for (const item of po.items || []) {
      const whCode = item.warehouseCode || '';
      const exists = lines.value.some(
        (l) =>
          l.purchaseId === po.id
          && l.productId === item.productId
          && l.fromWarehouseCode === whCode,
      );
      if (exists) continue;
      const maxQty = Math.max(0, Math.floor(Number(item.maxQty || 0)));
      if (maxQty < 1) continue;
      lines.value = lines.value.filter(
        (l) => !(!l.purchaseId && l.productId === item.productId && l.fromWarehouseCode === whCode),
      );
      lines.value.push({
        key: `${po.id}_${item.productId}_${whCode}`,
        productId: item.productId,
        skuCode: item.skuCode,
        productName: item.productName,
        purchaseId: po.id,
        purchaseNo: po.poNo,
        fromWarehouseCode: whCode,
        warehouseName: item.warehouseName || warehouseNameMap.value[whCode] || whCode,
        maxQty,
        qty: maxQty,
      });
    }
  }
}

function removeSelectedPo(poId: string) {
  applyPoSelection(selectedPoIds.value.filter((id) => id !== poId));
}

async function openAddProduct() {
  productKeyword.value = '';
  await searchProducts();
  openProdModal(true);
}

async function searchProducts() {
  productLoading.value = true;
  try {
    const res: any = await productOptions(allWarehouseCodesParam(), productKeyword.value);
    productPickList.value = res?.data || res || [];
  } catch (e: any) {
    createMessage.error(e?.message || '加载商品失败');
  } finally {
    productLoading.value = false;
  }
}

function addProduct(p: Recordable) {
  const block = productPickBlocked(p);
  if (block.blocked) {
    createMessage.warning(block.reason || '该商品不可再添加');
    return;
  }
  const whCode = p.warehouseCode || '';
  lines.value.push({
    key: `p_${p.productId}_${whCode}_${Date.now()}`,
    productId: p.productId,
    skuCode: p.skuCode,
    productName: p.productName,
    purchaseId: '',
    purchaseNo: '',
    fromWarehouseCode: whCode,
    warehouseName: p.warehouseName || warehouseNameMap.value[whCode] || whCode,
    maxQty: Math.max(0, Math.floor(Number(p.maxQty || p.availableQty || 0))),
    qty: Math.min(1, Math.max(0, Math.floor(Number(p.maxQty || p.availableQty || 0)))),
  });
  createMessage.success('已添加');
}

function removeLine(idx: number) {
  const removed = lines.value[idx];
  lines.value.splice(idx, 1);
  if (removed?.purchaseId) {
    const still = lines.value.some((l) => l.purchaseId === removed.purchaseId);
    if (!still) {
      selectedPoIds.value = selectedPoIds.value.filter((id) => id !== removed.purchaseId);
    }
  }
}

function toAttachList(files: any[]) {
  return (files || []).map((f: any) => ({
    fileName: f.name || f.fileName,
    fileType: f.fileExtension || f.fileType || '',
    fileUrl: f.url || f.fileUrl,
    uploader: f.uploader || '',
    uploadTime: f.uploadTime ? dayjs(f.uploadTime).toDate() : new Date(),
  }));
}

function submitFromWarehouseCodes() {
  const codes = new Set<string>();
  for (const l of lines.value) {
    if (l.fromWarehouseCode) codes.add(l.fromWarehouseCode);
  }
  return [...codes].join(',') || allWarehouseCodesParam();
}

const canSubmit = computed(() =>
  !!form.toWarehouseCode
  && !!form.shipMethod
  && lines.value.length > 0
  && lines.value.every((l) => Number.isInteger(Number(l.qty)) && Number(l.qty) > 0 && !!l.fromWarehouseCode),
);

async function submit() {
  if (!canSubmit.value) {
    createMessage.warning('请完善目的仓、运输方式与商品数量');
    return;
  }
  for (const l of lines.value) {
    if (!Number.isInteger(Number(l.qty))) {
      createMessage.error(`${l.productName || l.skuCode} 发货数量必须为整数`);
      return;
    }
    if (Number(l.qty) > Number(l.maxQty || 0)) {
      createMessage.error(`${l.productName || l.skuCode} 发货数量超过上限 ${l.maxQty}`);
      return;
    }
  }
  submitting.value = true;
  try {
    await createFirstMile({
      fromWarehouseCode: submitFromWarehouseCodes(),
      toWarehouseCode: form.toWarehouseCode,
      shipMethod: form.shipMethod,
      blNo: form.blNo,
      forwarder: form.forwarder || undefined,
      pol: form.pol || undefined,
      pod: form.pod || undefined,
      etd: form.etd || undefined,
      eta: form.eta || undefined,
      packingRemark: form.packingRemark,
      logisticsRemark: form.logisticsRemark,
      lines: lines.value.map((l) => ({
        productId: l.productId,
        skuCode: l.skuCode,
        productName: l.productName,
        purchaseId: l.purchaseId || '',
        purchaseNo: l.purchaseNo || '',
        fromWarehouseCode: l.fromWarehouseCode,
        qty: Number(l.qty),
      })),
      attaches: toAttachList(attachFileList.value),
    });
    createMessage.success('头程单已创建，国内库存已锁定');
    emit('done');
  } catch (e: any) {
    createMessage.error(e?.message || '创建失败');
  } finally {
    submitting.value = false;
  }
}

onMounted(loadWarehouses);
</script>

<template>
  <div class="fm-create">
    <header class="fm-topbar">
      <div class="fm-topbar-left">
        <a-button type="text" class="fm-back" @click="emit('back')">
          <ArrowLeftOutlined /> 返回
        </a-button>
        <h2>创建头程运输</h2>
      </div>
      <div class="fm-topbar-actions">
        <a-button @click="emit('back')">取消</a-button>
        <a-button type="primary" :loading="submitting" :disabled="!canSubmit" @click="submit">
          创建并锁定库存
        </a-button>
      </div>
    </header>

    <section class="fm-card">
      <div class="fm-card-title">1. 运输信息</div>
      <a-row :gutter="[12, 12]">
        <a-col :span="8">
          <div class="field">
            <label class="req">目的国外仓</label>
            <a-select
              v-model:value="form.toWarehouseCode"
              placeholder="选择国外仓"
              :options="overseasOpts"
              show-search
              option-filter-prop="label"
              allow-clear
            />
          </div>
        </a-col>
        <a-col :span="8">
          <div class="field">
            <label class="req">运输方式</label>
            <a-select
              v-model:value="form.shipMethod"
              placeholder="选择运输方式"
              :options="SHIP_METHOD_OPTIONS"
              allow-clear
            />
          </div>
        </a-col>
        <a-col :span="8">
          <div class="field">
            <label>货代</label>
            <a-input v-model:value="form.forwarder" allow-clear placeholder="货代公司，可后补" />
          </div>
        </a-col>
        <a-col :span="8">
          <div class="field">
            <label>运单 / 提单号</label>
            <a-input v-model:value="form.blNo" allow-clear placeholder="提单号/物流单号，可后补" />
          </div>
        </a-col>
        <a-col :span="8">
          <div class="field">
            <label>起运港 POL</label>
            <a-input v-model:value="form.pol" allow-clear placeholder="如 Shanghai" />
          </div>
        </a-col>
        <a-col :span="8">
          <div class="field">
            <label>目的港 POD</label>
            <a-input v-model:value="form.pod" allow-clear placeholder="如 Los Angeles" />
          </div>
        </a-col>
        <a-col :span="8">
          <div class="field">
            <label>预计开船 ETD</label>
            <a-date-picker v-model:value="form.etd" value-format="YYYY-MM-DD" style="width: 100%" placeholder="选择日期" />
          </div>
        </a-col>
        <a-col :span="8">
          <div class="field">
            <label>预计到仓 ETA</label>
            <a-date-picker v-model:value="form.eta" value-format="YYYY-MM-DD" style="width: 100%" placeholder="选择日期" />
          </div>
        </a-col>
      </a-row>
    </section>

    <section class="fm-card">
      <div class="fm-card-title row">
        <span>2. 选择采购单</span>
        <a-button size="small" type="primary" @click="openSelectPo">
          <ShoppingCartOutlined /> 选择采购单
        </a-button>
      </div>
      <div v-if="selectedPoSummary.length" class="po-tags">
        <a-tag
          v-for="po in selectedPoSummary"
          :key="po.id"
          closable
          @close.prevent="removeSelectedPo(po.id)"
        >
          {{ po.poNo }} · {{ poWarehouseLabels(po) }}
        </a-tag>
      </div>
      <div v-else class="empty-lite">暂未选择采购单，可跳过并在下方单独添加商品</div>
    </section>

    <section class="fm-card">
      <div class="fm-card-title row">
        <span>3. 发货商品 <em v-if="lines.length">{{ lines.length }}</em></span>
        <a-button size="small" type="dashed" @click="openAddProduct">
          <PlusOutlined /> 添加商品
        </a-button>
      </div>
      <a-table
        v-if="lines.length"
        class="line-table"
        :columns="lineColumns"
        :data-source="lines"
        :pagination="false"
        row-key="key"
        size="small"
        :scroll="{ x: 942 }"
        table-layout="fixed"
      >
        <template #bodyCell="{ column, record, index }">
          <template v-if="column.key === 'max'">
            <span class="num">{{ record.maxQty }}</span>
          </template>
          <template v-else-if="column.key === 'qty'">
            <a-input-number
              v-model:value="record.qty"
              :min="1"
              :max="record.maxQty"
              :precision="0"
              :step="1"
              size="small"
              style="width: 112px"
            />
          </template>
          <template v-else-if="column.key === 'action'">
            <a class="text-danger" @click="removeLine(index)"><DeleteOutlined /></a>
          </template>
          <template v-else-if="column.dataIndex === 'purchaseNo'">
            <a-tag v-if="record.purchaseNo" color="blue">{{ record.purchaseNo }}</a-tag>
            <span v-else class="muted">单独商品</span>
          </template>
          <template v-else-if="column.dataIndex === 'warehouseName'">
            {{ record.warehouseName || record.fromWarehouseCode || '—' }}
          </template>
        </template>
      </a-table>
      <div v-else class="empty-lite">
        <InboxOutlined /> 选择采购单后自动带出，或点击「添加商品」
      </div>
    </section>

    <section class="fm-card">
      <div class="fm-card-title">4. 物流附件与备注</div>
      <a-row :gutter="[12, 12]">
        <a-col :span="12">
          <div class="field">
            <label>装箱单备注</label>
            <a-textarea v-model:value="form.packingRemark" :rows="3" placeholder="装箱方式、箱规、件数等" />
          </div>
        </a-col>
        <a-col :span="12">
          <div class="field">
            <label>物流备注</label>
            <a-textarea v-model:value="form.logisticsRemark" :rows="3" placeholder="货代、航次、报关等" />
          </div>
        </a-col>
        <a-col :span="24">
          <div class="field">
            <label>附件上传 <span class="tip">最多 10 个</span></label>
            <kingcmaioa-upload-file v-model:value="attachFileList" show-type="dragger" :limit="10" />
          </div>
        </a-col>
      </a-row>
    </section>

    <BasicModal
      @register="registerPoModal"
      title="选择采购单"
      :width="880"
      :centered="true"
      :mask-closable="false"
      ok-text="确定"
      cancel-text="取消"
      @ok="onConfirmPo"
    >
      <div class="po-picker">
        <aside class="po-picker-wh">
          <div class="po-picker-wh-title">国内仓库</div>
          <div
            class="po-picker-wh-item"
            :class="{ active: modalWarehouseCode === 'all' }"
            @click="modalWarehouseCode = 'all'"
          >
            全部仓库
          </div>
          <div
            v-for="wh in domesticOpts"
            :key="wh.value"
            class="po-picker-wh-item"
            :class="{ active: modalWarehouseCode === wh.value }"
            @click="modalWarehouseCode = wh.value"
          >
            {{ wh.label }}
          </div>
        </aside>
        <div class="po-picker-po">
          <div class="po-picker-po-bar">
            <span>可发货采购单</span>
            <span class="muted">已选 {{ draftPoIds.length }}</span>
          </div>
          <a-table
            :loading="poLoading"
            :columns="poTableColumns"
            :data-source="filteredPoList"
            :pagination="false"
            :row-selection="poRowSelection"
            row-key="id"
            size="small"
            :scroll="{ y: 340 }"
          >
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'itemCount'">{{ (record.items || []).length }}</template>
              <template v-else-if="column.key === 'warehouses'">{{ poWarehouseLabels(record) }}</template>
            </template>
          </a-table>
          <div v-if="!poLoading && !filteredPoList.length" class="empty-lite">当前仓库暂无可发货采购单</div>
        </div>
      </div>
    </BasicModal>

    <BasicModal
      @register="registerProdModal"
      title="添加商品"
      :width="820"
      :centered="true"
      :show-ok-btn="false"
      cancel-text="关闭"
    >
      <div class="prod-picker">
        <div class="prod-picker-bar">
          <a-input
            v-model:value="productKeyword"
            placeholder="搜索 SKU / 商品名"
            allow-clear
            style="width: 260px"
            @press-enter="searchProducts"
          >
            <template #prefix><SearchOutlined /></template>
          </a-input>
          <a-button type="primary" :loading="productLoading" @click="searchProducts">搜索</a-button>
          <span class="prod-picker-stat">
            可添加 <b>{{ availablePickCount }}</b> / 共 {{ productPickList.length }}
          </span>
        </div>

        <a-spin :spinning="productLoading">
          <div v-if="productPickList.length" class="prod-list">
            <div
              v-for="p in productPickList"
              :key="`${p.productId}_${p.warehouseCode || ''}`"
              class="prod-item"
              :class="{ disabled: productPickBlocked(p).blocked }"
            >
              <div class="prod-main">
                <div class="prod-sku">{{ p.skuCode || '—' }}</div>
                <div class="prod-name" :title="p.productName">{{ p.productName || '—' }}</div>
                <div class="prod-meta">
                  <span class="wh">{{ p.warehouseName || p.warehouseCode || '未知仓' }}</span>
                  <span class="qty">可用 {{ p.availableQty ?? p.maxQty ?? 0 }}</span>
                </div>
              </div>
              <div class="prod-act">
                <template v-if="productPickBlocked(p).blocked">
                  <span class="blocked-tip">{{ productPickBlocked(p).reason }}</span>
                </template>
                <a-button v-else type="link" size="small" @click="addProduct(p)">添加</a-button>
              </div>
            </div>
          </div>
          <div v-else class="prod-empty">
            <InboxOutlined />
            <p>暂无可用商品，换个关键词试试</p>
          </div>
        </a-spin>
      </div>
    </BasicModal>
  </div>
</template>

<style scoped>
.fm-create {
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 0 16px 28px;
  background: #f5f6f8;
  -webkit-overflow-scrolling: touch;
}

.fm-topbar {
  position: sticky;
  top: 0;
  z-index: 30;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  margin: 0 -16px 12px;
  padding: 10px 16px;
  background: rgba(255, 255, 255, 0.96);
  border-bottom: 1px solid #eef0f4;
  backdrop-filter: blur(8px);
}
.fm-topbar-left { display: flex; align-items: center; gap: 4px; }
.fm-topbar-left h2 { margin: 0; font-size: 16px; font-weight: 600; }
.fm-back { color: #667085 !important; padding-inline: 4px !important; }
.fm-topbar-actions { display: flex; gap: 8px; }

.fm-card {
  background: #fff;
  border: 1px solid #eef0f4;
  border-radius: 8px;
  padding: 14px 16px;
  margin-bottom: 10px;
}
.fm-card-title {
  font-size: 14px;
  font-weight: 600;
  color: #1d2939;
  margin-bottom: 12px;
}
.fm-card-title.row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 8px;
}
.fm-card-title em {
  font-style: normal;
  margin-left: 6px;
  font-size: 12px;
  color: #1677ff;
  background: #e8f1ff;
  border-radius: 999px;
  padding: 0 7px;
}

.field { display: flex; flex-direction: column; gap: 4px; }
.field label { font-size: 12px; color: #475467; font-weight: 500; }
.field label.req::before { content: '*'; color: #f04438; margin-right: 2px; }
.field .tip { color: #98a2b3; font-weight: 400; margin-left: 4px; }

.po-tags { display: flex; flex-wrap: wrap; gap: 6px; }
.empty-lite {
  color: #98a2b3;
  font-size: 12px;
  padding: 10px 0;
  display: flex;
  align-items: center;
  gap: 6px;
}
.text-danger { color: #f04438; }
.muted { color: #98a2b3; font-size: 12px; }
.num { font-variant-numeric: tabular-nums; }

.line-table { border: 1px solid #eef0f4; border-radius: 6px; overflow: hidden; }
.line-table :deep(.ant-table-thead > tr > th) {
  background: #f8f9fb;
  font-size: 12px;
  color: #475467;
  padding: 8px 10px !important;
}
.line-table :deep(.ant-table-tbody > tr > td) {
  padding: 8px 10px !important;
  font-size: 13px;
}

.po-picker { display: flex; min-height: 380px; border: 1px solid #eef0f4; border-radius: 6px; overflow: hidden; }
.po-picker-wh { width: 180px; background: #f8f9fb; border-right: 1px solid #eef0f4; padding: 6px 0; flex-shrink: 0; }
.po-picker-wh-title { padding: 6px 12px; font-weight: 600; font-size: 12px; color: #344054; }
.po-picker-wh-item { padding: 8px 12px; cursor: pointer; font-size: 12px; color: #475467; }
.po-picker-wh-item:hover { background: #eef2ff; }
.po-picker-wh-item.active { background: #e8f1ff; color: #1677ff; font-weight: 600; }
.po-picker-po { flex: 1; padding: 10px; min-width: 0; }
.po-picker-po-bar { display: flex; justify-content: space-between; margin-bottom: 6px; font-size: 12px; }
.po-picker-po-bar .muted { color: #98a2b3; }

.prod-picker { min-height: 360px; }
.prod-picker-bar {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
  flex-wrap: wrap;
}
.prod-picker-stat { margin-left: auto; font-size: 12px; color: #667085; }
.prod-picker-stat b { color: #1677ff; }
.prod-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
  max-height: 420px;
  overflow: auto;
  padding-right: 2px;
}
.prod-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 14px;
  border: 1px solid #eef0f4;
  border-radius: 8px;
  background: #fff;
  transition: border-color .15s, box-shadow .15s;
}
.prod-item:hover:not(.disabled) {
  border-color: #91caff;
  box-shadow: 0 2px 8px rgba(22, 119, 255, 0.08);
}
.prod-item.disabled {
  background: #fafafa;
  opacity: 0.85;
}
.prod-main { flex: 1; min-width: 0; }
.prod-sku {
  font-size: 12px;
  font-weight: 600;
  color: #1677ff;
  font-family: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}
.prod-name {
  margin-top: 2px;
  font-size: 13px;
  color: #1d2939;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.prod-meta {
  margin-top: 6px;
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}
.prod-meta .wh,
.prod-meta .qty {
  font-size: 12px;
  color: #667085;
  background: #f2f4f7;
  border-radius: 999px;
  padding: 1px 8px;
}
.prod-act { flex-shrink: 0; min-width: 120px; text-align: right; }
.blocked-tip { color: #98a2b3; font-size: 12px; }
.prod-empty {
  text-align: center;
  color: #98a2b3;
  padding: 48px 0;
}
.prod-empty :deep(.anticon) { font-size: 28px; margin-bottom: 8px; }
.prod-empty p { margin: 0; font-size: 13px; }
</style>

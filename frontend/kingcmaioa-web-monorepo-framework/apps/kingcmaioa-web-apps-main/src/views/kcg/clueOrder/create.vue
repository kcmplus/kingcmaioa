<script lang="ts" setup>
/**
 * 新建需求单（从需求池购物车进入）
 */
import { computed, onMounted, reactive, ref } from 'vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import { useUserStore } from '@vben/stores';
import { clueCreate } from '#/api/kcg/purchaseCenter';
import { warehouseOptions } from '#/api/kcg/warehouseMgmt';

defineOptions({ name: 'KcgClueOrderCreate' });

const CART_KEY = 'kcg_clue_cart';
const { createMessage } = useMessage();
const emit = defineEmits(['back', 'done']);
const userStore = useUserStore();
const submitting = ref(false);
const attachList = ref<any[]>([]);
/** 系统日期组件内部用时间戳 */
const expectArriveTs = ref<number | null>(null);
const domesticWhOptions = ref<{ label: string; value: string; id?: string }[]>([]);

type Line = {
  productId: string;
  skuCode?: string;
  kcgId?: string;
  productName?: string;
  packSpec?: string;
  qty: number;
  refPrice?: number;
  currency?: string;
  marketNote?: string;
  supplierId?: string;
  supplierName?: string;
  purchaseUnit?: string;
};

const form = reactive({
  creatorUserId: '' as string,
  creatorName: '',
  purpose: '市场测试 / 新品采集',
  domesticWarehouse: undefined as string | undefined,
  domesticWarehouseId: '' as string,
  expectArriveDate: '' as string | undefined,
  researchSource: '',
  listReason: '',
  targetPriceRef: '',
  researchNote: '',
});

const lines = ref<Line[]>([]);

const lineColumns = [
  { title: '商品 ID', key: 'sku', width: 110 },
  { title: '商品名称', dataIndex: 'productName', key: 'name' },
  { title: '箱规', dataIndex: 'packSpec', key: 'pack', width: 110 },
  { title: '需求数量', key: 'qty', width: 130 },
  { title: '参考采购价', key: 'price', width: 130 },
  { title: '市场说明', key: 'note', width: 160 },
];

const canSubmit = computed(() => lines.value.some((l) => Number(l.qty) > 0));

function initCurrentUser() {
  const u: any = userStore.userInfo || {};
  form.creatorUserId = String(u.userId || u.id || '');
  form.creatorName = String(u.userName || u.realName || u.userAccount || u.account || '');
}

function onCreatorChange(_ids: any, data: any) {
  const name = data?.fullName || data?.realName || data?.userName || data?.name;
  if (name) form.creatorName = String(name).split('/')[0];
}

function onCreatorLabelChange(text: string) {
  if (text) form.creatorName = String(text).split('/')[0];
}

function onExpectArriveChange(ts: number | null) {
  expectArriveTs.value = ts;
  form.expectArriveDate = ts != null ? dayjs(ts).format('YYYY-MM-DD') : undefined;
}

function onDomesticWhChange(name?: string) {
  const hit = domesticWhOptions.value.find((o) => o.value === name);
  form.domesticWarehouse = name;
  form.domesticWarehouseId = hit?.id || '';
}

async function loadDomesticWarehouses() {
  try {
    const res: any = await warehouseOptions('domestic');
    const list = (res?.data || res || []) as any[];
    domesticWhOptions.value = list.map((r) => ({
      label: r.label || r.whName,
      value: r.value || r.whName,
      id: r.id,
    }));
    if (!form.domesticWarehouse && domesticWhOptions.value.length) {
      const def =
        domesticWhOptions.value.find((o) => o.value === '国内集货仓-上海') || domesticWhOptions.value[0];
      form.domesticWarehouse = def.value;
      form.domesticWarehouseId = def.id || '';
    }
  } catch {
    domesticWhOptions.value = [
      { label: '国内集货仓-上海', value: '国内集货仓-上海' },
      { label: '国内集货仓-广州', value: '国内集货仓-广州' },
      { label: '国内集货仓-深圳', value: '国内集货仓-深圳' },
    ];
  }
}

function loadCart() {
  try {
    const raw = sessionStorage.getItem(CART_KEY);
    const arr = raw ? JSON.parse(raw) : [];
    lines.value = (Array.isArray(arr) ? arr : []).map((c: any) => ({
      productId: String(c.id || c.productId || ''),
      skuCode: c.skuCode || c.kcgId || '',
      kcgId: c.kcgId || c.skuCode || '',
      productName: c.productName || '-',
      packSpec: c.packSpec || '',
      qty: Number(c.qty) || 1,
      refPrice: c.salePrice != null ? Number(c.salePrice) : c.refPrice != null ? Number(c.refPrice) : undefined,
      currency: c.currency || 'CNY',
      marketNote: c.marketNote || '',
      supplierId: c.supplierId || c.defaultSupplierId,
      supplierName: c.supplierName || c.defaultSupplierName,
      purchaseUnit: c.salesUnit || c.purchaseUnit || '盒',
    })).filter((l: Line) => l.productId);
  } catch {
    lines.value = [];
  }
  if (!lines.value.length) {
     createMessage.warning('未找到选品数据，请从补货商品库重新选择商品');
  }
}

function money(v?: number) {
  if (v == null || !Number.isFinite(Number(v))) return '-';
  return Number(v).toFixed(2);
}

async function onSubmit() {
  if (!canSubmit.value) {
    createMessage.warning('请至少填写一条有效需求数量');
    return;
  }
  if (!form.creatorUserId && !form.creatorName) {
    createMessage.warning('请选择申请人');
    return;
  }
  if (!form.domesticWarehouse) {
    createMessage.warning('请选择国内仓库');
    return;
  }
  submitting.value = true;
  try {
    const res: any = await clueCreate({
      creatorUserId: form.creatorUserId || undefined,
      creatorName: form.creatorName || undefined,
      purpose: form.purpose,
      domesticWarehouse: form.domesticWarehouse,
      domesticWarehouseId: form.domesticWarehouseId || undefined,
      expectArriveDate: form.expectArriveDate || undefined,
      researchSource: form.researchSource,
      listReason: form.listReason,
      targetPriceRef: form.targetPriceRef,
      researchNote: form.researchNote || form.listReason,
      attachFiles: attachList.value?.length ? JSON.stringify(attachList.value) : '',
      lines: lines.value
        .filter((l) => Number(l.qty) > 0)
        .map((l) => ({
          productId: l.productId,
          skuCode: l.skuCode || l.kcgId,
          productName: l.productName,
          packSpec: l.packSpec,
          qty: Number(l.qty),
          refPrice: l.refPrice,
          currency: l.currency || 'CNY',
          marketNote: l.marketNote,
          supplierId: l.supplierId,
          supplierName: l.supplierName,
          purchaseUnit: l.purchaseUnit || '盒',
        })),
    });
    const data = res?.data || res || {};
    sessionStorage.removeItem(CART_KEY);
    createMessage.success(`已提交审批 ${data.orderNo || ''}`);
    emit('done');
  } catch (e: any) {
    createMessage.error(e?.message || '提交失败');
  } finally {
    submitting.value = false;
  }
}

onMounted(() => {
  initCurrentUser();
  loadCart();
  loadDomesticWarehouses();
});
</script>

<template>
  <div class="cl-page">
    <div class="cl-head">
      <h1 class="cl-title">新建需求单</h1>
      <a-button type="primary" class="cl-btn" :loading="submitting" :disabled="!canSubmit" @click="onSubmit">
        提交审批
      </a-button>
    </div>

    <section class="cl-card">
      <div class="cl-sec">订单基本信息</div>
      <div class="cl-grid4">
        <div class="cl-field">
          <label>需求单号</label>
          <div class="cl-readonly">提交后生成</div>
        </div>
        <div class="cl-field">
          <label>申请人</label>
          <kingcmaioa-user-select
            v-model:value="form.creatorUserId"
            placeholder="请选择申请人"
            allow-clear
            @change="onCreatorChange"
            @label-change="onCreatorLabelChange"
          />
        </div>
        <div class="cl-field">
          <label>需求用途</label>
          <a-input v-model:value="form.purpose" placeholder="市场测试 / 新品采集" />
        </div>
        <div class="cl-field">
          <label>国内仓库 <span class="cl-req">*</span></label>
          <a-select
            v-model:value="form.domesticWarehouse"
            allow-clear
            placeholder="请选择发往的国内仓库"
            :options="domesticWhOptions"
            style="width: 100%"
            @change="onDomesticWhChange"
          />
        </div>
        <div class="cl-field">
          <label>希望到仓时间</label>
          <kingcmaioa-date-picker
            :value="expectArriveTs ?? undefined"
            format="YYYY-MM-DD"
            placeholder="请选择希望到仓时间"
            allow-clear
            style="width: 100%"
            @update:value="onExpectArriveChange"
            @change="onExpectArriveChange"
          />
        </div>
      </div>
    </section>

    <section class="cl-card">
      <div class="cl-sec">商品需求明细</div>
      <p class="cl-tip-inline">仅记录销售需求；最终供货商、采购价由国内采购专员确定</p>
      <a-table :columns="lineColumns" :data-source="lines" :pagination="false" row-key="productId" bordered size="middle">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'sku'">
            <a class="cl-link">{{ record.kcgId || record.skuCode || '-' }}</a>
          </template>
          <template v-else-if="column.key === 'qty'">
            <a-input-number v-model:value="record.qty" :min="1" :precision="0" style="width: 90px" />
            <span class="cl-unit">{{ record.purchaseUnit || '盒' }}</span>
          </template>
          <template v-else-if="column.key === 'price'">
            {{ record.currency || 'CNY' }} {{ money(record.refPrice) }}
          </template>
          <template v-else-if="column.key === 'note'">
            <a-input v-model:value="record.marketNote" placeholder="试销需求" allow-clear />
          </template>
        </template>
      </a-table>
      <p class="cl-foot-note">数量单位按商品基本单位填写；系统同步展示箱规，便于后续凑箱采购。</p>
    </section>

    <section class="cl-card">
      <div class="cl-sec">市场调研（选填）</div>
      <div class="cl-grid3">
        <div class="cl-field">
          <label>信息来源</label>
          <a-input v-model:value="form.researchSource" placeholder="超市走访 / 客户反馈 / 附件" />
        </div>
        <div class="cl-field">
          <label>建议上架理由</label>
          <a-input v-model:value="form.listReason" placeholder="同类商品动销稳定" />
        </div>
        <div class="cl-field">
          <label>目标售价参考</label>
          <a-input v-model:value="form.targetPriceRef" placeholder="可选，不作为正式门店价" />
        </div>
      </div>
      <div class="cl-upload-wrap">
        <label>调研附件</label>
        <kingcmaioa-upload-file
          v-model:value="attachList"
          show-type="dragger"
          :limit="5"
          accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png"
          tip-text="点击或拖拽上传调研附件（图片 / PDF / Excel / Word）"
        />
      </div>
    </section>

    <div class="cl-banner">
       待审批。审核通过后仅进入“可合并采购”的补货商品库，不自动生成采购任务。
    </div>
  </div>
</template>

<style scoped>
.cl-page {
  --p: #2f6bff;
  /* 独立路由与内嵌均可：不锁 height:100%，交给外层 .app-main 纵向滚动 */
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 16px 20px 28px;
  background: #f5f7fb;
  color: #1e3a5f;
  -webkit-overflow-scrolling: touch;
}
.cl-head { display: flex; justify-content: space-between; align-items: center; gap: 16px; margin-bottom: 16px; }
.cl-title { margin: 0; font-size: 22px; font-weight: 700; color: #1f2937; }
.cl-btn {
  height: 36px !important;
  background: var(--p) !important;
  border-color: var(--p) !important;
  font-weight: 600 !important;
  flex-shrink: 0;
}
.cl-card {
  background: #fff;
  border: 1px solid #e8ecf3;
  border-radius: 12px;
  padding: 16px 18px;
  margin-bottom: 14px;
}
.cl-sec { font-size: 15px; font-weight: 700; margin-bottom: 12px; }
.cl-tip-inline { margin: -4px 0 12px; font-size: 12px; color: #8b93a7; }
.cl-grid4 { display: grid; grid-template-columns: repeat(4, minmax(0, 1fr)); gap: 14px; }
.cl-grid3 { display: grid; grid-template-columns: repeat(3, minmax(0, 1fr)); gap: 14px; }
.cl-field label,
.cl-upload-wrap > label {
  display: block; font-size: 12px; color: #8b93a7; margin-bottom: 6px; font-weight: 600;
}
.cl-req { color: #ff4d4f; margin-left: 2px; }
.cl-readonly {
  height: 32px; line-height: 32px; padding: 0 11px;
  background: #f5f7fb; border: 1px solid #e8ecf3; border-radius: 6px; color: #8b93a7; font-size: 13px;
}
.cl-link { color: var(--p); }
.cl-unit { margin-left: 6px; color: #8b93a7; font-size: 12px; }
.cl-foot-note { margin: 10px 0 0; font-size: 12px; color: #8b93a7; }
.cl-upload-wrap { margin-top: 14px; }
.cl-banner {
  padding: 12px 16px; border-radius: 10px; background: #eef4ff; border: 1px solid #d7e3ff;
  color: #3b5bdb; font-size: 13px; line-height: 1.5;
}
@media (max-width: 1100px) {
  .cl-grid4, .cl-grid3 { grid-template-columns: 1fr 1fr; }
}
@media (max-width: 700px) {
  .cl-grid4, .cl-grid3 { grid-template-columns: 1fr; }
  .cl-head { flex-direction: column; align-items: flex-start; }
}
</style>

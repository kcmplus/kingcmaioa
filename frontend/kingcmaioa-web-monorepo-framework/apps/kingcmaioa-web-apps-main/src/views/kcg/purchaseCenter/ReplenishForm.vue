<script lang="ts" setup>
import { computed, reactive, ref } from 'vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { getInfo, replenish } from '#/api/kcg/purchaseCenter';
import { getSupplierOptions } from '#/api/kcg/productCenter';
import {
  PAY_METHOD_OPTIONS,
  PO_SCENE_OPTIONS,
  PURCHASE_TYPE_OPTIONS,
  WAREHOUSE_OPTIONS,
  money,
} from './helper/options';

const emit = defineEmits(['register', 'reload']);
const { createMessage, createConfirm } = useMessage();

const originId = ref('');
const saving = ref(false);
const supplierOptions = ref<{ label: string; value: string; code?: string; name?: string }[]>([]);

const form = reactive<Recordable>({
  poScene: 'regular',
  purchaseType: 'domestic',
  buyerName: '',
  supplierId: undefined,
  supplierCode: '',
  supplierName: '',
  warehouse: '美国新泽西仓',
  expectArriveDate: undefined,
  currency: 'CNY',
  payMethod: '月结30天',
  originPoNo: '',
  remark: '',
  domesticPickupFee: 0,
  domesticShipFee: 0,
  firstLegFee: 0,
  insuranceFee: 0,
  otherFee: 0,
  supplierDiscount: 0,
});



const tableItem = ref<Recordable[]>([]);

const goodsAmount = computed(() =>
  tableItem.value.reduce((s, r) => s + Number(r.qty || 0) * Number(r.unitPrice || 0), 0),
);
const estimatedTotal = computed(() => {
  return (
    goodsAmount.value +
    Number(form.domesticPickupFee || 0) +
    Number(form.domesticShipFee || 0) +
    Number(form.firstLegFee || 0) +
    Number(form.insuranceFee || 0) +
    Number(form.otherFee || 0) -
    Number(form.supplierDiscount || 0)
  );
});
function pickId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || '').trim();
}

async function loadSuppliers() {
  try {
    const res = await getSupplierOptions();
    const list = res?.data || res || [];
    supplierOptions.value = (Array.isArray(list) ? list : []).map((x: Recordable) => ({
      label: x.supplierName || x.name || x.label,
      value: x.id || x.value,
      code: x.supplierCode || x.code,
      name: x.supplierName || x.name,
    }));
  } catch {
    supplierOptions.value = [];
  }
}

function fillBySuggest() {
  tableItem.value.forEach((r) => {
    if (r.suggestQty != null) r.qty = Number(r.suggestQty);
  });
}

function removeItem(idx: number) {
  tableItem.value.splice(idx, 1);
}

function buildPayload(submit: boolean) {
  const supplier = supplierOptions.value.find((s) => s.value === form.supplierId);
  return {
    poScene: form.poScene,
    purchaseType: form.purchaseType,
    buyerName: form.buyerName,
    supplierId: form.supplierId,
    supplierCode: supplier?.code || form.supplierCode,
    supplierName: supplier?.name || form.supplierName,
    warehouse: form.warehouse,
    expectArriveDate: form.expectArriveDate ? dayjs(form.expectArriveDate).format('YYYY-MM-DD') : undefined,
    currency: form.currency,
    payMethod: form.payMethod,
    remark: form.remark,
    domesticPickupFee: form.domesticPickupFee,
    domesticShipFee: form.domesticShipFee,
    firstLegFee: form.firstLegFee,
    insuranceFee: form.insuranceFee,
    otherFee: form.otherFee,
    supplierDiscount: form.supplierDiscount,
    poStatus: submit ? 'approving' : 'draft',
    tableItem: tableItem.value
      .filter((r) => Number(r.qty || 0) > 0)
      .map((r) => ({
        ...r,
        lineAmount: Number(r.qty || 0) * Number(r.unitPrice || 0),
        targetWarehouse: form.warehouse,
      })),
    tableStore: [],
  };
}

async function doSave(submit: boolean) {
  if (!originId.value) {
    createMessage.warning('缺少原采购单');
    return;
  }
  if (!form.supplierId) {
    createMessage.warning('请选择供应商');
    return;
  }
  if (!form.warehouse) {
    createMessage.warning('请选择目标仓库');
    return;
  }
  const validItems = tableItem.value.filter((r) => Number(r.qty || 0) > 0);
  if (!validItems.length) {
    createMessage.warning('请至少填写一行采购数量大于 0 的商品');
    return;
  }
  const missIng = validItems.filter((r: any) => {
    const f = r.unifiedIngredientFile || r.ingredientFile;
    if (r.hasUnifiedIngredient === true) return false;
    if (!f) return true;
    try {
      const list = typeof f === 'string' ? JSON.parse(f) : f;
      return Array.isArray(list) ? !list.length : !f;
    } catch { return !f; }
  });
  if (missIng.length) {
    createMessage.error(`有 ${missIng.length} 个商品缺商品统一配料表，请先到供应链商品库上传，否则不能创建采购单`);
    return;
  }
  const doRequest = async () => {
    saving.value = true;
    try {
      const res = await replenish(originId.value, buildPayload(submit));
      const data = res?.data || res || {};
      createMessage.success(submit ? `已提交审批 ${data.poNo || ''}` : `已保存草稿 ${data.poNo || ''}`);
      closePopup();
      emit('reload');
    } catch (e: any) {
      createMessage.error(e?.message || '保存失败');
      throw e;
    } finally {
      saving.value = false;
    }
  };

  if (submit) {
    createConfirm({
      iconType: 'warning',
      title: '确认并提交审批',
      content: `将基于原单 ${form.originPoNo || ''} 生成新补货采购单并提交审批，原单不变。是否继续？`,
      onOk: doRequest,
    });
  } else {
    await doRequest();
  }
}

async function init(data: Recordable) {
  originId.value = data?.id || '';
  form.poScene = 'regular';
  form.purchaseType = 'domestic';
  form.expectArriveDate = dayjs().add(14, 'day');
  form.firstLegFee = 0;
  form.domesticPickupFee = 0;
  form.domesticShipFee = 0;
  form.remark = '';
  form.payMethod = '月结30天';
  await loadSuppliers();
  if (!originId.value) return;
  try {
    const res = await getInfo(originId.value);
    const info = res?.data || res || {};
    form.buyerName = info.buyerName || '';
    form.supplierId = info.supplierId;
    form.supplierCode = info.supplierCode;
    form.supplierName = info.supplierName;
    form.warehouse = info.warehouse || form.warehouse;
    form.currency = info.currency || 'CNY';
    form.payMethod = info.payMethod || '月结30天';
    form.originPoNo = info.poNo;
    form.purchaseType = info.purchaseType || 'domestic';
    tableItem.value = (info.tableItem || []).map((r: Recordable) => ({
      ...r,
      suggestQty: r.suggestQty ?? r.qty,
      availableQty: r.availableQty ?? 0,
      demandQty: r.demandQty ?? r.qty,
      qty: r.qty,
    }));
  } catch (e: any) {
    createMessage.error(e?.message || '加载原单失败');
  }
}

const [registerPopup, { closePopup }] = usePopupInner(init);
</script>

<template>
  <BasicPopup
    v-bind="$attrs"
    :title="`发起补货采购`"
    :show-ok-btn="false"
    destroy-on-close
    width="1120px"
    @register="registerPopup"
  >
    <div class="rp-body">
      <div class="rp-sub">基于历史采购单 {{ form.originPoNo || '—' }} 快速创建补货采购（原单不变）</div>

      <div class="rp-section">
        <div class="rp-section-title">采购信息</div>
        <a-row :gutter="[16, 4]">
          <a-col :span="8">
            <div class="rp-label">采购来源</div>
            <a-select v-model:value="form.poScene" style="width: 100%" :options="PO_SCENE_OPTIONS" />
          </a-col>
          <a-col :span="8">
            <div class="rp-label">采购类型</div>
            <a-radio-group v-model:value="form.purchaseType">
              <a-radio v-for="o in PURCHASE_TYPE_OPTIONS" :key="o.value" :value="o.value">{{ o.label }}</a-radio>
            </a-radio-group>
          </a-col>
          <a-col :span="8">
            <div class="rp-label">采购专员</div>
            <a-input v-model:value="form.buyerName" placeholder="请选择/输入采购专员" />
          </a-col>
          <a-col :span="8">
            <div class="rp-label">供应商 <span class="req">*</span></div>
            <a-select
              v-model:value="form.supplierId"
              show-search
              allow-clear
              style="width: 100%"
              :options="supplierOptions"
              :filter-option="(input, opt) => String(opt?.label || '').includes(input)"
              placeholder="请选择供应商"
            />
          </a-col>
          <a-col :span="8">
            <div class="rp-label">目标仓库 <span class="req">*</span></div>
            <a-select v-model:value="form.warehouse" style="width: 100%" :options="WAREHOUSE_OPTIONS" />
          </a-col>
          <a-col :span="8">
            <div class="rp-label">计划到货日期</div>
            <a-date-picker v-model:value="form.expectArriveDate" style="width: 100%" />
          </a-col>
          <a-col :span="8">
            <div class="rp-label">币种</div>
            <a-input v-model:value="form.currency" />
          </a-col>
          <a-col :span="8">
            <div class="rp-label">结算方式</div>
            <a-select v-model:value="form.payMethod" style="width: 100%" :options="PAY_METHOD_OPTIONS" />
          </a-col>
          <a-col :span="8">
            <div class="rp-label">关联原采购单</div>
            <a-input :value="form.originPoNo" disabled />
          </a-col>
        </a-row>
        <div class="rp-hint">采购专员确认商品、数量和供应商后提交审批；系统不需要供应商在线确认。</div>
      </div>

      <div class="rp-section">
        <div class="rp-section-head">
          <div class="rp-section-title">
            补货商品明细
            <span class="rp-section-extra">调整采购数量后保存，即创建一笔新的采购单</span>
          </div>
          <div class="rp-item-actions">
            <a-button type="link" @click="fillBySuggest">按建议量填充</a-button>
          </div>
        </div>
        <a-table
          size="small"
          :pagination="false"
          :scroll="{ x: 980 }"
          :data-source="tableItem"
          :columns="[
            { title: '商品', dataIndex: 'productName', width: 160 },
            { title: 'SKU', dataIndex: 'skuCode', width: 110 },
            { title: '当前可用', dataIndex: 'availableQty', width: 90 },
            { title: '原单数量', dataIndex: 'demandQty', width: 90 },
            { title: '建议补货', dataIndex: 'suggestQty', width: 90 },
            { title: '采购数量', dataIndex: 'qty', width: 110 },
            { title: '单位', dataIndex: 'baseUnit', width: 70 },
            { title: '单价', dataIndex: 'unitPrice', width: 110 },
            { title: '小计', key: 'sub', width: 100 },
            { title: '操作', key: 'op', width: 70 },
          ]"
        >
          <template #bodyCell="{ column, record, index }">
            <template v-if="column.dataIndex === 'qty'">
              <a-input-number v-model:value="record.qty" :min="0" style="width: 100px" />
            </template>
            <template v-else-if="column.dataIndex === 'unitPrice'">
              <a-input-number v-model:value="record.unitPrice" :min="0" :precision="2" style="width: 100px" />
            </template>
            <template v-else-if="column.key === 'sub'">
              {{ money(Number(record.qty || 0) * Number(record.unitPrice || 0)) }}
            </template>
            <template v-else-if="column.key === 'op'">
              <a class="rp-del" @click.prevent="removeItem(index)">删除</a>
            </template>
          </template>
        </a-table>
      </div>

      <div class="rp-section rp-bottom-grid">
        <div class="rp-remark-block">
          <div class="rp-section-title">采购备注</div>
          <a-textarea v-model:value="form.remark" :rows="4" :maxlength="200" show-count placeholder="填写采购备注" />
          <a-row :gutter="12" style="margin-top: 12px">
            <a-col :span="12">
              <div class="rp-label">国内运费</div>
              <a-input-number v-model:value="form.domesticShipFee" :min="0" style="width: 100%" />
            </a-col>
            <a-col :span="12">
              <div class="rp-label">预计头程费用</div>
              <a-input-number v-model:value="form.firstLegFee" :min="0" style="width: 100%" />
            </a-col>
            <a-col :span="12">
              <div class="rp-label">国内提货费</div>
              <a-input-number v-model:value="form.domesticPickupFee" :min="0" style="width: 100%" />
            </a-col>
            <a-col :span="12">
              <div class="rp-label">供应商折扣</div>
              <a-input-number v-model:value="form.supplierDiscount" :min="0" style="width: 100%" />
            </a-col>
          </a-row>
        </div>
        <div class="rp-cost-block">
          <div class="rp-cost-row"><span>商品金额</span><b>{{ money(goodsAmount) }}</b></div>
          <div class="rp-cost-row"><span>国内运费</span><b>{{ money(form.domesticShipFee) }}</b></div>
          <div class="rp-cost-row"><span>预估头程</span><b>{{ money(form.firstLegFee) }}</b></div>
          <div class="rp-cost-total"><span>预计总成本</span><b>{{ money(estimatedTotal) }}</b></div>
        </div>
      </div>

      <div class="rp-footer">
        <div />
        <div class="rp-btns">
          <a-button @click="closePopup">取消</a-button>
          <a-button :loading="saving" @click="doSave(false)">保存草稿</a-button>
          <a-button type="primary" class="rp-primary" :loading="saving" @click="doSave(true)">确认并提交审批</a-button>
        </div>
      </div>
    </div>
  </BasicPopup>
</template>

<style scoped>
.rp-body {
  --pc-primary: #7c6bf0;
  --pc-soft: #efeaff;
  --pc-border: #d9d0ff;
  padding: 0 16px 12px;
  background: #f5f6fa;
}
.rp-sub {
  color: #6b7280;
  font-size: 13px;
  margin: 0 0 12px;
}
.rp-section {
  background: #fff;
  border: 1px solid #e8eaf0;
  border-radius: 8px;
  padding: 16px 18px;
  margin-bottom: 12px;
}
.rp-section-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
}
.rp-section-head .rp-section-title {
  margin-bottom: 10px;
}
.rp-section-title {
  font-weight: 700;
  margin-bottom: 14px;
  color: #1f2937;
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 15px;
}
.rp-section-title::before {
  content: '';
  width: 3px;
  height: 14px;
  background: var(--pc-primary);
  border-radius: 2px;
}
.rp-section-extra {
  font-weight: 400;
  font-size: 12px;
  color: #9ca3af;
}
.rp-label {
  font-size: 12px;
  color: #4b5563;
  margin: 6px 0 6px;
  font-weight: 500;
}
.req {
  color: #dc2626;
}
.rp-hint {
  margin-top: 12px;
  color: #5b4db8;
  background: var(--pc-soft);
  border: 1px solid var(--pc-border);
  border-radius: 6px;
  padding: 8px 12px;
  font-size: 12px;
}
.rp-item-actions {
  display: flex;
  gap: 4px;
}
.rp-del {
  color: #dc2626;
}
.rp-bottom-grid {
  display: grid;
  grid-template-columns: 1.4fr 1fr;
  gap: 20px;
}
.rp-cost-block {
  background: #fafafa;
  border: 1px solid #eee;
  border-radius: 8px;
  padding: 16px;
  align-self: stretch;
}
.rp-cost-row {
  display: flex;
  justify-content: space-between;
  padding: 8px 0;
  color: #4b5563;
  font-size: 13px;
}
.rp-cost-total {
  display: flex;
  justify-content: space-between;
  margin-top: 8px;
  padding-top: 12px;
  border-top: 1px solid #e5e7eb;
  font-size: 16px;
}
.rp-cost-total b {
  color: var(--pc-primary);
  font-size: 20px;
}
.rp-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 16px;
  background: #fff;
  border: 1px solid #e8eaf0;
  border-radius: 8px;
  padding: 12px 16px;
  position: sticky;
  bottom: 0;
}
.rp-btns {
  display: flex;
  gap: 8px;
}
.rp-primary {
  background: var(--pc-primary) !important;
  border-color: var(--pc-primary) !important;
}
</style>

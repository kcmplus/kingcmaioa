<script lang="ts" setup>
import { computed, reactive, ref, watch } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { create, getInfo, update } from '#/api/kcg/productCenter';
import {
  BRAND_OPTIONS,
  CATEGORY1_OPTIONS,
  CURRENCY_OPTIONS,
  MATERIAL_TYPE_OPTIONS,
  PRODUCT_TYPE_OPTIONS,
  SALE_STATUS_OPTIONS,
  TAG_OPTIONS,
  VIRTUAL_CATEGORY_OPTIONS,
  parseImages,
} from './helper/options';

const emit = defineEmits(['register', 'reload']);
const { createMessage } = useMessage();
const isEdit = ref(false);
const formRef = ref();
const imageList = ref<any[]>([]);
const virtualCats = ref<string[]>([]);
const tags = ref<string[]>([]);
/** 避免回填详情时触发 watch 覆盖已有成本价 */
const loadingDetail = ref(false);

const form = reactive<Recordable>({
  id: undefined,
  skuCode: undefined, // V1.0 AC01: manual required, unique
  spuCode: undefined,
  productName: undefined,
  productNameEn: undefined,
  shortName: undefined,
  barcode: undefined,
  productType: 'standard',
  materialType: 'finished',
  brand: undefined,
  category1: undefined,
  category2: undefined,
  category3: undefined,
  purchasePrice: undefined,
  firstMileFee: undefined,
  salePrice: undefined,
  marketPrice: undefined,
  costPrice: undefined,
  protectedPrice: undefined,
  currency: 'CNY',
  productDesc: undefined,
  orderRemark: undefined,
  internalRemark: undefined,
  saleStatus: 'pending',
  availableStock: undefined,
  disabledMark: 0,
  grossMargin: undefined,
});

const title = computed(() => (isEdit.value ? '编辑商品' : '新增商品'));

const rules = {
  productName: [{ required: true, message: '请输入商品名称' }],
  productType: [{ required: true, message: '请选择商品类型' }],
  materialType: [{ required: true, message: '请选择商品属性' }],
  brand: [{ required: true, message: '请选择品牌' }],
  category1: [{ required: true, message: '请选择一级类目' }],
  category2: [{ required: true, message: '请输入二级类目' }],
  salePrice: [{ required: true, message: '请输入基本售价' }],
  currency: [{ required: true, message: '请选择币种' }],
};

const [registerPopup, { closePopup, changeLoading, changeOkLoading }] = usePopupInner(init);

/**
 * 成本价 = 头程费用 + 商品采购价
 * 毛利率 = (基本售价 - 成本价) / 基本售价 * 100
 */
function recalcCostAndMargin() {
  const buy = Number(form.purchasePrice);
  const freight = Number(form.firstMileFee);
  const hasBuy = !Number.isNaN(buy) && form.purchasePrice !== undefined && form.purchasePrice !== null && form.purchasePrice !== '';
  const hasFreight = !Number.isNaN(freight) && form.firstMileFee !== undefined && form.firstMileFee !== null && form.firstMileFee !== '';
  if (hasBuy || hasFreight) {
    form.costPrice = Number(((hasBuy ? buy : 0) + (hasFreight ? freight : 0)).toFixed(4));
  } else {
    form.costPrice = undefined;
  }
  const sale = Number(form.salePrice);
  if (form.costPrice != null && !Number.isNaN(sale) && sale > 0) {
    form.grossMargin = Number((((sale - Number(form.costPrice)) / sale) * 100).toFixed(2));
  } else {
    form.grossMargin = undefined;
  }
}

watch(
  () => [form.purchasePrice, form.firstMileFee, form.salePrice],
  () => {
    if (loadingDetail.value) return;
    recalcCostAndMargin();
  },
);

function resetForm() {
  Object.keys(form).forEach((k) => {
    form[k] = undefined;
  });
  form.productType = 'standard';
  form.materialType = 'finished';
  form.currency = 'CNY';
  form.saleStatus = 'pending';
  form.disabledMark = 0;
  imageList.value = [];
  virtualCats.value = [];
  tags.value = [];
}

async function init(data: { id?: string } = {}) {
  resetForm();
  isEdit.value = !!data.id;
  if (!data.id) return;
  changeLoading(true);
  loadingDetail.value = true;
  try {
    const res = await getInfo(data.id);
    const info = res?.data || res || {};
    Object.assign(form, info);
    imageList.value = parseImages(info.productImages);
    virtualCats.value = (info.virtualCategory || '').split(',').filter(Boolean);
    tags.value = (info.productTags || '').split(',').filter(Boolean);
    // 若库中无成本价，按采购价补算一次
    if (form.costPrice == null || form.costPrice === '') {
      recalcCostAndMargin();
    }
  } finally {
    loadingDetail.value = false;
    changeLoading(false);
  }
}

function scrollTo(id: string) {
  const el = document.getElementById(id);
  el?.scrollIntoView({ behavior: 'smooth', block: 'start' });
}

async function handleSubmit() {
  try {
    await formRef.value?.validate();
  } catch {
    return;
  }
  changeOkLoading(true);
  try {
    recalcCostAndMargin();
    const payload = {
      ...form,
      productImages: JSON.stringify(imageList.value || []),
      virtualCategory: virtualCats.value.join(','),
      productTags: tags.value.join(','),
    };
    if (isEdit.value) {
      await update(payload);
      createMessage.success('保存成功');
    } else {
      await create(payload);
      createMessage.success('创建成功');
    }
    closePopup();
    emit('reload');
  } finally {
    changeOkLoading(false);
  }
}
</script>

<template>
  <BasicPopup
    class="full-popup vx-product-popup"
    v-bind="$attrs"
    @register="registerPopup"
    :title="title"
    show-ok-btn
    ok-text="保存"
    destroy-on-close
    @ok="handleSubmit"
  >
    <div class="vx-form-scroll">
      <div class="vx-form-page">
        <div class="vx-form-head">
          <div class="vx-form-head-title">基础信息</div>
          <div class="vx-form-anchors">
            <a @click.prevent="scrollTo('sec-identity')">商品身份</a>
            <span>、</span>
            <a @click.prevent="scrollTo('sec-category')">分类品牌</a>
            <span>、</span>
            <a @click.prevent="scrollTo('sec-price')">价格与说明</a>
          </div>
        </div>

        <a-form ref="formRef" :model="form" :rules="rules" layout="vertical" class="vx-form">
          <!-- 商品身份 -->
          <div id="sec-identity" class="vx-anchor-block">
            <a-row :gutter="16">
              <a-col :span="8">
                <a-form-item label="系统商品ID">
                  <a-input :value="form.id || ''" disabled placeholder="系统自动生成" />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="SKU编码" name="skuCode">
                  <a-input
                    v-model:value="form.skuCode"
                    :disabled="isEdit"
                    :placeholder="isEdit ? '' : '留空则系统自动生成'"
                  />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="商品名称" name="productName">
                  <a-input v-model:value="form.productName" placeholder="请输入商品名称" />
                </a-form-item>
              </a-col>

              <a-col :span="8">
                <a-form-item label="SPU编码" name="spuCode">
                  <a-input v-model:value="form.spuCode" placeholder="可手工填写，便于同款分组" />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="英文名称" name="productNameEn">
                  <a-input v-model:value="form.productNameEn" placeholder="请输入英文名称" />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="商品简称" name="shortName">
                  <a-input v-model:value="form.shortName" placeholder="用于标签和单据显示" />
                </a-form-item>
              </a-col>

              <a-col :span="8">
                <a-form-item label="商品条码/UPC" name="barcode">
                  <a-input v-model:value="form.barcode" placeholder="EAN-13 / UPC" />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="商品类型" name="productType">
                  <a-select v-model:value="form.productType" :options="PRODUCT_TYPE_OPTIONS" placeholder="请选择" />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="商品属性" name="materialType">
                  <a-select v-model:value="form.materialType" :options="MATERIAL_TYPE_OPTIONS" placeholder="请选择" />
                </a-form-item>
              </a-col>
            </a-row>
          </div>

          <!-- 分类品牌 -->
          <div id="sec-category" class="vx-anchor-block">
            <a-row :gutter="16">
              <a-col :span="8">
                <a-form-item label="一级类目" name="category1">
                  <a-select v-model:value="form.category1" :options="CATEGORY1_OPTIONS" placeholder="请选择" />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="二级类目" name="category2">
                  <a-input v-model:value="form.category2" placeholder="请输入二级类目" />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="三级类目" name="category3">
                  <a-input v-model:value="form.category3" placeholder="请输入三级类目" />
                </a-form-item>
              </a-col>

              <a-col :span="8">
                <a-form-item label="虚拟分类">
                  <a-select
                    v-model:value="virtualCats"
                    mode="multiple"
                    :options="VIRTUAL_CATEGORY_OPTIONS"
                    placeholder="请选择"
                    allow-clear
                  />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="品牌" name="brand">
                  <a-select v-model:value="form.brand" :options="BRAND_OPTIONS" placeholder="请选择" />
                </a-form-item>
              </a-col>

              <a-col :span="8">
                <a-form-item label="商品标签">
                  <a-select v-model:value="tags" mode="multiple" :options="TAG_OPTIONS" placeholder="可多选" allow-clear />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="销售状态" name="saleStatus">
                  <a-select v-model:value="form.saleStatus" :options="SALE_STATUS_OPTIONS" />
                </a-form-item>
              </a-col>
            </a-row>
          </div>

          <!-- 价格与说明 -->
          <div id="sec-price" class="vx-anchor-block">
            <a-row :gutter="16">
              <a-col :span="8">
                <a-form-item label="基本售价" name="salePrice">
                  <a-input-number
                    v-model:value="form.salePrice"
                    :min="0"
                    :precision="2"
                    style="width: 100%"
                    :addon-before="'¥'"
                    placeholder="0.00"
                  />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="市场/品牌价" name="marketPrice">
                  <a-input-number
                    v-model:value="form.marketPrice"
                    :min="0"
                    :precision="2"
                    style="width: 100%"
                    :addon-before="'¥'"
                    placeholder="0.00"
                  />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="采购参考价" name="purchasePrice">
                  <a-input-number
                    v-model:value="form.purchasePrice"
                    :min="0"
                    :precision="2"
                    style="width: 100%"
                    :addon-before="'¥'"
                    placeholder="0.00"
                  />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="头程费用" name="firstMileFee">
                  <a-input-number
                    v-model:value="form.firstMileFee"
                    :min="0"
                    :precision="2"
                    style="width: 100%"
                    :addon-before="'¥'"
                    placeholder="0.00"
                  />
                </a-form-item>
              </a-col>

              <a-col :span="8">
                <a-form-item label="成本价" name="costPrice">
                  <a-input-number
                    v-model:value="form.costPrice"
                    disabled
                    :precision="4"
                    style="width: 100%"
                    :addon-before="'¥'"
                    placeholder="头程+采购价"
                  />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="保价金额" name="protectedPrice">
                  <a-input-number
                    v-model:value="form.protectedPrice"
                    :min="0"
                    :precision="2"
                    style="width: 100%"
                    :addon-before="'¥'"
                    placeholder="0.00"
                  />
                </a-form-item>
              </a-col>
              <a-col :span="8">
                <a-form-item label="币种" name="currency">
                  <a-select v-model:value="form.currency" :options="CURRENCY_OPTIONS" />
                </a-form-item>
              </a-col>

              <a-col :span="8">
                <a-form-item label="毛利率(%)">
                  <a-input-number v-model:value="form.grossMargin" disabled :precision="2" style="width: 100%" placeholder="系统计算" />
                </a-form-item>
              </a-col>
              <a-col :span="16">
                <a-form-item label="商品主图">
                  <kingcmaioa-upload-img
                    v-model:value="imageList"
                    show-type="dragger"
                    :limit="5"
                    tip-text="拖拽图片到此处，或点击上传；支持 JPG / PNG，最多 5 张"
                  />
                </a-form-item>
              </a-col>

              <a-col :span="12">
                <a-form-item label="商品描述" name="productDesc">
                  <a-textarea v-model:value="form.productDesc" :rows="4" placeholder="请输入商品卖点、用途和食用方法" />
                </a-form-item>
              </a-col>
              <a-col :span="12">
                <a-form-item label="订单留言备注" name="orderRemark">
                  <a-textarea v-model:value="form.orderRemark" :rows="4" placeholder="自动带入订单的提醒" />
                </a-form-item>
              </a-col>
              <a-col :span="24">
                <a-form-item label="内部备注" name="internalRemark">
                  <a-textarea v-model:value="form.internalRemark" :rows="3" placeholder="仅内部人员可见" />
                </a-form-item>
              </a-col>
            </a-row>
          </div>
        </a-form>
      </div>
    </div>
  </BasicPopup>
</template>

<style scoped lang="scss">
.vx-form-scroll {
  height: 100%;
  overflow-x: hidden;
  overflow-y: auto;
  -webkit-overflow-scrolling: touch;
}

.vx-form-page {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px 24px 48px;
  background: #fff;
  min-height: 100%;
  box-sizing: border-box;
}

.vx-form-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #f0eef5;
}

.vx-form-head-title {
  font-size: 18px;
  font-weight: 700;
  color: #4b465c;
}

.vx-form-anchors {
  font-size: 13px;
  color: #a5a3ae;

  a {
    color: #7367f0;
    cursor: pointer;
    &:hover {
      text-decoration: underline;
    }
  }
}

.vx-anchor-block {
  scroll-margin-top: 12px;
}

:deep(.ant-form-item-label > label) {
  color: #5d596c;
  font-weight: 500;
}

:deep(.ant-input-disabled),
:deep(.ant-input-number-disabled) {
  color: #5d596c;
  background: #f3f2f7 !important;
}
</style>

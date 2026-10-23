<script lang="ts" setup>
import { computed, ref } from 'vue';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { getInfo } from '#/api/kcg/productCenter';
import {
  BRAND_OPTIONS,
  CATEGORY1_OPTIONS,
  MATERIAL_TYPE_OPTIONS,
  PRODUCT_TYPE_OPTIONS,
  SALE_STATUS_OPTIONS,
  firstImageUrl,
  labelOf,
  parseImages,
} from './helper/options';

defineEmits(['register']);

const info = ref<Recordable>({});
const images = ref<any[]>([]);

const [registerPopup, { changeLoading }] = usePopupInner(init);

const statusLabel = computed(() => labelOf(SALE_STATUS_OPTIONS, info.value.saleStatus));
const materialLabel = computed(() => labelOf(MATERIAL_TYPE_OPTIONS, info.value.materialType));
const typeLabel = computed(() => labelOf(PRODUCT_TYPE_OPTIONS, info.value.productType));

async function init(data: { id?: string } = {}) {
  info.value = {};
  images.value = [];
  if (!data.id) return;
  changeLoading(true);
  try {
    const res = await getInfo(data.id);
    info.value = res?.data || res || {};
    images.value = parseImages(info.value.productImages);
  } finally {
    changeLoading(false);
  }
}
</script>

<template>
  <BasicPopup class="full-popup" v-bind="$attrs" @register="registerPopup" title="商品详情" :show-ok-btn="false">
    <div class="vx-detail-scroll">
      <div class="vx-detail-wrap">
        <div class="vx-detail-hero">
          <div class="vx-detail-thumb">
            <img v-if="firstImageUrl(info.productImages)" :src="firstImageUrl(info.productImages)" alt="" />
            <span v-else>{{ (info.productName || '?').slice(0, 1) }}</span>
          </div>
          <div>
            <h3>{{ info.productName || '-' }}</h3>
            <p>{{ info.shortName || info.productNameEn || '—' }}</p>
            <a-tag color="purple">{{ statusLabel }}</a-tag>
            <a-tag>{{ typeLabel }}</a-tag>
            <a-tag>{{ materialLabel }}</a-tag>
          </div>
        </div>

        <a-descriptions :column="2" bordered size="small" class="vx-desc">
          <a-descriptions-item label="SKU">{{ info.skuCode || '-' }}</a-descriptions-item>
          <a-descriptions-item label="SPU">{{ info.spuCode || '-' }}</a-descriptions-item>
          <a-descriptions-item label="条码">{{ info.barcode || '-' }}</a-descriptions-item>
          <a-descriptions-item label="品牌">{{ labelOf(BRAND_OPTIONS, info.brand) }}</a-descriptions-item>
          <a-descriptions-item label="类目" :span="2">
            {{ labelOf(CATEGORY1_OPTIONS, info.category1) }}
            <template v-if="info.category2"> / {{ info.category2 }}</template>
            <template v-if="info.category3"> / {{ info.category3 }}</template>
          </a-descriptions-item>
          <a-descriptions-item label="基本售价">{{ info.salePrice ?? '-' }} {{ info.currency || 'CNY' }}</a-descriptions-item>
          <a-descriptions-item label="市场价">{{ info.marketPrice ?? '-' }}</a-descriptions-item>
          <a-descriptions-item label="采购价">{{ info.purchasePrice ?? '-' }}</a-descriptions-item>
          <a-descriptions-item label="头程费用">{{ info.firstMileFee ?? '-' }}</a-descriptions-item>
          <a-descriptions-item label="成本价">{{ info.costPrice ?? '-' }}</a-descriptions-item>
          <a-descriptions-item label="标签">{{ info.productTags || '-' }}</a-descriptions-item>
          <a-descriptions-item label="描述" :span="2">{{ info.productDesc || '-' }}</a-descriptions-item>
          <a-descriptions-item label="订单备注" :span="2">{{ info.orderRemark || '-' }}</a-descriptions-item>
          <a-descriptions-item label="内部备注" :span="2">{{ info.internalRemark || '-' }}</a-descriptions-item>
        </a-descriptions>

        <div v-if="images.length" class="vx-gallery">
          <kingcmaioa-upload-img v-model:value="images" disabled detailed />
        </div>
      </div>
    </div>
  </BasicPopup>
</template>

<style scoped lang="scss">
.vx-detail-scroll {
  height: 100%;
  overflow-x: hidden;
  overflow-y: auto;
  -webkit-overflow-scrolling: touch;
}

.vx-detail-wrap {
  padding: 16px 16px 40px;
  background: #f8f7fa;
  min-height: 100%;
  box-sizing: border-box;
}

.vx-detail-hero {
  display: flex;
  gap: 16px;
  align-items: center;
  margin-bottom: 20px;
  padding: 16px;
  background: linear-gradient(135deg, rgba(115, 103, 240, 0.12), rgba(255, 255, 255, 0.9));
  border-radius: 12px;
  border: 1px solid #ebe9f1;

  h3 {
    margin: 0;
    color: #4b465c;
  }

  p {
    margin: 4px 0 8px;
    color: #a5a3ae;
  }
}

.vx-detail-thumb {
  width: 72px;
  height: 72px;
  border-radius: 12px;
  overflow: hidden;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #7367f0;
  font-size: 28px;
  font-weight: 700;
  flex-shrink: 0;

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
}

.vx-desc {
  margin-bottom: 16px;
  background: #fff;
}

.vx-gallery {
  margin-top: 12px;
  padding: 12px;
  background: #fff;
  border-radius: 10px;
}
</style>

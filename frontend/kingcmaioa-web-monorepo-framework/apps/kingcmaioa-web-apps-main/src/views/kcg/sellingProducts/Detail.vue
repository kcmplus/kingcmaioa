<script lang="ts" setup>
/**
 * 采购需求池 · 需求商品详情（美国销售查看主数据与参考报价）
 */
import { computed, ref } from 'vue';
import { PlusOutlined } from '@ant-design/icons-vue';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { useMessage } from '@kingcmaioa/hooks';
import { useI18n } from '@vben/locales';
import { getInfo, getSupplierQuotes } from '#/api/kcg/productCenter';
import {
  BRAND_OPTIONS,
  VERIFY_STATUS_LABELS,
  firstImageUrl,
  labelOf,
  parseImages,
} from '#/views/kcg/productCenter/helper/options';
import { money, packText } from './helper/utils';

const emit = defineEmits<{
  register: [any];
  add: [record: Recordable];
  openChange: [open: boolean];
}>();
function onPopupOpenChange(open: boolean) {
  emit('openChange', open);
}

const { createMessage } = useMessage();
const { t, locale } = useI18n();

const info = ref<Recordable>({});
const suppliers = ref<any[]>([]);
const images = ref<any[]>([]);
const packageImages = ref<any[]>([]);
const previewOpen = ref(false);
const previewList = ref<string[]>([]);
const previewKind = ref<'main' | 'pack' | null>(null);

const productCode = computed(
  () => info.value.kcgId || info.value.skuCode || pickId(info.value) || '-',
);
const title = computed(() => `${t('kcg.sellingProducts.detailTitle')} · ${productCode.value}`);
const previewTitle = computed(() => {
  if (!previewKind.value) return '';
  return previewKind.value === 'main'
    ? t('kcg.sellingProducts.mainImage')
    : t('kcg.sellingProducts.packageImage');
});
const unit = computed(() => info.value.salesUnit || t('kcg.sellingProducts.unitFallback'));
const displayName = computed(() =>
  info.value.productName || '-',
);
const brandText = computed(() => labelOf(BRAND_OPTIONS, info.value.brand) || info.value.brand || '-');
const specText = computed(() => {
  const content = info.value.netContent || info.value.specModel;
  if (content && info.value.salesUnit) return `${content} / ${info.value.salesUnit}`;
  if (content) return String(content);
  return info.value.specModel || '-';
});
const packSpec = computed(() => packText(info.value) || '-');
const mainThumb = computed(() => firstImageUrl(info.value.productImages || info.value.mainImage));
const detailParams = computed(() => {
  const gw = info.value.grossWeight != null
    ? `${t('kcg.sellingProducts.grossWeight')} ${info.value.grossWeight}kg`
    : '';
  const size =
    info.value.lengthCm != null || info.value.widthCm != null || info.value.heightCm != null
      ? `${info.value.lengthCm ?? '-'}×${info.value.widthCm ?? '-'}×${info.value.heightCm ?? '-'}cm`
      : '';
  return [gw, size].filter(Boolean).join(' · ') || '-';
});

const supplierColumns = computed(() => [
  { title: t('kcg.sellingProducts.supplier'), key: 'supplier', dataIndex: 'supplierName' },
  { title: t('kcg.sellingProducts.supplierRegion'), key: 'region', width: 140 },
  { title: t('kcg.sellingProducts.referencePrice'), key: 'price', width: 160 },
  { title: t('kcg.sellingProducts.minimumOrder'), key: 'moq', width: 100 },
  { title: t('kcg.sellingProducts.shelfLifeRequirement'), key: 'shelf', width: 120 },
  { title: t('kcg.sellingProducts.documentStatus'), key: 'doc', width: 100 },
  { title: t('kcg.sellingProducts.default'), key: 'def', width: 80, align: 'center' as const },
]);

function pickId(d: Recordable = {}) {
  return String(d.id || d.f_id || d.F_ID || '').trim();
}

function regionOf(s: any) {
  const parts = [s.supplierRegion, s.countryCity, s.region, s.city].filter(Boolean);
  const uniq = [...new Set(parts.map((x) => String(x).trim()).filter(Boolean))];
  return uniq.join(' / ') || '-';
}

function priceOf(s: any) {
  if (s.supplierPurchasePrice == null) return '-';
  const cur = (s.currency || 'CNY').toUpperCase();
  const u = s.purchaseUnit || unit.value;
  const n = Number(s.supplierPurchasePrice);
  return `${cur} ${Number.isFinite(n) ? money(n) : s.supplierPurchasePrice} / ${u}`;
}

function moqOf(s: any) {
  if (s.moq == null || s.moq === '') return '-';
  return `${s.moq} ${s.purchaseUnit || unit.value}`;
}

function shelfOf(s: any) {
  if (s.shelfLifeMonths != null && s.shelfLifeMonths !== '') {
    return t('kcg.sellingProducts.shelfLifeMonths', { months: s.shelfLifeMonths });
  }
  if (s.remainMonths != null && s.remainMonths !== '') {
    return t('kcg.sellingProducts.remainingShelfLifeMonths', { months: s.remainMonths });
  }
  if (info.value.shelfLifePromise) return String(info.value.shelfLifePromise);
  if (info.value.shelfLifeDays != null) {
    return t('kcg.sellingProducts.shelfLifeMonths', {
      months: Math.round(Number(info.value.shelfLifeDays) / 30),
    });
  }
  return '-';
}

function docStatusOf(s: any) {
  const v = s.verifyStatus || s.docStatus;
  if (!v) return t('kcg.sellingProducts.pendingVerification');
  if (v === 'passed' || v === 'consistent' || v === 'verified') {
    return t('kcg.sellingProducts.verified');
  }
  const statusKey: Record<string, string> = {
    pending: 'statusPending',
    auditing: 'statusAuditing',
    us_label: 'statusLabelVerified',
    mismatch: 'statusMismatch',
    rejected: 'statusRejected',
  };
  if (statusKey[v]) return t(`kcg.sellingProducts.${statusKey[v]}`);
  return VERIFY_STATUS_LABELS[v] || v;
}

function imgUrls(list: any[]) {
  return list.map((f) => (typeof f === 'string' ? f : f?.url || f?.thumbUrl || '')).filter(Boolean);
}

function openPreview(kind: 'main' | 'pack') {
  const list = kind === 'main' ? images.value : packageImages.value;
  const urls = imgUrls(list);
  if (!urls.length) {
    createMessage.info(t('kcg.sellingProducts.noImages'));
    return;
  }
  previewKind.value = kind;
  previewList.value = urls;
  previewOpen.value = true;
}

function onIngredientLink() {
  createMessage.info(t('kcg.sellingProducts.viewIngredientInfo'));
}

function onAdd() {
  if (!pickId(info.value)) return;
  emit('add', { ...info.value });
}

const [registerPopup, { changeLoading }] = usePopupInner(init);

async function init(data: { id?: string; record?: Recordable } = {}) {
  info.value = { ...(data.record || {}) };
  if (!info.value.id) info.value.id = data.id || pickId(info.value);
  images.value = parseImages(info.value.productImages || info.value.mainImage);
  packageImages.value = parseImages(info.value.packageImage);
  suppliers.value = [];

  const id = data.id || pickId(info.value);
  if (!id) return;
  changeLoading(true);
  try {
    const res = await getInfo(id);
    const detail = (res as any)?.data || res || {};
    if (detail && (pickId(detail) || detail.productName)) {
      info.value = { ...detail, id: pickId(detail) || id };
      images.value = parseImages(detail.productImages || detail.mainImage);
      packageImages.value = parseImages(detail.packageImage);
      const fromDetail = detail.tableSupplier || detail.suppliers || detail.supplierQuotes;
      if (Array.isArray(fromDetail) && fromDetail.length) suppliers.value = fromDetail;
    }
    const q = await getSupplierQuotes(id).catch(() => null);
    const quotes = (q as any)?.data || q;
    if (Array.isArray(quotes) && quotes.length) suppliers.value = quotes;
  } catch (e) {
    console.warn('[SellingProducts Detail] load failed', e);
  } finally {
    changeLoading(false);
  }
}
</script>

<template>
  <BasicPopup
    class="full-popup"
    v-bind="$attrs"
    @register="registerPopup"
    @open-change="onPopupOpenChange"
    :title="title"
    destroy-on-close
  >
    <div class="cd-page">
      <div class="cd-crumb">{{ t('kcg.sellingProducts.breadcrumb') }} / {{ productCode }}</div>

      <div class="cd-head">
        <div class="cd-head-left">
          <h1 class="cd-title">{{ title }}</h1>
          <p class="cd-desc">{{ t('kcg.sellingProducts.detailDescription') }}</p>
        </div>
        <a-button type="primary" class="cd-add-btn" @click="onAdd">
          <PlusOutlined />
          {{ t('kcg.directPurchase.createDemandOrder') }}
        </a-button>
      </div>

      <!-- 商品信息 -->
      <section class="cd-card">
        <div class="cd-sec-title">{{ t('kcg.sellingProducts.productInformation') }}</div>
        <div class="cd-product">
          <div class="cd-thumb">
            <img v-if="mainThumb" :src="mainThumb" alt="" />
            <span v-else>{{ t('kcg.sellingProducts.productImage') }}</span>
          </div>
          <div class="cd-fields">
            <div class="cd-field">
              <span class="cd-label">{{ t('kcg.sellingProducts.productName') }}</span>
              <span class="cd-value">{{ displayName }}</span>
            </div>
            <div class="cd-field">
              <span class="cd-label">{{ t('kcg.sellingProducts.productId') }}</span>
              <span class="cd-value">{{ productCode }}</span>
            </div>
            <div class="cd-field">
              <span class="cd-label">{{ t('kcg.sellingProducts.barcode') }}</span>
              <span class="cd-value">{{ info.barcode || '-' }}</span>
            </div>
            <div class="cd-field">
              <span class="cd-label">{{ t('kcg.sellingProducts.brand') }}</span>
              <span class="cd-value">{{ brandText }}</span>
            </div>
            <div class="cd-field">
              <span class="cd-label">{{ t('kcg.sellingProducts.specification') }}</span>
              <span class="cd-value">{{ specText }}</span>
            </div>
            <div class="cd-field">
              <span class="cd-label">{{ t('kcg.sellingProducts.casePack') }}</span>
              <span class="cd-value">{{ packSpec }}</span>
            </div>
          </div>
        </div>
      </section>

      <!-- 合规供货候选 -->
      <section class="cd-card">
        <div class="cd-sec-title">{{ t('kcg.sellingProducts.qualifiedSuppliers') }}</div>
        <a-table
          size="middle"
          :columns="supplierColumns"
          :data-source="suppliers"
          :pagination="false"
          :row-key="(r: any) => r.id || r.supplierId || r.supplierCode"
          bordered
          class="cd-table"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'supplier'">
              <a class="cd-link">{{ record.supplierName || record.supplierCode || '-' }}</a>
            </template>
            <template v-else-if="column.key === 'region'">{{ regionOf(record) }}</template>
            <template v-else-if="column.key === 'price'">{{ priceOf(record) }}</template>
            <template v-else-if="column.key === 'moq'">{{ moqOf(record) }}</template>
            <template v-else-if="column.key === 'shelf'">{{ shelfOf(record) }}</template>
            <template v-else-if="column.key === 'doc'">{{ docStatusOf(record) }}</template>
            <template v-else-if="column.key === 'def'">
              <span v-if="Number(record.isDefaultSupplier) === 1" class="cd-default">{{ t('kcg.sellingProducts.default') }}</span>
              <span v-else class="cd-muted">—</span>
            </template>
          </template>
        </a-table>
        <div v-if="!suppliers.length" class="cd-empty">{{ t('kcg.sellingProducts.noSupplierQuotes') }}</div>
      </section>

      <!-- 商品资料 -->
      <section class="cd-card">
        <div class="cd-sec-title">{{ t('kcg.sellingProducts.productDocuments') }}</div>
        <div class="cd-docs">
          <div class="cd-field">
            <span class="cd-label">{{ t('kcg.sellingProducts.mainImage') }}</span>
            <a class="cd-link" @click="openPreview('main')">{{ t('kcg.sellingProducts.imageCountPreview', { count: images.length }) }}</a>
          </div>
          <div class="cd-field">
            <span class="cd-label">{{ t('kcg.sellingProducts.packageImage') }}</span>
            <a class="cd-link" @click="openPreview('pack')">{{ t('kcg.sellingProducts.imageCountPreview', { count: packageImages.length }) }}</a>
          </div>
          <div class="cd-field">
            <span class="cd-label">{{ t('kcg.sellingProducts.supplierIngredients') }}</span>
            <a class="cd-link" @click="onIngredientLink">{{ t('kcg.sellingProducts.viewProductDetails') }}</a>
          </div>
          <div class="cd-field">
            <span class="cd-label">{{ t('kcg.sellingProducts.detailedParameters') }}</span>
            <span class="cd-value">{{ detailParams }}</span>
          </div>
        </div>
      </section>

      <div class="cd-tip">{{ t('kcg.sellingProducts.purchasePriceNotice') }}</div>
    </div>

    <a-modal
      v-model:open="previewOpen"
      :title="previewTitle"
      :footer="null"
      :centered="true"
      :width="720"
      destroy-on-close
    >
      <div class="cd-preview">
        <a-image-preview-group>
          <a-image v-for="(url, i) in previewList" :key="i" :src="url" :width="160" />
        </a-image-preview-group>
      </div>
    </a-modal>
  </BasicPopup>
</template>

<style scoped>
.cd-page {
  --cd-primary: #2f6bff;
  --cd-text: #1e3a5f;
  --cd-muted: #8b93a7;
  --cd-border: #e8ecf3;
  padding: 8px 20px 28px;
  background: #f5f7fb;
  min-height: 100%;
  color: var(--cd-text);
}
.cd-crumb {
  font-size: 12px;
  color: var(--cd-muted);
  margin-bottom: 10px;
}
.cd-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 16px;
}
.cd-title {
  margin: 0;
  font-size: 22px;
  font-weight: 700;
  color: #1f2937;
  line-height: 1.3;
}
.cd-desc {
  margin: 6px 0 0;
  font-size: 13px;
  color: var(--cd-muted);
  line-height: 1.5;
  max-width: 720px;
}
.cd-add-btn {
  height: 36px !important;
  padding: 0 16px !important;
  background: var(--cd-primary) !important;
  border-color: var(--cd-primary) !important;
  font-weight: 600 !important;
  flex-shrink: 0;
}
.cd-card {
  background: #fff;
  border: 1px solid var(--cd-border);
  border-radius: 12px;
  padding: 16px 18px 18px;
  margin-bottom: 14px;
}
.cd-sec-title {
  font-size: 15px;
  font-weight: 700;
  color: #1f2937;
  margin-bottom: 14px;
}
.cd-product {
  display: grid;
  grid-template-columns: 120px minmax(0, 1fr);
  gap: 20px;
  align-items: start;
}
.cd-thumb {
  width: 120px;
  height: 120px;
  border-radius: 10px;
  background: #f7f0e8;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  color: #9aa3b5;
  font-size: 13px;
  flex-shrink: 0;
}
.cd-thumb img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}
.cd-fields,
.cd-docs {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px 28px;
}
.cd-field {
  display: grid;
  grid-template-columns: 96px minmax(0, 1fr);
  gap: 8px;
  align-items: baseline;
  font-size: 13px;
  line-height: 1.5;
}
.cd-label {
  color: var(--cd-muted);
  flex-shrink: 0;
}
.cd-value {
  color: var(--cd-text);
  font-weight: 500;
  word-break: break-all;
}
.cd-link {
  color: var(--cd-primary);
  cursor: pointer;
  font-weight: 500;
}
.cd-link:hover {
  opacity: 0.85;
}
.cd-table :deep(.ant-table-thead > tr > th) {
  background: #f7f9fc !important;
  font-weight: 600;
  color: #4b5563;
}
.cd-default {
  color: var(--cd-primary);
  font-weight: 650;
}
.cd-muted {
  color: #c0c6d4;
}
.cd-empty {
  text-align: center;
  color: var(--cd-muted);
  padding: 20px 0 8px;
  font-size: 13px;
}
.cd-tip {
  margin-top: 4px;
  padding: 12px 16px;
  border-radius: 10px;
  background: #fff8ee;
  border: 1px solid #ffe2b8;
  color: #9a6b2f;
  font-size: 13px;
  line-height: 1.55;
}
.cd-preview {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}
@media (max-width: 800px) {
  .cd-product {
    grid-template-columns: 1fr;
  }
  .cd-fields,
  .cd-docs {
    grid-template-columns: 1fr;
  }
  .cd-head {
    flex-direction: column;
  }
}
</style>

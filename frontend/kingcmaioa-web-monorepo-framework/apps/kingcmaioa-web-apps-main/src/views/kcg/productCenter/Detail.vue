<script lang="ts" setup>
import { computed, nextTick, ref } from 'vue';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { createImgPreview } from '@kingcmaioa/ui';
import Preview from '#/components/Kingcmaioa/upload/src/Preview.vue';
import { useMessage } from '@kingcmaioa/hooks';
import {
  audit,
  getClueOrders,
  getInfo,
  getStoreOrders,
  getSupplierQuotes,
  setDefaultSupplier,
  submitAudit,
  syncCluePool,
} from '#/api/kcg/productCenter';
import KcgLazyImg from '../_shared/KcgLazyImg.vue';
import {
  BRAND_OPTIONS,
  CATEGORY1_OPTIONS,
  CLUE_SYNC_OPTIONS,
  CURRENCY_OPTIONS,
  DETAIL_TABS,
  INGREDIENT_STATUS_OPTIONS,
  KCG_DICT_CODES,
  PRODUCT_AUDIT_STATUS_OPTIONS,
  PRODUCT_STATUS_OPTIONS,
  PURCHASE_UNIT_OPTIONS,
  UNIT_OPTIONS,
  VERIFY_STATUS_LABELS,
  firstImageUrl,
  formatTime,
  labelOf,
  loadDictOptions,
  optionStyleOf,
  parseImages,
  parseJsonList,
  resolveMediaUrl,
  resolveOriginalUrl,
  withStyleFallback,
} from './helper/options';
import type { DictOption } from './helper/options';

const brandOptions = ref<DictOption[]>(withStyleFallback(BRAND_OPTIONS));
const categoryOptions = ref<DictOption[]>(withStyleFallback(CATEGORY1_OPTIONS));
loadDictOptions(KCG_DICT_CODES.brand, BRAND_OPTIONS).then((d) => { brandOptions.value = d; });
loadDictOptions(KCG_DICT_CODES.category, CATEGORY1_OPTIONS).then((d) => { categoryOptions.value = d; });

const emit = defineEmits(['register', 'edit', 'openChange', 'audited']);
function onPopupOpenChange(open: boolean) {
  emit('openChange', open);
}
const { createMessage } = useMessage();
const [registerAuditModal, { openModal: openAuditModal, closeModal: closeAuditModal }] = useModal();
const auditResult = ref<'pass' | 'reject'>('pass');
const auditComment = ref('');
const auditSubmitting = ref(false);
/** internal=内部审核 supplier=供应商审核 */
const auditType = ref<'internal' | 'supplier'>('internal');

const info = ref<Recordable>({});
const suppliers = ref<any[]>([]);
const warehouses = ref<any[]>([]);
const images = ref<any[]>([]);
const packageImages = ref<any[]>([]);
const ingredientFiles = ref<any[]>([]);
const clueOrders = ref<any[]>([]);
const storeOrders = ref<any[]>([]);
const activeTab = ref('basic');
const curIdx = ref(0);
const showAllQuotes = ref(false);
const orderTab = ref<'clue' | 'store'>('clue');
const bizLoading = ref(false);
const defaultLoading = ref(false);
const filePreviewRef = ref<any>(null);

const title = computed(() => (info.value.productName ? `商品详情 · ${info.value.productName}` : '商品详情'));
const initials = computed(() => String(info.value.productName || '品').trim().slice(0, 2));
const cur = computed(() => suppliers.value[curIdx.value] || null);
const unit = computed(() => labelOf(UNIT_OPTIONS, info.value.salesUnit || '盒'));
function currencyLabel(value?: string) { return labelOf(CURRENCY_OPTIONS, value || 'CNY'); }
function purchaseUnitLabel(value?: string) { return labelOf(PURCHASE_UNIT_OPTIONS, value || unit.value); }
const quotePreview = computed(() => (showAllQuotes.value ? suppliers.value : suppliers.value.slice(0, 3)));
const validQuoteCount = computed(() =>
  suppliers.value.filter((s) => s.supplierPurchasePrice != null || s.priceExpiryDate).length,
);

const priceStrip = computed(() => {
  if (info.value.priceRangeCny) return info.value.priceRangeCny;
  const prices = suppliers.value
    .filter((s) => s.supplierPurchasePrice != null)
    .map((s) => ({ c: s.currency || 'CNY', p: Number(s.supplierPurchasePrice) }));
  if (!prices.length) {
    return info.value.purchasePrice != null ? `${currencyLabel(info.value.currency)} ${info.value.purchasePrice}` : '-';
  }
  const cny = prices.filter((x) => x.c === 'CNY').map((x) => x.p);
  if (cny.length) {
    const min = Math.min(...cny);
    const max = Math.max(...cny);
    return min === max ? `${currencyLabel('CNY')} ${min.toFixed(2)} / ${unit.value}` : `${currencyLabel('CNY')} ${min.toFixed(2)}–${max.toFixed(2)} / ${unit.value}`;
  }
  const first = prices[0];
  return `${currencyLabel(first.c)} ${first.p} / ${unit.value}`;
});

const hasUsdQuote = computed(() => suppliers.value.some((s) => (s.currency || '').toUpperCase() === 'USD'));

function pickId(d: Recordable = {}) { return d.id || d.f_id || ''; }
function tag(opts: any[], v?: string) {
  const s = optionStyleOf(opts, v);
  return { color: s.tone || s.color, background: s.soft };
}
function nestedLabel(options: any[], value?: string) {
  if (!value) return '';
  const found = findNestedLabel(options || [], value);
  return found || value;
}
/** 仅在命中时返回 label；空子树返回空串，避免挡住后续兄弟节点查找（BUG-P07） */
function findNestedLabel(options: any[], value: string): string {
  for (const option of options || []) {
    if (option.value === value) return option.label || value;
    if (option.children && option.children.length) {
      const child = findNestedLabel(option.children, value);
      if (child) return child;
    }
  }
  return '';
}
const statusTag = computed(() => tag(PRODUCT_STATUS_OPTIONS, info.value.productStatus || 'enabled'));
const internalAuditTag = computed(() => tag(PRODUCT_AUDIT_STATUS_OPTIONS, info.value.productAuditStatus || 'draft'));
const supplierAuditTag = computed(() => tag(PRODUCT_AUDIT_STATUS_OPTIONS, info.value.supplierAuditStatus || 'draft'));
const ingredientTag = computed(() => tag(INGREDIENT_STATUS_OPTIONS, info.value.unifiedIngredientStatus || 'auditing'));
const clueTag = computed(() => tag(CLUE_SYNC_OPTIONS, info.value.clueSyncStatus ? '1' : '0'));
const internalAuditStatus = computed(() => info.value.productAuditStatus || 'draft');
const supplierAuditStatus = computed(() => info.value.supplierAuditStatus || 'draft');
const canSubmitInternal = computed(() => internalAuditStatus.value === 'draft' || internalAuditStatus.value === 'rejected');
const canAuditInternal = computed(() => internalAuditStatus.value === 'auditing');
const hasLinkedSupplier = computed(() =>
  suppliers.value.some((s) => !!(s?.supplierId || s?.id || s?.f_id)),
);
const canSubmitSupplier = computed(
  () =>
    hasLinkedSupplier.value
    && (supplierAuditStatus.value === 'draft' || supplierAuditStatus.value === 'rejected'),
);
const canAuditSupplier = computed(
  () => hasLinkedSupplier.value && supplierAuditStatus.value === 'auditing',
);
const auditModalTitle = computed(() => (auditType.value === 'supplier' ? '供应商审核' : '内部审核'));
const bothPassed = computed(
  () => internalAuditStatus.value === 'passed' && supplierAuditStatus.value === 'passed',
);

function verifyLabel(v?: string) {
  if (!v) return '待审核';
  return VERIFY_STATUS_LABELS[v] || v;
}
function verifyTone(v?: string) {
  if (v === 'passed' || v === 'consistent') return { color: '#15803d', background: 'rgba(40,199,111,0.14)' };
  if (v === 'us_label') return { color: '#6d5ef0', background: 'rgba(109,94,240,0.12)' };
  if (v === 'mismatch' || v === 'rejected') return { color: '#c0392b', background: 'rgba(234,84,85,0.12)' };
  return { color: '#c07a1d', background: 'rgba(255,159,67,0.14)' };
}

function mapSupplier(s: any) {
  return {
    ...s,
    quoteFile: parseJsonList(s.quoteFile),
    ingredientFile: parseJsonList(s.ingredientFile),
    certFile: parseJsonList(s.certFile),
    isDefaultSupplier: s.isDefaultSupplier ?? s.isDefault ?? 0,
  };
}

function applyInfo(raw: Recordable) {
  info.value = { ...(raw || {}) };
  if (!info.value.id) info.value.id = pickId(info.value);
  suppliers.value = (info.value.tableSupplier || info.value.suppliers || info.value.supplierQuotes || []).map(mapSupplier);
  warehouses.value = info.value.tableWarehouse || info.value.warehouses || [];
  images.value = parseImages(info.value.productImages || info.value.mainImage);
  packageImages.value = parseImages(info.value.packageImage);
  ingredientFiles.value = parseImages(info.value.unifiedIngredientFile);
  clueOrders.value = Array.isArray(info.value.clueOrders) ? info.value.clueOrders : [];
  storeOrders.value = Array.isArray(info.value.storeOrders) ? info.value.storeOrders : [];
  curIdx.value = Math.max(0, suppliers.value.findIndex((s) => Number(s.isDefaultSupplier) === 1));
  if (curIdx.value < 0) curIdx.value = 0;
  showAllQuotes.value = false;
  orderTab.value = 'clue';
}

const [registerPopup, { changeLoading, closePopup }] = usePopupInner(init);

async function loadRelated(id: string) {
  bizLoading.value = true;
  try {
    const [q, c, s] = await Promise.all([
      getSupplierQuotes(id).catch(() => null),
      getClueOrders(id).catch(() => null),
      getStoreOrders(id).catch(() => null),
    ]);
    const quotes = (q as any)?.data || q;
    if (Array.isArray(quotes) && quotes.length) {
      suppliers.value = quotes.map(mapSupplier);
      curIdx.value = Math.max(0, suppliers.value.findIndex((x) => Number(x.isDefaultSupplier) === 1));
      if (curIdx.value < 0) curIdx.value = 0;
    }
    const clue = (c as any)?.data || c;
    if (Array.isArray(clue)) clueOrders.value = clue;
    const store = (s as any)?.data || s;
    if (Array.isArray(store)) storeOrders.value = store;
  } finally {
    bizLoading.value = false;
  }
}

const coverThumbUrl = computed(() => firstImageUrl(info.value.productImages || info.value.mainImage));
const mainImageThumbs = computed(() => images.value.map((img) => resolveMediaUrl(img)));
const packageImageThumbs = computed(() => packageImages.value.map((img) => resolveMediaUrl(img)));

function previewImages(list: any[], index = 0) {
  const urls = (list || []).map((img) => resolveOriginalUrl(img)).filter(Boolean);
  if (!urls.length) return;
  createImgPreview({ imageList: urls, index: Math.min(Math.max(index, 0), urls.length - 1) });
}

async function init(data: { id?: string; record?: Recordable } = {}) {
  activeTab.value = 'basic';
  if (data.record && Object.keys(data.record).length) applyInfo(data.record);
  else applyInfo({});
  const id = data.id || pickId(data.record || {});
  if (!id) return;
  changeLoading(true);
  try {
    const res = await getInfo(id);
    const detail = (res as any)?.data || res || {};
    if (detail && (pickId(detail) || detail.productName)) applyInfo(detail);
  } catch (e) {
    console.warn('[KcgProduct Detail] getInfo failed', e);
  } finally {
    // 主档先出，关联报价/订单后台加载，避免整页长时间 Loading
    changeLoading(false);
  }
  loadRelated(id);
}

function scrollTo(key: string) {
  activeTab.value = key;
  const tab = DETAIL_TABS.find((t) => t.key === key);
  nextTick(() => {
    const el = document.getElementById(`d-${tab?.sec || ''}`);
    el?.scrollIntoView({ behavior: 'smooth', block: 'start' });
  });
}

async function onSync() {
  const id = pickId(info.value);
  if (!id) return;
  try {
    const r: any = await syncCluePool([id]);
    const data = r?.data || r || {};
    const msg = data.message || r?.msg || '已同步补货商品库';
    if (data.pending || data.success === false) createMessage.info(msg);
    else {
      createMessage.success(msg);
      info.value.clueSyncStatus = 1;
    }
  } catch (e: any) {
    createMessage.error(e?.message || '同步补货商品库失败');
  }
}

function onEdit() {
  emit('edit', pickId(info.value));
  closePopup();
}

async function onSubmitAudit(type: 'supplier' | 'internal') {
  const id = pickId(info.value);
  if (!id) return;
  if (type === 'supplier' && !hasLinkedSupplier.value) {
    createMessage.warning('请先关联供应商后再提交供应商审核');
    return;
  }
  try {
    await submitAudit(id, type);
    createMessage.success(type === 'supplier' ? '已提交供应商审核' : '已提交内部审核');
    if (type === 'supplier') info.value.supplierAuditStatus = 'auditing';
    else info.value.productAuditStatus = 'auditing';
    emit('audited');
  } catch (e: any) {
    createMessage.error(e?.message || '提交审核失败');
  }
}

function onOpenAudit(type: 'supplier' | 'internal', result: 'pass' | 'reject' = 'pass') {
  if (type === 'supplier' && !hasLinkedSupplier.value) {
    createMessage.warning('请先关联供应商后再进行供应商审核');
    return;
  }
  auditType.value = type;
  auditResult.value = result;
  auditComment.value = '';
  openAuditModal(true);
}

async function confirmAudit() {
  const id = pickId(info.value);
  if (!id) {
    closeAuditModal();
    return;
  }
  auditSubmitting.value = true;
  try {
    const pass = auditResult.value === 'pass';
    const type = auditType.value;
    const res: any = await audit(id, { pass, comment: auditComment.value || undefined, type });
    createMessage.success(res?.msg || res?.message || (pass ? '审核通过' : '已驳回'));
    if (type === 'supplier') {
      info.value.supplierAuditStatus = pass ? 'passed' : 'rejected';
      info.value.supplierAuditComment = auditComment.value || '';
    } else {
      info.value.productAuditStatus = pass ? 'passed' : 'rejected';
      info.value.auditComment = auditComment.value || '';
    }
    closeAuditModal();
    emit('audited');
  } catch (e: any) {
    createMessage.error(e?.message || '审核失败');
  } finally {
    auditSubmitting.value = false;
  }
}

async function onSetDefault(row: any) {
  const productId = pickId(info.value);
  const rowId = pickId(row);
  if (!productId || !rowId) return;
  if (Number(row.isDefaultSupplier) === 1) return;
  defaultLoading.value = true;
  try {
    await setDefaultSupplier(productId, rowId);
    createMessage.success('已设为默认供应商');
    suppliers.value = suppliers.value.map((s) => ({
      ...s,
      isDefaultSupplier: pickId(s) === rowId ? 1 : 0,
    }));
    info.value.defaultSupplierId = row.supplierId;
    info.value.defaultSupplierName = row.supplierName;
    info.value.defaultSupplierCode = row.supplierCode;
    curIdx.value = suppliers.value.findIndex((s) => pickId(s) === rowId);
  } catch (e: any) {
    createMessage.error(e?.message || '设置默认供应商失败');
  } finally {
    defaultLoading.value = false;
  }
}

function fileName(f: any) {
  if (!f) return '-';
  if (typeof f === 'string') return f;
  return f.name || f.fileName || f.url || '-';
}
function fileUrl(f: any) {
  if (!f) return '';
  if (typeof f === 'string') return f;
  return f.url || f.thumbUrl || '';
}
function openFile(f: any) {
  const url = fileUrl(f);
  if (!url) {
    createMessage.info(fileName(f));
    return;
  }
  filePreviewRef.value?.init({
    name: fileName(f),
    url,
    fileId: f?.fileId || f?.id || fileName(f),
    fileVersionId: f?.fileVersionId,
  });
}
function fileExt(f: any) {
  const n = fileName(f);
  const i = n.lastIndexOf('.');
  return i >= 0 ? n.slice(i + 1).toUpperCase().slice(0, 4) : 'FILE';
}

function regionOf(s: any) {
  const parts = [s.supplierRegion || s.countryCity, s.countryCity && s.supplierRegion !== s.countryCity ? s.countryCity : '']
    .filter(Boolean);
  return parts.join(' / ') || '-';
}
function caseMoq(s: any) {
  const caseQty = s.supplierCaseQty ?? s.caseQty;
  const moq = s.moq;
  const leftText = caseQty != null ? `装箱数 ${caseQty}` : '-';
  const rightText = moq != null ? `MOQ ${moq} 箱` : '';
  return rightText ? `${leftText} · ${rightText}` : leftText;
}
function shelfOf(s: any) {
  const shelfText = s.shelfLifeMonths != null ? `保质期 ${s.shelfLifeMonths} 月` : '';
  const remainingText = s.remainMonths != null ? `剩余 ≥ ${s.remainMonths} 月` : '';
  return [shelfText, remainingText].filter(Boolean).join(' · ') || '-';
}
function priceOf(s: any) {
  if (s.supplierPurchasePrice == null) return '-';
  return `${currencyLabel(s.currency)} ${s.supplierPurchasePrice} / ${purchaseUnitLabel(s.purchaseUnit)}`;
}

const clueQtyTotal = computed(() =>
  clueOrders.value.reduce((n, r) => n + (Number(r.qty) || 0), 0) || Number(info.value.clueOrderQty) || 0,
);
const cluePurchased = computed(() =>
  clueOrders.value.reduce((n, r) => n + (Number(r.purchasedQty ?? r.convertedQty) || 0), 0),
);
const cluePending = computed(() => Math.max(0, clueQtyTotal.value - cluePurchased.value));

const currentOrders = computed(() => (orderTab.value === 'clue' ? clueOrders.value : storeOrders.value));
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
    <template #insertToolbar>
      <a-button
        v-if="canSubmitSupplier"
        v-auth="'btn_submitSupplierAudit'"
        class="ml-[10px]"
        @click="onSubmitAudit('supplier')"
      >提交供应商审核</a-button>
      <a-button
        v-if="canAuditSupplier"
        v-auth="'btn_auditSupplier'"
        type="primary"
        ghost
        class="ml-[10px]"
        @click="onOpenAudit('supplier', 'pass')"
      >供应商审核</a-button>
      <a-button
        v-if="canSubmitInternal"
        v-auth="'btn_submitAudit'"
        class="ml-[10px]"
        @click="onSubmitAudit('internal')"
      >提交内部审核</a-button>
      <a-button
        v-if="canAuditInternal"
        v-auth="'btn_audit'"
        type="primary"
        class="ml-[10px]"
        @click="onOpenAudit('internal', 'pass')"
      >内部审核</a-button>
      <a-button @click="onSync">同步到需求商品池</a-button>
      <a-button type="primary" class="ml-[10px] kcg-primary-btn" @click="onEdit">编辑商品</a-button>
    </template>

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
          <!-- 01 基础信息 -->
          <section id="d-s31" class="kcg-card" @mouseenter="activeTab = 'basic'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">基础信息</div>
              <div class="kcg-sec-hint">对应商品主档；包装与尺寸见下一分区，供应商报价与供货资料见后续分区</div>
            </div>
            <div class="prod-row">
              <div class="prod-thumb" :class="{ clickable: !!coverThumbUrl }" @click="coverThumbUrl && previewImages(images, 0)">
                <KcgLazyImg v-if="coverThumbUrl" :src="coverThumbUrl" eager alt="" />
                <i v-else>{{ initials }}</i>
              </div>
              <div>
                <div class="prod-title">{{ info.productName || '-' }}</div>
                <div class="prod-sub">
                  {{ labelOf(brandOptions, info.brand) }} · {{ nestedLabel(categoryOptions, info.category1) }}
                  <template v-if="info.category2"> / {{ nestedLabel(categoryOptions, info.category2) }}</template>
                </div>
                <div class="prod-badges">
                  <span class="kcg-tag" :style="statusTag">{{ labelOf(PRODUCT_STATUS_OPTIONS, info.productStatus || 'enabled') }}</span>
                  <span class="kcg-tag" :style="supplierAuditTag">供应商审核 · {{ labelOf(PRODUCT_AUDIT_STATUS_OPTIONS, info.supplierAuditStatus || 'draft') }}</span>
                  <span class="kcg-tag" :style="internalAuditTag">内部审核 · {{ labelOf(PRODUCT_AUDIT_STATUS_OPTIONS, info.productAuditStatus || 'draft') }}</span>
                  <span v-if="bothPassed" class="kcg-tag" :style="{ color: '#15803d', background: 'rgba(40,199,111,0.14)' }">可入预合作池</span>
                  <span class="kcg-tag" :style="ingredientTag">{{ labelOf(INGREDIENT_STATUS_OPTIONS, info.unifiedIngredientStatus || 'auditing') }}</span>
                  <span class="kcg-tag" :style="clueTag">{{ info.clueSyncStatus ? '已同步补货商品库' : '未同步补货商品库' }}</span>
                </div>
                <div class="prod-sub" style="margin-top: 8px">
                  关联供应商 {{ suppliers.length }} 家
                  · 双审核均通过后自动进入预合作商品
                  <template v-if="!hasLinkedSupplier"> · 未关联供应商时不可提交供应商审核</template>
                  <template v-if="info.supplierAuditComment"> · 供应商审核意见：{{ info.supplierAuditComment }}</template>
                  <template v-if="info.auditComment"> · 内部审核意见：{{ info.auditComment }}</template>
                </div>
                <div v-if="!hasLinkedSupplier && (supplierAuditStatus === 'draft' || supplierAuditStatus === 'rejected' || supplierAuditStatus === 'auditing')" class="prod-sub" style="margin-top: 6px; color: #c07a1d">
                  当前商品尚未关联供应商，请先编辑商品并添加供应商后再做供应商审核
                </div>
              </div>
            </div>
            <div class="meta-grid">
              <div><div class="mg-label">系统商品ID</div><div class="mg-val">{{ info.kcgId || info.skuCode || '-' }}</div></div>
              <div><div class="mg-label">商品条码</div><div class="mg-val">{{ info.barcode || '-' }}</div></div>
              <div><div class="mg-label">商品品牌</div><div class="mg-val">{{ labelOf(brandOptions, info.brand) }}</div></div>
              <div><div class="mg-label">销售规格</div><div class="mg-val">{{ info.specModel || '-' }}<template v-if="info.salesUnit"> / {{ info.salesUnit }}</template></div></div>
              <div><div class="mg-label">商品分类</div><div class="mg-val">{{ nestedLabel(categoryOptions, info.category1) }}<template v-if="info.category2"> / {{ nestedLabel(categoryOptions, info.category2) }}</template></div></div>
            </div>
            <div class="kcg-subpanel">
              <div class="sp-head">
                <div>
                  <div class="sp-t">商品主图</div>
                  <div class="sp-d">已上传主图 {{ images.length }} 张 · 用于商品列表及搜索展示</div>
                </div>
                <a class="kcg-link" @click="onEdit">替换 / 添加图片</a>
              </div>
              <div v-if="images.length" class="kcg-imgs">
                <div
                  v-for="(img, i) in images"
                  :key="i"
                  class="kcg-img clickable"
                  @click="previewImages(images, i)"
                >
                  <KcgLazyImg v-if="mainImageThumbs[i]" :src="mainImageThumbs[i]" :eager="i === 0" alt="" />
                </div>
              </div>
              <div v-else class="kcg-empty">暂无主图 · <a class="kcg-link" @click="onEdit">添加图片</a></div>
            </div>
          </section>

          <!-- 02 条码与包装 -->
          <section id="d-s32" class="kcg-card" @mouseenter="activeTab = 'barcode'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">条码与包装</div>
              <div class="kcg-sec-hint">尺寸、重量按（最小销售单位）记录；外箱数据归入供货报价分区</div>
            </div>
            <div class="ro-grid">
              <div><div class="rg-label">商品条码 / UPC</div><div class="rg-val">{{ info.barcode || '-' }}</div></div>
              <div><div class="rg-label">规格型号</div><div class="rg-val">{{ info.specModel || '-' }}</div></div>
              <div><div class="rg-label">颜色及规格</div><div class="rg-val">{{ info.colorSpec || '-' }}</div></div>
              <div><div class="rg-label">基本销售单位</div><div class="rg-val">{{ unit }}</div></div>
              <div><div class="rg-label">净含量</div><div class="rg-val">{{ info.netContent || '-' }}</div></div>
              <div><div class="rg-label">净重</div><div class="rg-val">{{ info.netWeight != null ? `${info.netWeight} kg` : '-' }}</div></div>
              <div><div class="rg-label">毛重</div><div class="rg-val">{{ info.grossWeight != null ? `${info.grossWeight} kg` : '-' }}</div></div>
              <div></div>
              <div><div class="rg-label">长</div><div class="rg-val">{{ info.lengthCm != null ? `${info.lengthCm} cm` : '-' }}</div></div>
              <div><div class="rg-label">宽</div><div class="rg-val">{{ info.widthCm != null ? `${info.widthCm} cm` : '-' }}</div></div>
              <div><div class="rg-label">高</div><div class="rg-val">{{ info.heightCm != null ? `${info.heightCm} cm` : '-' }}</div></div>
              <div><div class="rg-label">体积</div><div class="rg-val">{{ info.volumeCm3 != null ? `${info.volumeCm3} cm³ · 系统计算` : '-' }}</div></div>
            </div>
            <div class="note-gray">外箱尺寸、箱毛重及装箱数请在供应商报价页维护，分供应商记录在下方供货分区信息栏。</div>
            <div class="kcg-subpanel">
              <div class="sp-head">
                <div>
                  <div class="sp-t">外包装图 / 条码图</div>
                  <div class="sp-d">产品正面图、外包装和条码照片</div>
                </div>
                <a class="kcg-link" @click="onEdit">替换 / 添加图片</a>
              </div>
              <div v-if="packageImages.length" class="kcg-imgs">
                <div
                  v-for="(img, i) in packageImages"
                  :key="i"
                  class="kcg-img clickable"
                  @click="previewImages(packageImages, i)"
                >
                  <KcgLazyImg v-if="packageImageThumbs[i]" :src="packageImageThumbs[i]" alt="" />
                </div>
                <a class="kcg-link" style="align-self:center">已上传 {{ packageImages.length }} 张</a>
              </div>
              <div v-else class="kcg-empty">暂无包装图</div>
            </div>
          </section>

          <!-- 03 核验与合规（供货与合规） -->
          <section id="d-s33" class="kcg-card" @mouseenter="activeTab = 'compliance'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">供货与合规</div>
              <div class="kcg-sec-hint">供应商报价、产品效期、统一配料表与合规资料按公司分别归档</div>
            </div>

            <div class="strip">
              <span><span class="st-label">默认供应商&nbsp;&nbsp;</span><a class="kcg-link"><b>{{ info.defaultSupplierName || '-' }}</b></a></span>
              <span><b>{{ suppliers.length }}</b> 家供应商</span>
              <span><b>{{ validQuoteCount }}</b> 条有效报价</span>
              <span class="blue-strong">{{ priceStrip }}</span>
              <span v-if="hasUsdQuote" class="gray">另有美元报价</span>
            </div>

            <div class="block-head">
              <div class="bh-t">供应商与采购价</div>
              <div class="gray">一商品、多供应商、各自报价与效期。</div>
            </div>

            <div class="banner-indigo">
              <div class="bi-left">当前默认供应商：<b>{{ info.defaultSupplierName || '未设置' }}</b></div>
              <div class="bi-mid">采购下单时可切换</div>
              <a-button type="primary" size="small" class="kcg-primary-btn" @click="onEdit">＋ 添加供货报价</a-button>
            </div>

            <a-table
              v-if="quotePreview.length"
              class="plain-table"
              size="small"
              :pagination="false"
              :data-source="quotePreview"
              :loading="defaultLoading"
              :row-key="(r: any) => pickId(r)"
              :columns="[
                { title: '默认', key: 'def', width: 52, align: 'center' },
                { title: '供应商 / 地区', key: 'sup', width: 180 },
                { title: '供应商商品编码', dataIndex: 'supplierProductCode', key: 'code', width: 120 },
                { title: '装箱数 / MOQ', key: 'case', width: 180 },
                { title: '采购价', key: 'price', width: 130 },
                { title: '采购周期', key: 'lead', width: 80 },
                { title: '报价有效期', key: 'exp', width: 110 },
              ]"
              bordered
            >
              <template #bodyCell="{ column, record }">
                <template v-if="column.key === 'def'">
                  <span class="radio-dot" :class="{ on: Number(record.isDefaultSupplier) === 1 }" @click="onSetDefault(record)" />
                </template>
                <template v-else-if="column.key === 'sup'">
                  <a class="kcg-link strong" @click="curIdx = suppliers.findIndex((x) => pickId(x) === pickId(record))">{{ record.supplierName || '-' }}</a>
                  <div class="cell-sub">{{ regionOf(record) }}</div>
                  <span v-if="Number(record.isDefaultSupplier) === 1" class="kcg-tag mini" :style="{ color: '#6d5ef0', background: '#efeafb' }">默认</span>
                </template>
                <template v-else-if="column.key === 'case'">
                  <b>{{ caseMoq(record) }}</b>
                  <div class="cell-sub">{{ shelfOf(record) }}</div>
                </template>
                <template v-else-if="column.key === 'price'">
                  <b>{{ priceOf(record) }}</b>
                  <div v-if="record.quoteFile?.length"><a class="kcg-link tiny" @click="openFile(record.quoteFile[0])">报价单标注</a></div>
                </template>
                <template v-else-if="column.key === 'lead'">{{ record.leadTimeDays != null ? `${record.leadTimeDays} 天` : '-' }}</template>
                <template v-else-if="column.key === 'exp'">{{ formatTime(record.priceExpiryDate, false) }}</template>
              </template>
            </a-table>
            <div v-else class="kcg-empty">暂无关联供应商 · <a class="kcg-link" @click="onEdit">添加供货报价</a></div>

            <div v-if="suppliers.length" class="quote-foot">
              <span class="gray">默认供应商仅影响采购下单来源；实际价格与币种以下单确认页为准。</span>
              <a v-if="suppliers.length > 3" class="kcg-link" @click="showAllQuotes = !showAllQuotes">
                当前显示 {{ quotePreview.length }} / {{ suppliers.length }} 家 · {{ showAllQuotes ? '收起' : '查看全部报价 ›' }}
              </a>
            </div>

            <div class="block-head" style="margin-top: 22px">
              <div class="bh-t">商品统一配料表</div>
              <div class="gray">同一配料只保留一份当前审核版本；历史变化需经审核后查看</div>
            </div>
            <div class="kcg-subpanel ingredient-panel">
              <div class="ing-row">
                <span class="kcg-tag" :style="ingredientTag">{{ labelOf(INGREDIENT_STATUS_OPTIONS, info.unifiedIngredientStatus || 'auditing') }}</span>
                <div class="ing-main">
                  <div class="ing-name">{{ ingredientFiles[0] ? fileName(ingredientFiles[0]) : '暂未上传配料表' }}</div>
                  <div class="gray">对应条码 {{ info.barcode || '-' }} · 配料 {{ info.unifiedIngredientVer || '-' }}</div>
                </div>
                <div v-if="ingredientFiles.length" class="ing-acts">
                  <a class="kcg-link" @click="openFile(ingredientFiles[0])">预览</a>
                  <a class="kcg-link" @click="onEdit">版本记录</a>
                </div>
              </div>
            </div>

            <div class="block-head" style="margin-top: 22px">
              <div class="bh-t">供应商供货文件（共 {{ suppliers.length }} 家）</div>
              <div class="gray">每家供应商的资料单独保存、独立核验；核验状态与报价相互独立</div>
            </div>

            <div v-if="suppliers.length" class="sup-tabs">
              <button
                v-for="(s, i) in suppliers"
                :key="pickId(s) || i"
                type="button"
                class="sup-tab"
                :class="{ on: i === curIdx }"
                @click="curIdx = i"
              >
                {{ s.supplierName || s.supplierCode || `供应商${i + 1}` }}
                <span v-if="s.supplierStatus" class="sup-status">{{ s.supplierStatus }}</span>
                <span v-if="Number(s.isDefaultSupplier) === 1" class="tag-blue">默认</span>
                <span v-else class="tag">{{ (s.supplierRegion || '').includes('美') || (s.currency || '') === 'USD' ? '美国' : '中国' }}</span>
              </button>
            </div>

            <div v-if="cur" class="kcg-subpanel">
              <div class="doc-head">
                <div>
                  <div class="doc-name">{{ cur.supplierName || '-' }}</div>
                  <div class="gray">
                    {{ regionOf(cur) }} · {{ Number(cur.isDefaultSupplier) === 1 ? '默认供应商' : '关联供应商' }}
                    <template v-if="cur.supplierStatus"> · {{ cur.supplierStatus }}</template>
                  </div>
                </div>
                <span class="kcg-tag" :style="verifyTone(cur.verifyStatus)">{{ verifyLabel(cur.verifyStatus) }}</span>
              </div>
              <div class="doc-meta">
                <div>
                  <div>供应商商品编码：<b>{{ cur.supplierProductCode || '-' }}</b></div>
                  <div class="shelf-line">产品保质期 {{ cur.shelfLifeMonths != null ? `${cur.shelfLifeMonths} 个月` : '-' }} · 到货剩余效期 ≥ {{ cur.remainMonths ?? '-' }} 个月</div>
                </div>
                <div class="doc-right">
                  外箱尺寸 {{ cur.outerBoxSize || '-' }}<br />
                  外箱毛重 {{ cur.outerBoxWeight != null ? `${cur.outerBoxWeight} kg` : '-' }}<br />
                  <span v-if="cur.latestArrivalDate" class="orange">最晚到货效期 {{ formatTime(cur.latestArrivalDate, false) }}</span>
                </div>
              </div>
              <div class="half">
                <div class="filebox" v-for="(f, i) in (cur.ingredientFile || []).slice(0, 1)" :key="'ing'+i" @click="openFile(f)">
                  <i class="fico">{{ fileExt(f) }}</i>
                  <div><div class="fb-t">配料表照片</div><div class="fb-d">{{ fileName(f) }}</div></div>
                  <a class="fb-link">预览原件 ›</a>
                </div>
                <div class="filebox" v-for="(f, i) in (cur.certFile || []).slice(0, 1)" :key="'cert'+i" @click="openFile(f)">
                  <i class="fico">{{ fileExt(f) }}</i>
                  <div><div class="fb-t">产品合格证</div><div class="fb-d">{{ fileName(f) }}</div></div>
                  <a class="fb-link">预览原件 ›</a>
                </div>
                <div v-if="!(cur.ingredientFile?.length || cur.certFile?.length)" class="kcg-empty" style="grid-column:1/-1">暂无供货文件</div>
              </div>
              <div v-if="cur.quoteFile?.length" class="file-list">
                <div v-for="(f, i) in cur.quoteFile" :key="i" class="file-line">
                  <span>{{ fileName(f) }}</span>
                  <span class="kcg-tag" :style="verifyTone(cur.verifyStatus)">{{ verifyLabel(cur.verifyStatus) }}</span>
                  <a class="kcg-link" @click="openFile(f)">预览</a>
                </div>
              </div>
            </div>
          </section>

          <!-- 04 库存状态 -->
          <section id="d-s34" class="kcg-card" @mouseenter="activeTab = 'stock'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">库存状态</div>
              <div class="kcg-sec-hint">只读汇总：头程归属、头程在途与海外仓数据由其他系统独立记录</div>
            </div>
            <div class="stat-cards">
              <div class="stat-card sc-blue">
                <div class="sc-head"><span>国内仓库存</span></div>
                <div class="sc-num">{{ info.domesticStock ?? 0 }}<small>{{ unit }}</small></div>
                <div class="sc-sub">分仓库存（非美国仓）合计</div>
              </div>
              <div class="stat-card sc-orange">
                <div class="sc-head"><span>头程在途库存</span></div>
                <div class="sc-num">{{ info.transitStock ?? 0 }}<small>{{ unit }}</small></div>
                <div class="sc-sub">未到仓头程运单数量</div>
              </div>
              <div class="stat-card sc-green">
                <div class="sc-head"><span>美国仓库存</span></div>
                <div class="sc-num">{{ info.usStock ?? 0 }}<small>{{ unit }}</small></div>
                <div class="sc-sub">海外仓库存可用量</div>
              </div>
            </div>
            <div v-if="warehouses.length" class="kcg-subpanel" style="margin-top:14px">
              <div class="sp-t">分仓明细</div>
              <a-table
                size="small"
                style="margin-top:10px"
                :pagination="false"
                :data-source="warehouses"
                :columns="[
                  { title: '仓库', dataIndex: 'warehouseName', key: 'warehouseName' },
                  { title: '实际库存', dataIndex: 'actualStock', key: 'actualStock', width: 100 },
                  { title: '虚拟库存', dataIndex: 'virtualStock', key: 'virtualStock', width: 100 },
                  { title: '安全库存下限', dataIndex: 'safetyStockMin', key: 'safetyStockMin', width: 120 },
                ]"
                row-key="id"
                bordered
              />
            </div>
          </section>

          <!-- 05 关联订单 -->
          <section id="d-s35" class="kcg-card" @mouseenter="activeTab = 'orders'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">商品关联订单</div>
              <div class="kcg-sec-hint">订单数据只读：业务多条线引用同一 kcg 商品ID，订单状态在此汇总</div>
            </div>
            <div class="order-tabs-row">
              <div class="chip-tabs">
                <button type="button" class="chip-tab" :class="{ on: orderTab === 'clue' }" @click="orderTab = 'clue'">
                  需求单记录（{{ info.clueOrderCount ?? clueOrders.length }}）
                </button>
                <button type="button" class="chip-tab" :class="{ on: orderTab === 'store' }" @click="orderTab = 'store'">
                  门店订单记录（{{ info.storeOrderCount ?? storeOrders.length }}）
                </button>
              </div>
            </div>

            <template v-if="orderTab === 'clue'">
              <div class="order-stats">
                <div class="order-stat">
                  <div class="os-l">累计衔接过往需求</div>
                  <div class="os-v">{{ clueQtyTotal }}<small>{{ unit }}</small></div>
                  <div class="os-s">不含已关闭需求</div>
                </div>
                <div class="order-stat">
                  <div class="os-l">已转采购数量</div>
                  <div class="os-v">{{ cluePurchased }}<small>{{ unit }}</small></div>
                  <div class="os-s">按需求单累计</div>
                </div>
                <div class="order-stat">
                  <div class="os-l">待采购数量</div>
                  <div class="os-v">{{ cluePending }}<small>{{ unit }}</small></div>
                  <div class="os-s">审核通过且尚未转采购</div>
                </div>
              </div>
            </template>

            <a-spin :spinning="bizLoading">
              <a-table
                v-if="currentOrders.length"
                class="plain-table"
                size="small"
                :pagination="false"
                :data-source="currentOrders"
                :row-key="(r: any) => r.orderId || r.orderNo || r.id"
                :columns="orderTab === 'clue' ? [
                  { title: '需求单号', dataIndex: 'orderNo', key: 'orderNo', width: 140 },
                  { title: '提交日期', key: 'date', width: 120 },
                  { title: '需求来源', key: 'source', width: 160 },
                  { title: '审核状态', dataIndex: 'auditStatus', key: 'auditStatus', width: 100 },
                  { title: '需求数量', key: 'qty', width: 100 },
                  { title: '已转采购', key: 'purchased', width: 100 },
                  { title: '供应商', dataIndex: 'supplierName', key: 'supplierName' },
                ] : [
                  { title: '门店单号', dataIndex: 'orderNo', key: 'orderNo', width: 140 },
                  { title: '门店', dataIndex: 'storeName', key: 'storeName' },
                  { title: '状态', dataIndex: 'status', key: 'status', width: 90 },
                  { title: '数量', dataIndex: 'qty', key: 'qty', width: 80 },
                  { title: '售价', dataIndex: 'salePrice', key: 'salePrice', width: 90 },
                  { title: '行金额', dataIndex: 'lineAmount', key: 'lineAmount', width: 100 },
                  { title: '创建时间', key: 'ctime', width: 160 },
                ]"
                bordered
              >
                <template #bodyCell="{ column, record }">
                  <template v-if="column.key === 'date'">{{ formatTime(record.creatorTime || record.submitDate, false) }}</template>
                  <template v-else-if="column.key === 'source'">{{ record.source || record.demandSource || '美国销售 / 市场需求' }}</template>
                  <template v-else-if="column.key === 'qty'"><b>{{ record.qty ?? 0 }} {{ unit }}</b></template>
                  <template v-else-if="column.key === 'purchased'">{{ record.purchasedQty ?? record.convertedQty ?? 0 }} {{ unit }}</template>
                  <template v-else-if="column.key === 'ctime'">{{ formatTime(record.creatorTime) }}</template>
                </template>
              </a-table>
              <div v-else class="kcg-empty">暂无{{ orderTab === 'clue' ? '需求' : '门店' }}订单</div>
            </a-spin>
            <div class="note-gray">统计口径：仅统计审核通过的需求单需求数量；取消、驳回不计入，采购与库存由对应业务条线独立记录。</div>
          </section>

          <!-- 06 维护记录 -->
          <section id="d-s36" class="kcg-card" @mouseenter="activeTab = 'maint'">
            <div class="kcg-sec-head" style="margin-bottom: 6px">
              <div class="kcg-sec-title">维护记录</div>
            </div>
            <div class="maint-row">
              <span class="maint-label">创建</span>
              <kingcmaioa-user-select v-if="info.creatorUserId" :value="info.creatorUserId" disabled />
              <span v-else class="maint-name">{{ info.creatorUserName || '-' }}</span>
              <span class="maint-time">{{ formatTime(info.creatorTime) }}</span>
            </div>
            <div class="maint-row">
              <span class="maint-label">最近更新</span>
              <kingcmaioa-user-select
                v-if="info.lastModifyUserId"
                :value="info.lastModifyUserId"
                disabled
              />
              <span v-else class="maint-name">{{ info.lastModifyUserName || info.creatorUserName || '-' }}</span>
              <span class="maint-time">{{ formatTime(info.lastModifyTime || info.creatorTime) }}</span>
            </div>
            <div class="note-gray">商品档案的调整不会回写历史订单；已进入业务条线的数据请在对应模块查看。</div>
          </section>
        </div>
      </div>
    </div>
    <Preview ref="filePreviewRef" :show-download="true" />

    <BasicModal
      @register="registerAuditModal"
      :title="auditModalTitle"
      :width="480"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      :confirm-loading="auditSubmitting"
      show-ok-btn
      ok-text="确认提交"
      @ok="confirmAudit"
    >
      <div style="margin-bottom: 8px; color: #4c4763">
        商品：{{ info.productName || '-' }}（{{ info.skuCode || '-' }}）
      </div>
      <a-radio-group v-model:value="auditResult" style="display: flex; gap: 24px">
        <a-radio value="pass">通过</a-radio>
        <a-radio value="reject">驳回</a-radio>
      </a-radio-group>
      <a-textarea
        v-model:value="auditComment"
        placeholder="审核意见（选填）"
        :rows="3"
        style="margin-top: 12px"
      />
      <div style="margin-top: 10px; font-size: 12px; color: #a5a3b8">
        供应商审核与内部审核均通过后，关联供应商的商品将自动进入预合作商品池（不要求供应商已合作中）
      </div>
    </BasicModal>
  </BasicPopup>
</template>

<style scoped lang="scss">
$purple: #6d5ef0;
$purple-soft: #efeafb;
$purple-border: #e3ddf7;
$bg: #f4f2fb;

.kcg-detail { background: $bg; padding: 16px 18px 24px; min-height: 100%; }
.kcg-primary-btn { background: $purple !important; border-color: $purple !important; }
.kcg-card { background: #fff; border: 1px solid $purple-border; border-radius: 12px; padding: 18px 20px; margin-bottom: 14px; }
.kcg-link { color: $purple; cursor: pointer; font-size: 12px; }
.kcg-link.strong { font-weight: 700; font-size: 13px; }
.kcg-link.tiny { font-size: 12px; line-height: 1.7; }
.gray { color: #a5a3b8; font-size: 11.5px; }
.orange { color: #e67e22; font-weight: 600; }
.blue-strong { color: $purple; font-weight: 700; }
.cell-sub { display: block; color: #a5a3b8; font-size: 11.5px; margin-top: 3px; }

.kcg-shell { display: grid; grid-template-columns: 190px 1fr; gap: 14px; align-items: start; }
.kcg-nav {
  background: #fff; border: 1px solid $purple-border; border-radius: 10px; padding: 14px 12px;
  position: sticky; top: 0; max-height: calc(100vh - 160px); overflow-y: auto;
}
.kcg-nav-label { font-size: 12px; color: #a5a3b8; padding: 2px 8px 10px; font-weight: 600; }
.kcg-step {
  width: 100%; display: flex; align-items: center; gap: 8px; padding: 9px 10px; border: 0;
  border-radius: 7px; background: transparent; color: #52657d; font-size: 13px; font-weight: 600; cursor: pointer; text-align: left;
}
.kcg-step .no {
  width: 18px; height: 18px; border-radius: 50%; border: 1px solid #c3ccda; color: #a5a3b8;
  font-size: 11px; display: inline-flex; align-items: center; justify-content: center; flex-shrink: 0;
}
.kcg-step.on { background: $purple-soft; color: $purple; }
.kcg-step.on .no { background: $purple; border-color: $purple; color: #fff; }
.kcg-body { min-width: 0; }

.kcg-sec-head { display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 16px; gap: 12px; }
.kcg-sec-title {
  display: flex; align-items: center; gap: 8px; font-size: 15px; font-weight: 700; color: #2f2b3d;
  &::before { content: ""; width: 3px; height: 15px; background: $purple; border-radius: 2px; }
}
.kcg-sec-hint { font-size: 11.5px; color: #a5a3b8; }

.prod-row { display: flex; gap: 16px; align-items: center; margin-bottom: 16px; }
.prod-thumb {
  width: 72px; height: 72px; border-radius: 16px; overflow: hidden; flex-shrink: 0;
  background: linear-gradient(135deg, #7b6cf0, #a855f7); color: #fff; font-size: 22px; font-weight: 800;
  display: grid; place-items: center;
  &.clickable { cursor: zoom-in; }
}
.prod-thumb img { width: 100%; height: 100%; object-fit: cover; }
.prod-title { font-size: 20px; font-weight: 800; color: #2f2b3d; }
.prod-sub { color: #8d8aa3; font-size: 13px; margin-top: 4px; }
.prod-badges { display: flex; gap: 8px; margin-top: 10px; flex-wrap: wrap; }

.meta-grid { display: grid; grid-template-columns: repeat(5, 1fr); gap: 12px; }
.mg-label { font-size: 12px; color: #8d8aa3; margin-bottom: 4px; }
.mg-val { font-size: 13px; font-weight: 700; color: #2f2b3d; }

.ro-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 14px 18px; }
.rg-label { font-size: 12px; color: #8d8aa3; margin-bottom: 6px; }
.rg-val {
  min-height: 34px; border: 1px solid #e8e3f5; border-radius: 7px; background: #faf8ff;
  display: flex; align-items: center; padding: 0 11px; font-size: 12.5px; color: #2f2b3d; font-weight: 600;
}

.kcg-subpanel { border: 1px solid $purple-border; border-radius: 9px; padding: 14px 16px; margin-top: 14px; }
.sp-head { display: flex; justify-content: space-between; align-items: flex-start; }
.sp-t { font-weight: 700; font-size: 13px; color: #2f2b3d; }
.sp-d { font-size: 11.5px; color: #a5a3b8; margin-top: 5px; }
.kcg-imgs { display: flex; gap: 10px; flex-wrap: wrap; margin-top: 12px; align-items: center; }
.kcg-img {
  width: 72px; height: 72px; border-radius: 10px; overflow: hidden; background: $purple-soft;
  &.clickable { cursor: zoom-in; }
}
.kcg-img img { width: 100%; height: 100%; object-fit: cover; }
.kcg-empty { padding: 20px; text-align: center; color: #a5a3b8; font-size: 13px; }
.note-gray { margin-top: 12px; font-size: 11.5px; color: #a5a3b8; line-height: 1.5; }
.kcg-tag { display: inline-flex; align-items: center; padding: 3px 9px; border-radius: 6px; font-size: 12px; font-weight: 700; }
.kcg-tag.mini { margin-top: 6px; font-size: 11px; }

.strip {
  display: flex; flex-wrap: wrap; gap: 18px; align-items: center;
  background: #f7f9fc; border-radius: 8px; padding: 12px 16px; font-size: 13px; color: #2f2b3d;
}
.st-label { color: #8d8aa3; }
.block-head { display: flex; justify-content: space-between; align-items: baseline; margin-top: 18px; margin-bottom: 10px; }
.bh-t { font-weight: 700; font-size: 13.5px; color: #2f2b3d; }

.banner-indigo {
  display: flex; align-items: center; gap: 16px; padding: 12px 16px; margin-bottom: 12px;
  background: linear-gradient(90deg, #efeafb, #f8f6ff); border: 1px solid #e3ddf7; border-radius: 8px;
}
.bi-left { flex: 1; font-size: 13px; color: #2f2b3d; }
.bi-mid { font-size: 12px; color: #a5a3b8; }

.radio-dot {
  width: 16px; height: 16px; border-radius: 50%; border: 2px solid #c3ccda; display: inline-block; cursor: pointer;
  &.on { border-color: $purple; box-shadow: inset 0 0 0 3px $purple; }
}

.quote-foot {
  display: flex; justify-content: space-between; align-items: center;
  background: #f7f9fc; border-radius: 7px; padding: 9px 14px; margin-top: 12px;
}

.ingredient-panel { background: #f4fbf6; border-color: #dcefe2; }
.ing-row { display: flex; align-items: flex-start; gap: 12px; }
.ing-main { flex: 1; }
.ing-name { font-weight: 600; font-size: 13px; color: #2f2b3d; }
.ing-acts { display: flex; gap: 14px; }

.sup-tabs { display: flex; gap: 8px; flex-wrap: wrap; margin: 12px 0 0; }
.sup-tab {
  border: 1px solid #dde3ec; background: #fff; border-radius: 7px; padding: 8px 14px;
  font-size: 12.5px; color: #52657d; cursor: pointer; display: inline-flex; align-items: center; gap: 8px;
}
.sup-tab.on { background: $purple-soft; border-color: #c8c6fb; color: $purple; font-weight: 600; }
.sup-status {
  display: inline-flex; align-items: center; padding: 1px 6px; border-radius: 6px;
  font-size: 11px; background: rgba(115, 103, 240, 0.12); color: #6d5ef0;
}
.tag-blue { font-size: 11px; color: $purple; background: #efeafb; padding: 1px 6px; border-radius: 4px; }
.tag { font-size: 11px; color: #8d8aa3; background: #f0f2f5; padding: 1px 6px; border-radius: 4px; }

.doc-head { display: flex; justify-content: space-between; align-items: flex-start; }
.doc-name { font-weight: 700; font-size: 14px; color: #2f2b3d; }
.doc-meta { display: flex; justify-content: space-between; margin-top: 16px; gap: 30px; font-size: 12.5px; color: #52657d; }
.shelf-line { font-size: 13px; font-weight: 700; color: #15803d; margin-top: 10px; }
.doc-right { text-align: right; line-height: 2; }

.half { display: grid; grid-template-columns: 1fr 1fr; gap: 12px; margin-top: 16px; }
.filebox {
  display: flex; align-items: center; gap: 10px; padding: 10px 12px; border: 1px solid $purple-border;
  border-radius: 8px; background: #faf8ff; cursor: pointer;
}
.fico {
  width: 36px; height: 36px; border-radius: 6px; background: $purple-soft; color: $purple;
  display: grid; place-items: center; font-size: 10px; font-weight: 800; flex-shrink: 0;
}
.fb-t { font-size: 12.5px; color: #52657d; }
.fb-d { font-size: 12px; font-weight: 600; color: #2f2b3d; margin-top: 2px; }
.fb-link { margin-left: auto; font-size: 12px; color: $purple; white-space: nowrap; }
.file-list { margin-top: 10px; }
.file-line {
  display: flex; align-items: center; gap: 12px; padding: 7px 4px;
  border-bottom: 1px dashed #e3ddf7; font-size: 12.5px;
  span:first-child { flex: 1; }
}

.stat-cards { display: grid; grid-template-columns: repeat(3, 1fr); gap: 14px; }
.stat-card { border-radius: 10px; padding: 18px 16px; border: 1px solid $purple-border; }
.stat-card.sc-blue { background: linear-gradient(180deg, #f0f4ff, #fff); }
.stat-card.sc-orange { background: linear-gradient(180deg, #fff8f0, #fff); }
.stat-card.sc-green { background: linear-gradient(180deg, #f0faf4, #fff); }
.sc-head { display: flex; justify-content: space-between; font-size: 12px; color: #8d8aa3; margin-bottom: 8px; }
.sc-num { font-size: 28px; font-weight: 800; color: #2f2b3d; line-height: 1.1;
  small { font-size: 13px; font-weight: 600; margin-left: 4px; color: #8d8aa3; }
}
.sc-sub { font-size: 11.5px; color: #8d8aa3; margin-top: 8px; }

.order-tabs-row { display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px; }
.chip-tabs { display: flex; gap: 8px; }
.chip-tab {
  border: 1px solid #dde3ec; background: #fff; border-radius: 20px; padding: 6px 14px;
  font-size: 12.5px; color: #52657d; cursor: pointer;
}
.chip-tab.on { background: $purple-soft; border-color: #c8c6fb; color: $purple; font-weight: 600; }

.order-stats { display: grid; grid-template-columns: repeat(3, 1fr); gap: 12px; margin-bottom: 14px; }
.order-stat { background: #f7f9fc; border-radius: 8px; padding: 14px 16px; }
.os-l { font-size: 12px; color: #8d8aa3; }
.os-v { font-size: 22px; font-weight: 800; color: #2f2b3d; margin-top: 6px;
  small { font-size: 12px; margin-left: 4px; color: #8d8aa3; font-weight: 600; }
}
.os-s { font-size: 11.5px; color: #a5a3b8; margin-top: 4px; }

.maint-line { font-size: 13px; color: #2f2b3d; padding: 8px 0; border-bottom: 1px dashed #e3ddf7; }
.maint-row {
  display: flex; align-items: center; gap: 12px;
  padding: 8px 0; border-bottom: 1px dashed #e3ddf7; font-size: 13px;
}
.maint-label { width: 64px; flex-shrink: 0; color: #a5a3b8; }
.maint-name { color: #2f2b3d; font-weight: 600; }
.maint-time { margin-left: auto; color: #a5a3b8; }

@media (max-width: 1100px) {
  .kcg-shell { grid-template-columns: 1fr; }
  .meta-grid, .ro-grid, .stat-cards, .order-stats, .half { grid-template-columns: 1fr 1fr; }
}
</style>


<script lang="ts" setup>
/**
 * 采购需求池（原商品中心 / 销售选品）
 * 商品 ← 供应链商品库；选品后一键创建采购订单草稿并跳转采购单列表
 */
import { computed, onMounted, reactive, ref } from 'vue';
import {
  AppstoreOutlined,
  MinusOutlined,
  PlusOutlined,
  ShoppingCartOutlined,
  UnorderedListOutlined,
} from '@ant-design/icons-vue';
import { Spin as ASpin } from 'ant-design-vue';
import { useGo, useMessage } from '@kingcmaioa/hooks';
import { usePopup } from '@kingcmaioa/ui/popup';
import { useI18n } from '@vben/locales';
import { getList as getProductList } from '#/api/kcg/productCenter';
import { createFromCart } from '#/api/kcg/purchaseCenter';
import { getList as getSupplierList } from '#/api/kcg/supplierCenter';
import {
  BRAND_OPTIONS,
  CATEGORY1_OPTIONS,
  KCG_DICT_CODES,
  loadDictOptions,
  withStyleFallback,
  type DictOption,
} from '#/views/kcg/productCenter/helper/options';
import {
  firstImageUrl,
  isInStock,
  isLowStock,
  labelOf,
  money,
  packText,
  refPurchasePrice,
} from './helper/utils';
import { canCreateDirectPurchase, commonDefaultSupplierId } from './helper/directPurchase';
import Detail from './Detail.vue';
import KcgListPager from '../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgSellingProducts' });

const { createMessage } = useMessage();
const { t, locale } = useI18n();
const go = useGo();
const submitting = ref(false);
const supplierSelectionOpen = ref(false);
const supplierLoading = ref(false);
const selectedSupplierId = ref<string>();
const supplierOptions = ref<Array<{ id: string; name: string; code?: string }>>([]);
const [registerDetail, { openPopup: openDetailPopup }] = usePopup();
const detailOpen = ref(false);
const popupOpen = computed(() => detailOpen.value);
function onDetailOpenChange(v: boolean) { detailOpen.value = v; }

const CLUE_CART_KEY = 'kcg_clue_cart';

/** 需求单列表页（后端菜单已注册），创建表单以内嵌子页面打开，避免跳独立路由 404 */
function resolveClueCreatePath() {
  return '/kcg/clueOrder/index?create=1';
}

type CartItem = {
  id: string;
  productName: string;
  productNameEn?: string;
  skuCode?: string;
  kcgId?: string;
  packSpec?: string;
  salePrice: number;
  qty: number;
  image?: string;
  salesUnit?: string;
  supplierId?: string;
  supplierName?: string;
  currency?: string;
};

const loading = ref(false);
const productList = ref<Recordable[]>([]);
const total = ref(0);
const brandOptions = ref<DictOption[]>(withStyleFallback(BRAND_OPTIONS));
const categoryOptions = ref<DictOption[]>(withStyleFallback(CATEGORY1_OPTIONS));
const cart = ref<CartItem[]>([]);
const viewMode = ref<'grid' | 'list'>('grid');
const onlyInStock = ref(false);
const activeCategory = ref<string>('');

const query = reactive({
  keyword: '',
  category1: undefined as string | undefined,
  brand: undefined as string | undefined,
  stockStatus: undefined as string | undefined,
  purchaseRecord: undefined as string | undefined,
  priceMin: undefined as number | undefined,
  priceMax: undefined as number | undefined,
  sort: 'default',
  currentPage: 1,
  pageSize: 10,
});

const stockStatusOptions = computed(() => [
  { label: t('kcg.sellingProducts.stockIn'), value: 'in' },
  { label: t('kcg.sellingProducts.stockLow'), value: 'low' },
  { label: t('kcg.sellingProducts.stockOut'), value: 'out' },
]);

const purchaseRecordOptions = computed(() => [
  { label: t('kcg.sellingProducts.purchaseAny'), value: '' },
  { label: t('kcg.sellingProducts.purchaseRegular'), value: 'regular' },
  { label: t('kcg.sellingProducts.purchaseBought'), value: 'bought' },
  { label: t('kcg.sellingProducts.purchaseNever'), value: 'never' },
]);

const sortOptions = computed(() => [
  { label: t('kcg.sellingProducts.sortDefault'), value: 'default' },
  { label: t('kcg.sellingProducts.sortPriceAsc'), value: 'priceAsc' },
  { label: t('kcg.sellingProducts.sortPriceDesc'), value: 'priceDesc' },
  { label: t('kcg.sellingProducts.sortStockDesc'), value: 'stockDesc' },
  { label: t('kcg.sellingProducts.sortNewest'), value: 'newest' },
]);

const categorySidebar = computed(() => {
  const all = [{ value: '', label: t('kcg.sellingProducts.allCategories'), count: total.value }];
  return all.concat(
    categoryOptions.value.map((c) => ({
      value: c.value,
      label: c.label,
      count: undefined as number | undefined,
    })),
  );
});

const CART_PREVIEW_LIMIT = 6;
const cartExpanded = ref(false);

const cartSkuCount = computed(() => cart.value.length);
const directPurchaseReady = computed(() => canCreateDirectPurchase(cart.value));
/**
 * 需求池跨商品汇总不能统一标“箱”：各商品基本单位不同（盒/包/瓶），
 * 按单位分组累加后再拼接，避免把 2 盒显示成 2 箱。
 */
const cartUnitSummary = computed(() => {
  const buckets = new Map<string, number>();
  for (const it of cart.value) {
    const unit = String(it.salesUnit || t('kcg.sellingProducts.unitFallback'));
    buckets.set(unit, (buckets.get(unit) || 0) + Number(it.qty || 0));
  }
  return [...buckets.entries()].map(([unit, qty]) => `${qty}${unit}`).join(' / ');
});
const cartAmount = computed(() =>
  cart.value.reduce((s, i) => s + Number(i.salePrice || 0) * Number(i.qty || 0), 0),
);
const cartHasMore = computed(() => cart.value.length > CART_PREVIEW_LIMIT);
const cartPreview = computed(() =>
  cartExpanded.value || !cartHasMore.value
    ? cart.value
    : cart.value.slice(0, CART_PREVIEW_LIMIT),
);

const displayList = computed(() => {
  let rows = [...productList.value];
  if (onlyInStock.value) rows = rows.filter(isInStock);
  if (query.stockStatus === 'in') rows = rows.filter(isInStock);
  if (query.stockStatus === 'low') rows = rows.filter(isLowStock);
  if (query.stockStatus === 'out') rows = rows.filter((r) => !isInStock(r));
  if (query.priceMin != null) {
    rows = rows.filter((r) => Number(refPurchasePrice(r) ?? r.salePrice) >= Number(query.priceMin));
  }
  if (query.priceMax != null) {
    rows = rows.filter((r) => Number(refPurchasePrice(r) ?? r.salePrice) <= Number(query.priceMax));
  }
  return rows;
});

function pickId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || row?.F_ID || row?.fId || '').trim();
}

function thumb(row: Recordable) {
  return firstImageUrl(row.mainImage || row.productImages || row.galleryImages);
}

function brandLabel(row: Recordable) {
  return labelOf(brandOptions.value, row.brand) || row.brand || '-';
}

function supplierLabel(row: Recordable) {
  return row.defaultSupplierName || row.supplierName || '-';
}

function displayProductName(row: Recordable) {
  return row.productName || '-';
}

function displayCartProductName(item: CartItem) {
  return item.productName || '-';
}

function priceLine(row: Recordable) {
  const p = refPurchasePrice(row);
  const pack = packText(row);
  const pricePart = p != null ? `¥${money(p)}` : '¥-';
  const reference = t('kcg.sellingProducts.referencePurchase');
  return pack ? `${reference} ${pricePart} · ${pack}` : `${reference} ${pricePart}`;
}

async function loadDicts() {
  await Promise.all([
    loadDictOptions(KCG_DICT_CODES.brand, BRAND_OPTIONS).then((d) => {
      brandOptions.value = d;
    }),
    loadDictOptions(KCG_DICT_CODES.category, CATEGORY1_OPTIONS).then((d) => {
      categoryOptions.value = d;
    }),
  ]);
}

function productSortParams() {
  switch (query.sort) {
    case 'priceAsc':
      return { sidx: 'salePrice', sort: 'asc' };
    case 'priceDesc':
      return { sidx: 'salePrice', sort: 'desc' };
    case 'stockDesc':
      return { sidx: 'availableStock', sort: 'desc' };
    case 'newest':
      return { sidx: 'creatorTime', sort: 'desc' };
    default:
      return { sidx: 'creatorTime', sort: 'desc' };
  }
}

async function loadProducts() {
  loading.value = true;
  try {
    const sort = productSortParams();
    // 仅展示供应链商品库中已「同步需求池」的商品
    const res = await getProductList({
      keyword: query.keyword,
      brand: query.brand,
      category1: query.category1 || activeCategory.value || undefined,
      clue: '1',
      clueSyncStatus: 1,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
      ...sort,
    });
    const payload = res?.data || res || {};
    productList.value = (payload.list || []).map((row: Recordable) => {
      const id = pickId(row);
      return { ...row, id };
    });
    const page = payload.pagination || {};
    const t = page.total ?? page.records;
    total.value = t != null && t !== '' ? Number(t) : productList.value.length;
  } catch (e) {
    console.warn('[SellingProducts] load products failed', e);
    productList.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
}

function onSearch() {
  query.currentPage = 1;
  loadProducts();
}

function onReset() {
  query.keyword = '';
  query.category1 = undefined;
  query.brand = undefined;
  query.stockStatus = undefined;
  query.purchaseRecord = undefined;
  query.priceMin = undefined;
  query.priceMax = undefined;
  query.sort = 'default';
  activeCategory.value = '';
  onlyInStock.value = false;
  query.currentPage = 1;
  loadProducts();
}

function onCategorySelect(val: string) {
  activeCategory.value = val;
  query.category1 = val || undefined;
  query.currentPage = 1;
  loadProducts();
}

function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.currentPage = 1;
    query.pageSize = pageSize;
  } else {
    query.currentPage = page;
  }
  loadProducts();
}

function addToCart(row: Recordable, qty = 1) {
  const id = pickId(row);
  const addQty = Math.max(1, Number(qty) || 1);
  const price = Number(refPurchasePrice(row) ?? 0);
  const exist = cart.value.find((c) => c.id === id);
  if (exist) {
    exist.qty += addQty;
  } else {
    cart.value.push({
      id,
      productName: row.productName || '-',
      productNameEn: row.productNameEn,
      skuCode: row.skuCode || row.kcgId,
      kcgId: row.kcgId || row.skuCode,
      packSpec: packText(row),
      salePrice: price,
      qty: addQty,
      image: thumb(row),
      salesUnit: row.salesUnit,
      supplierId: row.defaultSupplierId,
      supplierName: row.defaultSupplierName,
      currency: row.currency || 'CNY',
    });
  }
  createMessage.success(t('kcg.sellingProducts.addedToOrder'));
}

function onViewDetail(row: Recordable) {
  const id = pickId(row);
  if (!id) return;
  openDetailPopup(true, { id, record: { ...row } });
}

function onDetailAdd(row: Recordable) {
  addToCart(row, 1);
}

function changeCartQty(id: string, delta: number) {
  const item = cart.value.find((c) => c.id === id);
  if (!item) return;
  item.qty = Math.max(0, item.qty + delta);
  if (item.qty <= 0) cart.value = cart.value.filter((c) => c.id !== id);
}

function setCartQty(id: string, raw: string | number, el?: HTMLInputElement) {
  const item = cart.value.find((c) => c.id === id);
  if (!item) return;
  const text = String(raw ?? '').trim();
  const n = Math.floor(Number(text));
  if (text === '' || !Number.isFinite(n)) {
    if (el) el.value = String(item.qty);
    return;
  }
  if (n <= 0) {
    cart.value = cart.value.filter((c) => c.id !== id);
    return;
  }
  item.qty = Math.min(n, 99999);
  if (el) el.value = String(item.qty);
}

function createClueOrder() {
  if (!cart.value.length) {
    createMessage.warning(t('kcg.sellingProducts.selectProductsForDemand'));
    return;
  }
  sessionStorage.setItem(CLUE_CART_KEY, JSON.stringify(cart.value));
  sessionStorage.setItem('kcg_clue_auto_create', '1');
  go(resolveClueCreatePath());
}

async function openDirectPurchaseDialog() {
  if (!cart.value.length) {
    createMessage.warning(t('kcg.directPurchase.selectProducts'));
    return;
  }

  supplierSelectionOpen.value = true;
  await loadSupplierOptions();
}

async function loadSupplierOptions() {
  if (supplierLoading.value) return;
  supplierLoading.value = true;
  supplierOptions.value = [];
  selectedSupplierId.value = undefined;
  try {
    const res = await getSupplierList({
      currentPage: 1,
      pageSize: 500,
      supplierStatus: '合作中',
    });
    const payload = res?.data || res || {};
    const rows = Array.isArray(payload.list) ? payload.list : [];
    supplierOptions.value = rows
      .map((row: Recordable) => ({
        id: String(row.id || row.f_id || row.fId || '').trim(),
        name: String(row.supplierName || row.name || '').trim(),
        code: String(row.supplierCode || '').trim() || undefined,
      }))
      .filter((supplier) => supplier.id && supplier.name);

    const defaultSupplierId = commonDefaultSupplierId(cart.value) || '';
    selectedSupplierId.value = supplierOptions.value.some((supplier) => supplier.id === defaultSupplierId)
      ? defaultSupplierId
      : undefined;
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.directPurchase.loadSuppliersFailed'));
  } finally {
    supplierLoading.value = false;
  }
}

async function createDirectPurchaseOrder() {
  if (!cart.value.length) {
    createMessage.warning(t('kcg.directPurchase.selectProducts'));
    return;
  }
  if (!selectedSupplierId.value) {
    createMessage.warning(t('kcg.directPurchase.supplierRequired'));
    return;
  }

  submitting.value = true;
  try {
    const res = await createFromCart({
      supplierId: selectedSupplierId.value,
      items: cart.value.map((item) => ({
        productId: item.id,
        qty: item.qty,
        salePrice: item.salePrice,
      })),
    });
    const data = res?.data || res || {};
    cart.value = [];
    supplierSelectionOpen.value = false;
    createMessage.success(t('kcg.directPurchase.created', { poNo: data.poNo || '' }));
    go(data.poNo
      ? `/kcg/purchaseCenter/index?poNo=${encodeURIComponent(data.poNo)}`
      : '/kcg/purchaseCenter/index');
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.directPurchase.createFailed'));
  } finally {
    submitting.value = false;
  }
}

onMounted(async () => {
  await loadDicts();
  await loadProducts();
});
</script>

<template>
  <div class="sp-page" :class="{ 'kcg-has-popup': popupOpen }">
    <div v-show="!popupOpen" class="kcg-list-layer">
    <div class="sp-page-title">{{ t('kcg.replenishmentCatalog.title') }}</div>
    <!-- 筛选 + 快捷操作 -->
    <div class="sp-filter-bar">
      <div class="sp-filters">
        <a-input
          v-model:value="query.keyword"
          allow-clear
          :placeholder="t('kcg.sellingProducts.keywordPlaceholder')"
          style="width: 180px"
          @press-enter="onSearch"
        />
        <a-select
          v-model:value="query.brand"
          allow-clear
          :placeholder="t('kcg.sellingProducts.brand')"
          style="width: 110px"
          :options="brandOptions.map((o) => ({ value: o.value, label: o.label }))"
        />
        <a-select
          v-model:value="query.stockStatus"
          allow-clear
          :placeholder="t('kcg.sellingProducts.stock')"
          style="width: 100px"
          :options="stockStatusOptions"
        />
        <a-select
          v-model:value="query.purchaseRecord"
          allow-clear
          :placeholder="t('kcg.sellingProducts.purchaseRecord')"
          style="width: 110px"
          :options="purchaseRecordOptions.filter((o) => o.value)"
        />
        <div class="sp-price-range">
          <span>{{ t('kcg.sellingProducts.pricePrefix') }}</span>
          <a-input-number v-model:value="query.priceMin" :min="0" :controls="false" :placeholder="t('kcg.sellingProducts.priceLow')" />
          <span>-</span>
          <a-input-number v-model:value="query.priceMax" :min="0" :controls="false" :placeholder="t('kcg.sellingProducts.priceHigh')" />
        </div>
        <a-select v-model:value="query.sort" style="width: 120px" :options="sortOptions" />
        <a-button @click="onReset">{{ t('kcg.sellingProducts.reset') }}</a-button>
        <a-button type="primary" @click="onSearch">{{ t('kcg.sellingProducts.search') }}</a-button>
      </div>
    </div>

    <!-- 分类 + 商品 | 当前订单 -->
    <div class="sp-body">
      <aside class="sp-cats">
        <div
          v-for="c in categorySidebar"
          :key="c.value || 'all'"
          class="sp-cat"
          :class="{ active: activeCategory === c.value }"
          @click="onCategorySelect(c.value)"
        >
          <span>{{ c.label }}</span>
          <span v-if="c.count != null" class="sp-cat-count">{{ c.count }}</span>
        </div>
      </aside>

      <section class="sp-main">
        <div class="sp-toolbar">
          <div class="sp-toolbar-left">{{ t('kcg.sellingProducts.productCount', { count: total }) }}</div>
          <div class="sp-toolbar-right">
            <a-checkbox v-model:checked="onlyInStock">{{ t('kcg.sellingProducts.onlyInStock') }}</a-checkbox>
            <div class="sp-view-toggle">
              <button type="button" :class="{ active: viewMode === 'grid' }" :title="t('kcg.sellingProducts.gridView')" @click="viewMode = 'grid'">
                <AppstoreOutlined />
              </button>
              <button type="button" :class="{ active: viewMode === 'list' }" :title="t('kcg.sellingProducts.listView')" @click="viewMode = 'list'">
                <UnorderedListOutlined />
              </button>
            </div>
          </div>
        </div>

        <ASpin :spinning="loading">
          <div v-if="!displayList.length" class="sp-empty">{{ t('kcg.sellingProducts.emptyProducts') }}</div>
          <div v-else :class="viewMode === 'grid' ? 'sp-grid' : 'sp-list'">
            <div v-for="row in displayList" :key="row.id" class="sp-card">
              <div class="sp-card-media">
                <img v-if="thumb(row)" :src="thumb(row)" alt="" />
                <div v-else class="sp-card-ph">{{ t('kcg.sellingProducts.productImage') }}</div>
              </div>

              <div class="sp-card-body">
                <div class="sp-name" :title="displayProductName(row)">{{ displayProductName(row) }}</div>
                <div class="sp-line">{{ t('kcg.sellingProducts.brand') }} {{ brandLabel(row) }}</div>
                <div class="sp-line" :title="supplierLabel(row)">{{ t('kcg.sellingProducts.supplier') }} {{ supplierLabel(row) }}</div>
                <div class="sp-ref-price">{{ priceLine(row) }}</div>
              </div>

              <div class="sp-card-foot">
                <a class="sp-detail-link" @click="onViewDetail(row)">{{ t('kcg.sellingProducts.details') }}</a>
                <button type="button" class="sp-plus-btn" :title="t('kcg.sellingProducts.addToOrder')" @click="addToCart(row, 1)">
                  <PlusOutlined />
                </button>
              </div>
            </div>
          </div>
        </ASpin>

      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
      </section>

      <aside class="sp-cart">
        <div class="sp-cart-head">
          <span class="sp-cart-icon"><ShoppingCartOutlined /></span>
          <span>{{ t('kcg.sellingProducts.currentOrder') }}</span>
        </div>

        <div class="sp-cart-stats">
          <div class="sp-cart-stat">{{ t('kcg.sellingProducts.selectedSummary', { count: cartSkuCount, units: cartUnitSummary }) }}</div>
          <div class="sp-cart-kv">
            <span class="sp-cart-kv-label">{{ t('kcg.sellingProducts.goodsAmount') }}</span>
            <span class="sp-cart-kv-value">¥{{ money(cartAmount) }}</span>
          </div>
        </div>

        <div class="sp-cart-list">
          <div v-if="!cart.length" class="sp-cart-empty">
            <ShoppingCartOutlined class="sp-cart-empty-icon" />
            <div>{{ t('kcg.sellingProducts.cartEmpty') }}</div>
            <div class="sp-cart-empty-tip">{{ t('kcg.sellingProducts.cartEmptyHint') }}</div>
          </div>
          <div v-for="item in cartPreview" :key="item.id" class="sp-cart-item">
            <div class="sp-cart-thumb">
              <img v-if="item.image" :src="item.image" alt="" />
              <span v-else>{{ item.productName.slice(0, 1) }}</span>
            </div>
            <div class="sp-cart-info">
              <div class="sp-cart-name" :title="displayCartProductName(item)">{{ displayCartProductName(item) }}</div>
              <div class="sp-cart-meta">¥{{ money(item.salePrice) }} / {{ item.salesUnit || t('kcg.sellingProducts.unitFallback') }}</div>
            </div>
            <div class="sp-cart-right">
              <div class="sp-cart-stepper">
                <button type="button" @click="changeCartQty(item.id, -1)"><MinusOutlined /></button>
                <input
                  class="sp-cart-qty"
                  type="number"
                  min="1"
                  max="99999"
                  :value="item.qty"
                  @focus="($event.target as HTMLInputElement).select()"
                  @change="setCartQty(item.id, ($event.target as HTMLInputElement).value, $event.target as HTMLInputElement)"
                  @keydown.enter="($event.target as HTMLInputElement).blur()"
                />
                <button type="button" class="plus" @click="changeCartQty(item.id, 1)"><PlusOutlined /></button>
              </div>
              <div class="sp-cart-line">¥{{ money(Number(item.salePrice || 0) * Number(item.qty || 0)) }}</div>
            </div>
          </div>
          <a
            v-if="cartHasMore"
            class="sp-cart-more"
            @click.prevent="cartExpanded = !cartExpanded"
          >
            {{ cartExpanded ? t('kcg.sellingProducts.collapse') : t('kcg.sellingProducts.showMore', { count: cartSkuCount - CART_PREVIEW_LIMIT }) }}
          </a>
        </div>

        <div class="sp-cart-actions">
          <a-button block class="sp-cart-submit" :disabled="!cart.length || submitting" @click="createClueOrder">
            {{ t('kcg.directPurchase.createDemandOrder') }}
          </a-button>
          <a-button
            type="primary"
            block
            class="sp-cart-submit"
            :disabled="!directPurchaseReady || submitting"
            :loading="submitting"
            @click="openDirectPurchaseDialog"
          >
            {{ t('kcg.directPurchase.createPurchaseOrder') }}
          </a-button>
          <div v-if="supplierSelectionOpen" class="sp-direct-supplier">
            <div class="sp-direct-supplier-title">
              {{ t('kcg.directPurchase.selectSupplierTitle') }}
            </div>
            <a-alert
              type="info"
              show-icon
              :message="t('kcg.directPurchase.supplierSelectionHint')"
            />
            <a-spin :spinning="supplierLoading">
              <a-select
                v-model:value="selectedSupplierId"
                class="sp-direct-supplier-select"
                show-search
                option-filter-prop="label"
                :placeholder="t('kcg.directPurchase.supplierPlaceholder')"
                :options="supplierOptions.map((supplier) => ({
                  value: supplier.id,
                  label: supplier.code ? `${supplier.name} (${supplier.code})` : supplier.name,
                }))"
              />
              <div v-if="!supplierLoading && !supplierOptions.length" class="sp-direct-supplier-empty">
                <span>{{ t('kcg.directPurchase.noSuppliers') }}</span>
                <a-button type="link" @click="go('/kcg/supplierCenter/index')">
                  {{ t('kcg.directPurchase.manageSuppliers') }}
                </a-button>
              </div>
            </a-spin>
            <a-button
              type="primary"
              block
              class="sp-cart-submit"
              :disabled="!cart.length || !selectedSupplierId || submitting || supplierLoading"
              :loading="submitting"
              @click="createDirectPurchaseOrder"
            >
              {{ t('kcg.directPurchase.nextCreatePurchaseOrder') }}
            </a-button>
          </div>
        </div>
      </aside>
    </div>
    </div>

    <Detail @register="registerDetail" @add="onDetailAdd" @open-change="onDetailOpenChange" />
  </div>
</template>

<style scoped>
.sp-page {
  --sp-primary: #2f6bff;
  --sp-bg: #f5f7fb;
  --sp-card: #fff;
  --sp-border: #e8ecf3;
  --sp-text: #2f3542;
  --sp-muted: #8b93a7;
  position: relative;
  min-height: 100%;
  padding: 12px 16px 24px;
  background: var(--sp-bg);
  color: var(--sp-text);
}
.sp-page.kcg-has-popup {
  height: 100%;
  min-height: calc(100vh - 120px);
  max-height: 100%;
  overflow: hidden;
  padding: 0;
}
.sp-page-title {
  margin: 0 0 12px;
  color: #2f3542;
  font-size: 21px;
  font-weight: 700;
}
.kcg-list-layer { min-height: 100%; }

.sp-context {
  display: flex;
  align-items: center;
  gap: 10px 12px;
  flex-wrap: nowrap;
  background: #fff;
  border: 1px solid var(--sp-border);
  border-radius: 10px;
  padding: 8px 12px;
  margin-bottom: 12px;
  box-shadow: 0 1px 2px rgba(31, 45, 80, 0.04);
  overflow-x: auto;
}
.sp-field {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  flex-shrink: 0;
}
.sp-field-label {
  font-size: 12px;
  color: #6b7285;
  font-weight: 600;
  white-space: nowrap;
}
.sp-select {
  min-width: 0;
}
.sp-select-customer {
  width: 220px;
}
.sp-select-store {
  width: 200px;
}
.sp-meta {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  flex-shrink: 0;
  margin-left: 4px;
}
.sp-chip {
  display: inline-flex;
  align-items: center;
  gap: 3px;
  background: #f4f6fb;
  border: 1px solid #e6eaf2;
  border-radius: 4px;
  padding: 2px 8px;
  font-size: 12px;
  color: #4b5568;
  line-height: 22px;
  white-space: nowrap;
}
.sp-chip b {
  font-weight: 600;
  color: var(--sp-text);
  margin-left: 2px;
}
.sp-chip.muted {
  color: var(--sp-muted);
}
.sp-chip.muted b {
  color: var(--sp-muted);
  font-weight: 500;
}
.sp-chip-ok {
  color: #1f9d57;
  border-color: #c6ecd7;
  background: #eefaf3;
}
.sp-chip-ok :deep(.anticon) {
  font-size: 12px;
}
.sp-tip {
  color: #8b93a7;
  display: inline-flex;
  align-items: center;
  flex-shrink: 0;
  cursor: help;
  font-size: 14px;
}
.sp-tip:hover {
  color: var(--sp-primary);
}
.sp-switch {
  font-size: 12px;
  color: var(--sp-primary);
  cursor: pointer;
  white-space: nowrap;
  display: inline-flex;
  align-items: center;
  gap: 3px;
  flex-shrink: 0;
}
.sp-switch:hover {
  opacity: 0.85;
}
.sp-actions {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  flex-shrink: 0;
  margin-left: auto;
}
.sp-btn-ghost {
  height: 32px;
  padding: 0 12px !important;
  border-color: #c9d6ff !important;
  color: var(--sp-primary) !important;
  background: #f5f8ff !important;
}
.sp-btn-cart {
  height: 32px;
  padding: 0 12px !important;
  background: var(--sp-primary) !important;
  border-color: var(--sp-primary) !important;
  display: inline-flex !important;
  align-items: center;
  gap: 6px;
}
.sp-cart-badge {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 18px;
  height: 18px;
  padding: 0 5px;
  margin-left: 2px;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.22);
  font-size: 12px;
  font-weight: 700;
  line-height: 1;
}

.sp-actions-inline {
  margin-left: auto;
  display: flex;
  gap: 8px;
  flex-shrink: 0;
}
.sp-filter-bar {
  display: flex;
  align-items: center;
  gap: 10px 12px;
  flex-wrap: wrap;
  background: var(--sp-card);
  border: 1px solid var(--sp-border);
  border-radius: 10px;
  padding: 8px 12px;
  margin-bottom: 12px;
}
.sp-filters {
  display: inline-flex;
  flex-wrap: wrap;
  gap: 8px;
  align-items: center;
  flex: 1;
  min-width: 0;
}
.sp-price-range {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
  color: #667;
  white-space: nowrap;
}
.sp-price-range :deep(.ant-input-number) {
  width: 56px;
}
.sp-view-toggle {
  display: inline-flex;
  border: 1px solid var(--sp-border);
  border-radius: 6px;
  overflow: hidden;
  flex-shrink: 0;
}
.sp-view-toggle button {
  border: 0;
  background: #fff;
  width: 30px;
  height: 28px;
  cursor: pointer;
  color: #889;
  display: inline-flex;
  align-items: center;
  justify-content: center;
}
.sp-view-toggle button.active {
  background: rgba(47, 107, 255, 0.12);
  color: var(--sp-primary);
}

.sp-body {
  display: grid;
  grid-template-columns: 132px minmax(0, 1fr) 320px;
  gap: 12px;
  align-items: start;
}

.sp-cats {
  background: var(--sp-card);
  border: 1px solid var(--sp-border);
  border-radius: 10px;
  padding: 8px;
  position: sticky;
  top: 8px;
}
.sp-cat {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 12px;
  border-radius: 8px;
  cursor: pointer;
  font-size: 13px;
  color: #445;
}
.sp-cat:hover {
  background: #f3f6fc;
}
.sp-cat.active {
  background: rgba(47, 107, 255, 0.1);
  color: var(--sp-primary);
  font-weight: 600;
}
.sp-cat-count {
  color: var(--sp-muted);
  font-size: 12px;
}

.sp-main {
  background: var(--sp-card);
  border: 1px solid var(--sp-border);
  border-radius: 10px;
  padding: 12px 14px 16px;
  min-width: 0;
}

.sp-tabs {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;
  padding: 8px;
  background: #f3f5fa;
  border: 1px solid #e8ecf3;
  border-radius: 10px;
}
.sp-tab {
  border: 1px solid transparent;
  background: transparent;
  padding: 6px 12px;
  cursor: pointer;
  font-size: 13px;
  color: #5b6478;
  border-radius: 8px;
  white-space: nowrap;
  display: inline-flex;
  align-items: center;
  gap: 6px;
  line-height: 1.2;
  transition: all 0.15s ease;
}
.sp-tab:hover {
  color: var(--sp-primary);
  background: rgba(255, 255, 255, 0.85);
}
.sp-tab-label {
  font-weight: 500;
}
.sp-tab-count {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 20px;
  height: 18px;
  padding: 0 6px;
  border-radius: 999px;
  background: rgba(91, 100, 120, 0.1);
  color: #6b7285;
  font-size: 11px;
  font-weight: 600;
  font-variant-numeric: tabular-nums;
}
.sp-tab.active {
  color: var(--sp-primary);
  background: #fff;
  border-color: #d7e1ff;
  box-shadow: 0 1px 4px rgba(47, 107, 255, 0.12);
  font-weight: 600;
}
.sp-tab.active .sp-tab-label {
  font-weight: 650;
}
.sp-tab.active .sp-tab-count {
  background: rgba(47, 107, 255, 0.12);
  color: var(--sp-primary);
}

.sp-toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  margin-bottom: 10px;
  font-size: 13px;
  color: #556;
}
.sp-toolbar-left b {
  color: var(--sp-primary);
  font-weight: 700;
}
.sp-toolbar-right {
  display: inline-flex;
  align-items: center;
  gap: 12px;
  flex-shrink: 0;
}

.sp-grid {
  display: grid;
  grid-template-columns: repeat(5, minmax(0, 1fr));
  gap: 12px;
}
.sp-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.sp-list .sp-card {
  display: grid;
  grid-template-columns: 120px minmax(0, 1fr) 140px;
  gap: 14px;
  align-items: center;
  padding: 12px;
}
.sp-list .sp-card-media {
  height: 100px;
  background: #f7f0e8;
  padding: 8px;
}
.sp-list .sp-card-body {
  padding: 0;
}
.sp-list .sp-card-foot {
  border-top: 0;
  padding: 0;
  background: transparent;
  justify-content: flex-end;
}

.sp-card {
  background: #fff;
  border: 1px solid #e8ecf3;
  border-radius: 10px;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  transition: box-shadow 0.15s ease, border-color 0.15s ease;
}
.sp-card:hover {
  border-color: #c9d6ff;
  box-shadow: 0 4px 14px rgba(47, 107, 255, 0.08);
}
.sp-card-media {
  position: relative;
  height: 148px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 10px 10px 0;
  border-radius: 10px;
  overflow: hidden;
  background: #f7f0e8;
}
.sp-card-media img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}
.sp-card-ph {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #9aa3b5;
  font-size: 14px;
  font-weight: 500;
  letter-spacing: 0.02em;
}
.sp-card-body {
  padding: 10px 14px 6px;
  display: flex;
  flex-direction: column;
  gap: 4px;
  flex: 1;
}
.sp-name {
  font-size: 15px;
  font-weight: 700;
  line-height: 1.35;
  color: #1e3a5f;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
.sp-line {
  font-size: 12px;
  color: #8b93a7;
  line-height: 1.45;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.sp-ref-price {
  margin-top: 4px;
  font-size: 13px;
  font-weight: 650;
  color: #31455f;
  line-height: 1.4;
  font-variant-numeric: tabular-nums;
}
.sp-card-foot {
  margin-top: auto;
  padding: 8px 14px 14px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
}
.sp-detail-link {
  color: var(--sp-primary);
  font-size: 13px;
  font-weight: 500;
  cursor: pointer;
  white-space: nowrap;
}
.sp-detail-link:hover {
  opacity: 0.85;
}
.sp-plus-btn {
  width: 32px;
  height: 32px;
  border: 0;
  border-radius: 8px;
  background: rgba(47, 107, 255, 0.1);
  color: var(--sp-primary);
  cursor: pointer;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  flex-shrink: 0;
  transition: background 0.15s ease;
}
.sp-plus-btn:hover {
  background: rgba(47, 107, 255, 0.18);
}

.sp-empty {
  padding: 48px 0;
  text-align: center;
  color: var(--sp-muted);
}
.sp-pager {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}

.sp-cart {
  background: #fff;
  border: 1px solid #e8ecf3;
  border-radius: 12px;
  padding: 16px;
  position: sticky;
  top: 8px;
  display: flex;
  flex-direction: column;
  max-height: calc(100vh - 120px);
  box-shadow: 0 1px 3px rgba(31, 45, 80, 0.04);
}
.sp-cart-head {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: 700;
  color: #1f2937;
  margin-bottom: 12px;
}
.sp-cart-icon {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 28px;
  height: 28px;
  border-radius: 8px;
  background: rgba(47, 107, 255, 0.1);
  color: var(--sp-primary);
  font-size: 15px;
}
.sp-cart-stats {
  margin-bottom: 12px;
  padding: 0 0 12px;
  border-bottom: 1px solid #eef1f6;
}
.sp-cart-stat {
  font-size: 15px;
  font-weight: 700;
  color: #1e3a5f;
  line-height: 1.5;
  margin-bottom: 6px;
}
.sp-cart-kv {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  margin-top: 6px;
  line-height: 1.5;
}
.sp-cart-kv-label {
  flex-shrink: 0;
  font-size: 13px;
  color: #7a8699;
}
.sp-cart-kv-value {
  font-size: 13px;
  font-weight: 600;
  color: #1e3a5f;
  font-variant-numeric: tabular-nums;
  text-align: right;
}
.sp-cart-list {
  flex: 1;
  min-height: 0;
  overflow: auto;
  display: flex;
  flex-direction: column;
  padding-right: 2px;
}
.sp-cart-empty {
  padding: 28px 8px;
  text-align: center;
  color: var(--sp-muted);
  font-size: 13px;
}
.sp-cart-empty-icon {
  display: block;
  margin: 0 auto 8px;
  font-size: 28px;
  color: #c5cad6;
}
.sp-cart-empty-tip {
  margin-top: 4px;
  font-size: 12px;
  color: #a5aab8;
}
.sp-cart-item {
  display: flex;
  gap: 10px;
  align-items: center;
  width: 100%;
  padding: 10px 0;
  border-bottom: 1px solid #f0f2f7;
}
.sp-cart-item:last-child {
  border-bottom: 0;
}
.sp-cart-thumb {
  width: 44px;
  height: 44px;
  border-radius: 8px;
  background: #eef2fb;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  font-weight: 700;
  font-size: 15px;
  color: var(--sp-primary);
}
.sp-cart-thumb img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}
.sp-cart-info {
  flex: 1;
  min-width: 0;
}
.sp-cart-name {
  font-size: 13px;
  font-weight: 650;
  line-height: 1.3;
  color: #1f2937;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
.sp-cart-meta {
  margin-top: 3px;
  font-size: 12px;
  color: #8b93a7;
  line-height: 1.3;
}
.sp-cart-right {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
  gap: 4px;
  flex-shrink: 0;
  margin-left: auto;
}
.sp-cart-stepper {
  display: inline-flex;
  align-items: center;
  border: 1px solid #e1e6ef;
  border-radius: 999px;
  overflow: hidden;
  background: #f5f7fb;
  height: 26px;
}
.sp-cart-stepper button {
  width: 24px;
  height: 100%;
  border: 0;
  background: transparent;
  cursor: pointer;
  color: #667;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  font-size: 10px;
}
.sp-cart-stepper button.plus {
  color: var(--sp-primary);
}
.sp-cart-stepper button:hover {
  background: #e8edf8;
  color: var(--sp-primary);
}
.sp-cart-stepper .sp-cart-qty {
  width: 40px;
  min-width: 32px;
  height: 100%;
  border: 0;
  outline: none;
  background: transparent;
  text-align: center;
  font-size: 12px;
  font-weight: 650;
  color: #1f2937;
  font-variant-numeric: tabular-nums;
  -moz-appearance: textfield;
}
.sp-cart-stepper .sp-cart-qty::-webkit-outer-spin-button,
.sp-cart-stepper .sp-cart-qty::-webkit-inner-spin-button {
  -webkit-appearance: none;
  margin: 0;
}
.sp-cart-line {
  font-size: 12px;
  font-weight: 700;
  color: #1e3a5f;
  font-variant-numeric: tabular-nums;
  line-height: 1.2;
}
.sp-cart-more {
  display: block;
  margin: 8px 0 2px;
  font-size: 12px;
  color: var(--sp-primary);
  cursor: pointer;
  font-weight: 500;
  text-align: center;
}
.sp-cart-more:hover {
  opacity: 0.85;
}
.sp-cart-actions {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-top: 12px;
  padding-top: 12px;
  border-top: 1px solid #eef1f6;
}
.sp-direct-hint {
  color: #b45309;
  font-size: 12px;
  line-height: 1.5;
}
.sp-direct-supplier {
  display: flex;
  flex-direction: column;
  gap: 10px;
  padding: 12px;
  border: 1px solid #d7e1ff;
  border-radius: 10px;
  background: #f8faff;
}
.sp-direct-supplier-title {
  color: #1e3a5f;
  font-size: 14px;
  font-weight: 700;
}
.sp-direct-supplier-select {
  width: 100%;
}
.sp-direct-supplier-empty {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 8px;
  color: #8b5a12;
  font-size: 12px;
}
.sp-cart-draft {
  height: 36px !important;
  border-radius: 8px !important;
  border-color: var(--sp-primary) !important;
  color: var(--sp-primary) !important;
  background: #fff !important;
}
.sp-cart-draft:hover {
  background: rgba(47, 107, 255, 0.06) !important;
}
.sp-cart-submit {
  height: 40px !important;
  border-radius: 8px !important;
  font-weight: 650 !important;
  background: var(--sp-primary) !important;
  border-color: var(--sp-primary) !important;
}

@media (max-width: 1600px) {
  .sp-grid {
    grid-template-columns: repeat(4, minmax(0, 1fr));
  }
}
@media (max-width: 1400px) {
  .sp-grid {
    grid-template-columns: repeat(3, minmax(0, 1fr));
  }
  .sp-select-customer {
    width: 180px;
  }
  .sp-select-store {
    width: 160px;
  }
}
@media (max-width: 1200px) {
  .sp-body {
    grid-template-columns: 132px minmax(0, 1fr);
  }
  .sp-cart {
    grid-column: 1 / -1;
    position: static;
  }
}
@media (max-width: 900px) {
  .sp-body {
    grid-template-columns: 1fr;
  }
  .sp-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
  .sp-cats {
    display: flex;
    overflow: auto;
    position: static;
  }
  .sp-cat {
    white-space: nowrap;
  }
  .sp-context {
    flex-wrap: wrap;
  }
  .sp-actions {
    margin-left: 0;
  }
}

/* sticky pager shell (aligned with customerCenter) */
.sp-page {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 0;
  overflow: hidden;
  box-sizing: border-box;
}
.sp-page .kcg-table-card {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.sp-page .kcg-pager {
  flex-shrink: 0;
}

</style>

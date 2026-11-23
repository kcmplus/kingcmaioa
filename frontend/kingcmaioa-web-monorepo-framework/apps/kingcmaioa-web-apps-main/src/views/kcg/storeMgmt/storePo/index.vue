<script lang="ts" setup>
import { computed, onMounted, reactive, ref, watch } from 'vue';
import { useRouter } from 'vue-router';
import dayjs from 'dayjs';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { createSo, getMyStores, getProductPool } from '#/api/kcg/storeSales';
import { warehouseOptions } from '#/api/kcg/overseasWarehouse';
import { firstImageUrl } from '#/views/kcg/productCenter/helper/options';
import KcgListPager from '../../_shared/KcgListPager.vue';
import VxDatePicker from '../../productCenter/VxDatePicker.vue';

defineOptions({ name: 'KcgStorePo' });

const router = useRouter();
const { createMessage } = useMessage();
const loading = ref(false);
const submitting = ref(false);
const stores = ref<Recordable[]>([]);
const warehouses = ref<{ label: string; value: string }[]>([]);
const products = ref<Recordable[]>([]);
const cart = ref<Recordable[]>([]);
const detailRow = ref<Recordable | null>(null);

const [registerDetailModal, { openModal: openDetailModal, closeModal: closeDetailModal }] = useModal();

const form = reactive({
  companyId: undefined as string | undefined,
  storeId: undefined as string | undefined,
  warehouseCode: '' as string,
  /** 业务下单日期，默认今天，可自定义 */
  orderDate: dayjs().format('YYYY-MM-DD') as string,
  keyword: '',
  onlyMine: true,
});

const pager = reactive({
  currentPage: 1,
  pageSize: 10,
});

const productTotal = computed(() => products.value.length);
const pageProducts = computed(() => {
  const start = (pager.currentPage - 1) * pager.pageSize;
  return products.value.slice(start, start + pager.pageSize);
});

function onProductPageChange(page: number, pageSize: number) {
  if (pageSize !== pager.pageSize) {
    pager.currentPage = 1;
    pager.pageSize = pageSize;
  } else {
    pager.currentPage = page;
  }
}

const companyOptions = computed(() => {
  const map = new Map<string, string>();
  for (const s of stores.value) {
    const cid = String(s.companyId || '').trim();
    if (!cid) continue;
    if (!map.has(cid)) map.set(cid, s.companyName || cid);
  }
  return [...map.entries()].map(([value, label]) => ({ value, label }));
});

const storeOptions = computed(() => {
  let list = stores.value;
  if (form.companyId) {
    list = list.filter((s) => String(s.companyId || '') === form.companyId);
  }
  return list.map((s) => ({
    value: s.id || s.storeId,
    label: `${s.storeName}${s.companyName ? `（${s.companyName}）` : ''}`,
  }));
});

const currentStore = computed(() =>
  stores.value.find((s) => s.id === form.storeId || s.storeId === form.storeId),
);

const warehouseLabel = computed(() => {
  if (!form.warehouseCode) return '全部仓库';
  return warehouses.value.find((w) => w.value === form.warehouseCode)?.label || form.warehouseCode;
});

const cartTotalQty = computed(() => cart.value.reduce((s, i) => s + Number(i.qty || 0), 0));
const cartTotalAmount = computed(() =>
  cart.value.reduce((s, i) => s + Number(i.qty || 0) * Number(i.unitPrice || 0), 0),
);

const canSubmit = computed(() => !!form.storeId && cart.value.length > 0);
const submitBlockReason = computed(() => {
  if (!form.storeId) return '请先选择客户与门店';
  if (!cart.value.length) return '请从左侧商品池加入商品后再提交';
  return '';
});

function unwrap(res: any) {
  return res?.data ?? res ?? {};
}

function cartKey(p: Recordable) {
  return `${p.productId}__${p.warehouseCode || ''}`;
}

function thumb(row: Recordable) {
  return firstImageUrl(row.productImages || row.mainImage);
}

function isPriced(p: Recordable) {
  return Number(p.salePrice || p.unitPrice || 0) > 0;
}

async function loadStores() {
  const res = await getMyStores(form.onlyMine);
  stores.value = (unwrap(res) as any) || [];
  if (!Array.isArray(stores.value)) stores.value = [];
  if (form.storeId && !stores.value.some((s) => (s.id || s.storeId) === form.storeId)) {
    form.storeId = undefined;
  }
  if (form.companyId && !companyOptions.value.some((c) => c.value === form.companyId)) {
    form.companyId = undefined;
  }
}

async function loadWarehouses() {
  const res = await warehouseOptions();
  const data = unwrap(res);
  const arr = Array.isArray(data) ? data : [];
  warehouses.value = arr.map((x: any) => ({
    label: x.label || x.whName || x.warehouseName || x.name,
    value: x.value || x.whCode || x.warehouseCode || x.code,
  })).filter((x) => !!x.value);
}

async function searchProducts() {
  loading.value = true;
  try {
    const res = await getProductPool({
      warehouseCode: form.warehouseCode || undefined,
      keyword: form.keyword || undefined,
    });
    const data = unwrap(res);
    products.value = Array.isArray(data) ? data : [];
    pager.currentPage = 1;
  } finally {
    loading.value = false;
  }
}

function onWarehouseSelect(code: string) {
  if (form.warehouseCode === code) return;
  form.warehouseCode = code;
  searchProducts();
}

function onCompanyChange() {
  if (!form.companyId) return;
  const st = currentStore.value;
  if (st && String(st.companyId || '') !== form.companyId) {
    form.storeId = undefined;
  }
}

watch(
  () => form.storeId,
  (sid) => {
    const st = stores.value.find((s) => (s.id || s.storeId) === sid);
    if (st?.companyId) form.companyId = st.companyId;
  },
);

function openProductDetail(p: Recordable) {
  detailRow.value = p;
  openDetailModal(true);
}

function addToCart(p: Recordable, fromDetail = false) {
  if (!form.storeId) {
    createMessage.warning('请先选择客户门店');
    return false;
  }
  const price = Number(p.salePrice || 0);
  const key = cartKey(p);
  const exist = cart.value.find((c) => cartKey(c) === key);
  if (exist) {
    exist.qty = Number(exist.qty || 0) + 1;
    createMessage.success('已增加数量');
    if (fromDetail) closeDetailModal();
    return true;
  }
  cart.value.push({
    productId: p.productId,
    skuCode: p.skuCode,
    productName: p.productName,
    productImages: p.productImages,
    unitPrice: price > 0 ? price : undefined,
    baseUnit: p.baseUnit,
    availableQty: p.availableQty,
    warehouseCode: p.warehouseCode,
    warehouseName: p.warehouseName,
    qty: 1,
  });
  if (price <= 0) {
    createMessage.warning(`${p.skuCode || '商品'} 未带进货价，请在清单中填写后再提交`);
  } else {
    createMessage.success('已加入清单');
  }
  if (fromDetail) closeDetailModal();
  return true;
}

function onDetailAdd() {
  if (!detailRow.value) return Promise.reject();
  const ok = addToCart(detailRow.value, true);
  return ok ? Promise.resolve() : Promise.reject();
}

function removeCart(item: Recordable) {
  const key = cartKey(item);
  cart.value = cart.value.filter((c) => cartKey(c) !== key);
}

async function submit() {
  if (!form.storeId) {
    createMessage.warning('请选择门店');
    return;
  }
  if (!cart.value.length) {
    createMessage.warning('请添加商品');
    return;
  }
  const invalidQty = cart.value.find((c) => Number(c.qty || 0) <= 0);
  if (invalidQty) {
    createMessage.warning(`请填写有效数量：${invalidQty.skuCode || invalidQty.productName}`);
    return;
  }
  const unpriced = cart.value.filter((c) => Number(c.unitPrice || 0) <= 0);
  if (unpriced.length) {
    createMessage.warning(
      `请先填写门店进货价：${unpriced.map((c) => c.skuCode || c.productName).join('、')}`,
    );
    return;
  }
  const missingWh = cart.value.find((c) => !c.warehouseCode);
  if (missingWh) {
    createMessage.warning(`商品缺少出库仓：${missingWh.skuCode || missingWh.productName}`);
    return;
  }

  const groups = new Map<string, Recordable[]>();
  for (const c of cart.value) {
    const wh = String(c.warehouseCode);
    if (!groups.has(wh)) groups.set(wh, []);
    groups.get(wh)!.push(c);
  }

  submitting.value = true;
  try {
    const soNos: string[] = [];
    for (const [warehouseCode, items] of groups) {
      const res = await createSo({
        storeId: form.storeId,
        warehouseCode,
        orderDate: form.orderDate || dayjs().format('YYYY-MM-DD'),
        items: items.map((c) => ({
          productId: c.productId,
          qty: c.qty,
          unitPrice: c.unitPrice,
        })),
      });
      const data = unwrap(res);
      const soNo = data?.so?.soNo || data?.soNo;
      if (soNo) soNos.push(soNo);
    }
    createMessage.success(soNos.length ? `已提交 ${soNos.join('、')}` : '已提交');
    cart.value = [];
    router.push('/kcg/storeMgmt/storeOrder/index');
  } catch (e: any) {
    createMessage.error(e?.message || '提交失败');
  } finally {
    submitting.value = false;
  }
}

onMounted(async () => {
  await Promise.all([loadStores(), loadWarehouses()]);
  await searchProducts();
});
</script>

<template>
  <div class="spo-layout">
    <aside class="spo-side">
      <div class="spo-side-title">仓库选择</div>
      <div class="spo-wh" :class="{ active: form.warehouseCode === '' }" @click="onWarehouseSelect('')">
        <span>全部仓库</span>
        <span class="spo-wh-tag">全部</span>
      </div>
      <div
        v-for="w in warehouses"
        :key="w.value"
        class="spo-wh"
        :class="{ active: form.warehouseCode === w.value }"
        @click="onWarehouseSelect(w.value)"
      >
        <span>{{ w.label }}</span>
      </div>
      <div v-if="!warehouses.length" class="spo-muted" style="padding: 8px 4px">暂无仓库</div>
    </aside>

    <div class="spo-main">
      <div class="spo-head">
        <div>
          <div class="spo-title">创建门店进货单</div>
          <div class="spo-sub">{{ warehouseLabel }} · 先选客户与门店，再从美国仓可售池加入商品</div>
        </div>
        <a-button type="link" @click="router.push('/kcg/storeMgmt/storeOrder/index')">前往门店订单 →</a-button>
      </div>

      <a-card size="small" class="spo-card">
        <a-space wrap>
          <a-checkbox v-model:checked="form.onlyMine" @change="loadStores">只看我负责的门店</a-checkbox>
          <a-select
            v-model:value="form.companyId"
            allow-clear
            placeholder="选择客户"
            style="width: 240px"
            :options="companyOptions"
            show-search
            option-filter-prop="label"
            @change="onCompanyChange"
          />
          <a-select
            v-model:value="form.storeId"
            allow-clear
            placeholder="选择门店"
            style="width: 280px"
            :options="storeOptions"
            show-search
            option-filter-prop="label"
          />
          <span class="spo-muted">下单日期</span>
          <VxDatePicker
            v-model="form.orderDate"
            format="YYYY-MM-DD"
            placeholder="选择下单日期"
            style="width: 160px"
          />
        </a-space>
        <div v-if="currentStore" class="spo-ship">
          客户：{{ currentStore.companyName || '-' }} ·
          门店：{{ currentStore.storeName || '-' }} ·
          Ship To：{{ currentStore.address || '-' }}
          {{ currentStore.city || '' }} {{ currentStore.state || '' }} ·
          交易方式：{{ currentStore.tradeMethod || '-' }}
          <span v-if="currentStore.paymentTerm"> / {{ currentStore.paymentTerm }}</span>
        </div>
      </a-card>

      <a-row :gutter="12">
        <a-col :span="16">
          <a-card size="small" title="美国仓商品池">
            <a-space style="margin-bottom: 12px">
              <a-input
                v-model:value="form.keyword"
                placeholder="商品名称 / SKU"
                style="width: 240px"
                allow-clear
                @press-enter="searchProducts"
              />
              <a-button type="primary" :loading="loading" @click="searchProducts">查询</a-button>
            </a-space>
            <a-spin :spinning="loading">
              <div class="spo-cards">
                <div
                  v-for="p in pageProducts"
                  :key="cartKey(p)"
                  class="spo-prod"
                >
                  <div class="spo-prod-img" @click="openProductDetail(p)">
                    <img v-if="thumb(p)" :src="thumb(p)" alt="" />
                    <span v-else>无图</span>
                    <span v-if="p.warehouseName" class="spo-prod-wh">{{ p.warehouseName }}</span>
                  </div>
                  <div class="spo-prod-body">
                    <div class="spo-prod-name" :title="p.productName" @click="openProductDetail(p)">
                      {{ p.productName || '-' }}
                    </div>
                    <div class="spo-muted">SKU {{ p.skuCode }} · {{ p.packConvert || p.baseUnit || '件' }}</div>
                    <div class="spo-price" :class="{ warn: !isPriced(p) }">
                      {{ isPriced(p) ? `进货价 USD ${Number(p.salePrice || 0).toFixed(2)}` : '未设置进货价' }}
                    </div>
                    <div class="spo-avail">可售 {{ p.availableQty }} {{ p.baseUnit || '件' }}</div>
                    <div class="spo-prod-actions">
                      <a @click="openProductDetail(p)">详情</a>
                      <a-button type="primary" size="small" @click="addToCart(p)">加入清单</a-button>
                    </div>
                  </div>
                </div>
              </div>
              <a-empty v-if="!products.length && !loading" description="暂无商品" />
            </a-spin>
            <KcgListPager
              v-model:current="pager.currentPage"
              v-model:page-size="pager.pageSize"
              :total="productTotal"
              @change="onProductPageChange"
            />
          </a-card>
        </a-col>

        <a-col :span="8">
          <a-card size="small" title="进货清单 · 待提交">
            <div v-if="currentStore" class="spo-muted" style="margin-bottom: 8px">
              {{ currentStore.companyName }} / {{ currentStore.storeName }}
            </div>
            <div v-for="c in cart" :key="cartKey(c)" class="spo-cart-item">
              <div class="spo-cart-top">
                <div class="spo-cart-thumb">
                  <img v-if="thumb(c)" :src="thumb(c)" alt="" />
                  <span v-else>无图</span>
                </div>
                <div style="min-width: 0; flex: 1">
                  <div class="spo-prod-name" style="font-size: 13px">{{ c.productName }}</div>
                  <div class="spo-muted">{{ c.skuCode }} · {{ c.warehouseName || c.warehouseCode }}</div>
                </div>
                <a @click="removeCart(c)">移除</a>
              </div>
              <div class="spo-cart-row">
                <a-input-number v-model:value="c.qty" :min="1" :max="Number(c.availableQty || 999999)" size="small" />
                <a-input-number
                  v-model:value="c.unitPrice"
                  :min="0"
                  :step="0.01"
                  :precision="2"
                  size="small"
                  style="width: 110px"
                  placeholder="进货价"
                  :status="Number(c.unitPrice || 0) <= 0 ? 'error' : undefined"
                />
                <span class="spo-muted">USD</span>
              </div>
            </div>
            <a-empty v-if="!cart.length" description="清单为空" />
            <div style="margin-top: 12px; font-weight: 600">
              合计 {{ cartTotalQty }} 件 · USD {{ cartTotalAmount.toFixed(2) }}
            </div>
            <div class="spo-muted" style="margin: 8px 0">提交时校验库存、进货价与授信额度；多仓商品将拆成多张订单</div>
            <div v-if="!canSubmit" class="spo-submit-hint">
              {{ submitBlockReason }}
            </div>
            <a-button
              class="spo-submit-btn"
              type="primary"
              block
              :loading="submitting"
              :disabled="!canSubmit"
              @click="submit"
            >
              下一步：校验并提交
            </a-button>
          </a-card>
        </a-col>
      </a-row>
    </div>

    <BasicModal
      @register="registerDetailModal"
      title="商品详情"
      :width="720"
      :centered="true"
      :mask-closable="true"
      :destroy-on-close="true"
      :show-ok-btn="!!detailRow"
      ok-text="加入清单"
      cancel-text="关闭"
      @ok="onDetailAdd"
    >
      <div v-if="detailRow" class="kcg-dv">
        <div class="kcg-dv-head">
          <div class="spo-detail-img">
            <img v-if="thumb(detailRow)" :src="thumb(detailRow)" alt="" />
            <span v-else>无图</span>
          </div>
          <div style="min-width: 0; flex: 1">
            <div class="kcg-dv-no">{{ detailRow.productName || '—' }}</div>
            <div class="kcg-dv-sub">
              <span>SKU <b>{{ detailRow.skuCode || '—' }}</b></span>
              <span>{{ detailRow.productNameEn || '' }}</span>
            </div>
          </div>
        </div>
<div class="kcg-dv-stats">
          <div class="kcg-dv-stat">
            <div class="l">可售库存</div>
            <div class="n">{{ detailRow.availableQty ?? 0 }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">门店进货价</div>
            <div class="n money" :style="isPriced(detailRow) ? '' : 'color:#d97706'">
              {{ isPriced(detailRow) ? `USD ${Number(detailRow.salePrice || 0).toFixed(2)}` : '未设置' }}
            </div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">品牌</div>
            <div class="n" style="font-size: 15px">{{ detailRow.brand || '—' }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">所属仓库</div>
            <div class="n" style="font-size: 15px">{{ detailRow.warehouseName || detailRow.warehouseCode || '—' }}</div>
          </div>
        </div>

        <div class="kcg-dv-section">
          <div class="kcg-dv-title">商品信息</div>
          <div class="kcg-dv-grid cols-2">
            <div class="kcg-dv-cell">
              <div class="k">条码</div>
              <div class="v mono">{{ detailRow.barcode || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">规格</div>
              <div class="v">{{ detailRow.specModel || '—' }}</div>
            </div>
<div class="kcg-dv-cell">
              <div class="k">包装</div>
              <div class="v">{{ detailRow.packConvert || detailRow.baseUnit || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">分类</div>
              <div class="v">{{ detailRow.category1 || '—' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">可售库存</div>
              <div class="v">{{ detailRow.availableQty ?? 0 }} {{ detailRow.baseUnit || '件' }}</div>
            </div>
            <div class="kcg-dv-cell">
              <div class="k">门店进货价</div>
              <div class="v" :class="{ money: isPriced(detailRow) }">
                {{ isPriced(detailRow) ? `USD ${Number(detailRow.salePrice || 0).toFixed(2)}` : '未设置（加入后可手填）' }}
              </div>
            </div>
          </div>
          <div class="kcg-dv-note">
            商品需按 SKU 加入进货清单；未设置进货价时，可在下方清单中手动填写单价。
          </div>
        </div>
      </div>
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-detail.scss';
.spo-layout {
  --spo-primary: #7c6bf0;
  --spo-primary-soft: #efeaff;
  --spo-primary-border: #d9d0ff;
  display: flex;
  gap: 12px;
  padding: 20px;
  background: #f3f4f8;
  min-height: 100%;
}
.spo-side {
  width: 200px;
  flex-shrink: 0;
  background: #fff;
  border: 1px solid #eef0f3;
  border-radius: 8px;
  padding: 12px 8px;
  align-self: flex-start;
  max-height: calc(100vh - 120px);
  overflow: auto;
}
.spo-side-title {
  font-size: 14px;
  font-weight: 700;
  color: #111827;
  padding: 0 8px 8px;
}
.spo-wh {
  padding: 9px 10px;
  border-radius: 6px;
  cursor: pointer;
  font-size: 13px;
  color: #374151;
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 6px;
}
.spo-wh:hover { background: var(--spo-primary-soft); }
.spo-wh.active {
  background: var(--spo-primary);
  color: #fff;
  font-weight: 600;
}
.spo-wh-tag {
  font-size: 11px;
  background: rgba(0, 0, 0, 0.08);
  border-radius: 4px;
  padding: 1px 6px;
}
.spo-wh.active .spo-wh-tag { background: rgba(255, 255, 255, 0.25); }
.spo-main { flex: 1; min-width: 0; }
.spo-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}
.spo-title { font-size: 24px; font-weight: 700; color: #1f2937; line-height: 1.2; }
.spo-sub { color: #6b7280; margin-top: 4px; font-size: 13px; }
.spo-card { margin-bottom: 12px; }
.spo-ship { margin-top: 8px; color: #555; font-size: 13px; line-height: 1.5; }
.spo-muted { color: #888; font-size: 12px; }
.spo-cards {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 12px;
}
.spo-prod {
  display: flex;
  gap: 10px;
  background: #fff;
  border: 1px solid #eef0f3;
  border-radius: 8px;
  padding: 10px;
}
.spo-prod-img {
  width: 72px;
  height: 72px;
  border-radius: 6px;
  background: #f3f4f6;
  overflow: hidden;
  flex-shrink: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #9ca3af;
  font-size: 12px;
  cursor: pointer;
  position: relative;
}
.spo-prod-img img { width: 100%; height: 100%; object-fit: cover; }
.spo-prod-wh {
  position: absolute;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.55);
  color: #fff;
  font-size: 10px;
  text-align: center;
  padding: 1px 2px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.spo-prod-body { min-width: 0; flex: 1; }
.spo-prod-name {
  font-weight: 600;
  font-size: 14px;
  color: #111827;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  cursor: pointer;
}
.spo-prod-name:hover { color: var(--spo-primary); }
.spo-price { margin-top: 4px; font-weight: 600; color: var(--spo-primary); }
.spo-price.warn { color: #d97706; }
.spo-avail { color: var(--spo-primary); font-size: 13px; margin-top: 2px; }
.spo-layout :deep(.ant-btn-primary) {
  background: var(--spo-primary);
  border-color: var(--spo-primary);
}
.spo-submit-btn {
  height: 40px;
  font-size: 14px;
  font-weight: 600;
  letter-spacing: 0.5px;
}
/* 禁用态的按钮改为浅紫底 + 深紫字，避免深灰字压在紫色底上看不清 */
.spo-layout :deep(.spo-submit-btn.ant-btn-primary[disabled]),
.spo-layout :deep(.spo-submit-btn.ant-btn-primary[disabled]:hover) {
  background: #ddd6ff;
  border-color: #ddd6ff;
  color: #4f3fc4;
  opacity: 1;
}
.spo-submit-hint {
  display: flex;
  align-items: center;
  gap: 6px;
  margin-bottom: 8px;
  padding: 6px 10px;
  border-radius: 6px;
  background: #f5f3ff;
  border: 1px dashed #c7bcf5;
  color: #5b4bc4;
  font-size: 12px;
  line-height: 1.5;
}
.spo-layout :deep(.ant-btn-link) {
  color: var(--spo-primary);
}
.spo-prod-actions {
  margin-top: 8px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.spo-cart-item {
  border-bottom: 1px solid #f0f0f0;
  padding: 8px 0;
}
.spo-cart-top {
  display: flex;
  gap: 8px;
  align-items: flex-start;
}
.spo-cart-thumb {
  width: 40px;
  height: 40px;
  border-radius: 4px;
  background: #f3f4f6;
  overflow: hidden;
  flex-shrink: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 10px;
  color: #9ca3af;
}
.spo-cart-thumb img { width: 100%; height: 100%; object-fit: cover; }
.spo-cart-row {
  display: flex;
  gap: 8px;
  align-items: center;
  margin-top: 8px;
}
.spo-detail-head {
  display: flex;
  gap: 14px;
  margin-bottom: 14px;
}
.spo-detail-img {
  width: 96px;
  height: 96px;
  border-radius: 8px;
  background: #f3f4f6;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #9ca3af;
  flex-shrink: 0;
}
.spo-detail-img img { width: 100%; height: 100%; object-fit: cover; }
/* 商品详情头部沿用详情视图规范，封面放大 */
.kcg-dv-head .spo-detail-img { width: 76px; height: 76px; flex-shrink: 0; }
.spo-detail h3 { margin: 0 0 4px; font-size: 16px; }
@media (max-width: 1100px) {
  .spo-cards { grid-template-columns: 1fr; }
  .spo-side { width: 160px; }
}
</style>

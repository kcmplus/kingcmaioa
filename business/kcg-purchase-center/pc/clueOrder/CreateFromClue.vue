<script lang="ts" setup>
/**
 * 从已通过需求单按供应商拆单创建采购单（N 供应商 → N 采购单）
 */
import { computed, onMounted, ref } from 'vue';
import { useGo, useMessage } from '@kingcmaioa/hooks';
import { createFromClueOrders, previewFromClueOrders } from '#/api/kcg/purchaseCenter';
import { getInfo as getProductInfo } from '#/api/kcg/productCenter';

defineOptions({ name: 'KcgCreateFromClue' });

const SELECT_KEY = 'kcg_clue_po_select';
const { createMessage } = useMessage();
const go = useGo();
const emit = defineEmits(['back', 'done']);

const loading = ref(false);
const submitting = ref(false);
const clueOrderIds = ref<string[]>([]);
const preview = ref<any>({
  sourceOrderNos: [],
  totalQty: 0,
  supplierCount: 0,
  poCount: 0,
  skuCount: 0,
  groups: [],
});

const lineColumns = [
  { title: '商品', key: 'product', width: 200 },
  { title: '来源需求单及数量', key: 'sources', width: 180 },
  { title: '商品统一配料表', key: 'ingredient', width: 170 },
  { title: '采购数量', key: 'qty', width: 110 },
  { title: '采购单价', key: 'price', width: 120 },
  { title: '行金额', key: 'amount', width: 120 },
];

function ingredientOk(line: any) {
  if (line?.hasUnifiedIngredient === true) return true;
  if (line?.hasUnifiedIngredient === false) return false;
  const f = line?.unifiedIngredientFile || line?.ingredientFile;
  if (!f) return false;
  try {
    const list = typeof f === 'string' ? JSON.parse(f) : f;
    return Array.isArray(list) ? list.length > 0 : !!f;
  } catch {
    return !!f;
  }
}
function missingLines() {
  const arr: any[] = [];
  (preview.value.groups || []).forEach((g: any) => (g.lines || []).forEach((l: any) => {
    if (!ingredientOk(l)) arr.push({ ...l, supplierName: g.supplierName });
  }));
  return arr;
}
function goUpload(line: any) {
  const pid = line.productId;
  if (!pid) {
    createMessage.warning('该行缺少商品ID，请到供应链商品库手动打开编辑并上传配料表');
    go('/kcg/productCenter/index');
    return;
  }
  sessionStorage.setItem('kcg_product_edit_id', String(pid));
  go(`/kcg/productCenter/index?edit=${encodeURIComponent(String(pid))}`);
}
async function refreshIngredient(quiet = false) {
  loading.value = true;
  try {
    const jobs: Promise<any>[] = [];
    (preview.value.groups || []).forEach((g: any) => (g.lines || []).forEach((l: any) => {
      if (!l.productId) return;
      jobs.push(
        getProductInfo(l.productId).then((res: any) => {
          const info = res?.data || res || {};
          const file = info.unifiedIngredientFile;
          let ok = false;
          try {
            const list = typeof file === 'string' ? JSON.parse(file) : file;
            ok = Array.isArray(list) ? list.length > 0 : !!file;
          } catch { ok = !!file; }
          l.unifiedIngredientFile = file;
          l.hasUnifiedIngredient = ok;
        }).catch(() => {}),
      );
    }));
    await Promise.all(jobs);
    if (quiet) return;
    const miss = missingLines();
    if (!miss.length) createMessage.success('配料表已齐全，可以创建采购单');
    else createMessage.warning(`还有 ${miss.length} 个商品缺配料表`);
  } finally {
    loading.value = false;
  }
}

const canSubmit = computed(() => (preview.value.groups || []).length > 0);

function money(v: any) {
  const n = Number(v || 0);
  return n.toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

function resolveClueListPath() {
  return '/kcg/clueOrder/index';
}

function resolvePurchasePath() {
  return '/kcg/purchaseCenter/index';
}

function sourceText(sources: any[] = []) {
  return sources
    .map((s) => {
      const no = String(s.orderNo || '');
      const short = no.includes('-') ? no.split('-').slice(-1)[0] : no;
      return `${short}:${s.qty}${''}`;
    })
    .join(' / ');
}

function loadIds() {
  try {
    const raw = sessionStorage.getItem(SELECT_KEY);
    const arr = raw ? JSON.parse(raw) : [];
    clueOrderIds.value = Array.isArray(arr) ? arr.map(String).filter(Boolean) : [];
  } catch {
    clueOrderIds.value = [];
  }
}

async function loadPreview() {
  if (!clueOrderIds.value.length) {
    createMessage.warning('请先从需求单列表勾选已通过订单');
    emit('back');
    return;
  }
  loading.value = true;
  try {
    const res: any = await previewFromClueOrders({ clueOrderIds: [...clueOrderIds.value] });
    const data = res?.data || res || {};
    preview.value = {
      sourceOrderNos: data.sourceOrderNos || [],
      totalQty: Number(data.totalQty || 0),
      supplierCount: Number(data.supplierCount || 0),
      poCount: Number(data.poCount || data.supplierCount || 0),
      skuCount: Number(data.skuCount || 0),
      groups: Array.isArray(data.groups) ? data.groups : [],
      clueOrderIds: data.clueOrderIds || clueOrderIds.value,
    };
  } catch (e: any) {
    createMessage.error(e?.message || '预览失败');
    preview.value.groups = [];
  } finally {
    loading.value = false;
  }
}

function onBack() {
  emit('back');
}

async function onSubmit() {
  if (!canSubmit.value) return createMessage.warning('暂无可创建的采购单');
  const miss = missingLines();
  if (miss.length) {
    createMessage.error(`有 ${miss.length} 个商品缺商品统一配料表（${miss.slice(0, 3).map((m: any) => m.productName || m.skuCode).join('、')}${miss.length > 3 ? '等' : ''}），请先去上传，否则不能创建采购单`);
    return;
  }
  submitting.value = true;
  try {
    const res: any = await createFromClueOrders({
      clueOrderIds: [...clueOrderIds.value],
      groups: preview.value.groups,
    });
    const data = res?.data || res || {};
    const count = data.count ?? data.poNos?.length ?? preview.value.poCount;
    sessionStorage.removeItem(SELECT_KEY);
    createMessage.success(`已创建 ${count} 张采购单（待审核）`);
    emit('done');
  } catch (e: any) {
    createMessage.error(e?.message || '创建采购单失败');
  } finally {
    submitting.value = false;
  }
}

onMounted(async () => {
  loadIds();
  await loadPreview();
  // 预览接口未带商品档案配料表，进入页后自动按商品主数据回填
  if ((preview.value.groups || []).length) {
    await refreshIngredient(true);
  }
});
</script>

<template>
  <div class="cf-page" v-loading="loading">
    <div class="cf-head">
      <div>
        <h1 class="cf-title">创建采购单</h1>
        <p class="cf-desc">按商品供货商归类：有几家供应商就生成几张采购单，提交后进入待审核。</p>
      </div>
      <div class="cf-actions">
        <a-button @click="onBack">返回需求单</a-button>
        <a-button :loading="loading" @click="refreshIngredient">刷新配料表</a-button>
        <a-button type="primary" class="cf-submit" :loading="submitting" :disabled="!canSubmit" @click="onSubmit">
          提交并创建 {{ preview.poCount || 0 }} 张采购单
        </a-button>
      </div>
    </div>

    <section class="cf-card">
      <div class="cf-sec">本次采购来源</div>
      <div class="cf-stats">
        <div class="cf-stat">
          <div class="cf-stat-label">来源需求单</div>
          <div class="cf-stat-val">{{ (preview.sourceOrderNos || []).join('、') || '—' }}</div>
        </div>
        <div class="cf-stat">
          <div class="cf-stat-label">待采购总量</div>
          <div class="cf-stat-val">{{ preview.totalQty }} 件</div>
        </div>
        <div class="cf-stat">
          <div class="cf-stat-label">归类供应商</div>
          <div class="cf-stat-val">{{ preview.supplierCount }} 家</div>
        </div>
        <div class="cf-stat">
          <div class="cf-stat-label">预生成采购单</div>
          <div class="cf-stat-val accent">{{ preview.poCount }} 张</div>
        </div>
      </div>
    </section>

    <section v-for="(g, gi) in preview.groups" :key="`${g.supplierId || 'x'}-${gi}`" class="cf-card cf-po">
      <div class="cf-po-head">
        <div>
          <div class="cf-po-title">
            采购单 {{ gi + 1 }}
            <span class="cf-po-supplier">{{ g.supplierName || '未指定供应商' }}</span>
          </div>
          <div class="cf-po-meta">
            草稿单号 <b>{{ g.draftPoNo || '提交后生成' }}</b>
            · 结算币种 {{ g.currency || 'CNY' }}
            · {{ g.itemCount || (g.lines || []).length }} 款商品
          </div>
        </div>
        <div class="cf-po-sum">本单合计 {{ g.currency || 'CNY' }} {{ money(g.subtotal) }}</div>
      </div>
      <a-table
        :columns="lineColumns"
        :data-source="g.lines || []"
        :pagination="false"
        row-key="productId"
        bordered
        size="middle"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'product'">
            <div class="cf-prod">
              <a class="cf-link">{{ record.skuCode || record.productId }}</a>
              <div class="cf-prod-name">{{ record.productName || '—' }}</div>
              <div v-if="record.packSpec" class="cf-prod-spec">{{ record.packSpec }}</div>
            </div>
          </template>
          <template v-else-if="column.key === 'sources'">
            <span class="cf-src">{{ sourceText(record.sources) }}</span>
          </template>
          <template v-else-if="column.key === 'ingredient'">
            <template v-if="ingredientOk(record)">
              <a-tag color="success">已有</a-tag>
            </template>
            <template v-else>
              <a-tag color="error">缺失·必传</a-tag>
              <a-button type="link" size="small" @click="goUpload(record)">去上传</a-button>
            </template>
          </template>
          <template v-else-if="column.key === 'qty'">
            {{ record.qty }} {{ record.purchaseUnit || '盒' }}
          </template>
          <template v-else-if="column.key === 'price'">
            {{ record.currency || g.currency || 'CNY' }} {{ money(record.unitPrice) }}
          </template>
          <template v-else-if="column.key === 'amount'">
            {{ record.currency || g.currency || 'CNY' }} {{ money(record.lineAmount) }}
          </template>
        </template>
      </a-table>
    </section>

    <div class="cf-banner">
      <b>归类与编号规则</b>
      更换供应商会自动把商品挪到对应供应商分组；一张采购单对应一家供应商与一种结算币种；提交后正式锁定采购单号。
    </div>
  </div>
</template>

<style scoped>
.cf-page {
  --p: #2f6bff;
  --g: #28c76f;
  /* 不锁 height:100%，交给 .app-main 纵向滚动，避免底部内容看不了 */
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 16px 20px 28px;
  background: #f5f7fb;
  color: #1e3a5f;
  -webkit-overflow-scrolling: touch;
}
.cf-crumb { font-size: 12px; color: #8b93a7; margin-bottom: 10px; }
.cf-head { display: flex; justify-content: space-between; gap: 16px; margin-bottom: 14px; align-items: flex-start; }
.cf-actions { display: flex; align-items: center; justify-content: flex-end; gap: 8px; flex-shrink: 0; margin-left: auto; }
.cf-back { color: var(--p); cursor: pointer; font-size: 13px; font-weight: 600; }
.cf-title { margin: 6px 0 0; font-size: 22px; font-weight: 700; color: #1f2937; }
.cf-desc { margin: 6px 0 0; font-size: 13px; color: #8b93a7; max-width: 720px; }
.cf-submit {
  background: var(--g) !important;
  border-color: var(--g) !important;
  font-weight: 600 !important;
  height: 36px !important;
  flex-shrink: 0;
}
.cf-card {
  background: #fff;
  border: 1px solid #e8ecf3;
  border-radius: 12px;
  padding: 16px 18px;
  margin-bottom: 14px;
}
.cf-sec { font-size: 15px; font-weight: 700; margin-bottom: 12px; }
.cf-stats {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 12px;
}
.cf-stat {
  background: #f7f9fc;
  border: 1px solid #eef1f6;
  border-radius: 10px;
  padding: 12px 14px;
}
.cf-stat-label { font-size: 12px; color: #8b93a7; font-weight: 600; margin-bottom: 6px; }
.cf-stat-val { font-size: 15px; font-weight: 700; color: #1f2937; word-break: break-all; }
.cf-stat-val.accent { color: var(--g); font-size: 20px; }
.cf-po-head {
  display: flex; justify-content: space-between; gap: 12px; align-items: flex-start; margin-bottom: 12px;
}
.cf-po-title { font-size: 16px; font-weight: 700; }
.cf-po-supplier {
  display: inline-block; margin-left: 8px; padding: 2px 8px; border-radius: 6px;
  background: #eef4ff; color: var(--p); font-size: 13px; font-weight: 650;
}
.cf-po-meta { margin-top: 6px; font-size: 12px; color: #8b93a7; }
.cf-po-sum { font-size: 15px; font-weight: 700; color: #1f2937; white-space: nowrap; }
.cf-prod-name { font-size: 13px; color: #1f2937; margin-top: 2px; }
.cf-prod-spec { font-size: 12px; color: #8b93a7; }
.cf-link { color: var(--p); font-weight: 600; }
.cf-src { font-size: 12px; color: #5b6478; }
.cf-muted { color: #b0b7c3; font-size: 12px; }
.cf-banner {
  padding: 12px 16px; border-radius: 10px; background: #eefaf3; border: 1px solid #ccefdc;
  color: #1f9d57; font-size: 13px; line-height: 1.55;
}
.cf-banner b { margin-right: 6px; }
@media (max-width: 1000px) {
  .cf-stats { grid-template-columns: 1fr 1fr; }
  .cf-head, .cf-po-head { flex-direction: column; }
}
</style>

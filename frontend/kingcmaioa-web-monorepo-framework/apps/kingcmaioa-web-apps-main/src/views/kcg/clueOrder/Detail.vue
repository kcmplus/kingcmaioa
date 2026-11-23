<script lang="ts" setup>
/**
 * 需求单详情（内嵌整页，避免弹层下仍露出列表）
 */
import { computed, ref, watch } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';
import { clueAudit, clueCreate, clueInfo } from '#/api/kcg/purchaseCenter';

const props = defineProps<{ id: string }>();
const emit = defineEmits<{ back: []; changed: []; copied: [] }>();
const { createMessage } = useMessage();

const loading = ref(false);
const info = ref<Recordable>({});
const lines = ref<any[]>([]);
const copying = ref(false);
const auditing = ref(false);

const orderNo = computed(() => info.value.orderNo || '-');
const title = computed(() => `需求单详情 · ${orderNo.value}`);
const statusText = computed(() => statusLabel(info.value.auditStatus));
const statusClass = computed(() => {
  const s = String(info.value.auditStatus || '');
  if (s === 'audited' || s === 'approved') return 'ok';
  if (s === 'merged') return 'merged';
  if (s === 'rejected') return 'bad';
  return 'pending';
});
/** 与列表页一致：仅「待审核」需求单可审核 */
const isPending = computed(() =>
  ['pending', 'sales_pending', 'purchase_pending'].includes(String(info.value.auditStatus || '')),
);
const historyLines = computed(() =>
  String(info.value.auditHistory || '')
    .split('\n')
    .map((x) => x.trim())
    .filter(Boolean),
);
const submitDate = computed(() => {
  const t = info.value.creatorTime;
  if (!t) return '-';
  const d = new Date(t);
  if (Number.isNaN(d.getTime())) return String(t).slice(0, 10);
  const m = String(d.getMonth() + 1).padStart(2, '0');
  const day = String(d.getDate()).padStart(2, '0');
  return `${d.getFullYear()}-${m}-${day}`;
});

const columns = [
  { title: '商品 ID', key: 'sku', width: 110 },
  { title: '商品名称', dataIndex: 'productName', key: 'name' },
  { title: '需求数量', key: 'qty', width: 110 },
  { title: '参考采购价', key: 'price', width: 120 },
  { title: '本单已采购', key: 'bought', width: 110 },
  { title: '来源', key: 'src', width: 120 },
];

function statusLabel(s?: string) {
  const v = String(s || '');
  if (v === 'audited' || v === 'approved') return '审核通过';
  if (v === 'merged') return '已合并采购';
  if (v === 'rejected') return '已驳回';
  if (['pending', 'sales_pending', 'purchase_pending'].includes(v)) return '待审核';
  return v || '-';
}

function money(v: any) {
  const n = Number(v);
  return Number.isFinite(n) ? n.toFixed(2) : '-';
}

function unitOf(r: any) {
  return r.purchaseUnit || '盒';
}

async function loadDetail(id?: string) {
  info.value = {};
  lines.value = [];
  if (!id) return;
  loading.value = true;
  try {
    const res: any = await clueInfo(id);
    const detail = res?.data || res || {};
    info.value = detail;
    lines.value = Array.isArray(detail.lines) ? detail.lines : [];
  } catch (e: any) {
    createMessage.error(e?.message || '加载详情失败');
  } finally {
    loading.value = false;
  }
}

watch(
  () => props.id,
  (id) => loadDetail(id),
  { immediate: true },
);

async function onAudit(pass: boolean) {
  const id = String(info.value.id || props.id || '');
  if (!id) {
    createMessage.warning('缺少需求单ID');
    return;
  }
  if (!isPending.value) {
    createMessage.warning('只能审核「待审核」需求单');
    return;
  }
  auditing.value = true;
  try {
    await clueAudit({ id, level: 1, pass, opinion: pass ? '通过' : '驳回' });
    createMessage.success(pass ? '审核通过' : '已驳回');
    await loadDetail(id);
    emit('changed');
  } catch (e: any) {
    createMessage.error(e?.message || '审核失败');
  } finally {
    auditing.value = false;
  }
}

async function onCopy() {
  if (!lines.value.length) {
    createMessage.warning('无可复制明细');
    return;
  }
  copying.value = true;
  try {
    const res: any = await clueCreate({
      creatorName: info.value.creatorName || '美国销售',
      purpose: info.value.purpose,
      expectArriveDate: info.value.expectArriveDate,
      domesticWarehouse: info.value.domesticWarehouse,
      domesticWarehouseId: info.value.domesticWarehouseId,
      researchSource: info.value.researchSource,
      listReason: info.value.listReason,
      targetPriceRef: info.value.targetPriceRef,
      researchNote: info.value.researchNote,
      attachFiles: info.value.attachFiles,
      lines: lines.value.map((l) => ({
        productId: l.productId,
        skuCode: l.skuCode,
        productName: l.productName,
        packSpec: l.packSpec,
        qty: l.qty,
        refPrice: l.refPrice,
        currency: l.currency || 'CNY',
        marketNote: l.marketNote,
        supplierId: l.supplierId,
        supplierName: l.supplierName,
        purchaseUnit: l.purchaseUnit || '盒',
      })),
    });
    const data = res?.data || res || {};
    createMessage.success(`已复制为新需求单 ${data.orderNo || ''}`);
    emit('copied');
  } catch (e: any) {
    createMessage.error(e?.message || '复制失败');
  } finally {
    copying.value = false;
  }
}
</script>

<template>
  <div class="cd-page" v-loading="loading">
    <a-button style="margin-bottom: 12px" @click="emit('back')">← 返回需求单</a-button>
    <div class="cd-head">
      <div>
        <div class="cd-title-row">
          <h1 class="cd-title">{{ title }}</h1>
          <span class="cd-tag" :class="statusClass">{{ statusText }}</span>
        </div>
        <p class="cd-desc">审批通过只确认需求合理，不代表采购已下单或商品在途。</p>
      </div>
      <div class="cd-actions">
        <template v-if="isPending">
          <a-button type="primary" class="cd-ok" :loading="auditing" @click="onAudit(true)">审核通过</a-button>
          <a-button danger :loading="auditing" @click="onAudit(false)">驳回</a-button>
        </template>
        <a-button class="cd-copy" :loading="copying" @click="onCopy">复制新需求单</a-button>
      </div>
    </div>

    <section class="cd-card">
      <div class="cd-sec">订单信息</div>
      <div class="cd-grid4">
        <div><span class="lbl">申请人</span><span class="val">{{ info.creatorName || '-' }}</span></div>
        <div><span class="lbl">需求用途</span><span class="val">{{ info.purpose || '-' }}</span></div>
        <div><span class="lbl">国内仓库</span><span class="val">{{ info.domesticWarehouse || '-' }}</span></div>
        <div><span class="lbl">希望到仓</span><span class="val">{{ info.expectArriveDate ? String(info.expectArriveDate).slice(0, 10) : '-' }}</span></div>
        <div><span class="lbl">提交日期</span><span class="val">{{ submitDate }}</span></div>
        <div><span class="lbl">采购关联</span><span class="val">{{ info.purchaseLink || '尚未合并采购' }}</span></div>
      </div>
    </section>

    <section class="cd-card">
      <div class="cd-sec">需求商品</div>
      <a-table :columns="columns" :data-source="lines" :pagination="false" row-key="id" bordered size="middle">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'sku'">
            <a class="link">{{ record.skuCode || '-' }}</a>
          </template>
          <template v-else-if="column.key === 'qty'">{{ record.qty ?? 0 }} {{ unitOf(record) }}</template>
          <template v-else-if="column.key === 'price'">
            {{ record.currency || 'CNY' }} {{ money(record.refPrice) }}
          </template>
          <template v-else-if="column.key === 'bought'">
            {{ record.purchasedQty ?? 0 }} {{ unitOf(record) }}
          </template>
          <template v-else-if="column.key === 'src'">需求商品池</template>
        </template>
      </a-table>
    </section>

    <div class="cd-two">
      <section class="cd-card">
        <div class="cd-sec">市场依据</div>
        <div class="cd-kv"><span class="lbl">调研方式</span><span class="val">{{ info.researchSource || '-' }}</span></div>
        <div class="cd-kv">
          <span class="lbl">附件</span>
          <span class="val">
            <template v-if="info.attachFiles">
              <a v-for="(f, i) in String(info.attachFiles).split(',')" :key="i" class="link" :href="f.trim()" target="_blank">
                {{ f.trim().split('/').pop() || f.trim() }}
              </a>
            </template>
            <template v-else>—</template>
          </span>
        </div>
        <div class="cd-kv"><span class="lbl">说明</span><span class="val">{{ info.listReason || info.researchNote || '-' }}</span></div>
        <div class="cd-kv"><span class="lbl">目标门店</span><span class="val">不要求</span></div>
      </section>
      <section class="cd-card">
        <div class="cd-sec">审批记录</div>
        <div v-if="!historyLines.length" class="muted">暂无记录</div>
        <div v-for="(h, i) in historyLines" :key="i" class="cd-hist">{{ h }}</div>
        <div class="cd-kv" style="margin-top: 10px">
          <span class="lbl">采购动作</span>
          <span class="val">由采购专员批量选择</span>
        </div>
      </section>
    </div>

    <div class="cd-next">
      <b>下一步</b>
      采购专员在已通过需求单列表勾选多单，汇总同 SKU 需求，再按一家供应商一张采购单建单。
    </div>
  </div>
</template>

<style scoped>
.cd-page {
  /* 不锁 height:100%，交给 .app-main 纵向滚动，避免底部内容看不了 */
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 8px 20px 28px;
  background: #f5f7fb;
  color: #1e3a5f;
  -webkit-overflow-scrolling: touch;
}
.cd-head { display: flex; justify-content: space-between; gap: 16px; margin-bottom: 14px; }
.cd-title-row { display: flex; align-items: center; gap: 10px; flex-wrap: wrap; }
.cd-title { margin: 0; font-size: 22px; font-weight: 700; color: #1f2937; }
.cd-desc { margin: 6px 0 0; font-size: 13px; color: #8b93a7; }
.cd-tag {
  display: inline-flex; align-items: center; height: 24px; padding: 0 10px; border-radius: 999px;
  font-size: 12px; font-weight: 650;
}
.cd-tag.ok { background: #e8f8ef; color: #1f9d57; }
.cd-tag.pending { background: #fff4e5; color: #d97706; }
.cd-tag.merged { background: #eef4ff; color: #2f6bff; }
.cd-tag.bad { background: #fdeaea; color: #ea5455; }
.cd-copy { flex-shrink: 0; }
.cd-actions { display: flex; align-items: center; gap: 8px; flex-shrink: 0; flex-wrap: wrap; }
.cd-ok { background: #28c76f !important; border-color: #28c76f !important; font-weight: 600 !important; }
.cd-card {
  background: #fff; border: 1px solid #e8ecf3; border-radius: 12px; padding: 16px 18px; margin-bottom: 14px;
}
.cd-sec { font-size: 15px; font-weight: 700; margin-bottom: 12px; }
.cd-grid4 { display: grid; grid-template-columns: repeat(4, minmax(0, 1fr)); gap: 12px; }
.lbl { display: block; font-size: 12px; color: #8b93a7; margin-bottom: 4px; }
.val { font-size: 13px; font-weight: 600; color: #1e3a5f; word-break: break-all; }
.link { color: #2f6bff; margin-right: 8px; }
.cd-two { display: grid; grid-template-columns: 1fr 1fr; gap: 14px; }
.cd-kv { display: grid; grid-template-columns: 80px 1fr; gap: 8px; margin-bottom: 8px; font-size: 13px; }
.cd-hist { font-size: 13px; color: #31455f; line-height: 1.6; }
.muted { color: #8b93a7; font-size: 13px; }
.cd-next {
  padding: 12px 16px; border-radius: 10px; background: #eefaf3; border: 1px solid #c6ecd7;
  color: #1f7a4c; font-size: 13px; line-height: 1.55;
}
.cd-next b { margin-right: 8px; }
@media (max-width: 900px) {
  .cd-grid4, .cd-two { grid-template-columns: 1fr; }
  .cd-head { flex-direction: column; }
}
</style>

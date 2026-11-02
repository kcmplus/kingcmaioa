<script lang="ts" setup>
import { computed, onMounted, ref, watch } from 'vue';
import { useGo } from '@kingcmaioa/hooks';
import { useUserStore } from '@vben/stores';
import FilterBar from './components/FilterBar.vue';
import SupplyChainFlow from './components/SupplyChainFlow.vue';
import AttentionPanel from './components/AttentionPanel.vue';
import TrendLineChart from './components/TrendLineChart.vue';
import TodoBarChart from './components/TodoBarChart.vue';
import StatusPieChart from './components/StatusPieChart.vue';
import TodoRecentPanel from './components/TodoRecentPanel.vue';
import QuickNav from './components/QuickNav.vue';
import { loadPortalData } from './helper/loadPortalData';
import { resolveRange } from './helper/range';
import type { HotProduct, KpiItem, PortalOverview, PortalView, RangePreset, RecentDoc, TodoItem } from './helper/types';

defineOptions({ name: 'KcgSupplyPortal' });
const go = useGo();
const userStore = useUserStore();
const loading = ref(false);
const preset = ref<RangePreset>('30d');
const view = ref<PortalView>('all');
const customRange = ref<[number, number] | null>(null);
const lastRefresh = ref('');
const data = ref<PortalOverview>({ kpis: [], todoBar: { labels: [], values: [] }, statusPie: [], trend: { dates: [], purchase: [], inbound: [], sales: [] }, hotProducts: [], todos: [], recentDocs: [] });
const userName = computed(() => { const u: any = userStore.getUserInfo || {}; return u.userName || u.realName || u.userAccount || '同事'; });
const rangeLabel = computed(() => { const { start, end } = resolveRange(preset.value, customRange.value); const fmt = (t: number) => new Date(t).toLocaleDateString('zh-CN', { month: '2-digit', day: '2-digit' }); return `${fmt(start)} — ${fmt(end)}`; });
const totalTodo = computed(() => data.value.todoBar.values.reduce((sum, n) => sum + Number(n || 0), 0));
const activeKpis = computed(() => data.value.kpis.filter((item) => ['supplierActive', 'skuTotal', 'purchaseShipping', 'firstMileTransit'].includes(item.key)));
const periodTotal = computed(() => data.value.trend.purchase.reduce((a, b) => a + Number(b || 0), 0) + data.value.trend.inbound.reduce((a, b) => a + Number(b || 0), 0) + data.value.trend.sales.reduce((a, b) => a + Number(b || 0), 0));
function navigate(path?: string) { if (path) go(path); }
async function refresh() { loading.value = true; try { const { start, end } = resolveRange(preset.value, customRange.value); data.value = await loadPortalData({ start, end, view: view.value }); lastRefresh.value = `更新于 ${new Date().toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit' })}`; } finally { loading.value = false; } }
watch([preset, view, customRange], refresh, { deep: true });
onMounted(refresh);
</script>

<template>
  <main class="cockpit">
    <header class="cockpit-head">
      <div class="head-brand"><span class="brand-mark">K</span><div><p class="head-kicker">KCG / SUPPLY CHAIN CONTROL ROOM</p><h1>供应链经营驾驶舱</h1><p class="head-sub">{{ userName }}，先看堵点，再看增长。当前数据范围：{{ rangeLabel }}</p></div></div>
      <div class="head-controls"><FilterBar v-model:preset="preset" v-model:view="view" v-model:custom-range="customRange" :loading="loading" :last-refresh="lastRefresh" @refresh="refresh" /></div>
    </header>

    <section class="flow-section"><div class="section-heading"><div><span class="section-kicker">LIVE OPERATING FLOW</span><h2>货物现在走到哪一步</h2></div><span class="section-note">节点数字为当前存量 · 点击进入处理</span></div><SupplyChainFlow :items="data.kpis" @click="(item: KpiItem) => navigate(item.path)" /></section>

    <section class="signal-grid">
      <AttentionPanel :todos="data.todos" :total="totalTodo" :loading="loading" @click="(item: TodoItem) => navigate(item.path)" />
      <div class="summary-panel"><div class="panel-title"><span>经营摘要</span><small>真实状态，不是期间累计</small></div><div class="summary-metrics"><button v-for="item in activeKpis" :key="item.key" type="button" class="summary-metric" @click="navigate(item.path)"><span>{{ item.label }}</span><strong>{{ item.value }}</strong><em>{{ item.key === 'purchaseShipping' || item.key === 'firstMileTransit' ? '在途' : '当前' }}</em></button></div><div class="period-callout"><div><span>所选期间新增业务量</span><strong>{{ periodTotal }}</strong><small>采购 + 国内入库 + 销售</small></div><div class="period-line"><i></i><i></i><i></i></div></div></div>
    </section>

    <section class="analysis-section"><div class="section-heading"><div><span class="section-kicker">PERIOD ANALYSIS</span><h2>这段时间，业务怎么走</h2></div><span class="section-note">趋势按创建时间统计 · {{ rangeLabel }}</span></div><div class="analysis-grid"><div class="chart-shell chart-shell--wide"><TrendLineChart :dates="data.trend.dates" :purchase="data.trend.purchase" :inbound="data.trend.inbound" :sales="data.trend.sales" /></div><div class="chart-shell"><TodoBarChart :labels="data.todoBar.labels" :values="data.todoBar.values" /></div></div></section>

    <section class="detail-grid"><div class="chart-shell"><StatusPieChart :data="data.statusPie" :view="view" /></div><div class="recent-shell"><TodoRecentPanel :todos="data.todos" :recent="data.recentDocs" :loading="loading" @todo="(item: TodoItem) => navigate(item.path)" @doc="(item: RecentDoc) => navigate(item.path)" /></div></section>
    <section class="quick-section"><QuickNav @go="navigate" /></section>
    <p class="data-footnote">数据口径：当前待处理与在途为实时状态；趋势与最近单据按所选期间的创建时间统计。图表只展示已有业务数据，不推算金额、毛利或库存周转。</p>
  </main>
</template>

<style scoped lang="scss">
.cockpit { min-height:100%; padding:28px 32px 42px; color:#19324d; background:#f1f5f6; }
.cockpit-head { display:flex; justify-content:space-between; gap:28px; padding-bottom:25px; border-bottom:1px solid #d9e4e8; }
.head-brand { display:flex; gap:15px; align-items:flex-start; }.brand-mark { display:grid; place-items:center; width:38px; height:38px; border-radius:12px; color:#fff; background:#0d6268; font-size:21px; font-weight:800; box-shadow:0 8px 18px #0d626833; }.head-kicker,.section-kicker { margin:0 0 7px; color:#167c80; font-size:10px; font-weight:800; letter-spacing:.16em; }.head-brand h1 { margin:0; font-size:28px; letter-spacing:-.04em; }.head-sub { margin:7px 0 0; color:#738596; font-size:12px; }.head-controls { min-width:560px; padding-top:2px; }
.flow-section,.analysis-section,.detail-grid,.quick-section { margin-top:25px; }.section-heading { display:flex; justify-content:space-between; align-items:flex-end; gap:18px; margin-bottom:12px; }.section-heading h2 { margin:0; font-size:18px; letter-spacing:-.02em; }.section-note { color:#8897a4; font-size:11px; }.signal-grid { display:grid; grid-template-columns:minmax(0,1.15fr) minmax(360px,.85fr); gap:14px; margin-top:18px; }.summary-panel,.chart-shell :deep(.portal-card),.recent-shell :deep(.portal-card),.quick-section :deep(.portal-card) { border:1px solid #dce7ea; border-radius:15px; background:#fff; box-shadow:0 10px 30px #24475c0b; }.summary-panel { padding:20px; }.panel-title { display:flex; justify-content:space-between; align-items:baseline; padding-bottom:16px; border-bottom:1px solid #edf1f2; font-size:15px; font-weight:800; }.panel-title small { color:#93a0ab; font-size:11px; font-weight:400; }.summary-metrics { display:grid; grid-template-columns:repeat(2,1fr); gap:10px; margin-top:14px; }.summary-metric { position:relative; display:flex; flex-direction:column; align-items:flex-start; padding:13px 14px; border:1px solid #e6edef; border-radius:11px; background:#fbfdfd; text-align:left; cursor:pointer; }.summary-metric:hover { border-color:#77b7b6; background:#f3fbfa; }.summary-metric span { color:#718391; font-size:11px; }.summary-metric strong { margin-top:6px; color:#16485c; font-size:25px; }.summary-metric em { position:absolute; right:12px; bottom:13px; color:#5d9b8e; font-size:10px; font-style:normal; }.period-callout { display:flex; justify-content:space-between; align-items:center; margin-top:14px; padding:16px; border-radius:11px; color:#eaf8f7; background:#165c68; }.period-callout span,.period-callout small { display:block; color:#b8d9d8; font-size:11px; }.period-callout strong { display:block; margin:2px 0; font-size:28px; }.period-line { display:flex; align-items:flex-end; gap:5px; height:34px; }.period-line i { display:block; width:8px; border-radius:3px 3px 0 0; background:#80c2bc; }.period-line i:nth-child(1){height:14px}.period-line i:nth-child(2){height:26px}.period-line i:nth-child(3){height:20px}.analysis-grid { display:grid; grid-template-columns:minmax(0,1.6fr) minmax(300px,.8fr); gap:14px; }.detail-grid { display:grid; grid-template-columns:minmax(300px,.75fr) minmax(0,1.25fr); gap:14px; }.chart-shell :deep(.portal-card),.recent-shell :deep(.portal-card),.quick-section :deep(.portal-card) { margin:0; box-shadow:none; }.chart-shell :deep(.ant-card-head-title),.recent-shell :deep(.ant-card-head-title),.quick-section :deep(.ant-card-head-title) { color:#19324d; }.data-footnote { margin:22px 0 0; color:#91a0aa; font-size:11px; line-height:1.7; }
@media (max-width:1100px) { .cockpit { padding:22px 18px 35px; }.cockpit-head { flex-direction:column; }.head-controls { min-width:0; }.signal-grid,.analysis-grid,.detail-grid { grid-template-columns:1fr; } }
@media (max-width:600px) { .cockpit { padding:17px 12px 28px; }.head-brand h1 { font-size:23px; }.section-heading { align-items:flex-start; flex-direction:column; gap:6px; }.summary-metrics { grid-template-columns:1fr 1fr; }.head-controls :deep(.ant-picker) { width:100%; }.head-controls :deep(.range-control) { align-items:stretch; }.head-controls :deep(.range-control > *) { max-width:100%; } }
</style>

<script lang="ts" setup>
/**
 * KCG 供应链业务数据门户
 * 主数据 → 采购 → 仓储物流 → 销售 → 财务
 */
import { computed, onMounted, ref, watch } from 'vue';

import { useGo } from '@kingcmaioa/hooks';
import { useUserStore } from '@vben/stores';

import ChainKpiBoard from './components/ChainKpiBoard.vue';
import FilterBar from './components/FilterBar.vue';
import ProductImageWall from './components/ProductImageWall.vue';
import QuickNav from './components/QuickNav.vue';
import StatusPieChart from './components/StatusPieChart.vue';
import TodoBarChart from './components/TodoBarChart.vue';
import TodoRecentPanel from './components/TodoRecentPanel.vue';
import TrendLineChart from './components/TrendLineChart.vue';
import { loadPortalData } from './helper/loadPortalData';
import { resolveRange } from './helper/range';
import type {
  HotProduct,
  KpiItem,
  PortalOverview,
  PortalView,
  RangePreset,
  RecentDoc,
  TodoItem,
} from './helper/types';

defineOptions({ name: 'KcgSupplyPortal' });

const go = useGo();
const userStore = useUserStore();

const loading = ref(false);
const preset = ref<RangePreset>('30d');
const view = ref<PortalView>('all');
const customRange = ref<[number, number] | null>(null);
const data = ref<PortalOverview>({
  kpis: [],
  todoBar: { labels: [], values: [] },
  statusPie: [],
  trend: { dates: [], purchase: [], inbound: [], sales: [] },
  hotProducts: [],
  todos: [],
  recentDocs: [],
});

const userName = computed(() => {
  const u: any = userStore.getUserInfo || {};
  return u.userName || u.realName || u.userAccount || '同事';
});

const rangeLabel = computed(() => {
  const { start, end } = resolveRange(preset.value, customRange.value);
  const fmt = (t: number) => {
    const d = new Date(t);
    return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`;
  };
  return `${fmt(start)} ~ ${fmt(end)}`;
});

function navigate(path?: string) {
  if (!path) return;
  go(path);
}

async function refresh() {
  loading.value = true;
  try {
    const { start, end } = resolveRange(preset.value, customRange.value);
    data.value = await loadPortalData({ start, end, view: view.value });
  } finally {
    loading.value = false;
  }
}

watch([preset, view, customRange], () => refresh(), { deep: true });
onMounted(() => refresh());
</script>

<template>
  <div class="data-portal">
    <div class="data-portal__header">
      <div>
        <div class="eyebrow">KCG Supply Chain</div>
        <h1>供应链数据门户</h1>
        <p>{{ userName }} · 当前筛选 {{ rangeLabel }}</p>
      </div>
      <div class="chain-hint">
        <span>主数据</span><i>/</i><span>采购</span><i>/</i><span>国内仓</span><i>/</i>
        <span>头程</span><i>/</i><span>海外仓</span><i>/</i><span>销售</span><i>/</i><span>财务</span>
      </div>
    </div>

    <FilterBar
      v-model:preset="preset"
      v-model:view="view"
      v-model:custom-range="customRange"
      @refresh="refresh" />

    <ChainKpiBoard :items="data.kpis" :loading="loading" @click="(item: KpiItem) => navigate(item.path)" />

    <a-row :gutter="[12, 12]" class="mb">
      <a-col :xs="24" :xl="14">
        <TrendLineChart
          :dates="data.trend.dates"
          :purchase="data.trend.purchase"
          :inbound="data.trend.inbound"
          :sales="data.trend.sales" />
      </a-col>
      <a-col :xs="24" :md="12" :xl="5">
        <TodoBarChart :labels="data.todoBar.labels" :values="data.todoBar.values" />
      </a-col>
      <a-col :xs="24" :md="12" :xl="5">
        <StatusPieChart :data="data.statusPie" :view="view" />
      </a-col>
    </a-row>

    <ProductImageWall
      :items="data.hotProducts"
      :loading="loading"
      @click="(item: HotProduct) => navigate(item.path)" />

    <TodoRecentPanel
      :todos="data.todos"
      :recent="data.recentDocs"
      :loading="loading"
      @todo="(item: TodoItem) => navigate(item.path)"
      @doc="(item: RecentDoc) => navigate(item.path)" />

    <QuickNav @go="navigate" />
  </div>
</template>

<style scoped lang="scss">
.data-portal {
  /* 嵌在首页自定义门户时父级定高；单独菜单打开时由 .app-main 滚动。两边都要能滑到底 */
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  padding: 14px 16px 28px;
  overflow: visible;
  background:
    radial-gradient(900px 320px at 0% 0%, rgba(115, 103, 240, 0.1), transparent 55%),
    #f5f5f9;
}

.data-portal__header {
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  gap: 12px;
  flex-wrap: wrap;
  margin-bottom: 12px;

  .eyebrow {
    font-size: 11px;
    letter-spacing: 0.08em;
    text-transform: uppercase;
    color: #7367f0;
    font-weight: 700;
  }

  h1 {
    margin: 2px 0 0;
    font-size: 22px;
    font-weight: 700;
    color: #2f2b3d;
  }

  p {
    margin: 2px 0 0;
    font-size: 13px;
    color: #6f6b7d;
  }
}

.chain-hint {
  font-size: 12px;
  color: #a8aaae;
  background: rgba(255, 255, 255, 0.8);
  border-radius: 999px;
  padding: 6px 12px;

  i {
    margin: 0 4px;
    color: #d0cfd5;
    font-style: normal;
  }

  span {
    color: #6f6b7d;
  }
}

.mb {
  margin-bottom: 12px;
}
</style>

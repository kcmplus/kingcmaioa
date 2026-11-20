<script lang="ts" setup>
import { computed, onMounted, reactive, ref, toRefs, watch } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useAccessStore } from '@vben/stores';

import { Pagination } from 'ant-design-vue';

import { getBizTodoPortal } from '#/api/system/bizTodo';
import { getInfo as getVisualDevInfo } from '#/api/onlineDev/visualDev';
import { getFormFieldMap } from '#/components/FormGenerator/src/helper/formFieldSync';
import { $t } from '#/locales';
import { openBizTodoData } from '#/utils/bizTodoOpen';

import BizTodoFieldCell from '#/views/system/bizTodo/BizTodoFieldCell.vue';
import { useBizTodoColResize } from '#/views/system/bizTodo/useBizTodoColResize';

defineOptions({ name: 'SystemBizTodoPortal' });

const { colStyle, startResize } = useBizTodoColResize('biz-todo-portal-col-widths');
const { createMessage } = useMessage();

const appLabel = ref('未选择应用');
const appSearch = ref('');

const state = reactive({
  loading: false,
  query: { systemId: undefined as string | undefined, level: undefined as string | undefined, keyword: '' },
  data: {
    viewMode: 'scoped',
    summary: { total: 0, high: 0, mid: 0, low: 0, overdue: 0, dueToday: 0, appCount: 0, ruleCount: 0 },
    groups: [] as any[],
  },
  activeGroupId: '',
  activeRuleId: '',
  levelFilter: 'all' as 'all' | 'high' | 'mid' | 'low',
  page: 1,
  pageSize: 20,
});
const { loading, query, data, activeGroupId, activeRuleId, levelFilter, page, pageSize } = toRefs(state);

const levelOptions = [
  { label: '高危', value: 'high' },
  { label: '中', value: 'mid' },
  { label: '低', value: 'low' },
];

function groupKey(g: any) {
  return g?.systemId || `group-${g?.systemName || '未选择应用'}`;
}

const activeGroup = computed(() => state.data.groups.find((g) => groupKey(g) === state.activeGroupId) || null);
const activeTab = computed(
  () =>
    activeGroup.value?.tabs?.find((t: any) => t.ruleId === state.activeRuleId) || activeGroup.value?.tabs?.[0] || null,
);
const columns = computed(() => activeTab.value?.columns || []);

const filteredGroups = computed(() => {
  const q = appSearch.value.trim().toLowerCase();
  if (!q) return state.data.groups;
  return state.data.groups.filter((g) => String(g?.systemName || '').toLowerCase().includes(q));
});

const statItems = computed(() => [
  { key: 'total', label: '待办总数', value: state.data.summary.total, tone: 'primary' },
  { key: 'high', label: '高危', value: state.data.summary.high, tone: 'high' },
  { key: 'mid', label: '中风险', value: state.data.summary.mid, tone: 'mid' },
  { key: 'low', label: '低风险', value: state.data.summary.low, tone: 'low' },
  { key: 'overdue', label: '已逾期', value: state.data.summary.overdue, tone: 'warn' },
  { key: 'dueToday', label: '今日到期', value: state.data.summary.dueToday, tone: 'today' },
]);

function keywordPass(item: any, tab: any, group: any) {
  const n = (query.value.keyword || '').trim().toLowerCase();
  if (!n) return true;
  const hay = [tab?.tag, tab?.ruleName, group?.systemName, item?.dataId, item?.tag]
    .filter(Boolean)
    .join(' ')
    .toLowerCase();
  if (hay.includes(n)) return true;
  if (item?.row && typeof item.row === 'object') {
    for (const c of Object.values(item.row)) {
      if (c != null && String(c).toLowerCase().includes(n)) return true;
    }
  }
  return false;
}

function levelPass(item: any) {
  if (state.levelFilter !== 'all') return item.level === state.levelFilter;
  if (query.value.level) return item.level === query.value.level;
  return true;
}

const mergedItems = computed(() => {
  const arr: any[] = [];
  const g = activeGroup.value;
  if (g) {
    (g.tabs || []).forEach((tab: any) => {
      if (state.activeRuleId && tab.ruleId !== state.activeRuleId) return;
      (tab.items || []).forEach((it: any) => {
        if (!levelPass(it) || !keywordPass(it, tab, g)) return;
        arr.push({
          ...it,
          systemId: it.systemId || g.systemId,
          systemCode: it.systemCode || g.systemCode,
          systemName: it.systemName || g.systemName || '未选择应用',
          ruleId: tab.ruleId,
          ruleTag: tab.tag,
          ruleName: tab.ruleName || tab.tag,
          columns: tab.columns || [],
        });
      });
    });
    const rank = (l: string) => (l === 'high' ? 0 : l === 'mid' ? 1 : 2);
    arr.sort((a, b) => {
      const ra = rank(a.level);
      const rb = rank(b.level);
      if (ra !== rb) return ra - rb;
      return Number(a.remainDays ?? 0) - Number(b.remainDays ?? 0);
    });
  }
  return arr;
});

const displayItems = computed(() => {
  const start = (state.page - 1) * state.pageSize;
  return mergedItems.value.slice(start, start + state.pageSize);
});

const paginationProps = computed(() => ({
  current: state.page,
  pageSize: state.pageSize,
  total: mergedItems.value.length,
  size: 'small' as const,
  showSizeChanger: true,
  showQuickJumper: true,
  pageSizeOptions: ['20', '50', '100', '500'],
  showTotal: (total: number) => $t('component.table.total', { total }),
}));

function levelLabel(level: string) {
  if (level === 'high') return '高危';
  if (level === 'mid') return '中';
  if (level === 'low') return '低';
  return level || '-';
}

function remainDays(item: any) {
  const n = Number(item?.remainDays ?? 0);
  return n > 0 ? n : 0;
}

function overdueDays(item: any) {
  const overdue = Number(item?.overdueDays ?? 0);
  if (overdue > 0) return overdue;
  const remain = Number(item?.remainDays ?? 0);
  return remain < 0 ? Math.abs(remain) : 0;
}

function resolveColumn(item: any, col: any) {
  return item?.columns?.find((c: any) => c.vModel === col.vModel) || col;
}

function resetPage() {
  state.page = 1;
}

async function enrichColumns(groups: any[]) {
  const allTabs = (groups || []).flatMap((g) => g.tabs || []);
  const needEnrich = (cols: any[]) =>
    (cols || []).some((c: any) => {
      if (!c?.vModel) return false;
      if (c.kingcmaioaKey) return ['select', 'radio', 'checkbox'].includes(c.kingcmaioaKey) && !c.options?.length;
      return true;
    });
  const formIds = [
    ...new Set(allTabs.filter((t) => t.formId && needEnrich(t.columns)).map((t) => t.formId)),
  ] as string[];
  if (!formIds.length) return;
  const perms = (useAccessStore().accessCodes || []) as string[];
  if (
    !perms.includes('onlineDev.formDesign') &&
    !perms.includes('onlineDev.sysForm') &&
    !perms.includes('generator.flowForm')
  ) {
    return;
  }
  const metaMap = new Map<string, Map<string, any>>();
  await Promise.all(
    formIds.map(async (formId) => {
      try {
        const res = await getVisualDevInfo(formId, { errorMessageMode: 'none' });
        const info = res?.data ?? res ?? {};
        let formData = info.formData;
        if (typeof formData === 'string') {
          try {
            formData = JSON.parse(formData);
          } catch {
            formData = {};
          }
        }
        metaMap.set(formId, getFormFieldMap(formData?.fields));
      } catch {
        // ignore
      }
    }),
  );
  (groups || []).forEach((g) => {
    (g.tabs || []).forEach((tab: any) => {
      const fmap = metaMap.get(tab.formId);
      if (!fmap) return;
      (tab.columns || []).forEach((col: any) => {
        const design = fmap.get(col.vModel);
        if (!design) return;
        col.kingcmaioaKey = col.kingcmaioaKey || design.__config__?.kingcmaioaKey || design.kingcmaioaKey || '';
        if (['select', 'radio', 'checkbox'].includes(col.kingcmaioaKey)) {
          if (design.options?.length) col.options = design.options;
          col.props = col.props || design.props || { label: 'fullName', value: 'id' };
        }
        if (col.kingcmaioaKey === 'slider') {
          col.min = col.min ?? design.min;
          col.max = col.max ?? design.max;
          col.step = col.step ?? design.step;
          col.activeColor = col.activeColor || design.activeColor;
          col.trackColor = col.trackColor || design.trackColor;
          col.textColor = col.textColor || design.textColor;
          if (col.showPercent === undefined) col.showPercent = design.showPercent;
          col.barHeight = col.barHeight ?? design.barHeight;
        }
      });
    });
  });
}

function selectGroup(g: any) {
  state.activeGroupId = groupKey(g);
  appLabel.value = g?.systemName || '未选择应用';
  state.query.systemId = g?.systemId || undefined;
  state.activeRuleId = g?.tabs?.[0]?.ruleId || '';
  resetPage();
}

function resolveActive() {
  const groups = state.data.groups || [];
  if (!groups.length) {
    state.activeGroupId = '';
    appLabel.value = '未选择应用';
    state.activeRuleId = '';
    state.query.systemId = undefined;
    return;
  }
  if (!groups.some((g) => groupKey(g) === state.activeGroupId)) {
    selectGroup(groups[0]);
    return;
  }
  const g = groups.find((gg) => groupKey(gg) === state.activeGroupId);
  const tabs = g?.tabs || [];
  if (!state.activeRuleId || !tabs.some((t: any) => t.ruleId === state.activeRuleId)) {
    state.activeRuleId = tabs[0]?.ruleId || '';
  }
  appLabel.value = g?.systemName || '未选择应用';
}

function loadData() {
  state.loading = true;
  getBizTodoPortal({})
    .then((res) => {
      const vo = res?.data ?? res ?? {};
      const groups = Array.isArray(vo.groups) ? vo.groups : [];
      state.data = {
        viewMode: vo.viewMode || 'scoped',
        summary: { ...state.data.summary, ...(vo.summary || {}) },
        groups,
      };
      resolveActive();
      state.loading = false;
      enrichColumns(groups).then(() => {
        state.data = { ...state.data, groups: [...groups] };
      });
    })
    .catch(() => {
      state.data.groups = [];
      resolveActive();
      state.loading = false;
    });
}

function openDetail(item: any) {
  const ok = openBizTodoData({
    formId: item.formId,
    dataId: item.dataId,
    systemCode: item.systemCode,
    systemId: item.systemId,
    systemName: item.systemName,
  });
  if (!ok) createMessage.warning('缺少表单或数据标识，无法打开');
}

function applyFilters() {
  resetPage();
}

function resetFilters() {
  state.query.level = undefined;
  state.query.keyword = '';
  state.levelFilter = 'all';
  resetPage();
}

function onPageChange(p: number, size?: number) {
  state.page = p || 1;
  if (size) state.pageSize = size;
}

watch(activeGroup, (g) => {
  if (!g) return;
  const tabs = g.tabs || [];
  if (tabs.length && !tabs.some((t: any) => t.ruleId === state.activeRuleId)) {
    state.activeRuleId = tabs[0].ruleId;
  }
});

watch([activeRuleId, levelFilter], () => resetPage());

watch(
  () => mergedItems.value.length,
  (len) => {
    const maxPage = Math.max(1, Math.ceil(len / state.pageSize) || 1);
    if (state.page > maxPage) state.page = maxPage;
  },
);

onMounted(() => loadData());
</script>

<template>
  <div class="biz-todo-portal-page" v-loading="loading">
    <div class="biz-todo-portal-page__bg" aria-hidden="true">
      <span class="mesh"></span><span class="orb orb-1"></span><span class="orb orb-2"></span>
    </div>
    <div class="kingcmaioa-content-wrapper portal-layout">
      <div class="kingcmaioa-content-wrapper-left portal-left">
        <div class="left-panel">
          <div class="left-panel__head">
            <div class="left-panel__title">应用筛选</div>
            <a-input v-model:value="appSearch" allow-clear size="small" placeholder="搜索应用" class="left-panel__search" />
          </div>
          <div class="left-panel__list">
            <button
              v-for="g in filteredGroups"
              :key="groupKey(g)"
              type="button"
              class="app-item"
              :class="{ active: groupKey(g) === activeGroupId }"
              @click="selectGroup(g)">
              <span class="app-item__name">{{ g.systemName || '未选择应用' }}</span>
            </button>
            <div v-if="!filteredGroups.length" class="left-panel__empty">暂无应用</div>
          </div>
        </div>
      </div>
      <div class="kingcmaioa-content-wrapper-center">
        <div class="kingcmaioa-content-wrapper-content portal-main">
          <div class="page-hero">
            <div class="page-hero__shine" aria-hidden="true"></div>
            <div class="page-hero__brand">
              <div class="ai-mark" aria-hidden="true"><span class="ai-mark__core"></span><span class="ai-mark__ring"></span></div>
              <div class="page-hero__copy">
                <div class="page-hero__title-row">
                  <h2 class="page-hero__title">待办门户</h2>
                  <span class="page-hero__meta">
                    <strong>{{ activeGroup?.systemName || '未选择应用' }}</strong>
                    <em>共{{ mergedItems.length }}条</em>
                  </span>
                </div>
              </div>
            </div>
            <div class="hero-actions">
              <a-input v-model:value="query.keyword" allow-clear placeholder="搜索事项/标签" class="search-input" @press-enter="applyFilters" />
              <a-select v-model:value="query.level" allow-clear placeholder="紧急度" class="level-select" :options="levelOptions" @change="applyFilters" />
              <a-button type="primary" class="hero-primary" @click="applyFilters">查询</a-button>
              <a-button @click="resetFilters">重置</a-button>
              <a-button :loading="loading" @click="loadData">刷新</a-button>
            </div>
          </div>
          <div class="stat-row">
            <div v-for="s in statItems" :key="s.key" class="stat-chip" :class="s.tone">
              <span class="label">{{ s.label }}</span><span class="value">{{ s.value }}</span>
            </div>
          </div>
          <div class="list-panel">
            <div class="list-panel__toolbar">
              <div class="group-brief">
                <span class="group-name">{{ activeGroup?.systemName || '未选择应用' }}</span>
                <span class="group-meta">高 {{ activeGroup?.high || 0 }} / 中 {{ activeGroup?.mid || 0 }} / 低 {{ activeGroup?.low || 0 }}</span>
              </div>
              <a-radio-group v-if="activeGroup?.tabs?.length" v-model:value="activeRuleId" size="small" button-style="solid">
                <a-radio-button v-for="tab in activeGroup.tabs" :key="tab.ruleId" :value="tab.ruleId">{{ tab.tag }}</a-radio-button>
              </a-radio-group>
              <a-radio-group v-model:value="levelFilter" size="small" button-style="solid" class="level-filter">
                <a-radio-button value="all">全部</a-radio-button>
                <a-radio-button value="high">高危</a-radio-button>
                <a-radio-button value="mid">中</a-radio-button>
                <a-radio-button value="low">低</a-radio-button>
              </a-radio-group>
            </div>
            <div class="biz-todo-table-wrap">
              <table class="biz-todo-table">
                <thead>
                  <tr>
                    <th class="col-index resizable-th" :style="colStyle('index')">
                      序号<i class="col-resize-handle" @mousedown.stop.prevent="(e) => startResize(e, 'index', e.currentTarget.parentElement)"></i>
                    </th>
                    <th class="resizable-th" :style="colStyle('level')">
                      紧急度<i class="col-resize-handle" @mousedown.stop.prevent="(e) => startResize(e, 'level', e.currentTarget.parentElement)"></i>
                    </th>
                    <th class="resizable-th" :style="colStyle('remain')">
                      剩余天数<i class="col-resize-handle" @mousedown.stop.prevent="(e) => startResize(e, 'remain', e.currentTarget.parentElement)"></i>
                    </th>
                    <th class="resizable-th" :style="colStyle('overdue')">
                      逾期<i class="col-resize-handle" @mousedown.stop.prevent="(e) => startResize(e, 'overdue', e.currentTarget.parentElement)"></i>
                    </th>
                    <th
                      v-for="col in columns"
                      :key="col.vModel"
                      class="resizable-th col-field"
                      :style="colStyle(`f_${col.vModel}`)">
                      {{ col.label || col.vModel }}<i class="col-resize-handle" @mousedown.stop.prevent="(e) => startResize(e, `f_${col.vModel}`, e.currentTarget.parentElement)"></i>
                    </th>
                    <th class="col-action">操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="(item, index) in displayItems" :key="`${item.ruleId}-${item.dataId}`" @click="openDetail(item)">
                    <td class="col-index" :style="colStyle('index')">{{ (page - 1) * pageSize + index + 1 }}</td>
                    <td :style="colStyle('level')"><span class="level-tag" :class="item.level">{{ levelLabel(item.level) }}</span></td>
                    <td :style="colStyle('remain')">{{ remainDays(item) }} 天</td>
                    <td :style="colStyle('overdue')">
                      <span v-if="overdueDays(item)" class="overdue-tag">{{ overdueDays(item) }} 天</span>
                      <span v-else class="overdue-none">-</span>
                    </td>
                    <td v-for="col in columns" :key="col.vModel" class="col-field" :style="colStyle(`f_${col.vModel}`)">
                      <BizTodoFieldCell :row="item.row" :column="resolveColumn(item, col)" />
                    </td>
                    <td class="col-action" @click.stop><a class="open-link" @click="openDetail(item)">打开</a></td>
                  </tr>
                </tbody>
              </table>
              <div v-if="!mergedItems.length" class="biz-todo-empty">暂无待办数据</div>
            </div>
            <div class="list-panel__footer"><Pagination v-bind="paginationProps" @change="onPageChange" /></div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.biz-todo-portal-page {
  --panel: hsla(0, 0%, 100%, 0.88);
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;
  position: relative;

  &__bg {
    background: radial-gradient(circle at 12% 8%, rgb(99 102 241 / 8%), transparent 40%),
      radial-gradient(circle at 88% 0, rgb(14 165 233 / 6%), transparent 36%), linear-gradient(180deg, #f8faff, #f3f6fc);
    inset: 0;
    pointer-events: none;
    position: absolute;

    .mesh {
      display: none;
    }

    .orb {
      border-radius: 50%;
      filter: blur(42px);
      opacity: 0.4;
      position: absolute;
    }

    .orb-1 {
      background: #6366f124;
      height: 180px;
      left: 8%;
      top: 6%;
      width: 180px;
    }

    .orb-2 {
      background: #38bdf81f;
      bottom: 8%;
      height: 200px;
      right: 10%;
      width: 200px;
    }
  }
}

.portal-layout {
  background: transparent !important;
  flex: 1;
  height: 100%;
  min-height: 0;
  position: relative;
  z-index: 1;

  .kingcmaioa-content-wrapper-center,
  .kingcmaioa-content-wrapper-content {
    min-height: 0;
  }
}

.portal-left {
  background: transparent !important;
  border-right: none !important;
  min-width: 260px;
  padding: 12px 0 12px 12px;
  width: 260px !important;
}

.left-panel {
  background: #fff;
  border: 1px solid #eef0f5;
  border-radius: 8px;
  box-shadow: 0 1px 4px #0f172a0a;
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;

  &__head {
    border-bottom: 1px solid #f0f0f0;
    display: flex;
    flex-direction: column;
    gap: 10px;
    padding: 14px 12px 12px;
  }

  &__title {
    color: #000000e0;
    font-size: 15px;
    font-weight: 600;
    line-height: 1.2;
  }

  &__search {
    width: 100%;
  }

  &__list {
    display: flex;
    flex: 1;
    flex-direction: column;
    gap: 2px;
    min-height: 0;
    overflow: auto;
    padding: 8px;
  }

  &__empty {
    color: #00000073;
    font-size: 13px;
    padding: 32px 12px;
    text-align: center;
  }
}

.app-item {
  align-items: center;
  background: transparent;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  display: flex;
  padding: 8px 12px;
  text-align: left;
  transition: background 0.15s ease, color 0.15s ease;
  width: 100%;

  &:hover {
    background: #f5f5f5;
  }

  &.active {
    background: #e6f4ff;
    color: var(--primary-color, #1890ff);

    .app-item__name {
      color: var(--primary-color, #1890ff);
      font-weight: 600;
    }
  }

  &__name {
    color: #000000e0;
    font-size: 14px;
    line-height: 22px;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
}

.portal-main {
  display: flex;
  flex-direction: column;
  gap: 8px;
  height: 100%;
  padding: 10px 10px 10px 0;
}

.page-hero {
  align-items: center;
  background: linear-gradient(120deg, #fffffff0, #f8faffeb 55%, #eff6ffe6);
  border: 1px solid rgb(99 102 241 / 14%);
  border-radius: 14px;
  box-shadow: 0 8px 22px #4f46e50f, inset 0 1px #ffffffe6;
  display: flex;
  flex-wrap: wrap;
  gap: 10px 14px;
  justify-content: space-between;
  overflow: hidden;
  padding: 12px 16px;
  position: relative;

  &__shine {
    background: radial-gradient(circle, rgb(99 102 241 / 16%), transparent 70%);
    filter: blur(2px);
    height: 160px;
    pointer-events: none;
    position: absolute;
    right: -8%;
    top: -40%;
    width: 220px;
  }

  &__brand {
    align-items: center;
    display: flex;
    gap: 12px;
    position: relative;
  }

  &__copy {
    display: flex;
    flex-direction: column;
    gap: 4px;
    min-width: 0;
  }

  &__title-row {
    align-items: center;
    display: flex;
    flex-wrap: wrap;
    gap: 8px 10px;
  }

  &__title {
    background: linear-gradient(90deg, #1e1b4b, #4f46e5 48%, #0284c7);
    background-clip: text;
    color: transparent;
    font-size: 18px;
    font-weight: 700;
    line-height: 1.2;
    margin: 0;
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
  }

  &__meta {
    align-items: center;
    background: #ffffffd1;
    border: 1px solid rgb(99 102 241 / 14%);
    border-radius: 999px;
    box-shadow: 0 1px 2px #0f172a0a;
    color: #475569;
    display: inline-flex;
    font-size: 12px;
    gap: 8px;
    max-width: 100%;
    padding: 3px 10px;

    strong {
      color: #312e81;
      font-weight: 600;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }

    em {
      color: #4f46e5;
      flex-shrink: 0;
      font-style: normal;
      font-weight: 600;
    }
  }
}

.ai-mark {
  align-items: center;
  background: linear-gradient(145deg, #6366f1, #4f46e5 52%, #0ea5e9);
  border-radius: 12px;
  box-shadow: 0 8px 18px #4f46e547;
  display: inline-flex;
  flex-shrink: 0;
  height: 40px;
  justify-content: center;
  position: relative;
  width: 40px;

  &__core {
    background: #fff;
    border-radius: 50%;
    box-shadow: 0 0 0 3px #ffffff47;
    height: 10px;
    width: 10px;
  }

  &__ring {
    animation: ai-spin 6s linear infinite;
    border-color: transparent hsla(0, 0%, 100%, 0.45) hsla(0, 0%, 100%, 0.45) transparent;
    border-radius: 50%;
    border-style: solid;
    border-width: 1.5px;
    inset: 7px;
    position: absolute;
  }
}

@keyframes ai-spin {
  to {
    transform: rotate(1turn);
  }
}

.hero-actions {
  align-items: center;
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  position: relative;

  .search-input {
    width: 180px;
  }

  .level-select {
    width: 110px;
  }
}

.hero-primary {
  background: linear-gradient(135deg, #6366f1, #4f46e5 55%, #0284c7) !important;
  border: none !important;
  box-shadow: 0 6px 14px #4f46e538;
}

.stat-row {
  display: grid;
  flex-shrink: 0;
  gap: 6px;
  grid-template-columns: repeat(6, minmax(0, 1fr));
}

.stat-chip {
  align-items: baseline;
  background: linear-gradient(180deg, #fffffff5, #f8faffeb);
  border: 1px solid rgb(99 102 241 / 12%);
  border-radius: 10px;
  box-shadow: 0 2px 8px #4f46e50a;
  display: flex;
  gap: 6px;
  justify-content: space-between;
  padding: 6px 10px;

  .label {
    color: #64748b;
    font-size: 12px;
  }

  .value {
    color: #312e81;
    font-size: 16px;
    font-weight: 700;
    line-height: 1;
  }

  &.high .value {
    color: #dc2626;
  }

  &.mid .value {
    color: #ea580c;
  }

  &.low .value {
    color: #16a34a;
  }

  &.warn .value {
    color: #b91c1c;
  }

  &.today .value {
    color: #0891b2;
  }
}

.list-panel {
  background: var(--panel);
  border: 1px solid rgb(15 23 42 / 8%);
  border-radius: 14px;
  display: flex;
  flex: 1;
  flex-direction: column;
  min-height: 0;
  overflow: hidden;
  padding: 10px 12px 8px;

  &__toolbar {
    align-items: center;
    display: flex;
    flex-shrink: 0;
    flex-wrap: wrap;
    gap: 10px;
    justify-content: space-between;
    margin-bottom: 8px;
  }

  &__footer {
    background: #fff;
    border-top: 1px solid #f0f0f0;
    display: flex;
    flex-shrink: 0;
    justify-content: flex-end;
    margin-top: 8px;
    min-height: 48px;
    padding: 8px 4px 4px;
  }
}

.group-brief {
  display: flex;
  flex-direction: column;
  gap: 2px;
  min-width: 180px;

  .group-name {
    color: #0f172a;
    font-size: 15px;
    font-weight: 600;
  }

  .group-meta {
    color: #64748b;
    font-size: 12px;
  }
}

.level-filter {
  margin-left: auto;
}

.biz-todo-table-wrap {
  flex: 1;
  min-height: 0;
  overflow: auto;
}

.biz-todo-table {
  border-collapse: collapse;
  font-size: 13px;
  min-width: 100%;
  table-layout: fixed;
  width: max-content;

  th,
  td {
    border-bottom: 1px solid #eef2f7;
    padding: 10px 12px;
    text-align: left;
  }

  thead th {
    background: #f8fafc;
    color: #475569;
    font-weight: 600;
    position: sticky;
    top: 0;
    z-index: 1;
  }

  .resizable-th {
    position: sticky;
    top: 0;
    user-select: none;
  }

  .col-resize-handle {
    cursor: col-resize;
    height: 100%;
    position: absolute;
    right: 0;
    top: 0;
    width: 6px;
    z-index: 2;

    &:hover,
    &:active {
      background: #0891b259;
    }
  }

  .col-field {
    min-width: 100px;
    overflow: hidden;
  }

  tbody tr {
    cursor: pointer;
    transition: background 0.15s;

    &:hover {
      background: #06b6d40d;
    }
  }

  .col-index {
    color: #64748b;
    text-align: center;
    width: 56px;
  }

  .col-action {
    text-align: center;
    width: 72px;
  }
}

.level-tag {
  border-radius: 10px;
  display: inline-block;
  font-size: 12px;
  line-height: 20px;
  padding: 0 8px;

  &.high {
    background: #fff1f0;
    color: #cf1322;
  }

  &.mid {
    background: #fff7e6;
    color: #d46b08;
  }

  &.low {
    background: #f6ffed;
    color: #389e0d;
  }
}

.overdue-tag {
  color: #cf1322;
  font-weight: 500;
}

.overdue-none {
  color: #00000040;
}

.open-link {
  color: var(--primary-color, #1677ff);
  cursor: pointer;
}

.biz-todo-empty {
  color: #00000073;
  padding: 48px 24px;
  text-align: center;
}

@media (max-width: 1280px) {
  .stat-row {
    grid-template-columns: repeat(3, minmax(0, 1fr));
  }
}

@media (max-width: 900px) {
  .portal-left {
    min-width: 220px;
    width: 220px !important;
  }

  .stat-row {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}
</style>

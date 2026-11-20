<script lang="ts" setup>
import { computed, onMounted, reactive, toRefs, watch } from 'vue';
import { useRouter } from 'vue-router';

import { useMessage } from '@kingcmaioa/hooks';

import { Pagination } from 'ant-design-vue';

import { getBizTodoConsole } from '#/api/system/bizTodo';
import { getInfo as getVisualDevInfo } from '#/api/onlineDev/visualDev';
import { getFormFieldMap } from '#/components/FormGenerator/src/helper/formFieldSync';
import { $t } from '#/locales';
import { openBizTodoData } from '#/utils/bizTodoOpen';
import { useAccessStore } from '@vben/stores';

import BizTodoFieldCell from '#/views/system/bizTodo/BizTodoFieldCell.vue';
import { useBizTodoColResize } from '#/views/system/bizTodo/useBizTodoColResize';

defineOptions({ name: 'DashboardBizTodoPane' });

const { colStyle, startResize } = useBizTodoColResize('biz-todo-console-col-widths');

const props = withDefaults(
  defineProps<{
    /** 独立菜单页：表格占满内容区 */
    standalone?: boolean;
    /** 底部分页 */
    paginated?: boolean;
    pageSize?: number;
  }>(),
  {
    standalone: false,
    paginated: false,
    pageSize: 20,
  },
);

const { createMessage } = useMessage();
const router = useRouter();

const state = reactive({
  loading: false,
  data: {
    total: 0,
    high: 0,
    mid: 0,
    low: 0,
    tabs: [] as any[],
  },
  activeRuleId: '',
  levelFilter: 'all' as 'all' | 'high' | 'mid' | 'low',
  page: 1,
  pageSize: props.pageSize,
});
const { loading, data, activeRuleId, levelFilter, page, pageSize } = toRefs(state);

const activeTab = computed(() => state.data.tabs.find((t) => t.ruleId === state.activeRuleId) || state.data.tabs[0]);

const filteredItems = computed(() => {
  const items = activeTab.value?.items || [];
  if (state.levelFilter === 'all') return items;
  return items.filter((i) => i.level === state.levelFilter);
});

const displayItems = computed(() => {
  if (!props.paginated) return filteredItems.value;
  const start = (state.page - 1) * state.pageSize;
  return filteredItems.value.slice(start, start + state.pageSize);
});

const paginationProps = computed(() => ({
  current: state.page,
  pageSize: state.pageSize,
  total: filteredItems.value.length,
  size: 'small' as const,
  showSizeChanger: true,
  showQuickJumper: true,
  pageSizeOptions: ['20', '50', '100', '500'],
  showTotal: (total: number) => $t('component.table.total', { total }),
}));

const columns = computed(() => activeTab.value?.columns || []);

function levelLabel(level: string) {
  if (level === 'high') return '高危';
  if (level === 'mid') return '中';
  if (level === 'low') return '低';
  return level;
}

function getRemainDays(item: any) {
  const n = Number(item?.remainDays ?? 0);
  return n > 0 ? n : 0;
}

function getOverdueDays(item: any) {
  const overdue = Number(item?.overdueDays ?? 0);
  if (overdue > 0) return overdue;
  const remain = Number(item?.remainDays ?? 0);
  return remain < 0 ? Math.abs(remain) : 0;
}

function isLikelyUserField(vModel?: string) {
  const p = String(vModel || '');
  if (!p) return false;
  if (/(date|time|day|expire|deadline|年月|日期|时间)/i.test(p)) return false;
  return /(user_id|userid|userselect|create_?user|creator_?user|modify_?user|(^|_)user($|_))/i.test(p);
}

function applyColumnHeuristics(tabs: any[]) {
  (tabs || []).forEach((tab) => {
    (tab.columns || []).forEach((col: any) => {
      if (!col.kingcmaioaKey && isLikelyUserField(col.vModel)) {
        col.kingcmaioaKey = 'userSelect';
      }
    });
  });
}

async function enrichTabColumns(tabs: any[]) {
  applyColumnHeuristics(tabs);
  const needEnrich = (cols: any[]) =>
    (cols || []).some((c) => {
      if (!c?.vModel) return false;
      if (!c.kingcmaioaKey) return true;
      return ['select', 'radio', 'checkbox'].includes(c.kingcmaioaKey) && !c.options?.length;
    });
  const formIds = [
    ...new Set((tabs || []).filter((t) => t.formId && needEnrich(t.columns)).map((t) => t.formId)),
  ] as string[];
  const accessStore = useAccessStore();
  const perms = (accessStore.accessCodes || []) as string[];
  const canReadFormMeta =
    perms.includes('onlineDev.formDesign') ||
    perms.includes('onlineDev.sysForm') ||
    perms.includes('generator.flowForm');
  // 普通用户无表单设计权限：禁止调用 /api/visualdev/Base/{id}，否则会弹「没有访问权限」
  if (!canReadFormMeta || !formIds.length) return;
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
  (tabs || []).forEach((tab) => {
    const fmap = metaMap.get(tab.formId);
    if (!fmap) return;
    (tab.columns || []).forEach((col: any) => {
      const design = fmap.get(col.vModel);
      if (design) {
        col.kingcmaioaKey = col.kingcmaioaKey || design.__config__?.kingcmaioaKey || design.kingcmaioaKey || '';
        if (['select', 'radio', 'checkbox'].includes(col.kingcmaioaKey)) {
          if (design.options?.length) col.options = design.options;
          col.props = col.props || design.props || { label: 'fullName', value: 'id' };
        }
      }
      if (!col.kingcmaioaKey && isLikelyUserField(col.vModel)) {
        col.kingcmaioaKey = 'userSelect';
      }
    });
  });
}

function loadData() {
  state.loading = true;
  getBizTodoConsole()
    .then((res) => {
      const vo = res?.data ?? res ?? {};
      const tabs = Array.isArray(vo.tabs) ? vo.tabs : [];
      // 先渲染，字段元数据后台补齐
      state.data = {
        total: vo.total || 0,
        high: vo.high || 0,
        mid: vo.mid || 0,
        low: vo.low || 0,
        tabs,
      };
      if (!state.activeRuleId || !state.data.tabs.some((t) => t.ruleId === state.activeRuleId)) {
        state.activeRuleId = state.data.tabs[0]?.ruleId || '';
      }
      state.loading = false;
      enrichTabColumns(tabs).then(() => {
        state.data = { ...state.data, tabs: [...tabs] };
      });
    })
    .catch(() => {
      state.data.tabs = [];
      state.loading = false;
    });
}

function goPortal() {
  router.push('/system/bizTodo/portal');
}

function openDetail(item) {
  if (!openBizTodoData(item)) {
    createMessage.warning('缺少表单或数据标识，无法打开');
  }
}

watch(
  () => state.data.tabs,
  (tabs) => {
    if (tabs?.length && !tabs.some((t) => t.ruleId === state.activeRuleId)) {
      state.activeRuleId = tabs[0].ruleId;
    }
  },
);

watch([activeRuleId, levelFilter], () => {
  state.page = 1;
});

watch(filteredItems, (items) => {
  const maxPage = Math.max(1, Math.ceil(items.length / state.pageSize) || 1);
  if (state.page > maxPage) state.page = maxPage;
});

function onPageChange(p: number, size?: number) {
  state.page = p;
  if (size) state.pageSize = size;
}

onMounted(() => loadData());

defineExpose({ reload: () => loadData() });
</script>

<template>
  <div class="biz-todo-pane dashboard-pane" :class="{ 'biz-todo-pane--standalone': standalone }" v-loading="loading">
    <div class="dashboard-header">
      <div class="dashboard-header-title" id="dashboard-header-biz-todo">业务待办</div>
      <div class="header-actions">
        <a class="portal-link" @click="goPortal">进入门户</a>
        <div class="biz-todo-summary">
        <span class="sum-chip">合计 {{ data.total }}</span>
        <span class="sum-chip high">高危 {{ data.high }}</span>
        <span class="sum-chip mid">中 {{ data.mid }}</span>
        <span class="sum-chip low">低 {{ data.low }}</span>
        </div>
      </div>
    </div>

    <div class="biz-todo-toolbar">
      <div class="biz-todo-tabs">
        <button
          v-for="tab in data.tabs"
          :key="tab.ruleId"
          type="button"
          class="tab"
          :class="{ active: tab.ruleId === activeRuleId }"
          @click="activeRuleId = tab.ruleId">
          <span class="tab-name">{{ tab.tag }}</span>
          <span class="count">{{ tab.total }}</span>
          <span class="mini">高{{ tab.high }}/中{{ tab.mid }}/低{{ tab.low }}</span>
        </button>
        <span v-if="!data.tabs.length" class="muted">暂无启用的业务待办规则</span>
      </div>
      <a-radio-group v-model:value="levelFilter" size="small" button-style="solid" class="level-filter">
        <a-radio-button value="all">全部</a-radio-button>
        <a-radio-button value="high">高危</a-radio-button>
        <a-radio-button value="mid">中</a-radio-button>
        <a-radio-button value="low">低</a-radio-button>
      </a-radio-group>
    </div>

    <div class="biz-todo-table-wrap">
      <template v-if="activeTab">
        <table class="biz-todo-table">
          <thead>
            <tr>
              <th class="col-index resizable-th" :style="colStyle('index')">
                序号
                <i class="col-resize-handle" @mousedown.stop.prevent="(e) => startResize(e, 'index', e.currentTarget.parentElement)"></i>
              </th>
              <th class="resizable-th" :style="colStyle('level')">
                紧急度
                <i class="col-resize-handle" @mousedown.stop.prevent="(e) => startResize(e, 'level', e.currentTarget.parentElement)"></i>
              </th>
              <th class="resizable-th" :style="colStyle('remain')">
                剩余天数
                <i class="col-resize-handle" @mousedown.stop.prevent="(e) => startResize(e, 'remain', e.currentTarget.parentElement)"></i>
              </th>
              <th class="resizable-th" :style="colStyle('overdue')">
                逾期
                <i class="col-resize-handle" @mousedown.stop.prevent="(e) => startResize(e, 'overdue', e.currentTarget.parentElement)"></i>
              </th>
              <th
                v-for="col in columns"
                :key="col.vModel"
                class="resizable-th col-field"
                :style="colStyle(`f_${col.vModel}`)">
                {{ col.label || col.vModel }}
                <i
                  class="col-resize-handle"
                  @mousedown.stop.prevent="(e) => startResize(e, `f_${col.vModel}`, e.currentTarget.parentElement)"></i>
              </th>
              <th class="col-action">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="(item, index) in displayItems" :key="`${item.ruleId}-${item.dataId}`" @click="openDetail(item)">
              <td class="col-index" :style="colStyle('index')">{{ (page - 1) * pageSize + index + 1 }}</td>
              <td :style="colStyle('level')">
                <span class="level-tag" :class="item.level">{{ levelLabel(item.level) }}</span>
              </td>
              <td :style="colStyle('remain')">{{ getRemainDays(item) }} 天</td>
              <td :style="colStyle('overdue')">
                <span v-if="getOverdueDays(item)" class="overdue-tag">{{ getOverdueDays(item) }} 天</span>
                <span v-else class="overdue-none">-</span>
              </td>
              <td
                v-for="col in columns"
                :key="col.vModel"
                class="col-field"
                :style="colStyle(`f_${col.vModel}`)">
                <BizTodoFieldCell :row="item.row" :column="col" />
              </td>
              <td class="col-action" @click.stop>
                <a class="open-link" @click="openDetail(item)">打开</a>
              </td>
            </tr>
          </tbody>
        </table>
        <div class="biz-todo-empty" v-if="!filteredItems.length">暂无待办数据</div>
      </template>
      <div class="biz-todo-empty" v-else>暂无待办数据</div>
    </div>

    <div v-if="paginated" class="biz-todo-pagination">
      <Pagination v-bind="paginationProps" @change="onPageChange" />
    </div>
  </div>
</template>

<style scoped lang="scss">
.biz-todo-pane {
  .dashboard-header {
    display: flex;
    flex-wrap: wrap;
    gap: 10px;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 12px;
  }

  .dashboard-header-title {
    font-size: 16px;
    font-weight: 600;
  }

  .header-actions {
    display: flex;
    flex-wrap: wrap;
    gap: 12px;
    align-items: center;
  }

  .portal-link {
    font-size: 13px;
    color: #1890ff;
    cursor: pointer;
  }

  .biz-todo-summary {
    display: flex;
    flex-wrap: wrap;
    gap: 8px;
    align-items: center;
    font-size: 13px;

    .sum-chip {
      padding: 2px 10px;
      color: rgba(0, 0, 0, 0.65);
      background: #f5f5f5;
      border-radius: 12px;

      &.high {
        color: #ff4d4f;
        background: #fff1f0;
      }
      &.mid {
        color: #fa8c16;
        background: #fff7e6;
      }
      &.low {
        color: #52c41a;
        background: #f6ffed;
      }
    }
  }

  .biz-todo-toolbar {
    display: flex;
    flex-wrap: wrap;
    gap: 12px;
    align-items: flex-start;
    justify-content: space-between;
    margin-bottom: 12px;
  }

  .level-filter {
    flex-shrink: 0;
  }

  .biz-todo-tabs {
    display: flex;
    flex: 1;
    flex-wrap: wrap;
    gap: 8px;
    min-width: 0;

    .tab {
      display: inline-flex;
      gap: 6px;
      align-items: center;
      max-width: 100%;
      padding: 6px 12px;
      cursor: pointer;
      background: #f5f5f5;
      border: 1px solid transparent;
      border-radius: 8px;
      transition: all 0.15s ease;

      &.active {
        color: #1890ff;
        background: #e6f7ff;
        border-color: #91d5ff;
      }

      .tab-name {
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }

      .count {
        min-width: 18px;
        padding: 0 6px;
        font-size: 12px;
        color: #fff;
        text-align: center;
        background: #1890ff;
        border-radius: 10px;
      }

      .mini {
        font-size: 12px;
        color: rgba(0, 0, 0, 0.45);
        white-space: nowrap;
      }
    }

    .muted {
      color: rgba(0, 0, 0, 0.45);
    }
  }

  .biz-todo-table-wrap {
    overflow: auto;
    max-height: 360px;
    border: 1px solid #f0f0f0;
    border-radius: 8px;
  }

  .biz-todo-table {
    width: max-content;
    min-width: 100%;
    font-size: 13px;
    table-layout: fixed;
    border-collapse: collapse;

    th,
    td {
      padding: 10px 12px;
      text-align: left;
      border-bottom: 1px solid #f0f0f0;
    }

    th {
      position: sticky;
      top: 0;
      z-index: 1;
      color: rgba(0, 0, 0, 0.65);
      background: #fafafa;
    }

    .resizable-th {
      position: sticky;
      top: 0;
      user-select: none;
    }

    .col-resize-handle {
      position: absolute;
      top: 0;
      right: 0;
      z-index: 2;
      width: 6px;
      height: 100%;
      cursor: col-resize;

      &:hover,
      &:active {
        background: rgb(24 144 255 / 35%);
      }
    }

    .col-field {
      overflow: hidden;
      min-width: 100px;
    }

    .col-index {
      width: 56px;
      color: rgba(0, 0, 0, 0.45);
      text-align: center;
    }

    .col-action {
      width: 72px;
      text-align: center;
    }

    tbody tr {
      cursor: pointer;

      &:hover {
        background: #f5f9ff;
      }
    }
  }

  .open-link {
    color: #1890ff;
    cursor: pointer;
    white-space: nowrap;

    &:hover {
      text-decoration: underline;
    }
  }

  .level-tag {
    display: inline-block;
    padding: 0 8px;
    font-size: 12px;
    line-height: 22px;
    border-radius: 4px;

    &.high {
      color: #ff4d4f;
      background: #fff1f0;
    }
    &.mid {
      color: #fa8c16;
      background: #fff7e6;
    }
    &.low {
      color: #52c41a;
      background: #f6ffed;
    }
  }

  .overdue-tag {
    display: inline-block;
    padding: 0 8px;
    font-size: 12px;
    line-height: 22px;
    color: #cf1322;
    background: #fff1f0;
    border-radius: 4px;
  }

  .overdue-none {
    color: rgba(0, 0, 0, 0.25);
  }

  .biz-todo-empty {
    padding: 32px;
    color: rgba(0, 0, 0, 0.45);
    text-align: center;
  }

  .biz-todo-pagination {
    display: flex;
    flex-shrink: 0;
    justify-content: flex-end;
    min-height: 44px;
    margin-top: 12px;
    padding-top: 10px;
    border-top: 1px solid #f0f0f0;
  }

  &--standalone {
    display: flex;
    flex-direction: column;
    height: 100%;
    min-height: 0;
    padding: 16px;
    background: #fff;
    border-radius: 8px;

    .biz-todo-table-wrap {
      flex: 1;
      max-height: none;
      min-height: 0;
      overflow: auto;
    }

    .biz-todo-pagination {
      display: flex;
    }
  }
}
</style>

<style lang="scss">
body.biz-todo-col-resizing {
  cursor: col-resize !important;
  user-select: none !important;

  * {
    cursor: col-resize !important;
    user-select: none !important;
  }
}
</style>

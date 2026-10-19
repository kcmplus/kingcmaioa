<script lang="ts" setup>
import { computed, nextTick, reactive, ref, watch } from 'vue';

import { NodeUtils } from '@kingcmaioa/bpmn/utils';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { buildBitUUID, cloneDeep } from '@kingcmaioa/utils';

import ConditionModal from './components/ConditionModal.vue';
import HeaderLeft from './components/header/Left.vue';
import HeaderTop from './components/header/Top.vue';
import HeaderContainer from './components/HeaderContainer.vue';
import ExceptionConfig from './ExceptionConfig.vue';

defineOptions({ inheritAttrs: false });

const props = defineProps([
  'formConf',
  'printTplOptions',
  'prevNodeList',
  'beforeNodeOptions',
  'funcOptions',
  'noticeOptions',
  'formFieldsOptions',
  'usedFormItems',
  'getFormFieldList',
  'initFormOperates',
  'updateKingcmaioaData',
  'nodeOptions',
  'flowState',
  'type',
  'updateFormFieldList',
  'updateBpmnProperties',
  'element',
  'bpmn',
  'startOptions',
  'decisionNodeOptions',
  'startParameterList',
  'endParameterList',
  'decisionFieldOptions',
  'globalOptions',
  'commonOptions',
]);

interface State {
  currentData: any;
  activeKey: number;
  height: number;
  btnLoading: boolean;
  formConf: any;
}
interface AxisNode {
  id: string;
  name: string;
  level?: number;
  children?: AxisNode[];
  width?: number;
}
interface Cell {
  fieldType: number;
  fieldValue: string;
}
const { createMessage } = useMessage();

const fixedOptions = [
  { fullName: '自定义', id: 2 },
  { fullName: '全局变量', id: 4 },
  { fullName: '公有变量', id: 5 },
  { fullName: '节点', id: 6 },
];
function getParameterOptions(type) {
  if (type === 4) return props.globalOptions;
  if (type === 5) return props.commonOptions;
  return props.decisionNodeOptions;
}
defineExpose({ initExceptionRule });
const [registerConditionModal, { openModal: openConditionModal }] = useModal();
const [registerCrossTableModal, { openModal: openRatingModal, closeModal }] = useModal();

const cellGrid = computed(() => {
  const config = state.formConf.crossTableFormConfig;
  if (!config) return [];
  const rows = flattenHeaders(config.leftHeaders || []);
  const cols = flattenHeaders(config.topHeaders || []);
  return rows.map((row) =>
    cols.map((col) => {
      const key = `${row.id}_${col.id}`;
      return {
        rowId: row.id,
        colId: col.id,
        cell: config.resultData?.[key] ?? { fieldType: 2, fieldValue: '' },
      };
    }),
  );
});

const state = reactive<State>({
  currentData: {},
  activeKey: 1,
  height: 500,
  btnLoading: false,
  formConf: {},
});
const exceptionRuleRef = ref();
watch(
  () => props.formConf,
  () => {
    return props.updateKingcmaioaData(props.formConf);
  },
  { deep: true, immediate: true },
);
function findLevelById(tree: any[], targetId: string): number | undefined {
  for (const node of tree) {
    if (node.id === targetId) return node.level;

    if (node.children?.length) {
      const result = findLevelById(node.children, targetId);
      if (result !== undefined) return result;
    }
  }
  return undefined;
}
function onConditionModalConfirm(data) {
  if (state.currentData?.TreeType === 'top') {
    const key = findLevelById(state.formConf.crossTableFormConfig.topHeaders, state.currentData.id);
    if (key || key === 0) state.formConf.crossTableFormConfig.topField[key] = data.decisionField;
    state.formConf.crossTableFormConfig.topHeaders = updateNodeById(state.formConf.crossTableFormConfig.topHeaders, state.currentData?.id, { ...data });
  } else if (state.currentData?.TreeType === 'left') {
    const key = findLevelById(state.formConf.crossTableFormConfig.leftHeaders, state.currentData.id);
    if (key || key === 0) state.formConf.crossTableFormConfig.leftField[key] = data.decisionField;
    state.formConf.crossTableFormConfig.leftHeaders = updateNodeById(state.formConf.crossTableFormConfig.leftHeaders, state.currentData?.id, { ...data });
  }
}
// 展平多级表头
function flattenHeaders(headers: AxisNode[]): AxisNode[] {
  return headers.flatMap((h) => (h.children ? flattenHeaders(h.children) : [h]));
}
// 列宽同步
function syncColWidths() {
  nextTick(() => {
    const headerCells: any = document.querySelector<HTMLDivElement>('.side-wrapper');
    const gridTable = document.querySelectorAll<HTMLDivElement>('.cross-grid-table');
    const map = new Map();
    state.formConf.crossTableFormConfig.topHeaders = calcLevelWidth(state.formConf?.crossTableFormConfig?.topHeaders, map);
    const tableHeightLevel = getMaxLevel(state.formConf.crossTableFormConfig.topHeaders) + 1;
    const tableWidthLevel = getMaxLevel(state.formConf.crossTableFormConfig.leftHeaders) + 1;
    const firstGridTable = gridTable[0];
    // firstGridTable 的宽度有左侧表头的层级的宽度决定 高度有顶部的层级高度决定
    if (firstGridTable) {
      firstGridTable.style.gridTemplateRows = `${tableHeightLevel * 50}px auto`;
      firstGridTable.style.gridTemplateColumns = `${tableWidthLevel * 200}px auto`;
      headerCells.style.width = `${200}px auto`;
    }
    state.btnLoading = false;
  });
}
// 计算每个层级的宽度
function calcLevelWidth(nodes, map = new Map()) {
  const MIN_WIDTH = 200;
  const result = nodes.map((node) => {
    let levelWidth = MIN_WIDTH;
    if (node.children && node.children.length > 0) {
      const children = calcLevelWidth(node.children, map);
      levelWidth = children.reduce((sum, c) => sum + c.levelWidth, 0);
      node.children = children;
    }
    const newNode = { ...node, levelWidth };
    map.set(newNode.id, newNode);
    return newNode;
  });
  return result;
}
// 树最大层级
function getMaxLevel(nodes) {
  let max = 0;
  function traverse(list, level = 0) {
    for (const item of list) {
      max = Math.max(max, level);
      if (item.children && item.children.length > 0) {
        traverse(item.children, level + 1);
      }
    }
  }
  traverse(nodes);
  return max;
}
// 添加行
function addRow() {
  state.btnLoading = true;
  state.formConf.crossTableFormConfig.leftHeaders.push({
    id: Math.random().toString(36).slice(2),
    name: '未设置',
    level: 0,
  });
  nextTick(() => {
    syncColWidths();
    initResultData();
  });
}
// 添加列（默认在第一个父列下添加子列）
function addCol() {
  state.btnLoading = true;
  state.formConf.crossTableFormConfig.topHeaders.push({
    id: Math.random().toString(36).slice(2),
    name: '未设置',
    level: 0,
  });
  nextTick(() => {
    syncColWidths();
    initResultData();
  });
}
function syncresultData() {
  const newresultData: Record<string, Cell> = {};
  const rows = flattenHeaders(state.formConf.crossTableFormConfig.leftHeaders);
  const cols = flattenHeaders(state.formConf.crossTableFormConfig.topHeaders);
  for (const row of rows) {
    for (const col of cols) {
      const key = `${row.id}_${col.id}`;
      newresultData[key] = state.formConf.crossTableFormConfig.resultData[key] || { fieldType: 2, fieldValue: '' };
    }
  }
  state.formConf.crossTableFormConfig.resultData = newresultData;
}
function handleClick(e, type, TreeType: 'left' | 'top') {
  if (type === 'add') {
    if (TreeType === 'top') {
      state.formConf.crossTableFormConfig.topHeaders = addChildById(state.formConf.crossTableFormConfig.topHeaders, e.id, {
        id: buildBitUUID(),
        name: '未设置',
      });
    }
    if (TreeType === 'left') {
      state.formConf.crossTableFormConfig.leftHeaders = addChildById(state.formConf.crossTableFormConfig.leftHeaders, e.id, {
        id: buildBitUUID(),
        name: '未设置',
      });
    }
  }
  if (type === 'del') {
    TreeType === 'top' && (state.formConf.crossTableFormConfig.topHeaders = removeNodeById(state.formConf.crossTableFormConfig.topHeaders, e.id));
    TreeType === 'left' && (state.formConf.crossTableFormConfig.leftHeaders = removeNodeById(state.formConf.crossTableFormConfig.leftHeaders, e.id));
  }
  if (type === 'edit') {
    let decisionField = e.decisionField;
    if (TreeType === 'top') {
      const headers = state.formConf.crossTableFormConfig?.topHeaders;
      const topField = state.formConf.crossTableFormConfig?.topField;
      const key = findLevelById(headers, e.id);
      if (key != undefined) decisionField = topField[key];
    }
    if (TreeType === 'left') {
      const headers = state.formConf.crossTableFormConfig?.leftHeaders;
      const leftField = state.formConf.crossTableFormConfig?.leftField;
      const key = findLevelById(headers, e.id);
      if (key != undefined) decisionField = leftField[key];
    }
    state.currentData = {
      id: e.id,
      type,
      TreeType,
      decisionField,
    };
    openConditionModal(true, {
      formFieldsOptions: props.formFieldsOptions,
      currentData: state.currentData,
      conditions: e.conditions,
      fieldValueCommonOptions: props.commonOptions,
      fieldValueNodeOptions: props.decisionNodeOptions,
      matchLogic: e.matchLogic || 'and',
    });
  }
  nextTick(() => {
    syncColWidths();
    syncresultData();
  });
}
function addChildById(list: AxisNode[], parentId: string, newNode: AxisNode) {
  for (const node of list) {
    if (node.id === parentId) {
      const childLevel = node.level == null ? 0 : node.level + 1;
      const newChild = { ...newNode, level: childLevel };
      if (!node.children) node.children = [];
      node.children.push(newChild);
      return list;
    }
    if (node.children) addChildById(node.children, parentId, newNode);
  }
  return list;
}
function removeNodeById(list: AxisNode[], targetId: string): AxisNode[] {
  // 过滤当前层级的节点，去掉目标节点
  const newList = list
    .filter((node) => node.id !== targetId)
    .map((node) => {
      if (node.children && node.children.length > 0) {
        // 递归处理子节点
        const newChildren = removeNodeById(node.children, targetId);
        return { ...node, children: newChildren.length ? newChildren : undefined };
      }
      return node;
    });
  return newList;
}
function updateNodeById(list: AxisNode[], id: string, newData: AxisNode) {
  return list.map((node) => {
    if (node.id === id) {
      return { ...node, ...newData };
    } else if (node.children?.length) {
      return { ...node, children: updateNodeById(node.children, id, newData) };
    }
    return node;
  });
}
function getName(e, type) {
  if (!e) return '未设置';
  let name = '';
  const key = e.level;
  let fieldName = '';
  if (e.conditions?.length > 0) name = NodeUtils.getConditionsContent(e.conditions, e.matchLogic);
  props.decisionFieldOptions.forEach((item) => {
    if (item.children?.length) {
      const field = type === 'left' ? state.formConf.crossTableFormConfig?.leftField[key] : state.formConf.crossTableFormConfig?.topField[key];
      const fieldList = item.children.filter((o) => o.field === field);
      if (fieldList?.length) fieldName = fieldList[0].fullName;
    }
  });
  return name ? fieldName + name : '未设置';
}
function initExceptionRule() {
  nextTick(() => {
    exceptionRuleRef.value?.init({
      decisionErrorRule: props.formConf.decisionErrorRule || [],
    });
    state.formConf = props.formConf;
  });
}
function onConditionConfirm(data) {
  props.formConf.decisionErrorRule = [...data.decisionErrorRule];
}
function setCrossTable() {
  openRatingModal(true);
  state.formConf = cloneDeep(props.formConf);
  initResultData();
  nextTick(syncColWidths);
}
function heightChange(height) {
  nextTick(() => {
    state.height = height;
  });
}
function handleChange(cell) {
  cell.fieldValue = '';
}
function onSubmit() {
  let isError = false;
  if (state.formConf.crossTableFormConfig?.resultData) {
    const cells: any = Object.values(state.formConf.crossTableFormConfig?.resultData);
    for (const cell of cells) {
      if (!cell.fieldValue) {
        isError = true;
      }
    }
  }
  if (isError) {
    createMessage.error(`内容区域存在未填写的单元格，请检查`);
  } else {
    props.formConf.crossTableFormConfig = state.formConf.crossTableFormConfig;
    closeModal();
  }
}
function initResultData() {
  const rows = flattenHeaders(state.formConf.crossTableFormConfig.leftHeaders);
  const cols = flattenHeaders(state.formConf.crossTableFormConfig.topHeaders);
  const newResultData: Record<string, Cell> = {};
  rows.forEach((row) => {
    cols.forEach((col) => {
      const key = `${row.id}_${col.id}`;
      const old = state.formConf.crossTableFormConfig.resultData?.[key];
      newResultData[key] = reactive({
        fieldType: old?.fieldType ?? 2,
        fieldValue: old?.fieldValue ?? '',
      });
    });
  });
  // 把整个新对象设置为响应式
  state.formConf.crossTableFormConfig.resultData = newResultData;
}
</script>
<template>
  <HeaderContainer :form-conf="formConf" @on-node-name-change="updateBpmnProperties('nodeName', $event)" data="" />
  <a-tabs v-model:active-key="state.activeKey" size="small" class="pane-tabs">
    <a-tab-pane :key="1" tab="基础设置" />
    <a-tab-pane :key="2" tab="异常设置" />
  </a-tabs>
  <a-form :colon="false" :model="formConf" class="crossTable-body" layout="vertical">
    <a-form-item v-show="state.activeKey === 1">
      <a-button class="w-[200px]" @click="() => setCrossTable()">交叉决策表设置</a-button>
    </a-form-item>
    <ExceptionConfig
      v-show="state.activeKey === 2"
      :start-field-options="startOptions"
      :decision-node-options="decisionNodeOptions"
      :field-options="decisionFieldOptions"
      :global-options="globalOptions"
      :common-options="commonOptions"
      ref="exceptionRuleRef"
      compact
      @confirm="onConditionConfirm" />
    <BasicModal :can-fullscreen="true" @ok="onSubmit" @register="registerCrossTableModal" @height-change="heightChange" title="交叉决策表配置" :width="1200">
      <div v-show="state.activeKey === 1" class="cross-grid-scroll" :style="{ height: state.height ? `${state.height}px` : '500px' }">
        <a-form :model="state.formConf" class="cross-grid-table">
          <div class="corner">
            <div class="actions">
              <a-button @click="addRow" type="line" :loading="state.btnLoading">+ 行</a-button>
              <a-button @click="addCol" type="line" :loading="state.btnLoading">+ 列</a-button>
            </div>
          </div>
          <!-- 顶部表头 -->
          <div class="header-wrapper">
            <div class="header-row">
              <HeaderTop
                :fields="state.formConf.crossTableFormConfig?.topField"
                :global-field-options="decisionFieldOptions"
                :get-name="(e) => getName(e, 'top')"
                :on-click="(e, type) => handleClick(e, type, 'top')"
                v-for="col in state.formConf.crossTableFormConfig.topHeaders"
                :key="col"
                :is-del="state.formConf.crossTableFormConfig.topHeaders?.length <= 1"
                :col="col" />
            </div>
          </div>
          <!-- 左侧表头 -->
          <div class="side-wrapper">
            <div class="side-row">
              <HeaderLeft
                :is-del="state.formConf.crossTableFormConfig.leftHeaders?.length <= 1"
                :fields="state.formConf.crossTableFormConfig?.leftField"
                :global-field-options="decisionFieldOptions"
                :get-name="(e) => getName(e, 'left')"
                :on-click="(e, type) => handleClick(e, type, 'left')"
                v-for="row in state.formConf.crossTableFormConfig.leftHeaders"
                :key="row.id"
                :row="row" />
            </div>
          </div>
          <!-- 内容区域 -->
          <div class="content-wrapper" v-if="state.formConf.crossTableFormConfig && cellGrid.length">
            <div v-for="(rowCells, rowIndex) in cellGrid" :key="rowIndex" class="row">
              <div class="cell" v-for="(item, colIndex) in rowCells" :key="colIndex">
                <div class="headers-left-select">
                  <kingcmaioa-select @change="() => handleChange(item.cell)" style="width: 100%" v-model:value="item.cell.fieldType" :options="fixedOptions" />
                </div>
                <KingcmaioaInput v-if="item.cell.fieldType === 2" v-model:value="item.cell.fieldValue" placeholder="结果" class="headers-input" />
                <div class="headers-select" v-else>
                  <kingcmaioa-select
                    style="width: 100%"
                    v-model:value="item.cell.fieldValue"
                    :options="getParameterOptions(item.cell.fieldType)"
                    show-search
                    allow-clear />
                </div>
              </div>
            </div>
          </div>
        </a-form>
      </div>
    </BasicModal>
  </a-form>
  <ConditionModal
    :show-global-field-type="true"
    :field-value-type-options="fixedOptions"
    :global-field-options="decisionFieldOptions"
    @register="registerConditionModal"
    @confirm="onConditionModalConfirm" />
</template>

<style scoped lang="scss">
.crossTable-body {
  display: flex;
  flex-flow: column;
  width: 100%;
  height: calc(100% - 50px);
  padding: 8px;
}

.cross-grid-scroll {
  width: 100%;
  min-height: 0;
  padding-bottom: 24px;
  overflow: auto;
}

.cross-grid-table {
  display: grid;
  grid-template-rows: 50px auto;
  grid-template-columns: 200px auto;
  min-width: max-content;
  font-size: 13px;
  background: var(--component-color);

  .corner {
    z-index: 3;
    box-sizing: border-box;
    display: grid;
    grid-row: 1;
    grid-column: 1;
    align-items: center;
    justify-content: center;
    height: 100%;
    background: var(--component-color);
    border: 1px solid var(--border-color-base1);

    .actions button {
      margin-right: 6px;
      font-size: 12px;
      color: var(--primary-color);
      cursor: pointer;
      background: none;
      border: none;
    }
  }

  .header-wrapper {
    display: flex;
    grid-row: 1;
    grid-column: 2;

    .header-row {
      display: flex;
      height: 100%;
      border-top: 1px solid var(--border-color-base1);
    }
  }

  .side-wrapper {
    grid-row: 2;
    grid-column: 1;
    border-left: 1px solid var(--border-color-base1);
  }

  .content-wrapper {
    grid-row: 2;
    grid-column: 2;
    background: var(--component-color);

    .row {
      display: flex;
    }

    .cell {
      box-sizing: border-box;
      display: flex;
      gap: 4px;
      align-items: center;
      justify-content: center;
      min-width: 200px;
      height: 50px;
      border-right: 1px solid var(--border-color-base1);
      border-bottom: 1px solid var(--border-color-base1);
    }

    .select {
      width: 70px;
      font-size: 12px;
    }

    .headers-input {
      width: 110px;
      height: 32px;
      font-size: 12px;
    }

    .headers-left-select {
      width: 80px;
      font-size: 12px;
    }

    .headers-select {
      width: 110px;
      font-size: 12px;
    }
  }
}
</style>

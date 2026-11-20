<script lang="ts" setup>
import { nextTick, onMounted, reactive, toRefs, watch } from 'vue';

import { NodeUtils } from '@kingcmaioa/bpmn/utils';
import { useModal } from '@kingcmaioa/ui/modal';
import { buildBitUUID } from '@kingcmaioa/utils';

import ConditionModal from './components/ConditionModal.vue';
import HeaderLeft from './components/header/Left.vue';
import HeaderContainer from './components/HeaderContainer.vue';

interface State {
  resultData: any;
}
interface AxisNode {
  id: string;
  name: string;
  level?: number;
  children?: AxisNode[];
  width?: number;
}
interface Cell {
  type: string;
  value: string;
}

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
  'updateKingcmaioaData',
  'nodeOptions',
  'flowState',
  'type',
  'updateFormFieldList',
  'updateBpmnProperties',
  'element',
  'bpmn',
]);
const [registerConditionModal, { openModal: openConditionModal }] = useModal();
const state = reactive<State>({
  resultData: {} as Record<string, Cell>,
});
const { resultData } = toRefs(state);

watch(
  () => state.resultData,
  () => (props.formConf.complexRatingFormConfig.resultData = state.resultData),
  { deep: true },
);

watch(
  () => props.formConf,
  () => props.updateKingcmaioaData(props.formConf),
  { deep: true, immediate: true },
);

function updateRuleList(data) {
  props.formConf.complexRatingFormConfig.currentData?.TreeType === 'left' &&
    (props.formConf.complexRatingFormConfig.leftHeaders = updateNodeById(
      props.formConf.complexRatingFormConfig.leftHeaders,
      props.formConf.complexRatingFormConfig.currentData?.id,
      { ...data },
    ));
}
function getCell(rowId: string) {
  const key = `${rowId}`;
  if (!resultData?.value[key]) resultData.value[key] = reactive({ type: '0', value: '' });
  return resultData.value[key];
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
    const tableWidthLevel = getMaxLevel(props.formConf.complexRatingFormConfig.leftHeaders) + 1;
    const firstGridTable = gridTable[0];
    if (firstGridTable) {
      firstGridTable.style.gridTemplateRows = `50px auto`;
      firstGridTable.style.gridTemplateColumns = `${tableWidthLevel * 200}px auto`;
      headerCells.style.width = `${200}px auto`;
    }
  });
}
// 树层级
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
function syncresultData() {
  const newresultData: Record<string, Cell> = {};
  const rows = flattenHeaders(props.formConf.complexRatingFormConfig.leftHeaders);
  for (const row of rows) {
    const key = `${row.id}`;
    newresultData[key] = props.formConf.complexRatingFormConfig.resultData[key] || { type: '0', value: '' };
  }
  props.formConf.complexRatingFormConfig.resultData = newresultData;
}
function handleClick(e, type, TreeType: 'left') {
  if (type === 'add') {
    TreeType === 'left' &&
      (props.formConf.complexRatingFormConfig.leftHeaders = addChildById(props.formConf.complexRatingFormConfig.leftHeaders, e.id, {
        id: buildBitUUID(),
        name: '未设置',
      }));
  }
  if (type === 'del') {
    TreeType === 'left' && (props.formConf.complexRatingFormConfig.leftHeaders = removeNodeById(props.formConf.complexRatingFormConfig.leftHeaders, e.id));
  }
  if (type === 'edit') {
    props.formConf.complexRatingFormConfig.currentData = {
      id: e.id,
      type,
      TreeType,
    };
    openConditionModal(true, { usedFormItems: props.usedFormItems, formFieldsOptions: props.formFieldsOptions, ...props.formConf.printConfig });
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
      // 找到目标节点，浅合并属性
      return { ...node, ...newData };
    } else if (node.children?.length) {
      // 递归处理子节点
      return { ...node, children: updateNodeById(node.children, id, newData) };
    }
    return node;
  });
}
function getName(e) {
  if (!e) return '未设置';
  let name = e.name;
  if (e.conditions?.length > 0) {
    name = NodeUtils.getConditionsContent(e.conditions, e.matchLogic);
  }
  return name;
}
function addRow() {
  props.formConf.complexRatingFormConfig.leftHeaders.push({
    id: Math.random().toString(36).slice(2),
    name: '未设置',
    level: 0,
  });
  nextTick(syncColWidths);
}

onMounted(() => {
  const kingcmaioaData: any = props.bpmn?.get('kingcmaioaData');
  const resultData = kingcmaioaData.getValue(props.formConf.nodeId)?.complexRatingFormConfig?.resultData;
  resultData && (state.resultData = resultData);
  nextTick(syncColWidths);
});

defineExpose({});
</script>
<template>
  <HeaderContainer :form-conf="formConf" @on-node-name-change="updateBpmnProperties('nodeName', $event)" data="" />
  <a-form :model="formConf" class="rating-body">
    <Variable class="left-variable" />
    <div class="right-table">
      <div class="actions">
        <button @click="addRow">+ 新增评分纬度</button>
      </div>
      <div class="cross-grid-scroll">
        <div class="cross-grid-table">
          <div class="header-wrapper">
            <div class="header-row headerBorder" :key="item" v-for="item in getMaxLevel(formConf.complexRatingFormConfig.leftHeaders) + 1">
              <div>{{ item }}级评分条件</div>
            </div>
          </div>
          <div class="header-right headerBorder">
            <div class="header-row">值</div>
          </div>
          <!-- 左侧表头 -->
          <div class="side-wrapper">
            <div class="side-row">
              <HeaderLeft
                :get-name="getName"
                :has-header="true"
                :on-click="(e, type) => handleClick(e, type, 'left')"
                v-for="row in formConf.complexRatingFormConfig.leftHeaders"
                :key="row.id"
                :row="row" />
            </div>
          </div>
          <!-- 内容区域 -->
          <div class="content-wrapper">
            <div v-for="row in flattenHeaders(formConf.complexRatingFormConfig.leftHeaders)" :key="row.id" class="row">
              <div class="cell">
                则值为
                <KingcmaioaInput :border="false" v-model:value="getCell(row.id).value" placeholder="结果" class="headers-input" />
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </a-form>
  <ConditionModal @register="registerConditionModal" @confirm="updateRuleList" />
</template>

<style scoped lang="scss">
.cross-grid-scroll {
  width: 100%;
  height: 100%;
  padding: 0 12px;
  overflow: auto;
}

.rating-body {
  display: flex;
  height: 100%;

  .divider {
    height: 100%;
    margin: 0;
  }

  .right-table {
    width: 100%;
    height: calc(100% - 15px);
    overflow: clip auto;

    ::-webkit-scrollbar {
      width: 4px;
      height: 4px;
    }
  }

  .actions {
    padding: 8px;

    button {
      margin-right: 6px;
      font-size: 12px;
      color: #1677ff;
      cursor: pointer;
      background: none;
      border: none;
    }
  }

  .cross-grid-table {
    display: grid;
    min-width: max-content;
    min-height: max-content;
    overflow: hidden;
    font-size: 13px;
    background: #fff;
    border-left: 1px solid #eef;

    .headerBorder {
      border-right: 1px solid #eee;
      border-bottom: 1px solid #eee;
    }

    .header-wrapper {
      display: flex;
      grid-row: 1;
      grid-column: 1;
      min-height: 50px;
      overflow: hidden;
      background: #f5f6f7;
      border-top: 1px solid #eef;
    }

    .header-right {
      width: 200px;
      background: #f5f6f7;
      border-top: 1px solid #eef;
    }

    .header-row {
      display: flex;
      align-items: center;
      justify-content: flex-start;
      width: 100%;
      height: 100%;
      padding-left: 8px;
      font-size: 14px;
      font-weight: bold;
    }

    .side-wrapper {
      grid-row: 2;
      grid-column: 1;
      overflow: hidden;
    }

    .content-wrapper {
      grid-row: 2;
      grid-column: 2;
      background: #fff;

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
        border-right: 1px solid #eee;
        border-bottom: 1px solid #eee;
      }

      .select {
        width: 70px;
        font-size: 12px;
      }

      .headers-input {
        width: 110px;
        font-size: 12px;
      }
    }
  }
}
</style>

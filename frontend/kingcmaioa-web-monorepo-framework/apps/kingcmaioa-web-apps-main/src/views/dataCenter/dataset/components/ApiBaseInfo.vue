<script lang="ts" setup>
import type { BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, reactive, ref, toRefs } from 'vue';

import { BasicLeftTree, MonacoEditor } from '@kingcmaioa/ui';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { DownOutlined } from '@ant-design/icons-vue';

import { bodyTypeOptions, dataTypeOptions, jsonBodyExample, methodOptions, tabList } from '../helper';

interface State {
  activeKey: number;
  list: any[];
}

const props = defineProps({
  apiData: {
    type: Object,
    default: () => {},
  },
  fieldTreeData: { type: Array, default: () => [] },
  parameterJson: { type: Array, default: () => [] },
  showVariateOut: { type: Boolean, default: false },
  showDataEcho: { type: Boolean, default: false },
  showPageParameter: { type: Boolean, default: false },
});
const state = reactive<State>({
  activeKey: 0,
  list: [],
});
const { activeKey } = toRefs(state);
const sqlEditorRef = ref(null);
const columns: BasicColumn[] = [
  { title: '参数名', dataIndex: 'field', slots: { default: 'field' } },
  { title: '类型', dataIndex: 'dataType', slots: { default: 'dataType' } },
  { title: '来源', dataIndex: 'source', slots: { default: 'source' } },
  { title: '参数值', dataIndex: 'defaultValue', slots: { default: 'defaultValue' } },
  { title: '操作', dataIndex: 'action', width: 50, slots: { default: 'action' } },
];
const [registerTable] = useVxeTable({
  columns,
  showIndexColumn: false,
  immediate: false,
  pagination: false,
  showTableSetting: false,
});
const editorOptions: any = {
  readOnly: true,
  lineNumbers: 'off',
  minimap: { enabled: false },
};
const dataEchoChildren = [
  { fullName: 'showKey', id: 'showKey', parameter: 1, type: 1 },
  { fullName: 'showValue', id: 'showValue', parameter: 1, type: 1 },
];
const echoParameters = [{ field: 'showKey' }, { field: 'showValue' }, { field: 'showAll' }];
const pageParameters = [{ field: 'keyword' }];

const getAddTitle = computed(() => {
  const name = tabList[state.activeKey]?.title || '';
  return `添加${name}参数`;
});
const getParameterJson = computed(() => props.parameterJson.filter((o: any) => o.field));
const getList = computed(() => getListData(state.activeKey));
const getTreeData = computed(() => {
  const parameterJson: any[] = props.parameterJson.map((o: any) => ({ ...o, fullName: o.field, parameter: 1, type: 1 }));
  let tree: any[] = [
    { id: 1, fullName: '服务入参', hasChildren: true, children: parameterJson },
    ...(props.showVariateOut ? [] : [{ id: 2, fullName: '服务出参', hasChildren: true, children: props.fieldTreeData }]),
    ...(props.showDataEcho ? [{ id: 5, fullName: '回显参数', hasChildren: true, children: dataEchoChildren }] : []),
    ...(props.showPageParameter
      ? [{ id: 3, fullName: '分页参数', hasChildren: true, children: [{ fullName: 'keyword', id: 'keyword', parameter: 1, type: 1 }] }]
      : []),
  ];
  tree = tree.filter((o) => o.children && o.children.length);
  return tree;
});
const getSourceOptions = computed(() => {
  const list = [
    { fullName: '自定义', id: 3 },
    { fullName: '服务入参', id: 1 },
  ];
  const variateOut = { fullName: '服务出参', id: 2 };
  const dataEcho = { fullName: '回显参数', id: 5 };
  const page = { fullName: '分页参数', id: 4 };
  return [...list, ...(props.showVariateOut ? [] : [variateOut]), ...(props.showDataEcho ? [dataEcho] : []), ...(props.showPageParameter ? [page] : [])];
});

function addHandle() {
  state.list.push({ field: '', defaultValue: '', dataType: 'varchar', source: 1 });
}
function onTableChange(item, index, key?) {
  if (key === 'source') item.defaultValue = '';
  state.list[index] = item;
}
function remove(index) {
  state.list.splice(index, 1);
}
function onBodyTypeChange(val) {
  props.apiData.body = val == 1 || val == 2 ? [] : '';
}
function getListData(activeKey) {
  if (activeKey === 0) state.list = props.apiData.header || [];
  if (activeKey === 1) state.list = props.apiData.query || [];
  if (activeKey === 2) state.list = props.apiData.body || [];
  return state.list;
}
function getShowTableBox() {
  if (state.activeKey === 0 || state.activeKey === 1) return true;
  if (state.activeKey === 2 && (props.apiData.bodyType === 1 || props.apiData.bodyType === 2)) return true;
  return false;
}
function handleSelect(_id, node) {
  if (node.hasChildren || node.type !== 1) return;
  const val = node.field || node.fullName;
  const insertVal = node.parameter == 1 ? `\${${val}}` : `{@${val}}`;
  (sqlEditorRef.value as any)?.insert(insertVal);
}
</script>
<template>
  <div class="kingcmaioa-api-base-info-contain">
    <a-input v-model:value="apiData.url" placeholder="请输入接口路径">
      <template #addonBefore>
        <kingcmaioa-select class="!w-[80px]" v-model:value="apiData.method" :options="methodOptions" />
      </template>
    </a-input>
    <div class="tabs-contain">
      <a-tabs v-model:active-key="activeKey">
        <a-tab-pane v-for="item in tabList" :key="item.key" :tab="item.title" />
      </a-tabs>
      <div class="table-header">
        <a-button type="link" pre-icon="icon-ym icon-ym-btn-add" @click="addHandle()" v-if="activeKey != 2 || ![3, 4].includes(apiData.bodyType)">
          {{ getAddTitle }}
        </a-button>
        <kingcmaioa-radio v-if="activeKey === 2" class="ml-[auto] pr-[10px]" v-model:value="apiData.bodyType" :options="bodyTypeOptions" @change="onBodyTypeChange" />
      </div>
      <div class="api-body">
        <BasicVxeTable @register="registerTable" :data-source="getList" v-if="getShowTableBox()">
          <template #field="{ record, index }">
            <a-input v-model:value="record.field" placeholder="请输入" allow-clear @change="onTableChange(record, index)" />
          </template>
          <template #dataType="{ record, index }">
            <kingcmaioa-select v-model:value="record.dataType" :options="dataTypeOptions" placeholder="请选择" @change="onTableChange(record, index)" />
          </template>
          <template #source="{ record, index }">
            <kingcmaioa-select v-model:value="record.source" :options="getSourceOptions" @change="onTableChange(record, index, 'source')" />
          </template>
          <template #defaultValue="{ record, index }">
            <kingcmaioa-select
              v-if="record.source === 1 || record.source == 4 || record.source == 5"
              v-model:value="record.defaultValue"
              :options="record.source == 5 ? echoParameters : record.source == 4 ? pageParameters : getParameterJson"
              :field-names="{ label: 'field', value: 'field' }"
              allow-clear
              @change="onTableChange(record, index)" />
            <kingcmaioa-tree-select
              v-else-if="record.source === 2"
              v-model:value="record.defaultValue"
              :options="fieldTreeData"
              placeholder="请选择"
              last-level
              allow-clear
              last-level-key="type"
              :last-level-value="1"
              :field-names="{ label: 'name' }"
              @change="onTableChange(record, index)" />
            <a-input
              v-else-if="record.source === 3"
              v-model:value="record.defaultValue"
              placeholder="请输入"
              allow-clear
              @change="onTableChange(record, index)" />
          </template>
          <template #action="{ index }">
            <a-button class="action-btn" type="link" color="error" @click="remove(index)" size="small">删除</a-button>
          </template>
        </BasicVxeTable>
        <div v-if="activeKey === 2 && apiData.bodyType === 0" class="ml-[50px] pt-[20px]">该请求没有Body主体</div>
        <div v-if="activeKey === 2 && (apiData.bodyType === 3 || apiData.bodyType === 4)" class="body-contain">
          <div class="title-box">
            <span>{{ apiData.bodyType === 3 ? 'JSON' : 'XML' }} Body</span>
            <a-popover placement="bottom">
              <template #content>
                <BasicLeftTree class="tree-box !h-[400px] w-[200px] overflow-auto" default-expand-all :tree-data="getTreeData" @select="handleSelect" />
              </template>
              <span class="cursor-pointer">插入参数<DownOutlined /></span>
            </a-popover>
          </div>
          <MonacoEditor
            v-if="apiData.bodyType === 3 || apiData.bodyType === 4"
            class="api-monaco-editor"
            ref="sqlEditorRef"
            language="sql"
            v-model="apiData.body" />
          <div v-if="activeKey === 2 && apiData.bodyType === 3" class="json-example-bottom">
            <a-popover placement="topLeft" overlay-class-name="json-example-bottom">
              <template #title>
                <div class="json-example-bottom-title">参数说明与使用示例</div>
              </template>
              <template #content>
                <div class="json-example-bottom-content">
                  <MonacoEditor :options="editorOptions" v-model="jsonBodyExample" />
                </div>
              </template>
              <div class="json-example-bar">json格式请求体参数说明与使用示例</div>
            </a-popover>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
<style lang="scss" scoped>
.kingcmaioa-api-base-info-contain {
  .tabs-contain {
    margin-top: 10px;
    overflow: hidden;
    border: 1px solid var(--border-color-base);
    border-radius: 5px;

    .table-header {
      display: flex;
      align-items: center;
      justify-content: space-between;
      width: 100%;
      height: 42px;
    }

    :deep(.ant-tabs-nav) {
      padding-left: 10px;
      margin: 0;
    }

    .api-body {
      height: 268px !important;

      .body-contain {
        display: flex;
        flex: 1;
        flex-direction: column;
        height: 100% !important;
        overflow: hidden;
        border: 1px solid var(--border-color-base);
        border-radius: 4px;
      }

      .title-box {
        display: flex;
        flex-shrink: 0;
        justify-content: space-between;
        height: 36px;
        padding: 0 10px;
        font-size: 14px;
        line-height: 36px;
        color: var(--text-color-label);
        border-bottom: 1px solid var(--border-color-base);
      }

      .api-monaco-editor {
        flex: 1;
        overflow: auto;
      }
    }
  }

  .json-example-bottom {
    display: flex;
    flex-shrink: 0;
    flex-direction: column;
    height: 38px;

    .json-example-bar {
      padding: 8px 16px;
      margin: 0;
      color: var(--primary-color);
      cursor: pointer;
      background-color: hsl(var(--primary-100));
      border-left: 5px solid var(--primary-color);
      border-radius: 4px;
    }
  }
}
</style>
<style lang="scss">
.json-example-bottom-title {
  padding: 6px 0 !important;
  font-size: 16px !important;
}

.json-example-bottom-content {
  width: 450px !important;
  height: 450px !important;
  padding: 8px !important;
  overflow: auto !important;
}
</style>

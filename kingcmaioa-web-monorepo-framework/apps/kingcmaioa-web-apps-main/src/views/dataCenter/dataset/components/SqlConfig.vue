<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';

import { computed, onMounted, reactive, ref, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicTree } from '@kingcmaioa/ui';
import { useDrawer } from '@kingcmaioa/ui/drawer';

import { CopyOutlined, DeleteOutlined, PlusOutlined } from '@ant-design/icons-vue';
import { useClipboard } from '@vueuse/core';

import { getDataModelList } from '#/api/systemData/dataModel';
import { getPreviewSql } from '#/api/systemData/dataset';
import { getDataSourceSelector } from '#/api/systemData/dataSource';
import TableConfigDrawer from '#/components/CommonModal/src/DataSetModal/TableConfigDrawer.vue';
import { $t } from '#/locales';
import { globalSysField } from '#/utils/constants/organize';

import InputParameter from './InputParameter.vue';

interface State {
  dbOptions: any[];
  treeData: any[];
  pagination: any;
  finish: boolean;
  treeLoading: boolean;
  selectedKeys: any[];
  previewActiveKey: number;
  previewLoading: boolean;
  previewSqlText: string;
  currentNode: string;
}

const props = defineProps({
  sqlData: { type: Object, default: () => {} },
  dataForm: { type: Object, default: () => {} },
  parameterJson: { type: Array, default: () => [] },
  showHasPage: { type: Boolean, default: false },
});
const emit = defineEmits(['hasPageChange', 'addParameter', 'openDataEcho']);

const state = reactive<State>({
  dbOptions: [],
  treeData: [],
  pagination: {
    currentPage: 1,
    pageSize: 30,
  },
  finish: false,
  treeLoading: false,
  selectedKeys: [],
  previewActiveKey: 1,
  previewLoading: false,
  previewSqlText: '',
  currentNode: '',
});
const { dbOptions, selectedKeys, previewActiveKey, previewLoading, previewSqlText } = toRefs(state);
const tableConfigTreeRef = ref<Nullable<TreeActionType>>(null);
const { createMessage, createConfirm } = useMessage();
const fieldNames = { key: 'table' };
const { copy } = useClipboard({ legacy: true });
const [registerTableConfigDrawer, { openDrawer: openTableConfigDrawer }] = useDrawer();

const getTableConfigBind = computed(() => ({
  linkId: props.sqlData.dbLinkId,
  sysVariableList: [...globalSysField, ...(props.dataForm.hasPage ? [{ id: '@keyword', fullName: '关键词搜索' }] : [])],
  getTableConfigTree,
}));
const getSqlInputParameterBindValues = computed(() => ({
  list: props.parameterJson,
  showHeader: false,
}));

function init() {
  resetData();
  getDataSourceSelector().then((res) => {
    let list = res.data.list || [];
    list = list.filter((o) => o.children && o.children.length);
    if (list[0] && list[0].children && list[0].children.length) list[0] = list[0].children[0];
    delete list[0].children;
    state.dbOptions = list;
    getTableList();
  });
}
function resetData() {
  state.previewActiveKey = 1;
}
function getTableConfigTree() {
  const tree = unref(tableConfigTreeRef);
  if (!tree) {
    throw new Error('tree is null!');
  }
  return tree;
}
function onDbLinkChange() {
  state.treeData = [];
  state.pagination.currentPage = 1;
  state.finish = false;
  getTableList(true);
}
function getTableList(isClean = false) {
  state.treeLoading = true;
  const query = {
    linkId: props.sqlData.dbLinkId,
    pageSize: state.pagination.pageSize,
    currentPage: state.pagination.currentPage,
  };
  getDataModelList(query)
    .then((res) => {
      state.treeLoading = false;
      if (res.data.list.length < state.pagination.pageSize) state.finish = true;
      state.treeData = [...state.treeData, ...res.data.list];
      state.treeData = state.treeData.map((o) => ({
        ...o,
        fullName: o.tableName ? `${o.table}(${o.tableName})` : o.table,
        isLeaf: false,
        id: o.table,
        icon: o.type == 1 ? 'icon-ym icon-ym-view' : 'icon-ym icon-ym-generator-tableGrid',
      }));
      if (isClean) {
        props.sqlData.configSql = [];
        handleClearPreviewData();
      }
    })
    .catch(() => {
      state.treeLoading = false;
      state.treeData = [];
    });
}
// 新增数据库表
function handleAdd(table = '') {
  state.currentNode = table;
  if (state.currentNode) {
    const node: any = getTableConfigTree().getSelectedNode(state.currentNode);
    if (node?.children?.length >= 2) {
      createMessage.warning('最多只能添加两个子表');
      return;
    }
  }
  openTableConfigDrawer(true, { parentTable: table });
}
// 修改数据库表
function handleEdit(table) {
  state.currentNode = table;
  const node: any = getTableConfigTree().getSelectedNode(state.currentNode);
  openTableConfigDrawer(true, { parentTable: node.parentTable, data: node });
}
// 删除数据库表
function handleDelete(table) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: `确定删除数据库表?`,
    onOk: () => {
      getTableConfigTree().deleteNodeByKey(table);
      handleClearPreviewData();
    },
  });
}
// 清空预览数据
function handleClearPreviewData() {
  state.previewLoading = false;
  state.previewSqlText = '';
  state.selectedKeys = [];
}
function getAddBtnShow(parentTable) {
  if (!parentTable) return true;
  return props.sqlData.configSql.some((o) => o.table === parentTable);
}
function getIconClassName(item) {
  if (!item.parentTable) return 'icon-ym icon-ym-generator-tableGrid';
  if (item.relationConfig.type === 1) return 'icon-ym icon-ym-left-join';
  if (item.relationConfig.type === 2) return 'icon-ym icon-ym-right-join';
  if (item.relationConfig.type === 3) return 'icon-ym icon-ym-inner-join';
  if (item.relationConfig.type === 4) return 'icon-ym icon-ym-full-join';
  return 'icon-ym icon-ym-generator-tableGrid';
}
function getIconTitle(item) {
  if (!item.parentTable) return '';
  if (item.relationConfig.type === 1) return '左连接';
  if (item.relationConfig.type === 2) return '右连接';
  if (item.relationConfig.type === 3) return '内连接';
  if (item.relationConfig.type === 4) return '全连接';
  return '';
}
function onTreeNodeConfirm(data, isEdit, isDelChild) {
  if (!isEdit) {
    if (!state.currentNode) return props.sqlData.configSql.push(data);
    const node = getTableConfigTree().getSelectedNode(state.currentNode);
    node?.children?.push(data);
    handleClearPreviewData();
    return;
  }
  if (isDelChild) data.children = [];
  getTableConfigTree().updateNodeByKey(state.currentNode, data);
  handleClearPreviewData();
}
function onTreeNodeClose() {
  handleClearPreviewData();
}
function handleCopySql() {
  if (!state.previewSqlText) return;
  copy(state.previewSqlText);
  createMessage.success('复制成功');
}
// 获取预览数据
function handleGetPreviewSql() {
  if (!props.sqlData.configSql.length) return createMessage.error('请先配置数据库表');
  state.previewLoading = true;
  getPreviewSql(props.sqlData)
    .then((res) => {
      state.previewSqlText = res.data;
      state.previewLoading = false;
    })
    .catch(() => {
      handleClearPreviewData();
    });
}
function handleHasPageChange(val) {
  emit('hasPageChange', val);
}
function handleAddParameter() {
  emit('addParameter');
}
function handleOpenDataEcho() {
  emit('openDataEcho');
}

onMounted(() => {
  init();
});
</script>
<template>
  <div class="kingcmaioa-sql-config-contain">
    <div class="dbLink-container">
      <a-form-item label="数据连接">
        <kingcmaioa-select
          class="!w-[400px]"
          v-model:value="sqlData.dbLinkId"
          show-search
          :options="dbOptions"
          placeholder="选择数据库"
          @change="onDbLinkChange"
          :field-names="{ options: 'children' }" />
      </a-form-item>
    </div>
    <div class="config-tree-box">
      <div class="add-btn-box" v-if="!sqlData.configSql.length">
        <a-button size="large" pre-icon="icon-ym icon-ym-btn-add" @click="handleAdd()">新增数据库表</a-button>
      </div>
      <BasicTree
        class="tree-box remove-active-tree"
        ref="tableConfigTreeRef"
        :tree-data="sqlData.configSql"
        :field-names="fieldNames"
        v-model:selected-keys="selectedKeys"
        default-expand-all
        v-else>
        <template #title="item">
          <div class="kingcmaioa-tree__title" @click="handleEdit(item.table)">
            <i class="mr-[6px]" :class="getIconClassName(item)" :title="getIconTitle(item)"></i>
            {{ item.tableName }}
            <span class="kingcmaioa-tree__action">
              <PlusOutlined class="ml-[10px]" title="添加" @click.stop="handleAdd(item.table)" v-if="getAddBtnShow(item.parentTable)" />
              <DeleteOutlined class="ml-[6px]" title="删除" @click.stop="handleDelete(item.table)" />
            </span>
          </div>
        </template>
      </BasicTree>
    </div>
    <div class="preview-box">
      <a-tabs v-model:active-key="previewActiveKey" class="kingcmaioa-content-wrapper-tabs">
        <a-tab-pane :key="1" tab="服务入参" />
        <a-tab-pane :key="2" tab="SQL预览" />
        <template #rightExtra>
          <div class="flex items-center" v-if="previewActiveKey == 1">
            <template v-if="showHasPage">
              <kingcmaioa-switch class="mr-[8px]" v-model:value="dataForm.hasPage" @change="handleHasPageChange" />
              分页查询
            </template>
            <a-button type="link" pre-icon="icon-ym icon-ym-generator-menu" class="pr-[0]" @click="handleOpenDataEcho" v-if="showHasPage"> 数据回显 </a-button>
            <a-button type="link" pre-icon="icon-ym icon-ym-Refresh" @click="handleAddParameter">获取参数</a-button>
          </div>
          <a-button type="link" pre-icon="icon-ym icon-ym-Refresh" @click="handleGetPreviewSql" v-else>刷新数据</a-button>
        </template>
      </a-tabs>
      <InputParameter v-bind="getSqlInputParameterBindValues" v-show="previewActiveKey === 1" />
      <div class="preview-content" v-loading="previewLoading" v-show="previewActiveKey === 2">
        <a-textarea v-model:value="previewSqlText" readonly class="preview-content-sql" />
        <a-tooltip placement="bottom" :title="$t('common.copyText')">
          <CopyOutlined class="copy-btn" @click="handleCopySql" v-if="previewSqlText" />
        </a-tooltip>
      </div>
    </div>
    <TableConfigDrawer v-bind="getTableConfigBind" @register="registerTableConfigDrawer" @confirm="onTreeNodeConfirm" @close="onTreeNodeClose" />
  </div>
</template>
<style lang="scss" scoped>
.kingcmaioa-sql-config-contain {
  display: flex;
  flex-direction: column;
  width: 100%;
  height: 100%;
  overflow: hidden;

  .dbLink-container {
    padding: 10px;
    border-bottom: 1px solid var(--border-color-base1);

    .ant-form-item {
      margin-bottom: 0;
    }
  }

  .config-tree-box {
    flex: 1;
    min-height: 200px;

    :deep(.kingcmaioa-tree .ant-tree .ant-tree-node-content-wrapper),
    :deep(.kingcmaioa-tree .ant-tree .ant-tree-switcher),
    .kingcmaioa-tree__title {
      height: 50px;
      line-height: 50px;
    }

    .add-btn-box {
      display: flex;
      align-items: center;
      justify-content: center;
      height: 100%;
    }
  }

  .preview-box {
    flex-shrink: 0;
    border-top: 1px solid var(--border-color-base1);

    .preview-content {
      position: relative;
      height: 268px;

      .copy-btn {
        position: absolute;
        top: 15px;
        right: 15px;
        font-size: 18px;
        color: var(--text-color-label);
        cursor: pointer;
      }

      .preview-content-sql {
        height: 100%;
        padding: 10px 20px;
        border: unset !important;
        border-radius: 0;
        box-shadow: unset !important;
      }
    }
  }

  .kingcmaioa-content-wrapper-tabs {
    flex-shrink: 0;

    .ant-btn-link {
      padding-right: 0;
      padding-left: 0;
      margin-left: 20px;
    }
  }
}
</style>

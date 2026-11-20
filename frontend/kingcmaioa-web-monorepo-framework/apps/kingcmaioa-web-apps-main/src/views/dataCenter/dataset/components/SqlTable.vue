<script lang="ts" setup>
import type { ScrollActionType } from '@kingcmaioa/ui';

import { computed, nextTick, onMounted, reactive, ref, toRefs, unref } from 'vue';

import { BasicTree, ScrollContainer } from '@kingcmaioa/ui';

import { InputSearch } from 'ant-design-vue';

import { getDataModelFieldList, getDataModelList } from '#/api/systemData/dataModel';
import { getDataSourceSelector } from '#/api/systemData/dataSource';
import { $t } from '#/locales';

interface State {
  keyword: string;
  dbOptions: any[];
  treeData: any[];
  treeLoading: boolean;
  treeKey: number;
  pagination: any;
  finish: boolean;
}

const props = defineProps({
  sqlData: {
    type: Object,
    default: () => {},
  },
});
const emit = defineEmits(['select']);
const state = reactive<State>({
  keyword: '',
  dbOptions: [],
  treeData: [],
  treeLoading: false,
  treeKey: 0,
  pagination: {
    currentPage: 1,
    pageSize: 30,
  },
  finish: false,
});
const { keyword, dbOptions } = toRefs(state);
const infiniteBody = ref<Nullable<ScrollActionType>>(null);
const leftTreeRef = ref(null);

const getTreeBindValue = computed(() => {
  const key = Date.now();
  const data: any = {
    defaultExpandAll: false,
    treeData: state.treeData,
    loading: state.treeLoading,
    loadData: onLoadData,
    onSelect: handleTreeSelect,
    key,
  };
  return data;
});

function init() {
  getDataSourceSelector().then((res) => {
    let list = res.data.list || [];
    list = list.filter((o) => o.children && o.children.length);
    if (list[0] && list[0].children && list[0].children.length) list[0] = list[0].children[0];
    delete list[0].children;
    state.dbOptions = list;
    getTableList();
    setTimeout(() => {
      bindScroll();
    }, 200);
  });
}
function bindScroll() {
  const bodyRef = infiniteBody.value;
  const vBody = bodyRef?.getScrollWrap();
  vBody?.addEventListener('scroll', () => {
    if (vBody.scrollHeight - vBody.clientHeight - vBody.scrollTop <= 200 && !state.treeLoading && !state.finish) {
      state.pagination.currentPage += 1;
      getTableList();
    }
  });
}
function getTableList() {
  state.treeLoading = true;
  const query = {
    linkId: props.sqlData.dbLinkId,
    keyword: state.keyword,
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
      state.treeKey = Date.now();
    })
    .catch(() => {
      state.treeLoading = false;
      state.treeData = [];
    });
}
function getTree() {
  const tree = unref(leftTreeRef);
  if (!tree) {
    throw new Error('tree is null!');
  }
  return tree as any;
}
function onLoadData(node) {
  return new Promise((resolve: (value?: unknown) => void) => {
    getDataModelFieldList(props.sqlData.dbLinkId, node.dataRef.table).then((res) => {
      const data = res.data.list.map((o) => ({
        ...o,
        isLeaf: true,
        fullName: o.fieldName ? `${o.field}(${o.fieldName})` : o.field,
        id: `${node.dataRef.table}-${o.field}`,
      }));
      getTree().updateNodeByKey(node.eventKey, { children: data, isLeaf: !data.length });
      resolve();
    });
  });
}
function handleTreeSelect(keys) {
  const selectedNode: any = getTree()?.getSelectedNode(keys[0]);
  const content = selectedNode.isLeaf ? selectedNode.field : selectedNode.table;
  emit('select', content);
}
function handleSearchTable() {
  resetTableList();
}
function resetTableList() {
  state.treeKey = Date.now();
  state.treeData = [];
  state.pagination.currentPage = 1;
  state.finish = false;
  nextTick(() => {
    getTableList();
  });
}

onMounted(() => {
  init();
});
</script>
<template>
  <div class="kingcmaioa-sql-table-contain">
    <kingcmaioa-select
      class="!w-full"
      v-model:value="sqlData.dbLinkId"
      show-search
      :options="dbOptions"
      placeholder="选择数据库"
      @change="resetTableList"
      :field-names="{ options: 'children' }" />
    <div class="table-contain">
      <InputSearch class="search" :placeholder="$t('common.enterKeyword')" allow-clear v-model:value="keyword" @search="handleSearchTable" />
      <ScrollContainer ref="infiniteBody">
        <BasicTree class="table-tree" ref="leftTreeRef" v-bind="getTreeBindValue" />
      </ScrollContainer>
    </div>
  </div>
</template>
<style lang="scss" scoped>
.kingcmaioa-sql-table-contain {
  position: relative;
  flex-shrink: 0;
  flex-direction: column;
  width: 350px;
  margin-right: 10px;
  overflow: hidden;

  .table-contain {
    height: calc(100% - 40px);
    margin-top: 8px;
    overflow: hidden;
    border: 1px solid var(--border-color-base);
    border-radius: 4px;

    .search {
      padding: 10px;
    }

    & > .scroll-container {
      height: calc(100% - 52px) !important;
    }

    .table-tree {
      overflow: hidden;
      overflow-x: hidden;
    }
  }
}
</style>

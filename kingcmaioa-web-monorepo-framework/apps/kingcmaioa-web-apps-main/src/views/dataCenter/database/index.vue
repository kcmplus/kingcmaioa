<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, nextTick, onMounted, reactive, ref, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicLeftTree } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { DeleteOutlined, FormOutlined } from '@ant-design/icons-vue';

import { delDataBase, delDataTypeRelation, getDataBaseList, getDataTypeRelationList } from '#/api/systemData/database';
import { $t } from '#/locales';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

import DatabaseForm from './DatabaseForm.vue';
import Form from './Form.vue';

defineOptions({ name: 'DataCenterDatabase' });

interface State {
  treeData: any[];
  treeLoading: boolean;
  treeKey: number;
}

const { createMessage } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerDatabaseForm, { openModal: openDatabaseFormModal }] = useModal();
const columns: BasicColumn[] = [
  { title: '数据库数据类型', dataIndex: 'enCode', minWidth: 200 },
  { title: '基准数据类型', dataIndex: 'typeId', minWidth: 200 },
];
const searchInfo = reactive({
  baseId: '',
});
const state = reactive<State>({
  treeData: [],
  treeLoading: false,
  treeKey: 0,
});
const tableSetting = reactive({
  expand: false,
});
const leftTreeRef = ref<Nullable<TreeActionType>>(null);
const [registerTable, { reload, setLoading, getForm }] = useVxeTable({
  api: getDataTypeRelationList,
  columns,
  immediate: false,
  useSearchForm: true,
  formConfig: {
    schemas: [
      {
        field: 'keyword',
        label: $t('common.keyword'),
        component: 'Input',
        componentProps: {
          placeholder: $t('common.enterKeyword'),
          submitOnPressEnter: true,
        },
      },
    ],
  },
  actionColumn: {
    width: 100,
    title: '操作',
    dataIndex: 'action',
  },
});

const getTreeBindValue = computed(() => ({
  showToolbar: false,
  treeData: state.treeData,
  loading: state.treeLoading,
  onSelect: handleTreeSelect,
  key: state.treeKey,
}));

async function initData() {
  state.treeKey = Date.now();
  state.treeLoading = true;
  setLoading(true);
  getDataBaseList()
    .then((res) => {
      state.treeData = res.data.list || [];
      state.treeLoading = false;
      nextTick(() => {
        unref(leftTreeRef)?.setSelectedKeys([state.treeData[0]?.id]);
        handleTreeSelect(state.treeData[0]?.id);
      });
    })
    .catch(() => {
      state.treeData = [];
      state.treeLoading = false;
    });
}
function handleTreeSelect(id) {
  if (!id) return;
  searchInfo.baseId = id;
  getForm().resetFields();
}
function addOrUpdateHandle(id = '') {
  openFormModal(true, { id, baseId: searchInfo.baseId });
}
function handleDelete(id) {
  delDataTypeRelation(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function addOrUpdateDatabaseHandle(id = '') {
  openDatabaseFormModal(true, { id });
}
function handleDelDatabase(id) {
  delDataBase(id).then((res) => {
    createMessage.success(res.msg);
    initData();
  });
}
function getTableActions(record): ActionItem[] {
  return [
    {
      label: $t('common.editText'),
      onClick: addOrUpdateHandle.bind(null, record.id),
    },
    {
      label: $t('common.delText'),
      color: 'error',
      modelConfirm: {
        onOk: handleDelete.bind(null, record.id),
      },
    },
  ];
}

onMounted(() => {
  initData();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-left">
      <BasicLeftTree title="数据库类型" ref="leftTreeRef" v-bind="getTreeBindValue">
        <template #headerToolbar>
          <i class="icon-ym icon-ym-btn-add cursor-pointer" @click="addOrUpdateDatabaseHandle()"></i>
        </template>
        <template #title="node">
          <span class="kingcmaioa-tree__name kingcmaioa-database-tree">
            <img :src="getAuthMediaUrl(node.icon)" />
            <span>{{ node.fullName }}</span>
          </span>
          <span class="kingcmaioa-tree__actions" v-if="node.type != 1">
            <span class="kingcmaioa-tree__action">
              <FormOutlined title="编辑" class="ml-[4px]" @click.stop="addOrUpdateDatabaseHandle(node.id)" />
              <DeleteOutlined title="删除" class="ml-[4px]" @click.stop="handleDelDatabase(node.id)" />
            </span>
          </span>
        </template>
      </BasicLeftTree>
    </div>
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable" :search-info="searchInfo" :table-setting="tableSetting">
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">{{ $t('common.addText') }}</a-button>
          </template>
          <template #action="{ record }">
            <TableAction :actions="getTableActions(record)" />
          </template>
        </BasicVxeTable>
      </div>
    </div>
    <Form @register="registerForm" @reload="reload" />
    <DatabaseForm @register="registerDatabaseForm" @reload="initData" />
  </div>
</template>
<style lang="scss" scoped>
.kingcmaioa-database-tree {
  display: flex;
  align-items: center;

  img {
    flex-shrink: 0;
    width: 24px;
    height: 24px;
    margin-right: 6px;
    object-fit: cover;
    border-radius: 2px;
  }

  span {
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
}
</style>

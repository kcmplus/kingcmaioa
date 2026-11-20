<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, h, nextTick, onMounted, reactive, toRefs, watch } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { Checkbox } from 'ant-design-vue';

import { delCommonFields, getCommonFieldsList } from '#/api/systemData/commonFields';
import { $t } from '#/locales';

import Form from './Form.vue';

interface State {
  activeKey: number;
  keyword: string;
  userList: any[];
  activeUser: string;
}

defineOptions({ name: 'DataCenterBasicField' });

const { createMessage } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();
const state = reactive<State>({
  activeKey: 1,
  keyword: '',
  userList: [],
  activeUser: '',
});
const { activeKey } = toRefs(state);
const tabList = [
  { fullName: '缺省字段', id: 1 },
  { fullName: '常用字段', id: 2 },
];
const [registerSearchForm, { resetFields }] = useForm({
  baseColProps: { span: 6 },
  showActionButtonGroup: true,
  showAdvancedButton: true,
  compact: true,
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
});
const defaultColumns: BasicColumn[] = [
  { title: '列名', dataIndex: 'field' },
  { title: '说明', dataIndex: 'fieldName', width: 150 },
  { title: '类型', dataIndex: 'dataTypeName', width: 80 },
  { title: '长度', dataIndex: 'dataLength', width: 60 },
  {
    title: '允许空',
    dataIndex: 'allowNull',
    width: 70,
    align: 'center',
    customRender: ({ record }) => {
      return h(Checkbox, { checked: record.allowNull === 1 });
    },
  },
  {
    title: '允许删除',
    dataIndex: 'allowDelete',
    width: 70,
    align: 'center',
    customRender: ({ record }) => {
      return h(Checkbox, { checked: record.allowDelete === 1 });
    },
  },
  { title: '类型', dataIndex: 'type', width: 70, align: 'center', slots: { default: 'type' } },
];
const commonColumns: BasicColumn[] = [
  { title: '列名', dataIndex: 'field' },
  { title: '说明', dataIndex: 'fieldName', width: 150 },
  { title: '类型', dataIndex: 'dataTypeName', width: 80 },
  { title: '长度', dataIndex: 'dataLength', width: 60 },
  {
    title: '允许空',
    dataIndex: 'allowNull',
    width: 70,
    align: 'center',
    customRender: ({ record }) => {
      return h(Checkbox, { checked: record.allowNull === 1 });
    },
  },
];
const [registerTable, { reload }] = useVxeTable({
  api: getCommonFieldsList,
  pagination: false,
  actionColumn: {
    width: 100,
    title: '操作',
    dataIndex: 'action',
  },
  immediate: false,
});

watch(
  () => state.activeKey,
  () => {
    resetFields();
  },
);

const getSearchInfo = computed(() => ({ keyword: state.keyword, category: state.activeKey }));

function getTableActions(record): ActionItem[] {
  return [
    {
      label: $t('common.editText'),
      onClick: addOrUpdateHandle.bind(null, record.id),
    },
    {
      disabled: record.type == 1,
      label: $t('common.delText'),
      color: 'error',
      modelConfirm: {
        onOk: handleDelete.bind(null, record.id),
      },
    },
  ];
}
function handleSubmit(values) {
  state.keyword = values?.keyword || '';
  handleSearch();
}
function handleReset() {
  state.keyword = '';
  handleSearch();
}
function handleSearch() {
  nextTick(() => reload());
}
function addOrUpdateHandle(id = '') {
  openFormModal(true, { id, category: state.activeKey });
}
function handleDelete(id) {
  delCommonFields(id).then((res) => {
    createMessage.success(res.msg);
    handleSearch();
  });
}

onMounted(() => {
  handleSearch();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper pt-[10px]">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-search-box">
        <BasicForm class="search-form" @register="registerSearchForm" @submit="handleSubmit" @reset="handleReset" />
      </div>
      <div class="kingcmaioa-content-wrapper-content flex flex-col bg-white">
        <a-tabs v-model:active-key="activeKey" class="kingcmaioa-content-wrapper-tabs" destroy-inactive-tab-pane>
          <a-tab-pane :key="item.id" :tab="item.fullName" v-for="item in tabList" />
        </a-tabs>
        <BasicVxeTable @register="registerTable" :search-info="getSearchInfo" :columns="state.activeKey === 1 ? defaultColumns : commonColumns">
          <template #headerTop>
            <div class="kingcmaioa-content-alert !pb-0">
              <a-alert
                :message="activeKey == 1 ? '缺省字段用于数据建模时，默认带入这些字段。' : '常用字段用于数据建模时快捷创建这些字段。'"
                show-icon
                type="warning" />
            </div>
          </template>
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">新建</a-button>
          </template>
          <template #type="{ record }">
            <a-tag :color="record.type == 1 ? 'processing' : 'success'">{{ record.type == 1 ? '系统' : '自定义' }}</a-tag>
          </template>
          <template #action="{ record }">
            <TableAction :actions="getTableActions(record)" />
          </template>
        </BasicVxeTable>
      </div>
    </div>
    <Form @register="registerForm" @reload="reload" />
  </div>
</template>

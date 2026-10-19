<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';
import type { ActionItem, BasicColumn, FormSchema } from '@kingcmaioa/ui/vxeTable';

import { computed, onMounted, reactive, ref, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicLeftTree } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { delConfig, getConfigList } from '#/api/msgCenter/accountConfig';
import { getSupplierTemplatelist, syncSupplierTemplate } from '#/api/msgCenter/supplier';
import { $t } from '#/locales';

import Form from '../components/Form.vue';
import Results from './../components/Result.vue';

defineOptions({ name: 'IntegrationCenterWeChatMp' });

interface State {
  treeData: any[];
  activeKey: any;
  messageType: number;
  syncLoading: boolean;
}

const fieldsOptions = [
  { id: 1, fullName: '公众号配置' },
  { id: 2, fullName: '模板消息' },
];
const state = reactive<State>({
  treeData: [],
  activeKey: 1,
  messageType: 7,
  syncLoading: false,
});
const { messageType, syncLoading } = toRefs(state);
const leftTreeRef = ref<Nullable<TreeActionType>>(null);
const { createMessage } = useMessage();
const columnsTemplate: BasicColumn[] = [
  { title: '供应商名称', dataIndex: 'supplierName', minWidth: 150 },
  { title: '模版名称', dataIndex: 'fullName', minWidth: 150 },
  { title: '模板编号', dataIndex: 'enCode', minWidth: 120 },
  { title: '消息模版', dataIndex: 'content', minWidth: 210 },
];
const columnsSetting: BasicColumn[] = [
  { title: '供应商名称', dataIndex: 'fullName', minWidth: 150 },
  { title: '创建人', dataIndex: 'creatorUser', width: 120 },
  { title: '创建时间', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '最后修改时间', dataIndex: 'lastModifyTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
];
const getTreeBindValue = computed(() => ({
  treeData: fieldsOptions,
  showSearch: false,
  onSelect: handleTreeSelect,
}));

const schemas: FormSchema[] = [
  {
    field: 'keyword',
    label: $t('common.keyword'),
    component: 'Input',
    componentProps: {
      placeholder: $t('common.enterKeyword'),
      submitOnPressEnter: true,
    },
  },
];

const [registerForm, { openModal: openFormModal }] = useModal();
const [registerResult, { openModal: openResultModal }] = useModal();
const [registerTable, { reload }] = useVxeTable({
  api: getConfigList,
  searchInfo: { messageType },
  columns: columnsSetting,
  useSearchForm: true,
  formConfig: { schemas },
  actionColumn: {
    width: 100,
    title: '',
    dataIndex: 'action',
  },
});

const [templateRegisterTable, { reload: templateReload }] = useVxeTable({
  api: getSupplierTemplatelist,
  searchInfo: { messageType },
  columns: columnsTemplate,
  useSearchForm: true,
  formConfig: { schemas },
});

function getTableActions(record): ActionItem[] {
  return [
    {
      label: $t('common.editText'),
      onClick: addOrUpdateHandle.bind(null, record),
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
function addOrUpdateHandle(data?) {
  openFormModal(true, { id: data?.id || '', messageType, supplierName: data?.fullName });
}
function handleDelete(id) {
  delConfig(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function handleTreeSelect(id) {
  if (id == state.activeKey) return;
  state.activeKey = id;
  state.syncLoading = false;
}
function initTreeData() {
  unref(leftTreeRef)?.setSelectedKeys([state.activeKey]);
}
function syncSupplier() {
  state.syncLoading = true;
  syncSupplierTemplate({ messageType: state.messageType })
    .then((res) => {
      state.syncLoading = false;
      createMessage.success(res.msg);
      openResultModal(true, res.data);
      templateReload();
    })
    .catch(() => {
      state.syncLoading = false;
    });
}
onMounted(() => {
  initTreeData();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-left !w-[180px]">
      <BasicLeftTree ref="leftTreeRef" v-bind="getTreeBindValue" />
    </div>
    <div class="kingcmaioa-content-wrapper-center">
      <BasicVxeTable @register="registerTable" v-if="state.activeKey === 1">
        <template #tableTitle>
          <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">供应商配置</a-button>
        </template>
        <template #enabledMark="{ record }">
          <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">{{ record.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
        </template>
        <template #action="{ record }">
          <TableAction :actions="getTableActions(record)" />
        </template>
      </BasicVxeTable>
      <BasicVxeTable @register="templateRegisterTable" v-if="state.activeKey === 2">
        <template #tableTitle>
          <a-button type="primary" pre-icon="icon-ym icon-ym-Refresh" @click="syncSupplier()" :loading="syncLoading">同步模板</a-button>
        </template>
      </BasicVxeTable>
    </div>
    <Form @register="registerForm" @reload="reload" />
    <Results @register="registerResult" />
  </div>
</template>

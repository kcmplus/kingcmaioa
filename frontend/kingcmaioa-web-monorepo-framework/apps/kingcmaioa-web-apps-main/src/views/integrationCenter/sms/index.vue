<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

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

defineOptions({ name: 'IntegrationCenterSms' });

interface State {
  activeKey: any;
  messageType: number;
  syncLoading: boolean;
}

const fieldsOptions = [
  { id: 1, fullName: '短信配置' },
  { id: 2, fullName: '短信模板' },
];
const state = reactive<State>({
  activeKey: 1,
  messageType: 3,
  syncLoading: false,
});
const { messageType, syncLoading } = toRefs(state);
const leftTreeRef = ref<Nullable<TreeActionType>>(null);
const { createMessage } = useMessage();
const columnsTemplate: BasicColumn[] = [
  { title: '供应商名称', dataIndex: 'supplierName', minWidth: 100 },
  { title: '模版名称', dataIndex: 'fullName', minWidth: 150 },
  { title: '短信签名', dataIndex: 'smsSignature', minWidth: 120 },
  { title: '模板编号', dataIndex: 'enCode', minWidth: 120 },
  { title: '模版内容', dataIndex: 'content', minWidth: 210 },
];
const columnsSetting: BasicColumn[] = [
  { title: '类型', dataIndex: 'category', width: 100 },
  { title: '供应商名称', dataIndex: 'fullName', minWidth: 150 },
  { title: '创建人', dataIndex: 'creatorUser', width: 120 },
  { title: '创建时间', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '最后修改时间', dataIndex: 'lastModifyTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
];
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerResult, { openModal: openResultModal }] = useModal();
const [registerTable, { reload }] = useVxeTable({
  api: getConfigList,
  searchInfo: { messageType },
  columns: columnsSetting,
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
      {
        field: 'category',
        label: '类型',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
          options: [
            { fullName: '阿里云', id: 'AlibabaCloud' },
            { fullName: '腾讯云', id: 'TencentCloud' },
          ],
        },
      },
    ],
  },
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
      {
        field: 'category',
        label: '类型',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
          options: [
            { fullName: '阿里云', id: 'AlibabaCloud' },
            { fullName: '腾讯云', id: 'TencentCloud' },
          ],
        },
      },
    ],
  },
});

const getTreeBindValue = computed(() => ({
  treeData: fieldsOptions,
  showSearch: false,
  onSelect: handleTreeSelect,
}));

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

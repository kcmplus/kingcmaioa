<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, onMounted, reactive, ref, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicLeftTree } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { delConfig, getConfigList, updateDefaultConfig } from '#/api/msgCenter/accountConfig';
import { getSupplierTemplatelist, syncSupplierTemplate } from '#/api/msgCenter/supplier';
import { $t } from '#/locales';

import FormConfig from '../components/Form.vue';
import Results from './../components/Result.vue';
import Form from './Form.vue';

defineOptions({ name: 'IntegrationCenterEmail' });

interface State {
  activeKey: any;
  messageType: number;
  syncLoading: boolean;
}

const state = reactive<State>({
  activeKey: 1,
  messageType: 2,
  syncLoading: false,
});
const { messageType, syncLoading } = toRefs(state);
const leftTreeRef = ref<Nullable<TreeActionType>>(null);
const { createConfirm, createMessage } = useMessage();
const columns: BasicColumn[] = [
  { title: '类型', dataIndex: 'category', width: 100 },
  { title: '供应商名称', dataIndex: 'fullName', minWidth: 150 },
  { title: '发件地址', dataIndex: 'smtpUser', width: 170 },
  { title: '创建人', dataIndex: 'creatorUser', width: 120 },
  { title: '创建时间', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '最后修改时间', dataIndex: 'lastModifyTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
];

const [registerForm, { openModal: openFormModal }] = useModal();
const [registerFormConfig, { openModal: openFormModalConfig }] = useModal();
const [registerResult, { openModal: openResultModal }] = useModal();
const [registerTable, { reload }] = useVxeTable({
  api: getConfigList,
  searchInfo: { messageType },
  columns,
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
            { fullName: 'SMTP', id: 'SMTP' },
          ],
        },
      },
    ],
  },
  actionColumn: {
    width: 150,
    title: '操作',
    dataIndex: 'action',
  },
});
const fieldsOptions = [
  { id: 1, fullName: '邮件配置' },
  { id: 2, fullName: '邮件模板' },
];
const columnsTemplate: BasicColumn[] = [
  { title: '供应商名称', dataIndex: 'supplierName', minWidth: 150 },
  { title: '模版名称', dataIndex: 'fullName', minWidth: 150 },
  { title: '模版ID', dataIndex: 'id', minWidth: 120 },
];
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
            { fullName: 'SMTP', id: 'Smtp' },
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

function handleTreeSelect(id) {
  if (id == state.activeKey) return;
  state.activeKey = id;
  state.syncLoading = false;
}
function getTableActions(record): ActionItem[] {
  return [
    {
      label: $t('common.editText'),
      onClick: record.category === 'SMTP' ? addOrUpdateHandle.bind(null, record.id) : addOrUpdateHandleConfig.bind(null, record),
    },
    {
      label: $t('common.delText'),
      color: 'error',
      modelConfirm: {
        onOk: handleDelete.bind(null, record.id),
      },
    },
    {
      label: '设为默认',
      onClick: handleDefault.bind(null, record.id),
      disabled: !!record.isDefault,
      ifShow: record.category === 'SMTP',
    },
  ];
}
function addOrUpdateHandle(id = '') {
  openFormModal(true, { id });
}
function addOrUpdateHandleConfig(data?) {
  openFormModalConfig(true, { id: data?.id || '', messageType, supplierName: data?.fullName });
}
function handleDelete(id) {
  delConfig(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function handleDefault(id) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '发送自定义邮件将默认使用该账号，是否继续？',
    onOk: () => {
      updateDefaultConfig({ id, messageType: state.messageType }).then((res) => {
        createMessage.success(res.msg);
        reload();
      });
    },
  });
}
function initTreeData() {
  unref(leftTreeRef)?.setSelectedKeys([state.activeKey]);
}
function syncTemplate() {
  state.syncLoading = true;
  syncSupplierTemplate({ messageType: state.messageType })
    .then((res) => {
      state.syncLoading = false;
      createMessage.success(res.msg);
      openResultModal(true, res.data);
      templateReload();
    })
    .catch(() => {
      state.lastLoading = false;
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
      <div class="kingcmaioa-content-wrapper-content" v-if="state.activeKey === 1">
        <BasicVxeTable @register="registerTable">
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">新建SMTP服务</a-button>
            <a-button type="primary" pre-icon="icon-ym icon-ym-report-icon-preview-refresh" @click="addOrUpdateHandleConfig()">供应商配置</a-button>
          </template>
          <template #enabledMark="{ record }">
            <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">{{ record.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
          </template>
          <template #action="{ record }">
            <TableAction :actions="getTableActions(record)" />
          </template>
        </BasicVxeTable>
      </div>
      <div class="kingcmaioa-content-wrapper-content" v-if="state.activeKey === 2">
        <BasicVxeTable @register="templateRegisterTable">
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-report-icon-preview-refresh" @click="syncTemplate()" :loading="syncLoading">同步模板</a-button>
          </template>
          <template #enabledMark="{ record }">
            <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">{{ record.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
          </template>
        </BasicVxeTable>
      </div>
    </div>
    <Form @register="registerForm" @reload="reload" />
    <FormConfig @register="registerFormConfig" @reload="reload" />
    <Results @register="registerResult" />
  </div>
</template>

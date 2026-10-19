<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { useMessage } from '@kingcmaioa/hooks';
import { usePopup } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { delInterfaceOauth, getInterfaceOauthList } from '#/api/systemData/openApi';
import { $t } from '#/locales';

import Log from './components/Log.vue';
import Detail from './Detail.vue';
import Form from './Form.vue';

defineOptions({ name: 'IntegrationCenterOpenApi' });

const { createMessage } = useMessage();
const columns: BasicColumn[] = [
  { title: '名称', dataIndex: 'appName', width: 200 },
  { title: '说明', dataIndex: 'description', minWidth: 200 },
  { title: '创建人', dataIndex: 'creatorUser', width: 120 },
  { title: '创建时间', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '最后修改时间', dataIndex: 'lastModifyTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
];
const [registerForm, { openPopup: openFormPopup }] = usePopup();
const [registerDetail, { openPopup: openDetailPopup }] = usePopup();
const [registerLog, { openPopup: openLogPopup }] = usePopup();
const [registerTable, { reload }] = useVxeTable({
  api: getInterfaceOauthList,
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
        field: 'enabledMark',
        label: '状态',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
          options: [
            { fullName: '启用', id: 1 },
            { fullName: '禁用', id: 0 },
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
function getDropDownActions(record) {
  return [
    {
      label: $t('common.detailText'),
      onClick: handleDetail.bind(null, record.id),
    },
    {
      label: '日志',
      onClick: handleLog.bind(null, record),
    },
  ];
}
function handleDetail(id) {
  openDetailPopup(true, { id });
}
function handleLog(record) {
  openLogPopup(true, { id: record.id, appName: record.appName });
}
function handleDelete(id) {
  delInterfaceOauth(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function addOrUpdateHandle(id = '') {
  openFormPopup(true, { id });
}
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable">
          <template #headerTop>
            <div class="kingcmaioa-content-alert !pb-0">
              <a-alert message="OpenAPI是系统的开放接口，用于提供给第三方系统调用" show-icon type="warning" />
            </div>
          </template>
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">{{ $t('common.addText') }}</a-button>
          </template>
          <template #usefulLife>
            <span></span>
          </template>
          <template #enabledMark="{ record }">
            <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">{{ record.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
          </template>
          <template #action="{ record }">
            <TableAction :actions="getTableActions(record)" :drop-down-actions="getDropDownActions(record)" />
          </template>
        </BasicVxeTable>
      </div>
    </div>
    <Form @register="registerForm" @reload="reload" />
    <Detail @register="registerDetail" />
    <Log @register="registerLog" />
  </div>
</template>

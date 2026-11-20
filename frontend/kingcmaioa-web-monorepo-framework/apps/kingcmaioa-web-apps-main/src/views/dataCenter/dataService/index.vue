<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { nextTick } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { usePopup } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';
import { downloadByUrl } from '@kingcmaioa/utils';

import { DownOutlined } from '@ant-design/icons-vue';

import { copy, delDataService, exportData, getList } from '#/api/systemData/dataService';
import { $t } from '#/locales';

import Log from '../dataset/Log.vue';
import Preview from '../dataset/Preview.vue';
import DesignForm from './DesignForm.vue';
import Form from './Form.vue';

defineOptions({ name: 'DataCenterDataService' });

const { createMessage } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerDesignForm, { openPopup: openDesignFormPopup }] = usePopup();
const [registerLog, { openPopup: openLogPopup }] = usePopup();
const [registerPreview, { openPopup: openPreviewPopup }] = usePopup();
const columns: BasicColumn[] = [
  { title: '名称', dataIndex: 'fullName', minWidth: 200 },
  { title: '编码', dataIndex: 'enCode', minWidth: 200 },
  { title: '类型', dataIndex: 'type', width: 100 },
  { title: '创建时间', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
];
const [registerTable, { reload }] = useVxeTable({
  api: getList,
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
        field: 'type',
        label: '类型',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
          options: [
            { fullName: 'SQL语句', id: 1 },
            { fullName: 'API接口', id: 2 },
          ],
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
      label: '设计',
      color: 'error',
      onClick: handleDesign.bind(null, record.id),
    },
  ];
}
function getDropDownActions(record): ActionItem[] {
  return [
    {
      label: $t('common.previewText'),
      onClick: handlePreview.bind(null, record),
    },
    {
      label: $t('common.copyText'),
      modelConfirm: {
        content: '您确定要复制该数据接口, 是否继续?',
        onOk: handleCopy.bind(null, record.id),
      },
    },
    {
      label: $t('common.exportText'),
      modelConfirm: {
        content: '您确定要导出该数据接口, 是否继续?',
        onOk: handleExport.bind(null, record.id),
      },
    },
    {
      label: '日志',
      onClick: handleLog.bind(null, record),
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
function handlePreview(row) {
  const { id, enabledMark, tenantId, fullName } = row;
  if (enabledMark === 0) return createMessage.error('接口已被禁用，请先开启接口');
  openPreviewPopup(true, { id, tenantId, fullName, type: 'dataService' });
}
function handleDelete(id) {
  delDataService(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function handleCopy(id) {
  copy(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function handleExport(id) {
  exportData(id).then((res) => {
    downloadByUrl({ url: res.data.url });
  });
}
function handleLog(row) {
  const { id, fullName } = row;
  openLogPopup(true, { id, fullName });
}
function handleAdd({ key }) {
  addOrUpdateHandle('', key);
}
function addOrUpdateHandle(id = '', type) {
  openFormModal(true, { id, type });
}
function handleDesign(id) {
  openDesignFormPopup(true, { id });
}
function handleFormConfirm(id, isAdd) {
  reload();
  nextTick(() => isAdd && handleDesign(id));
}
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable">
          <template #headerTop>
            <div class="kingcmaioa-content-alert !pb-0">
              <a-alert message="数据服务用于提供写入数据库的操作接口" show-icon type="warning" />
            </div>
          </template>
          <template #tableTitle>
            <a-dropdown>
              <template #overlay>
                <a-menu @click="handleAdd">
                  <a-menu-item :key="1"><i class="icon-ym icon-ym-sql mr-[4px] text-[14px]"></i>SQL语句</a-menu-item>
                  <a-menu-item :key="2"><i class="icon-ym icon-ym-api mr-[4px] text-[14px]"></i>API接口</a-menu-item>
                </a-menu>
              </template>
              <a-button pre-icon="icon-ym icon-ym-btn-add" type="primary">{{ $t('common.addText') }}<DownOutlined /></a-button>
            </a-dropdown>
            <kingcmaioa-upload-btn url="/api/system/DataInterface/Actions/Import" accept=".bd" @on-success="reload" />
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
    <Form @register="registerForm" @reload="handleFormConfirm" />
    <DesignForm @register="registerDesignForm" @reload="reload" />
    <Log @register="registerLog" />
    <Preview @register="registerPreview" />
  </div>
</template>

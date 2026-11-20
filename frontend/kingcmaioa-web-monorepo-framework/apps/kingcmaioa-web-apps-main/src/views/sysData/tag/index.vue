<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { delTag, getTagList } from '#/api/system/tag';
import { $t } from '#/locales';

import ExportModal from './ExportModal.vue';
import Form from './Form.vue';

defineOptions({ name: 'SysDataTag' });

const { createMessage } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerExportModal, { openModal: openExportModal }] = useModal();
const typeOptions = [
  { id: 0, fullName: '禁用' },
  { id: 1, fullName: '启用' },
];
const columns: BasicColumn[] = [
  { title: '标签名称', dataIndex: 'fullName', minWidth: 150 },
  { title: '标签编码', dataIndex: 'enCode', minWidth: 150 },
  { title: '图标', dataIndex: 'icon', width: 100, slots: { default: 'icon' } },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
];

const [registerTable, { reload, getFetchParams }] = useVxeTable({
  api: getTagList,
  useSearchForm: true,
  isTreeTable: true,
  pagination: false,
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
        componentProps: { options: typeOptions },
      },
    ],
  },
  actionColumn: {
    width: 100,
    title: '操作',
    dataIndex: 'action',
  },
});

function getTableActions(record): ActionItem[] {
  return [
    {
      label: $t('common.editText'),
      onClick: addOrUpdateHandle.bind(null, record.id, record.parentId),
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
function addOrUpdateHandle(id = '', parentId = '') {
  openFormModal(true, { id, parentId });
}
function handleDelete(id) {
  delTag(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function handleExport() {
  const listQuery = {
    ...getFetchParams(),
    keyword: getFetchParams().keyword || '',
  };
  openExportModal(true, { listQuery });
}
</script>

<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable" :columns="columns">
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">{{ $t('common.addText') }}</a-button>
            <a-button type="link" pre-icon="icon-ym icon-ym-btn-download" @click="handleExport">{{ $t('common.exportText') }}</a-button>
            <kingcmaioa-upload-btn url="/api/system/Tag/Actions/Import" accept=".bq" @on-success="reload" />
          </template>
          <template #icon="{ record }">
            <i :class="record.icon" :style="{ color: record.backgroundColor || '#008cff' }"></i>
          </template>
          <template #enabledMark="{ record }">
            <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">{{ record.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
          </template>
          <template #action="{ record }">
            <TableAction v-if="record.type" :actions="getTableActions(record)" />
          </template>
        </BasicVxeTable>
      </div>
      <Form @register="registerForm" @reload="reload" />
      <ExportModal @register="registerExportModal" />
    </div>
  </div>
</template>

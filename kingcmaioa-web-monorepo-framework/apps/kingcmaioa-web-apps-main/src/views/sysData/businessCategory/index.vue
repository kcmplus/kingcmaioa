<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { delCategory, getCategoryList } from '#/api/system/businessCategory';
import { $t } from '#/locales';

import Form from './Form.vue';

defineOptions({ name: 'SysDataBusinessCategory' });

const { createMessage } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();

const columns: BasicColumn[] = [
  { title: '名称', dataIndex: 'fullName', minWidth: 150 },
  { title: '业务编码', dataIndex: 'enCode', minWidth: 150 },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
];

const [registerTable, { reload }] = useVxeTable({
  api: getCategoryList,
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
      ifShow: record.enCode != 'other',
      disabled: record.type === 0,
      label: $t('common.editText'),
      onClick: addOrUpdateHandle.bind(null, record.id),
    },
    {
      ifShow: record.enCode != 'other',
      disabled: record.type === 0,
      label: $t('common.delText'),
      color: 'error',
      modelConfirm: {
        onOk: handleDelete.bind(null, record.id),
      },
    },
  ];
}
function addOrUpdateHandle(id = '') {
  openFormModal(true, { id });
}
function handleDelete(id) {
  delCategory(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
</script>

<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable" :columns="columns">
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">{{ $t('common.addText') }}</a-button>
          </template>
          <template #enabledMark="{ record }">
            <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">{{ record.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
          </template>
          <template #action="{ record }">
            <TableAction v-if="!record.hasChildren || record.type != 0" :actions="getTableActions(record)" />
          </template>
        </BasicVxeTable>
      </div>
      <Form @register="registerForm" @reload="reload" />
    </div>
  </div>
</template>

<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { delBasicDataType, getBasicDataTypeList } from '#/api/systemData/basicDataType';
import { $t } from '#/locales';

import Form from './Form.vue';

defineOptions({ name: 'DataCenterBasicDataType' });

const { createMessage } = useMessage();
const columns: BasicColumn[] = [
  { title: '基准数据类型', dataIndex: 'enCode', minWidth: 200 },
  { title: '描述', dataIndex: 'fullName', minWidth: 200 },
  { title: '类型', dataIndex: 'type', width: 70, align: 'center', slots: { default: 'type' } },
];
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerTable, { reload }] = useVxeTable({
  api: getBasicDataTypeList,
  columns,
  pagination: false,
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
function handleDelete(id) {
  delBasicDataType(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function addOrUpdateHandle(id = '') {
  openFormModal(true, { id });
}
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable">
          <template #headerTop>
            <div class="kingcmaioa-content-alert !pb-0">
              <a-alert message="基准数据类型是平台统一定义的数据类型，实现与各类数据库类型互认互通。" show-icon type="warning" />
            </div>
          </template>
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">{{ $t('common.addText') }}</a-button>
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

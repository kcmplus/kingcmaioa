<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { createVariable, delVariable, getVariable, getVariableList, updateVariable } from '#/api/system/variate';
import FormulaFlowModal from '#/components/FlowProcess/src/propPanel/components/FormulaFlowModal.vue';
import { $t } from '#/locales';

const columns: BasicColumn[] = [
  { title: '变量名称', dataIndex: 'field', minWidth: 200 },
  { title: '变量说明', dataIndex: 'description', minWidth: 200 },
  { title: '变量值', dataIndex: 'value', minWidth: 200 },
  { title: '创建人', dataIndex: 'creatorUser', width: 120 },
  { title: '创建时间', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '最后修改时间', dataIndex: 'lastModifyTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
];
const formulaRef: any = ref(null);

const { createMessage } = useMessage();
const [registerFormulaModal, { openModal: openFormulaModal }] = useModal();
const [registerTable, { reload }] = useVxeTable({
  api: getVariableList,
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
      onClick: handleUpdate.bind(null, record),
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
function handleDelete(id) {
  delVariable(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function handleUpdate(e) {
  getVariable(e.id).then((res) => {
    openFormulaModal(true, { ...res.data, isSystemParameter: true, isUpdateField: true });
  });
}
function handleCreate() {
  openFormulaModal(true, { isSystemParameter: true });
}
function onFormulaConfirm(data) {
  const variableFun = data?.id ? updateVariable : createVariable;
  variableFun(data).then((res) => {
    createMessage.success(res.msg);
    formulaRef.value?.closeModal();
    reload();
  });
}
</script>
<template>
  <div class="relative flex h-full flex-col">
    <div class="kingcmaioa-content-wrapper">
      <div class="kingcmaioa-content-wrapper-center">
        <div class="kingcmaioa-content-wrapper-content">
          <BasicVxeTable @register="registerTable">
            <template #tableTitle>
              <a-button pre-icon="icon-ym icon-ym-btn-add" @click="handleCreate" type="primary">{{ $t('common.addText') }}</a-button>
            </template>
            <template #action="{ record }">
              <TableAction :actions="getTableActions(record)" />
            </template>
          </BasicVxeTable>
        </div>
      </div>
    </div>
    <FormulaFlowModal ref="formulaRef" @register="registerFormulaModal" @confirm="onFormulaConfirm" />
  </div>
</template>

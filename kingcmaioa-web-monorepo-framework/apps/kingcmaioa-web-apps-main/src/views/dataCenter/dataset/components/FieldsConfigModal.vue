<script lang="ts" setup>
import { reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';
import { buildBitUUID } from '@kingcmaioa/utils';

import { cloneDeep } from 'lodash-es';

import { dataTypeOptions } from '../helper';

interface State {
  list: any[];
}

const emit = defineEmits(['register', 'confirm']);
const state = reactive<State>({
  list: [],
});
const { createMessage } = useMessage();
const [registerModal, { closeModal }] = useModalInner(init);
const [registerTable] = useVxeTable({
  pagination: false,
  showTableSetting: false,
  immediate: false,
  showIndexColumn: false,
});
const columns = [
  { title: '字段名', dataIndex: 'field', key: 'field', width: 200, slots: { default: 'field' } },
  { title: '字段类型', dataIndex: 'dataType', key: 'dataType', width: 200, slots: { default: 'dataType' } },
  { title: '描述', dataIndex: 'fieldName', key: 'fieldName', minWidth: 200, slots: { default: 'fieldName' } },
  { title: '', dataIndex: 'action', key: 'action', width: 50, slots: { default: 'action' } },
];

function init(data) {
  state.list = cloneDeep(data.list) || [];
}
function handleAdd() {
  state.list.push({ id: buildBitUUID(), field: '', dataType: 'varchar', fieldName: '', isCustom: 1 });
}
function handleDelete(index) {
  state.list.splice(index, 1);
}
function handleSubmit() {
  for (let i = 0; i < state.list.length; i++) {
    const item = state.list[i];
    if (!item.field) return createMessage.warning('字段名不能为空');
    if (!item.dataType) return createMessage.warning('参数类型不能为空');
  }
  emit('confirm', state.list);
  closeModal();
}
</script>
<template>
  <BasicModal class="kingcmaioa-fields-config-modal" width="800px" v-bind="$attrs" @register="registerModal" title="字段描述" @ok="handleSubmit" destroy-on-close>
    <BasicVxeTable class="fields-table" @register="registerTable" :data-source="state.list" :columns="columns">
      <template #field="{ record }">
        <kingcmaioa-input v-model:value="record.field" placeholder="请输入" />
      </template>
      <template #dataType="{ record }">
        <kingcmaioa-select v-model:value="record.dataType" :options="dataTypeOptions" placeholder="请选择" />
      </template>
      <template #fieldName="{ record }">
        <kingcmaioa-input v-model:value="record.fieldName" placeholder="请输入" />
      </template>
      <template #action="{ record, index }">
        <a-button class="action-btn" type="link" color="error" @click="handleDelete(index)" v-if="record?.isCustom">删除</a-button>
      </template>
    </BasicVxeTable>
    <div class="table-add-action" @click="handleAdd()">
      <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">新增一行</a-button>
    </div>
  </BasicModal>
</template>
<style lang="scss">
.kingcmaioa-fields-config-modal {
  .ant-modal-body > .scrollbar {
    padding: 20px;
  }

  .fields-table {
    height: 400px !important;
  }
}
</style>

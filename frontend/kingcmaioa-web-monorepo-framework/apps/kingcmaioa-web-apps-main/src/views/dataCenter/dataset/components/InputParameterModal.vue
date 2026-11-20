<script lang="ts" setup>
import { reactive } from 'vue';

import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { cloneDeep } from 'lodash-es';

import { dataTypeOptions } from '../helper';

interface State {
  list: any[];
}

const emit = defineEmits(['register', 'confirm']);
const state = reactive<State>({
  list: [],
});
const [registerModal, { closeModal }] = useModalInner(init);
const [registerTable] = useVxeTable({
  pagination: false,
  showTableSetting: false,
  immediate: false,
  showIndexColumn: false,
});
const columns = [
  { title: '参数名', dataIndex: 'field', key: 'field', width: 200 },
  { title: '参数类型', dataIndex: 'dataType', key: 'dataType', width: 200, slots: { default: 'dataType' } },
  { title: '调试值', dataIndex: 'defaultValue', key: 'defaultValue', minWidth: 200, slots: { default: 'defaultValue' } },
];

function init(data) {
  state.list = cloneDeep(data.list || []);
}
function handleSubmit() {
  emit('confirm', state.list);
  closeModal();
}
</script>
<template>
  <BasicModal class="kingcmaioa-input-parameter-modal" width="800px" v-bind="$attrs" @register="registerModal" title="请求入参" @ok="handleSubmit" destroy-on-close>
    <div class="header">请输入请求入参调试值</div>
    <BasicVxeTable class="parameter-table" @register="registerTable" :data-source="state.list" :columns="columns">
      <template #dataType="{ record }">
        {{ dataTypeOptions.find((o) => o.id == record.dataType)?.fullName || record.dataType }}
      </template>
      <template #defaultValue="{ record }">
        <kingcmaioa-input-number v-model:value="record.defaultValue" placeholder="请输入" v-if="['decimal', 'int'].includes(record.dataType)" />
        <kingcmaioa-date-picker v-model:value="record.defaultValue" placeholder="请选择" format="YYYY-MM-DD HH:mm:ss" v-else-if="record.dataType == 'datetime'" />
        <kingcmaioa-input v-model:value="record.defaultValue" placeholder="请输入" v-else />
      </template>
    </BasicVxeTable>
  </BasicModal>
</template>
<style lang="scss">
.kingcmaioa-input-parameter-modal {
  .ant-modal-body > .scrollbar {
    padding: 20px 20px 0;
  }

  .header {
    margin-bottom: 10px;
  }

  .parameter-table {
    height: 400px !important;
  }
}
</style>

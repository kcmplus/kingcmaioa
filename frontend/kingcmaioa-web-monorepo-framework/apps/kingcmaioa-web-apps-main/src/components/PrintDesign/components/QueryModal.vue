<script lang="ts" setup>
import { computed, nextTick, reactive, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { buildUUID } from '@kingcmaioa/utils';

import { cloneDeep } from 'lodash-es';

import { globalSysField } from '#/utils/constants/organize';

const emit = defineEmits(['register', 'confirm']);

interface State {
  queryList: any[];
  dataSetList: any[];
}

const state = reactive<State>({
  queryList: [],
  dataSetList: [],
});

const { createMessage } = useMessage();
const { queryList, dataSetList } = toRefs(state);
const [registerModal, { closeModal }] = useModalInner(init);
const templateJsonColumns = [
  { width: 50, title: '序号', align: 'center', customRender: ({ index }) => index + 1 },
  { title: '参数名称', dataIndex: 'field', key: 'field', width: 220 },
  { title: '参数来源', dataIndex: 'sourceType', key: 'sourceType', width: 220 },
  { title: '参数值', dataIndex: 'relationField', key: 'relationField', width: 220 },
  { title: '操作', dataIndex: 'action', key: 'action', width: 65, align: 'center' },
];
const relationFieldOptions = [
  { fullName: '自定义', id: 2 },
  { fullName: '系统变量', id: 4 },
];

const getSysVariableList = computed(() => [{ id: '@formId', fullName: '当前表单ID' }, ...cloneDeep(globalSysField)]);

function init(data: any) {
  state.queryList = cloneDeep(data.queryList) || [];
  state.dataSetList = cloneDeep(data.dataSetList) || [];
}
function handleAdd() {
  state.queryList.push({
    id: buildUUID(),
    field: '',
    sourceType: 2,
    relationField: '',
  });
}
function handleDel(index: number) {
  state.queryList.splice(index, 1);
}
function handleSubmit() {
  for (let i = 0; i < state.queryList.length; i++) {
    const item = state.queryList[i];
    if (!item.field) {
      createMessage.warning(`第${i + 1}项的参数名称不能为空`);
      return;
    }
  }
  emit('confirm', state.queryList);
  nextTick(() => closeModal());
}
function onSourceTypeChange(record) {
  record.relationField = record.sourceType == 4 ? unref(getSysVariableList)[0]?.id : '';
}
</script>
<template>
  <BasicModal class="kingcmaioa-parameter-modal" v-bind="$attrs" width="800px" @register="registerModal" title="查询配置" @ok="handleSubmit" destroy-on-close>
    <a-table :data-source="queryList" row-key="id" :columns="templateJsonColumns" size="small" :pagination="false">
      <template #bodyCell="{ column, record, index }">
        <template v-if="column.key === 'field'">
          <kingcmaioa-tree-select v-model:value="record.field" :options="dataSetList" />
        </template>
        <template v-if="column.key === 'sourceType'">
          <kingcmaioa-select class="!w-100%" v-model:value="record.sourceType" :options="relationFieldOptions" @change="onSourceTypeChange(record)" />
        </template>
        <template v-if="column.key === 'relationField'">
          <a-input v-if="record.sourceType == 2" v-model:value="record.relationField" placeholder="请输入" class="!w-100%" />
          <kingcmaioa-select v-else-if="record.sourceType == 4" class="!w-100%" v-model:value="record.relationField" :options="getSysVariableList" />
        </template>
        <template v-if="column.key === 'action'">
          <a-button type="link" danger @click="handleDel(index)"><i class="icon-ym icon-ym-app-delete"></i></a-button>
        </template>
      </template>
    </a-table>
    <div class="table-add-action" @click="handleAdd()">
      <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">新增</a-button>
    </div>
  </BasicModal>
</template>

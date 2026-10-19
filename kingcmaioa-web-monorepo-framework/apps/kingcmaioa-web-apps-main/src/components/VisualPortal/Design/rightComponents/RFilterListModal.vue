<script lang="ts" setup>
import { nextTick, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal, useModalInner } from '@kingcmaioa/ui/modal';
import { buildBitUUID } from '@kingcmaioa/utils';

import { cloneDeep } from 'lodash-es';
import Sortablejs from 'sortablejs';

import { sourceTypeOptions } from '#/components/ColumnDesign/src/helper/config';

import FilterSetModal from './RFilterSetModal.vue';

interface State {
  list: any[];
  layout: any[];
}
const emit = defineEmits(['register', 'change']);
const state = reactive<State>({
  list: [],
  layout: [],
});
const { createMessage } = useMessage();
const [registerModal, { closeModal }] = useModalInner(init);
const [registerFilterSet, { openModal: openFilterSetModal }] = useModal();
const columns = [
  { title: '拖动', dataIndex: 'drag', key: 'drag', align: 'center', width: 50 },
  { title: '名称', dataIndex: 'fullName', key: 'fullName', width: 120 },
  { title: '筛选对象', dataIndex: 'filterInfo', key: 'filterInfo', width: 60, align: 'center' },
  { title: '默认值', dataIndex: 'defaultValue', key: 'defaultValue', width: 120 },
  { title: '操作', dataIndex: 'action', key: 'action', width: 50, fixed: 'right' },
];

function init(data) {
  state.list = cloneDeep(data.filterList) || [];
  state.layout = cloneDeep(data.layout) || [];
  nextTick(() => {
    initSort();
  });
}
function initSort() {
  const searchTable: any = document.querySelector(`.filter-set-table .ant-table-tbody`);
  Sortablejs.create(searchTable, {
    handle: '.drag-handler',
    animation: 150,
    easing: 'cubic-bezier(1, 0, 0, 1)',
    onStart: () => {},
    onEnd: ({ newIndex, oldIndex }: any) => {
      const currRow = state.list.splice(oldIndex - 1, 1)[0];
      state.list.splice(newIndex - 1, 0, currRow);
    },
  });
}
function handleAdd() {
  const item = {
    id: buildBitUUID(),
    fullName: '',
    filterInfo: [],
    sourceType: 2,
    defaultValue: '',
  };
  state.list.push(item);
}
function handleDel(index) {
  state.list.splice(index, 1);
}
function openFilterSet(record, rowIndex) {
  openFilterSetModal(true, { layout: state.layout, rowIndex, filterInfo: record.filterInfo });
}
function onFilterSetChange(data, rowIndex) {
  state.list[rowIndex].filterInfo = data;
}
function handleSubmit() {
  if (!state.list.length) return createMessage.warning('请添加筛选项');
  for (let i = 0; i < state.list.length; i++) {
    const element = state.list[i];
    if (!element.fullName) return createMessage.warning('名称不能为空');
    if (!element.filterInfo) return createMessage.warning('请配置筛选对象');
  }
  emit('change', state.list);
  nextTick(() => closeModal());
}
</script>
<template>
  <BasicModal v-bind="$attrs" width="800px" class="kingcmaioa-modal-portal" @register="registerModal" title="筛选器设置" @ok="handleSubmit" destroy-on-close>
    <a-table :data-source="state.list" :columns="columns" size="small" :pagination="false" row-key="id" :scroll="{ y: 478 }" class="filter-set-table">
      <template #bodyCell="{ column, record, index }">
        <template v-if="column.key === 'drag'">
          <i class="drag-handler icon-ym icon-ym-darg" title="点击拖动"></i>
        </template>
        <template v-if="column.key === 'fullName'">
          <kingcmaioa-i18n-input v-model:value="record.fullName" v-model:i18n="record.fullNameI18nCode" placeholder="请输入" allow-clear :maxlength="50" />
        </template>
        <template v-if="column.key === 'filterInfo'">
          <a-button @click="openFilterSet(record, index)">设置</a-button>
        </template>
        <template v-if="column.key === 'sourceType'">
          <kingcmaioa-select v-model:value="record.sourceType" placeholder="请选择" :options="sourceTypeOptions" class="!w-100px" />
        </template>
        <template v-if="column.key === 'defaultValue'">
          <a-input v-model:value="record.defaultValue" placeholder="请输入" allow-clear />
        </template>
        <template v-if="column.key === 'action'">
          <a-button class="action-btn" type="link" color="error" @click="handleDel(index)" size="small">删除</a-button>
        </template>
      </template>
    </a-table>
    <div class="table-add-action" @click="handleAdd()">
      <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">添加</a-button>
    </div>
    <FilterSetModal @register="registerFilterSet" @change="onFilterSetChange" />
  </BasicModal>
</template>

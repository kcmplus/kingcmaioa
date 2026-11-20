<script lang="ts" setup>
import { onMounted, ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { cloneDeep } from 'lodash-es';
import Sortablejs from 'sortablejs';
import { Grid as VxeGrid } from 'vxe-table';

import { $t } from '#/locales';

import FieldForm from './FieldForm.vue';

const props = defineProps({
  list: { type: Array as PropType<any[]>, default: () => [] },
});

const { createConfirm } = useMessage();
const [registerFieldForm, { openModal: openFieldFormModal }] = useModal();
const columns: any[] = [
  { title: '拖动', field: 'drag', align: 'center', width: 50, slots: { default: 'drag' } },
  { title: '字段名称', field: 'fieldName', width: 100 },
  { title: '映射字段', field: 'field', minWidth: 100 },
  { title: '操作', field: 'action', width: 70, slots: { default: 'action' } },
];
const key = ref(0);
const [registerTable] = useVxeTable({
  columns,
  immediate: false,
  showIndexColumn: false,
  rowKey: 'id',
  showTableSetting: false,
  pagination: false,
});

function addOrUpdateHandle(item?) {
  openFieldFormModal(true, { item, list: props.list });
}
function remove(index) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: `此操作删除该字段, 是否继续?`,
    onOk: () => {
      props.list.splice(index, 1);
    },
  });
}
function reload(type, item) {
  const data = cloneDeep(item);
  if (type == 'add') {
    props.list.push(data);
  } else {
    const index = props.list.findIndex((res: any) => res.id === data.id);
    if (index != -1) props.list[index] = data;
    key.value = Date.now();
  }
}
function initSort() {
  const table: any = document.querySelector(`.field-table tbody`);
  Sortablejs.create(table, {
    handle: '.drag-handler',
    animation: 150,
    easing: 'cubic-bezier(1, 0, 0, 1)',
    onStart: () => {},
    onEnd: ({ newIndex, oldIndex }: any) => {
      const currRow = props.list.splice(oldIndex, 1)[0];
      props.list.splice(newIndex, 0, currRow);
    },
  });
}

onMounted(() => {
  initSort();
});
</script>
<template>
  <div class="field-table-box">
    <div class="title">
      <span>字段列表 <BasicHelp text="设置接口返回字段" /> </span>
    </div>
    <BasicVxeTable class="list field-table" @register="registerTable" :data-source="list" :key="key" v-if="false">
      <template #drag>
        <i class="drag-handler icon-ym icon-ym-darg" title="点击拖动"></i>
      </template>
      <template #action="{ row, rowIndex }">
        <a-space :size="10">
          <i class="icon-ym icon-ym-btn-edit" @click="addOrUpdateHandle(row)"></i>
          <i class="icon-ym icon-ym-delete" @click="remove(rowIndex)"></i>
        </a-space>
      </template>
    </BasicVxeTable>
    <div class="list">
      <VxeGrid class="field-table" :data="list" :columns="columns" height="auto" :min-height="0">
        <template #drag>
          <i class="drag-handler icon-ym icon-ym-darg" title="点击拖动"></i>
        </template>
        <template #action="{ row, rowIndex }">
          <a-space :size="10">
            <i class="icon-ym icon-ym-btn-edit" @click="addOrUpdateHandle(row)"></i>
            <i class="icon-ym icon-ym-delete" @click="remove(rowIndex)"></i>
          </a-space>
        </template>
      </VxeGrid>
    </div>
    <div class="table-actions" @click="addOrUpdateHandle()">
      <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">{{ $t('common.addText') }}</a-button>
    </div>
    <FieldForm @register="registerFieldForm" @reload="reload" />
  </div>
</template>

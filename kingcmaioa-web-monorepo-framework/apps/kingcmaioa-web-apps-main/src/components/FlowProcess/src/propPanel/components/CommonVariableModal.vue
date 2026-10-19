<script lang="ts" setup>
import { ref } from 'vue';

import { BasicModal, useModal, useModalInner } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { $t } from '@vben/locales';

import { getVariableSelector } from '#/api/system/variate';

import FormulaFlowModal from './FormulaFlowModal.vue';

const emit = defineEmits(['confirm', 'register']);

const innerValue = ref([]);
const selectedMap = ref(new Map<number, Recordable>());
const [registerModal, { closeModal }] = useModalInner(init);
const [registerFormulaModal, { openModal: openFormulaModal }] = useModal();
const [registerTable, { reload, getDataSource, setSelectedRowKeys }] = useVxeTable({
  api: getVariableSelector,
  useSearchForm: true,
  columns: [
    { title: '参数名称', dataIndex: 'field', key: 'field', width: 200 },
    { title: '变量说明', dataIndex: 'description', key: 'description' },
  ],
  pagination: false,
  formConfig: {
    baseColProps: { span: 8 },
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
    width: 50,
    title: '操作',
    dataIndex: 'action',
  },
  rowSelection: { type: 'checkbox' },
  showTableSetting: false,
  immediate: false,
  afterFetch: (data) => {
    setTimeout(() => {
      const selectedKeys = data.filter((row) => selectedMap.value.has(row.id)).map((row) => row.id);
      setSelectedRowKeys(selectedKeys);
    }, 100);
  },
});
function init(data) {
  selectedMap.value.clear();
  if (data && data.length) {
    data.forEach((item) => selectedMap.value.set(item.id, item));
  }
  innerValue.value = data || [];
  reload();
}
function handleView(e) {
  openFormulaModal(true, { ...e, isPreview: true, isSystemParameter: true });
}
function handleSubmit() {
  emit('confirm', [...selectedMap.value.values()]);
  closeModal();
}
function handleSelectionChange({ keys, rows }: { keys: number[]; rows: Recordable[] }) {
  const prevSelectedIds = new Set(selectedMap.value.keys());
  const currentPageIds = new Set(getDataSource().map((r) => r.id));
  const currentSelectedIds = new Set(keys);
  const addedIds = [...currentSelectedIds].filter((id) => !prevSelectedIds.has(id));
  addedIds.forEach((id) => {
    const row = rows.find((r) => r.id === id);
    if (row) selectedMap.value.set(id, row);
  });
  const removedIds = [...currentPageIds].filter((id) => prevSelectedIds.has(id) && !currentSelectedIds.has(id));
  removedIds.forEach((id) => selectedMap.value.delete(id));
}
</script>
<template>
  <BasicModal @ok="handleSubmit" v-bind="$attrs" :width="800" @register="registerModal" title="选择公有变量" destroy-on-close class="kingcmaioa-list-modal">
    <BasicVxeTable @register="registerTable" @selection-change="handleSelectionChange">
      <template #action="{ record }">
        <a-button class="px-[5px]" type="link" @click.stop="handleView(record)"><i class="icon-ym icon-ym-report-icon-preview"></i></a-button>
      </template>
    </BasicVxeTable>
  </BasicModal>
  <FormulaFlowModal @register="registerFormulaModal" />
</template>

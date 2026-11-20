<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, nextTick, onMounted, reactive, ref, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicLeftTree } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { delDataTypeMapping, getDataTypeMappingList } from '#/api/systemData/dataTypeMapping';
import { inputComponents, ocrComponents, selectComponents, systemComponents } from '#/components/FormGenerator/src/helper/componentMap';
import { vModelIgnoreList } from '#/components/FormGenerator/src/helper/config';
import { $t } from '#/locales';

import Form from './Form.vue';

defineOptions({ name: 'DataCenterDataTypeMapping' });

const searchInfo = reactive({
  kingcmaioaKey: '',
});
const { createMessage } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();
const columns: BasicColumn[] = [
  { title: '基准数据类型', dataIndex: 'typeId', minWidth: 200 },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
];
const leftTreeRef = ref<Nullable<TreeActionType>>(null);
const [registerTable, { reload }] = useVxeTable({
  api: getDataTypeMappingList,
  columns,
  immediate: false,
  pagination: false,
  actionColumn: {
    width: 100,
    title: '操作',
    dataIndex: 'action',
  },
});

const getComponentOptions: any = computed(() => {
  const list = [...inputComponents, ...ocrComponents, ...selectComponents, ...systemComponents];
  return list
    .filter((o) => !['popupAttr', 'relationFormAttr', 'table', ...vModelIgnoreList].includes(o.__config__.kingcmaioaKey))
    .map((o) => ({ fullName: o.__config__.label, id: o.__config__.kingcmaioaKey, icon: o.__config__.tagIcon }));
});
const getTreeBindValue = computed(() => ({
  showToolbar: false,
  treeData: unref(getComponentOptions),
  onSelect: handleTreeSelect,
}));

async function initData() {
  nextTick(() => {
    unref(leftTreeRef)?.setSelectedKeys([unref(getComponentOptions)[0]?.id]);
    handleTreeSelect(unref(getComponentOptions)[0]?.id);
  });
}
function handleTreeSelect(id) {
  if (!id) return;
  searchInfo.kingcmaioaKey = id;
  reload();
}
function addOrUpdateHandle(id = '') {
  openFormModal(true, { id, kingcmaioaKey: searchInfo.kingcmaioaKey });
}
function handleDelete(id) {
  delDataTypeMapping(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function getTableActions(record): ActionItem[] {
  return [
    {
      label: $t('common.editText'),
      onClick: addOrUpdateHandle.bind(null, record.id),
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

onMounted(() => {
  initData();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-left">
      <BasicLeftTree title="控件类型" ref="leftTreeRef" v-bind="getTreeBindValue" />
    </div>
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable" :search-info="searchInfo">
          <template #headerTop>
            <div class="kingcmaioa-content-alert !pb-0">
              <a-alert message="给控件配置基准数据类型，当表单设计转模型时，默认取第一个基准数据类型。" show-icon type="warning" />
            </div>
          </template>
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">{{ $t('common.addText') }}</a-button>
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

<script lang="ts" setup>
import type { TreeActionType, TreeItem } from '@kingcmaioa/ui';
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { nextTick, onMounted, reactive, ref, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicLeftTree } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';
import { usePopup } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';
import { downloadByUrl } from '@kingcmaioa/utils';

import { DownOutlined } from '@ant-design/icons-vue';

import { copy, delDataset, exportData, getDatasetList } from '#/api/systemData/dataset';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';

import DesignForm from './DesignForm.vue';
import Form from './Form.vue';
import Log from './Log.vue';
import Preview from './Preview.vue';

defineOptions({ name: 'DataCenterDataset' });

const { createMessage } = useMessage();
const baseStore = useBaseStore();
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerDesignForm, { openPopup: openDesignFormPopup }] = usePopup();
const [registerPreview, { openPopup: openPreviewPopup }] = usePopup();
const [registerLog, { openPopup: openLogPopup }] = usePopup();
const columns: BasicColumn[] = [
  { title: '名称', dataIndex: 'fullName', minWidth: 200 },
  { title: '编码', dataIndex: 'enCode', minWidth: 200 },
  { title: '场景', dataIndex: 'returnType', width: 100 },
  { title: '类型', dataIndex: 'type', width: 100 },
  { title: '创建时间', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
];
const searchInfo = reactive({
  category: '',
});
const tableSetting = reactive({
  expand: false,
});
const leftTreeRef = ref<Nullable<TreeActionType>>(null);
const treeLoading = ref(false);
const treeData = ref<TreeItem[]>([]);
const [registerTable, { reload, setLoading, getForm }] = useVxeTable({
  api: getDatasetList,
  columns,
  immediate: false,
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
      {
        field: 'type',
        label: '类型',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
          options: [
            { fullName: 'SQL语句', id: 1 },
            { fullName: 'API接口', id: 2 },
            { fullName: '静态数据', id: 3 },
          ],
        },
      },
      {
        field: 'enabledMark',
        label: '状态',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
          options: [
            { fullName: '启用', id: 1 },
            { fullName: '禁用', id: 0 },
          ],
        },
      },
    ],
  },
  actionColumn: {
    width: 150,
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
      label: '设计',
      color: 'error',
      onClick: handleDesign.bind(null, record.id),
    },
  ];
}
function getDropDownActions(record): ActionItem[] {
  return [
    {
      label: $t('common.previewText'),
      onClick: handlePreview.bind(null, record),
    },
    {
      label: $t('common.copyText'),
      modelConfirm: {
        content: '您确定要复制该数据接口, 是否继续?',
        onOk: handleCopy.bind(null, record.id),
      },
    },
    {
      label: $t('common.exportText'),
      modelConfirm: {
        content: '您确定要导出该数据接口, 是否继续?',
        onOk: handleExport.bind(null, record.id),
      },
    },
    {
      label: '日志',
      onClick: handleLog.bind(null, record),
    },
    {
      label: $t('common.delText'),
      modelConfirm: {
        onOk: handleDelete.bind(null, record.id),
      },
    },
  ];
}
async function initData(isInit = false) {
  treeLoading.value = true;
  if (isInit) setLoading(true);
  treeData.value = (await baseStore.getDictionaryData('DataInterfaceType')) as any[];
  nextTick(() => {
    if (isInit) searchInfo.category = unref(treeData)[0]?.id;
    const leftTree = unref(leftTreeRef);
    leftTree?.setSelectedKeys([searchInfo.category]);
    if (isInit) searchInfo.category && reload();
    treeLoading.value = false;
  });
}
function reloadTree() {
  treeData.value = [];
  initData();
}
function handleTreeSelect(id) {
  if (!id || searchInfo.category === id) return;
  searchInfo.category = id;
  getForm().resetFields();
}
function handleAdd({ key }) {
  addOrUpdateHandle('', key);
}
function addOrUpdateHandle(id = '', type) {
  openFormModal(true, { id, ...searchInfo, type });
}
function handleDesign(id) {
  openDesignFormPopup(true, { id });
}
function handleFormConfirm(id, isAdd) {
  reload();
  nextTick(() => isAdd && handleDesign(id));
}
function handleDelete(id) {
  delDataset(id).then((res) => {
    createMessage.success(res.msg);
    baseStore.setDictionaryList();
    reload();
  });
}
function handlePreview(row) {
  const { id, enabledMark, tenantId, fullName } = row;
  if (enabledMark === 0) return createMessage.error('接口已被禁用，请先开启接口');
  openPreviewPopup(true, { id, tenantId, fullName, type: 'dataset' });
}
function handleCopy(id) {
  copy(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function handleExport(id) {
  exportData(id).then((res) => {
    downloadByUrl({ url: res.data.url });
  });
}
function handleLog(row) {
  const { id, fullName } = row;
  openLogPopup(true, { id, fullName });
}

onMounted(() => {
  initData(true);
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-left">
      <BasicLeftTree
        title="接口分类"
        ref="leftTreeRef"
        :tree-data="treeData"
        :loading="treeLoading"
        :show-search="false"
        @reload="reloadTree"
        @select="handleTreeSelect"
        show-toolbar />
    </div>
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable" :search-info="searchInfo" :table-setting="tableSetting">
          <template #tableTitle>
            <a-dropdown>
              <template #overlay>
                <a-menu @click="handleAdd">
                  <a-menu-item :key="1"><i class="icon-ym icon-ym-sql mr-[4px] text-[14px]"></i>SQL语句</a-menu-item>
                  <a-menu-item :key="2"><i class="icon-ym icon-ym-api mr-[4px] text-[14px]"></i>API接口</a-menu-item>
                  <a-menu-item :key="3"><i class="icon-ym icon-ym-static mr-[4px] text-[14px]"></i>静态数据</a-menu-item>
                </a-menu>
              </template>
              <a-button pre-icon="icon-ym icon-ym-btn-add" type="primary">{{ $t('common.addText') }}<DownOutlined /></a-button>
            </a-dropdown>
            <kingcmaioa-upload-btn url="/api/system/Dataset/Actions/Import" accept=".bds" @on-success="reload" />
          </template>
          <template #enabledMark="{ record }">
            <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">{{ record.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
          </template>
          <template #action="{ record }">
            <TableAction :actions="getTableActions(record)" :drop-down-actions="getDropDownActions(record)" />
          </template>
        </BasicVxeTable>
      </div>
    </div>
    <Form @register="registerForm" @reload="handleFormConfirm" />
    <DesignForm @register="registerDesignForm" @reload="reload" />
    <Preview @register="registerPreview" />
    <Log @register="registerLog" />
  </div>
</template>

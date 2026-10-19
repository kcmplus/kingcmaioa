<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { onMounted, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { usePopup } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { copy, delSendConfig, getSendConfigList } from '#/api/msgCenter/sendConfig';
import { getCategoryTree } from '#/api/system/businessCategory';
import { $t } from '#/locales';

import TestSend from './components/TestSend.vue';
import Detail from './Detail.vue';
import Form from './Form.vue';

defineOptions({ name: 'MsgCenterSendConfig' });
const colorList = reactive(['', '#C9D6F4', '#DAF5DD', '#FDE7DD', '#D1E8FF', '#DEECF4', '#FFF5F8', '#ECE5FF', '#E0E9FF']);
const { createMessage } = useMessage();
const columns: BasicColumn[] = [
  { title: '名称', dataIndex: 'fullName', width: 180 },
  { title: '编码', dataIndex: 'enCode', width: 150 },
  { title: '业务类别', dataIndex: 'category', width: 250 },
  { title: '接收渠道', dataIndex: 'messageType', minWidth: 375, slots: { default: 'messageType' } },
  {
    title: '模板类型',
    dataIndex: 'templateType',
    width: 100,
    customRender: ({ record }) => (record.templateType == '1' ? '系统模板' : '自定义模板'),
  },
  {
    title: '发送方式',
    dataIndex: 'sendType',
    width: 100,
    customRender: ({ record }) => (record.sendType == 0 ? '同步发送' : '异步发送'),
  },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
];
const [registerForm, { openPopup: openFormPopup }] = usePopup();
const [registerDetail, { openPopup: openDetailPopup }] = usePopup();
const [registerTestSend, { openPopup: openTestSendPopup }] = usePopup();
const [registerTable, { reload, getForm }] = useVxeTable({
  api: getSendConfigList,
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
      {
        field: 'category',
        label: '业务类别',
        component: 'TreeSelect',
        componentProps: {
          placeholder: '请选择',
          treeDefaultExpandAll: false,
        },
      },
      {
        field: 'templateType',
        label: '模板类型',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
          options: [
            { fullName: '系统模板', id: 1 },
            { fullName: '自定义模板', id: 0 },
          ],
        },
      },
      {
        field: 'sendType',
        label: '发送方式',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
          options: [
            { fullName: '同步发送', id: 0 },
            { fullName: '异步发送', id: 1 },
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
      disabled: record.templateType == 1,
      onClick: addOrUpdateHandle.bind(null, record.id),
    },
    {
      label: $t('common.delText'),
      color: 'error',
      disabled: record.templateType == 1,
      modelConfirm: {
        onOk: handleDelete.bind(null, record.id),
      },
    },
  ];
}
function getDropDownActions(record): ActionItem[] {
  return [
    {
      label: $t('common.copyText'),
      modelConfirm: {
        content: '您确定要复制该模板, 是否继续?',
        onOk: handleCopy.bind(null, record.id),
      },
    },
    {
      label: '测试发送',
      onClick: handleTestSend.bind(null, record.id),
    },
    {
      label: $t('common.detailText'),
      onClick: handleDetail.bind(null, record),
    },
  ];
}
function addOrUpdateHandle(id = '') {
  openFormPopup(true, { id });
}
function handleCopy(id) {
  copy(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function handleDetail(record) {
  openDetailPopup(true, { id: record.id, messageSourceName: record.messageSource });
}
function handleTestSend(id) {
  openTestSendPopup(true, { id });
}
function handleDelete(id) {
  delSendConfig(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function getBgColor(type) {
  return colorList[type || 0];
}
function init() {
  getCategoryTree().then((res) => {
    const messageSourceList = res.data.list || [];
    getForm().updateSchema([{ field: 'category', componentProps: { options: messageSourceList } }]);
  });
}

onMounted(() => init());
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable">
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">{{ $t('common.addText') }}</a-button>
          </template>
          <template #enabledMark="{ record }">
            <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">{{ record.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
          </template>
          <template #messageType="{ record }">
            <span class="my-span-tag" :style="{ background: getBgColor(item.type) }" v-for="(item, index) in record.messageType" :key="index">
              {{ item.fullName }}
            </span>
          </template>
          <template #action="{ record }">
            <TableAction :actions="getTableActions(record)" :drop-down-actions="getDropDownActions(record)" />
          </template>
        </BasicVxeTable>
      </div>
    </div>
    <Form @register="registerForm" @reload="reload" />
    <Detail @register="registerDetail" />
    <TestSend @register="registerTestSend" />
  </div>
</template>
<style lang="scss" scoped>
.my-span-tag {
  display: inline-block;
  height: 24px;
  padding: 0 8px;
  margin: 3px 8px 3px 0;
  font-size: 12px;
  line-height: 24px;
  color: #606266;
  white-space: nowrap;
  border-radius: 4px;
}
</style>

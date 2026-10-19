<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { onMounted } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { usePopup } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import dayjs from 'dayjs';

import { delMsgMonitor, emptyMsgMonitor, getMsgMonitorList, retry } from '#/api/msgCenter/msgMonitor';
import { getCategoryTree } from '#/api/system/businessCategory';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';

import Detail from './Detail.vue';
import SendRecord from './SendRecord.vue';

defineOptions({ name: 'MsgCenterMsgMonitor' });

const sendTypeMap = {
  0: { fullName: '发送成功', color: 'success' },
  1: { fullName: '发送失败', color: 'error' },
  2: { fullName: '正在发送', color: 'processing' },
};
const baseStore = useBaseStore();
const { createMessage, createConfirm } = useMessage();
const columns: BasicColumn[] = [
  { title: '接收渠道', dataIndex: 'messageType', width: 100 },
  { title: '业务类别', dataIndex: 'category', width: 250 },
  { title: '消息标题', dataIndex: 'title', minWidth: 200 },
  { title: '发送方式', dataIndex: 'sendType', width: 100, customRender: ({ record }) => (record.sendType == 1 ? '异步发送' : '同步发送') },
  { title: '发送人', dataIndex: 'sendUser', width: 150 },
  { title: '状态', dataIndex: 'status', width: 80, align: 'center', slots: { default: 'status' } },
  { title: '发送时间', dataIndex: 'sendTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
];
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerSendRecord, { openPopup: openSendRecord }] = usePopup();
const [registerTable, { reload, getSelectRows, clearSelectedRowKeys, getForm }] = useVxeTable({
  api: getMsgMonitorList,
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
        field: 'messageType',
        label: '接收渠道',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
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
        field: 'status',
        label: '状态',
        component: 'Select',
        componentProps: {
          options: [
            { id: 0, fullName: '发送成功' },
            { id: 1, fullName: '发送失败' },
            { id: 2, fullName: '正在发送' },
          ],
        },
      },
      {
        field: 'sendType',
        label: '发送方式',
        component: 'Select',
        componentProps: {
          options: [
            { id: 0, fullName: '同步发送' },
            { id: 1, fullName: '异步发送' },
          ],
        },
      },
      {
        field: 'pickerVal',
        label: '发送时间',
        component: 'DateRange',
        componentProps: {
          format: 'YYYY-MM-DD HH:mm:ss',
          showTime: { defaultValue: [dayjs('00:00:00', 'HH:mm:ss'), dayjs('23:59:59', 'HH:mm:ss')] },
          placeholder: ['开始时间', '结束时间'],
        },
      },
    ],
    fieldMapToTime: [['pickerVal', ['startTime', 'endTime']]],
  },
  actionColumn: {
    width: 120,
    title: '操作',
    dataIndex: 'action',
  },
  rowSelection: { type: 'checkbox' },
  clickToRowSelect: false,
});

function getTableActions(record): ActionItem[] {
  return [
    {
      label: $t('common.delText'),
      color: 'error',
      onClick: handleDel.bind(null, record.id),
    },
  ];
}
function getDropDownActions(record): ActionItem[] {
  return [
    {
      label: $t('common.detailText'),
      onClick: handleDetail.bind(null, record.id),
    },
    {
      ifShow: record.status == 1,
      label: '重发',
      onClick: handleRetry.bind(null, record.id),
    },
    {
      label: '发送记录',
      onClick: handleSendRecord.bind(null, record),
    },
  ];
}
function handleRetry(id) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '您确定要重新发送吗, 是否继续?',
    onOk: () => {
      retry(id).then((res) => {
        createMessage.success(res.msg);
        reload();
      });
    },
  });
}
function handleSendRecord(record) {
  openSendRecord(true, { id: record.id });
}
function handleDel(id?) {
  const handleMsgDelete = (ids, type?: number) => {
    createConfirm({
      iconType: 'warning',
      title: $t('common.tipTitle'),
      content: type == 1 ? $t('common.delTip') : $t('common.batchDelTip'),
      onOk: () => {
        delMsgMonitor({ ids }).then((res) => {
          createMessage.success(res.msg);
          clearSelectedRowKeys();
          reload();
        });
      },
    });
  };
  if (id) {
    handleMsgDelete([id], 1);
  } else {
    const selectData = getSelectRows() || [];
    if (!selectData.length) return createMessage.error($t('common.selectDataTip'));
    const ids = selectData.map((item) => item.id);
    handleMsgDelete(ids);
  }
}
function handleDelAll() {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '您确定要清空全部数据吗, 是否继续?',
    onOk: () => {
      emptyMsgMonitor().then((res) => {
        createMessage.success(res.msg);
        reload();
      });
    },
  });
}
function handleDetail(id) {
  openFormModal(true, { id });
}
async function init() {
  const messageTypeList = (await baseStore.getDictionaryData('msgSendType')) as any[];
  messageTypeList.map((o) => (o.id = o.enCode));
  getCategoryTree().then((res) => {
    const messageSourceList = res.data.list || [];
    getForm().updateSchema([
      { field: 'messageType', componentProps: { options: messageTypeList } },
      { field: 'category', componentProps: { options: messageSourceList } },
    ]);
  });
}

onMounted(() => {
  init();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable">
          <template #tableTitle>
            <a-button type="error" pre-icon="icon-ym icon-ym-btn-clearn" @click="handleDel()">{{ $t('common.delText') }}</a-button>
            <a-button type="link" danger @click="handleDelAll">一键清空</a-button>
          </template>
          <template #status="{ record }">
            <a-tag :color="sendTypeMap[record.status || 0]?.color">
              {{ sendTypeMap[record.status || 0]?.fullName }}
            </a-tag>
          </template>
          <template #action="{ record }">
            <TableAction :actions="getTableActions(record)" :drop-down-actions="getDropDownActions(record)" />
          </template>
        </BasicVxeTable>
      </div>
    </div>
    <Detail @register="registerForm" @reload="reload" />
    <SendRecord @register="registerSendRecord" />
  </div>
</template>

<script lang="ts" setup>
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { useMessage } from '@kingcmaioa/hooks';
import { usePopup } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import {
  copyBizTodoRule,
  delBizTodoRule,
  getBizTodoRuleList,
  previewBizTodoRule,
  testSendBizTodoRule,
  updateBizTodoRuleState,
} from '#/api/system/bizTodo';
import { $t } from '#/locales';

import Form from './Form.vue';

defineOptions({ name: 'SystemBizTodo' });

const { createMessage, createConfirm } = useMessage();

function formatScan(record: any) {
  const time = record.lastScanTime || '-';
  const count = record.lastScanCount;
  if (count == null) return time;
  return `${time}（发送 ${count} 条）`;
}

function formatNotifyMode(record: any) {
  const m = Number(record.notifyMode) || 1;
  if (m === 3) return '站内+站外';
  if (m === 2) return '站外';
  return '站内';
}

const columns: BasicColumn[] = [
  { title: '规则名称', dataIndex: 'fullName', minWidth: 160 },
  { title: '标签', dataIndex: 'tag', width: 120 },
  { title: '表单', dataIndex: 'formName', minWidth: 160 },
  {
    title: '临期(高/中/低)',
    dataIndex: 'risk',
    width: 140,
    customRender: ({ record }) => `${record.riskHigh ?? '-'}/${record.riskMid ?? '-'}/${record.riskLow ?? '-'}`,
  },
  {
    title: '消息类型',
    dataIndex: 'notifyMode',
    width: 110,
    align: 'center',
    customRender: ({ record }) => formatNotifyMode(record),
  },
  { title: '通知配置', dataIndex: 'notifySendName', minWidth: 140 },
  {
    title: '弹窗',
    dataIndex: 'popupEnabled',
    width: 70,
    align: 'center',
    customRender: ({ record }) => (record.popupEnabled === 1 ? '开' : '关'),
  },
  { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 90, align: 'center', slots: { default: 'enabledMark' } },
  {
    title: '最近扫描',
    dataIndex: 'lastScanTime',
    minWidth: 200,
    helpMessage: '定时任务按「每日发送时刻」扫描后的结果：最近一次扫描时间与成功发送条数。可用「测试发送」立即验证。',
    customRender: ({ record }) => formatScan(record),
  },
];

const [registerForm, { openPopup: openFormPopup }] = usePopup();
const [registerTable, { reload }] = useVxeTable({
  api: getBizTodoRuleList,
  columns,
  useSearchForm: true,
  formConfig: {
    schemas: [
      {
        field: 'keyword',
        label: $t('common.keyword'),
        component: 'Input',
        componentProps: { placeholder: $t('common.enterKeyword'), submitOnPressEnter: true },
      },
      {
        field: 'enabledMark',
        label: '状态',
        component: 'Select',
        componentProps: {
          placeholder: '请选择',
          options: [
            { fullName: '启用', id: 1 },
            { fullName: '停用', id: 0 },
          ],
        },
      },
    ],
  },
  actionColumn: {
    width: 280,
    title: '操作',
    dataIndex: 'action',
  },
});

function handleAdd() {
  openFormPopup(true, { id: '' });
}
function handleEdit(record) {
  openFormPopup(true, { id: record.id });
}
function handleDelete(record) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: $t('common.delTip'),
    onOk: () =>
      delBizTodoRule(record.id).then((res: any) => {
        createMessage.success(res?.msg || $t('common.delSuccessText'));
        reload();
      }),
  });
}
function handleCopy(record) {
  copyBizTodoRule(record.id).then((res: any) => {
    createMessage.success(res?.msg || '复制成功');
    reload();
  });
}
function handleState(record, checked: boolean) {
  const enabledMark = checked ? 1 : 0;
  updateBizTodoRuleState(record.id, enabledMark).then((res: any) => {
    record.enabledMark = enabledMark;
    createMessage.success(res?.msg || $t('common.updateSuccessText'));
  });
}
function handlePreview(record) {
  previewBizTodoRule(record.id).then((res: any) => {
    const list = res?.data?.list || res?.list || [];
    createMessage.info(`命中 ${list.length} 条`);
  });
}
function handleTestSend(record) {
  createConfirm({
    iconType: 'warning',
    title: '测试发送',
    content: '将按当前规则命中数据立即发送消息（忽略每日发送时刻），是否继续？',
    onOk: () =>
      testSendBizTodoRule(record.id).then((res: any) => {
        const sent = res?.data?.sent ?? res?.sent ?? 0;
        createMessage.success(res?.msg || `已发送 ${sent} 条`);
        reload();
      }),
  });
}
function getTableActions(record): ActionItem[] {
  return [
    { label: $t('common.editText'), onClick: () => handleEdit(record) },
    { label: '预览', onClick: () => handlePreview(record) },
    { label: '测试发送', onClick: () => handleTestSend(record) },
    { label: '复制', onClick: () => handleCopy(record) },
    { label: $t('common.delText'), color: 'error', onClick: () => handleDelete(record) },
  ];
}
</script>

<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable">
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="handleAdd">{{ $t('common.addText') }}</a-button>
          </template>
          <template #enabledMark="{ record }">
            <a-switch :checked="record.enabledMark === 1" @change="(checked) => handleState(record, !!checked)" />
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

<script lang="ts" setup>
import type { BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { nextTick, reactive } from 'vue';

import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import dayjs from 'dayjs';

import { getSendRecordList } from '#/api/msgCenter/msgMonitor';

const [registerPopup] = usePopupInner(init);
const columns: BasicColumn[] = [
  { title: '发送时间', dataIndex: 'sendTime', width: 200, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '接收人', dataIndex: 'receiveUser', width: 200 },
  { title: '发起结果', dataIndex: 'status', width: 100, align: 'center', slots: { default: 'sendResult' } },
  { title: '发送说明', dataIndex: 'description', minWidth: 200 },
];
const getSearchInfo = reactive({
  id: '',
});

const [registerTable, { getForm }] = useVxeTable({
  api: getSendRecordList,
  useSearchForm: true,
  formConfig: {
    schemas: [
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
      {
        field: 'status',
        label: '发送结果',
        component: 'Select',
        componentProps: {
          options: [
            { id: 0, fullName: '成功' },
            { id: 1, fullName: '失败' },
          ],
        },
      },
    ],
    fieldMapToTime: [['pickerVal', ['startTime', 'endTime']]],
  },
  immediate: false,
  tableSetting: { setting: false, redo: false },
  showTableSetting: false,
  clickToRowSelect: false,
});

function init(data: any) {
  getSearchInfo.id = data.id || '';
  nextTick(() => {
    getForm().resetFields();
  });
}
</script>
<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" title="发送记录" class="full-popup">
    <BasicVxeTable :columns="columns" @register="registerTable" :search-info="getSearchInfo">
      <template #sendResult="{ record }">
        <a-tag :color="record.status == 1 ? 'error' : 'success'">{{ record.status == 1 ? '失败' : '成功' }}</a-tag>
      </template>
    </BasicVxeTable>
  </BasicPopup>
</template>

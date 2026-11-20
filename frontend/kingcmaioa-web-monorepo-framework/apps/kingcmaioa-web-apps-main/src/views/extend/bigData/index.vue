<script lang="ts" setup>
import type { BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { createBigData, getBigDataList } from '#/api/extend/bigData';
import { $t } from '#/locales';

defineOptions({ name: 'ExtendBigData' });

const { createMessage, createConfirm } = useMessage();
const loading = ref(false);

const columns: BasicColumn[] = [
  {
    title: '编码',
    dataIndex: 'enCode',
  },
  {
    title: '名称',
    dataIndex: 'fullName',
  },
  {
    title: '创建时间',
    dataIndex: 'creatorTime',
    format: 'date|YYYY-MM-DD HH:mm:ss',
  },
];
const [registerTable, { reload }] = useVxeTable({
  api: getBigDataList,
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
    ],
  },
});
function addOrUpdateHandle() {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '您确定要创建10000条数据吗, 是否继续?',
    onOk: () => {
      loading.value = true;
      createBigData()
        .then((res) => {
          createMessage.success(res.msg);
          loading.value = false;
          reload();
        })
        .catch(() => {
          loading.value = false;
        });
    },
  });
}
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content">
        <BasicVxeTable @register="registerTable">
          <template #tableTitle>
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()" :loading="loading">{{ $t('common.addText') }}</a-button>
          </template>
        </BasicVxeTable>
      </div>
    </div>
  </div>
</template>

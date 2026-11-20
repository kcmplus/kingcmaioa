<script lang="ts" setup>
import type { BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { getSysVariableList } from '#/api/system/variate';
import { $t } from '#/locales';

const columns: BasicColumn[] = [
  { title: '名称', dataIndex: 'field', width: 300 },
  { title: '描述', dataIndex: 'description', minWidth: 200 },
];
const [registerTable] = useVxeTable({
  api: getSysVariableList,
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
  showTableSetting: false,
  pagination: false,
});
</script>
<template>
  <div class="relative flex h-full flex-col">
    <div class="kingcmaioa-content-wrapper">
      <div class="kingcmaioa-content-wrapper-center">
        <div class="kingcmaioa-content-wrapper-content">
          <BasicVxeTable @register="registerTable" />
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { computed, reactive, watch } from 'vue';

import { buildUUID } from '@kingcmaioa/utils';

const props = defineProps<{
  modelValue: Array<Record<string, any>>;
  tabHeight?: string;
  title?: string;
}>();

const emit = defineEmits(['update:modelValue', 'change']);

const fieldTypeOptions = [
  { fullName: '字符串', id: 'varchar' },
  { fullName: '整型', id: 'int' },
  { fullName: '日期时间', id: 'datetime' },
  { fullName: '浮点', id: 'decimal' },
];
const tableHeight = computed(() => {
  return props.tabHeight || '260px';
});

const formState = reactive({
  tableData: props.modelValue ? [...props.modelValue] : [],
});

watch(
  () => props.modelValue,
  (newVal) => {
    formState.tableData = newVal ? [...newVal] : [];
  },
  { deep: true },
);

function getField() {
  if (!formState.tableData?.length) return 'field_1';
  let maxNumber = 0;
  const regex = /field_(\d+)/;
  formState.tableData.forEach((o) => {
    const match: any = ((o.field as string) || '').match(regex);
    if (match) {
      const num = Number.parseInt(match[1]);
      if (num > maxNumber) maxNumber = num;
    }
  });
  return `field_${maxNumber + 1}`;
}
function handleAdd() {
  const newItem = {
    fieldType: 'varchar',
    field: getField(),
    fieldName: '',
    id: buildUUID(),
  };
  formState.tableData.push(newItem);
  emit('update:modelValue', formState.tableData);
  emit('change', { list: formState.tableData });
}

function handleDel(index: number) {
  formState.tableData.splice(index, 1);
  emit('update:modelValue', formState.tableData);
  emit('change', { list: formState.tableData });
}

function handleUpdateList(column, record, index) {
  emit('update:modelValue', formState.tableData);
  emit('change', { column, record, index, list: formState.tableData });
}
</script>

<template>
  <div class="flow-process-flow-setting-body">
    <div class="flow-process-flow-setting-title">
      <div class="title">{{ title }}</div>
      <span class="variable link-text mb-[10px]" @click="handleAdd"> <i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>新增字段 </span>
    </div>
    <slot name="alertContext"></slot>
    <a-table
      :data-source="formState.tableData"
      :columns="[
        { title: '字段名称', dataIndex: 'fieldName', key: 'fieldName', width: 280 },
        { title: '字段key', dataIndex: 'field', key: 'field', width: 250 },
        { title: '字段类型', dataIndex: 'fieldType', key: 'fieldType', width: 220 },
        { title: '操作', dataIndex: 'action', key: 'action', width: 50, align: 'center' },
      ]"
      size="small"
      :pagination="false"
      class="decision-flow-table mt-[10px]"
      :style="{ height: tableHeight }">
      <template #bodyCell="{ column, record, index }">
        <template v-if="column.key === 'fieldType'">
          <kingcmaioa-select v-model:value="record.fieldType" :options="fieldTypeOptions" @change="handleUpdateList(column, record, index)" />
        </template>
        <template v-else-if="column.key === 'field'">
          <a-input v-model:value="record.field" placeholder="请输入" @change="handleUpdateList(column, record, index)" />
        </template>
        <template v-else-if="column.key === 'fieldName'">
          <kingcmaioa-input v-model:value="record.fieldName" placeholder="请输入" @change="handleUpdateList(column, record, index)" />
        </template>
        <template v-else-if="column.key === 'action'">
          <a-button class="mb-[0]" type="link" danger @click="handleDel(index)">
            <i class="icon-ym icon-ym-app-delete"></i>
          </a-button>
        </template>
      </template>
    </a-table>
  </div>
</template>

<style lang="scss" scoped>
.flow-process-flow-setting-body {
  margin-bottom: 12px;

  .decision-flow-table {
    overflow-y: auto;
  }
}

.flow-process-flow-setting-title {
  display: flex;
  justify-content: space-between;

  .title {
    margin-bottom: 10px;
    font-weight: 600;
  }
}
</style>

<script lang="ts" setup>
import { computed } from 'vue';

import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { $t } from '#/locales';

import { dataTypeOptions } from '../helper';

const props = defineProps({
  list: { type: Array as any, default: () => [] },
  showHeader: { type: Boolean, default: true },
  showAddBtn: { type: Boolean, default: true },
  addBtnContent: { type: String, default: '' },
  addBtnIcon: { type: String, default: 'icon-ym icon-ym-btn-add' },
  showDeleteBtn: { type: Boolean, default: false },
  showHasPage: { type: Boolean, default: false },
  dataForm: { type: Object, default: () => {} },
});
const emit = defineEmits(['addParameter', 'hasPageChange', 'openDataEcho']);
const [registerTable] = useVxeTable({
  pagination: false,
  showTableSetting: false,
  immediate: false,
});
const columns = [
  { title: '参数名', dataIndex: 'field', key: 'field', minWidth: 150, slots: { default: 'field' } },
  { title: '参数类型', dataIndex: 'dataType', key: 'dataType', minWidth: 150, slots: { default: 'dataType' } },
  { title: '默认值', dataIndex: 'defaultValue', key: 'defaultValue', minWidth: 150, slots: { default: 'defaultValue' } },
  { title: '描述', dataIndex: 'description', key: 'description', minWidth: 150, slots: { default: 'description' } },
  { title: '必填', dataIndex: 'required', key: 'required', width: 70, slots: { default: 'required' } },
];
const action = { title: '操作', dataIndex: 'action', key: 'action', width: 50, slots: { default: 'action' } };

const getColumns = computed(() => [...columns, props.showDeleteBtn ? action : {}]);

function handleAddParameter() {
  emit('addParameter');
}
function handleHasPageChange(val) {
  emit('hasPageChange', val);
}
function handleDelete(rowIndex) {
  props.list.splice(rowIndex, 1);
}
function handleOpenDataEcho() {
  emit('openDataEcho');
}
</script>
<template>
  <div class="kingcmaioa-input-parameter-contain">
    <div class="header" v-if="showHeader">
      <span>服务入参</span>
      <div class="header-button-group">
        <div class="flex items-center" v-if="showHasPage">
          <kingcmaioa-switch class="mr-[8px]" v-model:value="dataForm.hasPage" @change="handleHasPageChange" />
          分页查询
        </div>
        <a-button type="link" pre-icon="icon-ym icon-ym-generator-menu" class="pr-[0]" @click="handleOpenDataEcho" v-if="showHasPage"> 数据回显 </a-button>
        <a-button type="link" :pre-icon="addBtnIcon" @click="handleAddParameter" v-if="showAddBtn">
          {{ addBtnContent }}
        </a-button>
      </div>
    </div>
    <BasicVxeTable class="parameter-table" @register="registerTable" :data-source="list" :columns="getColumns">
      <template #field="{ record }">
        <kingcmaioa-input v-model:value="record.field" placeholder="请输入" v-if="showDeleteBtn" />
        <template v-else>{{ record.field }}</template>
      </template>
      <template #dataType="{ record }">
        <template v-if="record.isSystem">{{ dataTypeOptions.find((o) => o.id == record.dataType)?.fullName || record.dataType }}</template>
        <kingcmaioa-select v-model:value="record.dataType" :options="dataTypeOptions" placeholder="请选择" @change="record.defaultValue = null" v-else />
      </template>
      <template #defaultValue="{ record }">
        <kingcmaioa-input-number v-model:value="record.defaultValue" placeholder="请输入" v-if="['decimal', 'int'].includes(record.dataType)" />
        <kingcmaioa-date-picker v-model:value="record.defaultValue" placeholder="请选择" format="YYYY-MM-DD HH:mm:ss" v-else-if="record.dataType == 'datetime'" />
        <kingcmaioa-input v-model:value="record.defaultValue" placeholder="请输入" v-else />
      </template>
      <template #description="{ record }">
        <template v-if="record.isSystem">{{ record.description }}</template>
        <kingcmaioa-input v-model:value="record.description" placeholder="请输入" v-else />
      </template>
      <template #required="{ record }">
        <kingcmaioa-switch v-model:value="record.required" />
      </template>
      <template #action="{ record, rowIndex }">
        <a-button class="action-btn" size="small" type="link" color="error" @click="handleDelete(rowIndex)" v-if="!record.isSystem">
          {{ $t('common.delText') }}
        </a-button>
      </template>
    </BasicVxeTable>
  </div>
</template>
<style lang="scss" scoped>
.kingcmaioa-input-parameter-contain {
  flex-shrink: 0;
  width: 100%;
  overflow: hidden;

  .header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    width: 100%;
    height: 42px;
    padding-left: 10px;

    .header-button-group {
      display: flex;
      align-items: center;
    }
  }

  .parameter-table {
    height: 268px !important;
  }
}
</style>

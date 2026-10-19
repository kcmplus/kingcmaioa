<script lang="ts" setup>
import { nextTick, reactive, ref, watch } from 'vue';

import { buildUUID } from '@kingcmaioa/utils';

import HeaderContainer from './components/HeaderContainer.vue';

defineOptions({ inheritAttrs: false });
const props = defineProps(['formConf', 'type', 'startOptions', 'decisionNodeOptions', 'decisionFieldOptions', 'endOptions', 'updateKingcmaioaData']);
defineExpose({ initExceptionRule });
const globalParameterColumns = [
  { title: '执行结果', dataIndex: 'field', key: 'field', width: 250 },
  { title: '赋值给', dataIndex: 'fieldLabel', key: 'fieldLabel', width: 250 },
  { title: '出参字段', dataIndex: 'fieldValue', key: 'fieldValue', width: 220 },
  { title: '操作', dataIndex: 'action', key: 'action', width: 50, align: 'center' },
];
watch(
  () => props.formConf,
  () => props.updateKingcmaioaData(),
  { deep: true, immediate: true },
);

const state = reactive({
  activeKey: 1,
});
const endExceptionRuleRef = ref();
function handleDel(index) {
  props.formConf.endParameterList.splice(index, 1);
}
function handleAdd() {
  props.formConf.endParameterList.push({ field: '', id: buildUUID() });
}
function initExceptionRule() {
  nextTick(() => {
    endExceptionRuleRef.value?.init({
      decisionErrorRule: props.formConf.decisionErrorRule || [],
    });
  });
}
function onFieldChange(val, option, record) {
  record.fieldValue = val;
  record.fieldName = option?.fieldName;
}
function getEndOptions(record: any) {
  const list: any = [];
  props.endOptions?.length &&
    props.endOptions.forEach((item) => {
      if (!props.formConf.endParameterList?.some((i) => i.fieldValue === item.field && record.id !== i.id)) {
        list.push({
          ...item,
          id: item.field,
        });
      }
    });
  return list;
}
</script>
<template>
  <HeaderContainer :form-conf="formConf" :show-en-code="true" detailed />
  <a-tabs v-if="type === 4" v-model:active-key="state.activeKey" size="small" class="pane-tabs">
    <a-tab-pane :key="1" tab="基础设置" />
  </a-tabs>
  <div v-if="type === 4" class="decision-flow">
    <a-form :colon="false" :model="formConf" class="end-node-form" layout="vertical">
      <div v-show="state.activeKey === 1" class="!m-[10px]">
        <div>
          <span class="title">出参配置</span>
          <span class="variable link-text mt-[10px]" @click="handleAdd()"><i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>新增字段</span>
        </div>
        <a-alert message="请先在“流程设置”中，添加出参字段。" type="warning" class="w-full" />
        <a-table
          :data-source="formConf.endParameterList"
          :columns="globalParameterColumns"
          size="small"
          :pagination="false"
          class="decision-flow-table mt-[10px]">
          <template #bodyCell="{ column, record, index }">
            <template v-if="column.key === 'field'">
              <kingcmaioa-select
                class="!w-[120px]"
                v-model:value="record.field"
                :options="decisionFieldOptions"
                :field-names="{ options: 'children' }"
                show-search
                allow-clear />
            </template>
            <template v-if="column.key === 'fieldLabel'">
              <span>赋值给</span>
            </template>
            <template v-if="column.key === 'fieldValue'">
              <kingcmaioa-select
                class="!w-[120px]"
                v-model:value="record.fieldValue"
                :field-names="{ label: 'fieldName', value: 'field' }"
                :options="getEndOptions(record)"
                :disabled="record.disabled"
                allow-clear
                @change="(val, option) => onFieldChange(val, option, record)" />
            </template>
            <template v-if="column.key === 'action'">
              <a-button type="link" danger @click="handleDel(index)"><i class="icon-ym icon-ym-app-delete"></i></a-button>
            </template>
          </template>
        </a-table>
      </div>
    </a-form>
  </div>
  <a-alert v-else message="如果你需要在中途结束流程，请将需要结束流程的节点，连接到流程结束，并设置相应的流转条件。" type="warning" class="!m-[10px]" />
</template>
<style scoped lang="scss">
.end-node-form {
  display: flex;
  flex-flow: column;
  width: 100%;
  height: 100%;
  padding: 8px;
}
</style>

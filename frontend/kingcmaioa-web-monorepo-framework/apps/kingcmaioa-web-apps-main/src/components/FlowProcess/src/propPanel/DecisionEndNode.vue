<script lang="ts" setup>
import { computed, nextTick, ref, watch } from 'vue';

import { buildUUID } from '@kingcmaioa/utils';

import GlobalParameter from '#/views/onlineDev/flowEngine/components/GlobalParameter.vue';

import { divideRuleOptions } from '../helper/define';
import HeaderContainer from './components/HeaderContainer.vue';

defineOptions({ inheritAttrs: false });
const props = defineProps(['formConf', 'decisionFieldOptions', 'updateKingcmaioaData', 'updateBpmnProperties', 'updateAllDecisionMap', 'element']);
const emit = defineEmits(['updateDivideRule']);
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

watch(
  () => props.formConf.endParameterOption,
  () =>
    props.updateAllDecisionMap(
      props.element.id,
      props.formConf.endParameterOption?.map((o) => ({ fullName: o.fieldName || o.field, id: o.field })),
    ),
  { deep: true, immediate: true },
);

const getDivideRuleOptions = computed(() => {
  return divideRuleOptions.filter((o) => o.id != 'choose');
});
const endExceptionRuleRef = ref();
function handleDel(index) {
  props.formConf.endParameterList.splice(index, 1);
}
function initExceptionRule() {
  nextTick(() => {
    endExceptionRuleRef.value?.init({
      decisionErrorRule: props.formConf.decisionErrorRule || [],
    });
  });
}
function onGlobalParameterChange(e) {
  e.list.map((o) => {
    return { fieldValue: o.field };
  });
}
function handleAdd() {
  props.formConf.endParameterList.push({ field: '', id: buildUUID() });
}
function handleDivideRule() {
  emit('updateDivideRule', props.formConf.divideRule);
}
function onFieldChange(val, option, record) {
  record.fieldValue = val;
  record.fieldName = option?.fieldName;
}
function getEndOptions(record: any) {
  const list: any = [];
  props.formConf.endParameterOption?.length &&
    props.formConf.endParameterOption.forEach((item) => {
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
  <HeaderContainer :form-conf="formConf" @on-node-name-change="updateBpmnProperties('nodeName', $event)" />
  <div class="decision-flow">
    <a-form :colon="false" :model="formConf" class="config-content" layout="vertical">
      <a-form-item label="分流规则">
        <kingcmaioa-select v-model:value="formConf.divideRule" :options="getDivideRuleOptions" @change="handleDivideRule()" />
      </a-form-item>
      <a-form-item>
        <GlobalParameter
          @change="onGlobalParameterChange"
          title="自定义出参"
          tab-height="220px"
          v-model:model-value="formConf.endParameterOption"
          class="mt-[12px]" />
      </a-form-item>
      <a-form-item>
        <div>
          <span class="title">出参赋值</span>
          <span class="variable link-text mt-[10px]" @click="handleAdd()"><i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>新增字段</span>
        </div>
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
      </a-form-item>
    </a-form>
  </div>
</template>

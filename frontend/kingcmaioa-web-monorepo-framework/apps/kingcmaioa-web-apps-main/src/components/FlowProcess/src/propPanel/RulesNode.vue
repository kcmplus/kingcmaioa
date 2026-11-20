<script lang="ts" setup>
import { nextTick, reactive, ref, watch } from 'vue';

import { KingcmaioaSelect } from '@kingcmaioa/ui';

import ConditionMain from '#/components/ColumnDesign/src/components/ConditionMain.vue';

import HeaderContainer from './components/HeaderContainer.vue';
import ExceptionConfig from './ExceptionConfig.vue';

defineOptions({ inheritAttrs: false });
const props = defineProps([
  'formConf',
  'updateBpmnProperties',
  'updateKingcmaioaData',
  'startOptions',
  'decisionNodeOptions',
  'decisionFieldOptions',
  'globalOptions',
  'commonOptions',
]);
const options = [
  { id: 0, fullName: '通过' },
  { id: 1, fullName: '不通过' },
];
const conditionMainRef = ref();
watch(
  () => props.formConf,
  () => props.updateKingcmaioaData(props.formConf),
  { deep: true, immediate: true },
);

defineExpose({ initExceptionRule });
interface State {
  activeKey: number;
}
const exceptionRuleRef = ref();

const state = reactive<State>({
  activeKey: 1,
});

function initExceptionRule() {
  nextTick(() => {
    exceptionRuleRef.value?.init({
      decisionErrorRule: props.formConf.decisionErrorRule || [],
    });
    conditionMainRef.value?.init({
      conditionList: props.formConf.rulesConfig.conditions || [],
      matchLogic: props.formConf.rulesConfig.matchLogic,
      fieldOptions: [...(props.decisionFieldOptions || [])],
      fieldNames: 'children',
      fieldValueGlobalOptions: props.globalOptions, // 流程全局变量
      fieldValueCommonOptions: props.commonOptions, // 流程公有变量
      fieldValueNodeOptions: props.decisionNodeOptions, // 流程节点
    });
  });
}
function onExceptionConfirm(data) {
  props.formConf.decisionErrorRule = [...data.decisionErrorRule];
}
function onConditionConfirm(data) {
  props.formConf.rulesConfig.conditions = data.conditionList || [];
  props.formConf.rulesConfig.matchLogic = data.matchLogic || [];
}
</script>
<template>
  <HeaderContainer :form-conf="formConf" @on-node-name-change="updateBpmnProperties('nodeName', $event)" data="" />
  <a-tabs v-model:active-key="state.activeKey" size="small" class="pane-tabs">
    <a-tab-pane :key="1" tab="基础设置" />
    <a-tab-pane :key="2" tab="异常设置" />
  </a-tabs>
  <a-form :colon="false" :model="formConf" layout="vertical" class="condition-branch-body">
    <a-form-item v-show="state.activeKey === 1">
      <div class="counterign-cell">
        <span>当满足以下条件时，则该节点结果为</span>
        <KingcmaioaSelect class="ml-[8px] !w-[120px]" v-model:value="formConf.rulesConfig.resultType" :options="options" />
      </div>
      <ConditionMain
        :is-decision-flow="true"
        ref="conditionMainRef"
        class="mt-[12px]"
        bordered
        compact
        is-custom-field-value-type
        show-field-value-type
        @confirm="onConditionConfirm" />
    </a-form-item>
    <ExceptionConfig
      v-show="state.activeKey === 2"
      :start-field-options="startOptions"
      :decision-node-options="decisionNodeOptions"
      :field-options="decisionFieldOptions"
      :global-options="globalOptions"
      :common-options="commonOptions"
      ref="exceptionRuleRef"
      compact
      @confirm="onExceptionConfirm" />
  </a-form>
</template>

<style scoped lang="scss">
.condition-branch-body {
  display: flex;
  flex-flow: column;
  width: 100%;
  height: calc(100% - 50px);
  padding: 8px;
  margin-bottom: 8px;
  overflow: auto;

  .counterign-cell {
    display: flex;
    align-items: center;
    height: 32px;
    margin-right: 12px;
  }
}
</style>

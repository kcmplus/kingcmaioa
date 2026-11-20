<script lang="ts" setup>
import { nextTick, reactive, ref, watch } from 'vue';

import HeaderContainer from './components/HeaderContainer.vue';
import ExceptionConfig from './ExceptionConfig.vue';

defineOptions({ inheritAttrs: false });
const props = defineProps([
  'formConf',
  'updateBpmnProperties',
  'globalOptions',
  'commonOptions',
  'updateKingcmaioaData',
  'startOptions',
  'decisionNodeOptions',
  'decisionFieldOptions',
]);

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
  });
}
function onConditionConfirm(data) {
  props.formConf.decisionErrorRule = [...data.decisionErrorRule];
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
      <a-alert message="请添加流转节点，在连线上配置流转条件！" type="warning" class="!m-[10px]" />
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
      @confirm="onConditionConfirm" />
  </a-form>
</template>

<style scoped lang="scss">
.condition-branch-body {
  display: flex;
  flex-flow: column;
  width: 100%;
  height: calc(100% - 50px);
  padding: 8px;
}
</style>

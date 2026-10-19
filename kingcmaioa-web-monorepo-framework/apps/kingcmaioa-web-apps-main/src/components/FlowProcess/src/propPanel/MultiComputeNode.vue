<script lang="ts" setup>
import { nextTick, reactive, ref, watch } from 'vue';

import { CodemirrorEditor } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';

import FormulaModal from './components/FormulaFlowModal.vue';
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
const [registerFormulaModal, { openModal: openFormulaModal, closeModal: closeFormulaModal }] = useModal();
watch(
  () => props.formConf,
  () => props.updateKingcmaioaData(props.formConf),
  { deep: true, immediate: true },
);

defineExpose({ initExceptionRule });
interface State {
  activeKey: number;
  keywordMap: any;
  expression: string;
  editorKey: number;
}
const exceptionRuleRef = ref();

const state = reactive<State>({
  activeKey: 1,
  keywordMap: {},
  expression: '',
  editorKey: 0,
});

function initExceptionRule() {
  getGlobalParameter();
  getNodeParameter();
  getCommonParameter();
  nextTick(() => {
    exceptionRuleRef.value?.init({
      decisionErrorRule: props.formConf.decisionErrorRule || [],
    });
  });
}
function onConditionConfirm(data) {
  props.formConf.decisionErrorRule = [...data.decisionErrorRule];
}
function setMultiCompute() {
  openFormulaModal(true, {
    value: '',
    fieldsOptions: '',
    unShowForm: true,
    isGlobalParameter: true,
    isNodeParameter: true,
    globalParameter: props.globalOptions,
    commonParameter: props.commonOptions,
    nodeParameter: props.decisionNodeOptions,
    title: '设置计算规则',
    ...props.formConf.multiComputeConfig,
  });
}
function onFormulaConfirm(data) {
  props.formConf.multiComputeConfig = {
    ...data,
  };
  closeFormulaModal();
}

function updateKeywordMap(options, type) {
  for (const item of options) {
    state.keywordMap[item.id] = { name: item.fullName, type };
  }
  state.editorKey = Date.now();
}
// 获取全局变量
function getGlobalParameter() {
  updateKeywordMap(
    props.globalOptions.map((item: any) => ({ id: `${item.field}|4`, fullName: item.fullName })),
    4,
  );
}
// 获取决策节点
function getNodeParameter() {
  updateKeywordMap(
    props.decisionNodeOptions.map((item: any) => ({ id: `${item.id}|6`, fullName: item.fullName })),
    6,
  );
}
// 获取公有变量
function getCommonParameter() {
  updateKeywordMap(
    props.commonOptions.map((item: any) => ({ ...item, id: `${item.field}|5`, fullName: item.field })),
    5,
  );
}
function handleDel() {
  props.formConf.multiComputeConfig.expression = null;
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
      <a-button @click="() => setMultiCompute()">添加计算规则</a-button>
      <div class="mt-[12px] flex w-[100%]" v-if="formConf.multiComputeConfig.expression">
        <div class="code-mirror-editor">
          <CodemirrorEditor
            :keyword-map="state.keywordMap"
            :line-numbers="false"
            v-model="formConf.multiComputeConfig.expression"
            :readonly="true"
            :key="state.editorKey" />
        </div>
        <div class="del-button" @click="handleDel()">
          <i class="icon-ym icon-ym-app-delete"></i>
        </div>
      </div>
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
  <FormulaModal @register="registerFormulaModal" @confirm="onFormulaConfirm" />
</template>

<style scoped lang="scss">
.condition-branch-body {
  display: flex;
  flex-flow: column;
  width: 100%;
  height: calc(100% - 50px);
  padding: 8px;

  .code-mirror-editor {
    width: 430px;
    height: 28px;
    background: var(--border-color-base1);
    border-radius: 4px;
  }

  .del-button {
    display: flex;
    justify-content: center;
    width: 28px;
    height: 32px;

    :hover {
      color: var(--text-color-secondary);
      cursor: pointer;
    }
  }
}
</style>

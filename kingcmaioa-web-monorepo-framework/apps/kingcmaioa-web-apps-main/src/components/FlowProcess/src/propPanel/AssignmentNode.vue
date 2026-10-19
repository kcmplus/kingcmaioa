<script lang="ts" setup>
import { computed, nextTick, reactive, ref, watch } from 'vue';

import ConditionMain from '#/components/ColumnDesign/src/components/ConditionMain.vue';
import { decisionSourceTypeOptions } from '#/utils/define';

import HeaderContainer from './components/HeaderContainer.vue';
import ExceptionConfig from './ExceptionConfig.vue';

defineOptions({ inheritAttrs: false });
const props = defineProps([
  'formConf',
  'updateBpmnProperties',
  'updateKingcmaioaData',
  'startOptions',
  'globalOptions',
  'commonOptions',
  'decisionNodeOptions',
  'decisionFieldOptions',
]);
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

const getFieldOptions = computed(() => props.decisionFieldOptions.filter((o) => o.type != 6));

function initCondition() {
  props.formConf.assignmentConfig.forEach((group, index) => {
    conditionMainRef.value[index]?.init({
      conditionList: group.conditions || [],
      matchLogic: group.matchLogic,
      fieldOptions: [...(props.decisionFieldOptions || [])],
      fieldNames: 'children',
      fieldValueGlobalOptions: props.globalOptions,
      fieldValueCommonOptions: props.commonOptions,
      fieldValueNodeOptions: props.decisionNodeOptions,
    });
  });
}

function initExceptionRule() {
  nextTick(() => {
    exceptionRuleRef.value?.init({
      decisionErrorRule: props.formConf.decisionErrorRule || [],
    });
    initCondition();
  });
}

function onConditionConfirm(data, groupIndex) {
  props.formConf.assignmentConfig[groupIndex].conditions = data.conditionList || [];
  props.formConf.assignmentConfig[groupIndex].matchLogic = data.matchLogic || 'and';
}
function onExceptionConfirm(data) {
  props.formConf.decisionErrorRule = [...data.decisionErrorRule];
}
function addGroup() {
  props.formConf.assignmentConfig.push({ conditions: [], matchLogic: 'and', assignmentList: [{ field: '', fieldValueType: 2, fieldValue: '' }] });
  nextTick(() => initCondition());
}
function delRule(groupIndex) {
  props.formConf.assignmentConfig.splice(groupIndex, 1);
}
function addItem(groupIndex) {
  props.formConf.assignmentConfig[groupIndex].assignmentList.push({ field: '', fieldValue: '' });
}
function delItem(childIndex, groupIndex) {
  props.formConf.assignmentConfig[groupIndex].assignmentList.splice(childIndex, 1);
  if (!props.formConf.assignmentConfig[groupIndex].assignmentList.length) props.formConf.assignmentConfig.splice(groupIndex, 1);
}
function onFieldValueTypeChange(data) {
  data.fieldValue = '';
}
</script>
<template>
  <HeaderContainer :form-conf="formConf" @on-node-name-change="updateBpmnProperties('nodeName', $event)" data="" />
  <a-tabs v-model:active-key="state.activeKey" size="small" class="pane-tabs">
    <a-tab-pane :key="1" tab="基础设置" />
    <a-tab-pane :key="2" tab="异常设置" />
  </a-tabs>
  <a-form :colon="false" :model="formConf" layout="vertical" class="assignment-body condition-main">
    <a-form-item v-show="state.activeKey === 1">
      <span class="condition-top link-text inline-block" @click="addGroup()"> <i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>条件赋值 </span>
      <div class="condition-body">
        <div class="condition-group" v-for="(item, groupIndex) in formConf.assignmentConfig" :key="groupIndex">
          <div class="condition-group_header">
            <span class="condition-group_badge">{{ Number(groupIndex) + 1 }}</span>
            <i class="condition-group_remove icon-ym icon-ym-btn-delete" @click="delRule(groupIndex)"></i>
          </div>
          <div class="mb-[8px]">
            <div class="mb-[8px]">
              <span class="inline-block">当满足以下条件时，执行赋值</span>
            </div>
            <ConditionMain
              ref="conditionMainRef"
              :is-decision-flow="true"
              is-custom-field-value-type
              class="mt-[12px]"
              bordered
              compact
              show-field-value-type
              @confirm="(data) => onConditionConfirm(data, groupIndex)" />
          </div>
          <div class="mb-[8px]">
            <span class="inline-block">赋值设置</span>
          </div>
          <a-row :gutter="8" v-for="(child, childIndex) in item.assignmentList" :key="child" class="mb-[10px]">
            <a-col :span="8">
              <kingcmaioa-select v-model:value="child.field" :options="getFieldOptions" :field-names="{ options: 'children' }" show-search allow-clear />
            </a-col>
            <a-col :span="2" class="assignment-center">
              <span>设为</span>
            </a-col>
            <a-col :span="6">
              <kingcmaioa-select
                v-model:value="child.fieldValueType"
                :options="decisionSourceTypeOptions"
                :field-names="{ options: 'children' }"
                @change="onFieldValueTypeChange(child)"
                show-search
                allow-clear />
            </a-col>
            <a-col :span="6" v-if="child.fieldValueType === 4">
              <kingcmaioa-select v-model:value="child.fieldValue" :options="globalOptions" allow-clear />
            </a-col>
            <a-col :span="6" v-else-if="child.fieldValueType === 5">
              <kingcmaioa-select v-model:value="child.fieldValue" :options="commonOptions" allow-clear />
            </a-col>
            <a-col :span="6" v-else-if="child.fieldValueType === 6">
              <kingcmaioa-select v-model:value="child.fieldValue" :options="decisionNodeOptions" allow-clear />
            </a-col>
            <a-col :span="6" v-else>
              <a-input v-model:value="child.fieldValue" placeholder="请输入" allow-clear :disabled="child.disabled" />
            </a-col>
            <a-col :span="2" class="text-center">
              <i class="icon-ym icon-ym-btn-clearn" @click="delItem(childIndex, groupIndex)"></i>
            </a-col>
          </a-row>
          <span class="link-text inline-block" @click="addItem(groupIndex)"><i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>添加字段</span>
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
      @confirm="onExceptionConfirm" />
  </a-form>
</template>

<style lang="scss">
.assignment-body {
  display: flex;
  flex: 1 0 0;
  flex-flow: column;
  margin: 12px;
  overflow: auto;

  .condition-body {
    flex: 1 0 0;
    overflow: auto;
  }

  .condition-border {
    padding: 8px;
    border: 1px solid #d9d9d9;
    border-radius: 8px;
  }

  .condition-group {
    position: relative;
    padding: 16px;
    margin-top: 12px;
    background: #fff;
    border: 1px solid #d9d9d9;
    border-radius: 4px;

    &_header {
      position: relative;
      padding-left: 24px;
    }

    &_badge {
      position: absolute;
      top: -26px;
      left: 0;
      display: inline-flex;
      align-items: center;
      justify-content: center;
      width: 20px;
      height: 20px;
      font-size: 14px;
      line-height: 1;
      color: #fff;
      background: var(--primary-color);
      border: 1px solid;
      border-radius: 50%;
    }

    &_remove {
      position: absolute;
      top: -28px;
      right: 4px;
      display: inline-flex;
      align-items: center;
      justify-content: center;
      padding: 4px;
      font-size: 16px;
      line-height: 1;
      color: #eb8a8a;
      cursor: pointer;
    }

    .assignment-center {
      display: flex;
      align-items: center;
      text-align: center;
    }
  }
}
</style>

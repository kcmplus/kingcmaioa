<script lang="ts" setup>
import { nextTick, reactive, ref, toRefs, watch } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { isEmpty } from '@kingcmaioa/utils';

import { useDebounceFn } from '@vueuse/core';
import { cloneDeep } from 'lodash-es';

import ConditionMain from '#/components/ColumnDesign/src/components/ConditionMain.vue';

const props = defineProps({
  bordered: { type: Boolean, default: false },
  isSuperQuery: { type: Boolean, default: false },
  defaultAddEmpty: { type: Boolean, default: false },
  // 是否展示 值类型 下拉框
  showFieldValueType: { type: Boolean, default: false },
  valueFieldOptions: { type: Array, default: () => [] },
  compact: { type: Boolean, default: false },
  // 是否动态 值类型 options
  isCustomFieldValueType: { type: Boolean, default: false },
  decisionNodeOptions: { type: Array, default: () => [] },
  fieldOptions: { type: Array, default: () => [] },
  startNodeOptions: { type: Array, default: () => [] },
  commonOptions: { type: Array, default: () => [] },
  globalOptions: { type: Array, default: () => [] },
});
const emit = defineEmits(['confirm']);
interface State {
  decisionErrorRule: any[];
}

defineExpose({
  init,
  confirm,
  updateErrorRule,
});

const { createMessage } = useMessage();
const conditionMainRef = ref<any[]>([]);
const emptyChildItem = {
  field: '',
  symbol: '',
  kingcmaioaKey: '',
  fieldValueType: !props.showFieldValueType || props.isCustomFieldValueType ? 2 : 1,
  fieldValue: undefined,
  fieldValueKingcmaioaKey: '',
  cellKey: Date.now(),
};
const emptyItem = { logic: 'and', groups: [emptyChildItem] };

const state = reactive<State>({
  decisionErrorRule: [],
});
const { decisionErrorRule } = toRefs(state);
const onConfirm = useDebounceFn((data) => {
  emit('confirm', data);
}, 300);

watch(
  [() => state.decisionErrorRule],
  () => {
    props.compact && onConfirm({ decisionErrorRule: state.decisionErrorRule });
  },
  { deep: true },
);

function init(data) {
  updateErrorRule(data);
  initDecisionErrorRule(data);
  if (!state.decisionErrorRule.length && props.defaultAddEmpty) addGroup();
}
function initDecisionErrorRule(data) {
  data?.decisionErrorRule.forEach((group, index) => {
    nextTick(() => {
      conditionMainRef.value[index]?.init({
        conditionList: group.conditions || [],
        matchLogic: group.matchLogic,
        fieldOptions: [...(props.fieldOptions.filter((o: any) => o.type != 1) || [])],
        fieldNames: 'children',
        fieldValueGlobalOptions: props.globalOptions,
        fieldValueCommonOptions: props.commonOptions,
        fieldValueNodeOptions: props.decisionNodeOptions,
      });
    });
  });
}
function updateErrorRule(data) {
  state.decisionErrorRule = cloneDeep(data?.decisionErrorRule || []);
  onConfirm({ decisionErrorRule: state.decisionErrorRule });
}
function addGroup() {
  const newGroup = {
    conditions: cloneDeep([emptyItem]),
    way: 0,
    matchLogic: 'and',
  };
  state.decisionErrorRule.push(newGroup);
  const index = state.decisionErrorRule.length - 1;
  nextTick(() => {
    conditionMainRef.value[index]?.init({
      conditionList: newGroup.conditions,
      matchLogic: newGroup.matchLogic,
      fieldOptions: [...(props.fieldOptions.filter((o: any) => o.type != 1) || [])],
      fieldNames: 'children',
      fieldValueGlobalOptions: props.globalOptions,
      fieldValueCommonOptions: props.commonOptions,
      fieldValueNodeOptions: props.decisionNodeOptions,
    });
  });
}
function delRule(groupIndex) {
  state.decisionErrorRule.splice(groupIndex, 1);
}
function exist() {
  let isOk = true;
  for (let i = 0; i < state.decisionErrorRule.length; i++) {
    const e = state.decisionErrorRule[i];
    for (let j = 0; j < e.groups.length; j++) {
      const child = e.groups[j];
      if (!child.field) {
        createMessage.warning('条件字段不能为空');
        isOk = false;
        return;
      }
      if (!child.symbol) {
        createMessage.warning('条件符号不能为空');
        isOk = false;
        return;
      }
      if (!['notNull', 'null'].includes(child.symbol) && ((!child.fieldValue && child.fieldValue !== 0) || isEmpty(child.fieldValue))) {
        createMessage.warning('数据值不能为空');
        isOk = false;
        return;
      }
    }
  }
  return isOk;
}
function confirm() {
  if (!exist()) return false;
  return {
    errorRule: cloneDeep(state.decisionErrorRule),
  };
}
function onConditionConfirm(data, groupIndex) {
  state.decisionErrorRule[groupIndex].conditions = data.conditionList || [];
  state.decisionErrorRule[groupIndex].matchLogic = data.matchLogic || 'and';
}
</script>
<template>
  <div class="condition-main exception-main" :class="{ 'condition-main-bordered': bordered, 'condition-main-compact': compact }">
    <span class="condition-top link-text inline-block" @click="addGroup()" v-show="decisionErrorRule.length || !isSuperQuery">
      <i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>添加一组异常配置
    </span>
    <div class="condition-body">
      <div class="condition-group" v-for="(condition, groupIndex) in decisionErrorRule" :key="groupIndex">
        <div class="condition-group_header">
          <span class="condition-group_badge">{{ groupIndex + 1 }}</span>
          <i class="condition-group_remove icon-ym icon-ym-btn-delete" @click="delRule(groupIndex)"></i>
        </div>
        <div class="countersign-cell mb-[8px]">
          <span class="inline-block">当满足以下条件时，返回</span>
          <a-input-number v-model:value="condition.code" :min="1" :precision="0" class="!w-[70px]" />
          <span>异常描述</span>
          <a-input v-model:value="condition.msg" class="!w-[120px]" />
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
        <a-radio-group class="mt-[12px] block" v-model:value="condition.way">
          <a-radio :value="0">前置</a-radio>
          <a-radio :value="1">后置</a-radio>
        </a-radio-group>
      </div>
    </div>
  </div>
</template>

<style lang="scss">
.exception-main {
  display: flex;
  flex: 1 0 0;
  flex-flow: column;
  margin: 8px 0;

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
  }
}
</style>

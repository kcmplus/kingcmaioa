<script lang="ts" setup>
import { computed, reactive, toRefs, watch } from 'vue';

import { cloneDeep } from 'lodash-es';

const props = defineProps({
  modelValue: { type: Object, default: () => ({ matchLogic: 'and', conditionList: [] }) },
  fieldOptions: { type: Array, default: () => [] },
});

const emit = defineEmits(['update:modelValue']);

const logicOptions = [
  { id: 'and', fullName: '且' },
  { id: 'or', fullName: '或' },
];

const symbolOptions = [
  { id: '==', fullName: '等于' },
  { id: '<>', fullName: '不等于' },
  { id: 'like', fullName: '包含' },
  { id: 'notLike', fullName: '不包含' },
  { id: '>', fullName: '大于' },
  { id: '>=', fullName: '大于等于' },
  { id: '<', fullName: '小于' },
  { id: '<=', fullName: '小于等于' },
  { id: 'null', fullName: '为空' },
  { id: 'notNull', fullName: '不为空' },
];

const fieldValueTypeOptions = [{ id: 1, fullName: '自定义' }];

const emptyChild = () => ({
  field: undefined as string | undefined,
  symbol: '==',
  fieldValueType: 1,
  fieldValue: undefined as string | undefined,
});

const emptyGroup = () => ({
  logic: 'and',
  groups: [emptyChild()],
});

const state = reactive({
  matchLogic: 'and',
  conditionList: [] as any[],
});
const { matchLogic, conditionList } = toRefs(state);

const selectFieldOptions = computed(() =>
  (props.fieldOptions as any[]).map((f) => ({
    id: f.vModel,
    fullName: f.label || f.vModel,
  })),
);

let syncing = false;

watch(
  () => props.modelValue,
  (val) => {
    if (syncing) return;
    const v = val || {};
    state.matchLogic = v.matchLogic || 'and';
    state.conditionList = cloneDeep(v.conditionList || []);
  },
  { immediate: true, deep: true },
);

watch(
  [() => state.matchLogic, () => state.conditionList],
  () => {
    syncing = true;
    emit('update:modelValue', {
      matchLogic: state.matchLogic,
      conditionList: cloneDeep(state.conditionList),
    });
    Promise.resolve().then(() => {
      syncing = false;
    });
  },
  { deep: true },
);

function addGroup() {
  state.conditionList.push(emptyGroup());
}

function delGroup(index: number) {
  state.conditionList.splice(index, 1);
}

function addItem(index: number) {
  state.conditionList[index].groups.push(emptyChild());
}

function delItem(index: number, childIndex: number) {
  state.conditionList[index].groups.splice(childIndex, 1);
  if (!state.conditionList[index].groups.length) delGroup(index);
}

function needValue(symbol: string) {
  return !['null', 'notNull'].includes(symbol);
}
</script>

<template>
  <div class="condition-main biz-todo-condition-builder">
    <div class="mb-[10px]" v-if="conditionList.length">
      <a-radio-group v-model:value="matchLogic" button-style="solid" option-type="button" size="small">
        <a-radio-button v-for="o in logicOptions" :key="o.id" :value="o.id">{{ o.fullName }}</a-radio-button>
      </a-radio-group>
    </div>

    <div class="condition-item" v-for="(item, index) in conditionList" :key="index">
      <div class="condition-item-title">
        <div>条件组</div>
        <i class="icon-ym icon-ym-nav-close" @click="delGroup(index)"></i>
      </div>
      <div class="condition-item-content">
        <div class="condition-item-cap">
          以下条件全部执行：
          <a-radio-group v-model:value="item.logic" button-style="solid" option-type="button" size="small">
            <a-radio-button v-for="o in logicOptions" :key="o.id" :value="o.id">{{ o.fullName }}</a-radio-button>
          </a-radio-group>
        </div>
        <a-row :gutter="8" v-for="(child, childIndex) in item.groups" :key="`${index}-${childIndex}`" class="mb-[10px]">
          <a-col :span="6">
            <a-select
              v-model:value="child.field"
              allow-clear
              show-search
              placeholder="请选择"
              :options="selectFieldOptions"
              :field-names="{ label: 'fullName', value: 'id' }"
              style="width: 100%" />
          </a-col>
          <a-col :span="5">
            <a-select v-model:value="child.symbol" placeholder="运算符" :options="symbolOptions" :field-names="{ label: 'fullName', value: 'id' }" style="width: 100%" />
          </a-col>
          <a-col :span="4">
            <a-select
              v-model:value="child.fieldValueType"
              :options="fieldValueTypeOptions"
              :field-names="{ label: 'fullName', value: 'id' }"
              style="width: 100%" />
          </a-col>
          <a-col :span="8">
            <a-input v-if="needValue(child.symbol)" v-model:value="child.fieldValue" placeholder="请输入" allow-clear />
            <a-input v-else disabled placeholder="无需填写" />
          </a-col>
          <a-col :span="1" class="text-center">
            <i class="icon-ym icon-ym-btn-clearn text-[#ff4d4f] cursor-pointer" @click="delItem(index, childIndex)"></i>
          </a-col>
        </a-row>
        <span class="link-text inline-block" @click="addItem(index)">
          <i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>添加条件
        </span>
      </div>
    </div>

    <span class="link-text inline-block" @click="addGroup()">
      <i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>添加条件组
    </span>
  </div>
</template>

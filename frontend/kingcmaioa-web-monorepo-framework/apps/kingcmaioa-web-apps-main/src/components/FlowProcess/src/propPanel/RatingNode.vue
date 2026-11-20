<script lang="ts" setup>
import { nextTick, reactive, ref, watch } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { KingcmaioaInputNumber } from '@kingcmaioa/ui';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { buildUUID, cloneDeep } from '@kingcmaioa/utils';

import HeaderContainer from './components/HeaderContainer.vue';
import ExceptionConfig from './ExceptionConfig.vue';

defineOptions({ inheritAttrs: false });
const props = defineProps([
  'decisionNodeOptions',
  'formConf',
  'printTplOptions',
  'prevNodeList',
  'beforeNodeOptions',
  'funcOptions',
  'noticeOptions',
  'formFieldsOptions',
  'usedFormItems',
  'getFormFieldList',
  'initFormOperates',
  'updateKingcmaioaData',
  'nodeOptions',
  'flowState',
  'type',
  'updateFormFieldList',
  'updateBpmnProperties',
  'element',
  'bpmn',
  'data',
  'startOptions',
  'startParameterList',
  'endParameterList',
  'decisionFieldOptions',
  'globalOptions',
  'commonOptions',
]);

defineExpose({ initExceptionRule });
const [registerRatingModal, { openModal: openRatingModal, closeModal }] = useModal();
const { createMessage } = useMessage();
interface State {
  formConf: any;
  activeKey: number;
  open: boolean;
}

const fixedOptions = [
  { fullName: '自定义', id: 2 },
  { fullName: '全局变量', id: 4 },
  { fullName: '公有变量', id: 5 },
  { fullName: '节点', id: 6 },
];

const rangeSymbolOptions = [
  { id: '>=', fullName: '大于等于' },
  { id: '>', fullName: '大于' },
  { id: '==', fullName: '等于' },
  { id: '<=', fullName: '小于等于' },
  { id: '<', fullName: '小于' },
  { id: '<>', fullName: '不等于' },
  { id: 'between', fullName: '介于' },
];
const state = reactive<State>({
  activeKey: 1,
  open: false,
  formConf: {},
});
const exceptionRuleRef = ref();

watch(
  () => props.formConf,
  () => props.updateKingcmaioaData(props.formConf),
  { deep: true, immediate: true },
);

function onRemove(index, row) {
  if (row.scorecardsSettings?.length <= 2) {
    createMessage.error('评分条件至少存在一个条件设置');
    return;
  }
  const currentItem = row.scorecardsSettings[index];
  if (currentItem.presetSettings === 'contrarilyValue') return;
  row.scorecardsSettings.splice(index, 1);
  const contrarilyIndex = row.scorecardsSettings.findIndex((i) => i.presetSettings === 'contrarilyValue');
  if (contrarilyIndex !== -1 && contrarilyIndex !== row.scorecardsSettings.length - 1) {
    const [contrarily] = row.scorecardsSettings.splice(contrarilyIndex, 1);
    row.scorecardsSettings.push(contrarily);
  }
}
function onAdd(row) {
  const newItem = {
    fraction: '',
    fieldValueType: 2,
  };
  const insertIndex = row.scorecardsSettings.length - 1;
  const newSettings = [...row.scorecardsSettings];
  newSettings.splice(insertIndex, 0, newItem);
  const newData = state.formConf.ratingConfig.data.map((r) => (r.id === row.id ? { ...r, scorecardsSettings: newSettings } : r));
  state.formConf.ratingConfig.data = newData;
}
function onAddRating() {
  const newItem = {
    id: buildUUID(),
    name: '',
    weight: 100,
    scorecardsSettings: [
      {
        fraction: '', // 得分
        fieldValueType: 2,
        symbol: '',
        fieldValue: '',
      },
      {
        value1: '其余',
        fraction: '',
        fieldValueType: 2,
        presetSettings: 'contrarilyValue', // 其余
      },
    ],
    level: 0,
  };
  if (state.formConf.ratingConfig) {
    state.formConf.ratingConfig.data.push(newItem);
  } else {
    state.formConf.ratingConfig.data = [newItem];
  }
}
function onRemoveCell(row) {
  if (state.formConf.ratingConfig.data?.length) {
    state.formConf.ratingConfig.data = state.formConf.ratingConfig.data.filter((item) => item.id !== row.id);
  }
}
function setRating() {
  state.formConf.ratingConfig = cloneDeep(props.formConf.ratingConfig);
  openRatingModal(true);
}

function onConditionConfirm(data) {
  props.formConf.decisionErrorRule = [...data.decisionErrorRule];
}
function initExceptionRule() {
  nextTick(() => {
    exceptionRuleRef.value?.init({
      decisionErrorRule: props.formConf.decisionErrorRule || [],
    });
  });
}
function getParameterOptions(type) {
  if (type === 4) return props.globalOptions;
  if (type === 5) return props.commonOptions;
  return props.decisionNodeOptions;
}

function onSubmit() {
  let isError = false;
  if (state.formConf.ratingConfig) {
    const data = state.formConf.ratingConfig?.data;
    const compute = state.formConf.ratingConfig?.compute;
    if (!data.length) {
      isError = true;
      createMessage.error(`评分维度表不能为空`);
    }
    for (const row of data) {
      if (!row.name) {
        isError = true;
        createMessage.error(`请输入评分维度变量名`);
        break;
      }
      if (compute === 1 && (row.weight === undefined || row.weight === null)) {
        isError = true;
        createMessage.error(`请输入权重`);
        break;
      }
      for (const item of row.scorecardsSettings || []) {
        if (item.presetSettings === 'contrarilyValue') {
          if (item.fraction === null || item.fraction === undefined || item.fraction === '') {
            isError = true;
            createMessage.error(`请输入得分值`);
            break;
          }
          continue;
        }
        if (!item.symbol) {
          isError = true;
          createMessage.error(`请输入评分条件符号`);
          break;
        }
        if (item.symbol === 'between' ? !item.fieldValue || item.fieldValue.length !== 2 : item.fieldValue === '' || item.fieldValue === undefined) {
          isError = true;
          createMessage.error(`请输入评分条件值`);
          break;
        }
        if (!item.fieldValueType) {
          isError = true;
          createMessage.error(`请输入得分来源`);
          break;
        }

        if (item.fraction === null || item.fraction === undefined || item.fraction === '') {
          isError = true;
          createMessage.error(`请输入得分值`);
          break;
        }
      }
    }
  }
  if (isError) return;
  props.formConf.ratingConfig = state.formConf.ratingConfig;
  closeModal();
}

function handleChange(item) {
  if (item?.fieldValueType === 2) item.fraction = 0;
  item.fraction = '';
}

function handleSymbolChange(item) {
  item.fieldValue = '';
}
</script>

<template>
  <HeaderContainer :form-conf="formConf" @on-node-name-change="updateBpmnProperties('nodeName', $event)" />
  <a-tabs v-model:active-key="state.activeKey" size="small" class="pane-tabs">
    <a-tab-pane :key="1" tab="基础设置" />
    <a-tab-pane :key="2" tab="异常设置" />
  </a-tabs>
  <a-form :colon="false" :model="state.formConf" class="body" layout="vertical">
    <a-form-item v-show="state.activeKey === 1">
      <a-button @click="() => setRating()">评分表设置</a-button>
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
    <BasicModal :can-fullscreen="true" @ok="onSubmit" @register="registerRatingModal" title="评分表配置" :width="1100" class="body">
      <div class="rating-right-table">
        <div class="rating-right-table-content">
          <div class="rating-right-table-header">
            <div class="rating-table-title-top">
              <div class="rating-table-title">
                <a-button class="rating-table-button" type="link" @click="onAddRating()" pre-icon="icon-ym icon-ym-btn-add">添加评分纬度</a-button>
              </div>
              <a-radio-group class="mt-[6px] block" v-model:value="state.formConf.ratingConfig.compute">
                <a-radio :value="0">分数求和</a-radio>
                <a-radio :value="1">权重求和</a-radio>
              </a-radio-group>
            </div>
            <a-row class="rating-table-hearder">
              <a-col :span="4" class="cell">变量名</a-col>
              <a-col :span="4" class="cell" v-if="state.formConf.ratingConfig.compute === 1">权重</a-col>
              <a-col :span="6" class="cell"><span>评分条件设置</span></a-col>
              <a-col :span="6" class="cell">得分</a-col>
              <a-col :span="state.formConf.ratingConfig.compute === 1 ? 4 : 8" class="cell">操作</a-col>
            </a-row>
            <div class="rating-table-body">
              <a-row v-for="row in state.formConf.ratingConfig?.data" :key="row.id" class="rating-table-row">
                <a-col :span="4" class="item-cell">
                  <kingcmaioa-select v-model:value="row.name" :field-names="{ options: 'children' }" :options="decisionFieldOptions" />
                </a-col>
                <a-col :span="4" class="item-cell" v-if="state.formConf.ratingConfig.compute === 1">
                  <KingcmaioaInputNumber max="100" min="0" v-model:value="row.weight" />
                  <span class="ml-[8px]">%</span>
                </a-col>
                <a-col :span="6" class="list">
                  <div v-for="item in row.scorecardsSettings" :key="item" class="item-cell-in">
                    <div v-if="item.presetSettings === 'contrarilyValue'" class="other">其余</div>
                    <template v-else>
                      <kingcmaioa-select
                        class="mr-[8px]"
                        v-model:value="item.symbol"
                        @change="() => handleSymbolChange(item)"
                        :options="rangeSymbolOptions"
                        :dropdown-match-select-width="false" />
                      <kingcmaioa-number-range
                        v-model:value="item.fieldValue"
                        :precision="item.precision"
                        :disabled="item.disabled"
                        v-if="item.symbol == 'between'" />
                      <KingcmaioaInputNumber v-model:value="item.fieldValue" :precision="item.precision" :disabled="item.disabled" placeholder="请输入" v-else />
                    </template>
                  </div>
                </a-col>
                <a-col :span="6" class="list">
                  <div v-for="(item, index) in row.scorecardsSettings" :key="item" class="item-cell-in">
                    <kingcmaioa-select style="max-width: 100px" v-model:value="item.fieldValueType" :options="fixedOptions" @change="() => handleChange(item)" />
                    <div class="cell-context">
                      <KingcmaioaInputNumber v-if="item.fieldValueType === 2" v-model:value="item.fraction" placeholder="请输入" />
                      <kingcmaioa-select
                        style="width: 100%"
                        v-else
                        v-model:value="item.fraction"
                        :options="getParameterOptions(item.fieldValueType)"
                        show-search
                        allow-clear />
                    </div>
                    <a-button
                      v-if="item.presetSettings === 'contrarilyValue'"
                      type="link"
                      class="ym-custom ym-custom-plus-circle button-icon"
                      @click="onAdd(row)" />
                    <a-button
                      danger
                      v-else-if="index !== row.scorecardsSettings.length - 1 && row.scorecardsSettings.length > 2"
                      type="link"
                      class="ym-custom ym-custom-minus-circle button-icon"
                      @click="onRemove(index, row)" />
                  </div>
                </a-col>
                <a-col :span="state.formConf.ratingConfig.compute === 1 ? 4 : 8" class="item-cell">
                  <a-button type="link" @click="onRemoveCell(row)">移除</a-button>
                </a-col>
              </a-row>
            </div>
          </div>
        </div>
      </div>
    </BasicModal>
  </a-form>
</template>

<style scoped lang="scss">
.body {
  display: flex;
  flex-flow: column;
  width: 100%;
  height: calc(100% - 50px);
  padding: 8px;

  .divider {
    height: 100%;
    margin: 0;
  }

  .actions {
    padding: 8px;

    button {
      margin-right: 6px;
      font-size: 12px;
      color: var(--primary-color);
      cursor: pointer;
      background: none;
      border: none;
    }
  }

  .rating-right-table {
    width: 100%;
    height: calc(100% - 15px);
    overflow: auto;

    ::-webkit-scrollbar {
      width: 4px;
      height: 4px;
    }

    .rating-right-table-content {
      width: 100%;
      height: 100%;
      padding: 10px;
      overflow: auto;

      .rating-right-table-header {
        display: inline-block;
        width: 100%;
        height: 100%;
      }
    }

    .rating-table-title-top {
      display: flex;
      justify-content: space-between;

      .rating-table-title {
        display: flex;
        align-items: center;
        justify-content: space-between;
        font-weight: bold;

        .rating-table-button {
          padding: 0 !important;
        }
      }

      .rating-table-bottom {
        display: flex;
        align-items: center;
        justify-content: space-between;
        font-size: 12px;
      }
    }

    .rating-table-hearder {
      display: flex;
      border: 1px solid var(--border-color-base1);

      .cell {
        display: flex;
        align-items: center;
        justify-content: start;
        height: 50px;
        padding: 0 8px;
        border-right: 1px solid var(--border-color-base1);
      }

      .other {
        border-right: 1px solid var(--border-color-base1);
      }
    }

    .rating-table-body {
      display: flex;
      flex-flow: column;
      height: calc(100% - 100px);
      overflow: auto;

      .rating-table-row {
        display: flex;
        border-right: 1px solid var(--border-color-base1);
        border-bottom: 1px solid var(--border-color-base1);
        border-left: 1px solid var(--border-color-base1);

        .item-cell {
          display: flex;
          align-items: center;
          justify-content: center;
          padding: 12px 10px;
          border-right: 1px solid var(--border-color-base1);

          & > div {
            width: 100%;
          }
        }

        .item-cell-remove {
          display: flex;
          align-items: center;
          justify-content: center;
        }

        .list {
          display: flex;
          flex-flow: column;

          & div:last-child {
            border-bottom: none;
          }

          .item-cell-in {
            display: flex;
            height: 50px;
            padding: 8px;
            border-right: 1px solid var(--border-color-base1);
            border-bottom: 1px solid var(--border-color-base1);

            .other {
              display: flex;
              align-items: center;
            }

            .cell-context {
              flex: 1;
              min-width: 0;
              margin: 0 8px;
            }

            .button-icon {
              display: flex;
              align-items: center;
              padding: 0;
            }
          }
        }
      }
    }
  }
}
</style>

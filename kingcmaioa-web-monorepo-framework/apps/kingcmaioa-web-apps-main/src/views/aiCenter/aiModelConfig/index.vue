<script lang="ts" setup>
import type { TreeActionType, TreeItem } from '@kingcmaioa/ui';

import { nextTick, onMounted, reactive, ref, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicLeftTree } from '@kingcmaioa/ui';

import { cloneDeep } from 'lodash-es';

import { getAiSupplierSelector } from '#/api/aiCenter/aiModel';
import { getInfo, getModelConfigList, update } from '#/api/aiCenter/aiModelConfig';

defineOptions({ name: 'AiModelAiModelConfig' });

interface State {
  treeLoading: boolean;
  btnLoading: boolean;
  loading: boolean;
  treeData: TreeItem[];
  dataForm: any;
  configJson: any;
  modelOptions: any[];
  temperatureProps: any;
  topPProps: any;
  numberProps: any;
  maxTokenProps: any;
}

const defaultConfigJson = {
  callWord: '',
  temperature: 0.7,
  topP: 1,
  number: 10,
  maxToken: 1024,
};
const { createMessage } = useMessage();
const state = reactive<State>({
  treeLoading: false,
  btnLoading: false,
  loading: true,
  treeData: [],
  dataForm: {},
  configJson: cloneDeep(defaultConfigJson),
  modelOptions: [],
  // 温度
  temperatureProps: {
    min: 0,
    max: 1,
    step: 0.1,
    precision: 1,
  },
  // top-p 采样
  topPProps: {
    min: 0.1,
    max: 1,
    step: 0.1,
    precision: 1,
  },
  // 上下文数量
  numberProps: {
    min: 0,
    max: 50,
    step: 1,
    precision: 0,
  },
  // 最大Token数
  maxTokenProps: {
    min: 0,
    max: 102400,
    step: 1,
    precision: 0,
  },
});
const { treeLoading, btnLoading, loading, treeData, dataForm, modelOptions, configJson, temperatureProps, topPProps, numberProps, maxTokenProps } =
  toRefs(state);
const leftTreeRef = ref<Nullable<TreeActionType>>(null);

async function initData() {
  state.treeLoading = true;
  getModelConfigList().then((res) => {
    state.treeData = res.data?.list || [];
    nextTick(() => {
      const leftTree = unref(leftTreeRef);
      if (!state.treeData.length || !(state.treeData[0] as any)?.children.length) return;
      leftTree?.setSelectedKeys([(state.treeData[0] as any)?.children[0]?.id]);
      state.treeLoading = false;
      handleTreeSelect((state.treeData[0] as any)?.children[0]?.id, (state.treeData[0] as any)?.children[0]);
    });
  });
}
function handleTreeSelect(id, item) {
  if (item.hasChildren || !id || id === state.dataForm.id) return;
  state.loading = true;
  getAiSupplierList(item.tagCode);
  getInfo(id).then((res) => {
    state.dataForm = res.data;
    state.configJson = res.data.configJson ? JSON.parse(res.data.configJson) : cloneDeep(defaultConfigJson);
    state.loading = false;
  });
}
function getAiSupplierList(type) {
  getAiSupplierSelector(type).then((res) => {
    state.modelOptions = res.data.list || [];
  });
}
function handleSubmit() {
  state.btnLoading = true;
  const query = { ...state.dataForm, configJson: JSON.stringify(state.configJson) };
  update(query)
    .then((res) => {
      createMessage.success(res.msg);
      state.btnLoading = false;
    })
    .catch(() => {
      state.btnLoading = false;
    });
}
function onNumberChange(value, key) {
  if (!value && value !== 0) state.configJson[key] = state[`${key}Props`].min;
}

onMounted(() => {
  initData();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper ai-model-config-warpper">
    <div class="kingcmaioa-content-wrapper-left">
      <BasicLeftTree
        title="模型"
        ref="leftTreeRef"
        :tree-data="treeData"
        :loading="treeLoading"
        :show-search="false"
        :show-toolbar="false"
        @select="handleTreeSelect" />
    </div>
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content bg-white">
        <div class="model-config-header">
          <div class="header-title"><i :class="dataForm.icon" class="mr-2"></i>{{ dataForm.fullName }}</div>
          <a-button type="primary" @click="handleSubmit" :loading="btnLoading">保存</a-button>
        </div>
        <div class="model-config-main" v-loading="loading">
          <a-row v-if="!loading">
            <a-col :span="16">
              <a-form :colon="false" layout="vertical" :model="dataForm">
                <a-form-item :label="dataForm.description" name="modelId">
                  <kingcmaioa-select
                    v-model:value="dataForm.modelId"
                    placeholder="请选择"
                    :options="modelOptions"
                    :field-names="{ options: 'children' }"
                    show-search />
                </a-form-item>
                <div v-show="dataForm.modelId && !['embed', 'rerank'].includes(dataForm.code)">
                  <a-form-item label="提示词设置">
                    <a-textarea v-model:value="configJson.callWord" placeholder="请输入" :auto-size="{ minRows: 5, maxRows: 8 }" />
                  </a-form-item>
                  <a-form-item>
                    <template #label>
                      模型温度<BasicHelp
                        :text="['模型生成文本的随机程度。值越低，回答越严谨。值越高，回答越发散。', '设置为0根据事实回答，日常聊天建议设置为0.7']" />
                    </template>
                    <div class="flex">
                      <a-slider class="flex-1" v-bind="temperatureProps" v-model:value="configJson.temperature" />
                      <a-input-number
                        class="ml-[20px] !w-[100px]"
                        v-bind="temperatureProps"
                        v-model:value="configJson.temperature"
                        @change="onNumberChange($event, 'temperature')" />
                    </div>
                  </a-form-item>
                  <a-form-item>
                    <template #label>
                      top-p 采样<BasicHelp :text="['默认值为1，值越小，AI生成的内容越单调也容易理解，', '值越大，AI内容词汇范围越大，越多样化']" />
                    </template>
                    <div class="flex">
                      <a-slider class="flex-1" v-bind="topPProps" v-model:value="configJson.topP" />
                      <a-input-number
                        class="ml-[20px] !w-[100px]"
                        v-bind="topPProps"
                        v-model:value="configJson.topP"
                        @change="onNumberChange($event, 'topP')" />
                    </div>
                  </a-form-item>
                  <a-form-item>
                    <template #label>
                      上下文数量<BasicHelp :text="['提示词中携带的历史聊天记录轮次。值越大，消耗的Token越多。', '设置为0则不携带聊天记录，普通聊天建议5-10']" />
                    </template>
                    <div class="flex">
                      <a-slider class="flex-1" v-bind="numberProps" v-model:value="configJson.number" />
                      <a-input-number
                        class="ml-[20px] !w-[100px]"
                        v-bind="numberProps"
                        v-model:value="configJson.number"
                        @change="onNumberChange($event, 'number')" />
                    </div>
                  </a-form-item>
                  <a-form-item>
                    <template #label>
                      最大Token数<BasicHelp :text="['问题+答案的最大token数，会影响返回的长度，', '如果出现回答被截断，可调高此值']" />
                    </template>
                    <div class="flex">
                      <a-slider class="flex-1" v-bind="maxTokenProps" v-model:value="configJson.maxToken" />
                      <a-input-number
                        class="ml-[20px] !w-[100px]"
                        v-bind="maxTokenProps"
                        v-model:value="configJson.maxToken"
                        @change="onNumberChange($event, 'maxToken')" />
                    </div>
                  </a-form-item>
                </div>
              </a-form>
            </a-col>
          </a-row>
        </div>
      </div>
    </div>
  </div>
</template>

<style lang="scss" scoped>
.ai-model-config-warpper {
  .kingcmaioa-content-wrapper-content {
    display: flex;
    flex-direction: column;
    height: 100%;
  }

  .model-config-header {
    display: flex;
    flex-shrink: 0;
    align-items: center;
    justify-content: space-between;
    height: 53px;
    padding: 0 10px;
    border-bottom: 1px solid var(--border-color-base);
  }

  .model-config-main {
    position: relative;
    flex: 1;
    padding: 20px;
  }
}
</style>

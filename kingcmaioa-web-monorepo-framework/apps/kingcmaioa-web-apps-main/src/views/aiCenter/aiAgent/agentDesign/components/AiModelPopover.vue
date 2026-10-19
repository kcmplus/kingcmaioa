<script lang="ts" setup>
import { computed, reactive, toRefs } from 'vue';

import { ReloadOutlined } from '@ant-design/icons-vue';
import { cloneDeep } from 'lodash-es';

interface State {
  visible: boolean;
  loading: boolean;
  configJson: any;
  temperatureProps: any;
  topPProps: any;
  numberProps: any;
  maxTokenProps: any;
}

const props = defineProps({
  dataForm: { type: Object, default: () => {} },
  config: { type: Object, default: () => {} },
  modelOptions: { type: Array, default: () => [] },
});

const emit = defineEmits(['update']);

const defaultConfigJson = {
  temperature: 0.7,
  topP: 1,
  number: 10,
  maxToken: 1024,
};
const state = reactive<State>({
  visible: false,
  loading: false,
  configJson: cloneDeep(defaultConfigJson),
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
const { visible, loading, configJson, temperatureProps, topPProps, numberProps, maxTokenProps } = toRefs(state);

const getModelName = computed(() => {
  if (!props.dataForm?.modelId) return '请选择';
  if (!props.modelOptions?.length) return '';
  let item: any = {};
  for (let i = 0; i < props.modelOptions.length; i++) {
    const e = props.modelOptions[i];
    const list = (e as any).children?.filter((o) => o.id == props.dataForm?.modelId) || [];
    if (list.length) {
      item = list[0];
      break;
    }
  }
  return item.fullName || '';
});

function onPopoverOpen(open) {
  loading.value = false;
  if (open) {
    state.configJson = !props.config || JSON.stringify(props.config) === '{}' ? cloneDeep(defaultConfigJson) : cloneDeep(props.config);
  } else {
    emit('update', state.configJson);
  }
}
function handleReset() {
  state.configJson = { ...state.configJson, ...defaultConfigJson };
}
function onNumberChange(value, key) {
  if (!value && value !== 0) state.configJson[key] = state[`${key}Props`].min;
}
</script>
<template>
  <a-popover v-model:open="visible" trigger="click" placement="bottom" :bordered="false" arrow-point-at-center @open-change="onPopoverOpen">
    <template #content>
      <div class="ai-model-popover-content">
        <div class="mb-[15px] text-[16px] font-medium">模型配置</div>
        <a-form :colon="false" layout="vertical">
          <a-form-item label="LLM模型" name="modelId">
            <kingcmaioa-select v-model:value="dataForm.modelId" placeholder="请选择" :options="modelOptions" :field-names="{ options: 'children' }" show-search />
          </a-form-item>
          <a-form-item class="mt-[-20px]">
            <kingcmaioa-group-title content="模型参数">
              <template #action>
                <a-tooltip title="重置">
                  <ReloadOutlined @click.stop="handleReset()" />
                </a-tooltip>
              </template>
            </kingcmaioa-group-title>
          </a-form-item>
          <a-form-item>
            <template #label>
              模型温度<BasicHelp :text="['模型生成文本的随机程度。值越低，回答越严谨。值越高，回答越发散。', '设置为0根据事实回答，日常聊天建议设置为0.7']" />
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
              <a-input-number class="ml-[20px] !w-[100px]" v-bind="topPProps" v-model:value="configJson.topP" @change="onNumberChange($event, 'topP')" />
            </div>
          </a-form-item>
          <a-form-item>
            <template #label>
              上下文数量<BasicHelp :text="['提示词中携带的历史聊天记录轮次。值越大，消耗的Token越多。', '设置为0则不携带聊天记录，普通聊天建议5-10']" />
            </template>
            <div class="flex">
              <a-slider class="flex-1" v-bind="numberProps" v-model:value="configJson.number" />
              <a-input-number class="ml-[20px] !w-[100px]" v-bind="numberProps" v-model:value="configJson.number" @change="onNumberChange($event, 'number')" />
            </div>
          </a-form-item>
          <a-form-item>
            <template #label>最大Token数<BasicHelp :text="['问题+答案的最大token数，会影响返回的长度，', '如果出现回答被截断，可调高此值']" /></template>
            <div class="flex">
              <a-slider class="flex-1" v-bind="maxTokenProps" v-model:value="configJson.maxToken" />
              <a-input-number
                class="ml-[20px] !w-[100px]"
                v-bind="maxTokenProps"
                v-model:value="configJson.maxToken"
                @change="onNumberChange($event, 'maxToken')" />
            </div>
          </a-form-item>
        </a-form>
      </div>
    </template>
    <div class="agent-design-model-btn">{{ getModelName }}<i class="icon-ym icon-ym-toggle ml-[10px] text-[12px]"></i></div>
  </a-popover>
</template>
<style lang="scss" scoped>
.ai-model-popover-content {
  width: 400px !important;
  padding: 10px 10px 0;
}
</style>

<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { LoadingOutlined } from '@ant-design/icons-vue';

import { optimize } from '#/api/aiCenter/aiChat';

interface State {
  visible: boolean;
  loading: boolean;
  prompt: string;
  content: string;
}

const props = defineProps({
  dataForm: { type: Object, default: () => {} },
});
const emit = defineEmits(['replace']);

const state = reactive<State>({
  visible: false,
  loading: false,
  prompt: '',
  content: '',
});
const { visible, loading, prompt, content } = toRefs(state);

function onPopoverOpen(open) {
  loading.value = false;
  if (open) {
    state.prompt = '';
    state.content = '';
  }
}
function getPrompt() {
  if (state.loading || !state.prompt) return;
  state.loading = true;
  optimize({ callWord: props.dataForm?.callWord || '', keyword: state.prompt })
    .then((res) => {
      state.content = res.data;
      state.loading = false;
    })
    .catch(() => {
      state.content = '';
      state.loading = false;
    });
}
function handleReplace() {
  emit('replace', state.content);
  state.visible = false;
}
</script>
<template>
  <a-popover v-model:open="visible" trigger="click" placement="bottom" :bordered="false" arrow-point-at-center @open-change="onPopoverOpen">
    <template #content>
      <div class="ai-prompt-popover-main">
        <LoadingOutlined class="mb-[10px]" :style="{ fontSize: '24px', color: '#606266' }" v-if="loading" />
        <div class="prompt-result" v-if="!loading && content">{{ content }}</div>
        <div class="mb-[10px]" v-if="!loading && content">
          <a-button type="primary" @click="handleReplace" class="mr-[10px]">替换</a-button>
          <a-button @click="getPrompt" class="mr-[10px]">重新生成</a-button>
          <a-button @click="visible = false">退出</a-button>
        </div>
        <a-input v-model:value="prompt" placeholder="请输入" allow-clear size="large" class="prompt-input">
          <template #prefix>
            <i class="icon-ym icon-ym-blink"></i>
          </template>
          <template #suffix>
            <a-button type="text" :disabled="!prompt || loading" shape="circle" @click="getPrompt">
              <i class="icon-ym icon-ym-video-play"></i>
            </a-button>
          </template>
        </a-input>
      </div>
    </template>
    <a-tooltip title="AI优化提示词">
      <i class="icon-ym icon-ym-blink agent-design-head-btn"></i>
    </a-tooltip>
  </a-popover>
</template>
<style lang="scss" scoped>
.ai-prompt-popover-main {
  width: 450px !important;
  padding: 10px;

  .prompt-result {
    max-height: 400px;
    margin-bottom: 10px;
    overflow: auto;
  }

  .prompt-input {
    border-radius: 20px;

    .icon-ym-blink {
      color: var(--primary-color);
    }
  }
}
</style>

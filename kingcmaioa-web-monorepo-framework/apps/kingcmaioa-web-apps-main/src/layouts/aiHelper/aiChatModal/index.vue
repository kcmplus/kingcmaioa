<script lang="ts" setup>
import { computed, inject, nextTick, onBeforeMount, reactive, ref, toRefs, watch } from 'vue';

import { useBaseStore } from '#/store';

import AiChat from './AiChat.vue';

defineOptions({ name: 'AiChatModal' });

defineExpose({
  openModal,
  closeModal,
});

interface State {
  visible: boolean;
  showHistory: boolean;
  isAiField: boolean;
  source: string;
}

const state = reactive<State>({
  visible: false,
  showHistory: false,
  isAiField: false,
  source: '',
});
const { visible, showHistory, source, isAiField } = toRefs(state);
const aiChatRef = ref();
const emitter: any = inject('emitter');
const baseStore = useBaseStore();

// 兼容java旧版AI
const isOldAi = computed(() => (baseStore.sysConfigInfo as any)?.isOldAi || false);

watch(
  () => state.isAiField,
  () => {
    if (isOldAi.value) return;
    nextTick(() => {
      state.source = '';
      aiChatRef.value?.updateAgentList();
    });
  },
);

function openModal(source?) {
  if (state.visible) return;
  state.visible = true;
  state.showHistory = false;
  state.source = source;
}
function toggleHistory() {
  state.showHistory = !state.showHistory;
}
function closeModal() {
  state.visible = false;
}
function startNewChat() {
  aiChatRef.value?.startNewChat();
}
function toggleAgent(source) {
  state.source = source;
  nextTick(() => {
    aiChatRef.value?.toggleAgent();
  });
}
onBeforeMount(() => {
  emitter.on('openAiChatModal', (data) => {
    if (!state.visible) return openModal(data);
    toggleAgent(data);
  });
  emitter.on('updateIsAiField', (data) => {
    state.isAiField = data;
  });
  emitter.on('closeAiHelperModal', () => {
    state.visible = false;
  });
});
</script>
<template>
  <div class="kingcmaioa-ai-chat-modal" v-if="visible">
    <div class="kingcmaioa-ai-chat-modal__header">
      <div class="chat-header-title">智能AI助手</div>
      <div class="chat-header-actions">
        <a-tooltip title="发起新对话" :z-index="1000000" @click="startNewChat">
          <i class="icon-ym icon-ym-newChat chat-header-actions-item mr-[12px]"></i>
        </a-tooltip>
        <a-tooltip title="历史对话" :z-index="1000000">
          <i class="icon-ym icon-ym-historyChat chat-header-actions-item" @click="toggleHistory"></i>
        </a-tooltip>
        <a-divider type="vertical" />
        <a-tooltip title="关闭" :z-index="1000000">
          <i class="icon-ym icon-ym-fail chat-header-actions-item" @click="closeModal"></i>
        </a-tooltip>
      </div>
    </div>
    <div class="kingcmaioa-ai-chat-modal__content">
      <AiChat ref="aiChatRef" :source :show-history :is-ai-field />
    </div>
  </div>
</template>
<style lang="scss">
@use './style/index.scss' as *;
</style>

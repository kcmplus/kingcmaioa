<script lang="ts" setup>
import { reactive, ref, toRefs, watch } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';

import AiChat from '#/layouts/aiHelper/aiChatModal/AiChat.vue';

import AiModelPopover from './components/AiModelPopover.vue';
import AiPromptFPopover from './components/AiPromptPopover.vue';
import BasicConfig from './components/BasicConfig.vue';
import KnowledgeConfig from './components/KnowledgeConfig.vue';
import PromptForm from './components/PromptForm.vue';
import PromptList from './components/PromptList.vue';
import SkillConfig from './components/SkillConfig.vue';

interface State {
  activeKey: number;
}

const props = defineProps({
  dataForm: { type: Object, default: () => {} },
  modelConfig: { type: Object, default: () => {} },
  basicConfig: { type: Object, default: () => {} },
  knowledgeConfig: { type: Object, default: () => {} },
  skillConfig: { type: Object, default: () => {} },
  modelOptions: { type: Array, default: () => [] },
});
defineExpose({ delDebugChatRecord, initSelectedList });

const aiChatRef = ref();
const knowledgeConfigRef = ref();
const skillConfigRef = ref();
const state = reactive<State>({
  activeKey: 1,
});
const { activeKey } = toRefs(state);
const { createMessage } = useMessage();
const [registerPromptForm, { openModal: openPromptFormModal }] = useModal();
const [registerPromptList, { openModal: openPromptListModal }] = useModal();

watch(
  () => props.basicConfig,
  (val) => {
    setTimeout(() => {
      updateChatConfig(val);
    }, 0);
  },
  { deep: true, immediate: true },
);

function handleAddPrompt() {
  if (!props.dataForm.callWord) {
    createMessage.error('请先填写提示词');
    return;
  }
  openPromptFormModal(true, { callWord: props.dataForm.callWord });
}
function openPromptList() {
  openPromptListModal(true, {});
}
function handleReplace(callWord) {
  props.dataForm.callWord = callWord;
}
function updateModelConfig(data) {
  Object.entries(data).forEach(([key, value]) => {
    props.modelConfig[key] = value;
  });
}
function delDebugChatRecord() {
  aiChatRef.value?.delDebugChatRecord?.();
}
function updateChatConfig(data) {
  aiChatRef.value?.updateChatConfig?.(data);
}
function clearChatList() {
  aiChatRef.value?.clearChatList?.();
}
function initSelectedList(key, list) {
  if (key === 'knowledgeList') {
    knowledgeConfigRef.value?.initSelectedList(list);
  } else {
    skillConfigRef.value?.initSelectedList(key, list);
  }
}
</script>
<template>
  <div class="agent-design-wrapper h-full">
    <div class="agent-design-left h-full">
      <div class="agent-design-cap">
        <p>模型配置</p>
        <AiModelPopover :data-form="dataForm" :config="modelConfig" :model-options="modelOptions" @update="updateModelConfig" />
      </div>
      <div class="agent-design-left-main">
        <div class="agent-design-left-main-head">
          <div>角色设定</div>
          <div class="head-actions">
            <a-tooltip title="提交到提示词库">
              <i class="icon-ym icon-ym-addTip agent-design-head-btn" @click="handleAddPrompt"></i>
            </a-tooltip>
            <a-tooltip title="提示词库">
              <i class="icon-ym icon-ym-tips agent-design-head-btn" @click="openPromptList"></i>
            </a-tooltip>
            <AiPromptFPopover :data-form="dataForm" @replace="handleReplace" />
          </div>
        </div>
        <div class="agent-design-left-content">
          <a-textarea
            v-model:value="dataForm.callWord"
            placeholder="描述你想让智能体做什么，比如：你是一个KINGCMAIOA系统操作问答助手，能够通过学习知识库中的KINGCMAIOA操作手册，为用户回答KINGCMAIOA系统的相关问题。"
            class="agent-design-left-textarea" />
        </div>
      </div>
    </div>
    <div class="agent-design-center h-full">
      <a-tabs v-model:active-key="activeKey" class="agent-design-tabs">
        <a-tab-pane :key="1" tab="对话体验" />
        <a-tab-pane :key="2" tab="知识" />
        <a-tab-pane :key="3" tab="技能" />
      </a-tabs>
      <BasicConfig :data="basicConfig" v-show="activeKey === 1" @update-chat-config="updateChatConfig" />
      <KnowledgeConfig ref="knowledgeConfigRef" :data="knowledgeConfig" v-show="activeKey === 2" />
      <SkillConfig ref="skillConfigRef" :data="skillConfig" v-show="activeKey === 3" />
    </div>
    <div class="agent-design-right h-full">
      <div class="agent-design-cap">
        <p>预览与调试</p>
        <a-tooltip title="删除对话记录" placement="topRight">
          <a-button type="text" class="!px-[10px]" @click="clearChatList">
            <i class="icon-ym icon-ym-clean"></i>
          </a-button>
        </a-tooltip>
      </div>
      <div class="p-1">
        <a-alert message="配置完成后请先保存，预览调试才能生效" type="warning" show-icon />
      </div>
      <AiChat ref="aiChatRef" is-debug :version-id="dataForm.versionId" />
    </div>
    <PromptForm @register="registerPromptForm" />
    <PromptList @register="registerPromptList" @replace="handleReplace" />
  </div>
</template>

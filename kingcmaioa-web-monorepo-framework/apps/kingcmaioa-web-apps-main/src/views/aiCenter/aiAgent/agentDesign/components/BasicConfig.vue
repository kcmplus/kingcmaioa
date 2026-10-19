<script lang="ts" setup>
import { ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';

import draggable from 'vuedraggable';

import { $t } from '#/locales';

import CommandForm from './CommandForm.vue';

const props = defineProps(['data']);

const activeKey = ref<any[]>([]);
const { createConfirm, createMessage } = useMessage();
const [registerCommandForm, { openModal: openCommandFormModal }] = useModal();

// 新增预设问题
function handleAddOpenQuestion() {
  if (!props.data.openQuestion) props.data.openQuestion = [];
  if (props.data.openQuestion.length >= 3) {
    createMessage.warning('最多只能添加3个预置问题');
    return;
  }
  props.data.openQuestion.push({ question: '' });
}
// 新增快捷指令
function addCommand(record?: any, index?: any) {
  if (!index && index !== 0 && props.data.instruct?.length >= 5) {
    createMessage.warning('最多只能添加5个快捷指令');
    return;
  }
  openCommandFormModal(true, { row: record, index });
}
function addEditCommand(e, index) {
  if (!index && index !== 0) {
    if (!props.data.instruct) props.data.instruct = [];
    props.data.instruct.push(e);
  } else {
    props.data.instruct[index] = e;
  }
  openPanel('2');
}
function handleDelCommand(index) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '删除记录，不可恢复?',
    onOk: () => {
      props.data.instruct.splice(index, 1);
    },
  });
}
function openPanel(key) {
  if (!activeKey.value.includes(key)) activeKey.value.push(key);
}
</script>

<template>
  <div class="agent-design-center-config">
    <a-collapse v-model:active-key="activeKey" :bordered="false">
      <a-collapse-panel key="1" header="开场白">
        <p class="leading-[32px]">开场白文案</p>
        <a-textarea v-model:value="data.openScript" placeholder="请输入" :auto-size="{ minRows: 5, maxRows: 5 }" :maxlength="500" />
        <div class="config-title mt-[6px]">
          <div>开场白预置问题</div>
          <span class="link-text text-[12px]" @click="handleAddOpenQuestion"><i class="icon-ym icon-ym-btn-add mr-[2px] text-[12px]"></i>添加</span>
        </div>
        <div class="options-list" v-if="data.openQuestion?.length > 0">
          <draggable item-key="key" v-model="data.openQuestion" :animation="300" handle=".option-drag">
            <template #item="{ element: item, index }">
              <div class="select-item">
                <div class="select-line-icon option-drag">
                  <i class="icon-ym icon-ym-darg"></i>
                </div>
                <a-input v-model:value="item.question" placeholder="输入预设问题" />
                <div class="close-btn select-line-icon" @click="data.openQuestion.splice(index, 1)">
                  <i class="icon-ym icon-ym-btn-clearn"></i>
                </div>
              </div>
            </template>
          </draggable>
        </div>
      </a-collapse-panel>
      <a-collapse-panel key="2" header="快捷指令">
        <template #extra>
          <span class="link-text text-[12px]" @click.stop="addCommand()"><i class="icon-ym icon-ym-btn-add mr-[2px] text-[12px]"></i>添加</span>
        </template>
        <p class="config-tip" v-if="!data.instruct?.length">快捷指令是对话输入框上方的按钮，配置完成后，用户可以快速发起预设对话</p>
        <div class="options-list command-list" v-if="data.instruct?.length">
          <draggable item-key="key" v-model="data.instruct" :animation="300" handle=".option-drag">
            <template #item="{ element: item, index }">
              <div class="select-item">
                <div class="select-line-icon option-drag">
                  <i class="icon-ym icon-ym-darg"></i>
                </div>
                <div class="select-content">
                  <i :class="item.icon" class="command-list-icon" v-if="item.icon"></i>
                  <p class="command-list-text">{{ item.fullName }}</p>
                  <a-tooltip title="编辑">
                    <i class="icon-ym icon-ym-btn-edit command-list-action-icon" @click="addCommand(item, index)"></i>
                  </a-tooltip>
                  <a-tooltip title="删除">
                    <i class="icon-ym icon-ym-btn-clearn command-list-action-icon" @click="handleDelCommand(index)"></i>
                  </a-tooltip>
                </div>
              </div>
            </template>
          </draggable>
        </div>
      </a-collapse-panel>
      <a-collapse-panel key="3" header="问题推荐">
        <template #extra>
          <div @click.stop>
            <kingcmaioa-switch v-model:value="data.isQuestion" size="small" @change="openPanel('3')" />
          </div>
        </template>
        <p class="config-tip" v-if="!data.isQuestion">在每次智能体回复后，不会提供任何用户问题建议</p>
        <p class="config-tip" v-else>在智能体回复后，{{ data.isPrompt ? '根据 Prompt 提供最多' : '自动根据对话内容提供' }} 3 条用户提问建议</p>
        <template v-if="data.isQuestion">
          <KingcmaioaCheckboxSingle v-model:value="data.isPrompt" label="用户自定义Prompt" class="my-[6px]" />
          <a-textarea v-model:value="data.callWord" placeholder="请输入" :auto-size="{ minRows: 5, maxRows: 5 }" :maxlength="500" v-if="data.isPrompt" />
        </template>
      </a-collapse-panel>
      <a-collapse-panel key="4" header="背景图片">
        <KingcmaioaUploadImgSingle type="AiFile" v-model:value="data.backgroundImg" tip-text="背景图片" />
      </a-collapse-panel>
      <a-collapse-panel key="5" header="其他配置">
        <div class="flex items-center justify-between">
          全网检索
          <kingcmaioa-switch v-model:value="data.enableSearch" size="small" />
        </div>
      </a-collapse-panel>
    </a-collapse>

    <CommandForm @register="registerCommandForm" @reload="addEditCommand" />
  </div>
</template>

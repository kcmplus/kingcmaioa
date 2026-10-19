<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { BasicModal, useModal, useModalInner } from '@kingcmaioa/ui/modal';

import { useClipboard } from '@vueuse/core';

import { delPrompt, getInfo, getPromptList } from '#/api/aiCenter/aiPrompt';
import { $t } from '#/locales';

import PromptForm from './PromptForm.vue';

interface State {
  activeId: string;
  keyword: string;
  callWord: string;
  activeKey: number;
  promptList: any[];
}

const emit = defineEmits(['register', 'replace']);
const state = reactive<State>({
  activeId: '',
  keyword: '',
  callWord: '',
  activeKey: 0,
  promptList: [],
});
const { activeId, keyword, callWord, activeKey, promptList } = toRefs(state);
const { createMessage, createConfirm } = useMessage();
const { copy } = useClipboard({ legacy: true });
const [registerModal, { closeModal, changeLoading }] = useModalInner(init);
const [registerPromptForm, { openModal: openPromptFormModal }] = useModal();

function init() {
  state.activeKey = 0;
  state.activeId = '';
  state.keyword = '';
  state.promptList = [];
  initData();
}
function addOrUpdateHandle(id = '') {
  openPromptFormModal(true, { id });
}
function handleDelete(id) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: $t('common.delTip'),
    onOk: () => {
      delPrompt(id).then((res) => {
        createMessage.success(res.msg);
        initData();
      });
    },
  });
}
function handleCopy() {
  if (!state.callWord) return;
  copy(state.callWord);
  createMessage.success('复制成功');
}
function handleReplace() {
  if (!state.callWord) return;
  emit('replace', state.callWord);
  closeModal();
}
function initData() {
  state.activeId = '';
  state.callWord = '';
  changeLoading(true);
  const query = {
    keyword: state.keyword,
    type: state.activeKey,
  };
  getPromptList(query).then((res) => {
    state.promptList = res.data.list || [];
    changeLoading(false);
    if (!state.promptList.length) return;
    getPromptInfo(state.promptList[0].id);
  });
}
function getPromptInfo(id) {
  if (state.activeId === id) return;
  state.activeId = id;
  getInfo(state.activeId).then((res) => {
    state.callWord = res.data.callWord || '';
  });
}
function handleReload() {
  if (!state.activeKey) return;
  initData();
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="提示词库" :width="800" :show-ok-btn="false" :show-cancel-btn="false" class="prompt-list-modal">
    <template #insertFooter>
      <a-button @click="handleCopy()">复制提示词</a-button>
      <a-button type="primary" @click="handleReplace()">插入提示词</a-button>
    </template>
    <div class="prompt-list-container">
      <a-tabs v-model:active-key="activeKey" @change="initData()">
        <a-tab-pane :key="0" tab="系统" />
        <a-tab-pane :key="1" tab="个人" />
        <template #rightExtra>
          <div class="flex">
            <a-input-search :placeholder="$t('common.enterKeyword')" allow-clear v-model:value="keyword" @search="initData" class="mr-[10px] w-[200px]" />
            <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">新建提示词</a-button>
          </div>
        </template>
      </a-tabs>
      <div class="prompt-list-main" v-if="promptList.length">
        <div class="prompt-left-list">
          <ScrollContainer>
            <div
              class="prompt-list-item"
              :class="{ 'prompt-list-item-active': item.id === activeId }"
              v-for="item in promptList"
              :key="item.id"
              @click="getPromptInfo(item.id)">
              <div class="prompt-list-item-text">
                <p class="prompt-list-item-title" :title="item.fullName">{{ item.fullName }}</p>
                <p class="prompt-list-item-desc" :title="item.description">{{ item.description }}</p>
              </div>
              <div class="prompt-list-item-action" v-if="activeKey">
                <a-dropdown>
                  <i class="icon-ym icon-ym-more prompt-list-item-action-icon" @click.stop></i>
                  <template #overlay>
                    <a-menu>
                      <a-menu-item @click="addOrUpdateHandle(item.id)">编辑</a-menu-item>
                      <a-menu-item @click="handleDelete(item.id)">删除</a-menu-item>
                    </a-menu>
                  </template>
                </a-dropdown>
              </div>
            </div>
          </ScrollContainer>
        </div>
        <div class="prompt-content">
          <a-textarea v-model:value="callWord" readonly />
        </div>
      </div>
      <div class="prompt-left-list flex h-full items-center justify-center" v-if="!promptList.length">
        <kingcmaioa-empty />
      </div>
    </div>
    <PromptForm @register="registerPromptForm" @reload="handleReload" />
  </BasicModal>
</template>
<style lang="scss">
.prompt-list-modal {
  .ant-modal-body {
    & > .scrollbar {
      padding: 0 24px 10px;
    }
  }

  .prompt-list-container {
    display: flex;
    flex-direction: column;
    height: 60vh;
    overflow: hidden;

    .prompt-list-main {
      display: flex;
      flex: 1;
      height: 100%;
      overflow: hidden;

      .prompt-left-list {
        flex-shrink: 0;
        width: 220px;

        .prompt-list-item {
          display: flex;
          align-items: center;
          height: 64px;
          padding: 0 10px;
          cursor: pointer;
          border-bottom: 1px solid var(--border-color-base1);
          border-radius: 8px;

          &.prompt-list-item-active,
          &:hover {
            background: var(--app-content-background);
          }

          &:hover {
            .prompt-list-item-action {
              display: block;
            }
          }

          .prompt-list-item-text {
            flex: 1;
            min-width: 0;
          }

          .prompt-list-item-title {
            margin-bottom: 4px;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
          }

          .prompt-list-item-desc {
            overflow: hidden;
            text-overflow: ellipsis;
            font-size: 12px;
            color: var(--text-color-label);
            white-space: nowrap;
          }

          .prompt-list-item-action {
            display: none;
            flex-shrink: 0;
            margin-left: 10px;

            .prompt-list-item-action-icon {
              display: flex;
              align-items: center;
              justify-content: center;
              width: 24px;
              height: 24px;
              font-size: 16px;
              color: var(--text-color-label);
              border-radius: 4px;

              &:hover {
                background: var(--app-main-background);
              }
            }
          }
        }
      }

      .prompt-content {
        flex: 1;
        margin-left: 10px;

        .ant-input {
          height: 100% !important;
        }
      }
    }
  }
}
</style>

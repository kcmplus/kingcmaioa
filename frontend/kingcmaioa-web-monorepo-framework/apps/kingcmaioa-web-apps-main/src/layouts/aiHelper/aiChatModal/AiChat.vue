<script lang="ts" setup>
import { computed, inject, nextTick, onMounted, reactive, ref, toRefs, watch } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { cloneDeep, formatToDate } from '@kingcmaioa/utils';

import { useTabs } from '@vben/hooks';
import { Search } from '@vben/icons';
import { useTabbarStore, useUserStore } from '@vben/stores';

import { DownOutlined } from '@ant-design/icons-vue';

import { getAgentServiceSelector } from '#/api/aiCenter/aiAgentService';
import { deleteAllHistory, deleteHistory, getHistoryInfoList, getHistoryList, sendChat, stopChat, updateHistory } from '#/api/aiCenter/aiChat';
import robot from '#/assets/images/ai/robot.png';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';
import { getAuthMediaUrl, getKingcmaioaAppEnCode, getRealKingcmaioaAppEnCode } from '#/utils/kingcmaioa';

import ChatItem from './ChatItem.vue';
import { useReceiver } from './useReceiver';

defineOptions({ name: 'AiChat' });

const props = defineProps({
  showHistory: { type: Boolean, default: false },
  isAiField: { type: Boolean, default: false },
  isDebug: { type: Boolean, default: false },
  versionId: { type: String, default: '' },
  source: { type: String, default: '' },
});
defineExpose({ startNewChat, delDebugChatRecord, updateChatConfig, clearChatList, toggleAgent, updateAgentList });

const userStore = useUserStore();

const getUserInfo: any = computed(() => userStore.getUserInfo || {});

interface State {
  historyList: any[];
  historyKeyword: string;
  historyLoading: boolean;
  chatList: any[];
  messageContent: string;
  loading: boolean;
  listLoading: boolean;
  editId: string;
  instruct: any[];
  instructMore: any[];
  agentList: any[];
  defaultAgentList: any[];
  activeAgent: any;
  shouldAutoScroll: boolean;
  isAutoScrolling: boolean;
  requestId: string;
  chatId: string;
  chatConfig: any;
  isClear: boolean;
  enableSearch: boolean;
}

const state = reactive<State>({
  messageContent: '',
  chatList: [],
  historyList: [],
  historyKeyword: '',
  historyLoading: false,
  loading: false,
  listLoading: false,
  editId: '',
  instruct: [], // 快捷指令
  instructMore: [],
  agentList: [],
  defaultAgentList: [],
  activeAgent: {},
  shouldAutoScroll: true,
  isAutoScrolling: false,
  requestId: '', // 请求id
  chatId: '', // 聊天id
  chatConfig: {},
  isClear: false,
  enableSearch: false,
});
const {
  chatList,
  historyList,
  historyKeyword,
  historyLoading,
  messageContent,
  loading,
  listLoading,
  editId,
  instruct,
  instructMore,
  agentList,
  activeAgent,
  requestId,
  chatId,
  chatConfig,
  enableSearch,
} = toRefs(state);
const { createMessage, createConfirm } = useMessage();
const chatContentListRef = ref<any>(null);
const titleInputRef = ref(null);
const baseStore = useBaseStore();
const tabbarStore = useTabbarStore();
const emitter: any = inject('emitter');
const { closeAllTabs, closeLeftTabs, closeRightTabs, closeOtherTabs, closeCurrentTab } = useTabs();

const { handleReceiver } = useReceiver({ emitter, closeAllTabs, closeLeftTabs, closeRightTabs, closeOtherTabs, closeCurrentTab, tabbarStore });

// 兼容java旧版AI
const isOldAi = computed(() => (baseStore.sysConfigInfo as any)?.isOldAi || false);
const bgStyle = computed(() =>
  state.chatConfig?.backgroundImg
    ? {
        backgroundImage: `url(${getAuthMediaUrl(state.chatConfig.backgroundImg)})`,
      }
    : {},
);

watch(
  () => props.showHistory,
  (val) => {
    if (val) getChatHistoryList();
  },
);

function updateChatConfig(data) {
  state.chatConfig = data;
  if (state.chatConfig.instruct?.length > 2) {
    state.instruct = state.chatConfig.instruct.slice(0, 2);
    state.instructMore = state.chatConfig.instruct.slice(2);
  } else {
    state.instruct = state.chatConfig.instruct || [];
    state.instructMore = [];
  }
}
function clearChatList() {
  if (!props.isDebug) return;
  state.isClear = true;
  state.chatList = [];
  if (!state.loading) {
    delDebugChatRecord();
  }
}
// 删除调试上下文
function delDebugChatRecord() {
  if (!state.chatId) return;
  delChatRecord(state.chatId);
}
function delChatRecord(id) {
  deleteHistory(id).then((res) => {
    if (props.isDebug) return (state.chatId = '');
    createMessage.success(res.msg);
    state.historyList = state.historyList.filter((o) => o.id !== id);
    if (state.chatId === id) {
      state.chatId = '';
      state.chatList = [];
      if (state.loading) {
        state.isClear = true;
        handleStopChat();
      }
    }
  });
}
function delAllHistory() {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: `清空历史记录，确定要继续?`,
    zIndex: 100000,
    onOk: () => {
      deleteAllHistory().then((res) => {
        createMessage.success(res.msg);
        state.historyList = [];
        state.chatList = [];
        state.chatId = '';
        if (state.loading) {
          state.isClear = true;
          handleStopChat();
        }
      });
    },
  });
}
function toggleChat(item) {
  if (state.chatId === item.id) return;
  state.chatId = item.id;
  state.editId = '';
  state.chatList = [];
  if (state.loading) {
    state.isClear = true;
    handleStopChat();
  }
  getChatHistoryInfoList();
}
function getChatHistoryList() {
  state.historyLoading = true;
  state.historyList = [];
  getHistoryList({ keyword: state.historyKeyword }).then((res) => {
    state.historyList = res.data;
    state.historyLoading = false;
  });
}
function getChatJsonList(jsonText, type) {
  if (!jsonText) return [];
  try {
    const list = JSON.parse(jsonText);
    return list.map((o) => ({ ...o, type }));
  } catch {
    return [];
  }
}
function getChatHistoryInfoList() {
  state.listLoading = true;
  getHistoryInfoList(state.chatId).then((res) => {
    const list = res.data;
    state.chatList = list.map((o) => {
      o.final = true;
      if (o.type == 1) return o;
      let toolList: any = [];
      const typeList = ['knowledge', 'mcp', 'tool', 'skills'];
      for (const [i, e] of typeList.entries()) {
        if (!o[`${e}Json`]) continue;
        toolList = [...toolList, ...getChatJsonList(o[`${e}Json`], i)];
      }
      o.toolList = toolList;
      return o;
    });
    state.listLoading = false;
    nextTick(() => {
      handleScroll(200);
    });
  });
}
function bindScroll() {
  const bodyRef = chatContentListRef.value;
  bodyRef?.addEventListener('scroll', () => {
    const atBottom = bodyRef.scrollHeight - bodyRef.scrollTop - bodyRef.clientHeight <= 10;
    state.shouldAutoScroll = state.isAutoScrolling ? true : atBottom;
  });
}
async function handleScroll(num = 0) {
  function scroll() {
    nextTick(() => {
      const ele: any = chatContentListRef.value;
      if (!ele) return;
      // 设置滚动条到最底部
      if (ele.scrollHeight > ele.clientHeight) ele.scrollTop = ele.scrollHeight;

      // 滚动结束后重置标志（兼容平滑滚动）
      const onScrollEnd = () => {
        state.isAutoScrolling = false;
        ele.removeEventListener('scrollend', onScrollEnd);
      };
      ele.addEventListener('scrollend', onScrollEnd, { once: true });

      // 降级方案：部分浏览器不支持 scrollend，用 setTimeout 兜底
      setTimeout(() => {
        if (ele) state.isAutoScrolling = false;
      }, 200);
    });
  }
  setTimeout(() => {
    scroll();
  }, num);
}
function startNewChat() {
  if (!state.chatList.length) return;
  if (state.loading) handleStopChat();
  state.chatList = [];
  state.chatId = '';
}
async function sendMessage(content) {
  if (state.loading) return;
  state.isClear = false;
  state.shouldAutoScroll = true;
  if (!content) return createMessage.warning('请输入问题描述');
  state.loading = true;
  const msgItem = { content, type: 1 };
  state.chatList.push(msgItem);
  nextTick(() => {
    handleScroll();
  });

  try {
    // 清空输入框
    state.messageContent = '';
    const aiMsg = {
      questionText: content,
      content: '',
      type: 0,
      loading: true,
    };
    state.chatList.push(aiMsg);
    handleScroll();

    const sendQuery: any = { keyword: content, chatId: state.chatId, enableSearch: state.enableSearch };
    if (props.isDebug) {
      sendQuery.versionId = props.versionId;
    } else {
      sendQuery.agentId = state.activeAgent.agentId;
    }
    const res = await sendChat(sendQuery);
    await renderChatByResult(res);
  } catch {
    updateChatFail('服务器错误，请稍后重试！');
  }
}
async function renderChatByResult(readableStream) {
  const reader = readableStream.getReader();
  const decoder = new TextDecoder('utf8');
  let buffer = '';
  let text = '';
  while (true) {
    const { done, value } = await reader.read();
    if (done) {
      state.requestId = '';
      state.loading = false;
      break;
    }
    let result = decoder.decode(value, { stream: true });
    result = buffer + result;
    const lines = result.split('\n\n');

    for (const line of lines) {
      const content = line.startsWith('data:') ? line.replace('data:', '').trim() : line;
      if (!content) {
        continue;
      }
      if (content === '[DONE]') return;
      if (!content.endsWith('}')) {
        buffer = buffer + content;
        continue;
      }
      buffer = '';
      const parse = JSON.parse(content);
      await renderText(parse, text).then((res) => {
        text = res.returnText || '';
      });
    }
  }
}
async function renderText(item, text) {
  let returnText = '';
  if (item.id) state.requestId = item.id;
  if (item.chatId) state.chatId = item.chatId;
  if (state.isClear) {
    handleStopChat();
    props.isDebug && delChatRecord(item.chatId);
    return {};
  }
  if (state.chatId && props.showHistory && !state.historyList.some((o) => o.id === state.chatId)) {
    getChatHistoryList();
  }
  // if (item.msgType === 'thinking') { }
  if (item.msgType === 'text') {
    const message = item?.content ?? '';
    text += message;
    text = convertMathDelimiters(text);
    returnText = text;
    setTimeout(async () => {
      await updateChat(state.chatList.length - 1, { content: text, loading: false, id: item.id });
    }, 10);
  }
  if (item.msgType === 'recommend') {
    const message = item?.content ?? '';
    const messageJson = message ? JSON.parse(message) : [];
    await updateChat(state.chatList.length - 1, { recommend: messageJson });
  }
  if (['knowledge', 'mcp', 'skills', 'tool'].includes(item.msgType)) {
    const message = item?.content ?? '';
    const messageJson = message ? JSON.parse(message) : [];
    const list = messageJson.map((o) => ({ ...o, type: item.msgType }));
    const oldList = state.chatList[state.chatList.length - 1]?.toolList || [];
    const newList = [...oldList, ...list];
    returnText = text;
    await updateChat(state.chatList.length - 1, { toolList: newList });
  }
  if (['createField', 'createFlow', 'createForm'].includes(item.msgType)) {
    const message = item?.content ?? '';
    await updateChat(state.chatList.length - 1, { [item.msgType]: message });
  }
  if (item.msgType === 'kingcmaioaAction') {
    if (props.isDebug) return createMessage.warning('调试场景下，不支持该动作');
    const message = item?.content ?? '';
    const messageJson = message ? JSON.parse(message) : {};
    handleReceiver(messageJson);
  }
  if (item.msgType === 'end') {
    setTimeout(() => {
      updateChat(state.chatList.length - 1, { final: true });
    }, 100);
  }
  if (item.msgType === 'error') {
    updateChatFail('服务器错误，请稍后重试！');
  }
  return { returnText };
}
function convertMathDelimiters(text) {
  // 块级公式：\[ 内容 \] -> $$\n内容\n$$
  let converted = text.replaceAll(/\\\[([\s\S]*?)\\\]/g, (_match, content) => {
    return `$$\n${content.trim()}\n$$`;
  });
  // 行内公式：\( 内容 \) -> $内容$
  converted = converted.replaceAll(/\\\(([\s\S]*?)\\\)/g, (_match, content) => {
    return `$${content.trim()}$`;
  });
  return converted;
}
async function updateChat(index, data) {
  if (!state.chatList.length || index < 0) return;
  const lastChatData = state.chatList[index];
  const newData = { ...lastChatData, ...data };
  setTimeout(async () => {
    state.chatList.splice(index, 1, newData);
    if (!state.shouldAutoScroll) return;
    await handleScroll(0);
  }, 0);
}
// 报错处理
async function updateChatFail(msg) {
  updateChat(state.chatList.length - 1, { content: msg, loading: false, final: true });
  state.loading = false;
}
function handleStop() {
  if (state.chatList[state.chatList.length - 1]?.loading) {
    state.chatList.pop();
  } else {
    updateChat(state.chatList.length - 1, { final: true });
  }
  state.loading = false;
}
// 停止消息
function handleStopChat() {
  if (!state.requestId) return;
  stopChat(state.requestId).then(() => {
    state.requestId = '';
    if (state.isClear) {
      state.chatList = [];
    }
    state.isClear = false;
    handleStop();
  });
}
// 开始编辑标题
function editTitle(item) {
  state.editId = item.id;
  nextTick(() => {
    (titleInputRef.value as any)?.[0]?.focus();
  });
}
function handleBlur() {
  (titleInputRef.value as any)?.[0]?.blur();
}
// 保存标题
function saveTitle() {
  let fullName = '';
  for (let i = 0; i < state.historyList.length; i++) {
    if (state.historyList[i].id === state.editId) {
      fullName = state.historyList[i].fullName;
    }
  }
  if (!state.editId) return;
  const query: any = { id: state.editId, fullName: fullName || '新对话' };
  updateHistory(query).then(() => {
    state.editId = '';
  });
}
// 切换智能体
function toggleAgent() {
  const index = state.agentList.findIndex((o) => o.enCode === props.source);
  if (index === -1) return;
  const item = state.agentList[index];
  handleSelectAgent(item);
}
function handleSelectAgent(item) {
  if (item.id === state.activeAgent?.id) return;
  state.activeAgent = item;
  const chatConfig = state.activeAgent.chartJson ? JSON.parse(state.activeAgent.chartJson) : {};
  updateChatConfig(chatConfig);
  nextTick(() => {
    startNewChat();
  });
}
function updateAgentList() {
  const agentList = state.defaultAgentList;
  const appEnCode = getKingcmaioaAppEnCode();
  const isChildApp = !!appEnCode && !['teamwork', 'workFlow'].includes(appEnCode) && appEnCode !== getRealKingcmaioaAppEnCode();
  let index = 0;
  if (isChildApp) {
    if (props.isAiField) {
      state.agentList = agentList.filter((o) => ['createField', 'mainSystem'].includes(o.enCode));
      index = state.agentList.findIndex((o) => o.enCode === 'createField');
    } else {
      state.agentList = agentList.filter((o) => o.enCode !== 'createField');
      if (props.source) {
        index = state.agentList.findIndex((o) => o.enCode === props.source);
      }
    }
  } else {
    state.agentList = agentList.filter((o) => o.enCode === 'mainSystem');
  }
  handleSelectAgent(state.agentList[index]);
}
function getAgentServiceList() {
  getAgentServiceSelector().then((res) => {
    const agentList = res.data.list;
    state.defaultAgentList = cloneDeep(agentList);
    if (!agentList.length) return;
    updateAgentList();
  });
}

onMounted(() => {
  if (!props.isDebug) {
    getAgentServiceList();
  }
  nextTick(() => {
    bindScroll();
  });
});
</script>
<template>
  <div class="ai-chat-warpper">
    <div class="ai-chat-history" v-if="showHistory">
      <div class="history-header">
        <span><i class="icon-ym icon-ym-historyChat mr-[4px]"></i>历史记录</span>
        <a-tooltip title="清空历史记录" :z-index="1000000">
          <a-button type="text" class="w-[32px] p-0 text-center" @click="delAllHistory">
            <i class="icon-ym icon-ym-clean text-[16px]"></i>
          </a-button>
        </a-tooltip>
      </div>
      <div class="history-search">
        <a-input :placeholder="$t('common.drawerSearchText')" allow-clear v-model:value="historyKeyword" @keyup.enter="getChatHistoryList">
          <template #suffix>
            <Search class="size-4" @click="getChatHistoryList" />
          </template>
        </a-input>
      </div>
      <div class="history-list">
        <ScrollContainer v-loading="historyLoading">
          <template v-if="historyList.length">
            <div
              v-for="(item, i) in historyList"
              :key="i"
              class="ai-history-item"
              :class="{ 'ai-history-item__active': chatId === item.id }"
              @click="toggleChat(item)">
              <div class="ai-history-item-main">
                <div class="ai-history-item-text">
                  <div class="ai-history-item-title" @click.stop v-if="editId === item.id">
                    <a-input
                      v-model:value.trim="item.fullName"
                      :maxlength="30"
                      @press-enter="handleBlur"
                      @blur="saveTitle"
                      ref="titleInputRef"
                      size="mini"
                      class="!h-[28px] !text-[14px]" />
                  </div>
                  <div class="ai-history-item-title" :title="item.fullName" v-else>{{ item.fullName }}</div>
                  <div class="ai-history-item-time">{{ formatToDate(item.creatorTime) }}</div>
                </div>
                <a-tooltip title="重命名" :z-index="1000000">
                  <a-button type="text" class="ai-history-item-btn ml-1" @click.stop="editTitle(item)">
                    <i class="icon-ym icon-ym-btn-edit"></i>
                  </a-button>
                </a-tooltip>
                <a-popconfirm title="确定删除此记录?" @confirm="delChatRecord(item.id)" :z-index="1000000">
                  <a-button type="text" class="ai-history-item-btn" @click.stop>
                    <i class="icon-ym icon-ym-btn-clearn"></i>
                  </a-button>
                </a-popconfirm>
              </div>
            </div>
          </template>
          <kingcmaioa-empty v-if="!historyList.length" description="暂无历史对话" />
        </ScrollContainer>
      </div>
    </div>
    <div class="ai-chat-main" :style="bgStyle">
      <div class="chat-content-list" ref="chatContentListRef">
        <template v-if="chatList.length">
          <div class="chat-content-list-item" v-for="(item, index) in chatList" :key="index" :class="{ 'chat-content-list-item--mine': item.type === 1 }">
            <div class="chat-content-list-user">
              <img :src="item.type === 1 ? getAuthMediaUrl(getUserInfo.headIcon) : robot" />
            </div>
            <div class="chat-content-list-text" v-if="item.type == 1">
              <p v-html="item.content" class="chat-content-list__msg--text"></p>
            </div>
            <ChatItem v-if="item.type !== 1" :item="item" :is-debug="isDebug" @send-message="sendMessage" />
          </div>
        </template>
        <div class="welcome-message" v-if="!chatList.length && !listLoading">
          <img src="@/assets/images/ai/hi.png" alt="AI助手头像" class="welcome-message-icon" />
          <div class="welcome-message-title" v-if="chatConfig.openScript">{{ chatConfig.openScript }}</div>
          <div class="welcome-message-title" v-else>我是KingcmaioaAI智能助手，有什么能帮助到您的吗？</div>
          <template v-if="chatConfig.openQuestion?.length > 0">
            <div class="welcome-message-subtitle">猜你想问</div>
            <div class="welcome-message-preset">
              <template v-for="(item, index) in chatConfig.openQuestion" :key="index">
                <div class="preset-item" v-if="item.question">
                  <span :title="item.question" @click="sendMessage(item.question)">{{ item.question }}</span>
                </div>
              </template>
            </div>
          </template>
        </div>
      </div>
      <div class="writeBox">
        <div class="toolBox">
          <a-dropdown :z-index="100000" placement="top" v-if="!isDebug && !isOldAi && agentList.length">
            <template #overlay>
              <a-menu>
                <a-menu-item v-for="(item, index) in agentList" :key="index" @click="handleSelectAgent(item)">
                  {{ item.fullName }}
                </a-menu-item>
              </a-menu>
            </template>
            <a-button type="text" class="toolBox-btn">{{ activeAgent?.fullName }}<DownOutlined /></a-button>
          </a-dropdown>
          <div v-else></div>
          <div class="toolBox-right">
            <a-button type="text" class="toolBox-btn ml-[4px]" v-for="(item, index) in instruct" :key="index" @click="sendMessage(item.content)">
              <i :class="item.icon"></i>{{ item.fullName }}
            </a-button>
            <a-dropdown :z-index="100000" placement="topRight">
              <template #overlay>
                <a-menu>
                  <a-menu-item v-for="(item, index) in instructMore" :key="index" @click="sendMessage(item.content)">
                    <i class="mr-[4px] text-[14px]" :class="item.icon"></i>{{ item.fullName }}
                  </a-menu-item>
                </a-menu>
              </template>
              <a-button type="text" class="toolBox-btn ml-[4px]" v-if="instructMore?.length">
                <i class="icon-ym icon-ym-more"></i>
              </a-button>
            </a-dropdown>
          </div>
        </div>
        <div class="writeBox-main">
          <kingcmaioa-textarea placeholder="请输入问题描述" v-model:value.trim="messageContent" :rows="3" @keyup.enter="sendMessage(messageContent)" />
          <div class="writeBox-main-actions">
            <div class="writeBox-main-actions-left">
              <div class="toggle-btn" :class="{ active: enableSearch }" @click="enableSearch = !enableSearch" v-if="chatConfig.enableSearch">
                <i class="icon-ym icon-ym-header-language mr-1"></i>全网检索
              </div>
            </div>
            <a-button :disabled="!messageContent" type="primary" @click="sendMessage(messageContent)" class="send-btn" v-if="!loading">
              <i class="icon-ym icon-ym-release"></i>
            </a-button>
            <a-button type="error" :disabled="!requestId" @click="handleStopChat()" class="send-btn" v-else>
              <i class="icon-ym icon-ym-stop"></i>
            </a-button>
          </div>
        </div>
      </div>
      <p class="chat-tip">内容由AI生成，仅供参考</p>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { computed, inject, ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';

import { usePreferences } from '@vben/preferences';

import { CopyOutlined, LoadingOutlined, SyncOutlined } from '@ant-design/icons-vue';
import { useClipboard } from '@vueuse/core';
import { omit } from 'lodash-es';
import MarkdownRender, { getMarkdown, parseMarkdownToStructure } from 'markstream-vue';

import { create as createForm } from '#/api/onlineDev/visualDev';
import { create as createFlow } from '#/api/workFlow/template';
import { buildFormData } from '#/components/FormGenerator/src/helper/formUtils';

import 'markstream-vue/index.css';
import 'katex/dist/katex.min.css';

defineOptions({ name: 'ChatItem' });

const props = defineProps({
  item: {
    type: Object,
    default: () => ({}),
  },
  isDebug: {
    type: Boolean,
    default: false,
  },
});

const emit = defineEmits(['sendMessage']);

const emitter: any = inject('emitter');
const { createMessage } = useMessage();
const { copy } = useClipboard({ legacy: true });
const { isDark } = usePreferences();
const md = getMarkdown('markstream-vue-chat');
const btnLoading = ref(false);
const activeKey = ref([]);

const nodes = computed(() => {
  return parseMarkdownToStructure(props.item?.content || '', md, { final: props.item.final });
});
const getBindValues = computed(() => {
  return {
    customId: 'markstream-vue-chat',
    nodes: nodes.value,
    isDark: isDark.value,
    codeBlockProps: { showHeader: true, showFontSizeButtons: true, showTooltips: true, showExpandButton: false, showPreviewButton: false },
  };
});

function sendMessage(text) {
  emit('sendMessage', text);
}
function handleCopy(text) {
  if (!text) return;
  copy(text);
  createMessage.success('复制成功');
}
// 创建表单
function handleCreateForm() {
  if (props.isDebug) {
    createMessage.warning('调试场景不支持创建');
    return;
  }
  if (btnLoading.value || !props.item.createForm) return;
  const createFormJson = JSON.parse(props.item.createForm);
  const dataForm = buildFormData(createFormJson.aiModelList || []);
  btnLoading.value = true;
  const query = { ...dataForm, ...omit(createFormJson, ['aiModelList']) };
  createForm(query)
    .then((res) => {
      if (res.data?.id) {
        emitter.emit('openFormDesign', res.data?.id);
        emitter.emit('closeAiHelperModal');
      }
      btnLoading.value = false;
    })
    .catch(() => {
      btnLoading.value = false;
    });
}
// 创建流程
function handleCreateFlow() {
  if (props.isDebug) {
    createMessage.warning('调试场景不支持创建');
    return;
  }
  if (btnLoading.value || !props.item.createFlow) return;
  const query = JSON.parse(props.item.createFlow);
  createFlow(query)
    .then((res) => {
      if (res.data) {
        emitter.emit('openFlowDesign', { ...query, id: res.data });
        emitter.emit('closeAiHelperModal');
      }
      btnLoading.value = false;
    })
    .catch(() => {
      btnLoading.value = false;
    });
}
// 插入字段
function handleCreateField() {
  if (props.isDebug) {
    createMessage.warning('调试场景不支持插入字段');
    return;
  }
  if (!props.item.createField) return;
  const data = JSON.parse(props.item.createField);
  emitter.emit('handleCreateField', data.aiModelList || []);
}
function getToolTypeText(type) {
  if (type === 'knowledge') return '知识库';
  if (type === 'mcp') return 'MCP';
  if (type === 'skills') return 'Skills';
  return '工具';
}
</script>
<template>
  <a-collapse
    expand-icon-position="end"
    v-model:active-key="activeKey"
    class="tool-box mb-2"
    :class="{ '!w-[160px]': !activeKey?.length }"
    v-if="item.toolList?.length">
    <a-collapse-panel>
      <template #header>
        <div class="tool-header" v-if="!activeKey?.length"><i class="icon-ym icon-ym-check-circle mr-2"></i>检索完成</div>
        <div class="select-none" v-else>收起检索内容</div>
      </template>
      <div class="tool-list">
        <div class="tool-item" v-for="(tool, index) in item.toolList" :key="index">
          <span class="tool-item-label" v-if="tool.type === 'knowledge'"><i class="icon-ym icon-ym-search1 mr-[10px]"></i>已检索</span>
          <span class="tool-item-label" v-else><i class="icon-ym icon-ym-invoke mr-[10px]"></i>已调用</span>
          <span v-if="activeKey?.length">{{ tool.fullName }}{{ getToolTypeText(tool.type) }}</span>
        </div>
      </div>
    </a-collapse-panel>
  </a-collapse>
  <div class="chat-content-list-text">
    <LoadingOutlined :style="{ fontSize: '20px', color: '#606266' }" v-if="item.loading" />
    <div class="chat-content-list__msg--text" v-else>
      <MarkdownRender v-bind="getBindValues" />
      <div class="mt-2" v-if="item.createForm && item?.final">
        是否要创建当前表结构
        <a-button class="ml-1" type="primary" @click="handleCreateForm">去创建</a-button>
      </div>
      <div class="mt-2" v-if="item.createFlow && item?.final">
        是否要创建当前流程
        <a-button class="ml-1" type="primary" @click="handleCreateFlow">去创建</a-button>
      </div>
      <div class="mt-2" v-if="item.createField && item?.final">
        是否要插入这些字段到表单
        <a-button class="ml-1" type="primary" @click="handleCreateField">插入字段</a-button>
      </div>
    </div>
    <template v-if="item?.final">
      <div class="chat-content-list-actions">
        <a-tooltip title="复制" :z-index="1000000" @click="handleCopy(item.content)" placement="bottom">
          <a-button type="text" class="action-btn">
            <CopyOutlined />
          </a-button>
        </a-tooltip>
        <a-tooltip title="重新生成" :z-index="1000000" @click="sendMessage(item.questionText)" placement="bottom">
          <a-button type="text" class="action-btn">
            <SyncOutlined />
          </a-button>
        </a-tooltip>
      </div>
      <div class="chat-content-list-preset" v-if="item?.recommend?.length">
        <div class="preset-item" v-for="(rItem, rIndex) in item.recommend" :key="rIndex">
          <span :title="rItem" @click="sendMessage(rItem)">{{ rItem }}</span>
        </div>
      </div>
    </template>
  </div>
</template>
<style lang="scss">
@use './style/markstream-vue.scss' as *;
</style>

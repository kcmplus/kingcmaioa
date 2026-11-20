<script lang="ts" setup>
import { onMounted, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';

import { CopyOutlined, DeleteOutlined, EditOutlined } from '@ant-design/icons-vue';

import { copyAgent, delAgent, getAgentList } from '#/api/aiCenter/aiAgent';
import { $t } from '#/locales';

import AgentDesign from './agentDesign/index.vue';
import Form from './Form.vue';

interface State {
  keyword: string;
  list: any[];
  listLoading: boolean;
}

defineOptions({ name: 'AiModelAiAgent' });

const state = reactive<State>({
  keyword: '',
  list: [],
  listLoading: false,
});
const { keyword, list, listLoading } = toRefs(state);
const { createMessage, createConfirm } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerAgentDesign, { openModal: openAgentDesign }] = useModal();

function addOrUpdateHandle(id = '') {
  openFormModal(true, { id });
}
function initData() {
  state.listLoading = true;
  getAgentList({ keyword: state.keyword })
    .then((res) => {
      state.list = res.data.list;
      state.listLoading = false;
    })
    .catch(() => {
      state.listLoading = false;
    });
}
function handleCopy(id) {
  copyAgent(id).then((res) => {
    createMessage.success(res.msg);
    initData();
  });
}
function handleDelete(id) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: $t('common.delTip'),
    onOk: () => {
      delAgent(id).then((res) => {
        createMessage.success(res.msg);
        initData();
      });
    },
  });
}
function handleDesign(record) {
  openAgentDesign(true, record);
}

onMounted(() => {
  initData();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content kingcmaioa-card-container">
        <div class="kingcmaioa-card-container-header">
          <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">新建</a-button>
          <div class="header-right">
            <a-input-search :placeholder="$t('common.enterKeyword')" allow-clear v-model:value="keyword" :bordered="false" @search="initData" />
          </div>
        </div>
        <div class="kingcmaioa-card-container-main" v-loading="listLoading">
          <ScrollContainer>
            <div class="kingcmaioa-card-container-list">
              <a-row :gutter="20">
                <a-col class="kingcmaioa-card-item" :sm="12" :md="8" :xl="6" v-for="item in list" :key="item.id" @click="handleDesign(item)">
                  <a-card hoverable>
                    <div class="kingcmaioa-card-item-main">
                      <div class="kingcmaioa-card-item-header">
                        <div class="kingcmaioa-card-item-icon" :style="{ backgroundColor: item.iconBackground || '#008cff' }">
                          <i :class="item.icon"></i>
                        </div>
                        <div class="kingcmaioa-card-item-header-text">
                          <p class="kingcmaioa-card-item-title" :title="item.fullName">{{ item.fullName }}</p>
                          <p class="kingcmaioa-card-item-sub-title" :title="item.creatorUserId">{{ item.creatorUserId }}</p>
                        </div>
                      </div>
                      <p class="kingcmaioa-card-item-desc">{{ item.description }}</p>
                      <div class="kingcmaioa-card-item-footer">
                        <div class="left-handle">
                          <a-tag :color="item.type == 1 ? 'warning' : 'processing'">{{ item.type == 1 ? '自定义' : '内置' }}</a-tag>
                          <a-tag :color="item.state == 1 ? 'success' : ''">{{ item.state == 1 ? '已发布' : '未发布' }}</a-tag>
                        </div>
                        <div class="right-handle">
                          <a-tooltip placement="bottom" title="编辑">
                            <EditOutlined class="ml-[6px]" @click.stop="addOrUpdateHandle(item.id)" />
                          </a-tooltip>
                          <a-tooltip placement="bottom" title="复制">
                            <CopyOutlined class="ml-[6px]" @click.stop="handleCopy(item.id)" v-if="item.state == 1" />
                          </a-tooltip>
                          <a-tooltip placement="bottom" title="删除">
                            <DeleteOutlined class="ml-[6px]" @click.stop="handleDelete(item.id)" v-if="item.type == 1" />
                          </a-tooltip>
                        </div>
                      </div>
                    </div>
                  </a-card>
                </a-col>
              </a-row>
            </div>
            <kingcmaioa-empty v-if="!list.length" />
          </ScrollContainer>
        </div>
      </div>
    </div>
    <Form @register="registerForm" @reload="initData" @design="handleDesign" />
    <AgentDesign @register="registerAgentDesign" @reload="initData" />
  </div>
</template>

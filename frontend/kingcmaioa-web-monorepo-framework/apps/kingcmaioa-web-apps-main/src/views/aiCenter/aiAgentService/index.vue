<script lang="ts" setup>
import { onMounted, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';

import { DeleteOutlined, EditOutlined } from '@ant-design/icons-vue';

import { delAgentService, getAgentServiceList } from '#/api/aiCenter/aiAgentService';
import { $t } from '#/locales';

import Form from './Form.vue';

interface State {
  keyword: string;
  list: any[];
  listLoading: boolean;
}

defineOptions({ name: 'AiModelAiAgentService' });

const state = reactive<State>({
  keyword: '',
  list: [],
  listLoading: false,
});
const { keyword, list, listLoading } = toRefs(state);
const { createMessage, createConfirm } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();

function addOrUpdateHandle(id = '') {
  openFormModal(true, { id });
}
function initData() {
  state.listLoading = true;
  getAgentServiceList({ keyword: state.keyword })
    .then((res) => {
      state.list = res.data.list;
      state.listLoading = false;
    })
    .catch(() => {
      state.listLoading = false;
    });
}
function handleDelete(id) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: $t('common.delTip'),
    onOk: () => {
      delAgentService(id).then((res) => {
        createMessage.success(res.msg);
        initData();
      });
    },
  });
}

onMounted(() => {
  initData();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-alert !border-0">
        <a-alert show-icon type="warning">
          <template #message>系统内置的智能服务可修改智能体，自定义的智能服务需根据实际使用场景自行编写代码调用服务。</template>
        </a-alert>
      </div>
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
                <a-col class="kingcmaioa-card-item" :sm="12" :md="8" :xl="6" v-for="item in list" :key="item.id">
                  <a-card hoverable>
                    <div class="kingcmaioa-card-item-main">
                      <div class="kingcmaioa-card-item-header">
                        <div class="kingcmaioa-card-item-header-text">
                          <p class="kingcmaioa-card-item-title" :title="item.fullName">使用场景：{{ item.fullName }}</p>
                          <p class="kingcmaioa-card-item-sub-title mb-1" :title="item.enCode">编码：{{ item.enCode }}</p>
                          <p class="kingcmaioa-card-item-sub-title" :title="item.agentName">智能体：{{ item.agentName }}</p>
                        </div>
                      </div>
                      <p class="kingcmaioa-card-item-desc">{{ item.description }}</p>
                      <div class="kingcmaioa-card-item-footer">
                        <div class="left-handle">
                          <a-tag :color="item.type == 1 ? 'warning' : 'processing'">{{ item.type == 1 ? '自定义' : '内置' }}</a-tag>
                        </div>
                        <div class="right-handle">
                          <a-tooltip placement="bottom" title="编辑">
                            <EditOutlined class="ml-[6px]" @click.stop="addOrUpdateHandle(item.id)" />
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
    <Form @register="registerForm" @reload="initData" />
  </div>
</template>

<script lang="ts" setup>
import { onMounted, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';
import { formatToDateTime } from '@kingcmaioa/utils';

import { DeleteOutlined } from '@ant-design/icons-vue';

import { delKnowledge, getKnowledgeList } from '#/api/aiCenter/aiKnowledge';
import { $t } from '#/locales';

import Form from './Form.vue';
import Library from './library/index.vue';

interface State {
  keyword: string;
  list: any[];
  listLoading: boolean;
}

defineOptions({ name: 'AiModelAiKnowledge' });

const state = reactive<State>({
  keyword: '',
  list: [],
  listLoading: false,
});
const { keyword, list, listLoading } = toRefs(state);
const { createMessage, createConfirm } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerLibrary, { openModal: openLibrary }] = useModal();

function addOrUpdateHandle(id = '') {
  openFormModal(true, { id });
}
function initData() {
  state.listLoading = true;
  getKnowledgeList({ keyword: state.keyword })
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
      delKnowledge(id).then((res) => {
        createMessage.success(res.msg);
        initData();
      });
    },
  });
}
function handleDesign(record) {
  openLibrary(true, record);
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
                          <p class="kingcmaioa-card-item-sub-title" :title="item.creatorUser">{{ item.creatorUserId }}</p>
                        </div>
                      </div>
                      <p class="kingcmaioa-card-item-desc">{{ item.description }}</p>
                      <div class="kingcmaioa-card-item-footer">
                        <div class="left-handle">{{ formatToDateTime(item.lastModifyTime || item.creatorTime) }}</div>
                        <div class="right-handle">
                          <a-tooltip placement="top" title="删除">
                            <DeleteOutlined class="ml-[6px]" @click.stop="handleDelete(item.id)" />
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
    <Library @register="registerLibrary" @reload="initData" />
  </div>
</template>

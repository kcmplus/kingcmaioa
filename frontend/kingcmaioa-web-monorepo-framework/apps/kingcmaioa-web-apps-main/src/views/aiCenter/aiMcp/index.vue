<script lang="ts" setup>
import { onMounted, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';

import { CloudDownloadOutlined, DeleteOutlined, EditOutlined } from '@ant-design/icons-vue';

import { delMcp, getMcpList, syncMcp } from '#/api/aiCenter/aiMcp';
import { $t } from '#/locales';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

import Detail from './Detail.vue';
import Form from './Form.vue';

interface State {
  keyword: string;
  list: any[];
  listLoading: boolean;
}

defineOptions({ name: 'AiModelAiMcp' });

const state = reactive<State>({
  keyword: '',
  list: [],
  listLoading: false,
});
const { keyword, list, listLoading } = toRefs(state);
const { createMessage, createConfirm } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerDetail, { openModal: openDetailModal }] = useModal();

function addOrUpdateHandle(id = '') {
  openFormModal(true, { id });
}
// 同步Mcp
function handleSync(id) {
  syncMcp(id).then((res) => {
    createMessage.success(res.msg);
    initData();
  });
}
function initData() {
  state.listLoading = true;
  getMcpList({ keyword: state.keyword })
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
      delMcp(id).then((res) => {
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
                <a-col class="kingcmaioa-card-item" :sm="12" :md="8" :xl="6" v-for="item in list" :key="item.id" @click="openDetailModal(true, { id: item.id })">
                  <a-card hoverable>
                    <div class="kingcmaioa-card-item-main">
                      <div class="kingcmaioa-card-item-header">
                        <img :src="getAuthMediaUrl(item.icon)" class="kingcmaioa-card-item-illustration" />
                        <div class="kingcmaioa-card-item-header-text">
                          <p class="kingcmaioa-card-item-title" :title="item.fullName">{{ item.fullName }}</p>
                        </div>
                      </div>
                      <p class="kingcmaioa-card-item-desc">{{ item.description }}</p>
                      <div class="kingcmaioa-card-item-footer">
                        <div class="left-handle">
                          <a-tag :color="item.state ? 'success' : 'warning'">{{ item.state ? '已同步' : '未同步' }}</a-tag>
                          <a-tag>{{ item.num }}个工具</a-tag>
                        </div>
                        <div class="right-handle">
                          <a-tooltip placement="bottom" title="同步">
                            <CloudDownloadOutlined class="ml-[6px]" @click.stop="handleSync(item.id)" />
                          </a-tooltip>
                          <a-tooltip placement="bottom" title="编辑">
                            <EditOutlined class="ml-[6px]" @click.stop="addOrUpdateHandle(item.id)" />
                          </a-tooltip>
                          <a-tooltip placement="bottom" title="删除">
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
    <Form @register="registerForm" @reload="initData" />
    <Detail @register="registerDetail" />
  </div>
</template>

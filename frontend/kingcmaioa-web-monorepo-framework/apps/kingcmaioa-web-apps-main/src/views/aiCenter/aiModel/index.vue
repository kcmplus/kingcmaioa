<script lang="ts" setup>
import { onMounted, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { usePopup } from '@kingcmaioa/ui/popup';
import { formatToDateTime } from '@kingcmaioa/utils';

import { DeleteOutlined } from '@ant-design/icons-vue';

import { delAiSupplier, getAiSupplierList } from '#/api/aiCenter/aiModel';
import { $t } from '#/locales';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

import Form from './Form.vue';

interface State {
  keyword: string;
  list: any[];
  listLoading: boolean;
}

defineOptions({ name: 'AiCenterAiModel' });

const state = reactive<State>({
  keyword: '',
  list: [],
  listLoading: false,
});
const { keyword, list, listLoading } = toRefs(state);
const { createMessage, createConfirm } = useMessage();
const [registerForm, { openPopup: openFormPopup }] = usePopup();

function addOrUpdateHandle(id = '') {
  openFormPopup(true, { id });
}
function handleDelete(id) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: $t('common.delTip'),
    onOk: () => {
      delAiSupplier(id).then((res) => {
        createMessage.success(res.msg);
        initData();
      });
    },
  });
}
function initData() {
  state.listLoading = true;
  getAiSupplierList({ keyword: state.keyword })
    .then((res) => {
      state.list = res.data.list;
      state.listLoading = false;
    })
    .catch(() => {
      state.listLoading = false;
    });
}

onMounted(() => {
  initData();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content kingcmaioa-card-container ai-model-container">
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
                <a-col class="kingcmaioa-card-item" :sm="12" :md="8" :xl="6" v-for="item in list" :key="item.id" @click.stop="addOrUpdateHandle(item.id)">
                  <a-card hoverable>
                    <div class="kingcmaioa-card-item-main">
                      <div class="kingcmaioa-card-item-header">
                        <img :src="getAuthMediaUrl(item.icon)" class="kingcmaioa-card-item-illustration" />
                        <div class="kingcmaioa-card-item-header-text">
                          <p class="kingcmaioa-card-item-title" :title="item.fullName">{{ item.fullName }}</p>
                          <div class="right-handle">
                            <a-tooltip placement="top" title="删除">
                              <DeleteOutlined class="ml-[6px]" @click.stop="handleDelete(item.id)" />
                            </a-tooltip>
                          </div>
                        </div>
                      </div>
                      <div class="kingcmaioa-card-item-cell mt-[10px]"><span>编码</span>{{ item.enCode }}</div>
                      <div class="kingcmaioa-card-item-cell"><span>创建人</span>{{ item.creatorUserId }}</div>
                      <div class="kingcmaioa-card-item-cell"><span>创建时间</span>{{ formatToDateTime(item.creatorTime) }}</div>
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
<style lang="scss" scoped>
.ai-model-container {
  .kingcmaioa-card-item-header-text {
    display: flex;
    align-items: center;

    .kingcmaioa-card-item-title {
      flex: 1;
      min-width: 0;
    }

    .right-handle {
      display: flex;
      flex-shrink: 0;
      align-items: center;
    }
  }
}
</style>

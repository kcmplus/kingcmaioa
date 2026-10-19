<script lang="ts" setup>
import { nextTick, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formatToDateTime } from '@kingcmaioa/utils';

import { Modal as AModal } from 'ant-design-vue';

import { confirmReceipt, getInfo, getReceiptList, readInfo } from '#/api/system/message';
import { $t } from '#/locales';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

interface State {
  dataForm: any;
  type: number;
  visible: boolean;
  receiptList?: any[];
  keyword: string;
  receiptCount?: number;
  loading?: boolean;
}

const state = reactive<State>({
  dataForm: {
    id: '',
    title: '',
    creatorUser: '',
    creatorTime: '',
    bodyText: '',
    files: [],
  },
  type: 0,
  visible: false,
  receiptList: [],
  keyword: '',
  receiptCount: 0,
  loading: false,
});
const { createMessage } = useMessage();
const [registerModal, { changeLoading }] = useModalInner(init);
const [registerForm, { resetFields }] = useForm({
  baseColProps: { span: 8 },
  showActionButtonGroup: true,
  showAdvancedButton: true,
  compact: true,
  schemas: [
    {
      field: 'keyword',
      label: '关键词',
      component: 'Input',
      componentProps: {
        placeholder: '请输入关键词',
        submitOnPressEnter: true,
      },
    },
  ],
});

function init(data) {
  changeLoading(true);
  state.type = data.type || 0;
  const method = data.type == 1 ? readInfo : getInfo;
  method(data.id).then((res) => {
    state.dataForm = res.data || {};
    state.dataForm.releaseTime = state.dataForm.releaseTime ? formatToDateTime(state.dataForm.releaseTime) : '';
    state.dataForm.files = state.dataForm.files ? JSON.parse(state.dataForm.files) : [];
    changeLoading(false);
    if (!state.type) getReceiptUserList(true);
  });
}
function getReceiptUserList(isInit = false) {
  state.loading = true;
  const query = { id: state.dataForm.id, keyword: state.keyword };
  getReceiptList(query)
    .then((res) => {
      state.receiptList = res.data?.list || [];
      if (isInit) state.receiptCount = state.receiptList?.length || 0;
      state.loading = false;
    })
    .catch(() => {
      state.loading = false;
    });
}
function handleReceipt() {
  confirmReceipt(state.dataForm.id).then((res) => {
    createMessage.success(res.msg);
    if (res.code === 200) state.dataForm.replyStatus = 2;
  });
}
function openModal() {
  state.visible = true;
  state.keyword = '';
  nextTick(() => {
    resetFields();
  });
}
function handleSubmit(values) {
  state.keyword = values?.keyword || '';
  getReceiptUserList();
}
function handleReset() {
  state.keyword = '';
  getReceiptUserList();
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :width="800" :title="$t('common.detailText')" :min-height="300" :footer="null" class="notice-modal">
    <div class="notice-wrapper">
      <h1 class="title">{{ state.dataForm.title }}</h1>
      <div class="info">
        <span v-if="state.dataForm.releaseTime">{{ state.dataForm.releaseTime }}</span>
        <span>{{ state.dataForm.releaseUser }}</span>
      </div>
      <div class="pb-[10px] pt-[20px]">
        <p class="pb-[8px]" v-if="state.dataForm.excerpt">{{ state.dataForm.excerpt }}</p>
        <div class="main" v-html="state.dataForm.bodyText"></div>
      </div>
      <div class="file-list" v-if="state.dataForm.files.length">
        <KingcmaioaUploadFile v-model:value="state.dataForm.files" disabled detailed />
      </div>
      <a-tooltip placement="top" title="回执详情" v-if="!state.type && state.dataForm.isReply">
        <div class="receipt-badge" @click="openModal()">已回执 {{ state.receiptCount ?? 0 }}</div>
      </a-tooltip>
      <template v-if="state.type">
        <div class="receipt-btn" :class="{ 'receipt-margin': !state.dataForm.files.length, 'receipt-color': state.dataForm.replyStatus == 2 }">
          <span v-if="state.dataForm.replyStatus == 2"><i class="icon-ym icon-ym-extend-check-circle-o text-[14px]"></i>已回执</span>
          <a-button v-if="state.dataForm.replyStatus == 1" type="primary" size="mini" @click="handleReceipt()">点击回执</a-button>
        </div>
      </template>
      <AModal v-model:open="state.visible" title="回执详情" width="800px" :mask-closable="false">
        <template #footer>
          <a-button @click="state.visible = false">返回</a-button>
        </template>
        <div class="kingcmaioa-content-wrapper notice-receipt">
          <div class="kingcmaioa-content-wrapper-center">
            <BasicForm class="search-receipt" @register="registerForm" @submit="handleSubmit" @reset="handleReset" />
            <div class="receipt-list">
              <ScrollContainer class="h-full" :loading="state.loading" v-if="state.receiptList && state.receiptList.length">
                <div class="receipt-item-main" v-for="item in state.receiptList" :key="item.id">
                  <a-avatar :size="48" :src="getAuthMediaUrl(item.headIcon)" class="receipt-item-headIcon" />
                  <div class="receipt-item-content">
                    <div class="receipt-item-text">
                      <span class="receipt-item-label">用户</span>
                      <span class="receipt-item-value">{{ item.replyUser }}</span>
                    </div>
                    <div class="receipt-item-text">
                      <span class="receipt-item-label">回执时间</span>
                      <span class="receipt-item-value">{{ formatToDateTime(item.replyTime, 'YYYY-MM-DD HH:mm:ss') }}</span>
                    </div>
                  </div>
                </div>
              </ScrollContainer>
              <div v-else class="no-data"><kingcmaioa-empty /></div>
            </div>
          </div>
        </div>
      </AModal>
    </div>
  </BasicModal>
</template>
<style lang="scss" scoped>
.notice-wrapper {
  .title {
    margin-bottom: 0;
    font-size: 18px;
    font-weight: normal;
    text-align: center;
  }

  .info {
    padding-bottom: 10px;
    line-height: 35px;
    color: var(--text-color-label);
    text-align: center;
    border-bottom: 1px solid var(--border-color-base1);

    span {
      padding: 0 10px;
    }
  }

  .main {
    min-height: 280px;
    overflow: auto;
    line-height: 22px;
  }

  .file-list {
    padding: 10px 0 30px;
    border-top: 1px solid var(--border-color-base1);
  }

  .receipt-badge {
    position: absolute;
    bottom: 10px;
    left: 10px;
    padding: 6px 10px;
    font-size: 13px;
    color: var(--primary-color);
    cursor: pointer;
  }

  .receipt-btn {
    padding: 10px 0;
    margin: -25px 0 20px;
    text-align: right;

    &.receipt-margin {
      padding: 10px 0;
      margin: -50px 0 20px;
      border-top: 1px solid var(--border-color-base1);
    }

    &.receipt-color {
      color: var(--primary-color);
    }
  }
}

.notice-receipt {
  .search-receipt {
    padding: 10px;
  }

  .receipt-list {
    height: 450px !important;
    padding: 0 10px;
    overflow: auto;

    .receipt-item-main {
      display: flex;
      align-items: center;
      padding: 16px;
      margin-bottom: 12px;
      border: 1px solid var(--border-color-base1);
      border-radius: 8px;
    }

    .receipt-item-headIcon {
      margin-right: 16px;
    }

    .receipt-item-text {
      display: flex;
      margin-bottom: 8px;
    }

    .receipt-item-text:last-child {
      margin-bottom: 0;
    }

    .receipt-item-label {
      width: 100px;
      color: var(--text-color-base);
    }

    .receipt-item-value {
      color: var(--text-color-base);
    }
  }

  .no-data {
    display: flex;
    align-items: center;
    justify-content: center;
    height: 100%;
  }
}
</style>
<style lang="scss">
.notice-modal {
  .ant-modal-body > .scrollbar {
    padding: 10px 20px 0 !important;
  }
}
</style>

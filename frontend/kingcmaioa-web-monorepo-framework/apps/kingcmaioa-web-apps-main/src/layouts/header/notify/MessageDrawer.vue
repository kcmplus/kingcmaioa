<script lang="ts" setup>
import type { ScrollActionType } from '@kingcmaioa/ui';

import { inject, nextTick, reactive, ref, toRefs, unref } from 'vue';
import { useRouter } from 'vue-router';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { BasicDrawer, useDrawerInner } from '@kingcmaioa/ui/drawer';
import { useModal } from '@kingcmaioa/ui/modal';
import { encryptByBase64, openWindow, toDateValue } from '@kingcmaioa/utils';

import { useDebounceFn } from '@vueuse/core';
import { Badge } from 'ant-design-vue';

import { getConfigData } from '#/api/onlineDev/visualDev';
import { getCategoryTree } from '#/api/system/businessCategory';
import { getMessageList, readAllMsg, readInfo as readMsgInfo } from '#/api/system/message';
import { getScheduleDetail } from '#/api/teamwork/schedule';
import { useWebSocket } from '#/hooks/web/useWebSocket';
import { $t } from '#/locales';
import { tryOpenBizTodoFromBody } from '#/utils/bizTodoOpen';
import { APP_BACKEND_PREFIX, APP_PREFIX } from '#/utils/constants';
import { getSystemUrlPrefix } from '#/utils/kingcmaioa';
import Form from '#/views/common/dynamicModel/list/Form.vue';
import Detail from '#/views/msgCenter/notice/Detail.vue';
import ScheduleDetail from '#/views/teamwork/schedule/Detail.vue';

interface State {
  finish: boolean;
  loading: boolean;
  listQuery: any;
  list: any[];
  isNoRead: boolean;
  messageType: any[];
}
const emit = defineEmits(['register', 'readMsg']);
const emitter: any = inject('emitter');
const router = useRouter();
const formRef = ref<any>(null);
const { createMessage, createConfirm } = useMessage();
const [registerDetail, { openModal: openDetailModal }] = useModal();
const [registerScheduleDetail, { openModal: openScheduleDetailModal }] = useModal();
const [registerDrawer, { closeDrawer, getOpen }] = useDrawerInner(init);
const infiniteBody = ref<Nullable<ScrollActionType>>(null);
const debounceInitData = useDebounceFn(initData, 300);
const state = reactive<State>({
  finish: false,
  loading: false,
  listQuery: {
    keyword: '',
    currentPage: 1,
    pageSize: 20,
    sort: 'desc',
    category: '',
    isRead: 0,
  },
  list: [],
  isNoRead: true,
  messageType: [],
});
const { list, listQuery, isNoRead, messageType, loading } = toRefs(state);
const { onWebSocket } = useWebSocket();

onWebSocket((data: any) => {
  // 消息推送（消息公告用的）
  if (data.method == 'messagePush' && unref(getOpen)) debounceInitData();
});

function init() {
  state.listQuery.isRead = 0;
  state.listQuery.keyword = '';
  state.listQuery.category = '';
  state.isNoRead = true;
  initData();
  nextTick(() => {
    bindScroll();
    initMessageType();
  });
}
function initData() {
  state.finish = false;
  state.listQuery.currentPage = 1;
  state.list = [];
  getMsgList();
}
function initMessageType() {
  const all = { id: '', fullName: '全部', enCode: '' };
  getCategoryTree(1).then((res) => {
    const list = res.data.list || [];
    state.messageType = [all, ...list];
  });
}
function bindScroll() {
  const bodyRef = infiniteBody.value;
  const vBody = bodyRef?.getScrollWrap();
  vBody?.addEventListener('scroll', () => {
    if (vBody.scrollHeight - vBody.clientHeight - vBody.scrollTop <= 200 && !state.loading && !state.finish) {
      state.listQuery.currentPage += 1;
      getMsgList();
    }
  });
}
function getMsgList() {
  state.loading = true;
  getMessageList(state.listQuery).then((res) => {
    if (res.data.list.length < state.listQuery.pageSize) state.finish = true;
    state.list = [...state.list, ...res.data.list];
    state.loading = false;
  });
}
function readInfo(item) {
  readMsgInfo(item.id).then((res) => {
    if (item.isRead == '0') {
      item.isRead = '1';
      emit('readMsg');
    }
    let bodyText: any = {};
    if ([2, 4, 5, 6].includes(item.type) && res.data.bodyText) {
      bodyText = JSON.parse(res.data.bodyText);
    }

    switch (item.type) {
      case 1:
      case 3: {
        openDetailModal(true, { id: item.id, type: 1 });
        break;
      }
      case 2: {
        if (!res.data.bodyText) return;
        if (item.flowType == 2) {
          if (bodyText.type == 0) return;
          closeDrawer();
          emitter.emit('openProfileModal', { activeKey: 'entrust', subActiveKey: bodyText.type });
        } else {
          closeDrawer();
          router.push(`/workFlowDetail?config=${encodeURIComponent(encryptByBase64(res.data.bodyText))}`);
        }
        break;
      }
      case 4: {
        if (bodyText.type == 3) return;
        getScheduleDetail(bodyText.groupId, bodyText.id).then(() => {
          openScheduleDetailModal(true, { id: bodyText.id, groupId: bodyText.groupId });
        });
        break;
      }
      case 5: {
        // 业务待办：与控制台一致，新窗口打开对应表单列表并定位数据
        if (tryOpenBizTodoFromBody(bodyText)) {
          closeDrawer();
          break;
        }
        const formTemplateId = bodyText.formTemplateId || '';
        const formDataId = bodyText.formDataId || '';
        if (!formTemplateId || !formDataId) return;
        closeDrawer();
        getConfigData(formTemplateId).then((res) => {
          if (res.code !== 200 || !res.data) return;
          const formConf = JSON.parse(res.data.formData);
          formConf.popupType = 'general';
          formConf.hasConfirmAndAddBtn = false;
          const data = {
            id: formDataId,
            modelId: formTemplateId,
            menuId: '',
            formConf,
            useFormPermission: false,
            showMoreBtn: false,
            title: res.data.fullName,
          };
          formRef.value?.init(data);
        });
        break;
      }
      case 6: {
        bodyText.appCode && openSystem(bodyText.appCode);
        break;
      }
      default: {
        break;
      }
    }
  });
}
function openSystem(enCode) {
  const url = getSystemUrlPrefix() + APP_PREFIX + APP_BACKEND_PREFIX + enCode;
  if (url) openWindow(url);
}
function onTabChange() {
  state.listQuery.keyword = '';
  initData();
}
function onIsReadChange(val) {
  state.listQuery.isRead = val ? 0 : '';
  initData();
}
function handleSearch() {
  initData();
}
async function handleClose() {
  const bodyRef = infiniteBody.value;
  const vBody = bodyRef?.getScrollWrap();
  vBody?.removeEventListener('scroll', () => {});
  return true;
}
function gotoCenter() {
  closeDrawer();
  router.push('/messageRecord');
}
function readAll() {
  createConfirm({
    iconType: 'warning',
    title: '提示',
    content: `您确定全部标识为已读状态, 是否继续?`,
    onOk: () => {
      const query = {
        keyword: state.listQuery.keyword,
        category: state.listQuery.category,
        isRead: state.isNoRead ? 0 : '',
      };
      readAllMsg(query).then((res) => {
        createMessage.success(res.msg);
        emit('readMsg', true);
        if (state.isNoRead) {
          initData();
        } else {
          for (let i = 0; i < state.list.length; i++) {
            state.list[i].isRead = '1';
          }
        }
      });
    },
  });
}
</script>
<template>
  <BasicDrawer v-bind="$attrs" :close-func="handleClose" class="full-drawer message-drawer" title="站内消息" width="340px" @register="registerDrawer">
    <div class="tool">
      <a-input-search v-model:value="listQuery.keyword" :placeholder="$t('common.drawerSearchText')" allow-clear @search="handleSearch" />
    </div>
    <a-tabs v-model:active-key="listQuery.category" size="small" :tab-bar-gutter="20" @change="onTabChange">
      <a-tab-pane :key="item.id" :tab="item.fullName" v-for="item in messageType" />
    </a-tabs>
    <ScrollContainer ref="infiniteBody" class="msg-list" v-loading="loading && listQuery.currentPage === 1">
      <template v-if="list.length">
        <div v-for="(item, i) in list" :key="i" :title="item.title" class="msg-list-item" @click="readInfo(item)">
          <div class="msg-list-item-main">
            <Badge :dot="item.isRead != '1'" status="warning">
              <i v-if="item.enCode == 'app'" class="icon-ym icon-ym-route-appMenu item-icon app-icon"></i>
              <i v-else-if="item.enCode == 'flow'" class="icon-ym icon-ym-generator-flow item-icon flow-icon"></i>
              <i v-else-if="item.enCode == 'sys'" class="icon-ym icon-ym-flow-node-system-task item-icon sys-icon"></i>
              <i v-else-if="item.enCode == 'announce'" class="icon-ym icon-ym-generator-notice item-icon notice-icon"></i>
              <i v-else class="icon-ym icon-ym-tree-normal1 item-icon other-icon"></i>
            </Badge>
            <div class="msg-list-txt">
              <p class="title">
                <span class="title-left">{{ item.title }}</span>
              </p>
              <p class="name">
                <span class="content">{{ item.releaseUser }}</span>
                <span class="time">{{ toDateValue(item.releaseTime) }}</span>
              </p>
            </div>
          </div>
        </div>
      </template>
      <kingcmaioa-empty v-if="!list.length" />
    </ScrollContainer>
    <div class="bottom-box">
      <div class="bottom-box-item bottom-box-item-left">
        <a-switch v-model:checked="isNoRead" size="small" @change="onIsReadChange" />
        只显示未读
      </div>
      <div class="bottom-box-item">
        <a-tooltip title="全部已读">
          <a-button class="bottom-box-item-btn" type="text" @click="readAll">
            <i class="icon-ym icon-ym-msg-read-all"></i>
          </a-button>
        </a-tooltip>
        <a-tooltip title="站内消息">
          <a-button class="bottom-box-item-btn" type="text" @click="gotoCenter">
            <i class="icon-ym icon-ym-more"></i>
          </a-button>
        </a-tooltip>
      </div>
    </div>
    <Form ref="formRef" />
    <Detail @register="registerDetail" />
    <ScheduleDetail @register="registerScheduleDetail" />
  </BasicDrawer>
</template>
<style lang="scss">
.message-drawer {
  .ant-drawer-title {
    display: flex;
    align-items: center;
    justify-content: space-between;

    .link-text {
      font-size: 14px;
    }
  }

  .ant-input-search {
    .ant-input-affix-wrapper {
      border: none !important;
      border-radius: 0;

      &.ant-input-affix-wrapper-focused {
        box-shadow: unset;
      }
    }

    .ant-btn {
      height: 31px;
      border: none !important;
      border-radius: 0;
    }
  }

  .tool {
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 40px;
    border-bottom: 1px solid var(--border-color-base1);
  }

  .ant-tabs {
    .ant-tabs-nav {
      padding-left: 20px;
      margin-bottom: 0;
    }
  }

  .bottom-box {
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 50px;
    padding: 0 20px;
    font-size: 14px;
    border-top: 1px solid var(--border-color-base1);

    .bottom-box-item {
      display: flex;
      align-items: center;
      justify-content: space-between;
      cursor: pointer;

      &.bottom-box-item-left {
        color: var(--text-color-label);
      }

      .ant-switch {
        margin-right: 10px;
      }

      .bottom-box-item-btn {
        width: 30px !important;
        padding: 0 !important;
        margin-left: 10px;
        text-align: center;
      }
    }
  }

  .msg-list {
    height: calc(100% - 128px);
  }

  .msg-list-item {
    position: relative;
    display: block;
    padding: 0 20px;
    background-color: var(--component-background);

    &:hover {
      background-color: var(--hover-background);
    }

    .msg-list-item-main {
      display: flex;
      align-items: center;
      height: 60px;
      cursor: pointer;
      border-bottom: 1px solid var(--border-color-base1);
    }

    .item-icon {
      display: inline-block;
      width: 36px;
      height: 36px;
      font-size: 22px;
      line-height: 36px;
      color: #fff;
      text-align: center;
      background-color: #1890ff;
      border-radius: 50%;

      &.app-icon {
        background-color: #46d9b7;
      }

      &.flow-icon {
        background-color: #f8a858;
      }

      &.sys-icon {
        background-color: #f76363;
      }

      &.notice-icon {
        background-color: #e09f0c;
      }

      &.schedule-icon {
        background-color: #77f;
      }

      &.form-icon {
        background-color: #ea7453;
      }

      &.other-icon {
        background-color: #5792f2;
      }
    }

    .msg-list-txt {
      flex: 1;
      min-width: 0;
      padding-top: 1px;
      margin-left: 14px;
      overflow: hidden;

      .title {
        display: flex;
        align-items: center;
        justify-content: space-between;
        height: 20px;
        margin-bottom: 5px;
        overflow: auto;
        overflow: hidden;
        font-size: 14px;
        line-height: 20px;

        .title-left {
          flex: 1;
          min-width: 0;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
        }
      }

      .name {
        display: flex;
        align-items: center;
        justify-content: space-between;
        height: 18px;
        font-size: 12px;
        color: var(--text-color-secondary);

        .content {
          display: inline-block;
          flex: 1;
          min-width: 0;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
        }

        .time {
          flex-shrink: 0;
          margin-left: 5px;
        }
      }
    }
  }
}
</style>

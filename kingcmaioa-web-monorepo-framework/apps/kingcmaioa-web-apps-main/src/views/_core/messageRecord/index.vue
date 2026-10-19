<script lang="ts" setup>
import type { BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, inject, nextTick, onMounted, reactive, ref, toRefs, watch } from 'vue';
import { useRouter } from 'vue-router';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';
import { encryptByBase64, openWindow } from '@kingcmaioa/utils';

import { DownOutlined } from '@ant-design/icons-vue';

import { getConfigData } from '#/api/onlineDev/visualDev';
import { getCategorySelector, getCategoryTree } from '#/api/system/businessCategory';
import { delMsgRecord, getMessageList, readAllMsg, readInfo } from '#/api/system/message';
import { getScheduleDetail } from '#/api/teamwork/schedule';
import { $t } from '#/locales';
import { tryOpenBizTodoFromBody } from '#/utils/bizTodoOpen';
import { APP_BACKEND_PREFIX, APP_PREFIX } from '#/utils/constants';
import { getSystemUrlPrefix } from '#/utils/kingcmaioa';
import Form from '#/views/common/dynamicModel/list/Form.vue';
import Detail from '#/views/msgCenter/notice/Detail.vue';
import ScheduleDetail from '#/views/teamwork/schedule/Detail.vue';

defineOptions({ name: 'MessageRecord' });

interface State {
  activeKey: string;
  keyword: string;
  activeKeyMenuItem: any;
  subcategoryList: any[];
  messageList: any[];
}

const emitter: any = inject('emitter');
const formRef = ref<any>(null);
const router = useRouter();
const { createMessage, createConfirm } = useMessage();
const state = reactive<State>({
  activeKey: '-1',
  keyword: '',
  activeKeyMenuItem: {},
  subcategoryList: [],
  messageList: [],
});
const { activeKey, messageList, activeKeyMenuItem, subcategoryList } = toRefs(state);
const getCategory = computed(() => (state.activeKey == '-1' ? '' : state.activeKeyMenuItem.id == '-1' ? state.activeKey : state.activeKeyMenuItem.id));
const getSearchInfo = computed(() => ({
  keyword: state.keyword,
  category: getCategory.value,
}));

const [registerForm, { resetFields }] = useForm({
  baseColProps: { span: 6 },
  showActionButtonGroup: true,
  showAdvancedButton: true,
  compact: true,
  schemas: [
    {
      field: 'keyword',
      label: $t('common.keyword'),
      component: 'Input',
      componentProps: {
        placeholder: $t('common.enterKeyword'),
        submitOnPressEnter: true,
      },
    },
  ],
});
const columns: BasicColumn[] = [
  { title: '消息标题', dataIndex: 'title', minWidth: 200, slots: { default: 'title' } },
  { title: '消息类型', dataIndex: 'type', width: 120, slots: { default: 'type' } },
  { title: '发送人员', dataIndex: 'releaseUser', width: 120 },
  { title: '发送时间', dataIndex: 'releaseTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '状态', dataIndex: 'isRead', width: 70, slots: { default: 'isRead' } },
];
const [registerTable, { reload, getSelectRows, clearSelectedRowKeys }] = useVxeTable({
  api: getMessageList,
  rowSelection: { type: 'checkbox' },
  clickToRowSelect: false,
  immediate: false,
});
const [registerDetail, { openModal: openDetailModal }] = useModal();
const [registerScheduleDetail, { openModal: openScheduleDetailModal }] = useModal();

watch(
  () => state.activeKey,
  () => {
    getCategorySelectorData();
  },
);

async function initMessageType() {
  getCategoryTree(1).then((res) => {
    state.messageList = [{ id: '-1', fullName: '全部' }, ...(res.data.list || [])];
    resetFields();
  });
}
function getCategorySelectorData() {
  getCategorySelector(state.activeKey).then((res) => {
    state.subcategoryList = [{ id: '-1', fullName: '全部' }, ...(res.data.list || [])];
    state.activeKeyMenuItem = state.subcategoryList[0];
    resetFields();
  });
}
function handleSubmit(values) {
  state.keyword = values?.keyword || '';
  handleSearch();
}
function handleReset() {
  state.keyword = '';
  handleSearch();
}
function handleSearch() {
  nextTick(() => {
    reload({ page: 1 });
  });
}
function handleDelete() {
  const list: any[] = getSelectRows();
  if (!list.length) return createMessage.error($t('common.selectDataTip'));
  const query = { ids: list.map((item) => item.id).join(',') };
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: $t('common.batchDelTip'),
    onOk: () => {
      delMsgRecord(query).then((res) => {
        createMessage.success(res.msg);
        clearSelectedRowKeys();
        reload();
      });
    },
  });
}
function handleView(item) {
  readInfo(item.id).then((res) => {
    if (item.isRead == '0') item.isRead = '1';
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
          emitter.emit('openProfileModal', { activeKey: 'entrust', subActiveKey: bodyText.type });
        } else {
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
        if (tryOpenBizTodoFromBody(bodyText)) break;
        const formTemplateId = bodyText.formTemplateId || '';
        const formDataId = bodyText.formDataId || '';
        if (!formTemplateId || !formDataId) return;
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
function getTypeName(enCode?) {
  const list = state.messageList.filter((o) => o.enCode == enCode) || [];
  return list.length ? list[0].fullName : '';
}
function handleMarkAsRead() {
  const list: any[] = getSelectRows();
  if (!list.length) return createMessage.error($t('common.selectDataTip'));
  const query = { ids: list.map((item) => item.id).join(','), category: getCategory.value };
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '您确定全部标识为已读状态, 是否继续?',
    onOk: () => {
      readAllMsg(query).then((res) => {
        createMessage.success(res.msg);
        clearSelectedRowKeys();
        reload();
      });
    },
  });
}
function handleMenuItemClick(item) {
  state.activeKeyMenuItem = item;
  handleSearch();
}

onMounted(() => {
  initMessageType();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper message-record-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-search-box">
        <BasicForm class="search-form" @register="registerForm" @submit="handleSubmit" @reset="handleReset" />
      </div>
      <div class="kingcmaioa-content-wrapper-content flex flex-col bg-white">
        <a-tabs v-model:active-key="activeKey" class="kingcmaioa-content-wrapper-tabs" destroy-inactive-tab-pane>
          <a-tab-pane v-for="item in messageList" :key="item.id" :tab="item.fullName" />
        </a-tabs>
        <BasicVxeTable @register="registerTable" :columns="columns" :search-info="getSearchInfo">
          <template #tableTitle>
            <a-button type="error" pre-icon="icon-ym icon-ym-btn-clearn" @click="handleDelete">{{ $t('common.delText') }}</a-button>
            <a-button type="primary" pre-icon="icon-ym icon-ym-msg-read-all" @click="handleMarkAsRead">标记已读</a-button>
            <a-dropdown>
              <a @click.prevent v-if="activeKey != '-1'">
                {{ activeKeyMenuItem.fullName }}
                <DownOutlined />
              </a>
              <template #overlay>
                <a-menu class="dropdown-menu">
                  <a-menu-item v-for="(item, index) in subcategoryList" :key="index" @click="handleMenuItemClick(item)">
                    {{ item.fullName }}
                  </a-menu-item>
                </a-menu>
              </template>
            </a-dropdown>
          </template>
          <template #title="{ record }">
            <a :title="record.name" @click="handleView(record)">{{ record.title }}</a>
          </template>
          <template #type="{ record }">
            {{ getTypeName(record.enCode) }}
          </template>
          <template #isRead="{ record }">
            <a-tag :color="record.isRead == 1 ? 'success' : ''">{{ record.isRead == 1 ? '已读' : '未读' }}</a-tag>
          </template>
        </BasicVxeTable>
      </div>
    </div>
    <Form ref="formRef" />
    <Detail @register="registerDetail" />
    <ScheduleDetail @register="registerScheduleDetail" />
  </div>
</template>

<style lang="scss" scoped>
.dropdown-menu {
  max-height: 300px;
  overflow: auto;
}
</style>

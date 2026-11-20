<script lang="ts" setup>
import { inject, ref } from 'vue';
import { useRouter } from 'vue-router';

import { useModal } from '@kingcmaioa/ui/modal';
import { encryptByBase64, openWindow, toDateText } from '@kingcmaioa/utils';

import { getConfigData } from '#/api/onlineDev/visualDev';
import { readInfo as readMsgInfo } from '#/api/system/message';
import { getScheduleDetail } from '#/api/teamwork/schedule';
import { tryOpenBizTodoFromBody } from '#/utils/bizTodoOpen';
import { APP_BACKEND_PREFIX, APP_PREFIX } from '#/utils/constants';
import { getSystemUrlPrefix } from '#/utils/kingcmaioa';
import Form from '#/views/common/dynamicModel/list/Form.vue';
import Detail from '#/views/msgCenter/notice/Detail.vue';
import ScheduleDetail from '#/views/teamwork/schedule/Detail.vue';

defineProps({
  list: {
    default: () => [],
    type: Array as any,
  },
});

const emitter: any = inject('emitter');

const router = useRouter();
const formRef = ref<any>(null);
const [registerDetail, { openModal: openDetailModal }] = useModal();
const [registerScheduleDetail, { openModal: openScheduleDetailModal }] = useModal();

function readInfo(item) {
  readMsgInfo(item.id).then((res) => {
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
function handleMore() {
  router.push('/messageRecord');
}
</script>
<template>
  <div class="msg-pane dashboard-pane">
    <div class="dashboard-header">
      <div class="dashboard-header-title">消息</div>
      <div class="dashboard-header-more" @click="handleMore">更多<i class="icon-ym icon-ym-right"></i></div>
    </div>
    <div class="msg-list">
      <div class="msg-item" v-for="item in list" :key="item.id">
        <div class="item-type" :class="`item-type-${item.enCode || 'sys'}`">{{ item.typeName }}</div>
        <div class="item-title" :title="item.title" @click="readInfo(item)">{{ item.title }}</div>
        <div class="item-user">{{ item.releaseUser }}</div>
        <div class="item-time">{{ toDateText(item.releaseTime) }}</div>
      </div>
      <kingcmaioa-empty v-if="!list.length" />
    </div>
    <Form ref="formRef" />
    <Detail @register="registerDetail" />
    <ScheduleDetail @register="registerScheduleDetail" />
  </div>
</template>

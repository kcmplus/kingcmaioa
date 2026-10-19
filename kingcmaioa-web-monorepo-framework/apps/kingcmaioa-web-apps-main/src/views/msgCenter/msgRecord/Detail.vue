<script lang="ts" setup>
import { computed, ref } from 'vue';

import { ScrollContainer } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import dayjs from 'dayjs';

import { getInfo } from '#/api/msgCenter/msgMonitor';
import { $t } from '#/locales';

const activeKey = ref<string>('read');

const dataForm = ref({
  category: '',
  messageType: '',
  sendTime: '',
  title: '',
  unreadCount: 0,
  readCount: 0,
  sendType: 1,
  readInfo: {
    readList: [],
    unReadList: [],
  },
});
const [registerModal, { changeLoading }] = useModalInner(init);

const getList: any = computed(() => {
  return activeKey.value === 'read' ? dataForm.value.readInfo?.readList : dataForm.value.readInfo?.unReadList;
});

function init(data) {
  if (data.id) {
    changeLoading(true);
    getInfo(data.id).then((res) => {
      dataForm.value = res.data;
      dataForm.value.unreadCount = dataForm.value.readInfo?.unReadList?.length || 0;
      dataForm.value.readCount = dataForm.value.readInfo?.readList?.length || 0;
      changeLoading(false);
    });
  }
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :show-ok-btn="false" :title="$t('common.detailText')">
    <a-form :label-col="{ style: { width: '100px' } }">
      <a-form-item label="接收渠道">
        <p>{{ dataForm.messageType }}</p>
      </a-form-item>
      <a-form-item label="业务类别">
        <p>{{ dataForm.category }}</p>
      </a-form-item>
      <a-form-item label="发送方式">
        <p>{{ dataForm.sendType == 1 ? '异步发送' : '同步发送' }}</p>
      </a-form-item>
      <a-form-item label="发送时间">
        <p>{{ dayjs(dataForm.sendTime).format('YYYY-MM-DD HH:mm:ss') }}</p>
      </a-form-item>
      <a-form-item label="标题">
        <p>{{ dataForm.title }}</p>
      </a-form-item>
      <a-form-item label="阅读情况" v-if="dataForm.readInfo">
        <div class="cursor-pointer underline">
          <a-popover placement="right" trigger="click">
            <template #content>
              <a-tabs v-model:active-key="activeKey" size="small" class="kingcmaioa-content-wrapper-tabs">
                <a-tab-pane :tab="`已读 (${dataForm.readCount})`" key="read" />
                <a-tab-pane :tab="`未读 (${dataForm.unreadCount})`" key="unread" />
              </a-tabs>
              <div class="read-list">
                <ScrollContainer>
                  <template v-if="getList.length">
                    <div v-for="(item, index) in getList" :key="index" class="read-list-item" :title="item">
                      {{ item }}
                    </div>
                  </template>
                  <kingcmaioa-empty class="" v-else />
                </ScrollContainer>
              </div>
            </template>
            <span>未读 {{ dataForm.unreadCount }}</span>
            <span>已读 {{ dataForm.readCount }}</span>
          </a-popover>
        </div>
      </a-form-item>
    </a-form>
  </BasicModal>
</template>
<style lang="scss">
:deep(.ant-tabs-nav) {
  margin-bottom: 0 !important;
}

.ant-popover-inner {
  padding: 4px !important;
}

.read-list {
  width: 160px;
  height: 200px;
  overflow: auto;
}

.read-list-item {
  padding: 8px 10px;
  overflow: hidden;
  text-overflow: ellipsis;
  font-size: 14px;
  color: #333;
  white-space: nowrap;
  border-bottom: 1px solid var(--border-color-base1);
}
</style>

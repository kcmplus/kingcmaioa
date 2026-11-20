<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { ModalClose } from '@kingcmaioa/ui/modal';

import { CheckOutlined } from '@ant-design/icons-vue';
import { Modal as AModal, message } from 'ant-design-vue';

import { getSignList } from '#/api/permission/userSetting';
import { $t } from '#/locales';

interface State {
  activeKey: string;
  confirmLoading: boolean;
  loading: boolean;
  signList: any[];
  visible: boolean;
}

const emit = defineEmits(['register', 'confirm']);
defineExpose({ openModal });
const state = reactive<State>({
  activeKey: '',
  confirmLoading: false,
  loading: false,
  signList: [],
  visible: false,
});
const { activeKey, confirmLoading, loading, signList, visible } = toRefs(state);

function openModal(val) {
  state.visible = true;
  state.confirmLoading = false;
  state.activeKey = '';
  getList(val);
}
function getList(defaultVal) {
  getSignList().then((res) => {
    state.signList = res.data || [];
    if (defaultVal && state.signList.some((item) => item.signImg === defaultVal)) state.activeKey = defaultVal;
  });
}
function handleCancel() {
  state.visible = false;
}
function handleSubmit() {
  if (!state.activeKey) {
    message.warning('请选择签名');
    return;
  }
  const item = state.signList.find((o) => o.signImg === state.activeKey);
  emit('confirm', state.activeKey, item?.id || '');
  handleCancel();
}
</script>
<template>
  <AModal v-model:open="visible" :keyboard="false" :mask-closable="false" :width="600" centered class="kingcmaioa-sign-list-modal" title="个人签名">
    <template #closeIcon>
      <ModalClose :can-fullscreen="false" @cancel="handleCancel" />
    </template>
    <template #footer>
      <a-button @click="handleCancel">{{ $t('common.cancelText') }}</a-button>
      <a-button :loading="confirmLoading" type="primary" @click="handleSubmit">{{ $t('common.okText') }}</a-button>
    </template>
    <div class="sign-list-main">
      <a-row :gutter="20" class="sign-list" v-loading="loading">
        <a-col v-for="(item, i) in signList" :key="i" :span="6" class="sign-item">
          <div :class="item.signImg === activeKey ? 'sign-item-main active' : 'sign-item-main'" @click="activeKey = item.signImg">
            <img :src="item.signImg" alt="" class="sign-img" />
            <div v-if="item.signImg === activeKey" class="icon-checked">
              <CheckOutlined />
            </div>
          </div>
        </a-col>
      </a-row>
      <kingcmaioa-empty v-if="signList.length === 0" />
    </div>
  </AModal>
</template>
<style lang="scss">
.kingcmaioa-sign-list-modal {
  .ant-modal-body {
    padding: 20px !important;
  }

  .sign-list-main {
    height: 300px;
    overflow: hidden auto;

    .sign-list {
      .sign-item {
        .sign-item-main {
          height: 80px;
        }
      }
    }
  }
}
</style>

<script lang="ts" setup>
import { computed, reactive, toRefs } from 'vue';

import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import logoImg from '#/assets/images/kingcmaioa.png';
import { $t } from '#/locales';

import LibraryAgent from './LibraryAgent.vue';
import LibraryConfig from './LibraryConfig.vue';
import LibraryDocument from './LibraryDocument/index.vue';
import LibraryRecall from './LibraryRecall.vue';

interface State {
  dataForm: any;
  activeKey: string;
  key: number;
}

const emit = defineEmits(['register', 'reload']);
const leftList = [
  { id: '1', fullName: '知识库文档', icon: 'icon-ym icon-ym-knowledge-document' },
  { id: '2', fullName: '召回测试', icon: 'icon-ym icon-ym-knowledge-recall' },
  { id: '3', fullName: '知识库配置', icon: 'icon-ym icon-ym-knowledge-config' },
  { id: '4', fullName: '关联智能体', icon: 'icon-ym icon-ym-knowledge-agent' },
];
const state = reactive<State>({
  dataForm: {},
  activeKey: '1',
  key: 0,
});
const { dataForm, activeKey } = toRefs(state);
const [registerModal, { closeModal }] = useModalInner(init);

const getBindValue = computed(() => ({ knowledgeId: state.dataForm.id }));

function init(data) {
  state.activeKey = '1';
  state.dataForm = data || {};
}
function handleListReload(data) {
  state.dataForm = data || {};
  emit('reload');
}
async function handleClose() {
  closeModal();
  state.activeKey = '1';
}
</script>
<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    default-fullscreen
    :footer="null"
    :closable="false"
    :keyboard="false"
    destroy-on-close
    class="kingcmaioa-full-modal full-modal designer-modal kingcmaioa-library-designer">
    <template #title>
      <div class="kingcmaioa-full-modal-header">
        <div class="header-title">
          <img :src="logoImg" class="header-logo" />
          <span class="header-dot"></span>
          <a-tooltip :title="dataForm.fullName">
            <p class="header-txt">{{ dataForm.fullName }}</p>
          </a-tooltip>
        </div>
        <div class="kingcmaioa-device-switch">
          <div class="kingcmaioa-device-switch-item">知识库管理</div>
        </div>
        <a-space class="options" :size="10">
          <a-button shape="round" @click="handleClose()">{{ $t('common.closeText') }}</a-button>
        </a-space>
      </div>
    </template>
    <div class="library-wrapper bg-white">
      <a-tabs v-model:active-key="activeKey" tab-position="left" class="common-left-tabs">
        <a-tab-pane v-for="tab in leftList" :key="tab.id">
          <template #tab><i :class="tab.icon"></i>{{ tab.fullName }}</template>
        </a-tab-pane>
      </a-tabs>
      <div class="library-container">
        <LibraryDocument v-bind="getBindValue" v-show="activeKey === '1'" />
        <LibraryRecall v-bind="getBindValue" v-if="activeKey === '2'" />
        <LibraryConfig v-bind="getBindValue" @reload="handleListReload" v-if="activeKey === '3'" />
        <LibraryAgent v-bind="getBindValue" v-if="activeKey === '4'" />
      </div>
    </div>
  </BasicModal>
</template>
<style lang="scss">
@use './style/index.scss' as *;
</style>

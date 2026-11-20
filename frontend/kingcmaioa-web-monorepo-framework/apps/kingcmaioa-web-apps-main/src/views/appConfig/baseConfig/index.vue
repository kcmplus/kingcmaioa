<script lang="ts" setup>
import type { FormInstance } from 'ant-design-vue';

import { computed, onMounted, reactive, ref, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { openWindow } from '@kingcmaioa/utils';

import { useUserStore } from '@vben/stores';

import { useClipboard } from '@vueuse/core';

import { getMenuListFormType } from '#/api/system/menu';
import { getInfo, update } from '#/api/system/system';
import { getTagSelector } from '#/api/system/tag';
import { $t } from '#/locales';
import { APP_PREFIX } from '#/utils/constants';
import { getSystemUrlPrefix } from '#/utils/kingcmaioa';

interface State {
  baseForm: any;
  formRules: any;
  btnLoading: boolean;
  selfUrl: any;
  pcPortalOptions: any[];
  appPortalOptions: any[];
  portalId: any[];
  appPortalId: any[];
  tabList: any[];
  tagId: any[];
}

defineOptions({ name: 'AppConfigBaseConfig' });

const { copy } = useClipboard({ legacy: true });
const state = reactive<State>({
  baseForm: {},
  formRules: {
    fullName: [{ required: true, message: '必填', trigger: 'change' }],
    icon: [{ required: true, message: '必填', trigger: 'change' }],
  },
  btnLoading: false,
  selfUrl: '',
  pcPortalOptions: [],
  appPortalOptions: [],
  portalId: [],
  appPortalId: [],
  tabList: [],
  tagId: [],
});
const { baseForm, formRules, btnLoading, selfUrl, pcPortalOptions, appPortalOptions, tabList } = toRefs(state);
const { createConfirm, createMessage } = useMessage();
const userStore = useUserStore();
const formElRef = ref<FormInstance>();

const getUserInfo: any = computed(() => userStore.getUserInfo || {});

function initData() {
  formElRef.value?.clearValidate();
  getInfo(unref(getUserInfo).systemId).then((res) => {
    state.baseForm = res.data;
    getSelfUrl(res.data.enCode);
    state.portalId = res.data.portalId ? res.data.portalId.split(',') : [];
    state.appPortalId = res.data.appPortalId ? res.data.appPortalId.split(',') : [];
    state.tagId = res.data.tagId ? res.data.tagId.split(',') : [];
  });
}
function getSelfUrl(enCode) {
  if (!enCode) return (state.selfUrl = '');
  state.selfUrl = getSystemUrlPrefix() + APP_PREFIX + enCode;
}
function openUrl(url) {
  if (url) openWindow(url);
}
function handleCopy(text) {
  if (!text) return;
  copy(text);
  createMessage.success('复制成功');
}
async function handleSubmit() {
  try {
    const values = await formElRef.value?.validate();
    if (!values) return;
    createConfirm({
      iconType: 'warning',
      title: $t('common.tipTitle'),
      content: '您确定要保存，是否继续?',
      onOk: () => {
        state.btnLoading = true;
        state.baseForm.portalId = state.portalId.join(',');
        state.baseForm.appPortalId = state.appPortalId.join(',');
        state.baseForm.tagId = state.tagId.join(',');
        update(state.baseForm)
          .then((res) => {
            createMessage.success(res.msg);
            userStore.setUserInfo({ systemIcon: state.baseForm.icon, systemName: state.baseForm.fullName });
            state.btnLoading = false;
            initData();
          })
          .catch(() => {
            state.btnLoading = false;
          });
      },
    });
  } catch {}
}
function getMenuOptions() {
  getMenuListFormType({ category: 'Web', type: 8, pageSize: 100000 }).then((res) => {
    state.pcPortalOptions = res.data.list || [];
  });
}
function getAppMenuOptions() {
  getMenuListFormType({ category: 'App', type: 8, pageSize: 100000 }).then((res) => {
    state.appPortalOptions = res.data.list || [];
  });
}
function getTagList() {
  getTagSelector('AppTags').then((res) => {
    state.tabList = res.data.list || [];
  });
}

onMounted(() => {
  initData();
  getMenuOptions();
  getAppMenuOptions();
  getTagList();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center !overflow-auto bg-white">
      <a-form
        :colon="false"
        label-align="right"
        :label-col="{ style: { width: '100px' } }"
        :model="baseForm"
        :rules="formRules"
        ref="formElRef"
        class="h-full !p-[30px]">
        <KingcmaioaGroupTitle class="-mt-[20px] mb-[20px]" content="基础设置" />
        <a-row>
          <a-col :span="12">
            <a-form-item label="应用名称" name="fullName">
              <a-input v-model:value="baseForm.fullName" placeholder="请输入" allow-clear />
            </a-form-item>
            <a-form-item label="应用编码">
              <a-input v-model:value="baseForm.enCode" placeholder="请输入" readonly />
            </a-form-item>
            <a-form-item label="应用标签">
              <a-select v-model:value="state.tagId" placeholder="请选择" mode="multiple" allow-clear show-arrow>
                <a-select-option v-for="item in tabList" :key="item.id" :value="item.id">
                  <div class="tag-select-option-item" :style="{ color: item.backgroundColor || '#008cff' }">
                    <i :class="item.icon"></i>
                  </div>
                  {{ item.fullName }}
                </a-select-option>
              </a-select>
            </a-form-item>
            <a-form-item label="应用图标" name="icon">
              <Kingcmaioa-image-select v-model:value="baseForm.icon" type="ProjectLogo" />
            </a-form-item>
            <a-form-item label="应用首页">
              <kingcmaioa-select v-model:value="state.portalId" :options="pcPortalOptions" multiple />
            </a-form-item>
            <a-form-item label="APP应用首页">
              <kingcmaioa-select v-model:value="state.appPortalId" :options="appPortalOptions" multiple />
            </a-form-item>
            <a-form-item>
              <template #label>应用URL<BasicHelp text="仅支持PC端访问，APP端不支持。" /></template>
              <a-form-item-rest>
                <div class="flex">
                  <div class="mr-[10px] flex-1">
                    <a-input v-model:value="selfUrl" placeholder="请输入" readonly />
                  </div>
                  <div>
                    <a-input-group compact>
                      <a-button @click="openUrl(selfUrl)">打开</a-button>
                      <a-button type="primary" @click="handleCopy(selfUrl)">复制</a-button>
                    </a-input-group>
                  </div>
                </div>
              </a-form-item-rest>
            </a-form-item>
            <a-form-item label=" ">
              <a-button type="primary" @click.prevent="handleSubmit" :loading="btnLoading">保存</a-button>
            </a-form-item>
          </a-col>
        </a-row>
      </a-form>
    </div>
  </div>
</template>

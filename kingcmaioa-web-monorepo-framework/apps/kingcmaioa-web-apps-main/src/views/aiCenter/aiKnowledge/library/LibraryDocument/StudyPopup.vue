<script lang="ts" setup>
import type { FormInstance } from 'ant-design-vue';

import { nextTick, reactive, ref, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';

import { DoubleLeftOutlined, DoubleRightOutlined } from '@ant-design/icons-vue';
import { cloneDeep } from 'lodash-es';

import { documentSection, documentStudy, getInfo, getText } from '#/api/aiCenter/aiDocument';
import { getAiSupplierSelector } from '#/api/aiCenter/aiModel';
import { $t } from '#/locales';

import SectionForm from './SectionForm.vue';
import WayConfig from './WayConfig.vue';

interface State {
  loading: boolean;
  btnLoading: boolean;
  textLoading: boolean;
  studyLoading: boolean;
  studyDisabled: boolean;
  dataForm: any;
  sectionList: any[];
  isPreviewAdvanced: boolean;
  previeTooltipKey: number;
  modelOptions: any[];
  dialogueModelOptions: any[];
  oldWay: number;
  oldWayJson: any;
  wayConfigKey: number;
}

const emit = defineEmits(['register', 'reload']);
const defaultWayConfig = {
  way: 0,
  callWord: null,
  maxChars: 5000,
  maxOverChars: 0,
  maxSizeChars: 500,
  merge: 0,
  modelId: null,
  symbol: ['\r', '\n'],
  embedModelId: '',
  threshold: 90,
};
const state = reactive<State>({
  loading: false,
  btnLoading: false,
  textLoading: false,
  studyLoading: false,
  studyDisabled: true,
  dataForm: {
    wayJson: {},
  },
  sectionList: [],
  isPreviewAdvanced: false,
  previeTooltipKey: 0,
  modelOptions: [],
  dialogueModelOptions: [],
  oldWay: 0,
  oldWayJson: 0,
  wayConfigKey: 0,
});
const {
  loading,
  btnLoading,
  textLoading,
  studyLoading,
  studyDisabled,
  dataForm,
  sectionList,
  isPreviewAdvanced,
  previeTooltipKey,
  modelOptions,
  dialogueModelOptions,
  wayConfigKey,
} = toRefs(state);
const [registerPopup, { changeLoading }] = usePopupInner(init);
const [registerSectionForm, { openModal: openSectionFormModal }] = useModal();
const formElRef = ref<FormInstance>();
const { createMessage, createConfirm } = useMessage();

function init(data) {
  state.dataForm = { wayJson: {} };
  state.sectionList = [];
  state.dataForm.id = data.id || '';
  state.dataForm.type = data.type;
  if (state.dataForm.type !== 2) getAiSupplierList();
  if (state.dataForm.id) initData();
}
function initData() {
  changeLoading(true);
  getInfo(state.dataForm.id)
    .then((res) => {
      changeLoading(false);
      state.dataForm = res.data;
      state.dataForm.wayJson = res.data.wayJson ? JSON.parse(res.data.wayJson) : cloneDeep(defaultWayConfig);
      state.oldWay = cloneDeep(state.dataForm.way);
      state.oldWayJson = cloneDeep(state.dataForm.wayJson);
      state.sectionList = state.dataForm.list;
      state.studyDisabled = !state.dataForm.list?.length;
    })
    .catch(() => {
      changeLoading(false);
    });
}
function getAiSupplierList() {
  getAiSupplierSelector('Embed').then((res) => {
    state.modelOptions = res.data.list || [];
  });
  getAiSupplierSelector('Dialogue').then((res) => {
    state.dialogueModelOptions = res.data.list || [];
  });
}
function togglePreviewAdvanced() {
  state.isPreviewAdvanced = !state.isPreviewAdvanced;
  state.previeTooltipKey = Date.now();
}
// 重置配置
function resetWayConfig() {
  state.dataForm.way = state.oldWay;
  state.dataForm.wayJson = cloneDeep(state.oldWayJson);
  state.wayConfigKey = Date.now();
}
function addSectionData(content?: any, index?: any) {
  openSectionFormModal(true, { content, index });
}
function addEditSection(content, index) {
  if (!index && index !== 0) {
    state.sectionList.push({ content });
  } else {
    state.sectionList[index].content = content;
  }
}
// 删除分段
function delSectionData(index) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '删除后不能撤销，确定要删除吗?',
    onOk: () => {
      state.sectionList.splice(index, 1);
    },
  });
}
// 获取原文
function getOriginText() {
  if (state.textLoading) return;
  state.textLoading = true;
  getText(state.dataForm.id)
    .then((res) => {
      state.dataForm.text = res.data;
      state.textLoading = false;
    })
    .catch(() => {
      state.textLoading = false;
    });
}
// 生成分段
async function handleSubmit() {
  try {
    const values = await formElRef.value?.validate();
    if (!values) return;
    state.btnLoading = true;
    state.loading = true;
    const query = { ...state.dataForm, wayJson: JSON.stringify(state.dataForm.wayJson) };
    documentSection(query)
      .then((res) => {
        createMessage.success(res.msg);
        state.dataForm.list = res.data.list;
        state.sectionList = res.data.list;
        state.btnLoading = false;
        state.loading = false;
        state.studyDisabled = false;
      })
      .catch(() => {
        state.btnLoading = false;
        state.loading = false;
      });
  } catch {}
}
// 学习
async function handleStudy() {
  try {
    const values = await formElRef.value?.validate();
    if (!values) return;
    handleStudySubmit();
  } catch {}
}
function handleStudySubmit() {
  if (!state.sectionList.length) {
    createMessage.error('请先添加分段内容');
    return;
  }
  state.studyLoading = true;
  nextTick(() => {
    changeLoading(true);
    const query = { ...state.dataForm, wayJson: JSON.stringify(state.dataForm.wayJson), list: state.sectionList };
    documentStudy(query)
      .then((res) => {
        createMessage.success(res.msg);
        state.dataForm.state = 1;
      })
      .catch(() => {
        state.dataForm.state = 2;
      })
      .finally(() => {
        changeLoading(false);
        state.studyLoading = false;
        emit('reload');
      });
  });
}
function onClose() {
  if (!state.studyLoading) state.dataForm.type = null;
  return !state.studyLoading;
}
</script>
<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" destroy-on-close class="study-popup" :close-func="onClose" :loading-text="studyLoading ? '学习中' : ''">
    <template #title>
      <a-space :size="10">
        <div class="header-title">{{ dataForm?.fullName }}</div>
        <a-tag :color="dataForm?.state == 1 ? 'success' : dataForm?.state == 2 ? 'error' : ''" v-if="dataForm?.fullName">
          {{ dataForm?.state == 1 ? '学习成功' : dataForm?.state == 2 ? '学习失败' : '待学习' }}
        </a-tag>
      </a-space>
    </template>
    <template #insertToolbar v-if="dataForm?.type === 2">
      <a-button type="primary" :loading="studyLoading" @click="handleStudySubmit">学习</a-button>
    </template>
    <div class="study-container" v-show="state.dataForm.type || dataForm?.type === 0">
      <div class="study-preview-box study-common-box" v-if="dataForm?.type === 0 || dataForm?.type === 1">
        <div class="study-common-header">
          <div class="study-common-header-title">原文预览</div>
          <div class="study-common-header-action">
            <span class="link-text" v-if="dataForm?.type === 1" @click="getOriginText"><i class="icon-ym icon-ym-Refresh mr-1"></i>获取原文</span>
            <a-tooltip placement="top" :title="isPreviewAdvanced ? $t('component.form.fold') : $t('component.form.unfold')" :key="previeTooltipKey">
              <div class="permission-trigger-btn" @click="togglePreviewAdvanced">
                <DoubleLeftOutlined v-if="isPreviewAdvanced" />
                <DoubleRightOutlined v-else />
              </div>
            </a-tooltip>
          </div>
        </div>
        <div class="study-common-main study-preview-main" v-loading="textLoading">
          <div class="study-preview-content" v-if="dataForm?.text">{{ dataForm?.text }}</div>
          <div class="flex h-full items-center justify-center" v-else>
            <kingcmaioa-empty description="暂无数据，请先获取原文" />
          </div>
        </div>
      </div>
      <div class="study-config-box study-common-box" v-show="!isPreviewAdvanced" v-if="dataForm?.type === 0 || dataForm?.type === 1">
        <div class="study-common-header">
          <div class="study-common-header-title">分段设置</div>
          <div class="study-common-header-action">
            <span class="link-text" @click="resetWayConfig"><i class="icon-ym icon-ym-Refresh mr-1"></i>重置</span>
          </div>
        </div>
        <div class="study-common-main">
          <ScrollContainer>
            <a-form :colon="false" layout="vertical" :model="dataForm" ref="formElRef" class="study-config-form p-[10px]">
              <WayConfig
                :is-study="true"
                :data-form="dataForm"
                :model-options="modelOptions"
                :dialogue-model-options="dialogueModelOptions"
                :key="wayConfigKey" />
              <a-form-item>
                <a-button class="mb-[10px]" block :loading="btnLoading" @click="handleSubmit">生成分段</a-button>
                <a-button type="primary" block :loading="studyLoading" :disabled="studyDisabled" @click="handleStudy">学习</a-button>
              </a-form-item>
            </a-form>
          </ScrollContainer>
        </div>
      </div>
      <div class="study-content-box study-common-box" :class="{ 'study-content-box-full': dataForm?.type === 2 }">
        <div class="study-common-header">
          <div class="study-common-header-title">
            分段预览<span v-if="sectionList.length">共{{ sectionList.length }}分段</span>
          </div>
          <div class="study-common-header-action">
            <span class="link-text" @click="addSectionData()"><i class="icon-ym icon-ym-btn-add mr-1"></i>添加分段</span>
          </div>
        </div>
        <div class="study-common-main" v-loading="loading" loading-tip="数据处理中">
          <ScrollContainer v-if="sectionList.length">
            <div class="section-list">
              <div class="section-item" v-for="(item, i) in sectionList" :key="i">
                <div class="section-item-header">
                  <div class="section-item-header-index">
                    <span>#{{ i + 1 }}</span> 共{{ item.content?.length || 0 }}字符
                  </div>
                  <div class="section-item-header-action">
                    <a-button type="link" size="small" @click="addSectionData(item.content, i)">编辑</a-button>
                    <a-divider type="vertical" />
                    <a-button type="link" color="error" size="small" @click="delSectionData(i)">删除</a-button>
                  </div>
                </div>
                <div class="section-item-content">
                  {{ item.content }}
                </div>
              </div>
            </div>
          </ScrollContainer>
          <div class="flex h-full items-center justify-center" v-if="!sectionList.length">
            <kingcmaioa-empty />
          </div>
        </div>
      </div>
    </div>
    <SectionForm @register="registerSectionForm" @confirm="addEditSection" />
  </BasicPopup>
</template>
<style lang="scss">
.study-popup {
  .scrollbar__view {
    height: 100%;
    padding: 0 !important;

    & > div {
      height: 100%;
    }
  }
}

.study-container {
  display: flex;
  align-items: center;
  height: 100%;
  padding: 0 10px 10px;
  overflow: hidden;

  .study-common-box {
    display: flex;
    flex-direction: column;
    height: 100%;

    .study-common-header {
      display: flex;
      flex-shrink: 0;
      align-items: center;
      justify-content: space-between;
      height: 40px;

      .study-common-header-title {
        font-weight: 600;

        span {
          margin-left: 10px;
          font-weight: normal;
          color: var(--text-color-secondary);
        }
      }

      .study-common-header-action {
        display: flex;
        align-items: center;
      }
    }

    .study-common-main {
      flex: 1;
      overflow: hidden;
      border: 1px solid var(--border-color-base1);
      border-radius: 10px;
    }
  }

  .study-preview-box {
    flex: 1;
    margin-right: 10px;

    .study-preview-main {
      padding: 10px;
      overflow: auto;

      .study-preview-content {
        width: 100%;
        line-height: 22px;
        word-break: break-all;
      }
    }
  }

  .study-config-box {
    flex-shrink: 0;
    width: 400px;
    margin-right: 10px;

    .study-config-form {
      .ant-form-item {
        margin-bottom: 16px;

        .ant-form-item-explain {
          height: 16px !important;
          line-height: 16px !important;
        }
      }
    }
  }

  .study-content-box {
    flex-shrink: 0;
    width: 500px;

    &.study-content-box-full {
      width: 100%;
    }

    .study-common-main {
      padding: 10px 0;
      background-color: var(--app-content-background);
      border: unset !important;

      .section-list {
        padding: 0 10px;
      }
    }
  }
}
</style>

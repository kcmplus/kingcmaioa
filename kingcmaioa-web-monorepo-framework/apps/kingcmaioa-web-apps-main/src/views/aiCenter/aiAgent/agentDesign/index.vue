<script lang="ts" setup>
import { computed, reactive, ref, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { InfoCircleFilled } from '@ant-design/icons-vue';
import { cloneDeep } from 'lodash-es';

import { copyVersion, delVersion, getVersionInfo, getVersionList, saveVersion } from '#/api/aiCenter/aiAgent';
import { getKnowledgeListByIds } from '#/api/aiCenter/aiKnowledge';
import { getMcpListByIds } from '#/api/aiCenter/aiMcp';
import { getAiSupplierSelector } from '#/api/aiCenter/aiModel';
import { getAiSkillsListByIds } from '#/api/aiCenter/aiSkills';
import { getAiToolListByIds } from '#/api/aiCenter/aiTool';
import logoImg from '#/assets/images/kingcmaioa.png';
import { $t } from '#/locales';

import AgentDesign from './AgentDesign.vue';

interface State {
  dataForm: any;
  btnLoading: boolean;
  addBtnLoading: boolean;
  saveBtnLoading: boolean;
  loading: boolean;
  isReload: boolean;
  versionVisible: boolean;
  versionList: any[];
  currentVersion: any;
  key: number;
  modelOptions: any[];
  modelConfig: any;
  basicConfig: any;
  knowledgeConfig: any;
  skillConfig: any;
}

const emit = defineEmits(['register', 'reload']);
const defaultcustomPrompt = `- 问题应该与你最后一轮的回复紧密相关，可以引发进一步的讨论。
- 问题不要与上文已经提问或者回答过的内容重复。
- 每句话只包含一个问题，但也可以不是问句而是一句指令。
- 推荐你有能力回答的问题。`;
const defaultBasicConfig = {
  openScript: '', // 开场白文案
  openQuestion: [], // 开场白预置问题
  instruct: [], // 快捷指令
  isQuestion: 0, // 是否问题推荐
  isPrompt: 0, // 是否自定义Prompt
  callWord: defaultcustomPrompt, // 自定义Prompt内容
  backgroundImg: '', // 背景图片
  enableSearch: 0, // 联网检索
};
const defaultKnowledgeConfig = {
  knowledgeList: [], // 知识库
  recall: 0, // 调用方式 0.强制 1按需
  ruleContent: '', // 按需规则
  topK: 5, // 数量
  threshold: 0.4, // 阈值
  type: 0, // 回复类型 0.默认 1.自定义
  content: '抱歉，您的问题超出了我的知识范围，并且无法在当前阶段回答', // 自定义内容
  defaultContent: '抱歉，您的问题超出了我的知识范围，并且无法在当前阶段回答', // 默认内容
};
const defaultSkillConfig = {
  toolList: [], // 工具
  mcpList: [], // mcp
  skillsList: [], // skills
};
const state = reactive<State>({
  dataForm: {},
  btnLoading: false,
  addBtnLoading: false,
  saveBtnLoading: false,
  loading: true,
  isReload: false,
  versionVisible: false,
  versionList: [],
  currentVersion: {},
  key: 0,
  modelOptions: [],
  modelConfig: {},
  basicConfig: {},
  knowledgeConfig: {},
  skillConfig: {},
});
const { dataForm, btnLoading, addBtnLoading, saveBtnLoading, loading, versionVisible, versionList, currentVersion } = toRefs(state);
const { createMessage } = useMessage();
const [registerModal, { closeModal, changeLoading }] = useModalInner(init);
const agentDesignRef = ref();

const getBindValue = computed(() => ({
  dataForm: state.dataForm,
  modelConfig: state.modelConfig,
  basicConfig: state.basicConfig,
  knowledgeConfig: state.knowledgeConfig,
  skillConfig: state.skillConfig,
  modelOptions: state.modelOptions,
  key: state.key,
}));

function init(data) {
  state.isReload = false;
  state.dataForm.id = data.id || '';
  state.dataForm.fullName = data.fullName || '';
  state.loading = true;
  changeLoading(true);
  initData();
}
function initData(update = true) {
  getVersionList(state.dataForm.id)
    .then((res) => {
      state.versionList = res.data || [];
      if (!update) return;
      state.currentVersion = state.versionList[0] || {};
      initAgentData();
      getAiSupplierList();
    })
    .catch(() => {
      state.loading = false;
      changeLoading(false);
    });
}
function initAgentData() {
  if (!state.currentVersion.id) return;
  changeLoading(true);
  getVersionInfo(state.currentVersion.id)
    .then((res) => {
      state.dataForm = { ...state.dataForm, ...res.data };
      state.modelConfig = state.dataForm.configJson ? JSON.parse(state.dataForm.configJson) : {};
      state.basicConfig = state.dataForm.chartJson ? JSON.parse(state.dataForm.chartJson) : cloneDeep(defaultBasicConfig);
      state.knowledgeConfig = state.dataForm.knowledgeJson ? JSON.parse(state.dataForm.knowledgeJson) : cloneDeep(defaultKnowledgeConfig);
      state.skillConfig = state.dataForm.skillJson ? JSON.parse(state.dataForm.skillJson) : cloneDeep(defaultSkillConfig);
      getExtraInfo();
      state.loading = false;
      changeLoading(false);
      state.key = Date.now();
    })
    .catch(() => {
      state.loading = false;
      changeLoading(false);
    });
}
function getExtraInfo() {
  if (state.knowledgeConfig.knowledgeList?.length) {
    getKnowledgeListByIds(state.knowledgeConfig.knowledgeList).then((res) => {
      agentDesignRef.value?.initSelectedList('knowledgeList', res.data?.list || []);
    });
  }
  if (state.skillConfig.toolList?.length) {
    getAiToolListByIds(state.skillConfig.toolList).then((res) => {
      agentDesignRef.value?.initSelectedList('toolList', res.data?.list || []);
    });
  }
  if (state.skillConfig.mcpList?.length) {
    getMcpListByIds(state.skillConfig.mcpList).then((res) => {
      agentDesignRef.value?.initSelectedList('mcpList', res.data?.list || []);
    });
  }
  if (state.skillConfig.skillsList?.length) {
    getAiSkillsListByIds(state.skillConfig.skillsList).then((res) => {
      agentDesignRef.value?.initSelectedList('skillsList', res.data?.list || []);
    });
  }
}
function getAiSupplierList() {
  getAiSupplierSelector('Dialogue').then((res) => {
    state.modelOptions = res.data.list || [];
  });
}
function getVersionColor(state) {
  return state == 0 ? 'rgba(247,171,51,0.9)' : state == 1 ? 'rgba(75, 222, 0, 0.9)' : 'rgba(152,158,178,0.9)';
}
function getVersionState(state) {
  return state == 0 ? '设计中' : state == 1 ? '启用中' : '已归档';
}
function handleAddVersion() {
  if (state.addBtnLoading) return;
  state.addBtnLoading = true;
  copyVersion(state.currentVersion.id)
    .then((res) => {
      const currentId = res.data;
      getVersionList(state.dataForm.id)
        .then((res) => {
          state.versionList = res.data || [];
          if (currentId) {
            const list = state.versionList.filter((o) => o.id == currentId);
            state.currentVersion = list.length ? list[0] : state.versionList[0];
          }
          initAgentData();
          state.addBtnLoading = false;
        })
        .catch(() => {
          state.addBtnLoading = false;
        });
    })
    .catch(() => {
      state.addBtnLoading = false;
    });
}
function handleChangeVersion(item) {
  if (state.currentVersion.id == item.id) return;
  state.versionVisible = false;
  state.currentVersion = item;
  initAgentData();
}
function handleDelVersion(id) {
  delVersion(id).then((res) => {
    createMessage.success(res.msg);
    initData(state.currentVersion.id === id);
  });
}
function handleSubmit(type = 0) {
  if (!state.dataForm.callWord) {
    createMessage.error('请填写提示词');
    return;
  }
  if (!state.dataForm.modelId) {
    createMessage.error('请配置模型');
    return;
  }
  if (state.knowledgeConfig.recall && !state.knowledgeConfig.ruleContent) {
    createMessage.error('请输入调用知识库的详细场景描述');
    return;
  }
  const query = {
    ...state.dataForm,
    configJson: state.modelConfig ? JSON.stringify(state.modelConfig) : null,
    chartJson: state.basicConfig ? JSON.stringify(state.basicConfig) : null,
    knowledgeJson: state.knowledgeConfig ? JSON.stringify(state.knowledgeConfig) : null,
    skillJson: state.skillConfig ? JSON.stringify(state.skillConfig) : null,
    type,
  };
  type == 1 ? (state.btnLoading = true) : (state.saveBtnLoading = true);
  saveVersion(query)
    .then((res) => {
      createMessage.success(res.msg);
      state.saveBtnLoading = false;
      state.btnLoading = false;
      state.isReload = true;
      if (!type) return;
      state.currentVersion.state = 1;
      initData(false);
    })
    .catch(() => {
      state.saveBtnLoading = false;
      state.btnLoading = false;
    });
}
function handleCancel() {
  closeModal();
  agentDesignRef.value?.delDebugChatRecord();
  if (state.isReload) emit('reload');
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
    class="kingcmaioa-full-modal full-modal designer-modal kingcmaioa-basic-agent-designer">
    <template #title>
      <div class="kingcmaioa-full-modal-header">
        <div class="header-title !w-auto">
          <img :src="logoImg" class="header-logo" />
          <span class="header-dot"></span>
          <a-tooltip :title="dataForm.fullName">
            <p class="header-txt">{{ dataForm.fullName }}</p>
          </a-tooltip>
          <a-popover
            v-model:open="versionVisible"
            trigger="click"
            placement="bottom"
            overlay-class-name="kingcmaioa-version-popover"
            arrow-point-at-center
            destroy-tooltip-on-hide
            v-if="currentVersion?.id">
            <template #content>
              <div class="w-[250px]">
                <div class="version-list">
                  <div v-for="item in versionList" class="version-item" @click="handleChangeVersion(item)" :key="item.id">
                    <span class="version-badge" :style="{ background: getVersionColor(item.state) }"></span>
                    <span class="version-name">{{ item.fullName }}</span>
                    <span class="version-state" :style="{ background: getVersionColor(item.state) }">{{ getVersionState(item.state) }}</span>
                    <div class="version-delete">
                      <i class="icon-ym icon-ym-app-delete" @click.stop="handleDelVersion(item.id)" v-if="!item.state && versionList.length > 1"></i>
                    </div>
                  </div>
                </div>
                <div class="add-btn">
                  <a-button type="link" pre-icon="icon-ym icon-ym-btn-add" :loading="addBtnLoading" @click="handleAddVersion">新增智能体版本</a-button>
                </div>
              </div>
            </template>
            <a-button type="text" class="current-version">
              <span class="version-badge" :style="{ background: getVersionColor(currentVersion.state) }"></span>{{ currentVersion?.fullName }}
              <i class="icon-ym icon-ym-unfold font ml-[5px] text-[10px]"></i>
            </a-button>
          </a-popover>
          <div class="version-tip" v-if="currentVersion?.state != 0">
            <InfoCircleFilled class="icon" />
            {{ currentVersion?.state == 1 ? '启用中' : '已归档' }}的版本不可修改，请
            <a-button type="link" class="px-[2px]" @click="handleAddVersion">添加新版本</a-button>
          </div>
        </div>
        <a-space class="options" :size="10">
          <a-button shape="round" type="primary" @click="handleSubmit(1)" v-if="currentVersion?.state !== 1" :loading="btnLoading" :disabled="saveBtnLoading">
            {{ currentVersion?.state == 2 ? '启用' : '发布' }}
          </a-button>
          <a-button shape="round" type="primary" @click="handleSubmit()" :loading="saveBtnLoading" :disabled="btnLoading" v-if="!currentVersion?.state">
            {{ $t('common.saveText') }}
          </a-button>
          <a-button shape="round" @click="handleCancel()">{{ $t('common.closeText') }}</a-button>
        </a-space>
      </div>
    </template>
    <AgentDesign ref="agentDesignRef" v-bind="getBindValue" v-if="!loading" />
  </BasicModal>
</template>
<style lang="scss">
@use './style/index.scss' as *;
</style>

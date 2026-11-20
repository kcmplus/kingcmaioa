<script lang="ts" setup>
import type { FormInstance } from 'ant-design-vue';

import { onMounted, reactive, ref, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';

import { cloneDeep } from 'lodash-es';

import { getInfo, update } from '#/api/aiCenter/aiKnowledge';
import { getAiSupplierSelector } from '#/api/aiCenter/aiModel';
import { $t } from '#/locales';
import { colorPredefine } from '#/utils/constants';

import WayConfig from './LibraryDocument/WayConfig.vue';

interface State {
  loading: boolean;
  btnLoading: boolean;
  dataForm: any;
  formRules: any;
  wayJson: any;
  modelOptions: any[];
  dialogueModelOptions: any[];
}

const props = defineProps(['knowledgeId']);
const emit = defineEmits(['reload']);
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
  dataForm: {
    wayJson: {},
  },
  formRules: {
    fullName: [{ required: true, message: '必填', trigger: 'change' }],
    modelId: [{ required: true, message: '必填', trigger: 'change' }],
    icon: [{ required: true, message: '必填', trigger: 'change' }],
    way: [{ required: true, message: '必填', trigger: 'change' }],
  },
  wayJson: {},
  modelOptions: [],
  dialogueModelOptions: [],
});
const { loading, btnLoading, dataForm, formRules, modelOptions, dialogueModelOptions } = toRefs(state);
const { createMessage } = useMessage();
const formElRef = ref<FormInstance>();

function init() {
  state.loading = true;
  getInfo(props.knowledgeId)
    .then((res) => {
      state.dataForm = res.data;
      state.dataForm.wayJson = res.data.wayJson ? JSON.parse(res.data.wayJson) : cloneDeep(defaultWayConfig);
      state.loading = false;
    })
    .catch(() => {
      state.loading = false;
    });
}
async function handleSubmit() {
  try {
    const values = await formElRef.value?.validate();
    if (!values) return;
    state.btnLoading = true;
    const query = { ...state.dataForm, wayJson: JSON.stringify(state.dataForm.wayJson) };
    update(query)
      .then((res) => {
        createMessage.success(res.msg);
        state.btnLoading = false;
        emit('reload', query);
      })
      .catch(() => {
        state.btnLoading = false;
      });
  } catch {}
}
function getAiSupplierList() {
  getAiSupplierSelector('Embed').then((res) => {
    state.modelOptions = res.data.list || [];
  });
  getAiSupplierSelector('Dialogue').then((res) => {
    state.dialogueModelOptions = res.data.list || [];
  });
}

onMounted(() => {
  init();
  getAiSupplierList();
});
</script>

<template>
  <div class="library-common-container">
    <kingcmaioa-group-title content="知识库配置">
      <template #action>
        <a-button type="primary" class="mr-[10px]" @click="handleSubmit()" :disabled="btnLoading">{{ $t('common.saveText') }}</a-button>
      </template>
    </kingcmaioa-group-title>
    <div class="library-common-main" v-loading="loading">
      <a-row>
        <a-col :span="12" :xxl="10">
          <a-form :colon="false" :label-col="{ style: { width: '140px' } }" :model="dataForm" :rules="formRules" ref="formElRef" class="p-[20px]">
            <a-form-item label="名称" name="fullName">
              <a-input v-model:value="dataForm.fullName" placeholder="请输入" allow-clear />
            </a-form-item>
            <a-form-item label="嵌入模型" name="modelId">
              <kingcmaioa-select
                v-model:value="dataForm.modelId"
                placeholder="请选择"
                :options="modelOptions"
                :field-names="{ options: 'children' }"
                allow-clear
                show-search />
            </a-form-item>
            <a-form-item label="描述" name="description">
              <a-textarea v-model:value="dataForm.description" placeholder="请输入" allow-clear :maxlength="300" :rows="4" />
            </a-form-item>
            <a-form-item label="图标" name="icon">
              <div class="flex">
                <div class="mr-[10px] flex-1">
                  <kingcmaioa-icon-picker v-model:value="dataForm.icon" placeholder="请选择" />
                </div>
                <a-form-item-rest>
                  <kingcmaioa-color-picker v-model:value="dataForm.iconBackground" size="small" :predefine="colorPredefine" />
                </a-form-item-rest>
              </div>
              <div class="app-icon-preview" :style="{ backgroundColor: dataForm.iconBackground || '#008cff' }" v-if="dataForm.icon">
                <i :class="dataForm.icon"></i>
              </div>
            </a-form-item>
            <WayConfig :data-form="dataForm" :model-options="modelOptions" :dialogue-model-options="dialogueModelOptions" v-if="dataForm.wayJson" />
          </a-form>
        </a-col>
      </a-row>
    </div>
  </div>
</template>

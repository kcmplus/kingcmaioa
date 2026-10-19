<script lang="ts" setup>
import { onMounted, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';

import { cloneDeep } from 'lodash-es';

import { recallTest } from '#/api/aiCenter/aiKnowledge';
import { getAiSupplierSelector } from '#/api/aiCenter/aiModel';
import { getInfo } from '#/api/aiCenter/aiModelConfig';

interface State {
  loading: boolean;
  btnLoading: boolean;
  sectionList: any[];
  modelOptions: any[];
  dataForm: any;
  weightProps: any;
  topKProps: any;
  thresholdProps: any;
}

const props = defineProps(['knowledgeId']);
const typeOptions: any[] = [
  { id: 0, fullName: '混合检索', icon: 'icon-ym icon-ym-search-mix', desc: '同时执行全文检索和向量检索，并用重排序策略，从而兼具两者优势' },
  { id: 1, fullName: '向量检索', icon: 'icon-ym icon-ym-search-vector', desc: '通过生成查询与文档内容的向量表示，并计算相似度来检索相关文档片段' },
  { id: 2, fullName: '全文检索', icon: 'icon-ym icon-ym-search-all', desc: '索引文档中的所有词汇，允许用户查询任何词汇，并返回包含这些词汇的文本片段' },
];
const defaultDataForm = {
  query: '',
  type: 0,
  weight: 0.43,
  topK: 5,
  threshold: 0.5,
  modelId: '',
};
const state = reactive<State>({
  loading: false,
  btnLoading: false,
  sectionList: [],
  modelOptions: [],
  dataForm: {},
  // 权重
  weightProps: {
    min: 0,
    max: 1,
    step: 0.01,
    precision: 2,
  },
  // Top K
  topKProps: {
    min: 1,
    max: 10,
    step: 1,
    precision: 0,
  },
  // 相似度阈值
  thresholdProps: {
    min: 0,
    max: 1,
    step: 0.1,
    precision: 1,
  },
});
const { loading, btnLoading, sectionList, modelOptions, dataForm, weightProps, topKProps, thresholdProps } = toRefs(state);
const { createMessage } = useMessage();

function init() {
  state.loading = false;
  state.sectionList = [];
  state.btnLoading = false;
  state.dataForm = cloneDeep(defaultDataForm);
}
function handleSubmit() {
  if (!state.dataForm.query) {
    createMessage.error('请输入测试问题');
    return;
  }
  state.sectionList = [];
  state.btnLoading = true;
  state.loading = true;
  const data = { ...state.dataForm, id: props.knowledgeId };
  recallTest(data)
    .then((res) => {
      state.sectionList = res.data.list || [];
      state.btnLoading = false;
      state.loading = false;
    })
    .catch(() => {
      state.btnLoading = false;
      state.loading = false;
    });
}
function toggleType(id) {
  state.dataForm.type = id;
}
function onNumberChange(value, key) {
  if (!value && value !== 0) state.dataForm[key] = state[`${key}Props`].min;
}
function getDefaultModel() {
  getInfo('rerank').then((res) => {
    state.dataForm.modelId = res.data.modelId || '';
  });
}
function getAiSupplierList() {
  getAiSupplierSelector('Rerank').then((res) => {
    state.modelOptions = res.data.list || [];
  });
}

onMounted(() => {
  init();
  getDefaultModel();
  getAiSupplierList();
});
</script>

<template>
  <div class="library-common-container pb-[10px] pr-[10px]">
    <kingcmaioa-group-title content="召回测试" :bordered="false" help-message="根据给定的查询问题测试知识的召回效果" />
    <div class="library-common-main recall-main">
      <div class="recall-config-box">
        <ScrollContainer>
          <a-form :colon="false" layout="vertical" class="p-[10px]">
            <a-form-item>
              <a-textarea v-model:value="dataForm.query" placeholder="请输入测试问题" :rows="5" :maxlength="1000" allow-clear />
            </a-form-item>
            <a-form-item class="mb-[40px]">
              <a-button type="primary" block :loading="btnLoading" @click="handleSubmit">测试</a-button>
            </a-form-item>
            <a-form-item label="检索模式">
              <div class="select-card-list">
                <div
                  class="select-card-item"
                  v-for="(item, i) in typeOptions"
                  :key="i"
                  :class="{ active: item.id === dataForm.type }"
                  @click="toggleType(item.id)">
                  <p class="select-card-item-title">
                    <i class="select-card-item-icon" :class="item.icon"></i>
                    {{ item.fullName }}<a-tag color="error" :bordered="false" class="ml-[4px]" v-if="!item.id">推荐</a-tag>
                  </p>
                  <p class="select-card-item-desc">{{ item.desc }}</p>
                </div>
              </div>
            </a-form-item>
            <a-form-item class="weight-item" v-if="!dataForm.type">
              <template #label>
                <div class="flex w-full justify-between">
                  <div>权重<BasicHelp :text="['混合检索模式，结果中各检索方式的加权权重 ', '权重越高，对应检索结果的采纳数量越多']" /></div>
                  <div class="flex">
                    <span class="weight-desc">
                      <span class="weight-dot"></span>
                      向量：{{ !dataForm.weight || dataForm.weight === 1 ? dataForm.weight : dataForm?.weight.toFixed(2) }}
                    </span>
                    <span class="weight-desc">
                      <span class="weight-dot"></span>
                      全文：{{ !dataForm.weight || dataForm.weight === 1 ? 1 - dataForm.weight : (1 - dataForm.weight).toFixed(2) }}
                    </span>
                  </div>
                </div>
              </template>
              <a-slider class="weight-slider" v-bind="weightProps" v-model:value="dataForm.weight" />
            </a-form-item>
            <a-form-item>
              <template #label>
                Top K<BasicHelp :text="['最多从知识库中召回分段数，最低为1，最高为10。', '召回分段数越多，消耗的token也会越多。']" />
              </template>
              <div class="flex w-full">
                <a-slider class="flex-1" v-bind="topKProps" v-model:value="dataForm.topK" />
                <a-input-number class="ml-[20px] !w-[80px]" v-bind="topKProps" v-model:value="dataForm.topK" @change="onNumberChange($event, 'topK')" />
              </div>
            </a-form-item>
            <a-form-item v-if="dataForm.type !== 2">
              <template #label>
                相似度阈值<BasicHelp :text="['召回时，只会召回相似度大于阈值的文本分段。', '取值范围：0~1，阈值越大回答的越准确，建议不超过0.9']" />
              </template>
              <div class="flex w-full">
                <a-slider class="flex-1" v-bind="thresholdProps" v-model:value="dataForm.threshold" />
                <a-input-number
                  class="ml-[20px] !w-[80px]"
                  v-bind="thresholdProps"
                  v-model:value="dataForm.threshold"
                  @change="onNumberChange($event, 'threshold')" />
              </div>
            </a-form-item>
            <a-form-item label="Rerank模型" name="modelId">
              <kingcmaioa-select
                v-model:value="dataForm.modelId"
                placeholder="请选择"
                :options="modelOptions"
                :field-names="{ options: 'children' }"
                allow-clear
                show-search />
            </a-form-item>
          </a-form>
        </ScrollContainer>
      </div>
      <div class="content-list-box" v-loading="loading" loading-tip="数据处理中">
        <ScrollContainer v-if="sectionList.length">
          <div class="section-list">
            <div class="section-item" v-for="(item, i) in sectionList" :key="i">
              <div class="section-item-header">
                <div class="section-item-header-index">
                  <span>id:{{ item.id }}</span>
                  共{{ item.text?.length || 0 }}字符
                </div>
              </div>
              <div class="section-item-source">
                来自：<span class="link-text">{{ item.documentName }}</span>
                <a-divider type="vertical" />
                相似度：<i class="icon-ym icon-ym-folder"></i> {{ item.score }}
              </div>
              <div class="section-item-content">{{ item.text }}</div>
            </div>
          </div>
        </ScrollContainer>
        <div class="flex h-full items-center justify-center" v-if="!sectionList.length">
          <kingcmaioa-empty />
        </div>
      </div>
    </div>
  </div>
</template>

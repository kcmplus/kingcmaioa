<script lang="ts" setup>
import { reactive, toRefs, watch } from 'vue';

import { useModal } from '@kingcmaioa/ui/modal';

import SelectModal from './SelectModal.vue';

interface State {
  topKProps: any;
  thresholdProps: any;
  activeKey: any[];
  knowledgeList: any[];
}

const props = defineProps(['data']);

defineExpose({ initSelectedList });

const state = reactive<State>({
  topKProps: {
    min: 1,
    max: 10,
    step: 1,
    precision: 0,
  },
  thresholdProps: {
    min: 0,
    max: 1,
    step: 0.1,
    precision: 1,
  },
  activeKey: [],
  knowledgeList: [],
});
const { topKProps, thresholdProps, activeKey, knowledgeList } = toRefs(state);
const [registerSelectModal, { openModal: openSelectModal }] = useModal();

watch(
  () => state.knowledgeList,
  (val) => {
    props.data.knowledgeList = val.map((o) => o.id);
  },
  { deep: true },
);

// 新增知识库
function handleAdd() {
  openSelectModal(true, { list: state.knowledgeList || [] });
}
function handleUpdateKnowledgeList(data) {
  state.knowledgeList = data;
  openPanel('1');
}
function handleDelKnowledge(index) {
  state.knowledgeList.splice(index, 1);
}
function openPanel(key) {
  if (!state.activeKey.includes(key)) state.activeKey.push(key);
}
function onNumberChange(value, key) {
  if (!value) props.data[key] = state[`${key}Props`].min;
}
function initSelectedList(list) {
  state.knowledgeList = list;
}
</script>

<template>
  <div class="agent-design-center-config">
    <a-collapse v-model:active-key="activeKey" :bordered="false">
      <a-collapse-panel key="1" header="关联知识库">
        <template #extra>
          <span class="link-text text-[12px]" @click.stop="handleAdd"><i class="icon-ym icon-ym-btn-add mr-[2px] text-[12px]"></i>添加</span>
        </template>
        <p class="config-tip" v-if="!knowledgeList?.length">将文档或表格上传为知识库后，用户发送消息时，应用能够引用知识库中的内容回答用户问题</p>
        <div class="agent-select-list agent-select-list-selected" v-else>
          <div class="agent-select-item" v-for="(item, index) in knowledgeList" :key="item.id">
            <div class="agent-select-item-icon" :style="{ backgroundColor: item.iconBackground || '#008cff' }">
              <i :class="item.icon"></i>
            </div>
            <div class="agent-select-item-text">
              <p>{{ item.fullName }}</p>
              <p class="sub-text">{{ item.creatorUserId }}</p>
            </div>
            <div class="agent-select-item-action">
              <a-tooltip title="删除">
                <i class="icon-ym icon-ym-btn-clearn agent-select-item-action-icon" @click="handleDelKnowledge(index)"></i>
              </a-tooltip>
            </div>
          </div>
        </div>
      </a-collapse-panel>
      <a-collapse-panel key="2" header="知识库配置">
        <div class="font-medium">召回</div>
        <div class="config-title mt-[6px]">
          <div>调用方式</div>
          <div>
            <a-radio-group v-model:value="data.recall">
              <a-radio :value="0">强制调用</a-radio>
              <a-radio :value="1">按需调用</a-radio>
            </a-radio-group>
          </div>
        </div>
        <p class="config-tip" v-if="data.recall">根据情况判断是否查找知识库</p>
        <p class="config-tip" v-else>每次对话都先查找知识库进行回答</p>
        <template v-if="data.recall">
          <div class="config-title mt-[10px]">
            <div><span class="required-sign">*</span>判断规则</div>
            <a-tooltip placement="topRight" title="例如：该知识包含了员工差旅规则的详细内容，当咨询的问题是关于员工差旅规则时，应该在该知识库中查找内容。">
              <span class="link-text">示例</span>
            </a-tooltip>
          </div>
          <a-textarea v-model:value="data.ruleContent" placeholder="请输入调用知识库的详细场景描述" :auto-size="{ minRows: 5, maxRows: 5 }" :maxlength="500" />
        </template>
        <div class="config-title mt-[10px]">
          <div>最大召回数量</div>
          <div class="flex">
            <a-slider class="w-[150px]" v-bind="topKProps" v-model:value="data.topK" />
            <a-input-number class="ml-[6px] !w-[80px]" v-bind="topKProps" v-model:value="data.topK" @change="onNumberChange($event, 'topK')" />
          </div>
        </div>
        <p class="config-tip">从各个知识库中匹配到的结果中，按与问题的匹配度，从大到小依次排列并返回前 N 个结果</p>
        <div class="config-title mt-[10px]">
          <div>最小匹配度</div>
          <div class="flex">
            <a-slider class="w-[150px]" v-bind="thresholdProps" v-model:value="data.threshold" />
            <a-input-number class="ml-[6px] !w-[80px]" v-bind="thresholdProps" v-model:value="data.threshold" @change="onNumberChange($event, 'threshold')" />
          </div>
        </div>
        <p class="config-tip">从各个知识库中匹配到的结果中，筛选出匹配度高于要求的结果，低于匹配度的结果会被筛除</p>
        <a-divider />
        <div class="font-medium">回复</div>
        <div class="config-title my-[6px]">
          <div>无召回回复<BasicHelp text="当知识库没有召回内容式时的回复话术" /></div>
          <div>
            <a-radio-group v-model:value="data.type">
              <a-radio :value="0">默认</a-radio>
              <a-radio :value="1">自定义</a-radio>
            </a-radio-group>
          </div>
        </div>
        <a-textarea v-model:value="data.content" placeholder="请输入" :rows="3" :maxlength="500" show-count v-if="data.type" />
        <a-textarea v-model:value="data.defaultContent" placeholder="请输入" :rows="3" :maxlength="500" show-count disabled v-else />
      </a-collapse-panel>
    </a-collapse>

    <SelectModal @register="registerSelectModal" @reload="handleUpdateKnowledgeList" />
  </div>
</template>

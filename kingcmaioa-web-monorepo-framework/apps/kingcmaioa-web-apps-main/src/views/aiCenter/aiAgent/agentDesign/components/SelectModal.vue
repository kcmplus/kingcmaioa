<script lang="ts" setup>
import { computed, reactive, toRefs, watch } from 'vue';

import { ScrollContainer } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { cloneDeep } from 'lodash-es';

import { getKnowledgeList } from '#/api/aiCenter/aiKnowledge';
import { getMcpSelector } from '#/api/aiCenter/aiMcp';
import { getAiSkillsList } from '#/api/aiCenter/aiSkills';
import { getAiToolList } from '#/api/aiCenter/aiTool';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

interface State {
  keyword: string;
  list: any[];
  selectedData: any[];
  selectedIds: string[];
}

const props = defineProps({
  type: {
    default: 'knowledge',
    type: String,
  },
});

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  keyword: '',
  list: [],
  selectedData: [],
  selectedIds: [],
});
const { keyword, list, selectedIds } = toRefs(state);

const [registerModal, { closeModal, changeLoading }] = useModalInner(init);

const getTitle = computed(() => {
  if (props.type === 'knowledge') return '知识库';
  if (props.type === 'mcp') return 'MCP服务';
  if (props.type === 'skill') return 'Skills';
  return '工具';
});

watch(
  () => state.selectedData,
  (val) => {
    state.selectedIds = val.map((o) => o.id);
  },
  { deep: true },
);

function init(data) {
  state.selectedData = cloneDeep(data.list || []);
  state.keyword = '';
  handleSearch();
}
function handleSearch() {
  state.list = [];
  initData();
}
function getApi(type) {
  let api = getAiToolList;
  switch (type) {
    case 'knowledge': {
      api = getKnowledgeList;
      break;
    }
    case 'mcp': {
      api = getMcpSelector;
      break;
    }
    case 'skill': {
      api = getAiSkillsList;
      break;
    }
    default: {
      api = getAiToolList;
      break;
    }
  }
  return api;
}
function initData() {
  changeLoading(true);
  const listApi = getApi(props.type);
  listApi({ keyword: state.keyword })
    .then((res) => {
      state.list = res.data.list;
      changeLoading(false);
    })
    .catch(() => {
      changeLoading(false);
    });
}
function handleClick(data) {
  const index = state.selectedData.findIndex((o) => o.id === data.id);
  if (index !== -1) return state.selectedData.splice(index, 1);
  state.selectedData.push(data);
}
function handleSubmit() {
  closeModal();
  emit('reload', state.selectedData);
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="`选择${getTitle}`" show-ok-btn @ok="handleSubmit">
    <a-input-search class="mb-[10px] w-[250px]" v-model:value="keyword" placeholder="输入关键字" allow-clear @search="handleSearch" />
    <ScrollContainer class="h-[400px] pb-[20px]">
      <div class="agent-select-list" v-if="list.length">
        <div class="agent-select-item" v-for="item in list" :key="item.id" @click="handleClick(item)">
          <div class="agent-select-item-icon" :style="{ backgroundColor: item.iconBackground || '#008cff' }" v-if="type === 'knowledge'">
            <i :class="item.icon"></i>
          </div>
          <img :src="getAuthMediaUrl(item.icon)" class="agent-select-item-icon" v-else />
          <div class="agent-select-item-text">
            <p>{{ item.fullName }}</p>
            <p class="sub-text">{{ type === 'knowledge' ? item.creatorUserId : item.description }}</p>
          </div>
          <div class="agent-select-item-action">
            <div class="agent-select-item-action-checkbox">
              <a-checkbox :checked="selectedIds.includes(item.id)" />
            </div>
          </div>
        </div>
      </div>
      <div class="pt-[50px]" v-else>
        <kingcmaioa-empty />
      </div>
    </ScrollContainer>
  </BasicModal>
</template>

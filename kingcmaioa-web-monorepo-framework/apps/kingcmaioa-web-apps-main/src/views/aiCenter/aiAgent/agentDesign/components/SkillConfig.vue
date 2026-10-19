<script lang="ts" setup>
import { nextTick, reactive, toRefs, watch } from 'vue';

import { useModal } from '@kingcmaioa/ui/modal';

import { DeleteOutlined, FileSearchOutlined } from '@ant-design/icons-vue';

import { getAuthMediaUrl } from '#/utils/kingcmaioa';

import McpDetail from '../../../aiMcp/Detail.vue';
import SkillDetail from '../../../aiSkills/Detail.vue';
import ToolDetail from '../../../aiTool/Detail.vue';
import SelectModal from './SelectModal.vue';

interface State {
  activeKey: any[];
  activeType: number;
  activeSelectType: string;
  toolList: any[];
  mcpList: any[];
  skillsList: any[];
}

const props = defineProps(['data']);

defineExpose({ initSelectedList });

const state = reactive<State>({
  activeKey: [],
  activeType: 0,
  activeSelectType: '',
  toolList: [],
  mcpList: [],
  skillsList: [],
});
const { activeKey, activeSelectType, toolList, mcpList, skillsList } = toRefs(state);
const [registerSelectModal, { openModal: openSelectModal }] = useModal();
const [registerToolDetail, { openModal: openToolDetailModal }] = useModal();
const [registerMcpDetail, { openModal: openMcpDetailModal }] = useModal();
const [registerSkillDetail, { openModal: openSkillDetailModal }] = useModal();

watch(
  () => state.toolList,
  (val) => {
    props.data.toolList = val.map((o) => o.id);
  },
  { deep: true },
);
watch(
  () => state.mcpList,
  (val) => {
    props.data.mcpList = val.map((o) => o.id);
  },
  { deep: true },
);
watch(
  () => state.skillsList,
  (val) => {
    props.data.skillsList = val.map((o) => o.id);
  },
  { deep: true },
);

// 新增工具
function handleAdd(type) {
  state.activeType = type;
  state.activeSelectType = type === 2 ? 'skill' : type === 1 ? 'mcp' : 'tool';
  const key = getKey(type);
  nextTick(() => {
    openSelectModal(true, { list: state[key] || [] });
  });
}
function handleUpdateList(data) {
  const key = getKey(state.activeType);
  state[key] = data;
  openPanel(state.activeType);
}
function handleDel(index, type) {
  const key = getKey(type);
  state[key].splice(index, 1);
}
function getKey(type) {
  let key = 'toolList';
  switch (type) {
    case 1: {
      key = 'mcpList';
      break;
    }
    case 2: {
      key = 'skillsList';
      break;
    }
    default: {
      key = 'toolList';
      break;
    }
  }
  return key;
}
function openPanel(key) {
  if (!state.activeKey.includes(key)) state.activeKey.push(key);
}
function initSelectedList(key, list) {
  state[key] = list;
}
</script>

<template>
  <div class="agent-design-center-config">
    <a-collapse v-model:active-key="activeKey" :bordered="false">
      <a-collapse-panel :key="0" header="工具管理">
        <template #extra>
          <span class="link-text text-[12px]" @click.stop="handleAdd(0)"><i class="icon-ym icon-ym-btn-add mr-[2px] text-[12px]"></i>添加</span>
        </template>
        <p class="config-tip" v-if="!toolList.length">添加工具来增强能力，大模型会根据你的输入和描述，智能调用工具</p>
        <div class="agent-select-list agent-select-list-selected" v-else>
          <div class="agent-select-item" v-for="(item, index) in toolList" :key="item.id">
            <img :src="getAuthMediaUrl(item.icon)" class="agent-select-item-icon" />
            <div class="agent-select-item-text">
              <p>{{ item.fullName }}</p>
              <p class="sub-text">{{ item.description }}</p>
            </div>
            <div class="agent-select-item-action">
              <a-tooltip title="详情">
                <FileSearchOutlined class="agent-select-item-action-icon" @click="openToolDetailModal(true, { ...item })" />
              </a-tooltip>
              <a-tooltip title="删除">
                <DeleteOutlined class="agent-select-item-action-icon" @click="handleDel(index, 0)" />
              </a-tooltip>
            </div>
          </div>
        </div>
      </a-collapse-panel>
      <a-collapse-panel :key="1" header="MCP服务">
        <template #extra>
          <span class="link-text text-[12px]" @click.stop="handleAdd(1)"><i class="icon-ym icon-ym-btn-add mr-[2px] text-[12px]"></i>添加</span>
        </template>
        <p class="config-tip" v-if="!mcpList.length">添加MCP来增强能力，大模型会根据你的输入和描述，智能调用MCP</p>
        <div class="agent-select-list agent-select-list-selected" v-else>
          <div class="agent-select-item" v-for="(item, index) in mcpList" :key="item.id">
            <img :src="getAuthMediaUrl(item.icon)" class="agent-select-item-icon" />
            <div class="agent-select-item-text">
              <p>{{ item.fullName }}</p>
              <p class="sub-text">{{ item.description }}</p>
            </div>
            <div class="agent-select-item-action">
              <a-tooltip title="详情">
                <FileSearchOutlined class="agent-select-item-action-icon" @click="openMcpDetailModal(true, { ...item })" />
              </a-tooltip>
              <a-tooltip title="删除">
                <DeleteOutlined class="agent-select-item-action-icon" @click="handleDel(index, 1)" />
              </a-tooltip>
            </div>
          </div>
        </div>
      </a-collapse-panel>
      <a-collapse-panel :key="2" header="Skills服务">
        <template #extra>
          <span class="link-text text-[12px]" @click.stop="handleAdd(2)"><i class="icon-ym icon-ym-btn-add mr-[2px] text-[12px]"></i>添加</span>
        </template>
        <p class="config-tip" v-if="!skillsList.length">添加Skills来增强能力，大模型会根据你的输入和描述，智能调用Skills</p>
        <div class="agent-select-list agent-select-list-selected" v-else>
          <div class="agent-select-item" v-for="(item, index) in skillsList" :key="item.id">
            <img :src="getAuthMediaUrl(item.icon)" class="agent-select-item-icon" />
            <div class="agent-select-item-text">
              <p>{{ item.fullName }}</p>
              <p class="sub-text">{{ item.description }}</p>
            </div>
            <div class="agent-select-item-action">
              <a-tooltip title="详情">
                <FileSearchOutlined class="agent-select-item-action-icon" @click="openSkillDetailModal(true, { ...item })" />
              </a-tooltip>
              <a-tooltip title="删除">
                <DeleteOutlined class="agent-select-item-action-icon" @click="handleDel(index, 2)" />
              </a-tooltip>
            </div>
          </div>
        </div>
      </a-collapse-panel>
    </a-collapse>

    <SelectModal :type="activeSelectType" @register="registerSelectModal" @reload="handleUpdateList" />
    <ToolDetail @register="registerToolDetail" />
    <McpDetail @register="registerMcpDetail" />
    <SkillDetail @register="registerSkillDetail" />
  </div>
</template>

<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { getInfo } from '#/api/aiCenter/aiMcp';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

interface State {
  dataForm: any;
}

defineEmits(['register']);
const state = reactive<State>({
  dataForm: {},
});
const { dataForm } = toRefs(state);
const [registerModal, { changeLoading }] = useModalInner(init);

function init(data) {
  changeLoading(true);
  state.dataForm.id = data.id || '';
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id).then((res) => {
      state.dataForm = res.data;
      changeLoading(false);
    });
  }
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :width="700" :show-ok-btn="false" title="详情" destroy-on-close>
    <div class="mcp-info-main">
      <div class="mcp-head">
        <img :src="getAuthMediaUrl(dataForm.icon)" class="mcp-head-img" />
        <div class="mcp-head-text">
          <p class="mcp-head-title" :title="dataForm.fullName">{{ dataForm.fullName }}</p>
          <a-tag :color="dataForm.state ? 'success' : 'warning'">{{ dataForm.state ? '已同步' : '未同步' }}</a-tag>
        </div>
      </div>
      <div class="mcp-desc" v-if="dataForm.description">{{ dataForm.description }}</div>
      <h2 class="mcp-cap">工具列表</h2>
      <div class="mcp-list" v-if="dataForm?.toolList?.length">
        <div class="mcp-list-item" v-for="item in dataForm.toolList" :key="item.id">
          <p class="mb-1">{{ item.fullName }}</p>
          <p class="mcp-list-item-desc">{{ item.description }}</p>
        </div>
      </div>
      <div class="pb-1" v-else>
        <kingcmaioa-empty />
      </div>
    </div>
  </BasicModal>
</template>
<style lang="scss" scoped>
.mcp-info-main {
  .mcp-head {
    display: flex;
    align-items: center;
    margin-bottom: 10px;

    .mcp-head-img {
      flex-shrink: 0;
      width: 56px;
      height: 56px;
      margin-right: 10px;
      overflow: hidden;
      border-radius: 8px;
    }

    .mcp-head-text {
      flex: 1;
      min-width: 0;
      overflow: hidden;
    }

    .mcp-head-title {
      margin-bottom: 8px;
      overflow: hidden;
      text-overflow: ellipsis;
      font-size: 16px;
      font-weight: 500;
      line-height: 22px;
      white-space: nowrap;
    }
  }

  .mcp-desc {
    max-height: 80px;
    padding: 8px 12px;
    margin-bottom: 10px;
    overflow-y: auto;
    font-size: 14px;
    line-height: 20px;
    color: var(--text-color-label);
    background: var(--app-main-background);
    border-radius: 6px;
  }

  .mcp-cap {
    font-size: 16px;
    font-weight: 500;
  }

  .mcp-list {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 12px;
    padding-bottom: 20px;
    margin-top: 10px;
    margin-bottom: 20px;
  }

  .mcp-list-item {
    padding: 10px;
    border: 1px solid var(--border-color-base);
    border-radius: 8px;

    .mcp-list-item-desc {
      font-size: 12px;
      color: var(--text-color-secondary);
    }
  }
}
</style>

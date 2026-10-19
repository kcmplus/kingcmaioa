<script lang="ts" setup>
import { onMounted, reactive, toRefs } from 'vue';

import { ScrollContainer } from '@kingcmaioa/ui';

import { getRelationAgentList } from '#/api/aiCenter/aiKnowledge';

interface State {
  list: any[];
  listLoading: boolean;
}

const props = defineProps(['knowledgeId']);

const state = reactive<State>({
  list: [],
  listLoading: false,
});
const { list, listLoading } = toRefs(state);

function initData() {
  state.listLoading = true;
  getRelationAgentList(props.knowledgeId)
    .then((res) => {
      state.list = res.data;
      state.listLoading = false;
    })
    .catch(() => {
      state.listLoading = false;
    });
}

onMounted(() => {
  initData();
});
</script>

<template>
  <div class="library-agent-container kingcmaioa-card-container">
    <kingcmaioa-group-title content="已关联的智能体" />
    <div class="kingcmaioa-card-container-main" v-loading="listLoading">
      <ScrollContainer>
        <div class="kingcmaioa-card-container-list">
          <a-row :gutter="20">
            <a-col class="kingcmaioa-card-item" :sm="12" :md="8" :xl="6" v-for="item in list" :key="item.id">
              <a-card hoverable>
                <div class="kingcmaioa-card-item-main">
                  <div class="kingcmaioa-card-item-header">
                    <div class="kingcmaioa-card-item-icon" :style="{ backgroundColor: item.iconBackground || '#008cff' }">
                      <i :class="item.icon"></i>
                    </div>
                    <div class="kingcmaioa-card-item-header-text">
                      <p class="kingcmaioa-card-item-title" :title="item.fullName">{{ item.fullName }}</p>
                      <p class="kingcmaioa-card-item-sub-title" :title="item.creatorUserId">{{ item.creatorUserId }}</p>
                    </div>
                  </div>
                  <p class="kingcmaioa-card-item-desc">{{ item.description }}</p>
                </div>
              </a-card>
            </a-col>
          </a-row>
        </div>
        <kingcmaioa-empty v-if="!list.length" />
      </ScrollContainer>
    </div>
  </div>
</template>

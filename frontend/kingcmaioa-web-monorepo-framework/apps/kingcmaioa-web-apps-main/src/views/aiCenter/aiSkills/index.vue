<script lang="ts" setup>
import { onMounted, reactive, toRefs } from 'vue';

import { ScrollContainer } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';

import { getAiSkillsList } from '#/api/aiCenter/aiSkills';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

import Detail from './Detail.vue';

interface State {
  list: any[];
  listLoading: boolean;
}

defineOptions({ name: 'AiModelAiSkill' });

const state = reactive<State>({
  list: [],
  listLoading: false,
});
const { list, listLoading } = toRefs(state);
const [registerDetail, { openModal }] = useModal();

function addOrUpdateHandle(item) {
  openModal(true, { ...item });
}
function initData() {
  state.listLoading = true;
  getAiSkillsList()
    .then((res) => {
      state.list = res.data.list;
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
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content kingcmaioa-card-container">
        <div class="kingcmaioa-card-container-main" v-loading="listLoading">
          <ScrollContainer>
            <div class="kingcmaioa-card-container-list">
              <a-row :gutter="20">
                <a-col class="kingcmaioa-card-item" :sm="12" :md="8" :xl="6" v-for="item in list" :key="item.id" @click="addOrUpdateHandle(item)">
                  <a-card hoverable>
                    <div class="kingcmaioa-card-item-main">
                      <div class="kingcmaioa-card-item-header">
                        <img :src="getAuthMediaUrl(item.icon)" class="kingcmaioa-card-item-illustration" />
                        <div class="kingcmaioa-card-item-header-text">
                          <p class="kingcmaioa-card-item-title" :title="item.fullName">{{ item.fullName }}</p>
                        </div>
                      </div>
                      <p class="kingcmaioa-card-item-desc">{{ item.description }}</p>
                      <div class="kingcmaioa-card-item-footer">
                        <div class="left-handle">
                          <a-tag color="processing">内置</a-tag>
                        </div>
                      </div>
                    </div>
                  </a-card>
                </a-col>
              </a-row>
            </div>
            <kingcmaioa-empty v-if="!list.length" />
          </ScrollContainer>
        </div>
      </div>
    </div>
    <Detail @register="registerDetail" />
  </div>
</template>

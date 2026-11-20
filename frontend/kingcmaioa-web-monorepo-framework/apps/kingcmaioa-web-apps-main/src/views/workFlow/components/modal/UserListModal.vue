<script lang="ts" setup>
import { ref } from 'vue';

import { ScrollContainer } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { getAuthMediaUrl } from '#/utils/kingcmaioa';

const emit = defineEmits(['register', 'confirm']);
const userList = ref<any[]>([]);
const [registerModal, { closeModal }] = useModalInner(init);

function init(data) {
  userList.value = data.userList || [];
}
function handleSelectUser(id) {
  emit('confirm', id);
  closeModal();
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="发起人员" :width="600" :footer="null" destroy-on-close class="kingcmaioa-flow-user-list-modal">
    <div class="flow-user-list">
      <ScrollContainer>
        <div class="user-item-main" v-for="item in userList" :key="item.id" @click="handleSelectUser(item.id)">
          <a-avatar class="user-avatar" :size="40" :src="getAuthMediaUrl(item.headIcon)" />
          <div class="user-text">
            <p class="user-name">{{ item.fullName }}</p>
            <p class="user-organize" :title="item.organize">{{ item.organize }}</p>
          </div>
        </div>
      </ScrollContainer>
    </div>
  </BasicModal>
</template>

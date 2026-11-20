<script lang="ts" setup>
import { computed, onMounted, ref, unref, watch } from 'vue';

import { useAttrs } from '@kingcmaioa/hooks';

import { useUserStore } from '@vben/stores';

import { Avatar, Input } from 'ant-design-vue';
import dayjs from 'dayjs';

import { getAuthMediaUrl } from '#/utils/kingcmaioa';
import { getUserDisplayName, parseUserIdTokens, resolveUsersByIds } from '#/utils/userDisplay';

import { openDataProps } from './props';

defineOptions({ inheritAttrs: false, name: 'KingcmaioaOpenData' });
const props = defineProps(openDataProps);
const innerValue = ref('');
const userDisplay = ref<{ name: string; headIcon?: string }>({ name: '' });
const attrs: any = useAttrs({ excludeDefaultKeys: false });
const userStore = useUserStore();

const getUserInfo: any = computed(() => userStore.getUserInfo || {});
const getStyle = computed(() => (Reflect.has(unref(attrs), 'style') ? unref(attrs).style : {}));
const isCurrUser = computed(() => props.type === 'currUser');

async function resolveCurrUserDisplay() {
  const info = unref(getUserInfo) || {};
  const ids = [...parseUserIdTokens(props.userId), ...parseUserIdTokens(props.value)];
  if (ids.length) {
    const users = await resolveUsersByIds(ids);
    if (users[0]) {
      userDisplay.value = {
        name: getUserDisplayName(users[0]),
        headIcon: users[0].headIcon,
      };
      return;
    }
  }
  const fromValue = getUserDisplayName(props.value);
  if (fromValue) {
    userDisplay.value = {
      name: fromValue,
      headIcon: fromValue === info.userName ? info.headIcon : undefined,
    };
    return;
  }
  // 新建：回落当前登录人
  userDisplay.value = {
    name: info.userName || '',
    headIcon: info.headIcon,
  };
}

function setValue() {
  if (props.type === 'currUser') {
    const info = unref(getUserInfo) || {};
    innerValue.value = info.userName || '';
    resolveCurrUserDisplay();
  }
  if (props.type === 'currTime') {
    innerValue.value = dayjs().format('YYYY-MM-DD HH:mm:ss');
  }
  if (props.type === 'currOrganize' && unref(getUserInfo).organizeList?.length) {
    const list = unref(getUserInfo).organizeList.map((o) => o.treeName);
    innerValue.value = list.join(',');
  }
  if (props.type === 'currPosition' && unref(getUserInfo).positionList?.length) {
    const list = unref(getUserInfo).positionList.map((o) => o.treeName);
    innerValue.value = list.join(',');
  }
}

watch(
  () => [props.value, props.userId, props.type],
  () => {
    if (props.type === 'currUser') resolveCurrUserDisplay();
  },
);

onMounted(() => {
  setValue();
});
</script>

<template>
  <div :style="getStyle" class="kingcmaioa-open-data">
    <template v-if="isCurrUser">
      <div class="open-data-user" :class="{ 'is-detailed': detailed, 'is-disabled': disabled }">
        <Avatar :size="detailed ? 22 : 24" :src="userDisplay.headIcon ? getAuthMediaUrl(userDisplay.headIcon) : undefined" class="open-data-user__avatar">
          {{ userDisplay.name ? userDisplay.name.slice(0, 1) : '' }}
        </Avatar>
        <span class="open-data-user__name">{{ userDisplay.name || placeholder || '系统自动生成' }}</span>
      </div>
    </template>
    <template v-else>
      <Input v-if="!detailed" :disabled="disabled" :value="value" :placeholder="placeholder || '系统自动生成'" readonly />
      <p v-else class="m-0">{{ value || '' }}</p>
    </template>
  </div>
</template>

<style scoped lang="scss">
.open-data-user {
  display: inline-flex;
  gap: 8px;
  align-items: center;
  width: 100%;
  min-height: 32px;
  padding: 0 11px;
  color: rgba(0, 0, 0, 0.88);
  background: #f5f5f5;
  border: 1px solid #d9d9d9;
  border-radius: 6px;

  &.is-detailed {
    min-height: auto;
    padding: 0;
    background: transparent;
    border: none;
  }

  &.is-disabled {
    color: rgba(0, 0, 0, 0.25);
    cursor: not-allowed;
  }

  &__avatar {
    flex-shrink: 0;
    background: #d6e4ff;
    color: #1d39c4;
    font-size: 12px;
  }

  &__name {
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
}
</style>

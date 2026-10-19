<script setup lang="ts">
import { computed } from 'vue';

import { useGo } from '@kingcmaioa/hooks';

import { preferences, usePreferences } from '@vben/preferences';
import { useUserStore } from '@vben/stores';

import defaultLogo from '#/assets/images/kingcmaioa.png';
import { useBaseStore } from '#/store';
import { getAuthMediaUrl, getRealKingcmaioaAppEnCode } from '#/utils/kingcmaioa';

defineOptions({ name: 'KingcmaioaLogo' });

const userStore = useUserStore();
const baseStore = useBaseStore();
const go = useGo();
const { isHeaderNav, isMixedNav, isMobile, isSideMixedNav, isHeaderMixedNav, isHeaderSidebarNav, sidebarCollapsed } = usePreferences();

const getUserInfo: any = computed(() => userStore.getUserInfo || {});
const getSysConfig = computed(() => baseStore.sysConfigInfo);
const getIsChildApp = computed(() => {
  const appEnCode = getRealKingcmaioaAppEnCode();
  return appEnCode && !['teamwork', 'workFlow'].includes(appEnCode);
});
const getCollapsed = computed(() => {
  if (isMobile.value && sidebarCollapsed.value) {
    return true;
  }
  if (isHeaderNav.value || isMixedNav.value || isHeaderSidebarNav.value) {
    return false;
  }
  return sidebarCollapsed.value || isSideMixedNav.value || isHeaderMixedNav.value;
});
const logoClass = computed(() => {
  const { collapsedShowTitle } = preferences.sidebar;
  const classes: string[] = [];

  if ((collapsedShowTitle && sidebarCollapsed.value && !isMixedNav.value) || getCollapsed.value) {
    classes.push('mx-auto');
  }

  if (isSideMixedNav.value) {
    classes.push('flex-center');
  }

  return classes.join(' ');
});

function clickLogo() {
  go(preferences.app.defaultHomePath);
}
</script>

<template>
  <div class="flex h-full items-center text-lg" @click="clickLogo">
    <div :class="logoClass" class="flex h-full cursor-pointer items-center gap-1 overflow-hidden px-[5px] text-lg leading-normal transition-all duration-500">
      <template v-if="getIsChildApp">
        <a-image class="kingcmaioa-logo" :src="getAuthMediaUrl(getUserInfo.systemIcon)" :fallback="defaultLogo" :preview="false" v-if="getUserInfo?.systemIcon" />
        <span v-if="!getCollapsed" class="text-foreground ml-1 truncate text-nowrap font-medium">
          {{ getUserInfo.systemName }}
        </span>
      </template>
      <template v-else>
        <a-image class="kingcmaioa-logo" :src="getAuthMediaUrl(getSysConfig.logoIcon)" :fallback="defaultLogo" :preview="false" v-if="getSysConfig?.logoIcon" />
        <img class="kingcmaioa-logo" :src="defaultLogo" v-else />
        <span v-if="!getCollapsed" class="text-foreground truncate text-nowrap text-[18px] font-medium">
          {{ getSysConfig.title }}
        </span>
      </template>
    </div>
  </div>
</template>
<style lang="scss" scoped>
.kingcmaioa-logo-icon {
  display: block;
  font-size: 30px;
  text-align: center;
}

:deep(.ant-image),
.kingcmaioa-logo {
  width: 56px;
  height: 56px;
  object-fit: cover;
  border-radius: var(--radius);

  .kingcmaioa-logo {
    width: 56px;
    height: 56px;
    object-fit: cover;
    border-radius: var(--radius);
  }
}
</style>

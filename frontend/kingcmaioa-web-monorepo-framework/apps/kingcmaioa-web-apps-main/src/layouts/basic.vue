<script lang="ts" setup>
import { computed, inject, onBeforeMount, onMounted, provide, watch } from 'vue';
import { useRouter } from 'vue-router';

import { useModal } from '@kingcmaioa/ui/modal';

import { useWatermark } from '@vben/hooks';
import { BasicLayout } from '@vben/layouts';
import { preferences } from '@vben/preferences';
import { useTabbarStore, useUserStore } from '@vben/stores';

import { useWebSocket } from '#/hooks/web/useWebSocket';
import { useAuthStore } from '#/store';
import { kcgMenuUi } from '#/locales/kcg-ui';
import { getAuthMediaUrl, getKingcmaioaAppEnCode, getRealKingcmaioaAppEnCode } from '#/utils/kingcmaioa';
import FlowDesginModal from '#/views/onlineDev/flowEngine/DesignForm.vue';
import FormDesginModal from '#/views/onlineDev/formDesign/Form.vue';

import AiHelper from './aiHelper/index.vue';
import FullScreen from './header/full-screen.vue';
import HeaderCustom from './header/index.vue';
import Languagetoggle from './header/language-toggle.vue';
import TenantDropDown from './header/tenant-dropdown/index.vue';
import UserDropDown from './header/user-dropdown/index.vue';
import LockScreen from './lock-screen.vue';
import Logo from './logo.vue';
import SystemToggle from './system-toggle.vue';

const emitter: any = inject('emitter');
const router = useRouter();
const userStore = useUserStore();
const authStore = useAuthStore();
const { destroyWatermark, updateWatermark } = useWatermark();
const { initWebSocket } = useWebSocket();
const [registerFormDesgin, { openModal: openFormDesginModal }] = useModal();
const [registerFlowDesgin, { openModal: openFlowDesginModal }] = useModal();

const getUserInfo: any = computed(() => userStore.getUserInfo || {});
const avatar = computed(() => getAuthMediaUrl(userStore.userInfo?.headIcon));
const getShowSystemToggleIcon = computed(() => {
  const appEnCode = getKingcmaioaAppEnCode();
  return !!appEnCode && !['teamwork', 'workFlow'].includes(appEnCode);
});
/** KCG供应链：侧栏启用 Vuexy 深色菜单皮肤 */
const isKcgSupplyApp = computed(() => getRealKingcmaioaAppEnCode() === 'kcgSupply');
const layoutClass = computed(() =>
  ['kingcmaioa-web-apps-main-layout', isKcgSupplyApp.value ? 'vx-kcg-layout' : ''].filter(Boolean).join(' '),
);
if (isKcgSupplyApp.value) provide('kcgMenuNameTranslator', kcgMenuUi);

async function handleLogout() {
  await authStore.logout(false);
}

watch(
  () => preferences.app.watermark,
  async (enable) => {
    if (enable) {
      await updateWatermark({
        content: `${userStore.userInfo?.userName}${userStore.userInfo?.mobilePhone || ''}`,
      });
    } else {
      destroyWatermark();
    }
  },
  { immediate: true },
);

function init() {
  const appEnCode = getKingcmaioaAppEnCode();
  if (['teamwork', 'workFlow'].includes(appEnCode) || appEnCode !== getRealKingcmaioaAppEnCode()) {
    const { setMenuList } = useTabbarStore();
    setMenuList(['close', 'affix', 'reload', 'close-left', 'close-right', 'close-other', 'close-all']);
  }
}
function openFormDesign(id) {
  openFormDesginModal(true, { id });
  reload();
}
function openFlowDesign(data) {
  openFlowDesginModal(true, { id: data.id, fullName: data.fullName });
  reload();
}
function reload() {
  if (router.currentRoute.value.path === '/onlineDev/formDesign' || router.currentRoute.value.path === '/onlineDev/flowEngine') emitter.emit('reloadList');
}

onMounted(() => {
  init();
  initWebSocket();
});
onBeforeMount(() => {
  if (preferences.app.watermark) {
    destroyWatermark();
  }
  emitter.on('openFormDesign', (id) => {
    openFormDesign(id);
  });
  emitter.on('openFlowDesign', (data) => {
    openFlowDesign(data);
  });
});
</script>

<template>
  <BasicLayout @clear-preferences-and-logout="handleLogout" :class="layoutClass">
    <template #logo>
      <Logo />
    </template>
    <template #header-left-1 v-if="getShowSystemToggleIcon">
      <SystemToggle />
    </template>
    <template #user-dropdown>
      <UserDropDown />
    </template>
    <template #lock-screen>
      <LockScreen :avatar @to-login="handleLogout" />
    </template>
    <template #header-fullscreen>
      <FullScreen />
    </template>
    <template #header-right-51>
      <HeaderCustom />
    </template>
    <template v-if="preferences.widget.languageToggle" #header-right-81>
      <Languagetoggle />
    </template>
    <template #header-right-91 v-if="getUserInfo?.isSaas">
      <TenantDropDown />
    </template>
  </BasicLayout>
  <AiHelper />
  <FormDesginModal @register="registerFormDesgin" @reload="reload" />
  <FlowDesginModal @register="registerFlowDesgin" @reload="reload" />
</template>

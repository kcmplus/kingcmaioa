<script lang="ts" setup>
import { computed, ref } from 'vue';

import banner2 from '#/assets/images/login/login-banner2.png';
import banner from '#/assets/images/login/login-banner.png';
import companyLogo from '#/assets/images/login/login-company-logo.png';
import { useBaseStore } from '#/store';

import LoginForm from './LoginForm.vue';
import LoginFormTitle from './LoginFormTitle.vue';

const baseStore = useBaseStore();
const loading = ref<boolean>(false);

const getSysConfig = computed(() => baseStore.getSysConfig);

function changeLoading(boo = false) {
  loading.value = !!boo;
}
</script>
<template>
  <div class="kingcmaioa-login-container" v-loading="loading">
    <div class="login-version" v-if="getSysConfig && getSysConfig.sysVersion">
      <p class="login-version-text">{{ getSysConfig.sysVersion }}</p>
    </div>
    <div class="login-header">
      <a class="login-company-logo" target="_blank" href="https://www.kcm123.com">
        <img class="login-company-logo-img -enter-x" :src="companyLogo" />
      </a>
    </div>
    <div class="login-left">
      <div class="login-banner">
        <img class="login-banner1" :src="banner" />
        <img class="login-banner2" :src="banner2" />
      </div>
      <div class="copyright">{{ getSysConfig.copyright }}</div>
    </div>
    <div class="login-content">
      <div class="kingcmaioa-login-container-form enter-x h-full">
        <LoginFormTitle />
        <LoginForm @change-loading="changeLoading" />
      </div>
    </div>
  </div>
</template>
<style lang="scss">
@use './index.scss' as *;
</style>

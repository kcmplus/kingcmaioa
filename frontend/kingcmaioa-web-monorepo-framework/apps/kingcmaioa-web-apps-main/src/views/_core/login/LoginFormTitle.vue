<script lang="ts" setup>
import { computed } from 'vue';

import { Image as AImage } from 'ant-design-vue';

import loginLogo from '#/assets/images/login/login_logo.png';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

const getLoginIcon = computed(() => localStorage.getItem('_APP_LOGIN_LOGO_') || '');
</script>
<template>
  <div>
    <AImage class="login-logo" :src="getAuthMediaUrl(getLoginIcon)" :fallback="loginLogo" :preview="false" v-if="getLoginIcon" />
    <img class="login-logo" :src="loginLogo" v-else />
  </div>
</template>

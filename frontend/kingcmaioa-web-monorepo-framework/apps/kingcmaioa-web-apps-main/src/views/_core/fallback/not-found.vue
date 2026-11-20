<script lang="ts" setup>
import { computed } from 'vue';

import { Fallback } from '@vben/common-ui';

import { getKingcmaioaAppEnCode, getRealKingcmaioaAppEnCode } from '#/utils/kingcmaioa';

defineOptions({ name: 'Fallback404Demo' });

const appEnCode = getKingcmaioaAppEnCode();

const getShowBack = computed(() => {
  return !['teamwork', 'workFlow'].includes(appEnCode) && appEnCode === getRealKingcmaioaAppEnCode();
});
</script>

<template>
  <Fallback status="404" :show-back="getShowBack" />
</template>

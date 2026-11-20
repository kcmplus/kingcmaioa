<script lang="ts" setup>
import { computed, unref } from 'vue';

import { useAttrs } from '@kingcmaioa/hooks';

import PopupSelect from './PopupSelect.vue';

defineOptions({ inheritAttrs: false, name: 'KingcmaioaPopupTableSelect' });

const attrs = useAttrs({ excludeDefaultKeys: false });

const getBindValue: any = computed(() => unref(attrs));
</script>

<template>
  <PopupSelect v-bind="getBindValue" />
</template>

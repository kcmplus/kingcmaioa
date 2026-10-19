<script lang="ts" setup>
import { useGo } from '@kingcmaioa/hooks';
import { encryptByBase64 } from '@kingcmaioa/utils';

import { linkProps } from './props';

defineOptions({ inheritAttrs: false, name: 'KingcmaioaLink' });
const props = defineProps(linkProps);
const emit = defineEmits(['click']);
const go = useGo();

function onClick(e) {
  emit('click', e);
  if (!props.href) return;
  if (props.target === '_self') {
    go(`/externalLink?href=${encryptByBase64(props.href)}`);
  } else if (props.target === '_blank') {
    window.open(props.href, props.target);
  }
}
</script>

<template>
  <p :style="textStyle" class="kingcmaioa-link">
    <span class="kingcmaioa-link--inner" @click="onClick">{{ content }}</span>
  </p>
</template>
<style lang="scss" scoped>
.kingcmaioa-link {
  margin: 0;
  font-size: 14px;
  line-height: 32px;
  color: var(--primary-color);

  & &--inner {
    word-break: break-all;
    cursor: pointer;
  }
}
</style>

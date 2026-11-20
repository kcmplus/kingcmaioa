<script lang="ts" setup>
import { computed, ref } from 'vue';

import { DoubleLeftOutlined, DoubleRightOutlined } from '@ant-design/icons-vue';

const props = defineProps({
  showFold: { default: false, type: Boolean },
  position: { default: 'left', type: String as PropType<'left' | 'right'> },
  width: { default: 260, type: Number },
  foldWidth: { default: 440, type: Number },
});

const isFold = ref(false);
const foldTooltipKey = ref(0);

const getClass = computed(() => [
  'kingcmaioa-aside',
  { [`kingcmaioa-aside-right`]: props.position === 'right', [`kingcmaioa-aside-left`]: props.position !== 'right', [`kingcmaioa-aside-fold`]: isFold.value },
]);

function toggleFold() {
  isFold.value = !isFold.value;
  foldTooltipKey.value = Date.now();
}
</script>
<template>
  <div :class="getClass" :style="{ '--aside-width': `${width || 260}px`, '--fold-width': `${foldWidth || 440}px` }">
    <slot></slot>
    <a-tooltip :title="isFold ? $t('component.form.fold') : $t('component.form.unfold')" :key="foldTooltipKey">
      <div class="kingcmaioa-aside-fold-btn" v-if="showFold" @click="toggleFold">
        <DoubleLeftOutlined v-if="isFold" />
        <DoubleRightOutlined v-else />
      </div>
    </a-tooltip>
  </div>
</template>

<style lang="scss" scoped>
.kingcmaioa-aside {
  position: relative;
  display: flex;
  flex-shrink: 0;
  flex-direction: column;
  width: var(--aside-width);
  height: 100%;
  overflow: hidden;
  background-color: var(--component-background);
  transition: 0.5s;

  &:hover {
    .kingcmaioa-aside-fold-btn {
      display: flex;
    }
  }

  &.kingcmaioa-aside-left {
    border-right: 1px solid var(--border-color-base);
  }

  &.kingcmaioa-aside-right {
    border-left: 1px solid var(--border-color-base);

    .kingcmaioa-aside-fold-btn {
      right: unset;
      left: 0;
      transform: rotateY(180deg);
    }
  }

  &.kingcmaioa-aside-fold {
    width: var(--fold-width);
  }

  .kingcmaioa-aside-fold-btn {
    position: absolute;
    top: calc(50% - 21px);
    right: 0;
    z-index: 10;
    display: none;
    align-items: center;
    justify-content: center;
    width: 20px;
    height: 42px;
    text-align: center;
    cursor: pointer;
    background: var(--component-background);
    border: 1px solid var(--border-color-base);
    border-radius: 4px 0 0 4px;
    box-shadow: 0 3px 6px rgb(0 0 0 / 10%);
  }
}
</style>

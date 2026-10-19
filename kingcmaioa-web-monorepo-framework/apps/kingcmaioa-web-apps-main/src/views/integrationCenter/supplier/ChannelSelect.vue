<script setup lang="ts">
import { computed } from 'vue';

import aliYun from '#/assets/images/supplier/aLiYun.png';
import dingding from '#/assets/images/supplier/dingding.png';
import feiShu from '#/assets/images/supplier/feiShu.png';
import qiYeWeiXin from '#/assets/images/supplier/qiYeWeiXin.png';
import tenXunYun from '#/assets/images/supplier/tenXunYun.png';
import weiXin from '#/assets/images/supplier/weiXin.png';

interface Props {
  value?: any;
  disabled?: boolean;
}

const props = defineProps<Props>();

const emit = defineEmits<{
  (e: 'update:value', val: any): void;
  (e: 'change', val: any): void;
}>();

const current = computed({
  get: () => props.value || 'TencentCloud',
  set: (val: any) => {
    emit('update:value', val);
    emit('change', val);
  },
});

const options = [
  {
    label: '腾讯云',
    value: 'TencentCloud',
    src: tenXunYun,
  },
  {
    label: '阿里云',
    value: 'AlibabaCloud',
    src: aliYun,
  },
  {
    label: '飞书',
    value: 'Feishu',
    src: feiShu,
  },
  {
    label: '钉钉',
    value: 'DingTalk',
    src: dingding,
  },
  {
    label: '企业微信',
    value: 'WeWork',
    src: qiYeWeiXin,
  },
  {
    label: '微信公众号',
    value: 'WeMP',
    src: weiXin,
  },
];

function handleClick(val: any) {
  if (props.disabled) return;
  current.value = val;
}
</script>

<template>
  <div class="channel-select">
    <div
      v-for="item in options"
      :key="item.value"
      class="channel-item"
      :class="{ active: current === item.value, disabled: props.disabled }"
      @click="handleClick(item.value)">
      <a-tooltip placement="bottom" :title="item.label"> <img :src="item.src" class="icon" /></a-tooltip>
    </div>
  </div>
</template>

<style scoped lang="scss">
.channel-select {
  display: flex;
  gap: 18px;
  justify-content: center;
}

.channel-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  background: var(--component-background);
  border: 1px solid var(--border-color-base);
  border-radius: 10px;
  transition: all 0.2s ease;

  .icon {
    width: 48px;
    height: 48px;
  }

  .label {
    font-size: 14px;
    color: var(--text-color-secondary);
  }

  &:hover {
    border-color: var(--primary-color);
  }

  &.disabled {
    cursor: not-allowed;
    opacity: 0.5;

    &:hover {
      border-color: var(--border-color-base);
    }
  }

  &.active {
    background: var(--border-color-base1);
    border-color: var(--primary-color);

    .label {
      font-weight: 500;
      color: var(--primary-color);
    }
  }
}
</style>

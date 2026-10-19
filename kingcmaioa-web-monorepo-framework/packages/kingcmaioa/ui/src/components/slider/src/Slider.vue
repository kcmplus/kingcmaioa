<script lang="ts" setup>
import { computed, ref, unref } from 'vue';

import { useAttrs } from '@kingcmaioa/hooks';

defineOptions({ inheritAttrs: false, name: 'KingcmaioaSlider' });

interface Props {
  value?: number;
  min?: number;
  max?: number;
  step?: number;
  disabled?: boolean;
  activeColor?: string;
  trackColor?: string;
  textColor?: string;
  showPercent?: boolean;
  barHeight?: number;
}

const props = withDefaults(defineProps<Props>(), {
  value: undefined,
  min: 0,
  max: 100,
  step: 1,
  disabled: false,
  activeColor: '#4A6FA5',
  trackColor: '#EBEFF5',
  textColor: '#8C9BAB',
  showPercent: true,
  barHeight: 8,
});

const emit = defineEmits(['update:value', 'change']);

const attrs: any = useAttrs({ excludeDefaultKeys: false });
const trackRef = ref<HTMLElement | null>(null);
const isDragging = ref(false);

const getStyle = computed(() => (Reflect.has(unref(attrs), 'style') ? unref(attrs).style : {}));

const currentValue = computed(() => {
  const raw = props.value ?? unref(attrs).value ?? 0;
  const num = Number(raw);
  return Number.isFinite(num) ? num : 0;
});

const percent = computed(() => {
  const range = props.max - props.min;
  if (range <= 0) return 0;
  const val = Math.min(props.max, Math.max(props.min, currentValue.value));
  return Math.round(((val - props.min) / range) * 100);
});

const displayPercent = computed(() => `${percent.value}%`);

const trackRadius = computed(() => `${props.barHeight / 2}px`);

function snapValue(ratio: number) {
  const range = props.max - props.min;
  let val = props.min + ratio * range;
  if (props.step > 0) {
    val = Math.round((val - props.min) / props.step) * props.step + props.min;
  }
  return Math.min(props.max, Math.max(props.min, val));
}

function updateValue(val: number) {
  if (props.disabled) return;
  emit('update:value', val);
  emit('change', val);
}

function getValueFromClientX(clientX: number) {
  const el = trackRef.value;
  if (!el) return currentValue.value;
  const rect = el.getBoundingClientRect();
  if (!rect.width) return currentValue.value;
  const ratio = Math.min(1, Math.max(0, (clientX - rect.left) / rect.width));
  return snapValue(ratio);
}

function onPointerDown(event: MouseEvent) {
  if (props.disabled) return;
  isDragging.value = true;
  updateValue(getValueFromClientX(event.clientX));
  document.addEventListener('mousemove', onPointerMove);
  document.addEventListener('mouseup', onPointerUp);
}

function onPointerMove(event: MouseEvent) {
  if (!isDragging.value || props.disabled) return;
  updateValue(getValueFromClientX(event.clientX));
}

function onPointerUp() {
  isDragging.value = false;
  document.removeEventListener('mousemove', onPointerMove);
  document.removeEventListener('mouseup', onPointerUp);
}
</script>

<template>
  <div :style="getStyle" class="kingcmaioa-progress-slider" :class="{ 'is-disabled': disabled, 'is-dragging': isDragging }">
    <div
      ref="trackRef"
      class="progress-track"
      :class="{ 'is-interactive': !disabled }"
      :style="{
        backgroundColor: trackColor,
        height: `${barHeight}px`,
        borderRadius: trackRadius,
      }"
      @mousedown="onPointerDown">
      <div
        class="progress-fill"
        :style="{
          width: `${percent}%`,
          backgroundColor: activeColor,
          borderRadius: trackRadius,
        }" />
    </div>
    <div v-if="showPercent" class="progress-text" :style="{ color: textColor }">{{ displayPercent }}</div>
  </div>
</template>

<style lang="scss" scoped>
.kingcmaioa-progress-slider {
  width: 100%;
  padding: 6px 0;

  .progress-track {
    position: relative;
    width: 100%;
    overflow: hidden;

    &.is-interactive {
      cursor: pointer;
    }
  }

  .progress-fill {
    position: absolute;
    top: 0;
    left: 0;
    height: 100%;
    transition: width 0.2s ease;
  }

  .progress-text {
    margin-top: 6px;
    font-size: 12px;
    line-height: 1;
    text-align: left;
  }

  &.is-dragging {
    .progress-fill {
      transition: none;
    }
  }

  &.is-disabled {
    .progress-track.is-interactive {
      cursor: default;
    }
  }
}
</style>

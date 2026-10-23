<script lang="ts" setup>
/**
 * 日期选择：封装系统 kingcmaioa-date-picker（内部用时间戳）。
 * 对外兼容字符串 YYYY-MM-DD / 时间戳，弹层挂 body 避免被弹窗裁切。
 */
import { computed, ref, watch } from 'vue';
import dayjs from 'dayjs';

defineOptions({ name: 'VxDatePicker', inheritAttrs: false });

const props = withDefaults(
  defineProps<{
    format?: string;
    placeholder?: string;
    disabled?: boolean;
  }>(),
  {
    format: 'YYYY-MM-DD',
    placeholder: '请选择日期',
    disabled: false,
  },
);

/** 对外：字符串或时间戳；对内：时间戳 */
const model = defineModel<string | number | undefined | null>({ default: undefined });

const innerTs = ref<number | null>(null);

function toTimestamp(val: any): number | null {
  if (val == null || val === '') return null;
  if (typeof val === 'number' && Number.isFinite(val)) {
    return val < 1e12 ? val * 1000 : val;
  }
  const s = String(val).trim();
  if (/^\d+$/.test(s) && s.length >= 10) {
    const n = Number(s);
    return n < 1e12 ? n * 1000 : n;
  }
  const d = dayjs(s);
  return d.isValid() ? d.valueOf() : null;
}

function toModelValue(ts: number | null) {
  if (ts == null) return undefined;
  // 仅日期格式对外回写字符串，便于后端 Date 反序列化
  if ((props.format || 'YYYY-MM-DD') === 'YYYY-MM-DD') {
    return dayjs(ts).format('YYYY-MM-DD');
  }
  return dayjs(ts).format(props.format);
}

watch(
  () => model.value,
  (val) => {
    const ts = toTimestamp(val);
    if (ts !== innerTs.value) innerTs.value = ts;
  },
  { immediate: true },
);

function onChange(ts: number | null) {
  innerTs.value = ts;
  model.value = toModelValue(ts);
}

const bindFormat = computed(() => props.format || 'YYYY-MM-DD');
</script>

<template>
  <kingcmaioa-date-picker
    :value="innerTs ?? undefined"
    :format="bindFormat"
    :placeholder="placeholder"
    :disabled="disabled"
    allow-clear
    style="width: 100%"
    v-bind="$attrs"
    @update:value="onChange"
    @change="onChange"
  />
</template>

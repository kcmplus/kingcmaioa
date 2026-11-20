<script lang="ts" setup>
import { computed } from 'vue';

/**
 * 列表/详情中展示下拉(等)选项彩色标签。
 * 兼容：后端已换成 fullName 的展示值，或原始 id。
 */
const props = defineProps({
  /** 单元格展示值（可能是 id、fullName，或用 /、, 拼接的多选） */
  value: { type: [String, Number, Array] as any, default: '' },
  /** 原始存储值（行内编辑未换算时的 id），可选 */
  rawValue: { type: [String, Number, Array] as any, default: undefined },
  options: { type: Array as any, default: () => [] },
  fieldNames: {
    type: Object as any,
    default: () => ({ label: 'fullName', value: 'id' }),
  },
  /** 无自定义颜色时也用标签背景展示 */
  preferTag: { type: Boolean, default: false },
});

const labelKey = computed(() => props.fieldNames?.label || 'fullName');
const valueKey = computed(() => props.fieldNames?.value || 'id');

function splitCellValue(val: any): string[] {
  if (val == null || val === '') return [];
  if (Array.isArray(val)) {
    return val
      .flatMap((v) => (Array.isArray(v) ? v : [v]))
      .map((v) => String(v).trim())
      .filter(Boolean);
  }
  const s = String(val).trim();
  if (!s) return [];
  // 多选常见分隔：/ , ，
  if (/[/;,，]/.test(s)) {
    return s.split(/[/;,，]/).map((t) => t.trim()).filter(Boolean);
  }
  return [s];
}

function findOption(token: string) {
  const list = props.options || [];
  return (
    list.find((o: any) => String(o?.[valueKey.value]) === token || String(o?.id) === token) ||
    list.find((o: any) => String(o?.[labelKey.value]) === token || String(o?.fullName) === token)
  );
}

const tags = computed(() => {
  const tokens = [
    ...splitCellValue(props.rawValue),
    ...splitCellValue(props.value),
  ];
  // 去重，优先用 rawValue 的顺序，再补 value
  const seen = new Set<string>();
  const ordered: string[] = [];
  for (const t of tokens) {
    if (seen.has(t)) continue;
    seen.add(t);
    ordered.push(t);
  }
  // 若同时有 id 和 name 指同一选项，合并为一条
  const result: { key: string; label: string; bgColor?: string; color?: string }[] = [];
  const usedOptions = new Set<any>();
  for (const token of ordered) {
    const opt = findOption(token);
    if (opt) {
      if (usedOptions.has(opt)) continue;
      usedOptions.add(opt);
      result.push({
        key: String(opt[valueKey.value] ?? opt.id ?? token),
        label: String(opt[labelKey.value] ?? opt.fullName ?? token),
        bgColor: opt.bgColor,
        color: opt.color,
      });
    } else {
      // 纯文本（找不到选项时）
      result.push({ key: token, label: token });
    }
  }
  // 若 raw+value 都匹配到同一选项导致空，回退展示 value
  if (!result.length && props.value != null && props.value !== '') {
    return splitCellValue(props.value).map((t) => ({ key: t, label: t }));
  }
  return result;
});

const hasColors = computed(() => tags.value.some((t) => t.bgColor || t.color));
const useTagStyle = computed(() => props.preferTag || hasColors.value);
</script>

<template>
  <span v-if="!tags.length"></span>
  <span v-else-if="!useTagStyle" class="select-option-tags-text">{{ tags.map((t) => t.label).join('/') }}</span>
  <span v-else class="select-option-tags">
    <span
      v-for="tag in tags"
      :key="tag.key"
      class="select-option-tag"
      :class="{ 'is-plain': !(tag.bgColor || tag.color) && !preferTag, 'is-soft': preferTag && !(tag.bgColor || tag.color) }"
      :style="
        tag.bgColor || tag.color
          ? { background: tag.bgColor || '#f5f5f5', color: tag.color || 'rgba(0,0,0,0.88)' }
          : undefined
      ">
      {{ tag.label }}
    </span>
  </span>
</template>

<style lang="scss" scoped>
.select-option-tags {
  display: inline-flex;
  flex-wrap: wrap;
  gap: 4px;
  align-items: center;
  max-width: 100%;
}

.select-option-tag {
  display: inline-block;
  max-width: 100%;
  padding: 0 10px;
  overflow: hidden;
  font-size: 12px;
  line-height: 22px;
  vertical-align: middle;
  text-overflow: ellipsis;
  white-space: nowrap;
  border-radius: 11px;

  &.is-plain {
    padding: 0;
    color: inherit;
    background: transparent;
    border-radius: 0;
  }

  &.is-soft {
    color: rgb(0 0 0 / 88%);
    background: #e6f4ff;
  }
}

.select-option-tags-text {
  word-break: break-all;
}
</style>

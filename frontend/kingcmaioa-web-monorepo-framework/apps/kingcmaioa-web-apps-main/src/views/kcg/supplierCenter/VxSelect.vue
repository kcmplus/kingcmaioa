<script lang="ts" setup>
/**
 * 商品中心下拉：色点 / 浅色胶囊背景，选中态同色高亮
 */
defineOptions({ name: 'VxSelect', inheritAttrs: false });

export type VxSelectOption = {
  label: string;
  value: string;
  color?: string;
  tone?: string;
  soft?: string;
  bgColor?: string;
  textColor?: string;
};

const props = withDefaults(
  defineProps<{
    options: VxSelectOption[];
    /** 销售状态等：用彩色徽章（更大块） */
    badge?: boolean;
    mode?: 'multiple' | 'tags';
  }>(),
  {
    badge: false,
  },
);

const model = defineModel<any>({ default: undefined });

function findOpt(val: any): VxSelectOption | undefined {
  return props.options.find((o) => o.value === val);
}

/** #RRGGBB → rgba 浅底 */
function hexToSoft(hex: string, alpha = 0.14): string {
  const h = hex.replace('#', '').trim();
  if (!/^[0-9a-fA-F]{3}$|^[0-9a-fA-F]{6}$/.test(h)) return `rgba(115, 103, 240, ${alpha})`;
  const full = h.length === 3 ? h.split('').map((c) => c + c).join('') : h;
  const n = Number.parseInt(full, 16);
  const r = (n >> 16) & 255;
  const g = (n >> 8) & 255;
  const b = n & 255;
  return `rgba(${r}, ${g}, ${b}, ${alpha})`;
}

function toneOf(opt?: VxSelectOption) {
  if (!opt) return '#7367f0';
  const t = opt.textColor || opt.tone || opt.color || '#7367f0';
  return String(t).startsWith('#') || String(t).startsWith('rgb') ? t : '#7367f0';
}

function softOf(opt?: VxSelectOption) {
  if (!opt) return 'rgba(115, 103, 240, 0.12)';
  if (opt.bgColor) return opt.bgColor;
  if (opt.soft) return opt.soft;
  const c = opt.textColor || opt.tone || opt.color;
  if (c && String(c).startsWith('#')) return hexToSoft(String(c), 0.14);
  return 'rgba(115, 103, 240, 0.12)';
}

function tagStyle(val: any) {
  const opt = findOpt(val);
  return {
    color: toneOf(opt),
    background: softOf(opt),
    border: 'none',
  };
}

function getPopupContainer(trigger?: HTMLElement) {
  if (typeof document !== 'undefined' && document.body) return document.body;
  return trigger?.parentElement || (trigger as HTMLElement);
}

function filterOption(input: string, option: any) {
  const raw = String(input || '').trim().toLowerCase();
  if (!raw) return true;
  const val = option?.value;
  const hit = props.options.find((o) => o.value === val);
  const label = String(hit?.label || option?.label || val || '').toLowerCase();
  const value = String(val || '').toLowerCase();
  return label.includes(raw) || value.includes(raw);
}
</script>

<template>
  <a-select
    v-model:value="model"
    class="vx-select"
    :class="{ 'vx-select--badge': badge }"
    popup-class-name="vx-select-dropdown"
    :mode="mode"
    show-search
    :filter-option="filterOption"
    option-filter-prop="label"
    v-bind="$attrs"
    :get-popup-container="getPopupContainer"
  >
    <a-select-option
      v-for="opt in options"
      :key="opt.value"
      :value="opt.value"
      :label="opt.label"
    >
      <span v-if="badge" class="vx-opt">
        <span
          class="vx-opt-badge"
          :style="{ color: toneOf(opt), background: softOf(opt) }"
        >{{ opt.label }}</span>
      </span>
      <span v-else class="vx-opt">
        <span
          class="vx-opt-chip"
          :style="{ color: toneOf(opt), background: softOf(opt) }"
        >
          <span class="vx-opt-dot" :style="{ background: toneOf(opt) }" />
          <span class="vx-opt-label">{{ opt.label }}</span>
        </span>
      </span>
    </a-select-option>

    <template v-if="mode === 'multiple' || mode === 'tags'" #tagRender="{ value, closable, onClose }">
      <a-tag
        class="vx-select-tag"
        :closable="closable"
        :style="tagStyle(value)"
        @close="onClose"
      >
        <span class="vx-opt-dot" :style="{ background: toneOf(findOpt(value)) }" />
        {{ findOpt(value)?.label || value }}
      </a-tag>
    </template>
  </a-select>
</template>

<style scoped lang="scss">
.vx-select-tag {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  margin-inline-end: 4px;
  font-weight: 600;
  border-radius: 6px;
}

.vx-opt-dot {
  display: inline-block;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  flex-shrink: 0;
}
</style>

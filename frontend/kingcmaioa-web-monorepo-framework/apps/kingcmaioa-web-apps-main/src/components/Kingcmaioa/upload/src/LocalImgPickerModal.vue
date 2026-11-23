<script lang="ts" setup>
import { computed, nextTick, onBeforeUnmount, reactive, ref, toRefs } from 'vue';

import { ModalClose } from '@kingcmaioa/ui/modal';

import {
  CheckOutlined,
  CloudUploadOutlined,
  FolderOpenOutlined,
  PictureOutlined,
  ThunderboltOutlined,
} from '@ant-design/icons-vue';
import { Modal as AModal, Checkbox as ACheckbox, message } from 'ant-design-vue';

import { $t } from '#/locales';
import { useKcgUi } from '#/locales/kcg-ui';

import { units } from './props';

interface PickerItem {
  id: string;
  file: File;
  name: string;
  previewUrl: string;
  checked: boolean;
  relativePath: string;
}

defineOptions({ inheritAttrs: false, name: 'LocalImgPickerModal' });

const props = defineProps({
  modalTitle: { default: '', type: String },
  /** 还可再选几张；0 表示不限 */
  remainCount: { default: 0, type: Number },
  fileSize: { default: 10, type: Number },
  sizeUnit: { default: 'MB', type: String },
  accept: { default: 'image/*', type: String },
});

const emit = defineEmits<{ confirm: [files: File[]] }>();
const ui = useKcgUi();

defineExpose({ openModal });

const IMAGE_EXT = /\.(jpe?g|png|gif|webp|bmp|svg)$/i;
/**
 * 文件夹只用 File System Access API（showDirectoryPicker）。
 * 不用 webkitdirectory，避免浏览器弹出「是否将 N 个文件上传到此站点」。
 */
const supportFolder = typeof window !== 'undefined' && 'showDirectoryPicker' in window;

const state = reactive({
  visible: false,
  items: [] as PickerItem[],
  parsing: false,
});
const { visible, items, parsing } = toRefs(state);
const fileInputRef = ref<HTMLInputElement>();

const checkedCount = computed(() => state.items.filter((i) => i.checked).length);
const remainTip = computed(() => {
  if (!props.remainCount) return ui('数量不限');
  return ui('还可选 {0} 张', [props.remainCount]);
});
const progressPct = computed(() => {
  if (!state.items.length) return 0;
  return Math.round((checkedCount.value / state.items.length) * 100);
});

function openModal() {
  clearItems();
  state.visible = true;
  nextTick(() => {
    if (fileInputRef.value) fileInputRef.value.value = '';
  });
}

function handleCancel() {
  state.visible = false;
  clearItems();
}

function clearItems() {
  for (const item of state.items) {
    URL.revokeObjectURL(item.previewUrl);
  }
  state.items = [];
  state.parsing = false;
}

function isImageFile(file: File) {
  if (file.type && /^image\//.test(file.type)) return true;
  return IMAGE_EXT.test(file.name);
}

function checkSize(file: File) {
  if (!props.fileSize) return true;
  const unitNum = units[props.sizeUnit] || units.MB;
  return file.size / unitNum < props.fileSize;
}

function makeId() {
  return `${Date.now()}_${Math.random().toString(36).slice(2, 10)}`;
}

function appendFiles(fileList: FileList | File[], fromFolder = false) {
  const files = Array.from(fileList || []);
  let skippedNonImage = 0;
  let skippedSize = 0;
  let skippedLimit = 0;
  const next: PickerItem[] = [];

  for (const file of files) {
    if (!isImageFile(file)) {
      if (fromFolder) skippedNonImage += 1;
      else {
        message.error($t('component.upload.uploadImg'));
      }
      continue;
    }
    if (!checkSize(file)) {
      skippedSize += 1;
      continue;
    }
    const relativePath = (file as File & { webkitRelativePath?: string }).webkitRelativePath || file.name;
    const exists = state.items.some(
      (i) => i.name === file.name && i.file.size === file.size && i.relativePath === relativePath,
    );
    if (exists) continue;
    next.push({
      id: makeId(),
      file,
      name: file.name,
      previewUrl: URL.createObjectURL(file),
      checked: true,
      relativePath,
    });
  }

  if (!next.length && !skippedNonImage && !skippedSize) {
    if (fromFolder) message.warning(ui('该文件夹中未找到支持的图片'));
    return;
  }

  let merged = [...state.items, ...next];
  if (props.remainCount > 0 && merged.length > props.remainCount) {
    skippedLimit = merged.length - props.remainCount;
    const keep = merged.slice(0, props.remainCount);
    for (const drop of merged.slice(props.remainCount)) {
      URL.revokeObjectURL(drop.previewUrl);
    }
    merged = keep;
  }
  state.items = merged;

  if (skippedSize) {
    message.warning(ui('有 {0} 张图片超过 {1}{2}，已跳过', [skippedSize, props.fileSize, props.sizeUnit]));
  }
  if (fromFolder && skippedNonImage) {
    message.info(ui('已智能跳过 {0} 个非图片文件', [skippedNonImage]));
  }
  if (skippedLimit) {
    message.warning(ui('超出可上传数量，已截取前 {0} 张', [props.remainCount]));
  }
}

function onPickImages(e: Event) {
  const input = e.target as HTMLInputElement;
  if (input.files?.length) appendFiles(input.files, false);
  input.value = '';
}

function triggerPickImages() {
  fileInputRef.value?.click();
}

async function collectImagesFromDir(handle: any, prefix = ''): Promise<File[]> {
  const out: File[] = [];
  for await (const [name, entry] of handle.entries()) {
    const path = prefix ? `${prefix}/${name}` : name;
    if (entry.kind === 'directory') {
      out.push(...(await collectImagesFromDir(entry, path)));
    } else if (entry.kind === 'file') {
      const file = await entry.getFile();
      if (isImageFile(file)) {
        Object.defineProperty(file, 'webkitRelativePath', { value: path, configurable: true });
        out.push(file);
      }
    }
  }
  return out;
}

/** 选文件夹：不走 webkitdirectory，避免浏览器「上传到此站点」确认框；选完后仍在弹窗内勾选再点确定上传 */
async function triggerPickFolder() {
  if (!supportFolder) {
    message.warning(ui('当前浏览器不支持文件夹选择，请改用「选择图片」多选'));
    return;
  }
  try {
    state.parsing = true;
    const dirHandle = await (window as any).showDirectoryPicker({ mode: 'read' });
    const files = await collectImagesFromDir(dirHandle, dirHandle.name || '');
    appendFiles(files, true);
  } catch (e: any) {
    if (e?.name !== 'AbortError') {
      message.error(e?.message || ui('选择文件夹失败'));
    }
  } finally {
    state.parsing = false;
  }
}

function toggleItem(item: PickerItem) {
  if (props.remainCount === 1) {
    for (const i of state.items) i.checked = i.id === item.id;
    return;
  }
  if (!item.checked && props.remainCount > 0) {
    const current = state.items.filter((i) => i.checked).length;
    if (current >= props.remainCount) {
      message.warning(ui('最多选择 {0} 张', [props.remainCount]));
      return;
    }
  }
  item.checked = !item.checked;
}

function selectAll(checked: boolean) {
  if (!checked) {
    for (const i of state.items) i.checked = false;
    return;
  }
  if (!props.remainCount) {
    for (const i of state.items) i.checked = true;
    return;
  }
  let n = 0;
  for (const i of state.items) {
    i.checked = n < props.remainCount;
    if (i.checked) n += 1;
  }
}

function handleSubmit() {
  const selected = state.items.filter((i) => i.checked).map((i) => i.file);
  if (!selected.length) {
    message.warning(ui('请至少选择一张图片'));
    return;
  }
  if (props.remainCount > 0 && selected.length > props.remainCount) {
    message.error(ui('最多选择 {0} 张', [props.remainCount]));
    return;
  }
  emit('confirm', selected);
  handleCancel();
}

onBeforeUnmount(() => {
  clearItems();
});
</script>

<template>
  <AModal
    v-model:open="visible"
    :keyboard="false"
    :mask-closable="false"
    :width="900"
    centered
    :footer="null"
    class="local-img-picker-modal"
    wrap-class-name="local-img-picker-wrap"
    destroy-on-close>
    <template #closeIcon>
      <ModalClose :can-fullscreen="false" @cancel="handleCancel" />
    </template>
    <template #title>
      <div class="lip-title">
        <span class="lip-title__badge"><ThunderboltOutlined /></span>
        <div class="lip-title__text">
          <div class="lip-title__main">{{ modalTitle || ui('智能选图') }}</div>
          <div class="lip-title__sub">{{ ui('智能识别 · 批量优选 · 一键上传') }}</div>
        </div>
      </div>
    </template>

    <div class="local-img-picker" :class="{ 'is-parsing': parsing }">
      <div class="lip-hero">
        <button type="button" class="lip-action lip-action--img" @click="triggerPickImages">
          <span class="lip-action__icon"><PictureOutlined /></span>
          <span class="lip-action__body">
            <strong>{{ ui('选择图片') }}</strong>
            <em>{{ ui('支持多选本地图片') }}</em>
          </span>
        </button>
        <button
          v-if="supportFolder"
          type="button"
          class="lip-action lip-action--folder"
          :disabled="parsing"
          @click="triggerPickFolder">
          <span class="lip-action__icon"><FolderOpenOutlined /></span>
          <span class="lip-action__body">
            <strong>{{ parsing ? ui('正在解析…') : ui('选择文件夹') }}</strong>
            <em>{{ ui('自动筛出可用图片') }}</em>
          </span>
        </button>
        <div class="lip-meta">
          <div class="lip-meta__pill">{{ remainTip }}</div>
          <div class="lip-meta__stat">
            {{ ui('已选') }} <b>{{ checkedCount }}</b> / {{ items.length }}
          </div>
          <ACheckbox
            v-if="items.length && remainCount !== 1"
            class="lip-meta__all"
            :checked="checkedCount > 0 && checkedCount === items.length"
            :indeterminate="checkedCount > 0 && checkedCount < items.length"
            @change="(e: any) => selectAll(!!e?.target?.checked)">
            {{ ui('全选') }}
          </ACheckbox>
        </div>
      </div>

      <div v-if="items.length" class="lip-progress">
        <div class="lip-progress__bar" :style="{ width: `${progressPct}%` }"></div>
      </div>

      <input
        ref="fileInputRef"
        type="file"
        class="hidden-input"
        :accept="accept"
        :multiple="remainCount !== 1"
        @change="onPickImages" />

      <div v-if="items.length" class="lip-grid">
        <div
          v-for="(item, idx) in items"
          :key="item.id"
          class="lip-card"
          :class="{ active: item.checked }"
          :style="{ animationDelay: `${Math.min(idx, 24) * 18}ms` }"
          :title="item.relativePath || item.name"
          @click="toggleItem(item)">
          <img :src="item.previewUrl" :alt="item.name" />
          <div class="lip-card__shine"></div>
          <div class="lip-card__check" v-if="item.checked">
            <CheckOutlined />
          </div>
          <div class="lip-card__name">{{ item.name }}</div>
        </div>
      </div>
      <div v-else class="lip-empty">
        <div class="lip-empty__orb"></div>
        <div class="lip-empty__orb lip-empty__orb--2"></div>
        <CloudUploadOutlined class="lip-empty__icon" />
        <p class="lip-empty__title">{{ ui('开始智能选图') }}</p>
        <p class="lip-empty__desc">{{ ui('点击上方入口添加图片，或导入文件夹由系统自动解析') }}</p>
      </div>

      <div class="lip-footer">
        <button type="button" class="lip-btn lip-btn--ghost" @click="handleCancel">
          {{ $t('common.cancelText') }}
        </button>
        <button
          type="button"
          class="lip-btn lip-btn--primary"
          :disabled="!checkedCount"
          @click="handleSubmit">
          <CloudUploadOutlined />
          <span>{{ ui('确定上传') }}</span>
          <i v-if="checkedCount">{{ checkedCount }}</i>
        </button>
      </div>
    </div>
  </AModal>
</template>

<style lang="scss" scoped>
.local-img-picker {
  --lip-accent: var(--primary-color, #1677ff);
  --lip-accent-2: color-mix(in srgb, var(--lip-accent) 70%, #00d4ff);
  --lip-surface: color-mix(in srgb, var(--lip-accent) 6%, #fff);
  position: relative;
  min-height: 420px;
  margin: -8px -4px 0;
  color: rgba(15, 23, 42, 0.92);

  &.is-parsing {
    pointer-events: none;
    opacity: 0.85;
  }

  .hidden-input {
    position: absolute;
    width: 0;
    height: 0;
    overflow: hidden;
    opacity: 0;
    pointer-events: none;
  }
}

.lip-title {
  display: flex;
  gap: 12px;
  align-items: center;

  &__badge {
    display: inline-flex;
    align-items: center;
    justify-content: center;
    width: 34px;
    height: 34px;
    color: #fff;
    background: linear-gradient(135deg, var(--primary-color, #1677ff), #22d3ee);
    border-radius: 10px;
    box-shadow: 0 8px 18px color-mix(in srgb, var(--primary-color, #1677ff) 35%, transparent);
  }

  &__main {
    font-size: 16px;
    font-weight: 650;
    line-height: 1.2;
    letter-spacing: 0.02em;
  }

  &__sub {
    margin-top: 2px;
    font-size: 12px;
    color: rgba(100, 116, 139, 0.95);
  }
}

.lip-hero {
  display: grid;
  grid-template-columns: 1fr 1fr auto;
  gap: 12px;
  align-items: stretch;
  margin-bottom: 14px;
}

.lip-action {
  display: flex;
  gap: 12px;
  align-items: center;
  min-height: 72px;
  padding: 12px 14px;
  text-align: left;
  cursor: pointer;
  background: linear-gradient(145deg, #fff, var(--lip-surface));
  border: 1px solid color-mix(in srgb, var(--lip-accent) 18%, #e2e8f0);
  border-radius: 14px;
  box-shadow: 0 10px 24px rgb(15 23 42 / 4%);
  transition: transform 0.2s ease, box-shadow 0.2s ease, border-color 0.2s ease;

  &:hover:not(:disabled) {
    border-color: color-mix(in srgb, var(--lip-accent) 45%, #cbd5e1);
    box-shadow: 0 14px 28px color-mix(in srgb, var(--lip-accent) 16%, transparent);
    transform: translateY(-1px);
  }

  &:disabled {
    cursor: wait;
    opacity: 0.7;
  }

  &__icon {
    display: inline-flex;
    flex-shrink: 0;
    align-items: center;
    justify-content: center;
    width: 42px;
    height: 42px;
    font-size: 18px;
    color: #fff;
    border-radius: 12px;
  }

  &--img .lip-action__icon {
    background: linear-gradient(135deg, var(--lip-accent), #38bdf8);
  }

  &--folder .lip-action__icon {
    background: linear-gradient(135deg, #0ea5e9, #14b8a6);
  }

  &__body {
    display: flex;
    flex-direction: column;
    gap: 2px;
    min-width: 0;

    strong {
      font-size: 14px;
      font-weight: 650;
      line-height: 1.3;
    }

    em {
      font-size: 12px;
      font-style: normal;
      color: #64748b;
    }
  }
}

.lip-meta {
  display: flex;
  flex-direction: column;
  gap: 8px;
  justify-content: center;
  min-width: 128px;
  padding: 10px 12px;
  background: rgb(248 250 252 / 90%);
  border: 1px solid #e2e8f0;
  border-radius: 14px;

  &__pill {
    display: inline-flex;
    align-self: flex-start;
    padding: 2px 8px;
    font-size: 11px;
    color: var(--lip-accent);
    background: color-mix(in srgb, var(--lip-accent) 12%, #fff);
    border-radius: 999px;
  }

  &__stat {
    font-size: 13px;
    color: #475569;

    b {
      font-size: 16px;
      color: var(--lip-accent);
    }
  }
}

.lip-progress {
  height: 3px;
  margin-bottom: 14px;
  overflow: hidden;
  background: #e2e8f0;
  border-radius: 999px;

  &__bar {
    height: 100%;
    background: linear-gradient(90deg, var(--lip-accent), #22d3ee, var(--lip-accent));
    background-size: 200% 100%;
    border-radius: inherit;
    transition: width 0.25s ease;
    animation: lip-shine 2.4s linear infinite;
  }
}

.lip-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(108px, 1fr));
  gap: 12px;
  max-height: 46vh;
  padding: 2px 2px 8px;
  overflow: auto;
}

.lip-card {
  position: relative;
  aspect-ratio: 1;
  overflow: hidden;
  cursor: pointer;
  background: #f1f5f9;
  border: 1px solid transparent;
  border-radius: 14px;
  box-shadow: 0 8px 18px rgb(15 23 42 / 6%);
  opacity: 0;
  transform: translateY(8px) scale(0.98);
  animation: lip-in 0.35s ease forwards;
  transition: transform 0.2s ease, box-shadow 0.2s ease, border-color 0.2s ease;

  &:hover {
    box-shadow: 0 14px 28px color-mix(in srgb, var(--lip-accent) 18%, transparent);
    transform: translateY(-2px) scale(1);

    .lip-card__shine {
      opacity: 1;
      transform: translateX(120%);
    }
  }

  &.active {
    border-color: color-mix(in srgb, var(--lip-accent) 70%, #fff);
    box-shadow:
      0 0 0 1px color-mix(in srgb, var(--lip-accent) 35%, transparent),
      0 14px 28px color-mix(in srgb, var(--lip-accent) 22%, transparent);
  }

  img {
    display: block;
    width: 100%;
    height: 100%;
    object-fit: cover;
  }

  &__shine {
    position: absolute;
    inset: 0;
    pointer-events: none;
    background: linear-gradient(105deg, transparent 40%, rgb(255 255 255 / 35%) 50%, transparent 60%);
    opacity: 0;
    transform: translateX(-120%);
    transition: transform 0.55s ease, opacity 0.2s ease;
  }

  &__check {
    position: absolute;
    top: 8px;
    right: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    width: 22px;
    height: 22px;
    font-size: 12px;
    color: #fff;
    background: linear-gradient(135deg, var(--lip-accent), #22d3ee);
    border-radius: 999px;
    box-shadow: 0 6px 14px color-mix(in srgb, var(--lip-accent) 40%, transparent);
  }

  &__name {
    position: absolute;
    right: 0;
    bottom: 0;
    left: 0;
    padding: 18px 8px 6px;
    overflow: hidden;
    font-size: 11px;
    color: #fff;
    text-overflow: ellipsis;
    white-space: nowrap;
    background: linear-gradient(transparent, rgb(15 23 42 / 72%));
  }
}

.lip-empty {
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 280px;
  overflow: hidden;
  background:
    radial-gradient(circle at 20% 20%, color-mix(in srgb, var(--lip-accent) 12%, transparent), transparent 40%),
    radial-gradient(circle at 80% 70%, color-mix(in srgb, #22d3ee 16%, transparent), transparent 42%),
    linear-gradient(180deg, #f8fafc, #eef6ff);
  border: 1px dashed color-mix(in srgb, var(--lip-accent) 28%, #cbd5e1);
  border-radius: 16px;

  &__orb {
    position: absolute;
    width: 120px;
    height: 120px;
    pointer-events: none;
    background: radial-gradient(circle, color-mix(in srgb, var(--lip-accent) 28%, transparent), transparent 70%);
    filter: blur(8px);
    border-radius: 50%;
    animation: lip-float 5s ease-in-out infinite;

    &--2 {
      top: auto;
      right: 12%;
      bottom: 10%;
      width: 90px;
      height: 90px;
      background: radial-gradient(circle, color-mix(in srgb, #22d3ee 30%, transparent), transparent 70%);
      animation-delay: -2s;
    }
  }

  &__icon {
    position: relative;
    z-index: 1;
    margin-bottom: 10px;
    font-size: 36px;
    color: var(--lip-accent);
  }

  &__title {
    position: relative;
    z-index: 1;
    margin: 0;
    font-size: 16px;
    font-weight: 650;
  }

  &__desc {
    position: relative;
    z-index: 1;
    max-width: 360px;
    margin: 8px 0 0;
    font-size: 13px;
    line-height: 1.5;
    color: #64748b;
    text-align: center;
  }
}

.lip-footer {
  display: flex;
  gap: 10px;
  align-items: center;
  justify-content: flex-end;
  margin-top: 16px;
  padding-top: 14px;
  border-top: 1px solid #e2e8f0;
}

.lip-btn {
  display: inline-flex;
  gap: 8px;
  align-items: center;
  justify-content: center;
  min-width: 96px;
  height: 40px;
  padding: 0 18px;
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
  border-radius: 999px;
  transition: transform 0.18s ease, box-shadow 0.18s ease, opacity 0.18s ease, background 0.18s ease;

  &:disabled {
    cursor: not-allowed;
    opacity: 0.45;
    box-shadow: none;
    transform: none;
  }

  &--ghost {
    color: #334155;
    background: #fff;
    border: 1px solid #cbd5e1;

    &:hover:not(:disabled) {
      border-color: #94a3b8;
      background: #f8fafc;
    }
  }

  &--primary {
    color: #fff;
    background: linear-gradient(135deg, var(--lip-accent), #0ea5e9 55%, #22d3ee);
    border: none;
    box-shadow: 0 10px 22px color-mix(in srgb, var(--lip-accent) 32%, transparent);

    &:hover:not(:disabled) {
      box-shadow: 0 14px 28px color-mix(in srgb, var(--lip-accent) 42%, transparent);
      transform: translateY(-1px);
    }

    i {
      display: inline-flex;
      align-items: center;
      justify-content: center;
      min-width: 20px;
      height: 20px;
      padding: 0 6px;
      font-size: 12px;
      font-style: normal;
      background: rgb(255 255 255 / 22%);
      border-radius: 999px;
    }
  }
}

@keyframes lip-in {
  to {
    opacity: 1;
    transform: translateY(0) scale(1);
  }
}

@keyframes lip-shine {
  0% {
    background-position: 0% 50%;
  }
  100% {
    background-position: 200% 50%;
  }
}

@keyframes lip-float {
  0%,
  100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-10px);
  }
}

@media (max-width: 720px) {
  .lip-hero {
    grid-template-columns: 1fr;
  }

  .lip-meta {
    flex-direction: row;
    flex-wrap: wrap;
    align-items: center;
    min-width: 0;
  }
}
</style>

<style lang="scss">
.local-img-picker-wrap {
  .ant-modal-content {
    overflow: hidden;
    background:
      linear-gradient(180deg, color-mix(in srgb, var(--primary-color, #1677ff) 5%, #fff) 0%, #fff 28%),
      #fff;
    border: 1px solid color-mix(in srgb, var(--primary-color, #1677ff) 14%, #e2e8f0);
    border-radius: 18px !important;
    box-shadow:
      0 24px 60px rgb(15 23 42 / 16%),
      0 0 0 1px rgb(255 255 255 / 40%) inset;
  }

  .ant-modal-header {
    margin-bottom: 8px;
    background: transparent;
    border-bottom: none;
  }

  .ant-modal-body {
    padding-top: 4px;
  }
}
</style>

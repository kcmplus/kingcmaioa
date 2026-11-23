<script lang="ts" setup>
import type { imgItem } from './props';

import { computed, ref, unref, watch } from 'vue';

import { useGlobSetting } from '@kingcmaioa/hooks';
import { createImgPreview } from '@kingcmaioa/ui';

import { useAccessStore, useUserStore } from '@vben/stores';

import { DeleteOutlined, EyeOutlined, LoadingOutlined, PlusOutlined } from '@ant-design/icons-vue';
import { Form, message } from 'ant-design-vue';

import { $t } from '#/locales';
import { useKcgUi } from '#/locales/kcg-ui';

import { compressImageFile } from '#/views/kcg/_shared/compressImage';

import LocalImgPickerModal from './LocalImgPickerModal.vue';
import { units, uploadImgProps } from './props';

defineOptions({ inheritAttrs: false, name: 'KingcmaioaUploadImg' });
const props = defineProps(uploadImgProps);
const ui = useKcgUi();
const emit = defineEmits(['update:value', 'change']);
const accessStore = useAccessStore();
const userStore = useUserStore();
const globSetting = useGlobSetting();
const imgList = ref<imgItem[]>([]);
const loading = ref<boolean>(false);
const dragOver = ref(false);
const apiUrl = ref(globSetting.apiURL);
const formItemContext = Form.useInjectFormItemContext();
const pickerRef = ref<InstanceType<typeof LocalImgPickerModal>>();

const getAction = computed(() => `${globSetting.uploadURL}/${props.type}`);
const getHeaders: any = computed(() => ({ Authorization: accessStore.accessToken }));
const getUploadData = computed(() => ({
  folder: props.folder,
  pathType: props.pathType,
  sortRule: (props.sortRule || []).join(','),
  timeFormat: props.timeFormat,
}));
const SIMPLE_MAX = 5;

const remainCount = computed(() => {
  if (!props.limit) return 0;
  return Math.max(0, props.limit - imgList.value.length);
});
const canAdd = computed(() => !props.disabled && !props.detailed && (!props.limit || remainCount.value > 0));

/** 列表 simple 模式：最多展示 5 张 */
const visibleImgs = computed(() => imgList.value.slice(0, SIMPLE_MAX));
const extraCount = computed(() => Math.max(0, imgList.value.length - SIMPLE_MAX));

watch(
  () => unref(props.value),
  (val) => {
    imgList.value = val && Array.isArray(val) ? val : [];
  },
  { deep: true, immediate: true },
);

function openPicker() {
  if (!canAdd.value) {
    if (props.limit && imgList.value.length >= props.limit) {
      message.error($t('component.upload.imageMaxNumber', [props.limit]));
    }
    return;
  }
  pickerRef.value?.openModal();
}

function onDragEnter() {
  if (!canAdd.value || loading.value) return;
  dragOver.value = true;
}
function onDragOver() {
  if (!canAdd.value || loading.value) return;
  dragOver.value = true;
}
function onDragLeave() {
  dragOver.value = false;
}
function onDrop(e: DragEvent) {
  dragOver.value = false;
  if (!canAdd.value || loading.value) return;
  const files = Array.from(e.dataTransfer?.files || []).filter((f) => f.type.startsWith('image/'));
  if (!files.length) {
    message.warning(ui('请拖入图片文件'));
    return;
  }
  handlePickerConfirm(files);
}

async function uploadOne(file: File) {
  const compressed = await compressImageFile(file);
  const formData = new FormData();
  formData.append('file', compressed);
  const data = unref(getUploadData);
  Object.keys(data).forEach((key) => {
    const val = (data as any)[key];
    if (val !== undefined && val !== null) formData.append(key, String(val));
  });
  const res = await fetch(unref(getAction), {
    method: 'POST',
    headers: unref(getHeaders),
    body: formData,
  });
  const json = await res.json();
  if (json?.code !== 200) {
    throw new Error(json?.msg || $t('component.upload.uploadError'));
  }
  return {
    fileId: json.data.name,
    name: file.name,
    thumbUrl: json.data.thumbUrl,
    url: json.data.url,
  } as imgItem;
}

async function handlePickerConfirm(files: File[]) {
  if (!files?.length) return;
  const isTopLimit = props.limit ? imgList.value.length >= props.limit : false;
  if (isTopLimit) {
    message.error($t('component.upload.imageMaxNumber', [props.limit]));
    return;
  }

  const room = props.limit ? Math.max(0, props.limit - imgList.value.length) : files.length;
  const queue = props.limit ? files.slice(0, room) : files;
  if (!queue.length) {
    message.error($t('component.upload.imageMaxNumber', [props.limit]));
    return;
  }

  loading.value = true;
  let ok = 0;
  let fail = 0;
  try {
    for (const file of queue) {
      if (props.limit && imgList.value.length >= props.limit) break;
      if (props.fileSize) {
        const unitNum = units[props.sizeUnit];
        if (file.size / unitNum >= props.fileSize) {
          fail += 1;
          continue;
        }
      }
      try {
        const item = await uploadOne(file);
        imgList.value.push(item);
        ok += 1;
        emit('update:value', unref(imgList));
        emit('change', unref(imgList));
        formItemContext.onFieldChange();
      } catch (e: any) {
        fail += 1;
        message.error(e?.message || $t('component.upload.uploadError'));
      }
    }
    if (ok && !fail) message.success(ui('成功上传 {0} 张图片', [ok]));
    else if (ok && fail) message.warning(ui('成功 {0} 张，失败 {1} 张', [ok, fail]));
    else if (!ok && fail) message.error($t('component.upload.uploadError'));
  } finally {
    loading.value = false;
  }
}

function getImgUrl(url, preferRedirect = false) {
  const userInfo: any = userStore.getUserInfo || {};
  const securityKey = userInfo?.securityKey || '';
  if (!securityKey) return apiUrl.value + url;
  // 列表/缩略展示默认不 302 到 Download，减轻卡顿；预览原图仍可走 redirect
  const realUrl = `${apiUrl.value + url + (url.includes('?') ? '&' : '?')}s=${securityKey}${preferRedirect ? '' : '&t=t'}`;
  return realUrl;
}
function handlePreview(index: number) {
  const imageList = imgList.value.map((o) => getImgUrl(o.url));
  createImgPreview({ imageList, index });
}
function handleRemove(index: number) {
  imgList.value.splice(index, 1);
  emit('update:value', unref(imgList));
  emit('change', unref(imgList));
  formItemContext.onFieldChange();
}
</script>

<template>
  <div :class="$attrs.class" class="upload-img-container">
    <template v-if="!detailed">
      <div v-if="showType === 'button'" class="img-uploader-button">
        <a-button pre-icon="icon-ym icon-ym-btn-upload" :disabled="!canAdd || loading" :loading="loading" @click="openPicker">
          {{ buttonText ? ui(buttonText) : ui('上传图片') }}
        </a-button>
      </div>
      <div class="upload-img__tip mb-[10px]" v-if="tipText && showType === 'button'">{{ ui(tipText) }}</div>

      <div
        v-if="showType === 'dragger'"
        class="img-uploader-dragger ant-upload ant-upload-drag"
        :class="{ 'is-disabled': !canAdd || loading, 'is-dragover': dragOver }"
        @click="openPicker"
        @dragenter.prevent="onDragEnter"
        @dragover.prevent="onDragOver"
        @dragleave.prevent="onDragLeave"
        @drop.prevent="onDrop">
        <p class="ant-upload-drag-icon">
          <LoadingOutlined v-if="loading" />
          <span v-else class="icon-ym icon-ym-btn-upload"></span>
        </p>
        <p class="ant-upload-text">{{ $t('component.upload.imgDragger') }}</p>
        <div class="upload-img__tip" v-if="tipText">{{ ui(tipText) }}</div>
      </div>
    </template>

    <transition-group v-if="!simple" class="ant-upload-list ant-upload-list-picture-card" name="list" tag="div">
      <div v-for="(file, index) in imgList" :key="file.fileId" class="ant-upload-list-picture-card-container">
        <div class="ant-upload-list-item ant-upload-list-item-done ant-upload-list-item-list-type-picture-card">
          <div class="ant-upload-list-item-info">
            <a class="ant-upload-list-item-thumbnail">
              <img :src="getImgUrl(file.thumbUrl || file.url)" class="ant-upload-list-item-image" />
            </a>
          </div>
          <span class="ant-upload-list-item-actions">
            <EyeOutlined @click="handlePreview(index)" />
            <DeleteOutlined v-if="!disabled && !detailed" @click="handleRemove(index)" />
          </span>
        </div>
      </div>
    </transition-group>

    <div v-if="simple && imgList.length" class="upload-img-simple">
      <button
        v-for="(file, index) in visibleImgs"
        :key="file.fileId || index"
        type="button"
        class="upload-img-simple__thumb"
        :title="file.name || ''"
        @click.stop="handlePreview(index)">
        <img :src="getImgUrl(file.thumbUrl || file.url)" alt="" />
      </button>
      <button
        v-if="extraCount > 0"
        type="button"
        class="upload-img-simple__more"
        :title="ui('还有 {0} 张', [extraCount])"
        @click.stop="handlePreview(SIMPLE_MAX)">
        +{{ extraCount }}
      </button>
    </div>

    <template v-if="!detailed && showType !== 'button' && showType !== 'dragger'">
      <div
        v-if="canAdd || loading"
        class="img-uploader-card ant-upload ant-upload-select ant-upload-select-picture-card"
        :class="{ 'is-disabled': !canAdd || loading }"
        @click="openPicker">
        <div>
          <LoadingOutlined v-if="loading" />
          <PlusOutlined v-else />
          <div class="ant-upload-text" v-if="buttonText">{{ ui(buttonText) }}</div>
        </div>
      </div>
      <div class="upload-img__tip" v-if="tipText">{{ ui(tipText) }}</div>
    </template>

    <LocalImgPickerModal
      ref="pickerRef"
      :remain-count="remainCount"
      :file-size="fileSize"
      :size-unit="sizeUnit"
      :accept="accept"
      @confirm="handlePickerConfirm" />
  </div>
</template>
<style lang="scss" scoped>
.upload-img-container {
  .ant-upload-list {
    display: inline;

    .ant-upload-list-picture-card-container {
      display: inline-block;
      width: 100px;
      height: 100px;
      margin: 0 8px 8px 0;
      vertical-align: top;

      .ant-upload-list-item {
        position: relative;
        height: 100%;
        padding: 0;
        overflow: hidden;
        border-radius: var(--radius);

        &:hover {
          .ant-upload-list-item-info::before {
            opacity: 1;
          }
        }

        .ant-upload-list-item-info {
          position: relative;
          height: 100%;
          overflow: hidden;

          &::before {
            position: absolute;
            z-index: 1;
            width: 100%;
            height: 100%;
            content: ' ';
            background-color: rgb(0 0 0 / 45%);
            opacity: 0;
            transition: all 0.3s;
          }

          .ant-upload-list-item-thumbnail {
            height: 100%;

            .ant-upload-list-item-image {
              width: 100%;
              height: 100%;
              object-fit: unset;
            }
          }
        }

        .ant-upload-list-item-actions {
          position: absolute;
          top: 50%;
          left: 50%;
          z-index: 10;
          white-space: nowrap;
          opacity: 0;
          transform: translate(-50%, -50%);
          transition: all 0.3s;

          &:hover {
            opacity: 1;
          }

          .anticon-eye,
          .anticon-delete {
            margin: 0 10px;
            font-size: 20px;
            color: rgb(255 255 255 / 85%);
          }
        }
      }
    }
  }

  .img-uploader-card {
    display: inline-flex;
    align-items: center;
    justify-content: center;
    width: 100px;
    height: 100px;
    margin: 0 8px 8px 0;
    vertical-align: top;
    cursor: pointer;
    background: #fafafa;
    border: 1px dashed #d9d9d9;
    border-radius: var(--radius);
    transition: border-color 0.2s;

    &:hover:not(.is-disabled) {
      border-color: var(--primary-color);
    }

    &.is-disabled {
      cursor: not-allowed;
      opacity: 0.65;
    }

    .anticon {
      font-size: 26px;
      color: #8c939d;
    }

    .ant-upload-text {
      margin-top: 10px;
      color: #8c939d;
    }
  }

  .img-uploader-button {
    display: block;
    margin-bottom: 10px;
  }

  .img-uploader-dragger {
    display: block;
    width: 300px;
    max-width: 100%;
    padding: 16px;
    margin-bottom: 10px;
    text-align: center;
    cursor: pointer;
    background: #fafafa;
    border: 1px dashed #d9d9d9;
    border-radius: var(--radius);
    transition: border-color 0.2s, background 0.2s;

    &:hover:not(.is-disabled),
    &.is-dragover:not(.is-disabled) {
      border-color: var(--primary-color);
      background: rgb(115 103 240 / 4%);
    }

    &.is-disabled {
      cursor: not-allowed;
      opacity: 0.65;
    }

    .ant-upload-drag-icon {
      margin-bottom: 0;
      font-size: 28px;
      color: #8c939d;
    }

    .ant-upload-text {
      font-size: 12px;
      color: #8c939d;
    }
  }

  .list-enter-active,
  .list-leave-active {
    transition: all 1s ease;
  }

  .list-enter-from,
  .list-leave-to {
    opacity: 0;
    transform: translateY(-30px);
  }

  .upload-img__tip {
    font-size: 12px;
    line-height: 1.2;
    color: var(--text-color-secondary);
    word-break: break-all;
  }

  .upload-img-simple {
    display: inline-flex;
    flex-wrap: nowrap;
    gap: 4px;
    align-items: center;
    max-width: 100%;
    overflow: hidden;
    white-space: nowrap;
    line-height: 1;
    vertical-align: middle;

    &__thumb,
    &__more {
      display: inline-flex;
      flex-shrink: 0;
      align-items: center;
      justify-content: center;
      width: 32px;
      height: 32px;
      padding: 0;
      margin: 0;
      overflow: hidden;
      cursor: pointer;
      background: #f5f5f5;
      border: 1px solid #e8e8e8;
      border-radius: 4px;
      transition: border-color 0.15s ease, box-shadow 0.15s ease, transform 0.15s ease;

      &:hover {
        border-color: #91d5ff;
        box-shadow: 0 0 0 2px rgb(24 144 255 / 12%);
        transform: translateY(-1px);
      }
    }

    &__thumb img {
      display: block;
      width: 100%;
      height: 100%;
      object-fit: cover;
    }

    &__more {
      font-size: 12px;
      font-weight: 600;
      color: rgba(0, 0, 0, 0.65);
      background: #fafafa;
    }
  }
}
</style>
<style lang="scss">
.ant-table {
  .upload-img-container {
    .ant-upload-list {
      white-space: nowrap;
    }

    .upload-img-simple {
      white-space: nowrap;
    }
  }
}
</style>

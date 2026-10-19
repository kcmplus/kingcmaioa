<script lang="ts" setup>
import { computed, ref, unref, watch } from 'vue';

import { DeleteOutlined, FormOutlined, PlusOutlined } from '@ant-design/icons-vue';
import { Upload as AUpload, Form } from 'ant-design-vue';
import { omit } from 'lodash-es';

import { getAuthMediaUrl } from '#/utils/kingcmaioa';

import ImageSelectModal from './ImageSelectModal.vue';

defineOptions({ inheritAttrs: false, name: 'KingcmaioaImageSelect' });

const props = defineProps({
  disabled: { default: false, type: Boolean },
  allowClear: { default: true, type: Boolean },
  sizeUnit: { default: 'MB', type: String },
  fileSize: { default: 10, type: Number },
  accept: { default: 'image/*', type: String },
  type: { default: 'Avatar', type: String },
  value: { default: '', type: String },
});
const emit = defineEmits(['update:value', 'change']);

const imageUrl = ref<string>('');
const formItemContext = Form.useInjectFormItemContext();
const imageSelectModalRef = ref<any>();

const getBindValue = computed(() => ({ ...omit(props, ['value']) }));

watch(
  () => unref(props.value),
  (val) => {
    imageUrl.value = val;
  },
  { immediate: true },
);

function handleRemove() {
  emit('update:value', '');
  emit('change', '');
  formItemContext.onFieldChange();
}
function openModal() {
  if (props.disabled) return;
  imageSelectModalRef.value?.openModal(imageUrl.value);
}
function handleConfirm(val) {
  emit('update:value', val);
  emit('change', val);
  formItemContext.onFieldChange();
}
</script>

<template>
  <div class="image-select-container">
    <div v-if="imageUrl" class="ant-upload-list ant-upload-list-picture-card">
      <div class="ant-upload-list-picture-card-container">
        <div class="ant-upload-list-item ant-upload-list-item-done ant-upload-list-item-list-type-picture-card">
          <div class="ant-upload-list-item-info">
            <a class="ant-upload-list-item-thumbnail">
              <img :src="getAuthMediaUrl(imageUrl)" class="ant-upload-list-item-image" />
            </a>
          </div>
          <span class="ant-upload-list-item-actions">
            <FormOutlined @click="openModal" />
            <DeleteOutlined v-if="!disabled" @click="handleRemove" />
          </span>
        </div>
      </div>
    </div>
    <AUpload
      v-if="!imageUrl"
      :class="$attrs.class"
      :disabled="disabled"
      list-type="picture-card"
      class="empty-status"
      @click="openModal"
      :open-file-dialog-on-click="false">
      <div>
        <PlusOutlined />
      </div>
    </AUpload>
    <ImageSelectModal ref="imageSelectModalRef" v-bind="getBindValue" @confirm="handleConfirm" />
  </div>
</template>
<style lang="scss" scoped>
.image-select-container {
  width: 80px;
  height: 80px;
  overflow: hidden;

  .empty-status {
    :deep(.ant-upload) {
      width: 80px;
      height: 80px;
      margin: 0 !important;
      margin-inline-end: 0 !important;
    }
  }

  .ant-upload-list {
    .ant-upload-list-picture-card-container {
      width: 80px;
      height: 80px;
      margin: 0;

      .ant-upload-list-item {
        position: relative;
        height: 100%;
        padding: 0;
        overflow: hidden;
        border-radius: var(--radius);

        &:hover {
          .ant-upload-list-item-info::before,
          .ant-upload-list-item-actions {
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
              object-fit: cover;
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

          .anticon {
            margin: 0 8px;
            font-size: 20px;
            color: rgb(255 255 255 / 85%);
          }
        }
      }
    }
  }

  .ant-upload {
    display: flex;
    align-items: center;
    justify-content: center;
    width: 80px;
    height: 80px;

    .anticon {
      font-size: 26px;
      color: #8c939d;
    }
  }
}
</style>

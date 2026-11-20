<script lang="ts" setup>
import type { UploadChangeParam } from 'ant-design-vue';

import { computed, reactive, toRefs, unref } from 'vue';

import { useGlobSetting } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { ModalClose } from '@kingcmaioa/ui/modal';

import { useAccessStore } from '@vben/stores';

import { CheckOutlined, LoadingOutlined, PlusOutlined } from '@ant-design/icons-vue';
import { Modal as AModal, Upload as AUpload, message } from 'ant-design-vue';

import { getIconList } from '#/api/teamwork/document';
import { $t } from '#/locales';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

import { units } from '../props';

interface State {
  activeKey: string;
  loading: boolean;
  uploadLoading: boolean;
  list: any[];
  sysImgList: any[];
  visible: boolean;
}

defineOptions({ inheritAttrs: false, name: 'ImageSelectModal' });

const props = defineProps({
  modalTitle: { default: '选择图片', type: String },
  disabled: { default: false, type: Boolean },
  allowClear: { default: true, type: Boolean },
  sizeUnit: { default: 'MB', type: String },
  fileSize: { default: 10, type: Number },
  accept: { default: 'image/*', type: String },
  type: { default: 'LOGO', type: String },
});
const emit = defineEmits(['confirm']);

defineExpose({ openModal });

const state = reactive<State>({
  activeKey: '',
  loading: false,
  uploadLoading: false,
  list: [],
  sysImgList: [],
  visible: false,
});
const { activeKey, uploadLoading, list, sysImgList, visible } = toRefs(state);
const accessStore = useAccessStore();
const globSetting = useGlobSetting();

const getAction = computed(() => `${globSetting.apiURL}/api/file/Document/UploadIcon`);
const getHeaders: any = computed(() => ({ Authorization: accessStore.accessToken }));
const getUploadData = computed(() => ({ tag: props.type }));

const getBindValues = computed(() => {
  return {
    accept: props.accept,
    action: unref(getAction),
    beforeUpload,
    data: unref(getUploadData),
    disabled: props.disabled,
    headers: unref(getHeaders),
    maxCount: 1,
    onChange: handleChange,
    showUploadList: false,
    listType: 'picture-card' as any,
    class: 'img-uploader',
  };
});

function openModal(val) {
  state.list = [];
  state.sysImgList = [];
  state.visible = true;
  state.activeKey = val || '';
  getList();
  getSysImgList();
}
function handleCancel() {
  state.visible = false;
}
function handleClear() {
  state.activeKey = '';
}
function getList() {
  getIconList({ tag: props.type, type: 1 }).then((res) => {
    state.list = res.data.list || [];
  });
}
function getSysImgList() {
  getIconList({ tag: props.type, type: 0 }).then((res) => {
    state.sysImgList = res.data.list || [];
  });
}
function handleSubmit() {
  emit('confirm', state.activeKey || '');
  handleCancel();
}
function beforeUpload(file) {
  const isAccept = /image\/*/.test(file.type);
  if (!isAccept) {
    message.error($t('component.upload.uploadImg'));
    return isAccept;
  }
  if (!props.fileSize) return true;
  const unitNum = units[props.sizeUnit];
  const isRightSize = file.size / unitNum < props.fileSize;
  if (!isRightSize) {
    message.error(`图片大小超过${props.fileSize}${props.sizeUnit}`);
    return false;
  }
  state.uploadLoading = true;
  return true;
}
function handleChange({ file }: UploadChangeParam) {
  if (file.status === 'uploading') return (state.uploadLoading = true);
  if (file.status === 'error') {
    state.uploadLoading = false;
    message.error($t('component.upload.uploadError'));
    return;
  }
  if (file.status === 'done') {
    state.uploadLoading = false;
    if (file.response.code === 200) {
      const imageUrl = file.response.data.url;
      state.activeKey = imageUrl;
      state.list.unshift(imageUrl);
    } else {
      message.error(file.response.msg);
    }
  }
}
</script>

<template>
  <AModal v-model:open="visible" :keyboard="false" :mask-closable="false" :title="modalTitle" :width="840" centered class="image-select-modal">
    <template #closeIcon>
      <ModalClose :can-fullscreen="false" @cancel="handleCancel" />
    </template>
    <template #footer>
      <a-button type="error" @click="handleClear()" v-if="allowClear">清除选中</a-button>
      <a-button @click="handleCancel">{{ $t('common.cancelText') }}</a-button>
      <a-button type="primary" @click="handleSubmit">{{ $t('common.okText') }}</a-button>
    </template>
    <div class="image-select-modal-main">
      <ScrollContainer>
        <div class="px-[20px]">
          <p class="mb-3 mt-[10px] text-[16px]">自定义</p>
          <div class="img-list">
            <div class="img-item img-item-uploader">
              <AUpload v-bind="getBindValues">
                <div>
                  <LoadingOutlined v-if="uploadLoading" />
                  <PlusOutlined v-else />
                </div>
              </AUpload>
            </div>
            <div class="img-item" :class="{ active: item === activeKey }" v-for="(item, i) in list" :key="i" @click="activeKey = item">
              <img :src="getAuthMediaUrl(item)" class="img-item-img" />
              <div v-if="item === activeKey" class="icon-checked">
                <CheckOutlined />
              </div>
            </div>
          </div>
          <p class="mb-3 text-[16px]">系统内置</p>
          <div class="img-list" v-if="sysImgList.length">
            <div class="img-item" :class="{ active: item === activeKey }" v-for="(item, i) in sysImgList" :key="i" @click="activeKey = item">
              <img :src="getAuthMediaUrl(item)" class="img-item-img" />
              <div v-if="item === activeKey" class="icon-checked">
                <CheckOutlined />
              </div>
            </div>
          </div>
          <kingcmaioa-empty v-else />
        </div>
      </ScrollContainer>
    </div>
  </AModal>
</template>
<style lang="scss" scoped>
.image-select-modal {
  .image-select-modal-main {
    height: 60vh;
    overflow: auto;

    .img-uploader {
      :deep(.ant-upload) {
        display: flex;
        align-items: center;
        justify-content: center;
        width: 80px;
        height: 80px;
        margin-inline-end: 0 !important;

        .anticon {
          font-size: 26px;
          color: #8c939d;
        }
      }
    }

    .img-list {
      display: grid;
      grid-template-columns: repeat(auto-fill, 80px);
      grid-auto-rows: 80px;
      gap: 10px;
      justify-content: space-between;
      margin-bottom: 20px;

      .img-item {
        position: relative;
        width: 80px;
        height: 80px;
        overflow: hidden;
        cursor: pointer;
        border-radius: var(--radius);

        &:not(.img-item-uploader) {
          &:hover {
            box-shadow: 0 0 6px rgb(6 58 108 / 26%);
          }
        }

        .img-item-img {
          width: 100%;
          height: 100%;
          object-fit: cover;
        }

        .icon-checked {
          position: absolute;
          right: -1px;
          bottom: -1px;
          display: block;
          width: 12px;
          height: 12px;
          border: 12px solid var(--primary-color);
          border-top: 12px solid transparent !important;
          border-left: 12px solid transparent !important;
          border-bottom-right-radius: 8px;

          .anticon-check {
            position: absolute;
            top: -1px;
            left: -1px;
            font-size: 10px;
            color: #fff;
          }
        }

        &.active {
          border: 1px solid var(--primary-color);
          box-shadow: 0 0 6px rgb(6 58 108 / 26%);
        }
      }
    }
  }
}
</style>

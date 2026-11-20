<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, nextTick, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { create } from '#/api/aiCenter/aiDocument';

interface State {
  type: number;
}

const emit = defineEmits(['register', 'reload', 'design']);
const state = reactive<State>({
  type: 0,
});
const schemas: FormSchema[] = [
  {
    field: 'knowledgeId',
    label: '',
    component: 'Input',
    ifShow: false,
  },
  {
    field: 'type',
    label: '类型',
    component: 'InputNumber',
    ifShow: false,
  },
  {
    field: 'fileList',
    label: '',
    component: 'UploadFile',
    defaultValue: [],
    componentProps: {
      fileSize: 1,
      limit: 20,
      showDownload: false,
      showType: 'dragger',
      type: 'AiFile',
      accept: '.pdf,.doc,.docx,.txt,.md,.xls,.xlsx,.csv,.html',
      customAcceptText: '请选择.pdf,.doc,.docx,.txt,.md,.xls,.xlsx,.csv,.html类型的文件',
      tipText: '一次只能上传20个文档，单个文件不超过1M, 支持文件类型：.pdf,.doc,.docx,.txt,.md,.xls,.xlsx,.csv,.html',
    },
    ifShow: ({ values }) => values.type === 0,
  },
  {
    field: 'fullName',
    label: '文档名称',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
    ifShow: ({ values }) => values.type !== 0,
  },
  {
    field: 'url',
    label: '网页链接',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
    ifShow: ({ values }) => values.type === 1,
  },
];

const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields }] = useForm({ schemas });
const [registerModal, { closeModal, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (state.type === 2 ? '自定义文档' : state.type === 1 ? '在线数据' : '上传文档'));

function init(data) {
  nextTick(() => {
    resetFields();
    state.type = data.type || 0;
    setFieldsValue(data);
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  if (!state.type && !values.fileList?.length) {
    createMessage.error('请选择文件');
    return;
  }
  changeOkLoading(true);
  create(values)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      closeModal();
      emit('reload');
      if (state.type) emit('design', { id: res.data, type: state.type });
    })
    .catch(() => {
      changeOkLoading(false);
    });
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit()" destroy-on-close :min-height="state.type ? 0 : 180">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
<style lang="scss" scoped>
:deep(.upload-file-container) {
  .flex {
    width: 100% !important;
  }

  .file-uploader-drop,
  .file-upload-wrapper,
  .file-upload-drag {
    width: 100% !important;
    height: 150px;
  }

  .file-upload-btn {
    display: flex !important;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 0 20px !important;

    .file-upload-text {
      font-size: 14px !important;
    }

    .file-upload-drag-icon {
      font-size: 40px !important;
    }

    .upload-file__tip {
      width: 310px;
      line-height: 16px !important;
      text-align: center;
    }
  }
}
</style>

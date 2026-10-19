<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate, openWindow } from '@kingcmaioa/utils';

import { useClipboard } from '@vueuse/core';

import { create, getInfo, update } from '#/api/system/system';
import { $t } from '#/locales';
import { APP_BACKEND_PREFIX, APP_PREFIX } from '#/utils/constants';
import { getSystemUrlPrefix } from '#/utils/kingcmaioa';

interface State {
  dataForm: any;
  id: string;
  selfUrl: any;
  tabList: any;
  tagId: any;
}

const emit = defineEmits(['register', 'reload']);
const { copy } = useClipboard({ legacy: true });
const state = reactive<State>({
  dataForm: {},
  id: '',
  selfUrl: '',
  tabList: [],
  tagId: [],
});
const { selfUrl, tabList, tagId } = toRefs(state);
const schemas: FormSchema[] = [
  {
    field: 'fullName',
    label: '应用名称',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'enCode',
    label: '应用编码',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50, onChange: getSelfUrl },
    rules: [{ validator: formValidate('userAccount', '应用编码只能由字母数字组成'), trigger: 'blur' }],
  },
  {
    field: 'tagId',
    label: '应用标签',
    component: 'Select',
    slot: 'tag',
    componentProps: { placeholder: '请选择', multiple: true },
  },
  {
    field: 'icon',
    label: '应用图标',
    component: 'ImageSelect',
    componentProps: { type: 'ProjectLogo' },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    field: 'selfUrl',
    label: '应用URL',
    component: 'Input',
    slot: 'selfUrl',
    helpMessage: '仅支持PC端访问，APP端不支持。',
  },
  {
    field: 'sortCode',
    label: '排序',
    component: 'InputNumber',
    defaultValue: 0,
    componentProps: { min: '0', max: '999999', placeholder: '请输入' },
  },
];
const getTitle = computed(() => (state.id ? $t('common.editText') : '创建应用'));
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields, updateSchema }] = useForm({ labelWidth: 80, schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

function init(data) {
  resetFields();
  state.id = data.id;
  state.dataForm.workLogoIcon = undefined;
  state.selfUrl = '';
  state.tabList = data.tabList || [];
  updateSchema([{ field: 'tag', componentProps: { options: data.tabList || [] } }]);
  if (state.id) {
    changeLoading(true);
    getInfo(state.id).then((res) => {
      state.dataForm = res.data;
      state.tagId = res.data.tagId ? res.data.tagId.split(',') : [];
      setFieldsValue(res.data);
      changeLoading(false);
    });
  }
}
function getSelfUrl(enCode) {
  if (!enCode) return (state.selfUrl = '');
  state.selfUrl = getSystemUrlPrefix() + APP_PREFIX + enCode;
}
function openUrl(url) {
  if (url) openWindow(url);
}
function handleCopy(text) {
  if (!text) return;
  copy(text);
  createMessage.success('复制成功');
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const query = { ...values, id: state.id, tagId: state.tagId.join(',') };
  const formMethod = state.id ? update : create;
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
      setTimeout(() => {
        if (res.data) openUrl(`${getSystemUrlPrefix() + APP_PREFIX + APP_BACKEND_PREFIX + res.data}/onlineDev/formDesign`);
      }, 500);
      changeOkLoading(false);
      closeModal();
      emit('reload');
    })
    .catch(() => {
      changeOkLoading(false);
    });
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit" destroy-on-close class="app-center-form-modal">
    <BasicForm @register="registerForm">
      <template #tag>
        <a-select v-model:value="tagId" placeholder="请选择" mode="multiple" allow-clear show-arrow>
          <a-select-option v-for="item in tabList" :key="item.id" :value="item.id">
            <div class="tag-select-option-item" :style="{ color: item.backgroundColor || '#008cff' }">
              <i :class="item.icon"></i>
            </div>
            {{ item.fullName }}
          </a-select-option>
        </a-select>
      </template>
      <template #selfUrl>
        <a-form-item-rest>
          <div class="flex">
            <div class="mr-[10px] flex-1">
              <a-input v-model:value="selfUrl" placeholder="请输入" readonly />
            </div>
            <div>
              <a-input-group compact>
                <a-button @click="openUrl(selfUrl)">打开</a-button>
                <a-button type="primary" @click="handleCopy(selfUrl)">复制</a-button>
              </a-input-group>
            </div>
          </div>
        </a-form-item-rest>
      </template>
    </BasicForm>
  </BasicModal>
</template>
<style lang="scss">
.app-center-form-modal {
  .ant-modal-content {
    background: url('../../assets/images/bg/app-center-form-bg.png') #fff center top no-repeat;
    background-size: contain;
  }

  .ant-modal-header {
    background: transparent;
  }
}

.dark,
.dark[data-theme='custom'],
.dark[data-theme='default'] {
  .ant-modal-content {
    background-image: unset;
  }
}
</style>

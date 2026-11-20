<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate } from '@kingcmaioa/utils';

import { CheckOutlined } from '@ant-design/icons-vue';

import { create, getInfo, update } from '#/api/systemData/dataset';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';

interface State {
  dataForm: any;
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  dataForm: {
    id: '',
    type: 1,
    returnType: 1,
  },
});
const { dataForm } = toRefs(state);
const baseStore = useBaseStore();
const schemas: FormSchema[] = [
  {
    field: 'fullName',
    label: '名称',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'enCode',
    label: '编码',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [
      { required: true, trigger: 'blur', message: '必填' },
      { validator: formValidate('enCode'), trigger: 'blur' },
    ],
  },
  {
    field: 'category',
    label: '分类',
    component: 'TreeSelect',
    componentProps: { placeholder: '请选择' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },

  {
    field: 'sortCode',
    label: '排序',
    component: 'InputNumber',
    defaultValue: 0,
    componentProps: { min: 0, max: 999999 },
  },
  {
    field: 'enabledMark',
    label: '状态',
    component: 'Switch',
    defaultValue: 1,
  },
  {
    ifShow: () => state.dataForm.type != 3,
    field: 'returnType',
    label: '场景',
    component: 'Input',
    slot: 'scene',
  },
  {
    ifShow: () => state.dataForm.returnType == 2,
    field: 'variateOut',
    label: '服务出参',
    component: 'Input',
    defaultValue: 0,
    slot: 'variateOut',
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields, updateSchema }] = useForm({ labelWidth: 80, schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);
const returnTypeList = [
  { title: '返回列表数据格式', desc: '查询结果返回列表格式的数据', icon: 'icon-ym icon-ym-return-list', id: 1 },
  { title: '返回键值对格式', desc: '查询结果返回键值对数据格式，此类型可作为鉴权的数据接口', icon: 'icon-ym icon-ym-return-object', id: 2 },
];

const getTitle = computed(() => (unref(state.dataForm.id) ? $t('common.editText') : $t('common.addText')));

function init(data) {
  resetFields();
  state.dataForm.id = data.id;
  state.dataForm.type = data.type;
  state.dataForm.returnType = 1;
  state.dataForm.variateOut = 0;
  initCategoryOptions();
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id).then((res) => {
      state.dataForm = res.data;
      setFieldsValue(res.data);
      changeLoading(false);
    });
  } else {
    updateSchema([{ field: 'category', defaultValue: data.category }]);
  }
}
function initCategoryOptions() {
  baseStore.getDictionaryData('DataInterfaceType').then((data) => {
    updateSchema([{ field: 'category', componentProps: { options: data || [] } }]);
  });
}
function handleSelectScene(type) {
  if (state.dataForm.id) return;
  state.dataForm.returnType = type;
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const query = {
    ...values,
    id: state.dataForm.id,
    type: state.dataForm.type,
    returnType: state.dataForm.returnType,
    variateOut: state.dataForm.variateOut,
  };
  const formMethod = state.dataForm.id ? update : create;
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      closeModal();
      emit('reload', state.dataForm.id ? state.dataForm.id : res.data, !state.dataForm.id);
    })
    .catch(() => {
      changeOkLoading(false);
    });
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" width="650px" :title="getTitle" show-ok-btn @ok="handleSubmit" destroy-on-close>
    <BasicForm @register="registerForm">
      <template #scene>
        <div class="scene-container">
          <div
            class="scene-item"
            v-for="item in returnTypeList"
            @click="handleSelectScene(item.id)"
            :key="item.id"
            :class="[{ 'scene-active': dataForm.returnType == item.id }, item.id == 1 ? 'mr-[10px]' : 'mr-[5px]', { '!cursor-not-allowed': dataForm.id }]">
            <i class="scene-icon" :class="item.icon"></i>
            <div class="scene-txt">
              <p class="title">{{ item.title }}</p>
              <p class="desc">{{ item.desc }}</p>
            </div>
            <div v-if="dataForm.returnType == item.id" class="icon-checked">
              <CheckOutlined />
            </div>
          </div>
        </div>
      </template>
      <template #variateOut>
        <div class="variate-out">
          <kingcmaioa-switch v-model:value="dataForm.variateOut" :disabled="!!dataForm.id" />
          <span class="variate-out-tip">服务出参用于配置接口的输出变量，可作为鉴权接口</span>
        </div>
      </template>
    </BasicForm>
  </BasicModal>
</template>
<style lang="scss" scoped>
.scene-container {
  display: flex;
  align-items: center;
  justify-content: space-between;

  .scene-item {
    position: relative;
    display: flex;
    flex: 1;
    align-items: center;
    height: 80px;
    padding: 8px;
    cursor: pointer;
    border: 1px solid var(--border-color-base1);
    border-radius: 5px;
    transition:
      box-shadow 0.2s,
      border-color 0.2s;

    &:hover {
      border-color: transparent;
      box-shadow:
        0 1px 2px -2px rgb(0 0 0 / 16%),
        0 3px 6px 0 rgb(0 0 0 / 12%),
        0 5px 12px 4px rgb(0 0 0 / 9%);
    }

    &.scene-active {
      background-color: hsl(var(--primary-100));
      border: 1px solid var(--primary-color);
    }

    .scene-icon {
      flex-shrink: 0;
      width: 32px;
      height: 32px;
      margin-right: 8px;
      font-size: 26px;
      line-height: 32px;
      text-align: center;
    }

    .scene-txt {
      display: flex;
      flex-direction: column;
      justify-content: space-around;
      height: 48px;

      .title {
        font-size: 16px;
        line-height: 20px;
      }

      .desc {
        font-size: 12px;
        line-height: 16px;
        color: var(--text-color-secondary);
      }
    }

    .icon-checked {
      position: absolute;
      right: -1px;
      bottom: -1px;
      display: block;
      width: 16px;
      height: 16px;
      border: 16px solid var(--primary-color);
      border-top: 16px solid transparent !important;
      border-left: 16px solid transparent !important;
      border-bottom-right-radius: 5px;

      .anticon-check {
        position: absolute;
        top: -1px;
        left: -1px;
        font-size: 14px;
        color: #fff;
      }
    }
  }
}

.variate-out {
  display: flex;
  align-items: center;

  .variate-out-tip {
    margin-left: 10px;
    color: var(--text-color-secondary);
  }
}
</style>

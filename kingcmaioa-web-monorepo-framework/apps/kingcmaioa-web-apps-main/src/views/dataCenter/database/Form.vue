<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { isNullOrUnDef } from '@kingcmaioa/utils';

import { getBasicDataTypeList } from '#/api/systemData/basicDataType';
import { createDataTypeRelation as create, getDataTypeRelationInfo as getInfo, updateDataTypeRelation as update } from '#/api/systemData/database';

interface State {
  dataForm: any;
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  dataForm: {
    id: '',
  },
});

const schemas: FormSchema[] = [
  {
    field: 'enCode',
    label: '数据库数据类型',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'lengthDefault',
    label: '数据长度',
    component: 'Input',
    slot: 'length',
  },
  {
    field: 'precisionDefault',
    label: '数据精度',
    component: 'Input',
    slot: 'precision',
  },
  {
    field: 'typeId',
    label: '基准数据类型',
    component: 'Select',
    componentProps: { placeholder: '请选择', showSearch: true },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields, updateSchema }] = useForm({ labelWidth: 120, schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (unref(state.dataForm.id) ? '编辑数据类型' : '新建数据类型'));

function init(data) {
  resetFields();
  state.dataForm.length = [];
  state.dataForm.precision = [];
  state.dataForm.id = data.id;
  state.dataForm.baseId = data.baseId;
  initBasicDataTypeList();
  updateSchema([{ field: 'enCode', componentProps: { disabled: !!unref(state.dataForm.id) } }]);
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id).then((res) => {
      const data = res.data;
      state.dataForm = { ...data, length: [data.lengthMin, data.lengthMax], precision: [data.precisionMin, data.precisionMax] };
      setFieldsValue(state.dataForm);
      changeLoading(false);
    });
  }
}
function initBasicDataTypeList() {
  getBasicDataTypeList().then((res) => {
    updateSchema([{ field: 'typeId', componentProps: { options: res?.data?.list || [] } }]);
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  const length = state.dataForm.length;
  const precision = state.dataForm.precision;
  if (!isNullOrUnDef(length[0]) && !isNullOrUnDef(length[1]) && length[0] > length[1]) return createMessage.error('数据长度最小值不能大于最大值');
  if (!isNullOrUnDef(precision[0]) && !isNullOrUnDef(precision[1]) && precision[0] > precision[1]) return createMessage.error('数据精度最小值不能大于最大值');
  changeOkLoading(true);
  const query = {
    ...values,
    id: state.dataForm.id,
    baseId: state.dataForm.baseId,
    lengthMin: length[0],
    lengthMax: length[1],
    precisionMin: precision[0],
    precisionMax: precision[1],
  };
  const formMethod = state.dataForm.id ? update : create;
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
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
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit">
    <BasicForm @register="registerForm">
      <template #length="{ model, field }">
        <a-row :gutter="8">
          <a-col :span="8">
            <kingcmaioa-input-number v-model:value="model[field]" :min="0" placeholder="请输入" allow-clear />
          </a-col>
          <a-col :span="16">
            <a-form-item-rest>
              <kingcmaioa-number-range class="flex-1" :start-min="0" :end-min="0" v-model:value="state.dataForm.length" />
            </a-form-item-rest>
          </a-col>
        </a-row>
      </template>
      <template #precision="{ model, field }">
        <a-row :gutter="8">
          <a-col :span="8">
            <kingcmaioa-input-number v-model:value="model[field]" :min="0" placeholder="请输入" allow-clear />
          </a-col>
          <a-col :span="16">
            <a-form-item-rest>
              <kingcmaioa-number-range class="flex-1" :start-min="0" :end-min="0" v-model:value="state.dataForm.precision" />
            </a-form-item-rest>
          </a-col>
        </a-row>
      </template>
    </BasicForm>
  </BasicModal>
</template>

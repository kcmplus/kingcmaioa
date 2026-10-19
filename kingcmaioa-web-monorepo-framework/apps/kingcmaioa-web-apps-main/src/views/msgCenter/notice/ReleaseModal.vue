<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { release } from '#/api/system/message';

const emit = defineEmits(['register', 'reload']);
const id = ref('');
const expirationTime = ref('');
const schemas: FormSchema[] = [
  {
    field: 'sendTime',
    label: '发送时间',
    component: 'DatePicker',
    componentProps: { placeholder: '请选择', format: 'YYYY-MM-DD HH:mm:ss' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
];
const { createMessage } = useMessage();
const [registerForm, { validate, resetFields, updateSchema }] = useForm({ labelWidth: 100, schemas });
const [registerPopup, { closeModal, changeOkLoading }] = useModalInner(init);

async function init(data) {
  resetFields();
  id.value = data.id;
  expirationTime.value = data.expirationTime;
  updateSchema([{ field: 'sendTime', componentProps: { startTime: Date.now() } }]);
}

async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  if (expirationTime.value && values.sendTime > expirationTime.value) return createMessage.error('发送时间不能大于失效时间');
  changeOkLoading(true);
  const query = {
    ...values,
    id: id.value,
  };
  release(query)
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
  <BasicModal v-bind="$attrs" @register="registerPopup" title="定时发布" show-ok-btn @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>

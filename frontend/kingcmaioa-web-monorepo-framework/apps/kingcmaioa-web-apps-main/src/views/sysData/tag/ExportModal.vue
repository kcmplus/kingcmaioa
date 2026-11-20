<script lang="ts" setup>
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { downloadByUrl } from '@kingcmaioa/utils';

import { exportTag, getTagSelector } from '#/api/system/tag';

defineEmits(['register']);

const [registerForm, { resetFields, validate, updateSchema }] = useForm({
  schemas: [
    {
      field: 'tagId',
      label: '标签菜单',
      component: 'Select',
      componentProps: { placeholder: '请选择' },
      rules: [{ required: true, trigger: 'blur', message: '必填' }],
    },
  ],
});
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

function init() {
  changeLoading(true);
  resetFields();
  getTagSelector('-1').then((res) => {
    changeLoading(false);
    const list = res.data.list || [];
    updateSchema([
      {
        field: 'tagId',
        componentProps: { options: list },
      },
    ]);
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  exportTag(values.tagId)
    .then((res) => {
      changeOkLoading(false);
      if (!res.data.url) return;
      downloadByUrl({ url: res.data.url });
      closeModal();
    })
    .catch(() => {
      changeOkLoading(false);
    });
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="导出" @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>

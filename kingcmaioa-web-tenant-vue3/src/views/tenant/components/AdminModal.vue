<template>
  <BasicModal v-bind="$attrs" @register="registerModal" width="500px" title="管理员维护" @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
<script lang="ts" setup>
  import { reactive } from 'vue';
  import { BasicModal, useModalInner } from '@/components/Modal';
  import { BasicForm, useForm, FormSchema } from '@/components/Form';
  import { getAdminInfo, updateAdminInfo } from '@/api/tenant';
  import { useMessage } from '@/hooks/web/useMessage';

  interface State {
    dataForm: any;
    configList: any[];
    port: string;
  }

  const state = reactive<State>({
    dataForm: {
      id: '',
    },
    configList: [],
    port: '',
  });

  const { createMessage } = useMessage();
  const schemas: FormSchema[] = [
    {
      field: 'account',
      label: '账号',
      component: 'Input',
      componentProps: { placeholder: '请输入账号', disabled: true },
    },
    {
      field: 'realName',
      label: '姓名',
      component: 'Input',
      componentProps: { placeholder: '请输入姓名' },
      rules: [{ required: true, trigger: 'blur', message: '姓名不能为空' }],
    },
    {
      field: 'gender',
      label: '性别',
      component: 'Select',
      componentProps: {
        placeholder: '选择性别',
        options: [
          { fullName: '保密', id: 0 },
          { fullName: '男', id: 1 },
          { fullName: '女', id: 2 },
        ],
      },
      rules: [{ required: true, trigger: 'change', message: '请选择性别', type: 'number' }],
    },
    {
      field: 'mobilePhone',
      label: '手机号码',
      component: 'Input',
      componentProps: { placeholder: '请输入手机号码' },
      rules: [
        { required: true, trigger: 'blur', message: '手机号码不能为空' },
        {
          pattern: /^1[3456789]\d{9}$/,
          message: '请输入正确的手机号码',
          trigger: 'blur',
        },
      ],
    },
    {
      field: 'email',
      label: '电子邮箱',
      component: 'Input',
      componentProps: { placeholder: '请输入电子邮箱' },
      rules: [
        { required: true, trigger: 'blur', message: '电子邮箱不能为空' },
        {
          pattern: /^[a-z0-9]+([._\\-]*[a-z0-9])*@([a-z0-9]+[-a-z0-9]*[a-z0-9]+.){1,63}[a-z0-9]+$/,
          message: '请输入正确的电子邮箱',
          trigger: 'blur',
        },
      ],
    },
  ];
  const [registerForm, { setFieldsValue, resetFields, validate }] = useForm({
    labelWidth: 80,
    schemas: schemas,
  });
  const [registerModal, { changeLoading, closeModal, changeOkLoading }] = useModalInner(init);

  function init(data) {
    resetFields();
    state.dataForm.id = data.id || '';
    changeLoading(true);
    getAdminInfo(state.dataForm.id)
      .then(res => {
        state.dataForm = { ...res.data, id: state.dataForm.id };
        setFieldsValue(state.dataForm);
        changeLoading(false);
      })
      .catch(() => {
        closeModal();
      });
  }
  async function handleSubmit() {
    const values = await validate();
    if (!values) return;
    changeOkLoading(true);
    updateAdminInfo(state.dataForm.id, values)
      .then(res => {
        createMessage.success(res.msg);
        changeOkLoading(false);
        closeModal();
      })
      .catch(() => {
        changeOkLoading(false);
      });
  }
</script>

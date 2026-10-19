<template>
  <BasicModal v-bind="$attrs" @register="registerModal" width="500px" title="重置密码" @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
<script lang="ts" setup>
  import { ref, reactive } from 'vue';
  import { BasicModal, useModalInner } from '@/components/Modal';
  import { BasicForm, useForm } from '@/components/Form';
  import { useMessage } from '@/hooks/web/useMessage';
  import { updatePassword } from '@/api/tenant';
  import { encryptByMd5 } from '@/utils/cipher';
  import { getAdminInfo } from '@/api/tenant';

  defineEmits(['register']);
  const validatePassword = async (_rule, value) => {
    if (value && (value.toString().length < 6 || value.toString().length > 18)) return Promise.reject('密码长度为6 - 18个字符');
    if (getFieldsValue().validatePassword !== '') validate(['validatePassword']);
    return Promise.resolve();
  };
  const validatePassword1 = async (_rule, value) => {
    if (value && value !== getFieldsValue().userPassword) return Promise.reject('两次输入密码不一致');
    return Promise.resolve();
  };
  const [registerForm, { setFieldsValue, getFieldsValue, resetFields, validate }] = useForm({
    labelWidth: 90,
    schemas: [
      {
        field: 'account',
        label: '账号',
        component: 'Input',
        componentProps: {
          disabled: true,
          placeholder: '请输入账号',
        },
      },
      {
        field: 'userPassword',
        label: '新密码',
        component: 'InputPassword',
        componentProps: {
          placeholder: '请输入新密码',
        },
        rules: [
          { required: true, trigger: 'blur', message: '新密码不能为空' },
          { validator: validatePassword, trigger: 'blur' },
        ],
      },
      {
        field: 'validatePassword',
        label: '确认新密码',
        component: 'InputPassword',
        componentProps: {
          placeholder: '请输入确认新密码',
        },
        rules: [
          { required: true, trigger: 'blur', message: '确认新密码不能为空' },
          { validator: validatePassword1, trigger: 'blur' },
        ],
      },
    ],
  });
  const [registerModal, { changeOkLoading, changeLoading, closeModal }] = useModalInner(init);
  const id = ref('');
  const state = reactive({
    dataForm: {},
  });
  const { createMessage } = useMessage();

  function init(data) {
    resetFields();
    id.value = data.id;
    changeLoading(true);
    getAdminInfo(id.value)
      .then(res => {
        changeLoading(false);
        state.dataForm = res.data || {};
        setFieldsValue({ account: res.data.account || '' });
      })
      .catch(() => {
        closeModal();
      });
  }

  async function handleSubmit() {
    const values = await validate();
    if (!values) return;
    changeOkLoading(true);
    const query = {
      ...state.dataForm,
      id: id.value,
      ...values,
      userPassword: encryptByMd5(values.userPassword),
      validatePassword: encryptByMd5(values.validatePassword),
    };
    updatePassword(query)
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

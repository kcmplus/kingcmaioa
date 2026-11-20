<template>
  <BasicModal v-bind="$attrs" @register="registerModal" width="500px" :title="state.dataForm.id === 0 ? '修改密码' : '重置密码'" @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
<script lang="ts" setup>
  import { reactive } from 'vue';
  import { BasicModal, useModalInner } from '@/components/Modal';
  import { BasicForm, useForm, FormSchema } from '@/components/Form';
  import { updatePassword, getInfo } from '@/api/account';
  import { useMessage } from '@/hooks/web/useMessage';
  import { encryptByMd5 } from '@/utils/cipher';
  import { useUserStore } from '@/store/modules/user';

  interface State {
    dataForm: any;
  }

  const state = reactive<State>({
    dataForm: {
      id: '',
    },
  });
  const validatePassword = async (_rule, value) => {
    if (value && (value.toString().length < 6 || value.toString().length > 18)) return Promise.reject('密码长度为6 - 18个字符');
    if (getFieldsValue().validatePassword !== '') validate(['validatePassword']);
    return Promise.resolve();
  };
  const validatePassword1 = async (_rule, value) => {
    if (value && value !== getFieldsValue().userPassword) return Promise.reject('两次输入密码不一致');
    return Promise.resolve();
  };
  const emit = defineEmits(['register', 'reload']);
  const { createMessage } = useMessage();
  const userStore = useUserStore();

  const schemas: FormSchema[] = [
    {
      ifShow: () => state.dataForm.id !== 0,
      field: 'account',
      label: '账户',
      component: 'Input',
      componentProps: { placeholder: '请输入账号', disabled: true },
    },
    {
      ifShow: () => state.dataForm.id === 0,
      field: 'odlUserPassword',
      label: '旧密码',
      component: 'Input',
      componentProps: { placeholder: '请输入旧密码' },
      rules: [{ required: true, trigger: 'blur', message: '旧密码不能为空' }],
    },
    {
      field: 'userPassword',
      label: '新密码',
      component: 'InputPassword',
      componentProps: { placeholder: '请输入新密码' },
      rules: [
        { required: true, trigger: 'blur', message: '新密码不能为空' },
        { validator: validatePassword, trigger: 'blur' },
      ],
    },
    {
      field: 'validatePassword',
      label: '确认新密码',
      component: 'InputPassword',
      componentProps: { placeholder: '确认新密码' },
      rules: [
        { required: true, trigger: 'blur', message: '确认新密码不能为空' },
        { validator: validatePassword1, trigger: 'blur' },
      ],
    },
  ];
  const [registerForm, { setFieldsValue, getFieldsValue, resetFields, validate }] = useForm({
    labelWidth: 90,
    schemas: schemas,
  });
  const [registerModal, { changeLoading, closeModal, changeOkLoading }] = useModalInner(init);

  function init(data) {
    resetFields();
    state.dataForm.id = data.id || 0;
    if (state.dataForm.id) {
      changeLoading(true);
      getInfo(state.dataForm.id).then(res => {
        changeLoading(false);
        state.dataForm = JSON.parse(JSON.stringify(res.data));
        setFieldsValue(state.dataForm);
      });
    }
  }
  async function handleSubmit() {
    const values = await validate();
    if (!values) return;

    changeOkLoading(true);
    const query = {
      ...values,
      id: state.dataForm.id,
      userPassword: encryptByMd5(values.userPassword),
      validatePassword: encryptByMd5(values.validatePassword),
    };
    if (values.odlUserPassword) query['odlUserPassword'] = encryptByMd5(values.odlUserPassword);
    updatePassword(query)
      .then(res => {
        createMessage.success(res.msg);
        changeOkLoading(false);
        closeModal();
        emit('reload');
        if (state.dataForm.id == 0) {
          setTimeout(() => {
            userStore.logout(true);
          }, 1500);
        }
      })
      .catch(() => {
        changeOkLoading(false);
      });
  }
</script>

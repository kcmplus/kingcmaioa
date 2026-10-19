<template>
  <BasicModal v-bind="$attrs" @register="registerModal" width="600px" :title="getTitle" @ok="handleSubmit">
    <BasicForm @register="registerForm" :schemas="getSchemas" />
  </BasicModal>
</template>
<script lang="ts" setup>
  import { computed, reactive, unref } from 'vue';
  import { BasicModal, useModalInner } from '@/components/Modal';
  import { BasicForm, useForm } from '@/components/Form';
  import { createAccount, updateAccount, getInfo } from '@/api/account';
  import { useMessage } from '@/hooks/web/useMessage';

  interface State {
    dataForm: any;
  }

  const state = reactive<State>({
    dataForm: {
      id: '',
    },
  });

  const emit = defineEmits(['register', 'reload']);
  const { createMessage } = useMessage();

  const getAccountRules = computed(() => (!state.dataForm.id ? [{ required: true, trigger: 'blur', message: '账号不能为空' }] : []));
  const getSchemas = computed<any[]>(() => [
    {
      field: 'account',
      label: '账号',
      component: 'Input',
      componentProps: { placeholder: '请输入账号', disabled: true },
      rules: unref(getAccountRules),
    },
    {
      field: 'realName',
      label: '姓名',
      component: 'Input',
      componentProps: { placeholder: '请输入姓名' },
      rules: [{ required: true, trigger: 'blur', message: '姓名不能为空' }],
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
      field: 'gender',
      label: '性别',
      component: 'Select',
      componentProps: {
        placeholder: '请选择性别',
        options: [
          { fullName: '保密', id: 0 },
          { fullName: '男', id: 1 },
          { fullName: '女', id: 2 },
        ],
      },
      rules: [{ required: true, trigger: 'blur', message: '请选择性别', type: 'number' }],
    },
    {
      field: 'sortCode',
      label: '排序',
      defaultValue: 0,
      component: 'InputNumber',
      componentProps: { min: 0, max: 999999 },
    },
    {
      field: 'enabledMark',
      label: '状态',
      component: 'Switch',
      defaultValue: 1,
    },
    {
      field: 'description',
      label: '说明',
      component: 'Textarea',
      componentProps: { rows: 3, placeholder: '请输入说明' },
      colProps: { sm: 24, span: 24 },
    },
  ]);
  const [registerForm, { setFieldsValue, resetFields, validate, updateSchema }] = useForm({
    labelWidth: 80,
  });
  const [registerModal, { changeLoading, closeModal, changeOkLoading }] = useModalInner(init);

  const getTitle = computed(() => (!state.dataForm.id ? '新建' : '编辑'));

  function init(data) {
    resetFields();
    state.dataForm.id = data.id || '';
    if (state.dataForm.id) {
      changeLoading(true);
      getInfo(state.dataForm.id).then(res => {
        changeLoading(false);
        state.dataForm = JSON.parse(JSON.stringify(res.data));
        setFieldsValue(state.dataForm);
      });
    }
    updateSchema([{ field: 'account', componentProps: { disabled: !!state.dataForm.id } }]);
  }
  async function handleSubmit() {
    const values = await validate();
    if (!values) return;

    changeOkLoading(true);
    const query = {
      ...values,
      id: state.dataForm.id,
    };
    const formMethod = state.dataForm.id ? updateAccount : createAccount;
    formMethod(query)
      .then(res => {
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

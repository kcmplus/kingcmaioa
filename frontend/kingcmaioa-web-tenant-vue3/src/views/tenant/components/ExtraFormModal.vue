<template>
  <BasicModal v-bind="$attrs" @register="registerModal" width="600px" :title="getTitle" @ok="handleSubmit">
    <BasicForm @register="registerForm">
      <template #connectionStr="{ model, field }">
        <a-input
          v-if="dbType !== 'MySQL' && dbType !== 'SQLServer' && dbType !== 'PostgreSQL'"
          v-model:value="model[field]"
          allowClear
          placeholder="请输入URL" />
        <a-input v-else v-model:value="model[field]" allowClear placeholder="请输入URL">
          <template #addonAfter>
            <loading-outlined class="mr-5px" v-if="testLoading" />
            <span class="cursor-pointer" @click="test()">连接测试</span>
          </template>
        </a-input>
      </template>
      <template #dbSchema="{ model, field }">
        <a-input v-model:value="model[field]" allowClear placeholder="请输入模式名">
          <template #addonAfter>
            <loading-outlined class="mr-5px" v-if="testLoading" />
            <span class="cursor-pointer" @click="test()">连接测试</span>
          </template>
        </a-input>
      </template>
    </BasicForm>
  </BasicModal>
</template>
<script lang="ts" setup>
  import { computed, reactive, toRefs } from 'vue';
  import { BasicModal, useModalInner } from '@/components/Modal';
  import { BasicForm, useForm, FormSchema } from '@/components/Form';
  import { buildUUID } from '@/utils/uuid';
  import { LoadingOutlined } from '@ant-design/icons-vue';
  import { testConnection } from '@/api/tenant';
  import { useMessage } from '@/hooks/web/useMessage';

  interface State {
    dataForm: any;
    configOptions: any[];
    dbType: string;
    testLoading: boolean;
  }

  const state = reactive<State>({
    dataForm: {
      id: '',
    },
    configOptions: [],
    dbType: '',
    testLoading: false,
  });

  const emit = defineEmits(['register', 'change']);
  const { testLoading, dbType } = toRefs(state);
  const { createMessage } = useMessage();
  const schemas: FormSchema[] = [
    {
      field: 'configType',
      label: '连接类型',
      component: 'Select',
      componentProps: { placeholder: '请选择连接类型' },
      rules: [{ required: true, trigger: 'change', message: '请选择连接类型', type: 'number' }],
    },
    {
      field: 'fullName',
      label: '连接名称',
      component: 'Input',
      componentProps: { placeholder: '请输入连接名称' },
      rules: [{ required: true, trigger: 'blur', message: '连接名称不能为空' }],
    },
    {
      field: 'host',
      label: '主机地址',
      component: 'Input',
      componentProps: { placeholder: '请输入主机地址' },
      rules: [{ required: true, trigger: 'blur', message: '主机地址不能为空' }],
    },
    {
      field: 'port',
      label: '端口',
      component: 'Input',
      componentProps: { placeholder: '请输入端口' },
      rules: [{ required: true, trigger: 'blur', message: '端口不能为空' }],
    },
    {
      field: 'userName',
      label: '用户',
      component: 'Input',
      componentProps: { placeholder: '请输入用户' },
      rules: [{ required: true, trigger: 'blur', message: '用户不能为空' }],
    },
    {
      field: 'password',
      label: '密码',
      component: 'InputPassword',
      componentProps: { placeholder: '请输入密码' },
      rules: [{ required: true, trigger: 'blur', message: '密码不能为空' }],
    },
    {
      ifShow: () => state.dbType !== 'DM' && state.dbType !== 'Oracle',
      field: 'serviceName',
      label: '库名',
      component: 'Input',
      componentProps: { placeholder: '请输入库名' },
      rules: [{ required: true, trigger: 'blur', message: '库名不能为空' }],
    },
    {
      field: 'connectionStr',
      label: '自定义URL',
      component: 'Input',
      slot: 'connectionStr',
    },
    {
      ifShow: () => state.dbType !== 'MySQL' && state.dbType !== 'SQLServer' && state.dbType !== 'PostgreSQL',
      field: 'dbSchema',
      label: '模式名',
      component: 'Input',
      slot: 'dbSchema',
    },
  ];
  const [registerForm, { setFieldsValue, resetFields, validate, updateSchema }] = useForm({
    labelWidth: 80,
    schemas: schemas,
  });
  const [registerModal, { closeModal }] = useModalInner(init);

  const getTitle = computed(() => (!state.dataForm.id ? '新建' : '编辑'));

  function init(data) {
    resetFields();
    state.dataForm.id = data.id || '';
    state.configOptions = data.configureList || [];
    state.dbType = data.dbType;
    updateSchema([{ field: 'configType', componentProps: { options: state.configOptions } }]);
    if (state.dataForm.id) {
      setFieldsValue(data.record || {});
    } else {
      if (data.port) setFieldsValue({ port: data.port });
    }
  }
  async function handleSubmit() {
    const values = await validate();
    if (!values) return;
    let query = { ...values };
    if (!query.id) query.id = buildUUID();
    emit('change', query);
    closeModal();
  }
  async function test() {
    const values = await validate();
    if (!values) return;
    state.testLoading = true;
    values.oracleExtend = !!values.oracleExtend;
    const query = {
      ...values,
      dbType: state.dbType,
    };
    testConnection(query)
      .then(res => {
        createMessage.success(res.msg);
        state.testLoading = false;
      })
      .catch(() => {
        state.testLoading = false;
      });
  }
</script>

<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" :title="getTitle" showOkBtn @ok="handleSubmit">
    <BasicForm @register="registerForm" class="!px-30px">
      <template #config>
        <div>
          <BasicTable @register="registerTable" :data-source="state.configList" class="!mb-20px !h-200px">
            <template #bodyCell="{ column, record, index }">
              <template v-if="column.key === 'action'">
                <TableAction :actions="getTableActions(record, index)" />
              </template>
            </template>
          </BasicTable>
          <div class="table-add-action" @click="addOrUpdateHandle">
            <a-button type="link"><plus-outlined />新建</a-button>
          </div>
        </div>
      </template>
    </BasicForm>
    <ExtraFormModal @register="registerExtraForm" @change="onConfigChange" />
  </BasicPopup>
</template>
<script lang="ts" setup>
  import { computed, reactive } from 'vue';
  import { BasicPopup, usePopupInner } from '@/components/Popup';
  import { BasicForm, useForm, FormSchema } from '@/components/Form';
  import { createTenant, updateTenant, getInfo } from '@/api/tenant';
  import { useMessage } from '@/hooks/web/useMessage';
  import { useModal } from '@/components/Modal';
  import ExtraFormModal from './components/ExtraFormModal.vue';
  import { BasicTable, useTable, BasicColumn, TableAction, ActionItem } from '@/components/Table';
  import { PlusOutlined } from '@ant-design/icons-vue';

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

  const emit = defineEmits(['register', 'reload']);
  const { createMessage } = useMessage();
  const [registerExtraForm, { openModal: openFormModal }] = useModal();
  const dbTypeList = [
    { fullName: 'MySQL', id: 'MySQL' },
    { fullName: 'SQLServer', id: 'SQLServer' },
    { fullName: 'Oracle', id: 'Oracle' },
    { fullName: 'DM', id: 'DM' },
    { fullName: 'KingbaseES', id: 'KingbaseES' },
    { fullName: 'PostgreSQL', id: 'PostgreSQL' },
  ];
  const unitNatureList = [
    { fullName: '个体户', id: 0 },
    { fullName: '合伙企业', id: 1 },
    { fullName: '集体企业', id: 2 },
    { fullName: '私营企业', id: 3 },
    { fullName: '国有企业', id: 4 },
  ];
  const schemas: FormSchema[] = [
    {
      field: 'groupTitleField1',
      label: '',
      component: 'GroupTitle',
      componentProps: { content: '账户信息' },
      colProps: { sm: 24, span: 24 },
    },
    {
      field: 'fullName',
      label: '租户名称',
      component: 'Input',
      componentProps: { placeholder: '请输入租户名称' },
      rules: [{ required: true, trigger: 'blur', message: '租户名称不能为空' }],
    },
    {
      field: 'enCode',
      label: '租户号',
      component: 'Input',
      componentProps: { placeholder: '请输入租户号' },
      rules: [
        { required: true, trigger: 'blur', message: '租户号不能为空' },
        {
          pattern: /^[a-z0-9]+$/,
          message: '只能输入数字和小写英文字母',
          trigger: 'blur',
        },
      ],
    },
    {
      field: 'effectiveTime',
      label: '有效期',
      component: 'DateRange',
      componentProps: {
        placeholder: ['请选择起始时间', '请选择过期时间'],
        format: 'YYYY-MM-DD HH:mm:ss',
      },
      rules: [{ required: true, trigger: 'blur', message: '请选择有效期' }],
    },
    {
      field: 'domainName',
      label: '域名',
      component: 'Input',
      componentProps: { placeholder: '租户号+后台配置的域名生成', disabled: true },
    },
    {
      field: 'accountNum',
      label: '账号额度',
      component: 'InputNumber',
      defaultValue: 0,
      componentProps: { placeholder: '请输入账号额度', min: 0, onBlur: onAccountNumChange },
    },
    {
      field: 'type',
      label: '类型',
      component: 'Radio',
      defaultValue: 0,
      componentProps: {
        options: [
          { fullName: '库隔离', id: 0 },
          { fullName: 'ID隔离', id: 1 },
          { fullName: '连接隔离', id: 2 },
        ],
      },
    },
    {
      ifShow: ({ values }) => values.type === 2,
      field: 'dbType',
      label: '连接驱动',
      component: 'Select',
      defaultValue: 'MySQL',
      componentProps: {
        placeholder: '请选择连接驱动',
        options: dbTypeList,
        showSearch: true,
        onChange: onDataSchemaChange,
      },
      rules: [{ required: true, trigger: 'change', message: '请选择连接驱动' }],
    },
    {
      ifShow: ({ values }) => values.type === 2,
      field: 'config',
      label: '连接配置',
      component: 'Input',
      slot: 'config',
      colProps: { sm: 24, span: 24 },
    },
    {
      field: 'groupTitleField2',
      label: '',
      component: 'GroupTitle',
      componentProps: { content: '单位信息' },
      colProps: { sm: 24, span: 24 },
    },
    {
      field: 'unitInfoJson.unitShortName',
      label: '单位简称',
      component: 'Input',
      componentProps: { placeholder: '请输入单位简称' },
    },
    {
      field: 'unitInfoJson.unitCreditCode',
      label: '信用代码',
      component: 'Input',
      componentProps: { placeholder: '请输入信用代码' },
    },
    {
      field: 'unitInfoJson.unitNature',
      label: '单位性质',
      component: 'Select',
      componentProps: { placeholder: '请选择单位性质', options: unitNatureList, showSearch: true },
    },
    {
      field: 'unitInfoJson.unitAddress',
      label: '详细地址',
      component: 'Textarea',
      componentProps: { rows: 3, placeholder: '请输入详细地址' },
      colProps: { sm: 24, span: 24 },
    },
    {
      field: 'unitInfoJson.unitDescription',
      label: '单位简介',
      component: 'Textarea',
      componentProps: { rows: 3, placeholder: '请输入单位简介' },
      colProps: { sm: 24, span: 24 },
    },
    {
      field: 'groupTitleField3',
      label: '',
      component: 'GroupTitle',
      componentProps: { content: '联系人信息' },
      colProps: { sm: 24, span: 24 },
    },
    {
      field: 'userInfoJson.contacts',
      label: '联系人',
      component: 'Input',
      componentProps: { placeholder: '请输入联系人' },
    },
    {
      field: 'userInfoJson.contactPhone',
      label: '联系电话',
      component: 'Input',
      componentProps: { placeholder: '请输入联系电话' },
      rules: [
        {
          pattern: /^1[3456789]\d{9}$|^0\d{2,3}-?\d{7,8}$/,
          message: '请输入正确的联系电话',
          trigger: 'blur',
        },
      ],
    },
    {
      field: 'userInfoJson.contactEmail',
      label: '联系邮箱',
      component: 'Input',
      componentProps: { placeholder: '请输入联系邮箱' },
      rules: [
        {
          pattern: /^[a-z0-9]+([._\\-]*[a-z0-9])*@([a-z0-9]+[-a-z0-9]*[a-z0-9]+.){1,63}[a-z0-9]+$/,
          message: '请输入正确的联系邮箱',
          trigger: 'blur',
        },
      ],
    },
    {
      field: 'groupTitleField4',
      label: '',
      component: 'GroupTitle',
      componentProps: { content: '其他信息' },
      colProps: { sm: 24, span: 24 },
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
  ];
  const [registerForm, { setFieldsValue, getFieldsValue, resetFields, validate, updateSchema }] = useForm({
    baseColProps: { sm: 12, xs: 24 },
    labelWidth: 90,
    schemas: schemas,
    fieldMapToTime: [['effectiveTime', ['startTime', 'endTime']]],
  });
  const [registerPopup, { changeLoading, closePopup, changeOkLoading }] = usePopupInner(init);
  const configureList = [
    { fullName: '主数据库', id: 0 },
    { fullName: '从数据库', id: 1 },
  ];

  const columns: BasicColumn[] = [
    {
      title: '连接类型',
      dataIndex: 'configType',
      width: 120,
      align: 'center',
      customRender: ({ record }) => (record.configType == 1 ? '从数据库' : '主数据库'),
    },
    { title: '连接名称', dataIndex: 'fullName', width: 120, align: 'center' },
    { title: '主机地址', dataIndex: 'host', width: 160, align: 'center' },
    { title: '端口', dataIndex: 'port', width: 80, align: 'center' },
  ];
  const [registerTable] = useTable({
    columns,
    useSearchForm: false,
    showTableSetting: false,
    pagination: false,
    isCanResizeParent: true,
    showIndexColumn: false,
    actionColumn: {
      width: 100,
      title: '操作',
      dataIndex: 'action',
    },
  });

  const getTitle = computed(() => (!state.dataForm.id ? '新建' : '编辑'));

  function init(data) {
    resetFields();
    state.dataForm.id = data.id || '';
    state.configList = [];
    state.port = '3306';
    if (state.dataForm.id) {
      changeLoading(true);
      getInfo(state.dataForm.id).then(res => {
        changeLoading(false);
        state.dataForm = JSON.parse(JSON.stringify(res.data));
        state.dataForm.effectiveTime = [state.dataForm.startTime, state.dataForm.endTime];
        setFieldsValue(state.dataForm);
        state.configList = state.dataForm.linkList || [];
        onDataSchemaChange(state.dataForm.dbType, false);
      });
    }
    updateSchema([
      { field: 'dataSchema', componentProps: { disabled: !!state.dataForm.id } },
      { field: 'enCode', componentProps: { disabled: !!state.dataForm.id } },
      { field: 'type', componentProps: { disabled: !!state.dataForm.id } },
    ]);
  }
  async function handleSubmit() {
    const values = await validate();
    if (!values) return;
    state.configList = state.configList.map(o => ({
      ...o,
      port: Number(o.port),
      dbType: values.dbType,
    }));
    const list = state.configList.filter(o => o.configType == 0);
    if (!list.length && !!values.dataSchema) return createMessage.error('连接配置未配置【主数据库】');
    changeOkLoading(true);
    const query = {
      ...values,
      unitInfoJson: {},
      userInfoJson: {},
      ...getFieldsValue(),
      id: state.dataForm.id,
      linkList: state.configList,
    };
    const formMethod = state.dataForm.id ? updateTenant : createTenant;
    formMethod(query)
      .then(res => {
        createMessage.success(res.msg);
        changeOkLoading(false);
        closePopup();
        emit('reload');
      })
      .catch(() => {
        changeOkLoading(false);
      });
  }
  function getTableActions(record, index): ActionItem[] {
    return [
      {
        label: '编辑',
        onClick: addOrUpdateHandle.bind(null, record),
      },
      {
        label: '删除',
        color: 'error',
        modelConfirm: {
          onOk: handleDelete.bind(null, index),
        },
      },
    ];
  }
  function addOrUpdateHandle(record?) {
    const values = getFieldsValue();
    if (!values.dbType) return createMessage.warning('请先选择数据驱动');
    openFormModal(true, {
      id: record?.id || '',
      configureList,
      dbType: values.dbType,
      port: state.port,
      record: record,
    });
  }
  function handleDelete(index) {
    state.configList.splice(index, 1);
  }
  function onDataSchemaChange(val, clearList = true) {
    if (clearList) state.configList = [];
    if (val === 'SQLServer') state.port = '1433';
    if (val === 'MySQL') state.port = '3306';
    if (val === 'Oracle') state.port = '1521';
    if (val === 'DM') state.port = '5236';
    if (val === 'KingbaseES') state.port = '54321';
    if (val === 'PostgreSQL') state.port = '5432';
  }
  function onConfigChange(data) {
    const index = state.configList.findIndex(o => o.id === data.id);
    if (index == -1) return state.configList.push(data);
    state.configList[index] = data;
  }
  function onAccountNumChange(e) {
    if (!e.target.value) setFieldsValue({ accountNum: 0 });
  }
</script>
<style lang="less" scoped>
  .table-add-action {
    margin-top: 10px;
    border: 1px dashed @border-color-base;
    text-align: center;
    cursor: pointer;
  }
</style>

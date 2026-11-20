<template>
  <div class="app-main">
    <topHeader></topHeader>
    <div class="kingcmaioa-layout-content">
      <div class="kingcmaioa-content-wrapper">
        <div class="kingcmaioa-content-wrapper-center">
          <div class="kingcmaioa-content-wrapper-content">
            <BasicTable @register="registerTable">
              <template #tableTitle>
                <a-button type="primary" @click="addOrUpdateHandle()"> <plus-outlined />新建 </a-button>
              </template>
              <template #bodyCell="{ column, record }">
                <template v-if="column.key === 'enabledMark'">
                  <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">
                    {{ record.enabledMark == 1 ? '启用' : '禁用' }}
                  </a-tag>
                </template>
                <template v-if="column.key === 'action'">
                  <TableAction :actions="getTableActions(record)" :dropDownActions="getDropDownActions(record)" />
                </template>
              </template>
            </BasicTable>
          </div>
        </div>
        <Form @register="registerForm" @reload="reloadTable" />
        <MenuManageModal @register="registerMenuManagePopup" />
      </div>
      <AdminModal @register="registerAdminModal" />
      <ResetPwdModal @register="registerResetPwdModal" />
    </div>
  </div>
</template>
<script lang="ts" setup>
  import { useMessage } from '@/hooks/web/useMessage';
  import { useI18n } from '@/hooks/web/useI18n';
  import { useModal } from '@/components/Modal';
  import { usePopup } from '@/components/Popup';
  import { BasicTable, useTable, BasicColumn, TableAction, ActionItem } from '@/components/Table';
  import { getList, delTenant } from '@/api/tenant';
  import Form from './Form.vue';
  import AdminModal from './components/AdminModal.vue';
  import ResetPwdModal from './components/ResetPwdModal.vue';
  import MenuManageModal from './components/MenuManagePopup.vue';
  import topHeader from '../../layouts/header/header.vue';
  import { PlusOutlined } from '@ant-design/icons-vue';
  import dayjs from 'dayjs';

  const { createMessage, createConfirm } = useMessage();
  const { t } = useI18n();
  const [registerForm, { openPopup: openFormPopup }] = usePopup();
  const [registerAdminModal, { openModal: openAdminModal }] = useModal();
  const [registerResetPwdModal, { openModal: openResetPwdModal }] = useModal();
  const [registerMenuManagePopup, { openPopup: openMenuManagePopup }] = usePopup();
  const columns: BasicColumn[] = [
    { title: '租户名称', dataIndex: 'fullName', width: 180 },
    { title: '租户号', dataIndex: 'enCode', width: 180 },
    { title: '域名', dataIndex: 'domainName', width: 180 },
    {
      title: '类型',
      dataIndex: 'type',
      width: 180,
      customRender: ({ record }) => (record.type == 1 ? 'ID隔离' : record.type == 2 ? '连接隔离' : '库隔离'),
    },
    { title: '起始时间', dataIndex: 'startTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
    { title: '过期时间', dataIndex: 'endTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
    { title: '创建时间', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
    {
      title: '最后修改时间',
      dataIndex: 'lastModifyTime',
      width: 150,
      format: 'date|YYYY-MM-DD HH:mm:ss',
    },
    { title: '排序', dataIndex: 'sortCode', width: 70, align: 'center' },
    { title: '状态', dataIndex: 'enabledMark', width: 70, align: 'center' },
  ];
  const [registerTable, { reload: reloadTable }] = useTable({
    api: getList,
    columns,
    useSearchForm: true,
    formConfig: {
      schemas: [
        {
          field: 'keyword',
          label: '关键词',
          component: 'Input',
          componentProps: {
            placeholder: '请输入关键词查询',
            submitOnPressEnter: true,
          },
        },
        {
          field: 'type',
          label: '类型',
          component: 'Select',
          componentProps: {
            placeholder: '请选择类型',
            options: [
              { fullName: '库隔离', id: 0 },
              { fullName: 'ID隔离', id: 1 },
              { fullName: '连接隔离', id: 2 },
            ],
          },
        },
        {
          field: 'enabledMark',
          label: '状态',
          component: 'Select',
          componentProps: {
            placeholder: '请选择状态',
            options: [
              { fullName: '启用', id: 1 },
              { fullName: '禁用', id: 0 },
            ],
          },
        },
        {
          field: 'pickerVal',
          label: '起始时间',
          component: 'DateRange',
          componentProps: {
            format: 'YYYY-MM-DD HH:mm:ss',
            showTime: {
              defaultValue: [dayjs('00:00:00', 'HH:mm:ss'), dayjs('23:59:59', 'HH:mm:ss')],
            },
            placeholder: ['开始时间', '结束时间'],
          },
        },
        {
          field: 'pickerVal1',
          label: '过期时间',
          component: 'DateRange',
          componentProps: {
            format: 'YYYY-MM-DD HH:mm:ss',
            showTime: {
              defaultValue: [dayjs('00:00:00', 'HH:mm:ss'), dayjs('23:59:59', 'HH:mm:ss')],
            },
            placeholder: ['开始时间', '结束时间'],
          },
        },
      ],
      fieldMapToTime: [
        ['pickerVal', ['startTime', 'endTime']],
        ['pickerVal1', ['expiresStartTime', 'expiresEndTime']],
      ],
    },
    actionColumn: {
      width: 150,
      title: '操作',
      dataIndex: 'action',
    },
  });

  function getTableActions(record): ActionItem[] {
    return [
      {
        label: '编辑',
        onClick: addOrUpdateHandle.bind(null, record.id, record.webType),
      },
      {
        label: '删除',
        color: 'error',
        onClick: handleDelete.bind(null, record.id),
      },
    ];
  }
  function getDropDownActions(record): ActionItem[] {
    return [
      {
        label: '菜单管理',
        onClick: handleShowMenuManage.bind(null, record.id),
      },
      {
        label: '重置密码',
        onClick: handleShowResetPwd.bind(null, record.id),
      },
      {
        label: '管理员维护',
        onClick: handleShowAdminModal.bind(null, record.id),
      },
    ];
  }
  function handleShowMenuManage(id) {
    openMenuManagePopup(true, { id });
  }
  function handleShowResetPwd(id) {
    openResetPwdModal(true, { id });
  }
  function handleShowAdminModal(id) {
    openAdminModal(true, { id });
  }
  function addOrUpdateHandle(id = '') {
    openFormPopup(true, { id });
  }
  function handleDelete(id) {
    createConfirm({
      iconType: 'warning',
      title: t('common.tipTitle'),
      content: '此操作将永久删除该租户， 是否继续?',
      onOk: () => {
        delTenant(id, { isClear: 1 }).then(res => {
          createMessage.success(res.msg);
          reloadTable();
        });
      },
    });
  }
</script>

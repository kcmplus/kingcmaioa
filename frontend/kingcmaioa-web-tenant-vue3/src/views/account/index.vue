<template>
  <div class="app-main app-main-count-manage">
    <topHeader></topHeader>
    <div class="kingcmaioa-layout-content">
      <div class="kingcmaioa-content-wrapper">
        <div class="kingcmaioa-content-wrapper-center">
          <div class="kingcmaioa-content-wrapper-content">
            <PopupHeader title="账号管理" @close="handleBack" />
            <BasicTable @register="registerTable">
              <template #tableTitle>
                <a-button type="primary" @click="addOrUpdateHandle()"> <plus-outlined />新建 </a-button>
              </template>
              <template #bodyCell="{ column, record }">
                <template v-if="column.key === 'enabledMark'">
                  <Tag :color="record.enabledMark == 1 ? 'success' : 'error'">
                    {{ record.enabledMark == 1 ? '启用' : '禁用' }}
                  </Tag>
                </template>
                <template v-if="column.key === 'action'">
                  <TableAction :actions="getTableActions(record)" />
                </template>
              </template>
            </BasicTable>
          </div>
        </div>
      </div>
      <Form @register="registerForm" @reload="reloadTable" />
      <ResetPassword @register="registerResetPassword" @reload="reloadTable" />
    </div>
  </div>
</template>
<script lang="ts" setup>
  import { PageHeader, Tag } from 'ant-design-vue';
  import { useMessage } from '@/hooks/web/useMessage';
  import { useModal } from '@/components/Modal';
  import { BasicTable, useTable, BasicColumn, TableAction, ActionItem } from '@/components/Table';
  import { getList, delAccount } from '@/api/account';
  import Form from './Form.vue';
  import ResetPassword from './ResetPassword.vue';
  import topHeader from '../../layouts/header/header.vue';
  import { useGo } from '@/hooks/web/usePage';
  import { PlusOutlined } from '@ant-design/icons-vue';
  import dayjs from 'dayjs';
  import PopupHeader from '../../components/Popup/src/components/PopupHeader.vue';

  const { createMessage } = useMessage();
  const go = useGo();
  const [registerForm, { openModal: openFormModal }] = useModal();
  const [registerResetPassword, { openModal: openResetPasswordModal }] = useModal();
  const columns: BasicColumn[] = [
    { title: '账号', dataIndex: 'account', width: 200 },
    { title: '姓名', dataIndex: 'realName', width: 200 },
    { title: '手机号码', dataIndex: 'mobilePhone', width: 200 },
    {
      title: '性别',
      dataIndex: 'gender',
      width: 100,
      customRender: ({ record }) => (record.gender == 1 ? '男' : record.gender == 2 ? '女' : '保密'),
    },
    { title: '说明', dataIndex: 'description', width: 250 },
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
          label: '创建时间',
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
          label: '最后修改时间',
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
        ['pickerVal1', ['lastModifyStartTime', 'lastModifyEndTime']],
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
        onClick: addOrUpdateHandle.bind(null, record.id),
      },
      {
        label: '删除',
        color: 'error',
        modelConfirm: {
          onOk: handleDelete.bind(null, record.id),
        },
      },
      {
        label: '重置密码',
        onClick: handleResetPassword.bind(null, record.id),
      },
    ];
  }
  function addOrUpdateHandle(id = '') {
    openFormModal(true, { id });
  }
  function handleDelete(id) {
    delAccount(id).then(res => {
      createMessage.success(res.msg);
      reloadTable();
    });
  }
  function handleResetPassword(id) {
    openResetPasswordModal(true, { id });
  }
  function handleBack() {
    go('/tenant');
  }
</script>
<style scoped lang="less">
  .app-main-count-manage {
    .kingcmaioa-content-wrapper-content {
      background: @component-background;
      .kingcmaioa-basic-table-form-container {
        :deep(.ant-form) {
          margin-bottom: unset !important;
        }
      }
    }
  }
</style>

<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { formatToDate, formatToDateTime } from '@kingcmaioa/utils';

import { Grid as VxeGrid } from 'vxe-table';

import { getInfo } from '#/api/systemData/openApi';
import { dataTypeOptions } from '#/views/dataCenter/dataset/helper';

interface State {
  loading: boolean;
  dataForm: any;
}

const state = reactive<State>({
  loading: false,
  dataForm: {},
});
const { dataForm, loading } = toRefs(state);
const [registerPopup, { changeLoading }] = usePopupInner(init);
const interfaceColumns: any = [
  { type: 'expand', width: 50, align: 'center', slots: { content: 'expandedRowRender' } },
  { type: 'seq', title: '序号', width: 50, align: 'center' },
  { title: '已绑定接口名称', field: 'fullName', width: 250 },
  { title: '接口分类', field: 'interfaceType', width: 100, slots: { default: 'interfaceType' } },
  { title: '接口路径', field: 'interfaceUrl', minWidth: 250 },
];
const paramColumns = [
  { title: '参数名称', field: 'field', minWidth: 150 },
  { title: '参数类型', field: 'dataType', width: 150, slots: { default: 'dataType' } },
  { title: '默认值', field: 'defaultValue', width: 150 },
];

function init(data) {
  if (data.id) {
    changeLoading(true);
    state.loading = true;
    getInfo(data.id).then((res) => {
      const data = res.data;
      handletransformList(data.list);
      state.dataForm = data;
      changeLoading(false);
      state.loading = false;
    });
  }
}
function handletransformList(data) {
  if (!data?.length) return;
  return data.map((item) => {
    if (item.parameterJson) item.paramList = JSON.parse(item.parameterJson);
    return item;
  });
}
</script>
<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" :title="dataForm.appName" destroy-on-close>
    <a-form class="!mx-[20px]" :colon="false" :model="dataForm" :label-col="{ style: { width: '120px' } }">
      <KingcmaioaGroupTitle content="基础信息" :bordered="false" />
      <a-row :gutter="20">
        <a-col :span="12">
          <a-form-item label="接口路径" name="appId">
            <p>{{ dataForm.appId ? `openapi/${dataForm.appId}` : '' }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="使用期限" name="usefulLife">
            <p>{{ formatToDate(dataForm.usefulLife) }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="开放方式" name="verifySignature">
            <p>{{ dataForm.verifySignature == 1 ? 'AppSecret' : '公有' }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="创建人" name="creatorUser">
            <p>{{ dataForm.creatorUser }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="状态" name="createdTime">
            <a-tag v-show="!loading" :color="dataForm.enabledMark == 1 ? 'success' : 'error'">{{ dataForm.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="创建时间" name="creatorTime">
            <p>{{ formatToDateTime(dataForm.creatorTime) }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="白名单" name="whiteList">
            <p>{{ dataForm.whiteList }}</p>
          </a-form-item>
        </a-col>
      </a-row>
      <KingcmaioaGroupTitle content="绑定接口" :bordered="false" />
      <VxeGrid :data="dataForm.list" :columns="interfaceColumns" border="inner">
        <template #expandedRowRender="{ row }">
          <VxeGrid :columns="paramColumns" :data="row.paramList" border="inner" :min-height="0">
            <template #dataType="{ row: subRow }">
              {{ dataTypeOptions.find((o) => o.id == subRow?.dataType)?.fullName || '' }}
            </template>
          </VxeGrid>
        </template>
        <template #interfaceType="{ row }">
          {{ row.interfaceType == 1 ? '数据服务' : '数据集' }}
        </template>
      </VxeGrid>
    </a-form>
  </BasicPopup>
</template>

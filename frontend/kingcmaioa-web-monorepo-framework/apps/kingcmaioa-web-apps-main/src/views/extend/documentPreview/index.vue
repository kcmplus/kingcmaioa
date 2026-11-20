<script lang="ts" setup>
import { computed, nextTick, reactive, ref, toRefs } from 'vue';

import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { getDocumentPreviewList } from '#/api/extend/documentPreview';
import { $t } from '#/locales';

import Preview from './Preview.vue';

defineOptions({ name: 'ExtendDocumentPreview' });

interface State {
  activeKey: string;
  keyword: string;
}

const filePreviewRef = ref<any>(null);
const state = reactive<State>({
  activeKey: 'localPreview',
  keyword: '',
});
const { activeKey } = toRefs(state);

const getSearchInfo = computed(() => ({ keyword: state.keyword }));

const [registerForm] = useForm({
  baseColProps: { span: 6 },
  showActionButtonGroup: true,
  showAdvancedButton: true,
  compact: true,
  schemas: [
    {
      field: 'keyword',
      label: $t('common.keyword'),
      component: 'Input',
      componentProps: {
        placeholder: $t('common.enterKeyword'),
        submitOnPressEnter: true,
      },
    },
  ],
});

const [registerTable, { reload }] = useVxeTable({
  api: getDocumentPreviewList,
  columns: [
    { title: '文件名称', dataIndex: 'fileName', minWidth: 200, slots: { default: 'fileName' } },
    { title: '文件类型', dataIndex: 'fileType', width: 150 },
    { title: '文件大小', dataIndex: 'fileSize', width: 150 },
  ],
  pagination: false,
  showTableSetting: false,
});

function handleSubmit(values) {
  state.keyword = values?.keyword || '';
  handleSearch();
}
function handleReset() {
  state.keyword = '';
  handleSearch();
}
function handleSearch() {
  nextTick(() => {
    reload();
  });
}
function handleView(id, name) {
  const data = {
    id,
    name,
    type: state.activeKey,
  };
  filePreviewRef.value?.init(data);
}
</script>
<template>
  <div class="kingcmaioa-content-wrapper documentPreview-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-search-box">
        <BasicForm class="search-form" @register="registerForm" @submit="handleSubmit" @reset="handleReset" />
      </div>
      <div class="kingcmaioa-content-wrapper-content bg-white">
        <a-tabs v-model:active-key="activeKey" class="kingcmaioa-content-wrapper-tabs" destroy-inactive-tab-pane>
          <a-tab-pane key="localPreview" tab="本地预览" />
          <a-tab-pane key="yozoOnlinePreview" tab="在线预览" />
        </a-tabs>
        <div class="p-[10px]">
          <a-alert message="本地预览支持doc/docx/xls/xlsx/ppt/pptx/pdf等办公文档。" type="warning" show-icon v-if="activeKey === 'localPreview'" />
          <a-alert message="免责声明：永中文档预览组件不属于KINGCMAIOA产品，只用于介绍第三方组件如何在《智能oa工作台》中使用。" type="warning" show-icon v-else />
        </div>
        <BasicVxeTable @register="registerTable" :search-info="getSearchInfo">
          <template #fileName="{ record }">
            <p class="link-text" @click="handleView(record.fileId, record.fileName)">{{ record.fileName }}</p>
          </template>
        </BasicVxeTable>
      </div>
    </div>
    <Preview ref="filePreviewRef" />
  </div>
</template>

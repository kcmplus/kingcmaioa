<script lang="ts" setup>
import type { ActionItem } from '@kingcmaioa/ui/vxeTable';

import { computed, nextTick, onMounted, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { usePopup } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';
import { toFileSize } from '@kingcmaioa/utils';

import { DownOutlined } from '@ant-design/icons-vue';

import { delAiDocument, getAiDocumentList } from '#/api/aiCenter/aiDocument';
import { $t } from '#/locales';

import Form from './Form.vue';
import RenameForm from './RenameForm.vue';
import StudyPopup from './StudyPopup.vue';

interface State {
  keyword: string;
  searchState: string;
}

const props = defineProps(['knowledgeId']);

const typeOptions: any[] = [
  { id: 0, fullName: '本地文档', icon: 'icon-ym icon-ym-btn-add', desc: '上传本地 pdf/doc/docx/txt/md/xls/xlsx/csv/html 等格式文件' },
  { id: 1, fullName: '在线数据', icon: 'icon-ym icon-ym-btn-add', desc: '获取在线网页内容' },
  { id: 2, fullName: '自定义文档', icon: 'icon-ym icon-ym-btn-add', desc: '自定义一个空文档，手动添加内容' },
];
const stateOptions = [
  { value: '', label: '全部' },
  { value: '0', label: '待学习' },
  { value: '1', label: '学习成功' },
  { value: '2', label: '学习失败' },
];
const columns = [
  { title: '文档名称', dataIndex: 'fullName', minWidth: 100 },
  { title: '文档大小', dataIndex: 'fileSize', width: 120, slots: { default: 'fileSize' } },
  { title: '分段', dataIndex: 'num', width: 100 },
  { title: '文档类型', dataIndex: 'type', width: 120, slots: { default: 'type' } },
  { title: '修改时间', dataIndex: 'lastModifyTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '文档状态', dataIndex: 'state', width: 100, slots: { default: 'state' } },
];
const state = reactive<State>({
  keyword: '',
  searchState: '',
});
const { keyword, searchState } = toRefs(state);
const [registerTable, { reload }] = useVxeTable({
  api: getAiDocumentList,
  columns,
  clickToRowSelect: false,
  showTableSetting: false,
  pagination: false,
  actionColumn: {
    width: 110,
    title: '操作',
    dataIndex: 'action',
  },
});
const { createMessage } = useMessage();
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerRenameForm, { openModal: openRenameForm }] = useModal();
const [registerStudyPopup, { openPopup: openStudyPopup }] = usePopup();

const getSearchInfo = computed(() => ({ keyword: state.keyword, state: state.searchState, knowledgeId: props.knowledgeId }));

function getTableActions(record): ActionItem[] {
  return [
    {
      label: '学习',
      onClick: handleStudy.bind(null, record),
    },
  ];
}
function getDropDownActions(record): ActionItem[] {
  return [
    {
      label: '重命名',
      onClick: handleRename.bind(null, record),
    },
    {
      label: $t('common.delText'),
      color: 'error',
      modelConfirm: {
        onOk: handleDelete.bind(null, record.id),
      },
    },
  ];
}
function handleSearch() {
  nextTick(() => reload());
}
function handleStudy(record) {
  const { id, type } = record;
  openStudyPopup(true, { id, type });
}
function handleRename(record) {
  openRenameForm(true, { ...record });
}
function handleAdd({ key }) {
  openFormModal(true, { type: key, knowledgeId: props.knowledgeId });
}
function handleDelete(id) {
  delAiDocument(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function getTypeText(record) {
  const item = typeOptions.find((o) => record.type == o.id);
  return item.fullName || '';
}
onMounted(() => {
  state.searchState = '';
});
</script>

<template>
  <div class="library-document-container">
    <kingcmaioa-group-title content="知识库文档" help-message="未学习的文档数据不会被检索到" />
    <BasicVxeTable @register="registerTable" :search-info="getSearchInfo">
      <template #tableTitle>
        <a-dropdown overlay-class-name="library-add-dropdown">
          <template #overlay>
            <a-menu @click="handleAdd">
              <div v-for="(item, i) in typeOptions" :key="item.id">
                <a-menu-item :key="item.id">
                  <p class="add-title"><i :class="item.icon"></i> {{ item.fullName }}</p>
                  <p class="add-desc">{{ item.desc }}</p>
                </a-menu-item>
                <a-menu-divider v-if="i !== 2" />
              </div>
            </a-menu>
          </template>
          <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add">添加内容<DownOutlined /></a-button>
        </a-dropdown>
      </template>
      <template #toolbarAfter>
        <a-space>
          <a-select class="w-[120px]" v-model:value="searchState" placeholder="请选择" :options="stateOptions" @change="handleSearch" />
          <a-input-search class="w-[200px]" :placeholder="$t('common.enterKeyword')" allow-clear v-model:value="keyword" @search="handleSearch" />
        </a-space>
      </template>
      <template #fileSize="{ record }">{{ toFileSize(record.fileSize) }}</template>
      <template #type="{ record }">{{ getTypeText(record) }}</template>
      <template #state="{ record }">
        <a-tag :color="record.state == 1 ? 'success' : record.state == 2 ? 'error' : ''">
          {{ record.state == 1 ? '学习成功' : record.state == 2 ? '学习失败' : '待学习' }}
        </a-tag>
      </template>
      <template #action="{ record }">
        <TableAction :actions="getTableActions(record)" :drop-down-actions="getDropDownActions(record)" />
      </template>
    </BasicVxeTable>
    <Form @register="registerForm" @reload="reload" @design="handleStudy" />
    <RenameForm @register="registerRenameForm" @reload="reload" />
    <StudyPopup @register="registerStudyPopup" @reload="reload" />
  </div>
</template>
<style lang="scss">
.library-add-dropdown {
  .add-title {
    display: flex;
    align-items: center;
    font-weight: 500;

    i {
      margin-right: 4px;
    }
  }

  .add-desc {
    color: var(--text-color-secondary);
  }
}
</style>

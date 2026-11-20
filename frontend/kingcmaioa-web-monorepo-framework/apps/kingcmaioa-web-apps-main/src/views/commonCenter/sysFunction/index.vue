<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';
import type { BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, onMounted, reactive, ref, unref } from 'vue';

import { BasicLeftTree } from '@kingcmaioa/ui';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { getSysFuncCategoryList, getSysFunctionList } from '#/api/system/variate';
import { $t } from '#/locales';

interface State {
  treeData: any[];
  treeLoading: boolean;
  currentUserId: string;
  currentPosId: any[];
  keyword: string;
}
const leftTreeRef = ref<Nullable<TreeActionType>>(null);

const state = reactive<State>({
  treeData: [],
  treeLoading: false,
  currentUserId: '',
  currentPosId: [],
  keyword: '',
});
const searchInfo = reactive({
  category: '',
});

const columns: BasicColumn[] = [
  { title: '名称', dataIndex: 'field', width: 300 },
  { title: '描述', dataIndex: 'description', minWidth: 200, slots: { default: 'description' } },
];
const [registerTable, { reload, getForm, clearSelectedRowKeys }] = useVxeTable({
  api: getSysFunctionList,
  columns,
  immediate: false,
  useSearchForm: true,
  showOverflow: false,
  formConfig: {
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
  },
  showTableSetting: false,
  pagination: false,
});

const getTreeBindValue = computed(() => ({
  showToolbar: false,
  isCustomSearch: true,
  treeData: state.treeData,
  loading: state.treeLoading,
  showSearch: false,
  extends: false,
  onSelect: handleTreeSelect,
}));

function initTreeData() {
  state.treeLoading = true;
  getSysFuncCategoryList()
    .then((res) => {
      const list = res.data.list || [];
      state.treeData = list.map((item) => {
        return {
          id: item.field,
          fullName: item.description,
        };
      });
      searchInfo.category = state.treeData[0]?.id;
      unref(leftTreeRef)?.setSelectedKeys([state.treeData[0]?.id]);
      clearSelectedRowKeys();
      setTimeout(() => {
        reload();
      }, 100);
      state.treeLoading = false;
    })
    .catch(() => {
      state.treeLoading = false;
    });
}
function handleTreeSelect(id) {
  if (searchInfo.category === id) return;
  searchInfo.category = id;
  getForm().resetFields();
}

onMounted(() => {
  initTreeData();
});
</script>
<template>
  <div class="relative flex h-full flex-col">
    <div class="kingcmaioa-content-wrapper">
      <div class="kingcmaioa-content-wrapper-left !w-[260px]">
        <BasicLeftTree ref="leftTreeRef" v-bind="getTreeBindValue" />
      </div>
      <div class="kingcmaioa-content-wrapper-center">
        <div class="kingcmaioa-content-wrapper-content">
          <BasicVxeTable @register="registerTable" :search-info="searchInfo">
            <template #description="{ record }">
              <div v-html="record.description"></div>
            </template>
          </BasicVxeTable>
        </div>
      </div>
    </div>
  </div>
</template>

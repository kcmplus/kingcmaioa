<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';

import { reactive, ref, toRefs, unref } from 'vue';

import { BasicTree, ScrollContainer } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { DeleteOutlined } from '@ant-design/icons-vue';

import { getInterfaceSelector } from '#/api/systemData/openApi';
import { $t } from '#/locales';

interface State {
  treeData: any[];
  keyword: string;
  selectedData: any[];
}

const emit = defineEmits(['register', 'confirm']);
const treeRef = ref<Nullable<TreeActionType>>(null);
const [registerModal, { changeLoading, closeModal }] = useModalInner(init);
const state = reactive<State>({
  treeData: [],
  keyword: '',
  selectedData: [],
});
const { treeData, selectedData, keyword } = toRefs(state);

function init(data) {
  changeLoading(true);
  state.selectedData = data.list || [];
  state.treeData = [];
  state.keyword = '';
  initData();
}
function initData() {
  getInterfaceSelector().then((res) => {
    state.treeData = res.data.list;
    handleSearch('');
    changeLoading(false);
  });
}
function handleSelect(keys) {
  if (!keys.length) return;
  const data = getTree().getSelectedNode(keys[0]);
  if (data?.hasChildren) return;
  const boo = selectedData.value.some((o) => o.id === data?.id);
  if (boo) return;
  selectedData.value.push(data);
}
function handleSearch(value) {
  getTree().setSearchValue(value);
}
function getTree() {
  const tree = unref(treeRef);
  if (!tree) throw new Error('tree is null!');
  return tree;
}
function removeAll() {
  state.selectedData = [];
}
function removeData(index: number) {
  state.selectedData.splice(index, 1);
}
function handleSubmit() {
  const ids = state.selectedData.map((o) => o.id);
  emit('confirm', ids.join(','), state.selectedData);
  closeModal();
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="选择接口" :width="800" @ok="handleSubmit" class="transfer-modal">
    <div class="transfer__body">
      <div class="transfer-pane left-pane">
        <div class="transfer-pane__tool">
          <a-input-search :placeholder="$t('common.enterKeyword')" allow-clear v-model:value="keyword" @search="handleSearch" />
        </div>
        <div class="transfer-pane__body transfer-pane__body-tab">
          <BasicTree class="tree-main" :tree-data="treeData" @select="handleSelect" ref="treeRef" default-expand-all />
        </div>
      </div>
      <div class="transfer-pane right-pane">
        <div class="transfer-pane__tool">
          <span>{{ $t('component.kingcmaioa.common.selected') }}</span>
          <span class="remove-all-btn" @click="removeAll">清空列表</span>
        </div>
        <div class="transfer-pane__body">
          <ScrollContainer>
            <div v-for="(item, i) in selectedData" :key="i" class="selected-item">
              <div class="selected-item-text">
                <p class="name">{{ item.fullName }}</p>
              </div>
              <DeleteOutlined class="delete-btn" @click="removeData(i)" />
            </div>
            <kingcmaioa-empty v-if="!selectedData?.length" />
          </ScrollContainer>
        </div>
      </div>
    </div>
  </BasicModal>
</template>

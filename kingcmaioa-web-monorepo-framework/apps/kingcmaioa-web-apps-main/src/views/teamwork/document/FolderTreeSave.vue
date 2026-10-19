<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';

import { nextTick, reactive, ref, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicTree } from '@kingcmaioa/ui';
import { BasicModal, useModal, useModalInner } from '@kingcmaioa/ui/modal';

import { getFolderTree } from '#/api/teamwork/document';
import folderImg from '#/assets/images/document/folder.png';

import Form from './Form.vue';

interface State {
  treeData: any[];
  loading: boolean;
  toId: string;
  treeKey: number;
  type: string;
}

const emit = defineEmits(['register', 'reload', 'addFolder', 'uploadTo']);
const { createMessage } = useMessage();
const [registerFormModal, { openModal: openFormModal }] = useModal();
const [registerModal, { closeModal }] = useModalInner(init);
const state = reactive<State>({
  treeData: [],
  loading: false,
  toId: '',
  treeKey: Date.now(),
  type: '',
});
const { treeData, loading, treeKey } = toRefs(state);
const folderTreeRef = ref<Nullable<TreeActionType>>(null);

function init(data) {
  state.toId = '';
  state.type = data.type;
  initFolderTree();
}
function initFolderTree(id?: string) {
  state.loading = true;
  state.treeKey = Date.now();
  getFolderTree({ type: state.type }).then((res) => {
    state.treeData = res.data?.list && res.data.list.filter((item) => item.id != -1);
    state.loading = false;
    if (!id) return;
    nextTick(() => {
      unref(folderTreeRef)?.setSelectedKeys([id]);
      state.toId = id;
    });
  });
}
function handleSelect(keys) {
  if (!keys.length) return (state.toId = '');
  if (state.toId == keys[0]) return;
  state.toId = keys[0];
}
function addFolder() {
  openFormModal(true, { parentId: state.toId, id: '' });
}
// 上传文件
function uploadFile() {
  if (!state.toId) return createMessage.warning('请先选择文件夹');
  emit('uploadTo', state.toId);
  closeModal();
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="文件存储位置" :width="450" @ok="uploadFile" class="kingcmaioa-treeSave-modal" ok-text="上传文件到此">
    <template #insertFooter>
      <div class="float-left" v-if="state.toId">
        <a-button pre-icon="icon-ym icon-ym-add-folder" @click="addFolder">新建文件夹</a-button>
      </div>
    </template>
    <div class="h-[350px]">
      <BasicTree class="tree-main" :tree-data="treeData" default-expand-all @select="handleSelect" :loading="loading" :key="treeKey" ref="folderTreeRef">
        <template #title="{ fullName }"><img :src="folderImg" class="mr-[6px] h-[16px] w-[16px]" />{{ fullName }}</template>
      </BasicTree>
    </div>
  </BasicModal>
  <Form @register="registerFormModal" @reload="initFolderTree" />
</template>
<style lang="scss">
.kingcmaioa-treeSave-modal {
  .ant-modal-body {
    & > .scrollbar {
      padding: 20px !important;
    }
  }
}
</style>

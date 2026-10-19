<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';

import { nextTick, reactive, ref, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicTree } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { copyTo, getFolderTree, moveTo } from '#/api/teamwork/document';
import folderImg from '#/assets/images/document/folder.png';

interface State {
  treeData: any[];
  loading: boolean;
  ids: string;
  toId: string;
  type: string;
}

const emit = defineEmits(['register', 'reload']);
const { createMessage } = useMessage();
const [registerModal, { changeOkLoading, closeModal }] = useModalInner(init);
const treeRef = ref<Nullable<TreeActionType>>(null);
const state = reactive<State>({
  treeData: [],
  loading: false,
  ids: '',
  toId: '',
  type: 'move',
});
const { treeData, loading } = toRefs(state);

function init(data) {
  state.ids = data.ids;
  state.toId = data.parentId == '0' ? '' : data.parentId;
  state.type = data.type;
  state.loading = true;
  const parameter = {
    id: state.toId,
    ids: state.type === 'copy' ? [] : state.ids,
    type: data.activeKey,
  };
  getFolderTree(parameter).then((res) => {
    state.treeData = res.data.list;
    state.loading = false;
    nextTick(() => {
      getTree().setSelectedKeys([state.toId]);
    });
  });
}

function dynamicName() {
  if (state.type === 'move') return ['移动', '移动到此'];
  if (state.type === 'copy') return ['复制', '复制到此'];
  return ['移动', '移动到此'];
}

function getTree() {
  const tree = unref(treeRef);
  if (!tree) throw new Error('tree is null!');
  return tree;
}
function handleSelect(keys) {
  if (!keys.length) return (state.toId = '');
  if (state.toId == keys[0]) return;
  state.toId = keys[0];
}
function handleSubmit() {
  const toId = state.toId == '-1' ? '0' : state.toId;
  if (!toId) return createMessage.warning('请选择移动目录');
  changeOkLoading(true);
  const method = state.type === 'move' ? moveTo : copyTo;
  method(toId, state.ids)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      closeModal();
      emit('reload');
    })
    .catch(() => {
      changeOkLoading(false);
    });
}
</script>
<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    :title="dynamicName()[0]"
    :width="450"
    @ok="handleSubmit"
    class="kingcmaioa-tree-modal"
    :ok-text="dynamicName()[1]">
    <div class="h-[350px]">
      <BasicTree class="tree-main" :tree-data="treeData" default-expand-all @select="handleSelect" ref="treeRef" :loading="loading">
        <template #title="{ fullName }"><img :src="folderImg" class="mr-[6px] h-[16px] w-[16px]" />{{ fullName }}</template>
      </BasicTree>
    </div>
  </BasicModal>
</template>
<style lang="scss">
.kingcmaioa-tree-modal {
  .ant-modal-body {
    & > .scrollbar {
      padding: 20px !important;
    }
  }
}
</style>

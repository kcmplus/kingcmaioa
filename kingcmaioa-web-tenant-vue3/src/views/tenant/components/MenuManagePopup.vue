<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" title="菜单管理" showOkBtn @ok="handleSubmit" destroyOnClose>
    <BasicTree :treeData="treeData" ref="treeRef" checkable blockNode clickRowToExpand defaultExpandAll @check="handleTreeCheck" class="overflow-auto mx-50px">
      <template #title="item">
        <div>{{ item.fullName }}</div>
        <div class="urlAddress" v-if="item.urlAddress">({{ item.urlAddress }})</div>
      </template>
    </BasicTree>
  </BasicPopup>
</template>
<script lang="ts" setup>
  import { reactive, toRefs, ref, unref } from 'vue';
  import { BasicPopup, usePopupInner } from '@/components/Popup';
  import { useMessage } from '@/hooks/web/useMessage';
  import { BasicTree, TreeActionType } from '@/components/Tree';
  import { getMenuInfo, updateMenu } from '@/api/tenant';

  interface State {
    treeData: any[];
    id: string;
    menuIds: any[];
    moduleAllIds: any[];
  }

  const state = reactive<State>({
    treeData: [],
    id: '',
    menuIds: [],
    moduleAllIds: [],
  });
  const { treeData } = toRefs(state);
  const { createMessage } = useMessage();
  const treeRef = ref<Nullable<TreeActionType>>(null);
  const [registerPopup, { changeLoading, closePopup, changeOkLoading }] = usePopupInner(init);

  function init(data) {
    state.id = data.id || '';
    state.treeData = [];
    state.menuIds = [];
    changeLoading(true);
    getMenuInfo(state.id).then(res => {
      state.treeData = res.data.list || [];
      state.moduleAllIds = res.data.all || [];
      const parentKeys = getTree().getParentKeys(state.treeData, true);
      const dataIds = [...new Set([...res.data.ids])];
      state.menuIds = dataIds;
      const checkedKeys = dataIds.filter(o => !parentKeys.includes(o));
      getTree().setCheckedKeys(checkedKeys);
      changeLoading(false);
    });
  }
  function getTree() {
    const tree = unref(treeRef);
    if (!tree) throw new Error('tree is null!');
    return tree;
  }
  function handleTreeCheck() {
    const childrenIds: any[] = (getTree().getCheckedKeys() as any[]) || [];
    const parentIds: any[] = (getTree().getHalfCheckedKeys() as any[]) || [];
    const ids = [...parentIds, ...childrenIds];
    state.menuIds = ids;
  }
  async function handleSubmit() {
    changeOkLoading(true);
    const query = {
      ids: state.menuIds,
      all: state.moduleAllIds,
    };
    updateMenu(state.id, query)
      .then(res => {
        createMessage.success(res.msg);
        changeOkLoading(false);
        closePopup();
      })
      .catch(() => {
        changeOkLoading(false);
      });
  }
</script>
<style lang="less">
  .urlAddress {
    margin-left: 5px;
    color: @text-color-secondary;
  }
</style>

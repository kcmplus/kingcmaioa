<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { MonacoEditor } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { Grid as VxeGrid } from 'vxe-table';

interface State {
  dataForm: any;
  requestList: any[];
  responseStr: string;
}

defineEmits(['register']);
const state = reactive<State>({
  dataForm: {},
  requestList: [],
  responseStr: '',
});
const editorOptions: any = {
  readOnly: true,
  lineNumbers: 'off',
  minimap: { enabled: false },
};
const { dataForm, requestList, responseStr } = toRefs(state);
const [registerModal] = useModalInner(init);
const columns: any[] = [
  { title: '参数名', field: 'name', width: 200 },
  { title: '类型', field: 'type', width: 100 },
  { title: '参数说明', field: 'description' },
];

function init(data) {
  state.dataForm = data;
  const toolJson = JSON.parse(data.toolJson);
  state.requestList = toolJson.request;
  state.responseStr = JSON.stringify(toolJson.response, null, 2);
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :width="800" :show-ok-btn="false" title="详情" destroy-on-close>
    <div class="tool-info-main">
      <p class="tool-title" :title="dataForm.fullName">{{ dataForm.fullName }}</p>
      <div class="tool-desc">{{ dataForm.description }}</div>
      <VxeGrid :data="requestList" :columns="columns" size="small" :min-height="50" />
      <h2 class="my-2 mt-5">返回体</h2>
      <div class="h-[300px]">
        <MonacoEditor :options="editorOptions" v-model="responseStr" />
      </div>
    </div>
  </BasicModal>
</template>
<style lang="scss" scoped>
.tool-info-main {
  padding-bottom: 20px;

  .tool-title {
    margin-bottom: 8px;
    overflow: hidden;
    text-overflow: ellipsis;
    font-size: 16px;
    font-weight: 500;
    line-height: 22px;
    white-space: nowrap;
  }

  .tool-desc {
    max-height: 80px;
    padding: 8px 12px;
    margin-bottom: 20px;
    overflow-y: auto;
    font-size: 14px;
    line-height: 20px;
    color: var(--text-color-label);
    background: var(--app-main-background);
    border-radius: 6px;
  }
}
</style>

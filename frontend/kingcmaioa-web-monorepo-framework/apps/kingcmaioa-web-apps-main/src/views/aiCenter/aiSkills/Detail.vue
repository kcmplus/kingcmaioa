<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { MonacoEditor } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

interface State {
  dataForm: any;
  skillsJsonStr: string;
}

defineEmits(['register']);
const state = reactive<State>({
  dataForm: {},
  skillsJsonStr: '',
});
const editorOptions: any = {
  readOnly: true,
  lineNumbers: 'off',
  minimap: { enabled: false },
};
const { dataForm, skillsJsonStr } = toRefs(state);
const [registerModal] = useModalInner(init);

function init(data) {
  state.dataForm = data;
  const skillsJson = data.skillsJson ? JSON.parse(data.skillsJson) : {};
  state.skillsJsonStr = JSON.stringify(skillsJson, null, 2);
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :width="800" :show-ok-btn="false" title="详情" destroy-on-close>
    <div class="tool-info-main">
      <p class="tool-title" :title="dataForm.fullName">{{ dataForm.fullName }}</p>
      <div class="tool-desc">{{ dataForm.description }}</div>
      <template v-if="dataForm.skillsJson">
        <h2 class="my-2 mt-5">metadata</h2>
        <div class="h-[300px]">
          <MonacoEditor :options="editorOptions" v-model="skillsJsonStr" />
        </div>
      </template>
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

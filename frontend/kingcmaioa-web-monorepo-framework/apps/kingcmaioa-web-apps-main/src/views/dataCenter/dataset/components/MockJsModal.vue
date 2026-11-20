<script lang="ts" setup>
import { reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { MonacoEditor } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { getScriptFunc, isNullOrUnDef } from '@kingcmaioa/utils';

import Mock from 'mockjs';

interface State {
  mockJsCode: string;
}

const emit = defineEmits(['register', 'confirm']);
const state = reactive<State>({
  mockJsCode: '',
});
const { createMessage } = useMessage();
const [registerModal, { closeModal }] = useModalInner();

async function handleSubmit() {
  if (!state.mockJsCode) return createMessage.warning('请输入MockJs代码');
  if (!/Mock\./.test(state.mockJsCode)) return createMessage.warning('检测到非法Mock语法');
  const fun = `(Mock) => { return ${state.mockJsCode} }`;
  try {
    const func: any = getScriptFunc(fun);
    const data = func(Mock);
    if (isNullOrUnDef(data)) return createMessage.warning('生成数据不符合Mock规范，请检查生成逻辑');
    emit('confirm', data);
  } catch {
    return createMessage.warning('请输入正确的MockJs代码');
  }
  closeModal();
}
</script>
<template>
  <BasicModal class="kingcmaioa-mock-js-modal" width="800px" v-bind="$attrs" @register="registerModal" title="Mock.js语法" @ok="handleSubmit" destroy-on-close>
    <div class="header-contain">
      <span>支持输入Mock.js语法，生成静态模拟数据</span>
      <kingcmaioa-link content="查看Mock.js示例" href="http://mockjs.com/examples.html" target="_blank" />
    </div>
    <MonacoEditor class="contain" v-model="state.mockJsCode" language="javascript" />
  </BasicModal>
</template>
<style lang="scss">
.kingcmaioa-mock-js-modal {
  .ant-modal-body > .scrollbar {
    padding: 20px;
  }

  .header-contain {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 10px;
  }

  .contain {
    height: 500px !important;
    border: 1px solid var(--border-color-base);
    border-radius: 4px;
  }
}
</style>

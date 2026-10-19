<script lang="ts" setup>
import type { FormInstance } from 'ant-design-vue';

import { nextTick, reactive, ref } from 'vue';

import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

interface State {
  flowUrgent: number | undefined;
  pendingData: any;
}

const emit = defineEmits(['register', 'confirm']);

const flowUrgentList = [
  { id: 1, fullName: '普通' },
  { id: 2, fullName: '重要' },
  { id: 3, fullName: '紧急' },
  { id: 4, fullName: '非常紧急' },
];

const formElRef = ref<FormInstance>();
const state = reactive<State>({
  flowUrgent: undefined,
  pendingData: null,
});

const [registerModal, { changeOkLoading, closeModal }] = useModalInner(init);

function init(data) {
  changeOkLoading(false);
  state.pendingData = data || null;
  state.flowUrgent = undefined;
  nextTick(() => {
    formElRef.value?.clearValidate();
  });
}

async function handleSubmit() {
  try {
    const values = await formElRef.value?.validate();
    if (!values) return;
    changeOkLoading(true);
    emit('confirm', {
      flowUrgent: state.flowUrgent,
      pendingData: state.pendingData,
    });
    closeModal();
  } catch {
    changeOkLoading(false);
  }
}
</script>
<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    title="提交确认"
    @ok="handleSubmit"
    :min-height="80"
    destroy-on-close
    :width="420">
    <a-form
      :colon="false"
      :label-col="{ style: { width: '100px' } }"
      :model="state"
      ref="formElRef">
      <a-form-item
        label="紧急程度"
        name="flowUrgent"
        :rules="[{ required: true, message: '请选择紧急程度', trigger: 'change', type: 'number' }]">
        <a-select
          v-model:value="state.flowUrgent"
          placeholder="请选择紧急程度"
          allow-clear
          style="width: 100%">
          <a-select-option v-for="item in flowUrgentList" :key="item.id" :value="item.id">
            {{ item.fullName }}
          </a-select-option>
        </a-select>
      </a-form-item>
      <div style="color: var(--text-color-secondary); padding-left: 100px; margin-top: -8px">
        提交前请选择本次流程的紧急程度
      </div>
    </a-form>
  </BasicModal>
</template>

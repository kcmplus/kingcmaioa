<script lang="ts" setup>
import { ref } from 'vue';

import { MonacoEditor } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

const emit = defineEmits(['register', 'confirm']);
const [registerModal, { closeModal }] = useModalInner(init);
const text = ref('');

function init(data) {
  text.value = data.text;
}
function handleSubmit() {
  emit('confirm', text.value);
  closeModal();
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="表单样式" :width="1000" @ok="handleSubmit" destroy-on-close class="form-script-modal">
    <div class="form-script-modal-body">
      <div class="main-board">
        <div class="main-board-editor">
          <MonacoEditor v-model="text" language="css" />
        </div>
        <div class="main-board-tips">
          <p>示例：</p>
          <p>.text {</p>
          <p class="indent-[2em]">background-color: #fff;</p>
          <p class="indent-[2em]">font-size: 18px;</p>
          <p>}</p>
        </div>
      </div>
    </div>
  </BasicModal>
</template>

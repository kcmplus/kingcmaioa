<script lang="ts" setup>
import { ref } from 'vue';

import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

const dataForm = ref({
  errorTip: '',
  errorData: '',
  isDecision: false,
});

const [registerModal] = useModalInner(init);

function init(data) {
  dataForm.value = data;
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="dataForm.isDecision ? '查看明细' : '异常详情'" destroy-on-close :footer="null">
    <a-form :label-col="{ style: { width: '90px' } }" layout="vertical" class="h-[600px]">
      <div class="mb-[20px]" v-if="!dataForm.isDecision">
        <label class="ant-form-item-no-colon">错误提示：</label>
        {{ dataForm.errorTip }}
      </div>
      <a-form-item :label="dataForm.isDecision ? '节点执行结果' : '错误内容：'">
        <kingcmaioa-textarea v-model:value="dataForm.errorData" :rows="17" read-only />
      </a-form-item>
    </a-form>
  </BasicModal>
</template>

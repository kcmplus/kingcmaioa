<template>
  <a-button type="primary" :loading="loading" @click="visible = true">{{ btnText || '提交审批' }}</a-button>
  <a-modal v-model:open="visible" title="提交审批" :confirm-loading="loading" @ok="submit" width="420px">
    <a-form layout="vertical">
      <a-form-item label="审批流程">
        <a-select v-model:value="flowId" :options="flows" placeholder="按业务类型自动带出，可手动切换" />
      </a-form-item>
      <a-form-item label="备注"><a-textarea v-model:value="remark" :rows="3" /></a-form-item>
    </a-form>
  </a-modal>
</template>
<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';const { createMessage } = useMessage();
import { getCandidates, launchFlow, getFlowBinding } from '#/api/kcg/flow';
const props = defineProps<{ bizType: string; bizId: string; btnText?: string; formData?: Recordable }>();
const emit = defineEmits(['done']);
const visible = ref(false); const loading = ref(false);
const flowId = ref(''); const remark = ref('');
const flows = ref<any[]>([]);
onMounted(async () => {
  try {
    const opts: any = await getFlowBinding();
    const arr = Array.isArray(opts) ? opts : (opts?.list || opts?.data || []);
    flows.value = arr.map((o: any) => ({ label: o.label || o.fullName || o.enCode, value: o.value || o.enCode }));
    const hit = flows.value.find((f: any) => String(f.label).includes(props.bizType) || String(f.value).includes(props.bizType));
    flowId.value = hit ? hit.value : (flows.value[0]?.value || '');
  } catch { /* 字典缺失时允许手工填流程ID */ }
});
async function submit() {
  if (!flowId.value) { createMessage.error('请填写流程模板ID'); return; }
  loading.value = true;
  try {
    await getCandidates(flowId.value).catch(() => null);
    await launchFlow(flowId.value, { bizType: props.bizType, bizId: props.bizId, remark: remark.value, ...(props.formData || {}) });
    createMessage.success('已提交审批'); visible.value = false; emit('done');
  } finally { loading.value = false; }
}
</script>

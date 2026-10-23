<script lang="ts" setup>
/**
 * 成本分摊已并入「国外仓入库」流程，本页仅作跳转入口。
 */
import { onMounted } from 'vue';
import { useRouter } from 'vue-router';

defineOptions({ name: 'KcgAllocationRedirect' });

const router = useRouter();

onMounted(() => {
  router.replace({ path: '/kcg/inbound/index' });
});
</script>

<template>
  <div class="p-6 text-gray-500">正在跳转到国外仓入库（验收与成本分摊）…</div>
</template>

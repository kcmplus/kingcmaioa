<template>
  <div style="background:#F5F3FF;min-height:100%;padding:16px">
    <a-card title="财务单据（Invoice / Credit Memo / Statement）" style="border-radius:12px;border:1px solid #EDE9FE">
      <div style="display:flex;gap:8px;flex-wrap:wrap">
        <a-select v-model:value="form.type" style="width:200px" :options="[{value:'Invoice',label:'Invoice 送货'},{value:'Credit Memo',label:'Credit Memo 退货/异常'},{value:'Statement',label:'Statement 对账'}]" />
        <a-input v-model:value="form.salesOrderId" placeholder="销售订单ID" style="width:240px" />
        <a-input-number v-model:value="form.amount" placeholder="金额" style="width:150px" />
        <a-button type="primary" style="background:#7367f0;border-color:#7367f0" @click="create">开具单据</a-button>
      </div>
      <div v-if="docNo" style="margin-top:8px">单据号：<b>{{ docNo }}</b></div>
    <a-alert message="支持中英文导出并保留导出记录" type="info" show-icon style="margin-top:8px" /><a-alert message="支持中英文导出并保留导出记录" type="info" show-icon style="margin-top:8px" /></a-card>
  </div>
</template>
<script lang="ts" setup>
import { ref } from 'vue';
import { financeCreate } from '#/api/kcg/purchaseCenter';
import { useMessage } from '@kingcmaioa/hooks';
const { createMessage } = useMessage();
const form = ref({ type: 'Invoice', salesOrderId: '', amount: 0 }); const docNo = ref('');
async function create() { const r: any = await financeCreate(form.value); docNo.value = r?.data?.docNo || r?.docNo || ''; createMessage.success('已开具'); }
</script>

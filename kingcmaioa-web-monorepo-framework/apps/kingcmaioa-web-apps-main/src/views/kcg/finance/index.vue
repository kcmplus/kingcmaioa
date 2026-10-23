<template><div class="p-4" style="background:#f5f5f9;min-height:100%">
<a-space class="mb-2"><a-select v-model:value="f.docType" :options="[{label:'Invoice',value:'Invoice'},{label:'Credit Memo',value:'CreditMemo'},{label:'Statement',value:'Statement'}]" style="width:160px"/><a-input v-model:value="f.salesOrderId" placeholder="销售单ID" style="width:200px"/><a-input-number v-model:value="f.amount" placeholder="金额"/><a-button type="primary" @click="save">开单(CM计入Statement/AC14)</a-button></a-space>
<a-table :data-source="list" :columns="[{title:'类型',dataIndex:'docType'},{title:'单号',dataIndex:'docNo'},{title:'金额',dataIndex:'amount'}]" row-key="f_id"/></div></template>
<script setup lang="ts">import { ref,onMounted } from 'vue';import { chainList,createFinance } from '#/api/kcg/chainFull';import { useMessage } from '@kingcmaioa/hooks';const { createMessage } = useMessage();
const f=ref<any>({docType:'Invoice'});const list=ref<any[]>([]);async function load(){const r:any=await chainList('financeDoc');list.value=r.list||[];}onMounted(load);
async function save(){await createFinance(f.value);createMessage.success('已开单');load();}</script>

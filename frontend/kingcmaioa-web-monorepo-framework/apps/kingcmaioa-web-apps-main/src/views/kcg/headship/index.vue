<template><div class="p-4" style="background:#f5f5f9;min-height:100%">
<a-space class="mb-2"><a-button type="primary" @click="save">创建头程(需先收货,无车辆司机)</a-button></a-space>
<a-form layout="inline"><a-form-item label="发货仓"><a-input v-model:value="f.fromWarehouse"/></a-form-item>
<a-form-item label="目的仓"><a-input v-model:value="f.toWarehouse"/></a-form-item>
<a-form-item label="服务商"><a-input v-model:value="f.forwarder"/></a-form-item>
<a-form-item label="采购单IDs逗号分隔"><a-input v-model:value="f.purchaseIds"/></a-form-item>
<a-form-item label="预估费"><a-input-number v-model:value="f.estFee"/></a-form-item></a-form>
<a-table class="mt-2" :data-source="list" :columns="[{title:'船号',dataIndex:'shipNo'},{title:'状态',dataIndex:'status'}]" row-key="f_id"/>
</div></template>
<script setup lang="ts">import { ref,onMounted } from 'vue';import { chainList,createFirstMile } from '#/api/kcg/chainFull';import { useMessage } from '@kingcmaioa/hooks';const { createMessage } = useMessage();
const f=ref<any>({});const list=ref<any[]>([]);
async function load(){const r:any=await chainList('firstMile');list.value=r.list||[];}onMounted(load);
async function save(){const ids=(f.value.purchaseIds||'').split(',').map((s:string)=>s.trim()).filter(Boolean);
try{await createFirstMile({...f.value,purchaseIds:ids});createMessage.success('已创建');load();}catch(e:any){createMessage.error(e?.message||'失败');}}</script>

<template><div class="p-4" style="background:#f5f5f9;min-height:100%">
<a-space class="mb-2"><a-button type="primary" @click="save">保存收货/装箱称重</a-button></a-space>
<a-form layout="inline"><a-form-item label="采购单ID"><a-input v-model:value="f.purchaseId"/></a-form-item>
<a-form-item label="实收"><a-input-number v-model:value="f.receivedQty"/></a-form-item>
<a-form-item label="箱数"><a-input-number v-model:value="f.cartonCount"/></a-form-item>
<a-form-item label="毛重"><a-input-number v-model:value="f.grossWeight"/></a-form-item>
<a-form-item label="体积"><a-input-number v-model:value="f.volumeCbm"/></a-form-item>
<a-form-item label="箱唛"><a-input v-model:value="f.cartonMark"/></a-form-item></a-form>
<a-table class="mt-2" :data-source="list" :columns="[{title:'采购单',dataIndex:'purchaseNo'},{title:'实收',dataIndex:'receivedQty'},{title:'箱数',dataIndex:'cartonCount'}]" row-key="f_id"/>
</div></template>
<script setup lang="ts">import { ref,onMounted } from 'vue';import { chainList,saveReceipt } from '#/api/kcg/chainFull';import { useMessage } from '@kingcmaioa/hooks';const { createMessage } = useMessage();
const f=ref<any>({});const list=ref<any[]>([]);
async function load(){const r:any=await chainList('receipt');list.value=r.list||[];}onMounted(load);
async function save(){await saveReceipt(f.value);createMessage.success('已保存');load();}</script>

<template><div class="p-4" style="background:#f5f5f9;min-height:100%">
<a-space class="mb-2"><a-input v-model:value="customerId" placeholder="客户ID" style="width:240px"/><a-button @click="submit">提交开户</a-button><a-button type="primary" @click="approve">审批通过生成门店编码</a-button></a-space>
<a-space class="mb-2"><a-input v-model:value="v.storeId" placeholder="门店ID"/><a-input v-model:value="v.visitDate" placeholder="巡店日期YYYY-MM-DD"/><a-button @click="saveVisit">保存巡店</a-button></a-space>
</div></template>
<script setup lang="ts">import { ref } from 'vue';import { storeAccount, saveVisit as sv } from '#/api/kcg/chainFull';import { useMessage } from '@kingcmaioa/hooks';const { createMessage } = useMessage();
const customerId=ref('');const v=ref<any>({});
async function submit(){await storeAccount({customerId:customerId.value,action:'submit'});createMessage.success('已提交');}
async function approve(){const r:any=await storeAccount({customerId:customerId.value,action:'approve'});createMessage.success('门店编码:'+JSON.stringify(r));}
async function saveVisit(){await sv(v.value);createMessage.success('已保存');}</script>

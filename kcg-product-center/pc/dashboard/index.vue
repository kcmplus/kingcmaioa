<template><div class="p-4" style="background:#F5F3FF;min-height:100%">
<h2>KCG工作台</h2><a-row :gutter="16">
<a-col :span="6"><a-card title="待分摊">{{ counts.alloc }}</a-card></a-col>
<a-col :span="6"><a-card title="待收货">{{ counts.receipt }}</a-card></a-col>
<a-col :span="6"><a-card title="需求单待审">{{ counts.clue }}</a-card></a-col>
<a-col :span="6"><a-card title="新品可用">{{ counts.new }}</a-card></a-col></a-row></div></template>
<script setup lang="ts">import { ref,onMounted } from 'vue';import { chainList,newProducts } from '#/api/kcg/chainFull';
const counts=ref<any>({alloc:0,receipt:0,clue:0,new:0});
onMounted(async()=>{const a:any=await chainList('allocation');const r:any=await chainList('receipt');const c:any=await chainList('clueOrder');const n:any=await newProducts().catch(()=>[]);
counts.value={alloc:(a.list||[]).length,receipt:(r.list||[]).length,clue:(c.list||[]).filter((x:any)=>x.auditStatus!=='approved').length,new:(n||[]).length};});</script>

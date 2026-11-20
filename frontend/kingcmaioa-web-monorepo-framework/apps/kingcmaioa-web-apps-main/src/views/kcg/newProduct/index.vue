<template><div class="p-4" style="background:#F5F3FF;min-height:100%">
<a-alert message="仅成本已锁定+完好库存(AC13)" type="info" class="mb-2"/>
<a-table :data-source="list" :columns="[{title:'SKU',dataIndex:'skuCode'},{title:'完好',dataIndex:'intactQty'},{title:'库存成本单价',dataIndex:'landedUnitCost'},{title:'原采购单价',dataIndex:'originUnitPrice'}]" row-key="f_id"/></div></template>
<script setup lang="ts">import { ref,onMounted } from 'vue';import { newProducts } from '#/api/kcg/chainFull';const list=ref<any[]>([]);onMounted(async()=>{list.value=await newProducts() as any;});</script>

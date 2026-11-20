<template>
  <div style="background:#F5F3FF;min-height:100%;padding:16px">
    <a-card title="创建头程运输单（国内集货→美国仓，预估费仅决策用）" style="border-radius:12px;border:1px solid #EDE9FE;margin-bottom:12px">
      <div style="display:flex;gap:8px;flex-wrap:wrap">
        <a-input v-model:value="form.fromWarehouse" placeholder="发货仓" style="width:150px" />
        <a-input v-model:value="form.toWarehouse" placeholder="目的仓（美国仓）" style="width:170px" />
        <a-input v-model:value="form.forwarder" placeholder="物流服务商" style="width:170px" />
        <a-input v-model:value="form.pol" placeholder="起运港" style="width:130px" />
        <a-input v-model:value="form.pod" placeholder="目的港" style="width:130px" />
        <a-input-number v-model:value="form.estFee" placeholder="预估费用" style="width:130px" />
        <a-button type="primary" style="background:#7367f0;border-color:#7367f0" @click="create">创建运输单</a-button>
      </div>
    </a-card>
    <a-card title="头程成本分摊（实际费用确认后，单位头程分摊+原单价=库存成本单价）" style="border-radius:12px;border:1px solid #EDE9FE">
      <div style="display:flex;gap:8px">
        <a-input v-model:value="shipId" placeholder="运输单ID" style="width:300px" />
        <a-button type="primary" style="background:#7367f0;border-color:#7367f0" @click="calc">计算分摊并锁定</a-button>
      </div>
      <div v-if="result" style="margin-top:8px">分摊总额：{{ result.total }}，批次：{{ result.batches }}</div>
    </a-card>
  </div>
</template>
<script lang="ts" setup>
import { ref } from 'vue';
import { shipCreate, calcAllocation } from '#/api/kcg/purchaseCenter';
import { useMessage } from '@kingcmaioa/hooks';
const { createMessage } = useMessage();
const form = ref({ fromWarehouse: '国内集货仓', toWarehouse: '美国仓', forwarder: '', pol: '', pod: '' });
const shipId = ref(''); const result = ref<any>(null);
async function create() { const r: any = await shipCreate(form.value); shipId.value = r?.data?.id || r?.id || ''; createMessage.success('运输单：' + (r?.data?.shipNo || '')); }
async function calc() { result.value = (await calcAllocation({ shipId: shipId.value }))?.data; createMessage.success('分摊锁定完成'); }
</script>

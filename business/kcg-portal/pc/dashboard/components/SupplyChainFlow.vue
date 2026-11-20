<script lang="ts" setup>
import type { KpiItem } from '../helper/types';
const props = defineProps<{ items: KpiItem[] }>();
const emit = defineEmits<{ (e: 'click', item: KpiItem): void }>();
const lookup = (key: string) => props.items.find((item) => item.key === key)?.value ?? 0;
const nodes = [
  { key: 'supplierPending', label: '供应商', sub: '审核 / 合作', tone: 'master', pathKey: 'supplierPending' },
  { key: 'purchasePending', label: '采购', sub: '审核 / 在途', tone: 'purchase', pathKey: 'purchasePending' },
  { key: 'domesticPending', label: '国内仓', sub: '待入库', tone: 'warehouse', pathKey: 'domesticPending' },
  { key: 'firstMileTransit', label: '头程', sub: '发运 / 在途', tone: 'transit', pathKey: 'firstMileTransit' },
  { key: 'overseasPending', label: '海外仓', sub: '待入库', tone: 'warehouse', pathKey: 'overseasPending' },
  { key: 'salesPending', label: '销售', sub: '审核 / 出库', tone: 'sales', pathKey: 'salesPending' },
];
function itemFor(key: string) { return props.items.find((item) => item.key === key); }
function clickNode(key: string) { const item = itemFor(key); if (item) emit('click', item); }
</script>
<template>
  <div class="flow-track"><template v-for="(node,index) in nodes" :key="node.key"><button type="button" class="flow-node" :class="`tone-${node.tone}`" @click="clickNode(node.pathKey)"><span class="flow-node__label">{{ node.label }}</span><strong>{{ lookup(node.key) }}</strong><span class="flow-node__sub">{{ node.sub }}</span><i class="flow-node__dot"></i></button><span v-if="index < nodes.length - 1" class="flow-arrow">›</span></template></div>
</template>
<style scoped lang="scss">
.flow-track { display:flex; align-items:stretch; gap:8px; overflow-x:auto; padding:5px 1px 9px; }.flow-node { position:relative; flex:1 0 132px; min-height:112px; padding:17px 16px 14px; border:1px solid #dce7ea; border-top:3px solid var(--tone); border-radius:14px; background:#fff; text-align:left; cursor:pointer; box-shadow:0 8px 22px #24475c08; }.flow-node:hover { transform:translateY(-2px); box-shadow:0 11px 24px #24475c16; }.flow-node__label { display:block; color:#6c7f8d; font-size:12px; }.flow-node strong { display:block; margin-top:8px; color:#173e56; font-size:28px; line-height:1; }.flow-node__sub { display:block; margin-top:10px; color:#92a0a8; font-size:10px; }.flow-node__dot { position:absolute; top:17px; right:15px; width:8px; height:8px; border-radius:50%; background:var(--tone); box-shadow:0 0 0 4px var(--tone-soft); }.flow-arrow { align-self:center; color:#b7c4ca; font-size:26px; }.tone-master{--tone:#267f88;--tone-soft:#267f8828}.tone-purchase{--tone:#3476ae;--tone-soft:#3476ae28}.tone-warehouse{--tone:#3f9b79;--tone-soft:#3f9b7928}.tone-transit{--tone:#c68a3a;--tone-soft:#c68a3a28}.tone-sales{--tone:#b96855;--tone-soft:#b9685528}
</style>

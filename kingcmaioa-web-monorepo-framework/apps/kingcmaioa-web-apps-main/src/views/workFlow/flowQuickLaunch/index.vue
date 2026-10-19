<script lang="ts" setup>
import { usePopup } from '@kingcmaioa/ui/popup';

import FlowParser from '#/views/workFlow/components/FlowParser.vue';

import FlowList from './FlowList.vue';

defineOptions({ name: 'WorkFlowAddFlow' });

const [registerFlowParser, { openPopup: openFlowParser }] = usePopup();

function onSelect(record) {
  const data = {
    id: '',
    flowId: record.id,
    opType: '-1',
    isFlow: 1,
  };
  openFlowParser(true, data);
}
</script>

<template>
  <div class="kingcmaioa-content-wrapper bg-white">
    <FlowList @select="onSelect" />
    <FlowParser @register="registerFlowParser" />
  </div>
</template>

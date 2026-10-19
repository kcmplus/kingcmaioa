<script lang="ts" setup>
import { useModal } from '@kingcmaioa/ui/modal';

import PrintBrowse from '#/components/PrintDesign/printBrowse/index.vue';

import TplList from './TplList.vue';

defineOptions({ name: 'TeamworkPrintTemplate' });

const [registerPrintBrowse, { openModal: openPrintBrowse }] = useModal();

function onSelect({ id }) {
  openPrintBrowse(true, { id, formInfo: [{ formId: '' }] });
}
</script>

<template>
  <div class="kingcmaioa-content-wrapper bg-white">
    <TplList @select="onSelect" />
    <PrintBrowse @register="registerPrintBrowse" />
  </div>
</template>

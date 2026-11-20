<script lang="ts" setup>
import { computed, inject, unref } from 'vue';

import { BasicForm, useForm } from '@kingcmaioa/ui/form';

import CardHeader from '../CardHeader/index.vue';

const props = defineProps(['activeData', 'portalId']);
const emitter: any = inject('emitter');
const [registerSearchForm, { submit: searchFormSubmit }] = useForm({
  showAdvancedButton: true,
  compact: true,
});

const getFilterList = computed(() => props.activeData.option.filterList);
const getSearchList = computed(() =>
  unref(getFilterList).map((o) => ({
    field: o.id,
    label: o.fullName,
    component: 'Input',
    componentProps: {
      submitOnPressEnter: true,
      onBlur,
    },
    defaultValue: o.defaultValue,
  })),
);
const getBindValue = computed(() => ({
  baseColProps: { span: props.activeData.option.colCount || 6 },
  showActionButtonGroup: !!props.activeData.option.showActionButtonGroup,
  alwaysShowLines: props.activeData.option.showActionButtonGroup ? 1 : 9999,
  schemas: unref(getSearchList),
}));

function handleSearchSubmit(data) {
  const relations: any = {};
  unref(getFilterList).forEach((o) => {
    o.filterInfo.forEach((e) => {
      relations[e.id] = Reflect.has(relations, e.id) ? { ...relations[e.id], [e.field]: data[o.id] } : { [e.field]: data[o.id] };
    });
  });
  Object.keys(relations).forEach((key) => {
    emitter.emit(`portal${props.portalId}${key}`, relations[key]);
  });
}
function handleSearchReset() {
  searchFormSubmit();
}
function onBlur() {
  !props.activeData.option.showActionButtonGroup && searchFormSubmit();
}
</script>
<template>
  <a-card class="portal-card-box">
    <template #title v-if="activeData.title">
      <CardHeader :title="activeData.title" :card="activeData.card" />
    </template>
    <div class="portal-card-body !overflow-auto p-[20px]">
      <BasicForm @register="registerSearchForm" v-bind="getBindValue" @submit="handleSearchSubmit" @reset="handleSearchReset" class="search-form" />
    </div>
  </a-card>
</template>

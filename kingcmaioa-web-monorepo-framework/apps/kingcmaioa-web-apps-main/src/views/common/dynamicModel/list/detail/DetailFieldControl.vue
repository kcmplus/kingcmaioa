<script lang="ts" setup>
import { computed } from 'vue';

/**
 * 详情页字段控件：与编辑页使用相同组件（disabled），保证下拉彩色标签等展示一致。
 */
const props = defineProps({
  field: { type: Object, required: true },
  value: { type: [String, Number, Array, Boolean, Object] as any, default: undefined },
});

const kingcmaioaKey = computed(() => props.field.__config__?.kingcmaioaKey || props.field.kingcmaioaKey);

function getValue(val: any) {
  return Array.isArray(val) ? val.join(',') : val;
}
</script>

<template>
  <template v-if="kingcmaioaKey === 'select'">
    <kingcmaioa-select
      :value="value"
      :multiple="field.multiple"
      :options="field.options"
      :field-names="field.props"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'radio'">
    <kingcmaioa-radio
      :value="value"
      :options="field.options"
      :field-names="field.props"
      :direction="field.direction"
      :option-type="field.optionType"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'checkbox'">
    <kingcmaioa-checkbox
      :value="value"
      :options="field.options"
      :field-names="field.props"
      :direction="field.direction"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'textarea'">
    <kingcmaioa-textarea :value="value" :rows="field.rows" :maxlength="field.maxlength" :show-count="field.showCount" disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'switch'">
    <kingcmaioa-switch :value="value" disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'timePicker'">
    <kingcmaioa-time-picker
      :value="value"
      :format="field.format"
      :start-time="field.startTime"
      :end-time="field.endTime"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'datePicker'">
    <kingcmaioa-date-picker
      :value="value"
      :format="field.format"
      :start-time="field.startTime"
      :end-time="field.endTime"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'cascader'">
    <kingcmaioa-cascader
      :value="value"
      :multiple="field.multiple"
      :options="field.options"
      :field-names="field.props"
      :show-all-levels="field.showAllLevels"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'treeSelect'">
    <kingcmaioa-tree-select
      :value="value"
      :multiple="field.multiple"
      :options="field.options"
      :field-names="field.props"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'organizeSelect'">
    <kingcmaioa-organize-select
      :value="value"
      :multiple="field.multiple"
      :select-type="field.selectType"
      :able-ids="field.ableIds"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'roleSelect'">
    <kingcmaioa-role-select
      :value="value"
      :multiple="field.multiple"
      :select-type="field.selectType"
      :able-ids="field.ableIds"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'groupSelect'">
    <kingcmaioa-group-select
      :value="value"
      :multiple="field.multiple"
      :select-type="field.selectType"
      :able-ids="field.ableIds"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'posSelect'">
    <kingcmaioa-pos-select
      :value="value"
      :multiple="field.multiple"
      :select-type="field.selectType"
      :able-ids="field.ableIds"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'userSelect'">
    <kingcmaioa-user-select
      :value="value"
      :multiple="field.multiple"
      :select-type="['all', 'custom'].includes(field.selectType) ? field.selectType : 'all'"
      :able-ids="field.ableIds"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'usersSelect'">
    <kingcmaioa-users-select :value="value" disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'areaSelect'">
    <kingcmaioa-area-select :value="value" :level="field.level" :multiple="field.multiple" disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'autoComplete'">
    <kingcmaioa-auto-complete
      :value="value"
      :interface-id="field.interfaceId"
      :relation-field="field.relationField"
      :template-json="field.templateJson"
      :total="field.total"
      disabled />
  </template>
  <template v-else-if="kingcmaioaKey === 'billRule'">
    <kingcmaioa-input :value="value" :placeholder="field.placeholder" readonly />
  </template>
  <template v-else>
    <a-input :value="getValue(value)" disabled />
  </template>
</template>

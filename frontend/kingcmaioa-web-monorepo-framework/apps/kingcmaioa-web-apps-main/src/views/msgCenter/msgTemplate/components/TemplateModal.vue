<script lang="ts" setup>
import type { BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, nextTick, ref, watch } from 'vue';

import { ModalClose } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { Modal as AModal, Form } from 'ant-design-vue';
import { pick } from 'lodash-es';

import { getSupplierTemplatelist } from '#/api/msgCenter/supplier';
import { $t } from '#/locales';

defineOptions({ inheritAttrs: false });
const props = defineProps({
  value: { default: '' },
  title: { type: String, default: '' },
  messageType: { type: [String, Number], default: 0 },
  placeholder: { type: String, default: '请选择' },
});
const emit = defineEmits(['update:value', 'change']);
const formItemContext = Form.useInjectFormItemContext();
const innerValue = ref(undefined);
const visible = ref(false);
const options = ref<any[]>([]);
const smsColumns: BasicColumn[] = [
  { title: '模版名称', dataIndex: 'fullName' },
  { title: '模版签名', dataIndex: 'supplierName' },
  { title: '模版编号', dataIndex: 'enCode' },
];
const emailColumns: BasicColumn[] = [
  { title: '模版名称', dataIndex: 'fullName' },
  { title: '模版id', dataIndex: 'id' },
];
const [registerTable, { getForm, getSelectRows, setSelectedRowKeys, getSelectRowKeys }] = useVxeTable({
  api: getSupplierTemplatelist,
  immediate: false,
  useSearchForm: true,
  formConfig: {
    baseColProps: { span: 8 },
    schemas: [
      {
        field: 'keyword',
        label: $t('common.keyword'),
        component: 'Input',
        componentProps: {
          placeholder: $t('common.enterKeyword'),
          submitOnPressEnter: true,
        },
      },
    ],
  },
  tableSetting: { size: false, setting: false },
  rowSelection: { type: 'radio' },
  afterFetch: (data) => {
    if (data) {
      setTimeout(() => {
        setSelectedRowKeys(innerValue.value ? [innerValue.value] : []);
      }, 100);
    }
  },
});

const getSelectBindValue = computed(() => {
  return {
    ...pick(props, ['disabled', 'size', 'allowClear']),
    fieldNames: { label: 'fullName', value: 'id' },
    placeholder: props.placeholder,
    open: false,
    showSearch: false,
    showArrow: true,
  };
});
const getSearchInfo = computed(() => {
  return {
    messageType: props.messageType,
    type: 1,
  };
});
const getColumns = computed(() => {
  if (props.messageType == 2) return emailColumns;
  return props.messageType == 3 ? smsColumns : smsColumns.filter((o) => o.dataIndex !== 'supplierName');
});

watch(
  () => props.value,
  (val) => {
    setValue(val);
  },
  { immediate: true },
);

function setValue(value) {
  options.value = [{ id: value, fullName: props.title }];
  innerValue.value = value || undefined;
}
function onChange(_val, option) {
  options.value = option ?? [];
  const selectValue = options.value.length ? options.value[0] : {};
  emit('change', innerValue.value, selectValue);
}
async function openSelectModal() {
  visible.value = true;
  nextTick(() => {
    getForm().resetFields();
  });
}
function handleCancel() {
  visible.value = false;
}
function handleSubmit() {
  if (!getSelectRowKeys().length && !getSelectRows().length) return;
  if (!getSelectRows().length) {
    emit('update:value', innerValue.value);
    emit('change', innerValue.value, options.value[0]);
    formItemContext.onFieldChange();
    handleCancel();
    return;
  }
  const selectRow = getSelectRows();
  options.value = selectRow;
  innerValue.value = selectRow[0]?.id;
  emit('update:value', innerValue.value);
  emit('change', innerValue.value, options.value[0]);
  formItemContext.onFieldChange();
  handleCancel();
}
</script>

<template>
  <div class="common-container">
    <a-select v-model:value="innerValue" v-bind="getSelectBindValue" :options="options" @change="onChange" @click="openSelectModal" />
    <AModal v-model:open="visible" title="选择模板" :width="600" class="kingcmaioa-list-modal" @ok="handleSubmit" @cancel="handleCancel" destroy-on-close>
      <template #closeIcon>
        <ModalClose :can-fullscreen="false" @cancel="handleCancel" />
      </template>
      <div class="kingcmaioa-content-wrapper">
        <div class="kingcmaioa-content-wrapper-center">
          <div class="kingcmaioa-content-wrapper-content">
            <BasicVxeTable @register="registerTable" :columns="getColumns" :search-info="getSearchInfo" class="kingcmaioa-sub-table" />
          </div>
        </div>
      </div>
    </AModal>
  </div>
</template>

<script lang="ts" setup>
/**
 * 字典下拉 = VxSelect + 右侧齿轮按钮。
 * 点齿轮跳到 KCG 基础数据页并定位到对应编码的分类，没有该分类时自动弹出“新增分类”且编码已填好。
 */
import { useRouter } from 'vue-router';
import { kcgUi } from '#/locales/kcg-ui';
import { SettingOutlined } from '@ant-design/icons-vue';
import VxSelect from './VxSelect.vue';

defineOptions({ name: 'DictSelect', inheritAttrs: false });

const props = withDefaults(
  defineProps<{
    options: { label: string; value: string; color?: string; tone?: string; soft?: string }[];
    placeholder?: string;
    allowClear?: boolean;
    disabled?: boolean;
    /** 基础数据字典分类编码，如 kcgSupplierType */
    code?: string;
    /** 字典中文名，用于跳转提示 */
    dictName?: string;
  }>(),
  { placeholder: '', allowClear: true, disabled: false },
);

const model = defineModel<any>({ default: undefined });
const router = useRouter();

function gotoDict() {
  if (!props.code) return;
  router.push({
    path: '/kcg/baseData/index',
    query: { code: props.code, name: props.dictName || '' },
  });
}
</script>

<template>
  <div class="dict-select">
    <VxSelect
      v-model="model"
      :options="options"
      :placeholder="placeholder || kcgUi('请选择')"
      :allow-clear="allowClear"
      :disabled="disabled"
      v-bind="$attrs"
    />
    <a-tooltip v-if="code" :title="`维护${kcgUi(dictName || '字典')}：跳转基础数据`">
      <a-button type="text" size="small" class="dict-gear" @click="gotoDict">
        <SettingOutlined />
      </a-button>
    </a-tooltip>
  </div>
</template>

<style scoped lang="scss">
.dict-select {
  display: flex;
  align-items: center;
  gap: 2px;
  flex: 1;
  min-width: 0;
}
.dict-select :deep(.vx-select) {
  flex: 1;
  min-width: 0;
}
.dict-gear {
  flex-shrink: 0;
  color: #8d8aa3;
  &:hover { color: #6d5ef0; }
}
</style>

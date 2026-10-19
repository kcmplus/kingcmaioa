<script lang="ts" setup>
import { nextTick, reactive, ref, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicTree, CodemirrorEditor, KingcmaioaInput } from '@kingcmaioa/ui';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate } from '@kingcmaioa/utils';

import { $t } from '@vben/locales';

import { getSysFuncTree, getSysVariableList, getVariableSelector } from '#/api/system/variate';

interface State {
  keyword: string;
  id: any;
  keywordMap: any;
  leftloading: boolean;
  isPreview: boolean;
  isStartParameter: boolean;
  isSystemParameter: boolean;
  isNodeParameter: boolean;
  isGlobalParameter: boolean;
  startParameterList: any[];
  systemParameterList: any[];
  commonParameterList: any[];
  globalParameterList: any[];
  nodeParameterList: any[];
  fieldsOptions: any[];
  expression: string;
  activeKey: string;
  editorKey: number;
  leftTreeKey: number;
  unShowForm: boolean;
  title: string;
}

const emit = defineEmits(['register', 'confirm']);
const { createMessage } = useMessage();
const [registerModal, { closeModal }] = useModalInner(init);
const editorRef = ref(null);
const leftTreeRef: any = ref(null);
const formulaTree = ref<any[]>([]);
const filteredTree = ref<any[]>([]);
const descTitle = ref('');
const descContent = ref('请从左侧面板选择字段名和函数');
const [registerForm, { validate, resetFields, setFieldsValue, updateSchema }] = useForm({
  baseColProps: { span: 12 },
  labelWidth: 90,
  schemas: [
    {
      field: 'field',
      label: '变量名称',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [
        { required: true, message: '必填', trigger: 'blur' },
        { validator: formValidate('field'), trigger: 'blur' },
      ],
    },
    {
      field: 'description',
      label: '变量说明',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [{ required: true, message: '必填', trigger: 'blur' }],
    },
  ],
});
const state = reactive<State>({
  keyword: '',
  id: undefined,
  keywordMap: {},
  leftloading: false,
  isPreview: false,
  isStartParameter: false,
  isSystemParameter: false,
  isNodeParameter: false,
  isGlobalParameter: false,
  startParameterList: [],
  systemParameterList: [],
  commonParameterList: [],
  globalParameterList: [],
  nodeParameterList: [],
  fieldsOptions: [],
  expression: '',
  activeKey: 'start',
  editorKey: 0,
  leftTreeKey: 0,
  unShowForm: false,
  title: '',
});
const { expression, fieldsOptions, activeKey, editorKey, leftTreeKey, leftloading, keyword, keywordMap, isPreview } = toRefs(state);

defineExpose({ closeModal });

function init(data) {
  state.title = data.title;
  state.expression = data.expression || '';
  state.id = data.id;
  state.isPreview = data.isPreview || false;
  state.isStartParameter = data.isStartParameter || false;
  state.isSystemParameter = data.isSystemParameter || false;
  state.isNodeParameter = data.isNodeParameter || false;
  state.isGlobalParameter = data.isGlobalParameter || false;
  state.isNodeParameter = data.isNodeParameter || false;
  const isUpdateField = data.isUpdateField || false;
  state.activeKey = state.isStartParameter ? 'start' : state.isSystemParameter ? 'system' : 'common';
  state.keyword = '';
  state.unShowForm = data.unShowForm || false;
  if (state.isStartParameter) getStartParameter(data.startParameterList || []);
  getSystemFun();
  if (state.isSystemParameter) getSystemParameter();
  getCommonParameter(data.commonParameter);
  if (data.isGlobalParameter) getGlobalParameter(data.globalParameter || []);
  if (data.isNodeParameter) getNodeParameter(data.nodeParameter);
  resetFields();
  setFieldsValue({ field: data.field, description: data.description });
  if (state.isPreview) {
    updateSchema([
      { field: 'field', componentProps: { disabled: true } },
      { field: 'description', componentProps: { disabled: true } },
    ]);
  } else {
    updateSchema([{ field: 'field', componentProps: { disabled: isUpdateField } }]);
  }
}
// 获取系统变量
function getSystemParameter() {
  state.leftloading = true;
  getSysVariableList().then((res) => {
    state.leftloading = false;
    state.systemParameterList = res.data?.list.map((item: any) => ({ id: `${item.field}|3`, fullName: item.description }));
    if (state.activeKey === 'system') state.fieldsOptions = state.systemParameterList;
    updateKeywordMap(state.systemParameterList, 3);
  });
}
// 获取全局变量
function getGlobalParameter(list) {
  if (!list.length) return;
  state.globalParameterList = list.map((item: any) => ({ id: `${item.field}|4`, fullName: item.fullName }));
  if (state.activeKey === 'global') state.fieldsOptions = state.globalParameterList;
  updateKeywordMap(state.globalParameterList, 4);
}
// 获取决策节点
function getNodeParameter(list) {
  if (!list.length) return;
  state.nodeParameterList = list.map((item: any) => ({ id: `${item.id}|6`, fullName: item.fullName }));
  if (state.activeKey === 'node') state.fieldsOptions = state.nodeParameterList;
  updateKeywordMap(state.nodeParameterList, 6);
}
// 获取公有变量
function getCommonParameter(commonParameter) {
  if (commonParameter) {
    state.commonParameterList = commonParameter.map((item: any) => ({ ...item, id: `${item.field}|5`, fullName: item.field }));
    updateKeywordMap(state.commonParameterList, 5);
    if (state.activeKey === 'common') state.fieldsOptions = state.commonParameterList;
    return;
  }
  state.leftloading = true;
  getVariableSelector().then((res) => {
    state.leftloading = false;
    const list = res.data?.list.map((item: any) => ({ ...item, id: `${item.field}|5`, fullName: item.field }));
    state.commonParameterList = list;
    updateKeywordMap(state.commonParameterList, 5);
  });
}
// 获取系统函数
function getSystemFun() {
  getSysFuncTree().then((res) => {
    filteredTree.value = formulaTree.value = res.data?.list.map((item) => {
      if (item.children?.length) {
        item.children = item.children.map((i) => {
          return {
            ...i,
            id: i.field,
            fullName: i.field,
          };
        });
      }
      return {
        ...item,
        fullName: item.description,
      };
    });
  });
}
// 获取入参参数
function getStartParameter(list) {
  if (!list.length) return;
  state.startParameterList = list.map((item: any) => ({ id: `${item.field}|1`, fullName: item.fieldName }));
  if (state.activeKey === 'start') state.fieldsOptions = state.startParameterList;
  updateKeywordMap(state.startParameterList, 1);
}
function updateKeywordMap(options, type) {
  for (const item of options) {
    state.keywordMap[item.id] = { name: item.fullName, type };
  }
  state.editorKey = Date.now();
}
function onTabChange() {
  state.fieldsOptions = [];
  state.leftTreeKey = Date.now();
  state.keyword = '';
  nextTick(() => {
    state.fieldsOptions = state[`${state.activeKey}ParameterList`];
    state.leftTreeKey = Date.now();
  });
}
function handleTreeSelect(keys) {
  if (!keys.length) return;
  (editorRef.value as any)?.insert(`{${keys[0]}}`);
}
function formulaNodeClick(e) {
  if (!e.field || e?.hasChildren) return;
  (editorRef.value as any)?.insert(`${e?.field}()`);
}
function formulaMouseenter(item) {
  if (!item.description || item.parentId === '0') return;
  descContent.value = item.description;
  descTitle.value = item.id;
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  if (!state.expression?.trim()) return createMessage.warn('编辑器内容不能为空');
  const data: any = { ...values, expression: state.expression };
  if (state.id) data.id = state.id;
  emit('confirm', data);
}
function handleSearch() {
  if (state.leftloading) return;
  leftTreeRef.value?.setSearchValue(state.keyword);
}
function handleFunSearch(val) {
  const keyword = val.trim().toLowerCase();
  if (!keyword) {
    filteredTree.value = formulaTree.value;
    return;
  }
  filteredTree.value = filterTree(formulaTree.value, keyword);
}
function filterTree(tree, val) {
  return tree
    .map((node) => {
      const match = node.fullName?.toLowerCase().includes(val);
      if (node.children) {
        const children = filterTree(node.children, val);
        if (children.length || match) {
          return { ...node, children };
        }
      } else if (match) {
        return { ...node };
      }
      return null;
    })
    .filter(Boolean);
}
</script>
<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    :title="state.title || '变量设置'"
    :width="isPreview ? 800 : 1000"
    @ok="handleSubmit"
    destroy-on-close
    :footer="isPreview ? null : undefined"
    class="formula-modal">
    <BasicForm v-if="!state.unShowForm" @register="registerForm" />
    <div class="formula-modal-body">
      <div class="code-editor-area !h-[200px]">
        <CodemirrorEditor :keyword-map="keywordMap" ref="editorRef" v-model="expression" :readonly="isPreview" :key="editorKey" />
      </div>
      <div v-if="!isPreview" class="operation-area">
        <div class="area-item field-area !w-[400px]">
          <div class="area-hearder">
            <a-tabs v-model:active-key="activeKey" :tab-bar-gutter="10" class="average-tabs" @change="onTabChange">
              <a-tab-pane v-if="state.isStartParameter" key="start" tab="入参字段" />
              <a-tab-pane v-if="state.isSystemParameter" key="system" tab="系统变量" />
              <a-tab-pane v-if="state.isGlobalParameter" key="global" tab="全局变量" />
              <a-tab-pane key="common" tab="公有变量" />
              <a-tab-pane v-if="state.isNodeParameter" key="node" tab="节点" />
            </a-tabs>
            <KingcmaioaInput class="w-[140px]" v-model:value="keyword" :placeholder="$t('common.enterKeyword')" @change="handleSearch" />
          </div>
          <div class="area-content overflow-hidden">
            <BasicTree
              ref="leftTreeRef"
              class="remove-active-tree"
              :tree-data="fieldsOptions"
              :loading="leftloading"
              default-expand-all
              @select="handleTreeSelect"
              :key="leftTreeKey" />
          </div>
        </div>
        <div class="area-item formula-area !w-[240px]">
          <div class="area-hearder">
            <span>函数列表</span>
            <KingcmaioaInput class="w-[140px]" :placeholder="$t('common.enterKeyword')" @change="handleFunSearch" />
          </div>
          <div class="area-content">
            <BasicTree class="remove-active-tree" :tree-data="filteredTree" default-expand-all>
              <template #title="item">
                <div class="w-full" @mouseenter="formulaMouseenter(item)" @click="formulaNodeClick(item)">{{ item.fullName }}</div>
              </template>
            </BasicTree>
          </div>
        </div>
        <div class="area-item formula-desc-area">
          <div class="area-hearder">{{ descTitle }}</div>
          <div class="area-content" v-html="descContent"></div>
        </div>
      </div>
    </div>
  </BasicModal>
</template>
<style lang="scss" scoped>
.formula-modal-body {
  .operation-area {
    .area-hearder {
      display: flex;
      align-items: center;
      justify-content: space-between;
      height: 42px;
      padding: 0 8px;
      border-bottom: 1px solid var(--border-color-base1);

      :deep(.ant-tabs-nav) {
        &::before {
          display: none !important;
        }
      }
    }

    .area-content {
      height: 208px !important;
    }
  }
}
</style>

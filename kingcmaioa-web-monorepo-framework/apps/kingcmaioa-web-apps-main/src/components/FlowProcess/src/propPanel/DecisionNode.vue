<script lang="ts" setup>
import { computed, onMounted, reactive, unref, watch } from 'vue';

import { bpmnDecision, typeConfig, typeStart } from '@kingcmaioa/bpmn/config';

import { cloneDeep } from 'lodash-es';

import { getDecisionParameter } from '#/api/workFlow/template';
import { sourceTypeFlowOptions, systemFieldOptions, templateJsonColumns } from '#/utils/define';

import { divideRuleOptions } from '../helper/define';
import FlowModal from './components/FlowModal.vue';
import HeaderContainer from './components/HeaderContainer.vue';

defineOptions({ inheritAttrs: false });

const props = defineProps(['formConf', 'updateKingcmaioaData', 'bpmn', 'updateBpmnProperties', 'prevNodeList', 'element', 'updateAllDecisionMap']);

const emit = defineEmits(['updateDivideRule']);

interface State {
  templateJson: any;
  tableActiveKey: string;
}

const getGlobalOptions = computed(() => unref(getKingcmaioaGlobalData).globalParameterList);
const getGroupOptions = computed(() => {
  const kingcmaioaData: any = props.bpmn?.get('kingcmaioaData');
  const global = kingcmaioaData.getValue('global');
  const globalFormId = global.formId;
  const formId = props.prevNodeList.find((o) => o.id === state.tableActiveKey && o.type != typeStart)?.formId;
  const list: any[] = [];
  const newPrevNodeList = props.prevNodeList.filter((o) => o.type != typeStart); // 过滤开始节点
  if (formId && global.allFormMap && global.allFormMap[`form_${formId}`] && newPrevNodeList?.length) {
    let formList = cloneDeep(global.allFormMap[`form_${formId}`]) || [];
    formList = formList.filter((o) => o.__config__.kingcmaioaKey !== 'table' && o.type != typeStart);
    formList = formList.map((o) => ({ ...o, id: `${o.id}|${formId}` }));
    const sysFieldList = [{ id: '@prevNodeFormId', fullName: '上节点表单Id' }];
    list.push({ fullName: '上节点表单', children: [...sysFieldList, ...formList] });
  }
  if (globalFormId && global.allFormMap && global.allFormMap[`form_${globalFormId}`]) {
    let globalList = cloneDeep(global.allFormMap[`form_${globalFormId}`]) || [];
    globalList = globalList.filter((o) => o.__config__.kingcmaioaKey !== 'table');
    globalList = globalList.map((o) => ({ ...o, id: `${o.id}|${globalFormId}` }));
    const sysFieldList = [{ id: '@startNodeFormId', fullName: '发起节点表单Id' }];
    list.push({ fullName: '发起节点表单', children: [...sysFieldList, ...globalList] });
  }
  return list;
});

const getKingcmaioaGlobalData = computed(() => {
  const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
  return kingcmaioaData?.getValue('global') || {};
});
const getTabOptions: any = computed(() => {
  const newPrevNodeList: any = [];
  props.prevNodeList.map((o: any) => {
    // 过滤重复节点
    if (!newPrevNodeList.some((i: any) => i.id === o.id)) {
      newPrevNodeList.push({ id: o.id, value: o.fullName });
    }
    return o;
  });
  return newPrevNodeList;
});
const getSystemFieldOptions = computed(() => {
  return systemFieldOptions;
});

const getDivideRuleOptions = computed(() => {
  return divideRuleOptions.filter((o) => o.id != 'choose');
});
const state = reactive<State>({
  templateJson: undefined,
  tableActiveKey: '',
});

watch(
  () => props.formConf,
  () => props.updateKingcmaioaData(),
  { deep: true, immediate: true },
);

function onTabChange(key) {
  const kingcmaioaData: any = props.bpmn?.get('kingcmaioaData');
  const element = kingcmaioaData.getValue(props.element.id);
  const templateJson = element?.decisionOptions[key];
  state.tableActiveKey = key;
  let defaultTemplateJson = element.defaultTemplateJson;
  defaultTemplateJson = element.defaultTemplateJson.map((i) => {
    return {
      ...i,
      sourceType: 1,
      relationField: '',
    };
  });
  state.templateJson = templateJson || defaultTemplateJson;
}
function init() {
  const kingcmaioaData: any = props.bpmn?.get('kingcmaioaData');
  const element = kingcmaioaData.getValue(props.element.id);
  const id = props.prevNodeList[0]?.id;
  state.tableActiveKey = id;
  let defaultTemplateJson = [];
  if (element.defaultTemplateJson?.length) {
    defaultTemplateJson = element.defaultTemplateJson.map((o) => {
      return {
        ...o,
        sourceType: 1,
        relationField: '',
      };
    });
  }
  const templateJson = (element?.decisionOptions && element?.decisionOptions[id]) || defaultTemplateJson;
  state.templateJson = getTabOptions.value?.length > 0 ? templateJson : null;
  if (id && element?.decisionOptions && !element?.decisionOptions[id]) {
    props.formConf.decisionOptions = { ...props.formConf.decisionOptions, [id]: defaultTemplateJson };
  }
}
function onFlowIdChange(id, item) {
  if (!id) {
    props.formConf.flowId = '';
    props.formConf.flowName = '';
    props.formConf.defaultTemplateJson = [];
    props.formConf.decisionOptions = {};
    state.templateJson = [];
    const content = typeConfig[bpmnDecision].renderer.bodyDefaultText;
    props.updateBpmnProperties('elementBodyName', content);
    return;
  }
  if (props.formConf.flowId === id) return;
  props.formConf.flowId = id;
  props.formConf.flowName = item.fullName;
  props.formConf.assignList = [];
  props.formConf.subFlowLaunchPermission = item.visibleType || 1;
  getDecisionFormInfo();
}
function getDecisionFormInfo() {
  if (!props.formConf.flowId) return;
  getDecisionParameter(props.formConf.flowId).then((res) => {
    const list = getTabOptions.value || [];
    const decisionOptions = {};
    const templateJson = (res.data.startParameterList || []).map((o) => ({ ...o, sourceType: 1, relationField: '' }));
    list.forEach((i) => {
      decisionOptions[i.id] = cloneDeep(templateJson);
    });
    state.templateJson = templateJson;
    props.formConf.decisionOptions = decisionOptions;
    props.formConf.defaultTemplateJson = templateJson;
    const endList = (res.data.endParameterList || []).map((o) => ({ fullName: o.fieldName || o.field, id: o.field }));
    props.updateAllDecisionMap(props.element?.id, endList);
  });
  const content = `执行[${props.formConf.flowName}]`;
  props.updateBpmnProperties('elementBodyName', content || props.formConf.content);
}
function onSourceTypeChange(val) {
  if (!val) return;
  val.relationField = '';
  props.formConf.decisionOptions = { ...props.formConf.decisionOptions, [state.tableActiveKey]: state.templateJson };
}
function onRelationFieldChange(val) {
  if (!val) return;
  props.formConf.decisionOptions = { ...props.formConf.decisionOptions, [state.tableActiveKey]: state.templateJson };
}
function handleDivideRule() {
  emit('updateDivideRule', props.formConf.divideRule);
}
onMounted(() => {
  init();
});
</script>
<template>
  <HeaderContainer :form-conf="formConf" @on-node-name-change="updateBpmnProperties('nodeName', $event)" />
  <a-form :colon="false" :model="formConf" class="config-content" layout="vertical">
    <a-form-item label="决策流程">
      <FlowModal :value="formConf.flowId" :flow-type="4" :open-flow-info="false" :is-check-sub-flow="1" :title="formConf.flowName" @change="onFlowIdChange" />
      <a-tabs v-if="getTabOptions?.length > 0" @change="onTabChange">
        <a-tab-pane :key="item.id" :tab="item.value" v-for="item in getTabOptions" />
      </a-tabs>
      <a-table :data-source="state.templateJson" :columns="templateJsonColumns" size="small" :pagination="false">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'field'">
            <div class="interface-field-box w-full" :title="`${record.fieldName}`">
              <span>{{ record.fieldName }}</span>
            </div>
          </template>
          <template v-if="column.key === 'sourceType'">
            <kingcmaioa-select
              v-if="record.required"
              v-model:value="record.sourceType"
              :options="sourceTypeFlowOptions"
              placeholder="请选择"
              class="!w-[100px]"
              @change="onSourceTypeChange(record)" />
            <kingcmaioa-select v-else v-model:value="record.sourceType" :options="sourceTypeFlowOptions" class="!w-[100px]" @change="onSourceTypeChange(record)" />
          </template>
          <template v-if="column.key === 'relationField'">
            <kingcmaioa-select
              v-model:value="record.relationField"
              @change="onRelationFieldChange(record)"
              :options="getGroupOptions"
              class="!w-[204px]"
              placeholder="请选择"
              :field-names="{ label: 'fullName', options: 'children' }"
              v-if="getGroupOptions?.length > 0 && record.sourceType === 1" />
            <kingcmaioa-select
              v-model:value="record.relationField"
              :options="getGroupOptions"
              allow-clear
              show-search
              :field-names="{ label: 'label', options: 'children' }"
              option-label-prop="label"
              class="!w-[204px]"
              @change="onRelationFieldChange(record)"
              v-else-if="record.sourceType === 1" />
            <template v-else-if="record.sourceType === 2">
              <kingcmaioa-input-number v-if="['int', 'decimal'].includes(record.dataType)" v-model:value="record.relationField" placeholder="请输入" allow-clear />
              <kingcmaioa-date-picker
                v-else-if="record.dataType == 'datetime'"
                class="!w-full"
                v-model:value="record.relationField"
                placeholder="请选择"
                format="YYYY-MM-DD HH:mm:ss"
                allow-clear />
              <a-input v-else v-model:value="record.relationField" placeholder="请输入" allow-clear @change="onRelationFieldChange(record)" />
            </template>
            <kingcmaioa-select
              v-model:value="record.relationField"
              :options="getSystemFieldOptions"
              :field-names="{ label: 'fullName', options: 'options1' }"
              option-label-prop="fullName"
              allow-clear
              @change="onRelationFieldChange(record)"
              class="!w-[204px]"
              v-else-if="record.sourceType === 4" />
            <kingcmaioa-select
              v-model:value="record.relationField"
              :options="getGlobalOptions"
              @change="onRelationFieldChange(record)"
              :field-names="{ label: 'fieldName', value: 'fieldName', options: 'options1' }"
              allow-clear
              class="!w-[204px]"
              v-else-if="record.sourceType === 5" />
          </template>
        </template>
        <template #emptyText>
          <p class="leading-[60px]">暂无数据</p>
        </template>
      </a-table>
    </a-form-item>
    <a-form-item label="分流设置">
      <kingcmaioa-select v-model:value="formConf.divideRule" :options="getDivideRuleOptions" @change="handleDivideRule()" />
    </a-form-item>
  </a-form>
</template>

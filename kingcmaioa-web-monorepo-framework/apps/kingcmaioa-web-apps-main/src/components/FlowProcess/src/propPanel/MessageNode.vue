<script lang="ts" setup>
import { computed, watch } from 'vue';

import { useModal } from '@kingcmaioa/ui/modal';

import { cloneDeep } from 'lodash-es';

import { MsgModal } from '#/components/CommonModal';

import HeaderContainer from './components/HeaderContainer.vue';
import MsgTemplateDetail from './components/MsgTemplateDetail.vue';

defineOptions({ inheritAttrs: false });

const props = defineProps(['formFieldsOptions', 'formConf', 'updateKingcmaioaData', 'dataSourceForm', 'updateBpmnProperties']);
const [registerDetail, { openModal: openDetailModal }] = useModal();
const msgTemplateJsonColumns = [
  { title: '模板名称', dataIndex: 'msgTemplateName', key: 'msgTemplateName' },
  { title: '参数名称', dataIndex: 'paramJson', key: 'paramJson' },
  { title: '参数来源', dataIndex: 'sourceType', key: 'sourceType', width: 85 },
  { title: '参数值', dataIndex: 'field', key: 'field', width: 150 },
];
const sourceTypeOptions = [
  { id: 1, fullName: '字段' },
  { id: 2, fullName: '自定义' },
];
const allowList = [
  'organizeSelect',
  'posSelect',
  'userSelect',
  'usersSelect',
  'roleSelect',
  'groupSelect',
  'createUser',
  'modifyUser',
  'currOrganize',
  'currPosition',
];
const getUserDataSourceForm = computed(() => filterDataSourceForm(allowList));

watch(
  () => props.formConf,
  () => props.updateKingcmaioaData(),
  { deep: true, immediate: true },
);

function onMsgChange(val, row) {
  if (!val) {
    props.formConf.msgId = '';
    props.formConf.msgName = '';
    props.formConf.msgTemplateJson = [];
    props.formConf.content = '';
    props.updateBpmnProperties('elementBodyName', '');
    return;
  }
  if (props.formConf.msgId === val) return;
  props.formConf.msgId = val;
  props.formConf.msgName = row.fullName;
  props.formConf.msgTemplateJson = (row.templateJson || []).map((o) => ({ ...o, paramJson: (o.paramJson || []).map((e) => ({ ...e, sourceType: 1 })) })) || [];
  props.formConf.content = `执行[${props.formConf.msgName}]的消息通知`;
  props.updateBpmnProperties('elementBodyName', props.formConf.content);
}
function onRelationFieldChange(val, row) {
  if (!val) return;
  const list = props.formFieldsOptions.filter((o) => o.id === val);
  if (!list.length) return;
  const item = list[0];
  row.isSubTable = item.__config__ && item.__config__.isSubTable ? item.__config__.isSubTable : false;
}
function goMsgDetail(id) {
  openDetailModal(true, { id });
}
function filterDataSourceForm(notSupportList) {
  return cloneDeep(props.dataSourceForm)
    .map((item) => ({
      ...item,
      children: item.children.filter((o) => o?.__config__?.kingcmaioaKey && notSupportList.includes(o.__config__.kingcmaioaKey)),
    }))
    .filter((item) => item.children?.length);
}
</script>
<template>
  <HeaderContainer :form-conf="formConf" @on-node-name-change="updateBpmnProperties('nodeName', $event)" />
  <a-form :colon="false" :model="formConf" class="config-content" layout="vertical">
    <a-form-item label="接收人">
      <a-input-group compact>
        <kingcmaioa-select v-model:value="formConf.msgUserIdsSourceType" :options="sourceTypeOptions" class="!w-[100px]" @change="formConf.msgUserIds = ''" />
        <div style="width: calc(100% - 100px)">
          <kingcmaioa-select
            v-model:value="formConf.msgUserIds"
            :options="getUserDataSourceForm"
            :field-names="{ options: 'children' }"
            show-search
            allow-clear
            class="w-full"
            v-if="formConf.msgUserIdsSourceType == 1" />
          <kingcmaioa-users-select v-model:value="formConf.msgUserIds" v-else />
        </div>
      </a-input-group>
    </a-form-item>
    <a-form-item class="notice-config">
      <template #label>
        通知内容<BasicHelp text="调用前请在消息中心-发送配置中完成配置，业务类别请选择“流程-消息通知”或“流程-流程编辑”下的具体节点。" />
      </template>
      <div class="ant-form-item-label">
        <label class="ant-form-item-no-colon">发送配置</label>
      </div>
      <MsgModal :value="formConf.msgId" :title="formConf.msgName" category="flow_message_notice,flow_edit" @change="(val, data) => onMsgChange(val, data)" />
      <div class="ant-form-item-label !mt-[12px]"><label class="ant-form-item-no-colon">参数设置</label></div>
      <a-table :data-source="formConf.msgTemplateJson" :columns="msgTemplateJsonColumns" size="small" :pagination="false">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'msgTemplateName'">
            <p class="link-text !w-[80px]" @click="goMsgDetail(record.templateId)">{{ record.msgTemplateName }}</p>
          </template>
          <div v-for="(item, index) in record.paramJson" :key="index" :class="{ '!mt-[8px]': index > 0 }">
            <template v-if="column.key === 'paramJson'">
              <div class="parameter-box !w-[80px] leading-[32px]" :title="`${item.field}(${item.fieldName})`">{{ item.field }}({{ item.fieldName }})</div>
            </template>
            <template v-if="column.key === 'sourceType'">
              <kingcmaioa-select class="!w-[75px]" v-model:value="item.sourceType" :options="sourceTypeOptions" @change="item.relationField = ''" />
            </template>
            <template v-if="column.key === 'field'">
              <kingcmaioa-select
                v-model:value="item.relationField"
                :options="dataSourceForm"
                allow-clear
                show-search
                :field-names="{ options: 'children' }"
                option-label-prop="label"
                class="!w-[140px]"
                @change="onRelationFieldChange($event, item)"
                v-if="item.sourceType == 1" />
              <kingcmaioa-input v-model:value="item.relationField" placeholder="请输入" v-else />
            </template>
          </div>
        </template>
        <template #emptyText>
          <p class="leading-[60px]">暂无数据</p>
        </template>
      </a-table>
    </a-form-item>
  </a-form>
  <MsgTemplateDetail @register="registerDetail" />
</template>

<script lang="ts" setup>
import { computed, reactive, ref, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';

import dayjs from 'dayjs';

import { getFormDataFields, getVisualDevSelector } from '#/api/onlineDev/visualDev';
import { createBizTodoRule, getBizTodoRuleInfo, updateBizTodoRule } from '#/api/system/bizTodo';
import { MsgModal } from '#/components/CommonModal';
import MsgTemplateDetail from '#/components/FlowProcess/src/propPanel/components/MsgTemplateDetail.vue';
import { $t } from '#/locales';

import BizTodoConditionBuilder from './BizTodoConditionBuilder.vue';

defineOptions({ name: 'SystemBizTodoForm' });

const emit = defineEmits(['register', 'reload']);
const { createMessage } = useMessage();
const formRef = ref();
const [registerMsgDetail, { openModal: openMsgDetailModal }] = useModal();

const dayOptions = [30, 15, 7, 3, 1, 0].map((d) => ({ label: `到期前 ${d} 天`, value: d }));

/** 待办系统变量：与后端 buildParamContext 一致，供参数设置下拉 */
const bizTodoSysParamOptions = [
  { label: '待办标题', value: '@Title' },
  { label: '待办内容', value: '@Content' },
  { label: '标签', value: '@Tag' },
  { label: '剩余天数', value: '@RemainDays' },
  { label: '到期日', value: '@ExpireDate' },
  { label: '紧急度', value: '@Level' },
  { label: '发送时间', value: '@SendTime' },
  { label: '发送人', value: '@CreatorUserName' },
];
const bizTodoSysParamKeys = new Set(bizTodoSysParamOptions.map((o) => o.value));

const msgTemplateJsonColumns = [
  { title: '模板名称', dataIndex: 'msgTemplateName', key: 'msgTemplateName', width: 160 },
  { title: '参数名称', dataIndex: 'paramJson', key: 'paramJson', width: 180 },
  { title: '参数值', dataIndex: 'field', key: 'field', width: 220 },
];

/** 对齐流程审批人类型（截图） */
const assigneeTypeOptions = [
  { fullName: '指定成员', id: 6 },
  { fullName: '发起者本人', id: 3 },
  { fullName: '上级责任人', id: 1 },
  { fullName: '表单变量', id: 4 },
  { fullName: '流程环节', id: 5 },
  { fullName: '数据接口', id: 9 },
  { fullName: '逐级审批', id: 10 },
];

function emptyCondition() {
  return { matchLogic: 'and', conditionList: [] as any[] };
}

function emptyTarget() {
  return {
    assigneeType: 3,
    approvers: '',
    approversName: '',
    formField: undefined as string | undefined,
  };
}

function migrateCondition(raw: any) {
  if (!raw) return emptyCondition();
  if (Array.isArray(raw.conditionList)) {
    return {
      matchLogic: raw.matchLogic || 'and',
      conditionList: raw.conditionList || [],
    };
  }
  if (raw.field) {
    const opMap: Record<string, string> = {
      eq: '==',
      ne: '<>',
      contains: 'like',
      gt: '>',
      gte: '>=',
      lt: '<',
      lte: '<=',
    };
    return {
      matchLogic: 'and',
      conditionList: [
        {
          logic: 'and',
          groups: [
            {
              field: raw.field,
              symbol: opMap[raw.op] || raw.op || '==',
              fieldValueType: 1,
              fieldValue: raw.value,
            },
          ],
        },
      ],
    };
  }
  return emptyCondition();
}

function normalizeDisplayFields(list: any[]) {
  return (list || [])
    .map((f, i) => ({
      vModel: f?.vModel || f?.vmodel || f?.id || '',
      label: f?.label || f?.fullName || f?.vModel || f?.vmodel || '',
      sort: f?.sort ?? i,
    }))
    .filter((f) => !!f.vModel);
}

function decodeNotifyModes(mode: number | undefined, timingModes?: number[]) {
  if (Array.isArray(timingModes) && timingModes.length) {
    return timingModes.map(Number).filter((m) => m === 1 || m === 2);
  }
  const m = Number(mode) || 1;
  if (m === 3) return [1, 2];
  if (m === 2) return [2];
  return [1];
}

function encodeNotifyMode(modes: number[]) {
  const hasIn = modes.includes(1);
  const hasOut = modes.includes(2);
  if (hasIn && hasOut) return 3;
  if (hasOut) return 2;
  return 1;
}

function emptyForm() {
  return {
    fullName: '',
    tag: '',
    formId: undefined as string | undefined,
    formName: '',
    enabledMark: true,
    sortCode: 0,
    displayFields: [] as any[],
    condition: emptyCondition(),
    expireField: undefined as string | undefined,
    dataScope: 'user',
    notifyMode: 1,
    notifyModes: [1] as number[],
    notifySendId: undefined as string | undefined,
    notifySendName: '',
    notifyTiming: {
      daysBefore: [7, 3, 1, 0] as number[],
      sendTime: '09:00',
      enterHighPush: true,
      notifyEnabled: true,
      notifyModes: [1] as number[],
      target: emptyTarget(),
      templateJson: [] as any[],
    },
    riskHigh: 3,
    riskMid: 7,
    riskLow: 15,
    popupEnabled: true,
    description: '',
  };
}

const state = reactive({
  id: '',
  activeStep: 0,
  formTree: [] as any[],
  fieldOptions: [] as any[],
  dataForm: emptyForm(),
});
const { id, activeStep, formTree, fieldOptions, dataForm } = toRefs(state);

const [registerPopup, { closePopup, changeLoading, changeOkLoading }] = usePopupInner(init);

const selectedFieldKeys = computed({
  get: () => (state.dataForm.displayFields || []).map((f) => f.vModel).filter(Boolean),
  set: (keys: string[]) => {
    const map = Object.fromEntries(state.fieldOptions.map((f) => [f.vModel, f]));
    const prevMap = Object.fromEntries((state.dataForm.displayFields || []).map((f) => [f.vModel, f]));
    state.dataForm.displayFields = (keys || []).map((k, i) => ({
      vModel: k,
      label: map[k]?.label || prevMap[k]?.label || k,
      sort: i,
    }));
  },
});

const fieldSelectOptions = computed(() => state.fieldOptions.map((f) => ({ label: f.label, value: f.vModel })));

/** 参数值来源：待办系统变量 + 关联表单字段（同流程参数设置） */
const paramSourceOptions = computed(() => [
  {
    label: '待办系统变量',
    options: bizTodoSysParamOptions,
  },
  {
    label: '表单字段',
    options: state.fieldOptions.map((f) => ({ label: f.label, value: f.vModel })),
  },
]);

const assigneeType = computed({
  get: () => state.dataForm.notifyTiming?.target?.assigneeType ?? 3,
  set: (v: number) => {
    if (!state.dataForm.notifyTiming.target) state.dataForm.notifyTiming.target = emptyTarget();
    state.dataForm.notifyTiming.target.assigneeType = v;
  },
});

function selectAllFields() {
  selectedFieldKeys.value = state.fieldOptions.map((f) => f.vModel);
}

function clearAllFields() {
  selectedFieldKeys.value = [];
}

function unwrapList(res: any) {
  if (!res) return [];
  const payload = res.data !== undefined ? res.data : res;
  if (Array.isArray(payload)) return payload;
  if (Array.isArray(payload?.list)) return payload.list;
  return [];
}

function restoreDisplayFields(saved: any[]) {
  const normalized = normalizeDisplayFields(saved);
  if (!normalized.length) {
    state.dataForm.displayFields = [];
    return;
  }
  const optionKeys = new Set(state.fieldOptions.map((f) => f.vModel));
  // 字段列表已加载时，只保留仍存在的字段；未加载完则先原样回显
  state.dataForm.displayFields = optionKeys.size
    ? normalized.filter((f) => optionKeys.has(f.vModel))
    : normalized;
}

function init(data) {
  state.id = data?.id || '';
  state.activeStep = 0;
  state.dataForm = emptyForm();
  state.fieldOptions = [];
  formRef.value?.clearValidate?.();
  changeLoading(true);
  loadSelectors()
    .then(() => {
      if (!state.id) return;
      return getBizTodoRuleInfo(state.id).then((res) => {
        const info = res?.data ?? res ?? {};
        const notifyModes = decodeNotifyModes(info.notifyMode, info.notifyModes || info.notifyTiming?.notifyModes);
        const target = {
          ...emptyTarget(),
          ...(info.notifyTiming?.target || {}),
        };
        state.dataForm = {
          ...emptyForm(),
          ...info,
          enabledMark: info.enabledMark !== 0 && info.enabledMark !== false,
          popupEnabled: info.popupEnabled !== 0 && info.popupEnabled !== false,
          displayFields: normalizeDisplayFields(info.displayFields || []),
          condition: migrateCondition(info.condition),
          notifyModes,
          notifyMode: encodeNotifyMode(notifyModes),
          notifyTiming: {
            daysBefore: [7, 3, 1, 0],
            sendTime: '09:00',
            enterHighPush: true,
            notifyEnabled: true,
            ...(info.notifyTiming || {}),
            notifyModes,
            target,
            templateJson: normalizeTemplateJson(info.notifyTiming?.templateJson || []),
          },
          formId: info.formId || undefined,
          expireField: info.expireField || info.condition?.expireField || undefined,
          notifySendId: info.notifySendId || undefined,
          notifySendName: info.notifySendName || '',
        };
        if (info.formId) {
          return loadFields(info.formId).then(() => {
            restoreDisplayFields(info.displayFields || state.dataForm.displayFields);
          });
        }
      });
    })
    .catch(() => {})
    .finally(() => changeLoading(false));
}

function loadSelectors() {
  return getVisualDevSelector({ type: 1, isRelease: 1 })
    .then((res) => {
      state.formTree = unwrapList(res);
    })
    .catch(() => {
      state.formTree = [];
    });
}

function findFormName(nodes: any[], formId: string): string {
  for (const n of nodes || []) {
    if (n.id === formId) return n.fullName || '';
    if (n.children?.length) {
      const name = findFormName(n.children, formId);
      if (name) return name;
    }
  }
  return '';
}

function onFormChange(val: string) {
  state.dataForm.formId = val;
  state.dataForm.formName = findFormName(state.formTree, val);
  state.dataForm.displayFields = [];
  state.dataForm.expireField = undefined;
  state.dataForm.condition = emptyCondition();
  state.fieldOptions = [];
  if (val) loadFields(val);
}

function loadFields(formId: string) {
  return getFormDataFields(formId, 0)
    .then((res) => {
      const rawList = unwrapList(res);
      state.fieldOptions = rawList.map((f) => ({
        vModel: f.vModel || f.vmodel || f.id,
        label: f.label || f.fullName || f.vModel || f.vmodel || f.id,
      }));
    })
    .catch(() => {
      state.fieldOptions = [];
    });
}

function normalizeTemplateJson(list: any[]) {
  return (list || []).map((tpl) => ({
    ...tpl,
    paramJson: (tpl.paramJson || []).map((p: any) => ({
      ...p,
      // 同名系统变量默认勾上，减少手工配置
      relationField: p.relationField || (bizTodoSysParamKeys.has(p.field) ? p.field : undefined),
      sourceType: p.sourceType ?? 1,
    })),
  }));
}

function onMsgChange(id: string, row: any) {
  const prevId = state.dataForm.notifySendId;
  state.dataForm.notifySendId = id || undefined;
  state.dataForm.notifySendName = row?.fullName || '';
  if (!id) {
    state.dataForm.notifyTiming.templateJson = [];
    return;
  }
  // 同一配置且已有映射时不覆盖用户已配参数
  if (prevId === id && state.dataForm.notifyTiming.templateJson?.length) {
    return;
  }
  state.dataForm.notifyTiming.templateJson = normalizeTemplateJson(row?.templateJson || []);
}

function goMsgDetail(templateId: string) {
  if (!templateId) return;
  openMsgDetailModal(true, { id: templateId });
}

function onNotifyModesChange(modes: number[]) {
  state.dataForm.notifyModes = modes || [];
  state.dataForm.notifyMode = encodeNotifyMode(state.dataForm.notifyModes);
  state.dataForm.notifyTiming.notifyModes = [...state.dataForm.notifyModes];
  if (!state.dataForm.notifyModes.includes(2)) {
    state.dataForm.notifySendId = undefined;
    state.dataForm.notifySendName = '';
    state.dataForm.notifyTiming.templateJson = [];
  }
}

function toCsv(val: any): string {
  if (val == null || val === '') return '';
  if (Array.isArray(val)) return val.filter((v) => v != null && v !== '').map(String).join(',');
  return String(val);
}

function onApproversChange(val: any, list?: any[]) {
  if (!state.dataForm.notifyTiming.target) state.dataForm.notifyTiming.target = emptyTarget();
  state.dataForm.notifyTiming.target.approvers = toCsv(val);
  if (Array.isArray(list) && list.length) {
    state.dataForm.notifyTiming.target.approversName = list
      .map((o) => o?.fullName || o?.realName || o?.account || '')
      .filter(Boolean)
      .join(',');
  }
}

function onApproversLabelChange(labels: any) {
  if (!state.dataForm.notifyTiming.target) state.dataForm.notifyTiming.target = emptyTarget();
  state.dataForm.notifyTiming.target.approversName = toCsv(labels);
}

async function nextStep() {
  if (state.activeStep === 0) {
    try {
      await formRef.value?.validate();
    } catch {
      return;
    }
    if (!state.dataForm.formId) {
      createMessage.warning('请选择关联表单');
      return;
    }
    if (!state.dataForm.formName) {
      state.dataForm.formName = findFormName(state.formTree, state.dataForm.formId);
    }
    state.activeStep = 1;
    return;
  }
  if (state.activeStep === 1) {
    if (!state.dataForm.displayFields?.length) {
      createMessage.warning('请至少选择一个展示字段');
      return;
    }
    state.activeStep = 2;
    return;
  }
  if (state.activeStep === 2) {
    if (!state.dataForm.expireField) {
      createMessage.warning('请选择到期日字段');
      return;
    }
    state.activeStep = 3;
  }
}

function prevStep() {
  if (state.activeStep > 0) state.activeStep -= 1;
}

function handleSubmit() {
  if (state.dataForm.notifyTiming?.notifyEnabled) {
    if (!state.dataForm.notifyModes?.length) {
      createMessage.warning('请至少选择一种消息类型');
      return;
    }
    if (state.dataForm.notifyModes.includes(2) && !state.dataForm.notifySendId) {
      createMessage.warning('站外消息请选择消息发送配置');
      return;
    }
    const type = state.dataForm.notifyTiming?.target?.assigneeType ?? 3;
    if (type === 6 && !state.dataForm.notifyTiming.target?.approvers) {
      createMessage.warning('请选择指定成员');
      return;
    }
    if (type === 4 && !state.dataForm.notifyTiming.target?.formField) {
      createMessage.warning('请选择表单变量字段');
      return;
    }
    if ([5, 9, 10].includes(type)) {
      createMessage.warning('当前「流程环节 / 数据接口 / 逐级审批」将按创建人发送，建议改用指定成员、发起者本人、上级责任人或表单变量');
    }
  }
  changeOkLoading(true);
  const notifyModes = state.dataForm.notifyModes?.length ? state.dataForm.notifyModes : [1];
  const payload = {
    ...state.dataForm,
    id: state.id,
    enabledMark: state.dataForm.enabledMark ? 1 : 0,
    popupEnabled: state.dataForm.popupEnabled ? 1 : 0,
    notifyModes,
    notifyMode: encodeNotifyMode(notifyModes),
    displayFields: normalizeDisplayFields(state.dataForm.displayFields),
    notifyTiming: {
      ...state.dataForm.notifyTiming,
      notifyModes,
      sendTime: state.dataForm.notifyTiming?.sendTime || '09:00',
      templateJson: state.dataForm.notifyTiming?.templateJson || [],
      target: {
        ...emptyTarget(),
        ...(state.dataForm.notifyTiming?.target || {}),
        // 人员组件可能回传数组，统一成逗号字符串，避免后端 String 反序列化失败
        approvers: toCsv(state.dataForm.notifyTiming?.target?.approvers),
        approversName: toCsv(state.dataForm.notifyTiming?.target?.approversName),
      },
    },
    condition: {
      matchLogic: state.dataForm.condition?.matchLogic || 'and',
      conditionList: state.dataForm.condition?.conditionList || [],
    },
  };
  const req = state.id ? updateBizTodoRule(payload as any) : createBizTodoRule(payload);
  req
    .then((res: any) => {
      createMessage.success(res?.msg || (state.id ? $t('common.updateSuccessText') : $t('common.addSuccessText')));
      closePopup();
      emit('reload');
    })
    .finally(() => changeOkLoading(false));
}
</script>

<template>
  <BasicPopup
    :title="id ? '编辑业务待办' : '新建业务待办'"
    :width="980"
    :show-ok-btn="activeStep === 3"
    :ok-text="$t('common.saveText')"
    destroy-on-close
    @register="registerPopup"
    @ok="handleSubmit">
    <div class="biz-todo-form">
      <a-steps :current="activeStep" size="small" class="biz-todo-steps">
        <a-step title="基本信息" />
        <a-step title="展示字段" />
        <a-step title="条件与权限" />
        <a-step title="通知配置" />
      </a-steps>

      <div class="step-panel">
        <div v-show="activeStep === 0" class="step-body">
          <a-form ref="formRef" :model="dataForm" :label-col="{ style: { width: '110px' } }">
            <a-form-item label="规则名称" name="fullName" :rules="[{ required: true, message: '必填' }]">
              <a-input v-model:value="dataForm.fullName" placeholder="请输入" :maxlength="100" />
            </a-form-item>
            <a-form-item label="标签" name="tag" :rules="[{ required: true, message: '必填' }]">
              <a-input v-model:value="dataForm.tag" placeholder="如：合同临期" :maxlength="50" />
            </a-form-item>
            <a-form-item label="关联表单" name="formId" :rules="[{ required: true, message: '必填' }]">
              <KingcmaioaTreeSelect
                v-model:value="dataForm.formId"
                last-level
                allow-clear
                show-search
                :options="formTree"
                placeholder="请选择已发布表单"
                @change="onFormChange" />
            </a-form-item>
            <a-row :gutter="16">
              <a-col :span="12">
                <a-form-item label="启用">
                  <a-switch v-model:checked="dataForm.enabledMark" />
                </a-form-item>
              </a-col>
              <a-col :span="12">
                <a-form-item label="排序">
                  <a-input-number v-model:value="dataForm.sortCode" :min="0" :max="999999" class="!w-full" />
                </a-form-item>
              </a-col>
            </a-row>
            <a-form-item label="说明">
              <a-textarea v-model:value="dataForm.description" placeholder="可选" :rows="2" />
            </a-form-item>
          </a-form>
        </div>

        <div v-show="activeStep === 1" class="step-body">
          <div class="field-toolbar">
            <a-alert type="info" show-icon message="勾选控制台表格展示列，勾选顺序即列表列顺序。" />
            <div class="field-actions">
              <a-button type="link" size="small" :disabled="!fieldOptions.length" @click="selectAllFields">全选</a-button>
              <a-button type="link" size="small" :disabled="!fieldOptions.length" @click="clearAllFields">取消全选</a-button>
            </div>
          </div>
          <a-empty v-if="!fieldOptions.length" description="请先选择表单，或该表单暂无字段" />
          <a-checkbox-group v-else v-model:value="selectedFieldKeys" class="field-grid">
            <a-row :gutter="[12, 12]">
              <a-col :span="8" v-for="f in fieldOptions" :key="f.vModel">
                <a-checkbox :value="f.vModel">{{ f.label }}</a-checkbox>
              </a-col>
            </a-row>
          </a-checkbox-group>
        </div>

        <div v-show="activeStep === 2" class="step-body step-body-wide">
          <a-form :label-col="{ style: { width: '110px' } }" class="mb-4">
            <a-form-item label="到期日字段" required>
              <a-select
                v-model:value="dataForm.expireField"
                allow-clear
                show-search
                placeholder="选择日期字段"
                :options="fieldSelectOptions"
                style="max-width: 360px" />
            </a-form-item>
            <a-form-item label="数据可见范围">
              <a-radio-group v-model:value="dataForm.dataScope">
                <a-radio value="user">当前用户</a-radio>
                <a-radio value="organize">当前组织</a-radio>
                <a-radio value="all">全部（管理员）</a-radio>
              </a-radio-group>
            </a-form-item>
          </a-form>
          <div class="section-title">附加过滤条件（可选）</div>
          <BizTodoConditionBuilder v-model="dataForm.condition" :field-options="fieldOptions" />
        </div>

        <div v-show="activeStep === 3" class="step-body">
          <a-form :label-col="{ style: { width: '140px' } }">
            <a-form-item label="启用定时通知">
              <a-switch v-model:checked="dataForm.notifyTiming.notifyEnabled" />
            </a-form-item>
            <template v-if="dataForm.notifyTiming.notifyEnabled">
              <a-form-item label="消息类型" required>
                <a-checkbox-group :value="dataForm.notifyModes" @change="onNotifyModesChange">
                  <a-checkbox :value="1">站内消息</a-checkbox>
                  <a-checkbox :value="2">站外消息</a-checkbox>
                </a-checkbox-group>
              </a-form-item>
              <a-form-item v-if="dataForm.notifyModes.includes(1)">
                <a-alert
                  type="info"
                  show-icon
                  message="站内消息会带上标签、剩余天数及展示字段摘要；点击后可直接打开对应表单数据（与控制台「打开」一致）。" />
              </a-form-item>
              <a-form-item v-if="dataForm.notifyModes.includes(2)" label="消息发送配置" required>
                <a-alert
                  type="info"
                  show-icon
                  class="mb-3"
                  message="配置方式与流程站外一致：先在「消息中心 → 消息模板」把微信字段(thing/time)绑到 @Title 等参数，再在「发送配置」挂上该模板；此处选择发送配置后，在下方「参数设置」把参数绑到待办变量或表单字段。" />
                <div class="ant-form-item-label"><label class="ant-form-item-no-colon">发送配置</label></div>
                <MsgModal
                  :value="dataForm.notifySendId"
                  :title="dataForm.notifySendName"
                  category="all"
                  placeholder="请选择消息中心发送配置"
                  @change="onMsgChange" />
                <div class="ant-form-item-label !mt-3"><label class="ant-form-item-no-colon">参数设置</label></div>
                <a-table
                  class="notify-param-table"
                  size="small"
                  :pagination="false"
                  :data-source="dataForm.notifyTiming.templateJson || []"
                  :columns="msgTemplateJsonColumns"
                  row-key="templateId">
                  <template #bodyCell="{ column, record }">
                    <template v-if="column.key === 'msgTemplateName'">
                      <p class="link-text" :title="record.msgTemplateName" @click="goMsgDetail(record.templateId)">
                        {{ record.msgTemplateName || '-' }}
                      </p>
                    </template>
                    <template v-else-if="column.key === 'paramJson'">
                      <div
                        v-for="(item, index) in record.paramJson || []"
                        :key="index"
                        class="parameter-box"
                        :class="{ '!mt-2': index > 0 }"
                        :title="`${item.field}(${item.fieldName || ''})`">
                        {{ item.field }}{{ item.fieldName ? `(${item.fieldName})` : '' }}
                      </div>
                    </template>
                    <template v-else-if="column.key === 'field'">
                      <a-select
                        v-for="(item, index) in record.paramJson || []"
                        :key="index"
                        v-model:value="item.relationField"
                        allow-clear
                        show-search
                        option-filter-prop="label"
                        placeholder="选择参数值来源"
                        :options="paramSourceOptions"
                        class="param-source-select"
                        :class="{ '!mt-2': index > 0 }" />
                    </template>
                  </template>
                  <template #emptyText>
                    <p class="leading-[48px] text-black/45">请先选择发送配置；若无参数，请检查消息模板是否已配置变量映射</p>
                  </template>
                </a-table>
                <div class="form-tip">接收人需绑定并关注公众号；未映射的参数会使用系统默认待办标题/到期日等。</div>
              </a-form-item>
              <a-form-item label="发送给谁" required>
                <kingcmaioa-radio v-model:value="assigneeType" :options="assigneeTypeOptions" class="assignee-radio" />
              </a-form-item>
              <a-form-item v-if="assigneeType === 6" label="指定成员" required>
                <kingcmaioa-users-select
                  :value="dataForm.notifyTiming.target?.approvers"
                  multiple
                  button-type="button"
                  modal-title="选择接收人"
                  @change="onApproversChange"
                  @label-change="onApproversLabelChange" />
              </a-form-item>
              <a-form-item v-if="assigneeType === 4" label="表单变量" required>
                <a-select
                  v-model:value="dataForm.notifyTiming.target.formField"
                  allow-clear
                  show-search
                  placeholder="选择用户类字段"
                  :options="fieldSelectOptions"
                  style="max-width: 360px" />
              </a-form-item>
              <a-form-item v-if="[5, 9, 10].includes(assigneeType)">
                <a-alert type="warning" show-icon message="该类型暂按「创建人」发送，后续可扩展；建议先用指定成员 / 发起者本人 / 上级责任人 / 表单变量。" />
              </a-form-item>
              <a-form-item label="提前天数">
                <a-checkbox-group v-model:value="dataForm.notifyTiming.daysBefore" :options="dayOptions" />
              </a-form-item>
              <a-form-item label="每日发送时刻">
                <a-time-picker
                  v-model:value="dataForm.notifyTiming.sendTime"
                  format="HH:mm"
                  value-format="HH:mm"
                  placeholder="选择时刻"
                  style="width: 160px" />
              </a-form-item>
              <a-form-item label="进入高危时推送">
                <a-switch v-model:checked="dataForm.notifyTiming.enterHighPush" />
              </a-form-item>
            </template>
            <a-form-item label="临期天数">
              <div class="risk-row">
                <span>高危</span>
                <a-input-number v-model:value="dataForm.riskHigh" :min="0" :max="365" />
                <span>中</span>
                <a-input-number v-model:value="dataForm.riskMid" :min="0" :max="365" />
                <span>低</span>
                <a-input-number v-model:value="dataForm.riskLow" :min="0" :max="365" />
              </div>
            </a-form-item>
            <a-form-item label="控制台高危弹窗">
              <a-switch v-model:checked="dataForm.popupEnabled" />
            </a-form-item>
          </a-form>
        </div>
      </div>

      <div class="step-footer">
        <a-button :disabled="activeStep === 0" @click="prevStep">上一步</a-button>
        <a-button type="primary" v-if="activeStep < 3" @click="nextStep">下一步</a-button>
      </div>
    </div>
    <MsgTemplateDetail @register="registerMsgDetail" />
  </BasicPopup>
</template>

<style scoped lang="scss">
.biz-todo-form {
  padding: 8px 28px 20px;
}

.biz-todo-steps {
  margin-bottom: 20px;
  padding: 12px 16px;
  background: #fafafa;
  border-radius: 8px;
}

.step-panel {
  min-height: 360px;
}

.step-body {
  max-width: 760px;
  margin: 0 auto;
}

.step-body-wide {
  max-width: 920px;
}

.field-toolbar {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 16px;

  .ant-alert {
    flex: 1;
    min-width: 240px;
  }
}

.field-actions {
  display: flex;
  gap: 4px;
  flex-shrink: 0;
}

.field-grid {
  width: 100%;
  padding: 12px 16px;
  background: #fafafa;
  border: 1px solid #f0f0f0;
  border-radius: 8px;
}

.section-title {
  margin-bottom: 12px;
  font-size: 14px;
  font-weight: 600;
  color: rgba(0, 0, 0, 0.85);
}

.risk-row {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  align-items: center;
}

.assignee-radio {
  display: flex;
  flex-wrap: wrap;
  gap: 8px 16px;
}

.step-footer {
  display: flex;
  gap: 12px;
  justify-content: space-between;
  margin-top: 24px;
  padding-top: 16px;
  border-top: 1px solid #f0f0f0;
}

.form-tip {
  margin-top: 8px;
  color: rgba(0, 0, 0, 0.45);
  font-size: 12px;
  line-height: 1.5;
}

.mb-3 {
  margin-bottom: 12px;
}

.notify-param-table {
  margin-top: 4px;
  max-width: 720px;
}

.link-text {
  margin: 0;
  color: #1677ff;
  cursor: pointer;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.parameter-box {
  overflow: hidden;
  color: rgba(0, 0, 0, 0.65);
  line-height: 32px;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.param-source-select {
  width: 100%;
  max-width: 220px;
}
</style>

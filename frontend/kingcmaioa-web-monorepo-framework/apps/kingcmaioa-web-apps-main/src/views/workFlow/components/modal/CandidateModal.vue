<script lang="ts" setup>
import type { FormInstance } from 'ant-design-vue';

import { computed, nextTick, reactive, ref, toRefs } from 'vue';

import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { cloneDeep } from '@kingcmaioa/utils';

import { omit } from 'lodash-es';

import { getCandidateUser } from '#/api/workFlow/task';
import { QueryUserSelect } from '#/components/CommonModal';

interface State {
  dataForm: any;
  defaultCandidateList: any[];
  branchList: any[];
  isCustomCopy: boolean;
  formData: any;
  eventType: string;
  loading: boolean;
  operatorId: string;
  oneSelfEndApproval: boolean;
  isFreeCode: boolean;
}

const emit = defineEmits(['register', 'confirm']);

const defaultDataForm = {
  copyIds: [],
  branchList: [],
  candidateList: [],
  freeFlowConfig: {
    isEnd: false,
    approvers: [],
    counterSign: 0,
    counterSignConfig: {
      auditType: 1, // 1:按百分比  2:按人数
      auditRatio: 100,
      auditNum: 1,
      rejectType: 0,
      rejectRatio: 10,
      rejectNum: 1,
      calculateType: 1, // 会签计算规则  1：实时计算  2：延后计算
    },
  },
};
const formElRef = ref<FormInstance>();
const state = reactive<State>({
  dataForm: cloneDeep(defaultDataForm),
  defaultCandidateList: [],
  branchList: [],
  isCustomCopy: false,
  formData: {},
  eventType: '',
  loading: false,
  operatorId: '',
  oneSelfEndApproval: false,
  isFreeCode: false,
});
const { dataForm, isCustomCopy, loading, operatorId, branchList } = toRefs(state);
const [registerModal, { changeOkLoading }] = useModalInner(init);
const auditTypeOptions = [
  { id: 1, fullName: '按百分比' },
  { id: 2, fullName: '按人数' },
];
const calculateTypeOptions = [
  { id: 1, fullName: '实时计算' },
  { id: 2, fullName: '延后计算' },
];
const rejectTypeOptions = [{ id: 0, fullName: '无' }, ...auditTypeOptions];

const getTitle = computed(() => {
  const hasApproval =
    (state.isFreeCode && !state.dataForm?.freeFlowConfig?.isEnd) ||
    state.oneSelfEndApproval ||
    state.dataForm?.candidateList?.length ||
    state.branchList?.length;
  return hasApproval ? '下个审批人设置' : '提交审核';
});

function init(data) {
  changeOkLoading(false);
  state.loading = true;
  state.isCustomCopy = data.isCustomCopy;
  state.eventType = data.eventType;
  state.formData = data.formData;
  state.operatorId = data.operatorId;
  state.dataForm.copyIds = [];
  state.dataForm.candidateList = [];
  state.dataForm.branchList = [];
  state.dataForm = cloneDeep(defaultDataForm);
  state.branchList = data.branchList.map((o) => ({ ...omit(o, ['nodeCode', 'nodeName']), id: o.nodeCode, fullName: o.nodeName }));
  state.defaultCandidateList = data.candidateList.map((o) => ({
    ...o,
    label: '审批人',
    value: [],
    rules: o.selected ? [] : [{ required: true, message: '必填', trigger: 'change', type: 'array' }],
  }));
  state.dataForm.candidateList = state.defaultCandidateList;
  state.oneSelfEndApproval = data.oneSelfEndApproval;
  state.isFreeCode = data.isFreeCode;
  nextTick(() => {
    state.loading = false;
    formElRef.value?.clearValidate();
  });
}
async function handleSubmit() {
  try {
    const values = await formElRef.value?.validate();
    if (!values) return;
    const candidateList = {};
    for (let i = 0; i < state.dataForm.candidateList.length; i++) {
      candidateList[state.dataForm.candidateList[i].nodeCode] = state.dataForm.candidateList[i].value;
    }
    changeOkLoading(true);
    let data: any = {
      candidateList,
      copyIds: state.dataForm.copyIds.join(','),
      branchList: state.dataForm.branchList,
      eventType: state.eventType,
    };
    if (state.isFreeCode) {
      data = { freeFlowConfig: state.dataForm.freeFlowConfig };
      if (state.dataForm.freeFlowConfig.isEnd) {
        data = {
          candidateList,
          copyIds: state.dataForm.copyIds.join(','),
          branchList: state.dataForm.branchList,
          eventType: state.eventType,
          freeFlowConfig: {
            isEnd: true,
          },
        };
      }
    }
    emit('confirm', data);
  } catch {}
}
function onClose() {
  state.dataForm.copyIds = [];
  state.dataForm.candidateList = [];
}
function onBranchChange(val) {
  if (!val.length) return (state.dataForm.candidateList = state.defaultCandidateList);
  const list: any[] = [];
  for (const element of val) {
    inner: for (let j = 0; j < state.branchList.length; j++) {
      const o = state.branchList[j];
      if (element === o.id && o.isCandidates) {
        list.push({
          nodeCode: o.id,
          nodeName: o.fullName,
          isCandidates: o.isCandidates,
          label: '审批人',
          value: [],
          rules: o.selected ? [] : [{ required: true, message: `必填`, trigger: 'change', type: 'array' }],
        });
        break inner;
      }
    }
  }
  state.dataForm.candidateList = [...state.defaultCandidateList, ...list];
}
function onSignNumberChange(val, key) {
  if (val) return;
  dataForm.value.formConf.counterSignConfig[key] = 1;
}
const getLabelWidth = () => {
  const hasCandidate = dataForm.value.candidateList.length > 0 || branchList.value.length > 0;
  if (hasCandidate && (dataForm.value.freeFlowConfig.isEnd || !state.isFreeCode)) return '130px';
  return '80px';
};
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" @ok="handleSubmit" :min-height="52" destroy-on-close @cancel="onClose">
    <a-form
      :colon="false"
      :label-col="{
        style: {
          width: getLabelWidth(),
        },
      }"
      :model="dataForm"
      class="free-modal-form"
      ref="formElRef"
      v-if="!loading">
      <a-form-item v-if="state.oneSelfEndApproval" class="flex justify-center">
        <a-radio-group v-model:value="dataForm.freeFlowConfig.isEnd" button-style="solid">
          <a-radio-button class="free-radio-label" :value="false">添加审批节点</a-radio-button>
          <a-radio-button class="free-radio-label" :value="true">不添加审批节点</a-radio-button>
        </a-radio-group>
      </a-form-item>
      <template v-if="!dataForm.freeFlowConfig.isEnd && state.isFreeCode">
        <a-form-item label="审批人" :name="['freeFlowConfig', 'approvers']" :rules="[{ required: true, message: '请选择审批人' }]">
          <kingcmaioa-user-select v-model:value="dataForm.freeFlowConfig.approvers" multiple allow-clear />
        </a-form-item>
        <a-form-item label="审批方式" :name="['freeFlowConfig', 'counterSign']">
          <a-radio-group v-model:value="dataForm.freeFlowConfig.counterSign">
            <a-radio :value="0">或签</a-radio>
            <a-radio :value="1">会签</a-radio>
            <a-radio :value="2">依次审批</a-radio>
          </a-radio-group>
        </a-form-item>
        <a-form-item v-if="dataForm.freeFlowConfig.counterSign == 1" label="">
          <div class="countersign-label mb-[10px]">设置会签流转规则</div>
          <div class="countersign-cell mb-[10px]">
            <span class="inline-block w-[72px]">同意规则</span>
            <kingcmaioa-select v-model:value="dataForm.freeFlowConfig.counterSignConfig.auditType" :options="auditTypeOptions" class="!w-[120px]" />
            <a-select
              v-model:value="dataForm.freeFlowConfig.counterSignConfig.auditRatio"
              class="!w-[120px]"
              v-if="dataForm.freeFlowConfig.counterSignConfig.auditType === 1">
              <a-select-option v-for="item in 10" :key="item" :value="item * 10">{{ `${item * 10}%` }}</a-select-option>
            </a-select>
            <a-input-number
              class="!w-[120px]"
              v-model:value="dataForm.freeFlowConfig.counterSignConfig.auditNum"
              placeholder="请输入"
              :precision="0"
              :min="1"
              @change="onSignNumberChange($event, 'auditNum')"
              v-if="dataForm.freeFlowConfig.counterSignConfig.auditType === 2" />
            <span class="ml-[8px]">进入下一节点</span>
          </div>
          <div class="countersign-cell">
            <span class="inline-block w-[72px]">不同意规则</span>
            <kingcmaioa-select v-model:value="dataForm.freeFlowConfig.counterSignConfig.rejectType" :options="rejectTypeOptions" class="!w-[120px]" />
            <a-select
              v-model:value="dataForm.freeFlowConfig.counterSignConfig.rejectRatio"
              class="!w-[120px]"
              v-if="dataForm.freeFlowConfig.counterSignConfig.rejectType === 1">
              <a-select-option v-for="item in 10" :key="item" :value="item * 10">{{ `${item * 10}%` }}</a-select-option>
            </a-select>
            <a-input-number
              class="!w-[120px]"
              v-model:value="dataForm.freeFlowConfig.counterSignConfig.rejectNum"
              placeholder="请输入"
              :precision="0"
              :min="1"
              @change="onSignNumberChange($event, 'rejectNum')"
              v-if="dataForm.freeFlowConfig.counterSignConfig.rejectType === 2" />
            <span class="ml-[8px]" v-if="dataForm.freeFlowConfig.counterSignConfig.rejectType">时拒绝</span>
          </div>
        </a-form-item>
        <a-form-item v-if="dataForm.freeFlowConfig.counterSign == 1">
          <template #label>计算方式<BasicHelp :text="['实时计算：审批过程中实时进行规则判断', '延后计算：在所有审批人审批完成后进行规则判断']" /></template>
          <kingcmaioa-radio v-model:value="dataForm.freeFlowConfig.counterSignConfig.calculateType" :options="calculateTypeOptions" />
        </a-form-item>
      </template>
      <div v-if="state?.isFreeCode ? dataForm.freeFlowConfig.isEnd : true">
        <a-form-item
          label="分支选择"
          name="branchList"
          :rules="[{ required: true, message: `必填`, trigger: 'change', type: 'array' }]"
          v-if="branchList.length">
          <kingcmaioa-select
            v-model:value="dataForm.branchList"
            multiple
            placeholder="请选择"
            allow-clear
            @change="onBranchChange"
            :options="branchList"
            show-search />
        </a-form-item>
        <template v-for="(item, i) in dataForm.candidateList" :key="i">
          <a-form-item :label="item.nodeName + item.label" :name="['candidateList', i, 'value']" :rules="item.rules">
            <QueryUserSelect
              v-model:value="item.value"
              multiple
              :query="{ ...state.formData, nodeCode: item.nodeCode, operatorId }"
              :api="getCandidateUser"
              modal-title="候选人员" />
          </a-form-item>
          <a-form-item label="已选审批人" v-if="item.selected" class="candidate-selected">
            <kingcmaioa-textarea v-model:value="item.selected" :auto-size="{ minRows: 1, maxRows: 4 }" disabled />
          </a-form-item>
        </template>
        <a-form-item label="抄送人员" name="copyIds" v-if="isCustomCopy">
          <kingcmaioa-user-select v-model:value="dataForm.copyIds" multiple allow-clear />
        </a-form-item>
      </div>
    </a-form>
  </BasicModal>
</template>

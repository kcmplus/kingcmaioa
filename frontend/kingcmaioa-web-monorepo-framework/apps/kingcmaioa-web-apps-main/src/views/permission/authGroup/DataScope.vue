<script lang="ts" setup>
import { computed, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { getDataScope, saveDataScope } from '#/api/kcg/dataScope';

interface State {
  groupId: string;
  groupName: string;
  scopeType: string;
}

const emit = defineEmits(['register', 'reload']);
const { createMessage } = useMessage();
const state = reactive<State>({
  groupId: '',
  groupName: '',
  scopeType: 'self',
});

const options = [
  { value: 'self', label: '仅本人', desc: '销售人员只能查看自己创建的门店与订单' },
  { value: 'subordinate', label: '本人及下属', desc: '主管可切换查看本人及下属销售人员的门店与订单' },
  { value: 'all', label: '全部', desc: '可切换查看全部销售人员的门店与订单' },
];

const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => `${state.groupName || '权限组'} · 门店数据权限`);

function init(data) {
  state.groupId = data?.id || '';
  state.groupName = data?.fullName || '';
  state.scopeType = 'self';
  if (!state.groupId) return;
  changeLoading(true);
  getDataScope(state.groupId)
    .then((res) => {
      state.scopeType = res?.data?.scopeType || 'self';
      changeLoading(false);
    })
    .catch(() => changeLoading(false));
}

async function handleSubmit() {
  if (!state.groupId) return;
  changeOkLoading(true);
  saveDataScope({ groupId: state.groupId, scopeType: state.scopeType })
    .then((res) => {
      createMessage.success(res?.data?.msg || '保存成功');
      changeOkLoading(false);
      closeModal();
      emit('reload');
    })
    .catch(() => changeOkLoading(false));
}
</script>

<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" :width="560" @ok="handleSubmit">
    <div class="kcg-data-scope">
      <div class="kcg-data-scope-tip">该配置决定该权限组成员在「门店管理 → 门店订单」中可查看的数据范围。</div>
      <a-radio-group v-model:value="state.scopeType" class="kcg-data-scope-group">
        <label v-for="opt in options" :key="opt.value" class="kcg-data-scope-item" :class="{ active: state.scopeType === opt.value }">
          <a-radio :value="opt.value" />
          <span class="kcg-data-scope-body">
            <span class="kcg-data-scope-label">{{ opt.label }}</span>
            <span class="kcg-data-scope-desc">{{ opt.desc }}</span>
          </span>
        </label>
      </a-radio-group>
    </div>
  </BasicModal>
</template>

<style lang="scss" scoped>
.kcg-data-scope-tip {
  margin-bottom: 12px;
  font-size: 13px;
  line-height: 1.6;
  color: #6b7280;
}

.kcg-data-scope-group {
  display: flex;
  flex-direction: column;
  gap: 10px;
  width: 100%;
}

.kcg-data-scope-item {
  display: flex;
  align-items: flex-start;
  gap: 10px;
  padding: 12px 14px;
  border: 1px solid #e8eaf0;
  border-radius: 10px;
  cursor: pointer;
  transition: border-color 0.15s, background 0.15s;

  &:hover {
    border-color: #d9d0ff;
  }

  &.active {
    border-color: #7c6bf0;
    background: #f7f5ff;
  }
}

.kcg-data-scope-body {
  display: flex;
  flex-direction: column;
}

.kcg-data-scope-label {
  font-size: 14px;
  font-weight: 600;
  color: #1f2937;
}

.kcg-data-scope-desc {
  margin-top: 2px;
  font-size: 12px;
  color: #9ca3af;
}
</style>

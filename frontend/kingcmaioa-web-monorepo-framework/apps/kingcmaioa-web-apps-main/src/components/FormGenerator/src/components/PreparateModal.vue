<script lang="ts" setup>
import { computed, reactive, toRefs } from 'vue';

import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { cloneDeep } from 'lodash-es';

interface State {
  addPreparate: any;
  editPreparate: any;
  activeKey: string;
  drawingOptions: any[];
}

const emit = defineEmits(['register', 'confirm']);
const defaultPreparate = {
  noShowList: [],
  requiredList: [],
  disabledList: [],
};
const state = reactive<State>({
  addPreparate: {},
  editPreparate: {},
  activeKey: 'add',
  drawingOptions: [],
});
const { activeKey, drawingOptions } = toRefs(state);
const [registerModal, { closeModal }] = useModalInner(init);
const formItems = [
  { fullName: '隐藏', id: 'noShowList' },
  { fullName: '必填', id: 'requiredList' },
  { fullName: '禁用', id: 'disabledList' },
];

const getFormData = computed(() => (state.activeKey == 'add' ? state.addPreparate : state.editPreparate));

function init(data) {
  state.activeKey = 'add';
  state.addPreparate = cloneDeep(data.addPreparate || defaultPreparate);
  state.editPreparate = cloneDeep(data.editPreparate || defaultPreparate);
  state.drawingOptions = cloneDeep(data.drawingOptions) || [];
}

function handleSubmit() {
  emit('confirm', { addPreparate: state.addPreparate, editPreparate: state.editPreparate });
  closeModal();
}
</script>
<template>
  <BasicModal v-bind="$attrs" width="600px" class="kingcmaioa-preparate-modal" @register="registerModal" title="表单规则配置" @ok="handleSubmit" destroy-on-close>
    <div class="preparate-contain">
      <a-tabs v-model:active-key="activeKey" class="kingcmaioa-content-wrapper-tabs">
        <a-tab-pane key="add" tab="新增规则" />
        <a-tab-pane key="edit" tab="编辑规则" />
      </a-tabs>
      <a-form :colon="false" class="px-[20px] pt-[20px]">
        <p class="pb-[20px]">当满足表单{{ activeKey == 'add' ? '新增' : '编辑' }}时，执行以下动作：</p>
        <template v-for="item in formItems" :key="item.fullName">
          <a-form-item :label="item.fullName">
            <kingcmaioa-select v-model:value="getFormData[item.id]" :options="drawingOptions" multiple allow-clear show-search />
          </a-form-item>
        </template>
      </a-form>
    </div>
  </BasicModal>
</template>
<style lang="scss">
.kingcmaioa-preparate-modal {
  .ant-modal-body {
    & > .scrollbar {
      padding: 20px;
      overflow: hidden;

      .preparate-contain {
        border: 1px solid var(--border-color-base);
        border-radius: 5px;
      }
    }
  }
}
</style>

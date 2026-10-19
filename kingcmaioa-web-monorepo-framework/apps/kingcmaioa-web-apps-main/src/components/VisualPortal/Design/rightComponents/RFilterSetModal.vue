<script lang="ts" setup>
import { computed, nextTick, reactive, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { cloneDeep } from 'lodash-es';

interface State {
  layout: any[];
  isIndeterminate: boolean;
  checkAll: boolean;
  selectedRowKeys: any[];
  formData: any;
  rowIndex: number;
}
const emit = defineEmits(['register', 'change']);
const state = reactive<State>({
  layout: [],
  isIndeterminate: false,
  checkAll: false,
  selectedRowKeys: [],
  formData: {},
  rowIndex: 0,
});
const { createMessage } = useMessage();
const [registerModal, { closeModal }] = useModalInner(init);

const getSelectedRows = computed(() => {
  return state.layout.filter((o) => state.selectedRowKeys.includes(o.id));
});

function init(data) {
  state.layout = cloneDeep(data.layout) || [];
  state.rowIndex = data.rowIndex || 0;
  const selectList = cloneDeep(data.filterInfo) || [];
  for (const selectedItem of selectList) {
    for (let j = 0; j < state.layout.length; j++) {
      if (state.layout[j].id === selectedItem.id) {
        state.layout[j].field = selectedItem.field;
        break;
      }
    }
  }
  state.selectedRowKeys = selectList.map((o) => o.id) || [];
  handleCheckedChange(state.selectedRowKeys);
}
function handleCheckAllChange(e) {
  const val = e.target.checked;
  state.selectedRowKeys = val ? state.layout.map((o) => o.id) : [];
  state.isIndeterminate = false;
}
function handleCheckedChange(val) {
  const checkedCount = val.length;
  state.checkAll = !!checkedCount && checkedCount === state.layout.length;
  state.isIndeterminate = !!checkedCount && checkedCount < state.layout.length;
}
function handleSubmit() {
  const selectList = unref(getSelectedRows);
  if (!selectList?.length) return createMessage.warning('请选择筛选图表');
  for (const element of selectList) {
    if (!element.field) return createMessage.warning('请选择筛选图表');
  }
  emit('change', selectList, state.rowIndex);
  nextTick(() => closeModal());
}
</script>
<template>
  <BasicModal
    v-bind="$attrs"
    width="600px"
    class="kingcmaioa-modal-portal filter-set-modal"
    @register="registerModal"
    title="筛选器设置"
    @ok="handleSubmit"
    destroy-on-close>
    <div class="filter-set-contain">
      <div class="filter-set-left">
        <p>请选择筛选图表</p>
        <ScrollContainer>
          <div class="options-contain">
            <template v-if="state.layout.length">
              <a-checkbox class="options-item" v-model:checked="state.checkAll" :indeterminate="state.isIndeterminate" @change="handleCheckAllChange">
                全选
              </a-checkbox>
              <a-checkbox-group v-model:value="state.selectedRowKeys" @change="handleCheckedChange">
                <a-checkbox v-for="item in state.layout" :key="item.id" :value="item.id" class="options-item">
                  {{ item.fullName }}
                </a-checkbox>
              </a-checkbox-group>
            </template>
            <div class="empty" v-else>当前无可用图表，请添加图表或修改已有图表配置</div>
          </div>
        </ScrollContainer>
      </div>
      <div class="filter-set-right">
        <p>请选择图表参数，筛选器的输入即为参数的值：</p>
        <ScrollContainer>
          <div class="options-contain">
            <a-form :colon="false" layout="vertical">
              <a-form-item :label="item.fullName" v-for="item in getSelectedRows" :key="item.id">
                <kingcmaioa-select v-model:value="item.field" :options="item.templateJson" :field-names="{ label: 'field', value: 'field' }" />
              </a-form-item>
            </a-form>
          </div>
        </ScrollContainer>
      </div>
    </div>
  </BasicModal>
</template>
<style lang="scss">
.filter-set-modal {
  .ant-modal-body {
    height: 50vh !important;

    .filter-set-contain {
      display: flex;
      height: 50vh;

      .filter-set-left {
        display: flex;
        flex: 4;
        flex-direction: column;
        height: 100%;
        border-right: 1px solid var(--border-color-base1);

        p {
          flex-shrink: 1;
          padding: 20px 20px 8px;
        }

        .options-contain {
          flex: 1;
          padding: 8px 20px;
          overflow: scroll;

          .empty {
            color: var(--text-color-secondary);
          }

          .options-item {
            width: 100%;
            padding-top: 8px;
          }
        }
      }

      .filter-set-right {
        display: flex;
        flex: 6;
        flex-direction: column;
        height: 100%;

        p {
          flex-shrink: 1;
          padding: 20px 20px 8px;
        }

        .options-contain {
          flex: 1;
          padding: 8px 20px;
          overflow: scroll;
        }
      }
    }
  }
}
</style>

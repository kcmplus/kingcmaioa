<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { setTag } from '#/api/teamwork/document';

interface State {
  tagList: any[];
  ids: string;
  selectValue: string[];
}

const emit = defineEmits(['register', 'reload']);
const { createMessage } = useMessage();
const [registerModal, { changeOkLoading, closeModal }] = useModalInner(init);
const state = reactive<State>({
  tagList: [],
  ids: '',
  selectValue: [],
});
const { tagList, selectValue } = toRefs(state);

function init(data) {
  state.ids = data.ids;
  state.selectValue = state.ids.length === 1 ? data.tagsId : [];
  state.tagList = data.tagList || [];
}
// 保存标签
function handleSubmit() {
  changeOkLoading(true);
  const query = {
    ids: state.ids,
    tagIds: state.selectValue.join(','),
  };
  setTag(query)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      closeModal();
      emit('reload');
    })
    .catch(() => {
      changeOkLoading(false);
    });
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="标签" :width="450" @ok="handleSubmit" class="kingcmaioa-tag-tree-modal" ok-text="确定">
    <div class="h-[350px]">
      <a-checkbox-group v-if="tagList.length" v-model:value="selectValue">
        <div v-for="(item, index) in tagList" class="checkbox_item" :key="index">
          <div class="tag_label">
            <span :class="item.icon" class="tag_icon" :style="{ color: item.backgroundColor || '#008cff' }"></span>
            <span class="tag_name"> {{ item.fullName }}</span>
          </div>
          <a-checkbox :value="item.id" class="tag-checkbox" />
        </div>
      </a-checkbox-group>
      <kingcmaioa-empty v-if="!tagList.length" />
    </div>
  </BasicModal>
</template>
<style lang="scss">
.kingcmaioa-tag-tree-modal {
  .ant-modal-body {
    & > .scrollbar {
      padding: 20px !important;
    }
  }

  .checkbox_item {
    display: flex;
    align-items: center;
    width: 100%;
    padding: 10px 0;

    .tag_label {
      display: flex;
      align-items: center;
    }

    .tag_icon {
      display: inline-block;
      width: 30px;
      height: 30px;
      margin: 0 auto;
      font-size: 16px;
      line-height: 30px;
      text-align: center;
    }

    .tag_name {
      display: inline-block;
      margin-left: 6px;
      text-align: left;
    }
  }

  .tag-checkbox {
    display: flex !important;
    flex-direction: row-reverse;
    justify-content: space-between;
    width: 100% !important;

    .tag-label {
      display: flex;
      gap: 6px;
      align-items: center;
      justify-content: flex-start;
    }

    /* 确保复选框本身在右侧 */
    :deep(.ant-checkbox) {
      margin-left: 8px;
    }
  }
}
</style>

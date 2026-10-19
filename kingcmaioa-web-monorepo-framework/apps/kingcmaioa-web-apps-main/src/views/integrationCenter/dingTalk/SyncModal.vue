<script lang="ts" setup>
import { computed, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { synThirdInfo, updateSocialsConfig } from '#/api/system/sysConfig';
import { $t } from '#/locales';

interface State {
  synData: any;
  upLoading: boolean;
  downLoading: boolean;
}
const props = defineProps(['type', 'departmentId', 'baseForm']);

const emit = defineEmits(['register', 'update']);
const state = reactive<State>({
  synData: {},
  upLoading: false,
  downLoading: false,
});
const { upLoading, downLoading } = toRefs(state);
const [registerModal, { closeModal }] = useModalInner(init);
const { createConfirm, createMessage } = useMessage();
const appName = ['', '企业微信', '钉钉', '飞书'];
const getName = computed(() => appName[props.type]);
function init(data) {
  state.synData = data;
}
// 同步
function handleSync(type) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '同步以后会丢失现有数据，是否继续?',
    onOk: () => {
      type == 0 ? (state.upLoading = true) : (state.downLoading = true);
      const query = {
        type,
        departmentId: props.departmentId,
        thirdType: props.type,
        dataType: state.synData.synType == '组织' ? 1 : 2,
      };
      updateSocialsConfig(props.baseForm).then(() => {
        synThirdInfo(query)
          .then((res) => {
            type == 0 ? (state.upLoading = false) : (state.downLoading = false);
            closeModal();
            if (res.msg === '正在进行同步,请稍等') return createMessage.success(res.msg);
            Object.assign(state.synData, res.data);
            emit('update', state.synData);
            createMessage.success('同步成功');
          })
          .catch(() => {
            type == 0 ? (state.upLoading = false) : (state.downLoading = false);
          });
      });
    },
  });
}
</script>

<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="数据同步" :footer="null" :width="470" class="sync-dialog">
    <div class="add-item">
      <i class="add-icon syn-icon icon-ym icon-ym-upload"></i>
      <div class="add-txt">
        <p class="add-title">同步到{{ getName }}</p>
        <p class="add-desc">把系统数据同步到{{ getName }}</p>
        <p class="add-desc">同步后，会将{{ getName }}的原有数据删除</p>
      </div>
      <a-button type="primary" @click="handleSync(0)" :loading="upLoading" :disabled="downLoading">同步</a-button>
    </div>
    <div class="add-item !mb-[40px]">
      <i class="add-icons syn-icon icon-ym icon-ym-download"></i>
      <div class="add-txt">
        <p class="add-title">同步到系统</p>
        <p class="add-desc">把{{ getName }}同步到系统</p>
        <p class="add-desc">同步后，会将系统的原有数据删除</p>
      </div>
      <a-button type="primary" @click="handleSync(1)" :loading="downLoading" :disabled="upLoading">同步</a-button>
    </div>
  </BasicModal>
</template>
<style lang="scss" scoped>
.sync-dialog {
  .add-item {
    display: flex;
    align-items: center;
    width: 100%;
    height: 100px;
    margin-bottom: 20px;
    cursor: pointer;

    .add-icon {
      color: #08c0f8 !important;
      background: #75d8f791 !important;
    }

    .syn-icon {
      flex-shrink: 0;
      width: 56px;
      height: 56px;
      margin-right: 10px;
      font-size: 30px;
      line-height: 56px;
      color: #0eac5c;
      text-align: center;
      background: #cefae2;
      border-radius: 50%;
    }

    .add-txt {
      flex: 1;
      height: 56px;

      p {
        line-height: 25px;
      }

      .add-title {
        margin-bottom: 6px;
        font-size: 18px;
        font-weight: bold;
      }

      .add-desc {
        width: 220px;
        font-size: 12px;
        color: #8d8989;
      }
    }
  }
}
</style>

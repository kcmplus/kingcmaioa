<script lang="ts" setup>
import { computed, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { MonacoEditor } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { cloneDeep } from 'lodash-es';

import { defaultJson, handleValidateApiInfo } from '../helper';
import ApiBaseInfo from './ApiBaseInfo.vue';

interface State {
  dataEchoJson: any;
  type: number;
  parameterJson: any[];
  fieldTreeData: any[];
}

const emit = defineEmits(['register', 'confirm']);
const state = reactive<State>({
  dataEchoJson: defaultJson,
  type: 1,
  parameterJson: [],
  fieldTreeData: [],
});
const { createMessage } = useMessage();
const [registerModal, { closeModal }] = useModalInner(init);

const getApiBaseInfoBindValues = computed(() => ({
  apiData: state.dataEchoJson.apiData,
  parameterJson: state.parameterJson,
  showDataEcho: true,
  fieldTreeData: state.fieldTreeData,
}));
const getTitle = computed(() => (state.type == 1 ? 'SQL语句' : '回显接口'));

function init(data) {
  state.type = data.type || 1;
  state.dataEchoJson = data.dataEchoJson || cloneDeep(defaultJson);
  state.parameterJson = data.parameterJson || [];
  state.fieldTreeData = data.fieldTreeData || [];
}
async function handleSubmit() {
  try {
    if (state.type == 1 && !state.dataEchoJson.sqlData.sql) return createMessage.warning('请输入数据回显SQL');
    if (state.type == 2 && !state.dataEchoJson.apiData.url) return createMessage.warning('请输入接口路径');
    if (state.type == 1 && state.dataEchoJson.sqlData.sql.includes('select * from')) return createMessage.warning('请输入正确SQL');
    handleValidateApiInfo(state.dataEchoJson.apiData);
    emit('confirm', state.dataEchoJson);
    closeModal();
  } catch (error: any) {
    createMessage.warning(error?.message);
  }
}
</script>
<template>
  <BasicModal
    class="kingcmaioa-data-echo-modal"
    :width="state.type == 1 ? '800px' : '1000px'"
    v-bind="$attrs"
    @register="registerModal"
    :title="getTitle"
    @ok="handleSubmit"
    destroy-on-close>
    <template v-if="state.type == 1">
      <div class="header-contain">
        <p>数据回显用于需要回显数据的场景，如：下拉选择、单选等选项来源于数据接口且需要回显选中数据，则需要配置回显接口。示例语句如下：</p>
        <p>单表语句：select id,name from table</p>
        <p>连表语句：select id,name from a left join b on a.id=b.id</p>
        <p>禁止使用select * from 语句</p>
      </div>
      <MonacoEditor class="contain" v-model="state.dataEchoJson.sqlData.sql" language="javascript" />
    </template>
    <template v-else>
      <div class="header-contain">
        <p>数据回显用于需要回显数据的场景，如：下拉选择、单选等选项来源于数据接口且需要回显选中数据，则需要配置回显接口。</p>
        <p>当接口中带上参数“showAll”则表示查询全部数据，反之则根据回显参数查询单条数据。</p>
      </div>
      <ApiBaseInfo v-bind="getApiBaseInfoBindValues" />
    </template>
  </BasicModal>
</template>
<style lang="scss">
.kingcmaioa-data-echo-modal {
  .ant-modal-body > .scrollbar {
    padding: 20px;
  }

  .header-contain {
    margin-bottom: 10px;
    color: var(--text-color-secondary);
  }

  .contain {
    height: 500px !important;
    border: 1px solid var(--border-color-base);
    border-radius: 4px;
  }
}
</style>

<script lang="ts" setup>
import { nextTick, reactive, toRefs } from 'vue';

import { useGlobSetting } from '@kingcmaioa/hooks';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';

import { Button } from 'ant-design-vue';

import { getDataServiceParam, getDataServiceRes } from '#/api/systemData/dataService';
import { getDatasetParam, getDatasetRes } from '#/api/systemData/dataset';

interface State {
  id: string;
  title: string;
  url: string;
  tenantId: string;
  responseData: string;
  testLoading: boolean;
  paramList: any[];
  type: string;
}

const state = reactive<State>({
  id: '',
  title: '',
  url: '',
  tenantId: '',
  responseData: '',
  testLoading: false,
  paramList: [],
  type: 'dataset',
});
const { title, url, responseData, paramList, testLoading } = toRefs(state);
const globSetting = useGlobSetting();
const [registerPopup, { changeLoading }] = usePopupInner(init);

function init(data) {
  changeLoading(true);
  state.id = data.id || '';
  state.tenantId = data.tenantId || '';
  state.title = `接口预览 - ${data.fullName || ''}`;
  state.type = data.type || 'dataset';
  state.paramList = [];
  state.responseData = '';
  nextTick(() => {
    const prefix = globSetting.apiURL === '/dev' ? window.location.origin : '';
    state.url = `${prefix}${globSetting.apiURL}/api/system/${state.type == 'dataset' ? 'Dataset' : 'DataInterface'}/${state.id}/Actions/Preview${state.tenantId ? `?tenantId=${state.tenantId}` : ''}`;
    const methods = state.type == 'dataset' ? getDatasetParam : getDataServiceParam;
    methods(state.id)
      .then((res) => {
        state.paramList = res.data;
        changeLoading(false);
      })
      .catch(() => {
        changeLoading(false);
      });
  });
}
function test() {
  state.testLoading = true;
  const query = {
    paramList: state.paramList,
    tenantId: state.tenantId,
    origin: 'preview',
  };
  const methods = state.type == 'dataset' ? getDatasetRes : getDataServiceRes;
  methods(state.id, query, 'none')
    .then((res) => {
      state.testLoading = false;
      state.responseData = JSON.stringify(res, null, 4);
    })
    .catch((error) => {
      state.testLoading = false;
      state.responseData = error.toString();
    });
}
</script>
<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" :title="title">
    <a-form :colon="false" layout="vertical" class="!mx-[10px]">
      <a-form-item label="Request URL">
        <a-input-search v-model:value="url" addon-before="POST" @search="test">
          <template #enterButton>
            <Button :loading="testLoading">测试接口</Button>
          </template>
        </a-input-search>
      </a-form-item>
      <a-form-item label="Request Param" v-if="paramList.length">
        <a-form-item-rest>
          <a-row v-for="item in paramList" :key="item.field" class="mt-[10px]" :gutter="20">
            <a-col :span="6">
              <a-input v-model:value="item.field" placeholder="key" allow-clear readonly />
            </a-col>
            <a-col :span="18">
              <a-input v-model:value="item.defaultValue" placeholder="value" allow-clear />
            </a-col>
          </a-row>
        </a-form-item-rest>
      </a-form-item>
      <a-form-item label="Response Body" class="value-item">
        <a-textarea :value="responseData" :auto-size="{ minRows: 20 }" />
      </a-form-item>
    </a-form>
  </BasicPopup>
</template>

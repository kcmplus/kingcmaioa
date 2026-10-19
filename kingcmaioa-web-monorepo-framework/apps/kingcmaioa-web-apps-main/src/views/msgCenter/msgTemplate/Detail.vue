<script lang="ts" setup>
import { computed, reactive, ref, toRefs } from 'vue';

import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';

import { getInfo } from '#/api/msgCenter/msgTemplate';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';

interface State {
  dataForm: any;
  parameterList: any[];
  allParameterList: any[];
  smsList: any[];
  messageTypeList: any[];
  messageSourceList: any[];
  keyword: string;
}

const state = reactive<State>({
  dataForm: {
    id: '',
    fullName: '',
    enCode: '',
    templateType: 0,
    messageType: '',
    category: [],
    enabledMark: 1,
    sortCode: 0,
    description: '',
    title: '',
    content: '',
    templateCode: '',
    wxSkip: '1',
    xcxAppId: '',
  },
  parameterList: [],
  allParameterList: [],
  smsList: [],
  messageTypeList: [],
  messageSourceList: [],
  keyword: '',
});
const { dataForm, keyword, parameterList, smsList } = toRefs(state);
const formElRef = ref();
const baseStore = useBaseStore();
const [registerPopup, { changeLoading }] = usePopupInner(init);
const parameterColumns = [
  { title: '参数名称', dataIndex: 'field', key: 'field', width: 170, slots: { default: 'field' } },
  { title: '参数说明', dataIndex: 'fieldName', key: 'fieldName', width: 170, slots: { default: 'fieldName' } },
];

const [registerTable] = useVxeTable({
  columns: parameterColumns,
  useSearchForm: false,
  showTableSetting: false,
  pagination: false,
  showHeader: false,
  showIndexColumn: false,
  height: 350,
});

const getSmsParameterColumns = computed(() => {
  const baseColumns: any[] = [
    { title: '序号', dataIndex: 'index', key: 'index', align: 'center', width: 50, customRender: ({ index }) => index + 1 },
    {
      title: '变量',
      dataIndex: 'variable',
      key: 'variable',
      helpMessage: ['阿里云：在【阿里云管理后台-模板管理】维护模板变量参数', '腾讯云：在【腾讯云管理后台-正⽂模板管理】维护模板变量参数'],
    },
    { title: '参数', dataIndex: 'field', key: 'field', width: 200 },
    { title: '标题', dataIndex: 'isTitle', key: 'isTitle', width: 70, align: 'center' },
  ];
  let list: any[] = [];
  if (state.dataForm.messageType == 3) {
    list = baseColumns.filter((o) => o.key != 'isTitle');
  } else {
    list = baseColumns;
    list[1].helpMessage = '在【微信公众号管理后台-广告与服务-模板消息】维护模板参数';
  }
  return list;
});
const isStandardTemplate = computed(() => {
  const { messageType, emailType } = state.dataForm;
  const standardMessageType = ['1', '4', '5', '6', '8'];
  return standardMessageType.includes(messageType) || (messageType == 2 && emailType == 1);
});
const templateLabel = computed(() => {
  const messageType = state.dataForm.messageType;
  return messageType == 2 ? '邮件模版' : messageType == 3 ? '短信模版' : '微信模版';
});

async function init(data) {
  formElRef.value?.resetFields();
  resetForm();
  state.dataForm.id = data.id || '';
  state.messageTypeList = data.msgTypeList || [];
  if (state.dataForm.id) {
    changeLoading(true);
    state.messageSourceList = (await baseStore.getDictionaryData('msgSourceType')) as any[];
    state.messageSourceList.map((o) => (o.id = o.enCode));
    getInfo(state.dataForm.id)
      .then((res) => {
        changeLoading(false);
        state.dataForm = res.data;
        state.parameterList = res.data.templateParamList;
        state.allParameterList = state.parameterList;
        state.smsList = res.data?.variableList?.map((o) => ({ ...o, isTitle: !!o.isTitle })) || [];
        const typeItem = state.messageTypeList.find((item) => {
          return item.enCode == state.dataForm.messageType;
        });
        if (typeItem) state.dataForm.messageTypeVal = typeItem.fullName;
      })
      .catch(() => {
        changeLoading(false);
      });
  }
}
function handleSearch() {
  state.parameterList = state.allParameterList.filter(
    (item) => item.field.toLowerCase().includes(state.keyword.toLowerCase()) || item.fieldName.toLowerCase().includes(state.keyword.toLowerCase()),
  );
}
function resetForm() {
  state.dataForm = {
    id: '',
    fullName: '',
    enCode: '',
    templateType: 0,
    messageType: '',
    messageSource: '',
    enabledMark: 1,
    sortCode: 0,
    description: '',
    title: '',
    content: '',
    templateCode: '',
    wxSkip: 1,
    xcxAppId: '',
  };
  state.smsList = [];
}
</script>
<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" :title="$t('common.detailText')" destroy-on-close>
    <a-form class="!mx-[20px]" :colon="false" :model="dataForm" ref="formElRef" :label-col="{ style: { width: '100px' } }">
      <a-row :gutter="20">
        <a-col :span="12">
          <a-form-item label="名称" name="fullName">
            <p>{{ dataForm.fullName }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="编码" name="enCode">
            <p>{{ dataForm.enCode }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="模板类型">
            <p>{{ dataForm.templateType == '0' ? '自定义模板' : '系统模板' }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="业务类别" name="categoryName">
            <p>{{ dataForm.categoryName }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="接收渠道" name="messageType">
            <p>{{ dataForm.messageTypeVal }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="状态" name="enabledMark">
            <a-switch v-model:checked="dataForm.enabledMark" :checked-value="1" :un-checked-value="0" disabled />
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="排序" name="sortCode">
            <p>{{ dataForm.sortCode }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="说明" name="description">
            <p>{{ dataForm.description }}</p>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <div class="msg-parameter-box">
            <div class="left-pane">
              <div class="left-pane-list">
                <div class="list">
                  <div class="header detail-header">
                    <span>参数名称</span>
                    <span>参数说明</span>
                  </div>
                  <div class="search-box">
                    <a-input-search class="search" v-model:value="keyword" placeholder="输入关键字" allow-clear @input="handleSearch" />
                  </div>
                  <BasicVxeTable @register="registerTable" :data-source="parameterList">
                    <template #field="{ record }">
                      <span class="cursor-pointer" :title="record.field">{{ record.field }}</span>
                    </template>
                    <template #fieldName="{ record }">
                      <span class="cursor-pointer" :title="record.fieldName">{{ record.fieldName }}</span>
                    </template>
                  </BasicVxeTable>
                </div>
              </div>
            </div>
            <div class="right-pane">
              <a-form-item name="emailType" label="模版类型" v-if="dataForm.messageType == 2">
                <p>{{ dataForm.emailType == '0' ? '邮件模版' : '自定义模版' }}</p>
              </a-form-item>
              <template v-if="isStandardTemplate">
                <a-form-item name="title">
                  <template #label>消息标题<BasicHelp text="参数格式：{参数名}" /></template>
                  <p>{{ dataForm.title }}</p>
                </a-form-item>
                <a-form-item name="content" v-if="dataForm.messageType == 2">
                  <template #label>消息内容<BasicHelp text="参数格式：{参数名}" /></template>
                  <p v-html="dataForm.content"></p>
                </a-form-item>
                <a-form-item name="content" v-else-if="dataForm.messageType != 1">
                  <template #label>消息内容<BasicHelp text="参数格式：{参数名}" /></template>
                  <p>{{ dataForm.content }}</p>
                </a-form-item>
              </template>
              <template v-else>
                <a-row :gutter="20">
                  <a-col :span="24">
                    <a-form-item name="templateId" :label="templateLabel">
                      <p>{{ dataForm.templateName }}</p>
                    </a-form-item>
                  </a-col>
                  <a-col :span="12" v-if="dataForm.messageType == 7">
                    <a-form-item label="跳转方式" name="wxSkip">
                      <p>{{ dataForm.wxSkip == 1 ? '小程序' : '页面' }}</p>
                    </a-form-item>
                  </a-col>
                  <a-col :span="12" v-if="dataForm.messageType == 7 && dataForm.wxSkip == 1">
                    <a-form-item name="xcxAppId">
                      <template #label>消息内容<BasicHelp text="请在【微信公众号管理后台-广告与服务-小程序管理】⻚⾯查看小程序ID" /></template>
                      <p>{{ dataForm.xcxAppId }}</p>
                    </a-form-item>
                  </a-col>
                </a-row>
                <div class="msg-pane">
                  <div class="list">
                    <a-table :data-source="smsList" :columns="getSmsParameterColumns" size="small" :pagination="false">
                      <template #bodyCell="{ column, record }">
                        <template v-if="column.key === 'variable'">
                          <p>{{ record.variable }}</p>
                        </template>
                        <template v-if="column.key === 'field'">
                          <p>{{ record.field }}</p>
                        </template>
                        <template v-if="column.key === 'isTitle'">
                          <a-checkbox v-model:checked="record.isTitle" disabled />
                        </template>
                      </template>
                    </a-table>
                  </div>
                </div>
              </template>
            </div>
          </div>
        </a-col>
      </a-row>
    </a-form>
  </BasicPopup>
</template>

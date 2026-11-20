<script lang="ts" setup>
import { computed, reactive, ref, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { cloneDeep, omit } from 'lodash-es';

import { create, getInfo, update } from '#/api/aiCenter/aiMcp';
import { $t } from '#/locales';

interface State {
  dataForm: any;
  dataRule: any;
  mcpJson: any;
  btnLoading: boolean;
}

const emit = defineEmits(['register', 'reload']);
const mcpTypeOptions = [
  { id: 0, fullName: 'SSE' },
  { id: 1, fullName: 'HTTP' },
  { id: 2, fullName: 'STDIO' },
];
const defaultDataForm = {
  id: '',
  fullName: '',
  icon: '',
  description: '',
  mcpType: 0,
  url: '',
  command: '',
};
const defaultMcpJson = {
  url: '',
  headers: [],
  command: '',
  args: [],
  env: [],
};
const headersColumns = [
  { width: 50, title: '序号', align: 'center', customRender: ({ index }) => index + 1 },
  { title: '键', dataIndex: 'id', key: 'id' },
  { title: '值', dataIndex: 'fullName', key: 'fullName' },
  { title: '操作', dataIndex: 'action', key: 'action', width: 50 },
];
const argsColumns = [
  { width: 50, title: '序号', align: 'center', customRender: ({ index }) => index + 1 },
  { title: '参数名称', dataIndex: 'fullName', key: 'fullName' },
  { title: '操作', dataIndex: 'action', key: 'action', width: 50 },
];
const state = reactive<State>({
  dataForm: cloneDeep(defaultDataForm),
  dataRule: {
    fullName: [{ required: true, message: '必填', trigger: 'blur' }],
    icon: [{ required: true, message: '必填', trigger: 'change' }],
    mcpType: [{ required: true, message: '必填', trigger: 'change', type: 'number' }],
    url: [{ required: true, message: '必填', trigger: 'blur' }],
    command: [{ required: true, message: '必填', trigger: 'blur' }],
  },
  mcpJson: cloneDeep(defaultMcpJson),
  btnLoading: false,
});
const { dataForm, dataRule, mcpJson, btnLoading } = toRefs(state);
const formRef = ref();
const { createMessage } = useMessage();
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (state.dataForm?.id ? $t('common.editText') : $t('common.addText')));

function init(data) {
  state.btnLoading = false;
  state.dataForm.id = data.id || '';
  formRef.value?.resetFields();
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id).then((res) => {
      state.dataForm = res.data;
      state.mcpJson = res.data.mcpJson ? JSON.parse(res.data.mcpJson) : cloneDeep(defaultMcpJson);
      state.dataForm.url = state.mcpJson.url;
      state.dataForm.command = state.mcpJson.command;
      changeLoading(false);
    });
  } else {
    state.dataForm = cloneDeep(defaultDataForm);
    state.mcpJson = cloneDeep(defaultMcpJson);
  }
}
async function handleSubmit(isSync = 0) {
  const values = await formRef.value?.validate();
  if (!values) return;
  isSync === 1 ? (state.btnLoading = true) : changeOkLoading(true);
  const formMethod = state.dataForm?.id ? update : create;
  const mcpJson = { ...state.mcpJson, url: state.dataForm.url, command: state.dataForm.command };
  const query = { ...omit(state.dataForm, ['url', 'command']), isSync: !!isSync, mcpJson: JSON.stringify(mcpJson) };
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
      isSync === 1 ? (state.btnLoading = false) : changeOkLoading(false);
      closeModal();
      emit('reload');
    })
    .catch(() => {
      isSync === 1 ? (state.btnLoading = false) : changeOkLoading(false);
    });
}
function handleAddHeaders() {
  state.mcpJson.headers.push({ id: '', fullName: '' });
}
function handleDelheadersItem(index) {
  state.mcpJson.headers.splice(index, 1);
}
function handleAddEnv() {
  state.mcpJson.env.push({ id: '', fullName: '' });
}
function handleDelEnvItem(index) {
  state.mcpJson.env.splice(index, 1);
}
function handleAddArgs() {
  state.mcpJson.args.push({ fullName: '' });
}
function handleDelArgsItem(index) {
  state.mcpJson.args.splice(index, 1);
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" :width="800" show-ok-btn @ok="handleSubmit()" destroy-on-close>
    <a-form :colon="false" :label-col="{ style: { width: '60px' } }" :model="dataForm" :rules="dataRule" ref="formRef">
      <a-form-item label="名称" name="fullName">
        <a-input v-model:value="dataForm.fullName" placeholder="请输入" :maxlength="50" />
      </a-form-item>
      <a-form-item label="图标" name="icon">
        <KingcmaioaUploadImgSingle v-model:value="dataForm.icon" type="AiFile" />
      </a-form-item>
      <a-form-item label="描述" name="description">
        <a-textarea type="textarea" v-model:value="dataForm.description" placeholder="请输入" :rows="3" />
      </a-form-item>
      <a-form-item label="类型" name="mcpType">
        <kingcmaioa-select v-model:value="dataForm.mcpType" :options="mcpTypeOptions" :allow-clear="false" />
      </a-form-item>
      <template v-if="dataForm.mcpType !== 2">
        <a-form-item label="URL" name="url">
          <a-input v-model:value="dataForm.url" placeholder="请输入服务端点URL" />
        </a-form-item>
        <a-form-item label="请求头">
          <a-table :data-source="mcpJson.headers" :columns="headersColumns" size="small" :pagination="false">
            <template #bodyCell="{ column, record, index }">
              <template v-if="column.key === 'id'">
                <a-input v-model:value="record.id" placeholder="请输入" />
              </template>
              <template v-if="column.key === 'fullName'">
                <a-input v-model:value="record.fullName" placeholder="请输入" />
              </template>
              <template v-if="column.key === 'action'">
                <a-button class="action-btn" type="link" color="error" @click="handleDelheadersItem(index)" size="small">删除</a-button>
              </template>
            </template>
            <template #emptyText>
              <p class="leading-[60px]">暂无数据</p>
            </template>
          </a-table>
          <div class="table-add-action" @click="handleAddHeaders()">
            <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">新增</a-button>
          </div>
        </a-form-item>
      </template>
      <template v-if="dataForm.mcpType === 2">
        <a-form-item label="命令" name="command">
          <a-input v-model:value="dataForm.command" placeholder="请输入启动命令(uvx or npx)" />
        </a-form-item>
        <a-form-item label="参数">
          <a-table :data-source="mcpJson.args" :columns="argsColumns" size="small" :pagination="false">
            <template #bodyCell="{ column, record, index }">
              <template v-if="column.key === 'fullName'">
                <a-input v-model:value="record.fullName" placeholder="请输入" />
              </template>
              <template v-if="column.key === 'action'">
                <a-button class="action-btn" type="link" color="error" @click="handleDelArgsItem(index)" size="small">删除</a-button>
              </template>
            </template>
            <template #emptyText>
              <p class="leading-[60px]">暂无数据</p>
            </template>
          </a-table>
          <div class="table-add-action" @click="handleAddArgs()">
            <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">新增</a-button>
          </div>
        </a-form-item>
        <a-form-item label="环境变量">
          <a-table :data-source="mcpJson.env" :columns="headersColumns" size="small" :pagination="false">
            <template #bodyCell="{ column, record, index }">
              <template v-if="column.key === 'id'">
                <a-input v-model:value="record.id" placeholder="请输入" />
              </template>
              <template v-if="column.key === 'fullName'">
                <a-input v-model:value="record.fullName" placeholder="请输入" />
              </template>
              <template v-if="column.key === 'action'">
                <a-button class="action-btn" type="link" color="error" @click="handleDelEnvItem(index)" size="small">删除</a-button>
              </template>
            </template>
            <template #emptyText>
              <p class="leading-[60px]">暂无数据</p>
            </template>
          </a-table>
          <div class="table-add-action" @click="handleAddEnv()">
            <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">新增</a-button>
          </div>
        </a-form-item>
      </template>
    </a-form>
    <template #appendFooter>
      <a-button type="primary" :loading="btnLoading" @click="handleSubmit(1)">确定并同步</a-button>
    </template>
  </BasicModal>
</template>

<script setup lang="ts">
import type { ActionItem, BasicColumn } from '@kingcmaioa/ui/vxeTable';
import type { FormInstance } from 'ant-design-vue';

import { onMounted, reactive, ref, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';
import { getBase64WithFile } from '@kingcmaioa/utils';

import { useUserStore } from '@vben/stores';

import { CheckOutlined } from '@ant-design/icons-vue';

import { createAppSecret, createSign, deleteSign, getAppSecret, getSignList, updateDefaultSign, updateUserInfo } from '#/api/permission/userSetting';
import { delCommonWords, getCommonWordsList } from '#/api/system/commonWords';
import { SignModal } from '#/components/Kingcmaioa';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';
import Form from '#/views/templateCenter/commonWords/Form.vue';

const props = defineProps({
  user: { type: Object, default: () => ({}) },
});
const emit = defineEmits(['updateInfo']);

interface State {
  activeKey: string;
  educationOptions: any[];
  certificatesTypeOptions: any[];
  genderOptions: any[];
  nationOptions: any[];
  signList: any[];
  userForm: any;
  userFormRule: any;
}

const baseStore = useBaseStore();
const userStore = useUserStore();
const { createConfirm, createMessage } = useMessage();
const userFormElRef = ref<FormInstance>();
const signModalRef = ref(null);
const state = reactive<State>({
  activeKey: '1',
  educationOptions: [],
  certificatesTypeOptions: [],
  genderOptions: [],
  nationOptions: [],
  signList: [],
  userForm: {
    realName: '',
    signature: '',
    gender: 1,
    nation: '',
    nativePlace: '',
    certificatesType: '',
    certificatesNumber: '',
    education: '',
    birthday: null,
    telePhone: '',
    landline: '',
    urgentContacts: '',
    urgentTelePhone: '',
    postalAddress: '',
    appSecret: '',
  },
  userFormRule: {
    realName: [{ required: true, message: '姓名不能为空', trigger: 'blur' }],
  },
});
const { activeKey, userForm, educationOptions, certificatesTypeOptions, genderOptions, nationOptions } = toRefs(state);
const columns: BasicColumn[] = [
  { title: '常用语', dataIndex: 'commonWordsText' },
  { title: '使用次数', dataIndex: 'usesNum', width: 80, align: 'center' },
  { title: '状态', dataIndex: 'enabledMark', width: 80, align: 'center', slots: { default: 'enabledMark' } },
];
const [registerForm, { openModal: openFormModal }] = useModal();
const [registerTable, { reload }] = useVxeTable({
  api: getCommonWordsList,
  searchInfo: { commonWordsType: 1 },
  columns,
  actionColumn: {
    width: 100,
    title: '操作',
    dataIndex: 'action',
  },
});

async function getOptions() {
  const educationRes = (await baseStore.getDictionaryData('Education')) as any;
  state.educationOptions = educationRes;
  const certificateTypeRes = (await baseStore.getDictionaryData('certificateType')) as any;
  state.certificatesTypeOptions = certificateTypeRes;
  const sexRes = (await baseStore.getDictionaryData('sex')) as any;
  state.genderOptions = sexRes;
  const nationRes = (await baseStore.getDictionaryData('Nation')) as any;
  state.nationOptions = nationRes;
}
function getInfo() {
  for (const key of Object.keys(state.userForm)) {
    state.userForm[key] = props.user[key];
  }
}
function getSign() {
  getSignList().then((res) => {
    state.signList = res.data || [];
  });
}
function getAppSecretInfo() {
  getAppSecret().then((res) => {
    state.userForm.appSecret = res.data;
  });
}
async function handleSubmit() {
  try {
    const values = await userFormElRef.value?.validate();
    if (!values) return;
    updateUserInfo(state.userForm).then((res) => {
      createMessage.success(res.msg);
      emit('updateInfo');
      userStore.setUserInfo({ userName: state.userForm.realName });
    });
  } catch {}
}
function openSignModal() {
  const signRef = unref(signModalRef) as any;
  signRef?.openModal();
}
function beforeUpload(file: File) {
  const isAccept = /image\/*/.test(file.type);
  if (!isAccept) {
    createMessage.error(`请上传图片`);
    return;
  }
  if (file.size / 1024 > 500) {
    createMessage.error('操作失败，图片大小超出500K');
    return;
  }
  getBase64WithFile(file).then(({ result: thumbUrl }) => {
    addSign(thumbUrl);
  });
  return false;
}
function addSign(signImg) {
  const query = {
    signImg,
    isDefault: 0,
  };
  createSign(query).then((res) => {
    createMessage.success(res.msg);
    getSign();
  });
}
function updateDefault(id, signImg) {
  updateDefaultSign(id)
    .then((res) => {
      createMessage.success(res.msg);
      userStore.setUserInfo({ signImg });
      getSign();
    })
    .catch((_) => {
      getSign();
    });
}
function delSign(id) {
  deleteSign(id).then((res) => {
    createMessage.success(res.msg);
    getSign();
  });
}
function getTableActions(record): ActionItem[] {
  return [
    {
      label: $t('common.editText'),
      onClick: addOrUpdateHandle.bind(null, record.id),
    },
    {
      label: $t('common.delText'),
      color: 'error',
      modelConfirm: {
        onOk: handleDelete.bind(null, record.id),
      },
    },
  ];
}
function addOrUpdateHandle(id = '') {
  openFormModal(true, { id, commonWordsType: 1 });
}
function handleDelete(id) {
  delCommonWords(id).then((res) => {
    createMessage.success(res.msg);
    reload();
  });
}
function saveAppSecret() {
  createAppSecret().then((res) => {
    state.userForm.appSecret = res.data;
    createMessage.success(res.msg);
  });
}
function updateAppSecret() {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '重新生成AppSercret会导致原AppSercret失效，影响正在使用的接口，确认要重新生成AppSercret吗？',
    okText: '确认更新',
    onOk: () => {
      saveAppSecret();
    },
  });
}
function handleTabChange(key) {
  if (key === '4' && !state.userForm?.appSecret) {
    getAppSecretInfo();
  }
}

onMounted(() => {
  getOptions();
  getInfo();
  getSign();
});
</script>

<template>
  <a-tabs v-model:active-key="activeKey" class="userInfo-tabs" @change="handleTabChange">
    <a-tab-pane key="1" tab="个人资料">
      <a-form
        :colon="false"
        label-align="right"
        :model="userForm"
        :rules="state.userFormRule"
        ref="userFormElRef"
        :label-col="{ style: { width: '100px' } }"
        class="pt-[10px]">
        <a-row>
          <a-col :span="12">
            <a-form-item label="姓名" name="realName">
              <a-input v-model:value="userForm.realName" :maxlength="50" placeholder="请输入" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="性别">
              <kingcmaioa-select v-model:value="userForm.gender" :options="genderOptions" placeholder="请选择" :field-names="{ value: 'enCode' }" show-search />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="民族">
              <kingcmaioa-select v-model:value="userForm.nation" :options="nationOptions" placeholder="请选择" show-search />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="籍贯">
              <a-input v-model:value="userForm.nativePlace" :maxlength="50" placeholder="请输入" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="证件类型">
              <kingcmaioa-select v-model:value="userForm.certificatesType" :options="certificatesTypeOptions" placeholder="请选择" show-search />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="证件号码">
              <a-input v-model:value="userForm.certificatesNumber" :maxlength="50" placeholder="请输入" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="文化程度">
              <kingcmaioa-select v-model:value="userForm.education" :options="educationOptions" placeholder="请选择" show-search />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="出生年月">
              <kingcmaioa-date-picker v-model:value="userForm.birthday" placeholder="请选择" format="YYYY-MM-DD" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="办公电话">
              <a-input v-model:value="userForm.telePhone" :maxlength="20" placeholder="请输入" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="办公座机">
              <a-input v-model:value="userForm.landline" :maxlength="50" placeholder="请输入" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="紧急联系">
              <a-input v-model:value="userForm.urgentContacts" :maxlength="50" placeholder="请输入" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="紧急电话">
              <a-input v-model:value="userForm.urgentTelePhone" :maxlength="50" placeholder="请输入" />
            </a-form-item>
          </a-col>
          <a-col :span="24">
            <a-form-item label="通讯地址">
              <a-input v-model:value="userForm.postalAddress" :maxlength="300" placeholder="请输入" />
            </a-form-item>
          </a-col>
          <a-col :span="24">
            <a-form-item label="自我介绍">
              <kingcmaioa-textarea v-model:value="userForm.signature" :maxlength="300" placeholder="请输入" />
            </a-form-item>
          </a-col>
          <a-col :span="24">
            <a-form-item label=" ">
              <a-button type="primary" @click="handleSubmit">保存</a-button>
            </a-form-item>
          </a-col>
        </a-row>
      </a-form>
    </a-tab-pane>
    <a-tab-pane key="2" tab="个人签名">
      <a-row class="sign-list" :gutter="40">
        <a-col :span="6" class="sign-item">
          <div class="sign-item-main">
            <a-dropdown trigger="click">
              <i class="add-icon icon-ym icon-ym-btn-add" @click.prevent></i>
              <template #overlay>
                <a-menu>
                  <a-menu-item key="1" @click="openSignModal">在线签名</a-menu-item>
                  <a-menu-item key="3">
                    <a-upload :show-upload-list="false" accept="image/*" :before-upload="beforeUpload">
                      <div>图片上传</div>
                    </a-upload>
                  </a-menu-item>
                </a-menu>
              </template>
            </a-dropdown>
          </div>
        </a-col>
        <a-col :span="6" class="sign-item" :key="i" v-for="(item, i) in state.signList">
          <div :class="item.isDefault ? 'sign-item-main active' : 'sign-item-main'">
            <img :src="item.signImg" alt="" class="sign-img" />
            <div class="icon-checked" v-if="item.isDefault">
              <CheckOutlined />
            </div>
            <div v-if="!item.isDefault" class="add-button">
              <a-button size="small" @click="delSign(item.id)" class="mr-[10px]">删除</a-button>
              <a-button size="small" type="primary" @click="updateDefault(item.id, item.signImg)">设为默认</a-button>
            </div>
          </div>
        </a-col>
      </a-row>
    </a-tab-pane>
    <a-tab-pane key="3" tab="审批常用语" class="!p-0">
      <BasicVxeTable @register="registerTable">
        <template #tableTitle>
          <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">{{ $t('common.addText') }}</a-button>
        </template>
        <template #enabledMark="{ record }">
          <a-tag :color="record.enabledMark == 1 ? 'success' : 'error'">{{ record.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
        </template>
        <template #action="{ record }">
          <TableAction :actions="getTableActions(record)" />
        </template>
      </BasicVxeTable>
    </a-tab-pane>
    <a-tab-pane key="4" tab="AppSecret" class="!p-0">
      <a-alert message="AppSecret用于第三方系统访问KINGCMAIOA的开放接口" show-icon type="warning" class="mt-[10px]" />
      <a-form :colon="false" label-align="left" :label-col="{ style: { width: '120px' } }" class="m-[24px] px-[10px]">
        <a-form-item label="AppSecret">
          <span v-if="!userForm.appSecret" class="link-text" @click="saveAppSecret()">
            <i class="icon-ym icon-ym-btn-add mr-[4px] text-[12px]"></i>生成密钥</span
          >
          <span class="pr-[20px]" v-if="userForm.appSecret">{{ userForm.appSecret }}</span>
          <span class="link-text" v-if="userForm.appSecret" @click="updateAppSecret()"><i class="icon-ym icon-ym-header-refresh text-[12px]"></i></span>
        </a-form-item>
      </a-form>
    </a-tab-pane>
  </a-tabs>
  <SignModal ref="signModalRef" submit-on-confirm @confirm="getSign" />
  <Form @register="registerForm" @reload="reload" />
</template>
<style lang="scss" scoped>
.userInfo-tabs {
  height: 100%;

  :deep(.ant-tabs-nav) {
    margin: 0;
  }

  :deep(.ant-tabs-content-holder) {
    height: calc(100% - 66px);
    overflow: auto;

    .ant-tabs-content {
      height: 100%;
    }
  }

  .ant-tabs-tabpane {
    padding: 10px;
    overflow-x: hidden;
  }
}

.sign-list {
  padding: 20px 50px 0;
}
</style>

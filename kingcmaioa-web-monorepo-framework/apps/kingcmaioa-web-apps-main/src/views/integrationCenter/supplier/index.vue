<script lang="ts" setup>
import { onMounted, reactive, ref, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';

import { CopyOutlined, DeleteOutlined, DownOutlined, EditOutlined } from '@ant-design/icons-vue';

import { copySupplier, delSupplier, getSupplierInfo, getSupplierList, updateSupplierState } from '#/api/msgCenter/supplier';
import aliYun from '#/assets/images/supplier/aLiYun.png';
import dingding from '#/assets/images/supplier/dingding.png';
import feiShu from '#/assets/images/supplier/feiShu.png';
import qiYeWeiXin from '#/assets/images/supplier/qiYeWeiXin.png';
import tenXunYun from '#/assets/images/supplier/tenXunYun.png';
import weiXin from '#/assets/images/supplier/weiXin.png';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';

import Form from './Form.vue';

defineOptions({ name: 'IntegrationCenterSupplier' });

const categoryList = ref<any[]>([]);
interface State {
  keyword: string;
  loadingTip: string;
  loading: boolean;
  list: any[];
  type: any;
  typeName: string;
}
const baseStore = useBaseStore();
const { createConfirm, createMessage } = useMessage();
const state = reactive<State>({
  keyword: '',
  loadingTip: '',
  loading: false,
  list: [],
  type: 0,
  typeName: '供应商',
});

const typeOption = {
  TencentCloud: { label: '腾讯云', src: tenXunYun },
  AlibabaCloud: { label: '阿里云', src: aliYun },
  Feishu: { label: '飞书', src: feiShu },
  DingTalk: { label: '钉钉', src: dingding },
  WeWork: { label: '企业微信', src: qiYeWeiXin },
  WeMP: { label: '微信公众号', src: weiXin },
};

const { keyword, loadingTip, loading, list, typeName } = toRefs(state);
const [registerForm, { openModal: openFormModal }] = useModal();

function addOrUpdateHandle(id = '') {
  openFormModal(true, { id });
}
function handleCopy(id) {
  state.loadingTip = '复制中';
  state.loading = true;
  copySupplier(id)
    .then((res) => {
      createMessage.success(res.msg);
      initData();
    })
    .catch(() => {
      state.loading = false;
    });
}
function handleEdit(item) {
  state.loading = true;
  getSupplierInfo(item.id)
    .then((res) => {
      state.loading = false;
      openFormModal(true, res.data);
    })
    .catch(() => {
      state.loading = false;
    });
}
function handleDelete(id) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: $t('common.delTip'),
    onOk: () => {
      delSupplier(id).then((res) => {
        createMessage.success(res.msg);
        initData();
      });
    },
  });
}
function onTypeChange(item) {
  if (item.id === state.type) return;
  state.type = item.id;
  state.typeName = item.fullName;
  initData();
}
function initData() {
  state.list = [];
  state.loadingTip = '';
  state.loading = true;
  getSupplierList({ keyword: state.keyword, category: state.type == 0 ? null : state.type })
    .then((res) => {
      state.list = res.data.list || [];
      state.loading = false;
    })
    .catch(() => {
      state.loading = false;
    });
}
async function initCategoryList() {
  const list = (await baseStore.getDictionaryData('supplier')) as any[];
  list.map((o) => (o.id = o.enCode));
  categoryList.value = [{ id: 0, fullName: '供应商' }, ...list];
  return [];
}
function onChangedEnabledMark(data, checked) {
  state.loading = true;
  updateSupplierState(data)
    .then((res) => {
      state.loading = false;
      data.enabledMark = checked ? 1 : 0;
      createMessage.success(res.msg);
    })
    .catch(() => {
      state.loading = false;
    });
}

onMounted(() => {
  initData();
  initCategoryList();
});
</script>

<template>
  <div class="supplier-container" v-loading="loading" :loading-tip="loadingTip">
    <div class="supplier-container-header">
      <div class="header-left">
        <a-button type="primary" pre-icon="icon-ym icon-ym-btn-add" @click="addOrUpdateHandle()">新建</a-button>
      </div>
      <div class="header-right">
        <a-dropdown>
          <p class="header-right-picker">{{ typeName }}<DownOutlined /></p>
          <template #overlay>
            <a-menu>
              <a-menu-item v-for="item in categoryList" :key="item.id" @click="onTypeChange(item)">{{ item.fullName }}</a-menu-item>
            </a-menu>
          </template>
        </a-dropdown>
        <a-input-search placeholder="搜索关键词" allow-clear v-model:value="keyword" :bordered="false" @search="initData" />
      </div>
    </div>
    <div class="supplier-container-main">
      <ScrollContainer>
        <div class="supplier-container-list">
          <a-row :gutter="20">
            <a-col class="supplier-item" :sm="12" :md="8" :lg="6" :xl="6" :xxl="4" v-for="item in list" :key="item.id">
              <a-card hoverable>
                <div class="supplier-item-main">
                  <img :src="typeOption[item.category]?.src" class="item-icon" />
                  <div class="supplier-item-text">
                    <p class="supplier-item-title" :title="item.fullName">{{ item.fullName }}</p>
                    <p class="supplier-item-code" :title="item.enCode">{{ item.enCode }}</p>
                  </div>
                </div>
                <div class="item-action">
                  <div class="item-action-footer-left">
                    <a-switch size="small" :checked="item.enabledMark === 1" @change="(checked) => onChangedEnabledMark(item, checked)" />
                  </div>
                  <div class="item-action-footer-right">
                    <a-tooltip placement="bottom" title="编辑">
                      <EditOutlined class="item-action-item" @click.stop="handleEdit(item)" />
                    </a-tooltip>
                    <a-tooltip placement="bottom" title="复制">
                      <CopyOutlined class="item-action-item" @click.stop="handleCopy(item.id)" />
                    </a-tooltip>
                    <a-tooltip placement="bottom" :title="$t('common.delText')">
                      <DeleteOutlined class="item-action-item" @click.stop="handleDelete(item.id)" />
                    </a-tooltip>
                  </div>
                </div>
              </a-card>
            </a-col>
          </a-row>
        </div>
        <kingcmaioa-empty v-if="!list.length" />
      </ScrollContainer>
    </div>
    <Form @register="registerForm" @reload="initData" />
  </div>
</template>

<style lang="scss" scoped>
.supplier-container {
  position: relative;
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;
  background: var(--component-background);
  border-radius: var(--radius);

  .supplier-container-header {
    display: flex;
    flex-shrink: 0;
    align-items: center;
    justify-content: space-between;
    height: 73px;
    padding: 0 24px;
    background-color: #f7f8fa;

    .header-left {
      display: flex;

      :deep(.ant-btn-link) {
        padding: 4px 0;
        margin-left: 10px;
      }
    }

    .header-right {
      display: flex;
      align-items: center;

      .header-right-picker {
        margin-right: 30px;
        line-height: 32px;
        color: var(--text-color-label);
        cursor: pointer;

        .anticon {
          margin-left: 4px;
        }
      }

      .ant-input-group-wrapper {
        width: 220px;
        padding: 0 6px;
        overflow: hidden;
        background: var(--component-background);
        border-radius: 16px;
      }
    }

    :deep(.ant-input-search) {
      .ant-input-affix-wrapper {
        border: none !important;
        border-radius: 0;

        &.ant-input-affix-wrapper-focused {
          box-shadow: unset;
        }
      }

      .ant-btn {
        height: 31px;
        outline: none !important;
        outline-offset: 0 !important;
        border: none !important;
        border-radius: 0;
        transition: unset !important;

        & > div {
          display: none;
        }
      }
    }
  }

  .supplier-container-main {
    flex: 1;
    overflow: hidden;

    .supplier-container-list {
      padding: 20px;
    }

    .supplier-item {
      margin-bottom: 20px;
      cursor: pointer;

      :deep(.ant-card) {
        height: 100%;
        border-radius: 8px;

        .ant-card-body {
          padding: 16px;
        }
      }

      .supplier-item-main {
        display: flex;
        align-items: center;
        margin-bottom: 16px;

        .item-icon {
          flex-shrink: 0;
          width: 56px;
          height: 56px;
          margin-right: 10px;
          color: #fff;
          border-radius: 8px;
        }

        .supplier-item-text {
          flex: 1;
          min-width: 0;

          .supplier-item-title {
            margin-bottom: 8px;
            overflow: hidden;
            text-overflow: ellipsis;
            font-size: 16px;
            font-weight: 500;
            line-height: 22px;
            white-space: nowrap;
          }

          .supplier-item-code {
            overflow: hidden;
            text-overflow: ellipsis;
            font-size: 14px;
            line-height: 20px;
            color: var(--text-color-label);
            white-space: nowrap;
          }
        }
      }

      .item-action {
        display: flex;
        justify-content: space-between;
        width: 100%;

        .item-action-footer-right {
          display: flex;
          gap: 10px;
          align-items: center;
        }

        .item-action-item {
          color: var(--text-color-label);
          cursor: pointer;
        }
      }
    }
  }
}

.dark {
  .supplier-container {
    .supplier-container-header {
      background-color: var(--app-content-background);
      border-bottom: 1px solid var(--border-color-base1);
    }
  }
}
</style>

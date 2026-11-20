<script lang="ts" setup>
import { computed, onMounted, reactive, toRefs, watch } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';

import { LockOutlined, UnlockOutlined } from '@ant-design/icons-vue';
import { Spin as ASpin } from 'ant-design-vue';
import { Grid as VxeGrid } from 'vxe-table';

import { getReceiveList, saveReceive } from '#/api/msgCenter/receiveConfig';
import { getCategorySelector, getCategoryTree } from '#/api/system/businessCategory';
import { $t } from '#/locales';

defineOptions({ name: 'MsgCenterReceiveConfig' });

const props = defineProps({
  type: {
    type: Number,
    default: 0,
  },
});

interface State {
  activeKey: string;
  activeCategory: string;
  loading: boolean;
  dataList: any[];
  leftCategories: any[];
  tabList: any[];
  saveLoading: boolean;
}

const state = reactive<State>({
  activeKey: '-1',
  activeCategory: '-1',
  loading: false,
  dataList: [],
  leftCategories: [],
  tabList: [],
  saveLoading: false,
});
const { activeKey, activeCategory, dataList, leftCategories, loading, tabList, saveLoading } = toRefs(state);
const { createMessage } = useMessage();

const getColumns = computed(() => {
  const columns: any[] = [
    { title: $t('component.table.index'), width: 50, type: 'seq', align: 'center' },
    { title: '业务大类', field: 'topCategoryName', width: 120 },
    { title: '业务板块', field: 'subCategory', width: 200, slots: { default: 'subCategory' } },
    { title: '接收渠道', field: 'channels', minWidth: 360, slots: { default: 'channels' } },
    { title: '启用状态', field: 'enabledMark', width: 100, align: 'center', slots: { default: 'enabledMark' } },
  ];
  if (props.type == 1) return columns.filter((o) => o.field != 'enabledMark');
  return columns;
});

watch(
  () => state.activeKey,
  () => {
    getCategorySelectorData();
  },
);

function handleCategoryClick(id) {
  if (id == state.activeCategory) return;
  state.activeCategory = id;
  getDataList();
}
function handleChannelChange(item, checked) {
  item.isCheck = checked;
  if (!checked) item.isLock = false;
}

function toggleLock(isLock, index, i) {
  state.dataList[index].configJson[i].isLock = isLock;
}
function handleSave() {
  state.saveLoading = true;
  saveReceive({ receiveList: state.dataList, type: props.type })
    .then((res) => {
      createMessage.success(res.msg);
      state.saveLoading = false;
    })
    .catch(() => {
      state.saveLoading = false;
    });
}
function initData() {
  getCategoryTree(1).then((res) => {
    state.tabList = [{ id: '-1', fullName: '全部' }, ...(res.data.list || [])];
    state.activeKey = state.tabList[0].id;
    getCategorySelectorData();
  });
}
function getCategorySelectorData() {
  getCategorySelector(state.activeKey).then((res) => {
    state.leftCategories = [{ id: '-1', fullName: '全部' }, ...(res.data.list || [])];
    state.activeCategory = state.leftCategories[0].id;
    getDataList();
  });
}
function getDataList() {
  state.loading = true;
  const query = {
    topCategory: state.activeKey,
    subCategory: state.activeCategory,
    type: props.type,
  };
  getReceiveList(query)
    .then((res) => {
      state.dataList = res.data.list || [];
      state.loading = false;
    })
    .catch(() => {
      state.loading = false;
    });
}

onMounted(() => {
  initData();
});
</script>
<template>
  <div class="kingcmaioa-content-wrapper receive-config">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content flex flex-col bg-white">
        <div class="top-tabs">
          <a-tabs v-model:active-key="activeKey" class="kingcmaioa-content-wrapper-tabs">
            <a-tab-pane v-for="tab in tabList" :key="tab.id" :tab="tab.fullName" />
          </a-tabs>
          <div class="top-botton"><a-button type="primary" :loading="saveLoading" @click="handleSave()">保存</a-button></div>
        </div>
        <div class="main-content">
          <div class="sidebar">
            <div class="category-list">
              <div
                v-for="item in leftCategories"
                :key="item.id"
                class="category-item"
                :class="[{ active: activeCategory === item.id }]"
                @click="handleCategoryClick(item.id)">
                {{ item.fullName }}
              </div>
            </div>
          </div>
          <div class="table-container">
            <VxeGrid :columns="getColumns" :loading="loading" :data="dataList" size="small" :min-height="0" height="100%">
              <template #subCategory="{ row: record }">
                <div class="sub-category-cell">
                  <div class="sub-category-main">{{ record.subCategoryName }}</div>
                  <div class="sub-category-detail">{{ record.categoryName }}</div>
                </div>
              </template>
              <template #channels="{ row: record, rowIndex: index }">
                <div class="channels-cell">
                  <div class="channel-item" :class="{ 'channel-item-width': props.type == 1 }" v-for="(item, i) in record.configJson" :key="item.key">
                    <a-checkbox
                      v-model:checked="item.isCheck"
                      @change="handleChannelChange(item, item.isCheck)"
                      :disabled="props.type == 1 && item.isCheck && item.isLock">
                      {{ item.fullName }}
                    </a-checkbox>
                    <template v-if="props.type != 1">
                      <a-tooltip v-if="item.isCheck && item.isLock">
                        <template #title>
                          <span>解锁</span>
                        </template>
                        <LockOutlined class="bell-icon" @click.stop="toggleLock(false, index, i)" />
                      </a-tooltip>
                      <a-tooltip v-else-if="item.isCheck && !item.isLock">
                        <template #title>
                          <span>锁定:锁定后用户无法对该接收渠道进行更改</span>
                        </template>
                        <UnlockOutlined class="bell-icon" @click.stop="toggleLock(true, index, i)" />
                      </a-tooltip>
                    </template>
                  </div>
                </div>
              </template>
              <template #enabledMark="{ row: record }">
                <a-switch v-model:checked="record.enabledMark" :checked-value="1" :un-checked-value="0" />
              </template>
              <template #empty>
                <kingcmaioa-empty />
              </template>
              <template #loading>
                <ASpin :spinning="true" />
              </template>
            </VxeGrid>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
<style lang="scss" scoped>
.receive-config {
  .config-container {
    font-size: 14px;
  }

  .top-tabs {
    position: relative;
    align-items: center;
    justify-content: space-between;
    width: 100%;
    padding: 0 12px;
  }

  .top-botton {
    position: absolute;
    top: 12px;
    right: 18px;
    z-index: 2;
    transform: translateY(-15%);
  }

  .main-content {
    display: flex;
    height: 100%;
    min-height: 0;
  }

  .sidebar {
    width: 180px;
    height: 100%;
    overflow: auto;
    background: var(--component-background);
    border-right: 1px solid var(--border-color-base);
    border-radius: 4px;

    .category-list {
      padding: 4px 0;
    }

    .category-item {
      padding: 8px 16px;
      margin-bottom: 4px;
      font-size: 14px;
      color: var(--text-color-base);
      cursor: pointer;
      border-right: 3px solid transparent;
      transition: all 0.3s;

      &:hover {
        color: var(--primary-color);
        background-color: var(--app-main-background);
      }

      &.active {
        color: var(--primary-color);
        background-color: #e6f7ff;
        border-right-color: var(--primary-color);
      }
    }
  }

  .table-container {
    display: flex;
    flex: 1;
    flex-direction: column;
    min-height: 0;
    overflow: hidden;
    background: var(--app-main-background);
    border-radius: 4px;

    .search-fixed-wrap {
      flex-shrink: 0;
    }

    .sub-category-cell {
      display: flex;
      flex-direction: column;
      gap: 4px;

      .sub-category-main {
        font-size: 14px;
        color: var(--text-color-base);
      }

      .sub-category-detail {
        font-size: 12px;
        color: #999;
      }
    }

    .channels-cell {
      display: flex;
      flex-wrap: wrap;
      gap: 4px 12px;
      align-items: center;

      .channel-item {
        display: inline-flex;
        align-items: center;
        width: calc(25% - 10px);
        font-size: 13px;
        white-space: nowrap;

        &.channel-item-width {
          width: unset !important;
        }
      }
    }

    .bell-icon {
      font-size: 13px;
      color: var(--primary-color);
      cursor: pointer;
    }
  }

  :deep(.ant-table-thead > tr > th) {
    font-weight: 500;
    color: #333;
    background: #fafafa;
  }

  :deep(.ant-checkbox-wrapper) {
    font-size: 13px;
  }

  :deep(.vxe-table .vxe-body--row) {
    height: 100px;
    min-height: 100px;
  }

  :deep(.vxe-table .vxe-body--row > td) {
    padding-top: 12px;
    padding-bottom: 12px;
    vertical-align: middle;
  }
}
</style>

<script lang="ts" setup>
import type { ScrollActionType } from '@kingcmaioa/ui';

import { computed, nextTick, reactive, ref, toRefs, unref } from 'vue';

import { usePermission } from '@kingcmaioa/hooks';
import { Dropdown, ScrollContainer } from '@kingcmaioa/ui';

import { EllipsisOutlined, FilterOutlined, RedoOutlined } from '@ant-design/icons-vue';
import { Space as ASpace } from 'ant-design-vue';
import { cloneDeep } from 'lodash-es';

import { getModelList } from '#/api/onlineDev/visualDev';
import { useFlowState } from '#/hooks/flow/useFlowStatus';
import { $t } from '#/locales';
import { getAuthMediaUrl, onlineUtils } from '#/utils/kingcmaioa';

import { getBtnDisabled } from '../../helpers/utils';

interface State {
  list: any[];
  loading: boolean;
  finish: boolean;
  listQuery: any;
  selectedRowKeys: string[];
  isIndeterminate: boolean;
  checkAll: boolean;
}
const props = defineProps([
  'config',
  'searchInfo',
  'columnData',
  'headerBtnsList',
  'columnBtnsList',
  'customHeaderBtnsList',
  'customColumnBtnsList',
  'columns',
  'hasBatchBtn',
]);

const emit = defineEmits(['headBtnsHandle', 'columnBtnsHandle', 'customBtnsHandle', 'headCustomBtnsHandle', 'superQueryHandle']);

defineExpose({
  reload,
  getFetchParams,
  clearSelectedRowKeys,
  getSelectRowKeys,
  getSelectRows,
});

const state = reactive<State>({
  list: [],
  loading: false,
  finish: false,
  listQuery: {
    currentPage: 1,
  },
  selectedRowKeys: [],
  isIndeterminate: false,
  checkAll: false,
});
const { hasBtnP } = usePermission();
const { getFlowStatusContent, getFlowStatusColor } = useFlowState();
const { list, loading, selectedRowKeys, isIndeterminate, checkAll } = toRefs(state);
const infiniteBody = ref<Nullable<ScrollActionType>>(null);

const getCardListConfig = computed(() => props.columnData.cardListConfig);
const getColumnSpan = computed(() => 24 / (unref(getCardListConfig)?.columnCount || 1));

// 顶部按钮点击事件
function headBtnsHandle(key) {
  emit('headBtnsHandle', key, state.list);
}
//  顶部自定义按钮点击事件
function headCustomBtnsHandle(item) {
  emit('headCustomBtnsHandle', item);
}
// 高级查询
function superQueryHandle() {
  emit('superQueryHandle');
}
// 打开详情页
function handleDetail(item, index) {
  const list: any[] = props.columnBtnsList.filter((o) => hasBtnP(o.auth) && o.value == 'detail');
  if (!list.length) return;
  if (props.config.enableFlow) {
    if (!item.flowState) return;
  } else {
    if (getBtnDisabled({ row: item, rowIndex: index, onlineUtils }, list[0])) return;
  }
  columnBtnsHandle('detail', item);
}
// 列按钮点击事件
function columnBtnsHandle(key, item) {
  emit('columnBtnsHandle', key, item, state.list);
}
// 行自定义按钮点击事件
function customBtnsHandle(item, record, index) {
  emit('customBtnsHandle', item, record, index);
}
// 获取图片地址
function getImageUrl(item) {
  const imageSource = item[unref(getCardListConfig)?.imageSource] || [];
  return imageSource.length && imageSource[0]?.thumbUrl ? getAuthMediaUrl(imageSource[0]?.thumbUrl) : '';
}
// 获取列Label
function getColumnLabel(field) {
  const column = props.columns.find((o) => o.id === field);
  return column?.label || '';
}
// 全选操作
function handleCheckAllChange(e) {
  const val = e.target.checked;
  state.selectedRowKeys = val ? state.list.map((o) => o.id) : [];
  state.isIndeterminate = false;
}
// 单选操作
function handleCheckedChange(val) {
  const checkedCount = val.length;
  state.checkAll = !!checkedCount && checkedCount === state.list.length;
  state.isIndeterminate = !!checkedCount && checkedCount < state.list.length;
}
// 重载
function reload() {
  init();
}
// 获取请求参数
function getFetchParams() {
  return {
    ...props.searchInfo,
    ...state.listQuery,
  };
}
// 清除选中key
function clearSelectedRowKeys() {
  state.selectedRowKeys = [];
  state.checkAll = false;
  state.isIndeterminate = false;
}
// 获取选中key
function getSelectRowKeys() {
  const currentListIds = new Set(state.list.map((item) => item.id));
  state.selectedRowKeys = state.selectedRowKeys.filter((key) => currentListIds.has(key));
  return state.selectedRowKeys;
}
// 获取选中行
function getSelectRows() {
  return state.list.filter((o) => state.selectedRowKeys.includes(o.id));
}
// 获取列按钮
function getColumnBtnsList(record, index) {
  const list = cloneDeep(props.columnBtnsList)
    .filter((o) => hasBtnP(o.auth) && o.value !== 'detail')
    .map((o) => {
      if (props.config.enableFlow) {
        if (o.value === 'edit') o.disabled = ![0, 8, 9].includes(record.flowState);
        if (o.value === 'remove') o.disabled = ![0, 9].includes(record.flowState);
        if (o.value === 'detail') o.disabled = !record.flowState;
      } else {
        o.disabled = getBtnDisabled({ row: record, rowIndex: index, onlineUtils }, o);
      }
      return o;
    });
  return list;
}
// 自定义按钮列表
function getDropDownActions(record, index) {
  const list = cloneDeep(props.customColumnBtnsList)
    .filter((o) => hasBtnP(o.auth))
    .map((o) => {
      const item: any = {
        text: o.labelI18nCode ? $t(o.labelI18nCode, o.label) : o.label,
        onClick: customBtnsHandle.bind(null, o, record, index),
      };
      item.disabled = getBtnDisabled({ row: record, rowIndex: index, onlineUtils }, o);
      return item;
    });
  return list;
}

// 绑定滚动加载
function bindScroll() {
  const bodyRef = infiniteBody.value;
  const vBody = bodyRef?.getScrollWrap();
  vBody?.addEventListener('scroll', () => {
    if (vBody.scrollTop > 0 && vBody.scrollHeight - vBody.clientHeight - vBody.scrollTop <= 200 && !state.loading && !state.finish) {
      state.listQuery.currentPage += 1;
      initData();
    }
  });
}
// 请求列表数据
function initData() {
  state.loading = true;
  const query = { ...props.searchInfo, ...state.listQuery };
  getModelList(query)
    .then((res) => {
      state.finish = res.data.list.length < state.listQuery.pageSize;
      state.list = [...state.list, ...res.data.list];
      handleCheckedChange(state.selectedRowKeys);
      state.loading = false;
    })
    .catch(() => {
      state.loading = false;
    });
}
function init() {
  state.listQuery.currentPage = 1;
  state.listQuery.pageSize = props.columnData.pageSize;
  state.finish = false;
  state.list = [];
  initData();
  nextTick(() => {
    bindScroll();
  });
}
</script>
<template>
  <div class="card-table-content">
    <div class="card-table-header">
      <ASpace :size="10">
        <a-button
          v-for="item in headerBtnsList"
          :key="item.value"
          :type="item.value === 'add' ? 'primary' : 'link'"
          :pre-icon="item.icon"
          @click="headBtnsHandle(item.value)">
          {{ item.labelI18nCode ? $t(item.labelI18nCode, item.label) : item.label }}
        </a-button>
        <a-button v-for="item in customHeaderBtnsList" :key="item.value" type="link" :pre-icon="item.event?.btnIcon" @click="headCustomBtnsHandle(item)">
          {{ item.labelI18nCode ? $t(item.labelI18nCode, item.label) : item.label }}
        </a-button>
      </ASpace>
      <div class="card-table-header-toolbar">
        <a-checkbox
          class="mx-[10px]"
          :indeterminate="isIndeterminate"
          v-model:checked="checkAll"
          :disabled="!list.length"
          @change="handleCheckAllChange"
          v-if="hasBatchBtn">
          全选
        </a-checkbox>
        <a-tooltip placement="top">
          <template #title>
            <span>{{ $t('common.superQuery') }}</span>
          </template>
          <FilterOutlined @click="superQueryHandle" />
        </a-tooltip>
        <a-tooltip placement="top" class="ml-[10px]">
          <template #title>
            <span>{{ $t('common.redo') }}</span>
          </template>
          <RedoOutlined @click="init()" />
        </a-tooltip>
      </div>
    </div>
    <a-checkbox-group v-model:value="selectedRowKeys" class="card-container" @change="handleCheckedChange">
      <ScrollContainer ref="infiniteBody" v-loading="loading">
        <div class="card-container-list">
          <a-row :gutter="20">
            <a-col
              class="card-item"
              :span="getCardListConfig?.cardLayout == 'horizontal' ? 6 : 24"
              v-for="(item, index) in list"
              :key="item.id"
              @click="handleDetail(item, index)">
              <a-card hoverable class="card-item-horizontal" v-if="getCardListConfig?.cardLayout == 'horizontal'">
                <div class="card-content" :class="`card-content-${getCardListConfig?.displayPosition}-img`">
                  <div class="card-image" v-if="getCardListConfig?.enableImage">
                    <a-avatar shape="square" :size="70" :src="getImageUrl(item)" :style="{ '--fill-mode': getCardListConfig?.fillMode || 'contain' }" />
                  </div>
                  <div class="card-text">
                    <div class="card-title-section">
                      <div class="title-content">
                        <div class="title text-overflow" :title="item[getCardListConfig?.titleField]">{{ item[getCardListConfig?.titleField] || '无' }}</div>
                        <KingcmaioaTextTag
                          class="ml-[10px]"
                          :content="getFlowStatusContent(item.flowState)"
                          :color="getFlowStatusColor(item.flowState)"
                          v-if="config.enableFlow == 1" />
                      </div>
                      <div class="sub-title text-overflow" :title="item[getCardListConfig?.subTitleField]" v-if="getCardListConfig?.subTitleField">
                        {{ item[getCardListConfig?.subTitleField] || '无' }}
                      </div>
                    </div>
                    <div class="card-fields">
                      <div class="field-item" v-for="field in getCardListConfig?.displayFields" :key="field">
                        <div class="field-label text-overflow" :title="getColumnLabel(field)">{{ getColumnLabel(field) }}</div>
                        <div class="field-value text-overflow" :title="item[field]">{{ item[field] }}</div>
                      </div>
                    </div>
                  </div>
                </div>
                <div class="card-action" @click.stop>
                  <div class="check-icon" v-if="hasBatchBtn">
                    <a-checkbox :value="item.id" />
                  </div>
                  <div class="card-action-group">
                    <a-tooltip
                      placement="bottom"
                      :title="btn.labelI18nCode ? $t(btn.labelI18nCode, btn.label) : btn.label"
                      v-for="btn in getColumnBtnsList(item, index)"
                      :key="btn.value"
                      @click="columnBtnsHandle(btn.value, item)">
                      <div class="card-action-item">
                        <a-button type="text" class="card-action-icon" :disabled="btn.disabled" :danger="btn.value == 'remove'">
                          <i :class="btn.icon"></i>
                        </a-button>
                      </div>
                    </a-tooltip>
                    <div class="card-action-item" v-if="getDropDownActions(item, index).length">
                      <Dropdown :drop-menu-list="getDropDownActions(item, index)" :trigger="['hover']">
                        <a-button size="small" type="link">
                          <EllipsisOutlined class="icon-more card-action-icon" />
                        </a-button>
                      </Dropdown>
                    </div>
                  </div>
                </div>
              </a-card>
              <a-card hoverable class="card-item-vertical" v-else>
                <div class="card-content" :class="`card-content-${getCardListConfig?.displayPosition}-img`">
                  <div class="check-icon" v-if="hasBatchBtn" @click.stop>
                    <a-checkbox :value="item.id" />
                  </div>
                  <div class="card-image" v-if="getCardListConfig?.enableImage">
                    <a-avatar shape="square" :size="70" :src="getImageUrl(item)" />
                  </div>
                  <div class="card-text">
                    <div class="card-title-section">
                      <div class="title-content">
                        <div class="title text-overflow" :title="item[getCardListConfig?.titleField]">{{ item[getCardListConfig?.titleField] || '无' }}</div>
                        <KingcmaioaTextTag
                          class="ml-[10px]"
                          :content="getFlowStatusContent(item.flowState)"
                          :color="getFlowStatusColor(item.flowState)"
                          v-if="config.enableFlow == 1" />
                        <div class="card-action" @click.stop>
                          <a-tooltip
                            placement="bottom"
                            :title="btn.labelI18nCode ? $t(btn.labelI18nCode, btn.label) : btn.label"
                            v-for="btn in getColumnBtnsList(item, index)"
                            :key="btn.value"
                            @click="columnBtnsHandle(btn.value, item)">
                            <div class="card-action-item">
                              <a-button type="text" class="card-action-icon" :disabled="btn.disabled" :danger="btn.value == 'remove'">
                                <i :class="btn.icon"></i>
                              </a-button>
                            </div>
                          </a-tooltip>
                          <div class="card-action-item" v-if="getDropDownActions(item, index).length">
                            <Dropdown :drop-menu-list="getDropDownActions(item, index)" :trigger="['hover']">
                              <a-button size="small" type="link">
                                <EllipsisOutlined class="icon-more card-action-icon" />
                              </a-button>
                            </Dropdown>
                          </div>
                        </div>
                      </div>
                      <div class="sub-title text-overflow" :title="item[getCardListConfig?.subTitleField]" v-if="getCardListConfig?.subTitleField">
                        {{ item[getCardListConfig?.subTitleField] || '无' }}
                      </div>
                    </div>
                    <div class="card-fields">
                      <a-row :gutter="20">
                        <a-col :span="getColumnSpan" class="field-item" v-for="field in getCardListConfig?.displayFields" :key="field">
                          <div class="field-label text-overflow" :title="getColumnLabel(field)">{{ getColumnLabel(field) }}</div>
                          <div class="field-value text-overflow" :title="item[field]">{{ item[field] }}</div>
                        </a-col>
                      </a-row>
                    </div>
                  </div>
                </div>
              </a-card>
            </a-col>
          </a-row>
          <kingcmaioa-empty v-if="!list.length && !loading" />
        </div>
      </ScrollContainer>
    </a-checkbox-group>
  </div>
</template>
<style lang="scss" scoped>
.card-table-content {
  position: relative;
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;

  .card-table-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 60px;
    padding: 0 10px;
    border-bottom: 1px solid var(--border-color-base1);

    .ant-btn-link {
      padding: 4px 0;
    }

    .card-table-header-toolbar {
      display: flex;
      align-items: center;

      :deep(svg) {
        width: 1.3em;
        height: 1.3em;
        cursor: pointer;
      }
    }
  }

  .card-container {
    flex: 1;
    width: 100%;
    overflow: hidden;

    :deep(.ant-card) {
      overflow: hidden;

      .ant-card-body {
        padding: 0;
      }
    }

    .card-container-list {
      padding: 20px 20px 0;

      .card-item {
        display: flex;
        flex-direction: column;
        margin-bottom: 20px;

        .card-item-vertical {
          .check-icon {
            display: flex;
            align-items: center;
            padding: 0 10px;
          }

          .title-content {
            align-items: center;

            .card-action {
              width: 150px;
              padding-top: 0 !important;
              margin: 0 !important;
              border-top: unset !important;
            }
          }

          .card-content-right-img {
            & .check-icon {
              order: 1;
            }
          }
        }

        .card-content {
          display: flex;

          .card-text {
            flex: 1;
            min-width: 0;
            padding: 0 15px;

            .card-title-section {
              padding: 10px 0 2px;
              border-bottom: 1px solid var(--border-color-base1);

              .title-content {
                display: flex;
                margin-bottom: 8px;
                line-height: 22px;

                .title {
                  flex: 1;
                  overflow: hidden;
                  font-size: 16px;
                  font-weight: 500;
                }
              }

              .sub-title {
                margin-bottom: 8px;
                line-height: 20px;
                color: var(--text-color-secondary);
              }
            }

            .card-fields {
              padding: 10px 0;

              .field-item {
                display: flex;

                .field-label {
                  width: 80px;
                  color: var(--text-color-label);
                }

                .field-value {
                  flex: 1;
                }
              }
            }
          }
        }
        //图片在顶部
        .card-content-top-img {
          flex-direction: column;

          .card-image {
            width: 100%;
            margin: 0;

            :deep(.ant-avatar) {
              border-radius: 0;
            }
          }
        }
        //图片在右侧
        .card-content-right-img {
          flex-flow: row-reverse;

          .card-image {
            margin: 10px 10px 10px 0;
          }
        }

        .card-action {
          display: flex;
          align-items: center;
          padding-top: 5px;
          margin: 5px 10px;
          border-top: 1px solid var(--border-color-base1);

          .check-icon {
            flex: 2;
          }

          .card-action-group {
            display: flex;
            flex: 2;
          }

          .card-action-item {
            position: relative;
            display: flex;
            flex: 1;
            align-items: center;
            justify-content: center;

            &::before {
              position: absolute;
              top: 5px;
              left: 0;
              display: block;
              width: 1px;
              height: 16px;
              overflow: hidden;
              content: '';
              background: var(--border-color-base1);
            }

            &:first-child {
              &::before {
                display: none;
              }
            }

            .card-action-icon {
              display: flex;
              align-items: center;
              justify-content: center;
              width: 26px;
              height: 26px;
              border-radius: 2px;
            }

            .ant-btn-dangerous:hover {
              color: #ff4d4f !important;
            }
          }
        }

        .card-image {
          width: 70px;
          height: 70px;
          margin: 10px 0 10px 10px;

          :deep(.ant-avatar) {
            width: 100% !important;
            height: 100% !important;

            > img {
              object-fit: var(--fill-mode);
            }
          }
        }
      }
    }
  }

  .text-overflow {
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
}
</style>

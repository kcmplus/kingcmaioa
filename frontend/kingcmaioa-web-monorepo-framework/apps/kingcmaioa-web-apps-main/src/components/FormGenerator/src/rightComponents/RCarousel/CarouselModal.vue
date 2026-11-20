<script lang="ts" setup>
import { nextTick, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { buildBitUUID, isUrl } from '@kingcmaioa/utils';

import { cloneDeep } from 'lodash-es';
import Sortablejs from 'sortablejs';

import { getSelectorAll } from '#/api/system/menu';
import { InterfaceModal } from '#/components/CommonModal';
import { imageStyleList, linkTypeList, typeList } from '#/components/VisualPortal/Design/helper/dataMap';

interface State {
  list: any[];
  menuList: any[];
  appMenuList: any[];
  showType: string;
}
const emit = defineEmits(['register', 'change']);
const state = reactive<State>({
  list: [],
  menuList: [],
  appMenuList: [],
  showType: '',
});
const { createMessage } = useMessage();
const [registerModal, { closeModal }] = useModalInner(init);
const columns = [
  { title: '拖动', dataIndex: 'drag', key: 'drag', align: 'center', width: 50 },
  { title: '图片来源', dataIndex: 'dataType', key: 'dataType', width: 305 },
  { title: '文本内容', dataIndex: 'text', key: 'text', width: 180 },
  { title: 'PC链接类型', dataIndex: 'linkType', key: 'linkType', width: 100 },
  { title: 'PC链接地址', dataIndex: 'link', key: 'link', width: 205 },
  { title: 'APP链接类型', dataIndex: 'appLinkType', key: 'appLinkType', width: 100 },
  { title: 'APP链接地址', dataIndex: 'appLink', key: 'appLink', width: 205 },
  { title: '操作', dataIndex: 'action', key: 'action', width: 50 },
];

function init(data) {
  state.list = cloneDeep(data.imgList);
  state.showType = data.showType || 'pc';
  initMenuList();
  nextTick(() => initSort());
}
function initMenuList() {
  getSelectorAll({ category: 'Web' }).then((res) => {
    state.menuList = (res.data.list || []).filter((o) => o.children && o.children.length);
  });
  getSelectorAll({ category: 'App' }).then((res) => {
    state.appMenuList = (res.data.list || []).filter((o) => o.children && o.children.length);
  });
}
function initSort() {
  const searchTable: any = document.querySelector(`.carousel-table .ant-table-tbody`);
  Sortablejs.create(searchTable, {
    handle: '.drag-handler',
    animation: 150,
    easing: 'cubic-bezier(1, 0, 0, 1)',
    onStart: () => {},
    onEnd: ({ newIndex, oldIndex }: any) => {
      const currRow = state.list.splice(oldIndex, 1)[0];
      state.list.splice(newIndex, 0, currRow);
    },
  });
}
function onDataTypeChange(index) {
  state.list[index].propsApi = '';
  state.list[index].propsName = '';
  state.list[index].imageUrl = '';
}
function onPropsApiChange(val, item, index) {
  if (!val) {
    state.list[index].propsApi = '';
    state.list[index].propsName = '';
    return;
  }
  state.list[index].propsApi = val;
  state.list[index].propsName = item.fullName;
}
function getSelectVal(_val, item, index) {
  state.list[index].type = item.type;
  state.list[index].urlAddress = item.urlAddress;
  if (item.linkTarget) state.list[index].linkTarget = item.linkTarget;
  if (item.propertyJson) state.list[index].propertyJson = item.propertyJson;
}
function getAppSelectVal(_val, item, index) {
  state.list[index].appType = item.type;
  state.list[index].appUrlAddress = item.urlAddress;
  if (item.linkTarget) state.list[index].appLinkTarget = item.linkTarget;
  if (item.propertyJson) state.list[index].appPropertyJson = item.propertyJson;
}
function handleDel(index) {
  state.list.splice(index, 1);
}
function handleAdd() {
  const item = {
    imageUrl: '',
    dataType: 2,
    propsApi: '',
    moduleId: '',
    linkType: '',
    urlAddress: '',
    linkTarget: '_self',
    text: '',
    id: buildBitUUID(),
  };
  state.list.push(item);
}
function handleSubmit() {
  if (!state.list.length) return createMessage.warning('请添加轮播图');
  for (let i = 0; i < state.list.length; i++) {
    const element = state.list[i];
    if ((element.dataType == 1 || element.dataType == 2) && !element.imageUrl)
      return createMessage.warning(element.dataType == 2 ? '图片地址不能为空' : '请选择图片');
    if (element.dataType == 2 && !isUrl(element.imageUrl)) return createMessage.warning('请输入正确的图片地址');
    if (element.dataType == 3 && !element.propsApi) return createMessage.warning('请选择数据接口');
    if (element.linkType == '1' && !element.urlAddress && !element.moduleId) return createMessage.warning('请选择PC菜单');
    if (element.linkType == '2' && !element.urlAddress) return createMessage.warning('PC链接地址不能为空');
    if (element.linkType == '2' && !isUrl(element.urlAddress)) return createMessage.warning('请输入正确的PC链接地址');
    if (element.appLinkType == '1' && !element.appUrlAddress && !element.appModuleId) return createMessage.warning('请选择APP菜单');
    if (element.appLinkType == '2' && !element.appUrlAddress) return createMessage.warning('APP链接地址不能为空');
    if (element.appLinkType == '2' && !isUrl(element.appUrlAddress)) return createMessage.warning('请输入正确的APP链接地址');
  }
  emit('change', state.list);
  nextTick(() => closeModal());
}
</script>
<template>
  <BasicModal v-bind="$attrs" width="1200px" class="kingcmaioa-modal-portal" @register="registerModal" title="选项设置" @ok="handleSubmit" destroy-on-close>
    <a-table :data-source="state.list" :columns="columns" size="small" :pagination="false" row-key="id" class="carousel-table">
      <template #headerCell="{ column }">
        <template v-if="['link', 'appLink'].includes(column.key)">{{ column.title }}<BasicHelp text="地址以http://或https://开头" /></template>
      </template>
      <template #bodyCell="{ column, record, index }">
        <template v-if="column.key === 'drag'">
          <i class="drag-handler icon-ym icon-ym-darg" title="点击拖动"></i>
        </template>
        <template v-if="column.key === 'dataType'">
          <div class="flex items-center">
            <kingcmaioa-select
              class="!mr-[10px] !w-[100px]"
              v-model:value="record[column.key]"
              :options="imageStyleList"
              show-search
              allow-clear
              @change="onDataTypeChange(index)" />
            <div class="flex-1">
              <KingcmaioaUploadImgSingle v-if="record.dataType == 1" v-model:value="record.imageUrl" />
              <a-input v-else-if="record.dataType == 2" v-model:value="record.imageUrl" placeholder="请输入" allow-clear />
              <InterfaceModal v-else :value="record.propsApi" :title="record.propsName" @change="(val, data) => onPropsApiChange(val, data, index)" />
            </div>
          </div>
        </template>
        <template v-if="column.key === 'text'">
          <kingcmaioa-i18n-input v-model:value="record.text" v-model:i18n="record.textI18nCode" placeholder="请输入" allow-clear />
        </template>
        <template v-if="column.key === 'linkType'">
          <kingcmaioa-select v-model:value="record[column.key]" :options="linkTypeList" show-search allow-clear />
        </template>
        <template v-if="column.key === 'link'">
          <div class="flex-1">
            <kingcmaioa-tree-select
              v-if="record.linkType == 1"
              v-model:value="record.moduleId"
              placeholder="请选择"
              last-level
              allow-clear
              show-search
              :options="state.showType == 'pc' ? state.menuList : state.appMenuList"
              @change="(val, data) => getSelectVal(val, data, index)" />
            <a-input v-if="record.linkType == 2" v-model:value="record.urlAddress" placeholder="请输入">
              <template #addonAfter v-if="state.showType == 'pc'">
                <kingcmaioa-select v-model:value="record.linkTarget" :options="typeList" class="!w-[90px]" />
              </template>
            </a-input>
          </div>
        </template>
        <template v-if="column.key === 'appLinkType'">
          <kingcmaioa-select v-model:value="record[column.key]" :options="linkTypeList" show-search allow-clear />
        </template>
        <template v-if="column.key === 'appLink'">
          <div class="flex-1">
            <kingcmaioa-tree-select
              v-if="record.appLinkType == 1"
              v-model:value="record.appModuleId"
              placeholder="请选择"
              last-level
              allow-clear
              show-search
              :options="state.appMenuList"
              @change="(val, data) => getAppSelectVal(val, data, index)" />
            <a-input v-if="record.appLinkType == 2" v-model:value="record.appUrlAddress" placeholder="请输入" />
          </div>
        </template>
        <template v-if="column.key === 'action'">
          <a-button class="action-btn" type="link" color="error" @click="handleDel(index)" size="small">删除</a-button>
        </template>
      </template>
    </a-table>
    <div class="table-add-action" @click="handleAdd()">
      <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">添加</a-button>
    </div>
  </BasicModal>
</template>

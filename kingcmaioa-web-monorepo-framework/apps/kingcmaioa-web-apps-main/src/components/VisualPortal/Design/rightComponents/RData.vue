<script lang="ts" setup>
import { onMounted, reactive } from 'vue';

import { useModal } from '@kingcmaioa/ui/modal';

import { useDebounceFn } from '@vueuse/core';
import draggable from 'vuedraggable';

import { getDatasetInfo } from '#/api/systemData/dataset';
import { InterfaceModal } from '#/components/CommonModal';
import { SelectInterfaceBtn } from '#/components/Interface';

import JsonModal from './RJsonModal.vue';
import Refresh from './RRefresh.vue';

interface State {
  allOptions: any[];
  options: any[];
}
const props = defineProps(['activeData', 'showType']);
const state = reactive<State>({
  allOptions: [],
  options: [],
});
const [registerJson, { openModal: openJsonModal }] = useModal();
const debounceOnSearch = useDebounceFn(onSearch, 300);
const barTypeList = [
  { fullName: '柱体', id: 'bar' },
  { fullName: '折线', id: 'line' },
];
const dataTypeOptions = [
  { id: 'static', fullName: '静态数据' },
  { id: 'dynamic', fullName: '数据接口' },
];
const columns = [
  { title: '系列', key: 'title', ellipsis: true },
  { title: '类型', key: 'type' },
];
const mappingColumns = [
  { title: '字段', dataIndex: 'field', key: 'field', width: 50 },
  { title: '映射', dataIndex: 'value', key: 'value', width: 120, align: 'center' },
];
const mappingList = [
  { id: 1, field: '系列', value: '' },
  { id: 2, field: '维度', value: '' },
  { id: 3, field: '数值', value: '' },
  { id: 4, field: '最大值', value: '' },
  { id: 5, field: '时间戳', value: '' },
  { id: 6, field: '经度', value: '' },
  { id: 7, field: '纬度', value: '' },
];
const titleKeyMap = [
  { id: 1, field: '系列', title: '指数据的分组类别' },
  { id: 2, field: '维度', title: '指数据的分类依据，通常放在x轴' },
  { id: 3, field: '数值', title: '指图表所展示的具体量化数据，通常放在Y轴' },
  { id: 4, field: '最大值', title: '刻度上限，即维度轴的量程' },
  { id: 5, field: '时间戳', title: '用于标记时间点或时间段' },
  { id: 6, field: '经度', title: '指地图上的水平位置坐标' },
  { id: 7, field: '纬度', title: '指地图上的垂直位置坐标' },
  { id: 8, field: '内容', title: '与时间戳绑定的事件或数据' },
];

function onDataTypeChange() {
  props.activeData.propsApi = '';
  props.activeData.propsName = '';
  props.activeData.templateJson = [];
}
function showData(val) {
  openJsonModal(true, { value: JSON.stringify(val) });
}
function onPropsApiChange(val, item) {
  if (val) {
    props.activeData.propsApi = val;
    props.activeData.propsName = item.fullName;
    props.activeData.refresh.autoRefresh = false;
    props.activeData.templateJson = item.parameterJson ? JSON.parse(item.parameterJson).map((o) => ({ ...o, relationField: '', sourceType: 2 })) : [];
    state.allOptions = item.fields.map((o) => ({ ...o, value: o.field }));
  } else {
    props.activeData.propsApi = '';
    props.activeData.propsName = '';
    props.activeData.templateJson = [];
    state.allOptions = [];
  }
}
function addSelectItem() {
  props.activeData.option.columnOptions.push({ value: '', label: '' });
}
function handleDel(index) {
  if (props.activeData.option.columnOptions.length > 1) props.activeData.option.columnOptions.splice(index, 1);
}
function handleRefreshData(data) {
  props.activeData.option.defaultValue = data ? JSON.parse(data) : [];
}
function onSearch(searchText: string) {
  state.options = state.allOptions.filter((o) => o.value.toLowerCase().includes(searchText.toLowerCase()));
}
function onFocus(searchText) {
  onSearch(searchText);
}
function initFieldData() {
  if (!props.activeData.propsApi || props.activeData.dataType === 'static') return (state.allOptions = []);
  getDatasetInfo(props.activeData.propsApi).then((res) => {
    state.allOptions = res.data.fields.map((o) => ({ value: o.field, label: o.field }));
  });
}
function initMappingConfig() {
  if (props.activeData?.mappingConfig && props.activeData?.mappingConfig?.length) return props.activeData.mappingConfig;
  if (['barChart', 'lineChart', 'pieChart'].includes(props.activeData.kingcmaioaKey)) return mappingList.filter((o) => [1, 2, 3].includes(o.id));
  if (['radarChart'].includes(props.activeData.kingcmaioaKey)) return mappingList.filter((o) => [1, 2, 3, 4].includes(o.id));
  if (['timeAxis'].includes(props.activeData.kingcmaioaKey)) return mappingList.filter((o) => [2, 5].includes(o.id));
  if (['mapChart'].includes(props.activeData.kingcmaioaKey)) return mappingList.filter((o) => [2, 3, 6, 7].includes(o.id));
}

onMounted(() => {
  props.activeData.mappingConfig = initMappingConfig();
  initFieldData();
});
</script>
<template>
  <a-collapse-panel>
    <template #header>数据设置</template>
    <a-form-item label="数据类型">
      <kingcmaioa-radio v-model:value="activeData.dataType" :options="dataTypeOptions" option-type="button" button-style="solid" @change="onDataTypeChange" />
    </a-form-item>
    <a-form-item label="数据设置" v-if="activeData.dataType === 'static'">
      <a-button @click="showData(activeData.option.defaultValue)">查看</a-button>
    </a-form-item>
    <a-form-item label="数据接口" v-if="activeData.dataType === 'dynamic'">
      <InterfaceModal :value="activeData.propsApi" :title="activeData.propsName" @change="onPropsApiChange" />
    </a-form-item>
    <a-form-item label="参数设置" v-if="activeData.dataType === 'dynamic' && activeData.templateJson?.length">
      <SelectInterfaceBtn :template-json="activeData.templateJson" :show-system-form-id="false" :type="2" />
    </a-form-item>
    <template v-if="activeData.dataType === 'dynamic' && activeData.propsApi && activeData.kingcmaioaKey != 'rankList'">
      <a-form-item label="映射关系">
        <a-table :data-source="activeData.mappingConfig" :columns="mappingColumns" size="small" :pagination="false">
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'field'">
              <span>{{ record[column.key] }}<BasicHelp :text="titleKeyMap.find((item) => item.field === record[column.key])?.title" /></span>
            </template>
            <template v-if="column.key === 'value'">
              <a-auto-complete
                class="text-left"
                v-model:value="record[column.key]"
                placeholder="请输入"
                :options="state.options"
                allow-clear
                @focus="onFocus(record[column.key])"
                @search="debounceOnSearch(record[column.key])" />
            </template>
          </template>
        </a-table>
      </a-form-item>
    </template>
    <template v-if="activeData.kingcmaioaKey == 'rankList'">
      <a-divider>列表字段</a-divider>
      <div class="options-list">
        <draggable v-model="activeData.option.columnOptions" :animation="300" group="selectItem" handle=".option-drag" item-key="id">
          <template #item="{ element, index }">
            <div class="select-item">
              <div class="select-line-icon option-drag">
                <i class="icon-ym icon-ym-darg"></i>
              </div>
              <kingcmaioa-i18n-input v-model:value="element.label" v-model:i18n="element.labelI18nCode" placeholder="列名" />
              <a-auto-complete
                v-model:value="element.value"
                placeholder="字段"
                :options="state.options"
                allow-clear
                @focus="onFocus(element.value)"
                @search="debounceOnSearch(element.value)" />
              <div class="close-btn select-line-icon" :class="{ 'opacity-50': activeData.option.columnOptions.length == 1 }" @click="handleDel(index)">
                <i class="icon-ym icon-ym-btn-clearn"></i>
              </div>
            </div>
          </template>
        </draggable>
        <div class="add-btn">
          <a-button type="link" pre-icon="icon-ym icon-ym-btn-add" @click="addSelectItem">添加字段</a-button>
        </div>
      </div>
    </template>
    <div v-if="activeData.option.styleType == 7 && activeData.kingcmaioaKey == 'barChart'" class="my-[20px]">
      <a-table :data-source="activeData.option.barType" :columns="columns" size="small" :pagination="false">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'title'"> {{ record[column.key] }} </template>
          <template v-if="column.key === 'type'">
            <kingcmaioa-select v-model:value="record[column.key]" placeholder="请选择" :options="barTypeList" show-search />
          </template>
        </template>
      </a-table>
    </div>
    <Refresh v-if="activeData.dataType === 'dynamic' && activeData.propsApi" :refresh="activeData.refresh" />
    <JsonModal @register="registerJson" @change="handleRefreshData" />
  </a-collapse-panel>
</template>

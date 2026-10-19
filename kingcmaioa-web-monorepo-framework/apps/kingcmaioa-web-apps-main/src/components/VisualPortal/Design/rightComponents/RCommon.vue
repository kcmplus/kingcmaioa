<script lang="ts" setup>
import { computed, onMounted, reactive, toRefs } from 'vue';

import { useModal } from '@kingcmaioa/ui/modal';

import { cloneDeep } from 'lodash-es';

import { getAtlas } from '#/api/onlineDev/portal';
import { InterfaceModal } from '#/components/CommonModal';
import { SelectInterfaceBtn } from '#/components/Interface';
import { alignOptions } from '#/utils/constants';

import {
  appTodoStyleList,
  arrowList,
  barStyleList,
  colCountList,
  dataTypeList,
  directionList,
  fillStyleList,
  imageStyleList,
  indicatorPositionList,
  layoutStyleList,
  lineStyleList,
  mapStyleList,
  noStyleTypeList,
  pieStyleList,
  playNumberList,
  radarStyleList,
  rankStyleList,
  sortList,
  textStyleList,
  timeStyleList,
  underLineList,
  videoStyleList,
} from '../helper/dataMap';
import CarouselModal from './RCarouselModal.vue';
import DataBoardModal from './RDataBoardModal.vue';
import EditorModal from './REditorModal.vue';
import FilterListModal from './RFilterListModal.vue';
import Link from './RLink.vue';
import MapSet from './RMapSet.vue';
import Refresh from './RRefresh.vue';
import TextSet from './RTextSet.vue';
import TodoModal from './RTodoModal.vue';

interface State {
  mapOptions: any[];
  fileList: any[];
}

const props = defineProps(['activeData', 'menuList', 'appMenuList', 'showType', 'layout']);
const state = reactive<State>({
  mapOptions: [],
  fileList: [],
});
const { mapOptions, fileList } = toRefs(state);
const [registerEditor, { openModal: openEditorModal }] = useModal();
const [registerCarousel, { openModal: openCarouselModal }] = useModal();
const [registerTodo, { openModal: openTodoModal }] = useModal();
const [registerDataBoard, { openModal: openDataBoardModal }] = useModal();
const [registerFilterList, { openModal: openFilterListModal }] = useModal();
const getStyleTypeOptions = computed(() => {
  const kingcmaioaKey = props.activeData.kingcmaioaKey;
  if (kingcmaioaKey == 'barChart') return cloneDeep(barStyleList);
  if (kingcmaioaKey == 'lineChart') return lineStyleList;
  if (kingcmaioaKey == 'pieChart') return pieStyleList;
  if (kingcmaioaKey == 'radarChart') return radarStyleList;
  if (kingcmaioaKey == 'rankList') return rankStyleList;
  if (kingcmaioaKey == 'timeAxis') return timeStyleList;
  if (kingcmaioaKey == 'image') return imageStyleList;
  if (kingcmaioaKey == 'video') return videoStyleList;
  return mapStyleList;
});
const textAutoplayModeList = [
  { fullName: '横向', id: 'left' },
  { fullName: '纵向', id: 'up' },
];

function getTitle() {
  const kingcmaioaKey = props.activeData.kingcmaioaKey;
  if (kingcmaioaKey == 'barChart') return '柱状图设置';
  if (kingcmaioaKey == 'lineChart') return '折线图设置';
  if (kingcmaioaKey == 'pieChart') return '饼图设置';
  if (kingcmaioaKey == 'radarChart') return '雷达图设置';
  if (kingcmaioaKey == 'rankList') return '排行榜设置';
  if (kingcmaioaKey == 'timeAxis') return '时间轴设置';
  if (kingcmaioaKey == 'text') return '文本设置';
  if (kingcmaioaKey == 'image') return '图片设置';
  if (kingcmaioaKey == 'carousel') return '轮播图设置';
  if (kingcmaioaKey == 'video') return '视频设置';
  if (kingcmaioaKey == 'iframe') return 'Iframe设置';
  if (kingcmaioaKey == 'mapChart') return '地图设置';
  if (kingcmaioaKey == 'todo') return '待办设置';
  if (kingcmaioaKey == 'dataBoard') return '数据面板设置';
  if (kingcmaioaKey == 'filter') return '筛选器设置';
}
function getTipLabel() {
  const kingcmaioaKey = props.activeData.kingcmaioaKey;
  if (kingcmaioaKey == 'barChart') return 'APP不支持背景类型，默认显示基础类型';
  if (kingcmaioaKey == 'lineChart') return 'APP不支持堆叠类型，默认显示基础类型';
  if (kingcmaioaKey == 'mapChart') return 'APP不支持柱形和柱形排名类型，默认显示散点类型';
  return '';
}
function onStyleTypeChange(val) {
  const kingcmaioaKey = props.activeData.kingcmaioaKey;
  if (kingcmaioaKey == 'image' || kingcmaioaKey == 'video') {
    props.activeData.propsApi = '';
    props.activeData.propsName = '';
    props.activeData.dataType = 'static';
    props.activeData.option.defaultValue = '';
    if (val == '3') props.activeData.dataType = 'dynamic';
  }
}
function initMapData() {
  getAtlas().then((res) => {
    state.mapOptions = res.data;
  });
}
function initData() {
  state.fileList = [];
  if (props.activeData.kingcmaioaKey == 'video' && props.activeData.option.defaultValue && props.activeData.option.styleType == 1) {
    state.fileList = [props.activeData.option.defaultValue];
  }
}
function renderKeyChange() {
  props.activeData.renderKey = Date.now();
}
function textChange() {
  props.activeData.option.defaultValue = '';
  if (props.activeData.dataType == 'static') props.activeData.option.defaultValue = '智能oa工作台';
}
function dataTypeChange() {
  props.activeData.option.defaultValue = '';
  props.activeData.option.defaultValueI18nCode = '';
  if (props.activeData.dataType == 'static') props.activeData.option.defaultValue = '智能oa工作台';
  props.activeData.propsApi = '';
  props.activeData.propsName = '';
  props.activeData.templateJson = [];
}
function dataBoardDataTypeChange() {
  props.activeData.propsApi = '';
  props.activeData.propsName = '';
  props.activeData.templateJson = [];
  renderKeyChange();
}
function onPropsApiChange(val, item) {
  if (val) {
    props.activeData.propsApi = val;
    props.activeData.propsName = item.fullName;
    props.activeData.refresh.autoRefresh = false;
    props.activeData.templateJson = item.parameterJson ? JSON.parse(item.parameterJson).map((o) => ({ ...o, relationField: '', sourceType: 2 })) : [];
  } else {
    props.activeData.propsApi = '';
    props.activeData.propsName = '';
    props.activeData.templateJson = [];
  }
  renderKeyChange();
}
function showEditor() {
  openEditorModal(true, { value: props.activeData.option.defaultValue });
}
function handleRefreshData(data) {
  const type = props.showType == 'pc' ? 'defaultValue' : 'appDefaultValue';
  props.activeData.option[type] = data;
  renderKeyChange();
}
function handleRefresh(data) {
  props.activeData.option.defaultValue = data;
  renderKeyChange();
}
function openCarousel() {
  openCarouselModal(true, getData());
}
function openTodo() {
  openTodoModal(true, getData(1));
}
function openDataBoard() {
  openDataBoardModal(true, getData());
}
function openFilterList() {
  const suportList = new Set(['barChart', 'customEcharts', 'dataBoard', 'lineChart', 'mapChart', 'pieChart', 'radarChart', 'rankList', 'tableList']);
  const layout = props.layout
    .filter((o) => suportList.has(o.kingcmaioaKey) && o.dataType == 'dynamic' && o.propsApi && o.templateJson?.length)
    .map((o) => ({ id: o.i, fullName: o.label, templateJson: o.templateJson, field: '' }));
  openFilterListModal(true, { filterList: props.activeData.option.filterList, layout });
}
function onFilterListChange(data) {
  props.activeData.option.filterList = data;
  renderKeyChange();
}
function getData(flag?) {
  return {
    menuList: props.menuList,
    appMenuList: props.appMenuList,
    showType: props.showType,
    data: props.showType == 'pc' || flag ? props.activeData.option.defaultValue : props.activeData.option.appDefaultValue,
    dataType: props.activeData.dataType,
    interfaceId: props.activeData.propsApi,
  };
}
function onUploadFileChange(e) {
  props.activeData.option.defaultValue = e.length ? e[0] : '';
}

onMounted(() => {
  initMapData();
  initData();
});
</script>
<template>
  <a-collapse-panel key="1">
    <template #header>{{ getTitle() }}</template>
    <a-form-item v-if="!noStyleTypeList.includes(activeData.kingcmaioaKey)">
      <template #label>风格类型<BasicHelp v-if="!!getTipLabel()" :text="getTipLabel()" /></template>
      <kingcmaioa-select v-model:value="activeData.option.styleType" :options="getStyleTypeOptions" placeholder="请选择" show-search @change="onStyleTypeChange" />
    </a-form-item>
    <template v-if="activeData.kingcmaioaKey == 'lineChart'">
      <a-form-item label="面积堆积">
        <a-switch v-model:checked="activeData.option.areaStyle" />
      </a-form-item>
      <a-form-item label="线条宽度">
        <a-slider v-model:value="activeData.option.seriesLineStyleWidth" :min="1" :max="20" />
      </a-form-item>
      <a-form-item label="点的大小" v-show="showType == 'pc'">
        <a-slider v-model:value="activeData.option.seriesSymbolRotate" :max="20" />
      </a-form-item>
    </template>
    <template v-if="activeData.kingcmaioaKey == 'pieChart'">
      <a-form-item label="南丁格尔图" v-show="showType == 'pc' || activeData.option.styleType == 1">
        <a-switch v-model:checked="activeData.option.roseType" />
      </a-form-item>
      <a-form-item label="自动排序" v-show="showType == 'pc'">
        <a-switch v-model:checked="activeData.option.sortable" />
      </a-form-item>
      <a-form-item label="不展示零">
        <a-switch v-model:checked="activeData.option.showZero" />
      </a-form-item>
    </template>
    <template v-if="activeData.kingcmaioaKey == 'radarChart'">
      <a-form-item label="指示器大小" v-show="showType == 'pc'">
        <a-input-number v-model:value="activeData.option.radarAxisNameFontSize" :min="12" :max="25" />
      </a-form-item>
      <a-form-item label="指示器加粗" v-show="showType == 'pc'">
        <a-switch v-model:checked="activeData.option.radarAxisNameFontWeight" />
      </a-form-item>
      <a-form-item label="指示器颜色">
        <kingcmaioa-color-picker v-model:value="activeData.option.radarAxisNameColor" size="small" />
      </a-form-item>
      <a-form-item label="区域透明度" v-show="showType == 'pc'">
        <a-slider v-model:value="activeData.option.seriesAreaStyleOpacity" :max="1" :step="0.1" />
      </a-form-item>
    </template>
    <template v-if="activeData.kingcmaioaKey == 'mapChart'">
      <MapSet :active-data="activeData" :map-options="mapOptions" :show-type="showType" />
    </template>
    <template v-if="activeData.kingcmaioaKey == 'timeAxis'">
      <a-form-item>
        <template #label>标签布局<BasicHelp text="APP不支持所有交错类型，默认显示轴右侧" /></template>
        <kingcmaioa-select v-model:value="activeData.option.layout" :options="layoutStyleList" placeholder="请选择" show-search />
      </a-form-item>
      <a-form-item label="排序">
        <kingcmaioa-radio v-model:value="activeData.option.sortable" :options="sortList" option-type="button" button-style="solid" />
      </a-form-item>
      <a-form-item label="显示条数">
        <a-input-number v-model:value="activeData.option.showNumber" placeholder="请输入" min="0" :max="50" v-if="showType == 'pc'" />
        <a-input-number v-model:value="activeData.option.appShowNumber" placeholder="请输入" min="0" :max="50" v-else />
      </a-form-item>
    </template>
    <template v-if="activeData.kingcmaioaKey == 'text'">
      <a-form-item label="文本类型">
        <kingcmaioa-radio v-model:value="activeData.option.styleType" :options="textStyleList" option-type="button" button-style="solid" @change="textChange" />
      </a-form-item>
      <a-form-item label="数据类型">
        <kingcmaioa-radio v-model:value="activeData.dataType" :options="dataTypeList" option-type="button" button-style="solid" @change="dataTypeChange" />
      </a-form-item>
      <a-form-item label="文本内容" v-if="activeData.dataType == 'static'">
        <kingcmaioa-i18n-input
          v-if="activeData.option.styleType == 1"
          v-model:value="activeData.option.defaultValue"
          v-model:i18n="activeData.option.defaultValueI18nCode"
          placeholder="请输入" />
        <a-button v-if="activeData.option.styleType == 2" @click="showEditor()">设置</a-button>
      </a-form-item>
      <template v-else>
        <a-form-item label="数据接口">
          <InterfaceModal :value="activeData.propsApi" :title="activeData.propsName" @change="onPropsApiChange" />
        </a-form-item>
        <a-form-item label="参数设置" v-if="activeData.templateJson?.length">
          <SelectInterfaceBtn :template-json="activeData.templateJson" :show-system-form-id="false" :type="2" />
        </a-form-item>
        <Refresh v-if="activeData.propsApi" :refresh="activeData.refresh" />
      </template>
      <template v-if="activeData.option.styleType != 2">
        <a-form-item label="文本大小">
          <a-input-number v-model:value="activeData.option.textFontSize" :min="12" :max="25" placeholder="请输入" />
        </a-form-item>
        <a-form-item label="文本加粗">
          <a-switch v-model:checked="activeData.option.textFontWeight" />
        </a-form-item>
        <a-form-item label="文本斜体">
          <a-switch v-model:checked="activeData.option.textFontStyle" />
        </a-form-item>
        <a-form-item label="文本颜色">
          <kingcmaioa-color-picker v-model:value="activeData.option.textFontColor" size="small" />
        </a-form-item>
        <a-form-item label="文本位置">
          <kingcmaioa-radio v-model:value="activeData.option.textLeft" :options="alignOptions" option-type="button" button-style="solid" class="right-radio" />
        </a-form-item>
        <a-form-item label="文本下划线">
          <kingcmaioa-radio v-model:value="activeData.option.textUnderLine" :options="underLineList" option-type="button" button-style="solid" />
        </a-form-item>
      </template>
      <a-form-item label="文本滚动" v-if="activeData.option.styleType != '2'">
        <a-switch v-model:checked="activeData.option.textAutoplay" />
      </a-form-item>
      <template v-if="activeData.option.textAutoplay && activeData.option.styleType != '2'">
        <a-form-item label="滚动方向" v-if="showType == 'pc'">
          <kingcmaioa-radio
            v-model:value="activeData.option.textAutoplayMode"
            :options="textAutoplayModeList"
            option-type="button"
            button-style="solid"
            @change="renderKeyChange" />
        </a-form-item>
        <a-form-item label="滚动速度">
          <a-input-number v-model:value="activeData.option.textAutoplaySpeed" :min="10" :max="100" @change="renderKeyChange" />
        </a-form-item>
      </template>
      <a-form-item label="背景色">
        <kingcmaioa-color-picker v-model:value="activeData.option.textBgColor" size="small" />
      </a-form-item>
      <Link :active-data="activeData" :menu-list="menuList" :app-menu-list="appMenuList" :show-type="showType" />
    </template>
    <template v-if="activeData.kingcmaioaKey == 'image'">
      <a-form-item label="图片来源">
        <kingcmaioa-radio
          v-model:value="activeData.option.styleType"
          :options="imageStyleList"
          option-type="button"
          button-style="solid"
          @change="onStyleTypeChange"
          class="right-radio-more" />
      </a-form-item>
      <a-form-item label="上传图片" v-if="activeData.option.styleType == 1">
        <KingcmaioaUploadImgSingle v-model:value="activeData.option.defaultValue" />
      </a-form-item>
      <a-form-item v-else-if="activeData.option.styleType == 2">
        <template #label>图片地址<BasicHelp text="地址以http://或https://为开头" /></template>
        <a-input v-model:value="activeData.option.defaultValue" placeholder="请输入" />
      </a-form-item>
      <template v-else>
        <a-form-item label="数据接口">
          <InterfaceModal :value="activeData.propsApi" :title="activeData.propsName" @change="onPropsApiChange" />
        </a-form-item>
        <a-form-item label="参数设置" v-if="activeData.templateJson?.length">
          <SelectInterfaceBtn :template-json="activeData.templateJson" :show-system-form-id="false" :type="2" />
        </a-form-item>
        <Refresh v-if="activeData.propsApi" :refresh="activeData.refresh" />
      </template>
      <a-form-item label="填充方式">
        <kingcmaioa-select v-model:value="activeData.option.imageFillStyle" :options="fillStyleList" placeholder="请选择" show-search />
      </a-form-item>
      <a-form-item label="文本内容">
        <kingcmaioa-i18n-input v-model:value="activeData.option.textDefaultValue" v-model:i18n="activeData.option.textDefaultValueI18nCode" placeholder="请输入" />
      </a-form-item>
      <TextSet :active-data="activeData" />
      <Link :active-data="activeData" :menu-list="menuList" :app-menu-list="appMenuList" :show-type="showType" />
    </template>
    <template v-if="activeData.kingcmaioaKey == 'carousel'">
      <a-form-item label="轮播图方向" v-show="showType == 'pc'">
        <kingcmaioa-radio
          v-model:value="activeData.option.carouselDirection"
          :options="directionList"
          option-type="button"
          button-style="solid"
          @change="renderKeyChange" />
      </a-form-item>
      <a-form-item label="自动轮播">
        <a-switch v-model:checked="activeData.option.carouselAutoplay" />
      </a-form-item>
      <a-form-item label="轮播间隔">
        <a-input-number v-model:value="activeData.option.carouselInterval" placeholder="请输入" :min="500" :max="500000" addon-after="ms" />
      </a-form-item>
      <a-form-item label="指示点显示">
        <kingcmaioa-radio
          v-model:value="activeData.option.carouselIndicatorPosition"
          :options="indicatorPositionList"
          option-type="button"
          button-style="solid"
          :field-names="{ label: activeData.option.carouselDirection == 'horizontal' ? 'label' : 'title' }" />
      </a-form-item>
      <template v-if="showType == 'pc'">
        <a-form-item label="箭头显示" v-if="activeData.option.carouselDirection == 'horizontal'">
          <kingcmaioa-radio v-model:value="activeData.option.carouselArrow" :options="arrowList" option-type="button" button-style="solid" />
        </a-form-item>
      </template>
      <a-form-item label="3D效果" v-if="showType == 'app'">
        <a-switch v-model:checked="activeData.option.carouselType" />
      </a-form-item>
      <a-form-item label="选项">
        <a-button @click="openCarousel">设置</a-button>
      </a-form-item>
      <Refresh
        :refresh="activeData.refresh"
        v-show="activeData.option[showType == 'pc' ? 'defaultValue' : 'appDefaultValue'].some((ele) => ele.dataType === 3)" />
      <a-form-item label="填充方式">
        <kingcmaioa-select v-model:value="activeData.option.imageFillStyle" :options="fillStyleList" placeholder="请选择" show-search />
      </a-form-item>
      <CarouselModal @register="registerCarousel" @change="handleRefreshData" />
      <TextSet :active-data="activeData" />
    </template>
    <template v-if="activeData.kingcmaioaKey == 'video'">
      <a-form-item label="视频来源">
        <kingcmaioa-radio
          v-model:value="activeData.option.styleType"
          :options="videoStyleList"
          option-type="button"
          button-style="solid"
          @change="onStyleTypeChange"
          class="right-radio-more" />
      </a-form-item>
      <a-form-item label="上传视频" v-if="activeData.option.styleType == '1'">
        <KingcmaioaUploadFile v-model:value="fileList" :limit="1" button-text="上传视频" accept="video/*" :file-size="100" @change="onUploadFileChange" />
      </a-form-item>
      <a-form-item v-else-if="activeData.option.styleType == 2">
        <template #label>视频地址<BasicHelp text="地址以http://或https://开头" /></template>
        <a-input v-model:value="activeData.option.defaultValue" placeholder="请输入" />
      </a-form-item>
      <template v-else>
        <a-form-item label="数据接口">
          <InterfaceModal :value="activeData.propsApi" :title="activeData.propsName" @change="onPropsApiChange" />
        </a-form-item>
        <a-form-item label="参数设置" v-if="activeData.templateJson?.length">
          <SelectInterfaceBtn :template-json="activeData.templateJson" :show-system-form-id="false" :type="2" />
        </a-form-item>
        <Refresh v-if="activeData.dataType === 'dynamic' && activeData.propsApi" :refresh="activeData.refresh" />
      </template>
      <a-form-item label="自动播放">
        <a-switch v-model:checked="activeData.option.videoAutoplay" />
      </a-form-item>
      <a-form-item label="播放频率">
        <kingcmaioa-radio v-model:value="activeData.option.playNumber" :options="playNumberList" option-type="button" button-style="solid" class="right-radio-more" />
      </a-form-item>
      <a-form-item label="静音播放">
        <a-switch v-model:checked="activeData.option.mutePlay" />
      </a-form-item>
    </template>
    <template v-if="activeData.kingcmaioaKey == 'iframe'">
      <a-form-item>
        <template #label>链接地址<BasicHelp text="地址以http://或https://为开头" /></template>
        <a-input v-model:value="activeData.option.defaultValue" placeholder="请输入" />
      </a-form-item>
    </template>
    <template v-if="activeData.kingcmaioaKey == 'todo'">
      <template v-if="showType == 'app'">
        <a-form-item label="风格类型">
          <kingcmaioa-select v-model:value="activeData.option.styleType" :options="appTodoStyleList" placeholder="请选择" show-search />
        </a-form-item>
        <template v-if="activeData.option.styleType == 2">
          <a-form-item label="每行选项数">
            <a-input-number v-model:value="activeData.option.appRowNumber" placeholder="请输入" :min="1" :max="10" />
          </a-form-item>
          <a-form-item label="显示边框">
            <a-switch v-model:checked="activeData.option.appShowBorder" />
          </a-form-item>
        </template>
      </template>
      <template v-else>
        <a-form-item label="每行选项数">
          <a-input-number v-model:value="activeData.option.rowNumber" placeholder="请输入" :min="1" :max="10" />
        </a-form-item>
        <a-form-item label="显示边框">
          <a-switch v-model:checked="activeData.option.showBorder" />
        </a-form-item>
      </template>
      <a-form-item label="选项">
        <a-button @click="openTodo">设置</a-button>
      </a-form-item>
      <Refresh :refresh="activeData.refresh" />
      <TodoModal @register="registerTodo" @change="handleRefresh" />
      <a-form-item label="名称大小">
        <a-input-number v-model:value="activeData.option.labelFontSize" placeholder="请输入" :min="12" :max="25" />
      </a-form-item>
      <a-form-item label="名称加粗">
        <a-switch v-model:checked="activeData.option.labelFontWeight" />
      </a-form-item>
      <a-form-item label="名称颜色">
        <kingcmaioa-color-picker v-model:value="activeData.option.labelFontColor" size="small" />
      </a-form-item>
      <a-form-item label="数值大小">
        <a-input-number v-model:value="activeData.option.valueFontSize" placeholder="请输入" :min="12" :max="25" />
      </a-form-item>
      <a-form-item label="数值加粗">
        <a-switch v-model:checked="activeData.option.valueFontWeight" />
      </a-form-item>
      <a-form-item label="数值颜色">
        <kingcmaioa-color-picker v-model:value="activeData.option.valueFontColor" size="small" />
      </a-form-item>
      <a-form-item label="数值背景色" v-if="showType == 'app'">
        <kingcmaioa-color-picker v-model:value="activeData.option.valueFontBgColor" size="small" />
      </a-form-item>
    </template>
    <template v-if="activeData.kingcmaioaKey == 'dataBoard'">
      <template v-if="showType == 'app'">
        <a-form-item label="风格类型">
          <kingcmaioa-select v-model:value="activeData.option.appStyleType" :options="appTodoStyleList" placeholder="请选择" show-search />
        </a-form-item>
        <template v-if="activeData.option.appStyleType == 2">
          <a-form-item label="每行选项数">
            <a-input-number v-model:value="activeData.option.appRowNumber" placeholder="请输入" :min="1" :max="10" />
          </a-form-item>
          <a-form-item label="显示边框">
            <a-switch v-model:checked="activeData.option.appShowBorder" />
          </a-form-item>
        </template>
      </template>
      <template v-else>
        <a-form-item label="每行选项数">
          <a-input-number v-model:value="activeData.option.rowNumber" placeholder="请输入" :min="1" :max="10" />
        </a-form-item>
        <a-form-item label="显示边框">
          <a-switch v-model:checked="activeData.option.showBorder" />
        </a-form-item>
      </template>
      <a-divider>选项设置</a-divider>
      <a-form-item label="数据类型">
        <kingcmaioa-radio v-model:value="activeData.dataType" :options="dataTypeList" option-type="button" button-style="solid" @change="dataBoardDataTypeChange" />
      </a-form-item>
      <template v-if="activeData.dataType === 'dynamic'">
        <a-form-item label="数据接口">
          <InterfaceModal :value="activeData.propsApi" :title="activeData.propsName" @change="onPropsApiChange" />
        </a-form-item>
        <a-form-item label="参数设置" v-if="activeData.templateJson?.length">
          <SelectInterfaceBtn :template-json="activeData.templateJson" :show-system-form-id="false" :type="2" />
        </a-form-item>
        <Refresh :refresh="activeData.refresh" v-if="activeData.propsApi" />
      </template>
      <a-form-item label="选项">
        <a-button @click="openDataBoard">设置</a-button>
      </a-form-item>
      <DataBoardModal @register="registerDataBoard" @change="handleRefreshData" />
      <a-divider>选项样式</a-divider>
      <a-form-item label="名称大小">
        <a-input-number v-model:value="activeData.option.labelFontSize" placeholder="请输入" :min="12" :max="25" />
      </a-form-item>
      <a-form-item label="名称加粗">
        <a-switch v-model:checked="activeData.option.labelFontWeight" />
      </a-form-item>
      <a-form-item label="名称颜色">
        <kingcmaioa-color-picker v-model:value="activeData.option.labelFontColor" size="small" />
      </a-form-item>
      <a-form-item label="数值大小">
        <a-input-number v-model:value="activeData.option.valueFontSize" placeholder="请输入" :min="12" :max="25" />
      </a-form-item>
      <a-form-item label="数值加粗">
        <a-switch v-model:checked="activeData.option.valueFontWeight" />
      </a-form-item>
      <a-form-item label="数值颜色">
        <kingcmaioa-color-picker v-model:value="activeData.option.valueFontColor" size="small" />
      </a-form-item>
      <a-form-item label="单位大小">
        <a-input-number v-model:value="activeData.option.unitFontSize" placeholder="请输入" :min="12" :max="25" />
      </a-form-item>
      <a-form-item label="单位加粗">
        <a-switch v-model:checked="activeData.option.unitFontWeight" />
      </a-form-item>
      <a-form-item label="单位颜色">
        <kingcmaioa-color-picker v-model:value="activeData.option.unitFontColor" size="small" />
      </a-form-item>
    </template>
    <template v-if="activeData.kingcmaioaKey == 'filter'">
      <a-form-item label="启用筛选按钮">
        <a-switch v-model:checked="activeData.option.showActionButtonGroup" />
      </a-form-item>
      <a-form-item label="每行筛选框数">
        <kingcmaioa-radio v-model:value="activeData.option.colCount" :options="colCountList" option-type="button" button-style="solid" />
      </a-form-item>
      <a-form-item label="筛选器配置">
        <a-button @click="openFilterList">设置</a-button>
      </a-form-item>
      <FilterListModal @register="registerFilterList" @change="onFilterListChange" />
    </template>
    <EditorModal @register="registerEditor" @change="handleRefresh" />
  </a-collapse-panel>
</template>

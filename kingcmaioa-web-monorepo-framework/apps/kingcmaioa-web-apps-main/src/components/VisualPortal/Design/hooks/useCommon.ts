import { computed, reactive, toRefs, unref, watch } from 'vue';

import { useGlobSetting } from '@kingcmaioa/hooks';

import { cloneDeep } from 'lodash-es';

import { getDatasetRes } from '#/api/systemData/dataset';
import { getParamList } from '#/utils/kingcmaioa';

import CardHeader from '../../Portal/CardHeader/index.vue';
import webLink from '../../Portal/Link/index.vue';

export function useCommon(activeData) {
  interface State {
    firstData: any;
    secondData: any;
    thirdData: any;
    otherDataList: any[];
    value: string;
    list: any[];
    timeList: any[];
  }

  const state = reactive<State>({
    firstData: {},
    secondData: {},
    thirdData: {},
    otherDataList: [],
    value: '',
    list: [],
    timeList: [],
  });
  const { firstData, secondData, thirdData, otherDataList, value, list, timeList } = toRefs(state);
  const arrayList = new Set(['carousel', 'rankList', 'timeAxis']);
  const globSetting = useGlobSetting();

  const getOption = computed(() => activeData.option);
  const getKingcmaioaKey = computed(() => activeData.kingcmaioaKey);

  watch(
    () => unref(getOption).styleType,
    (val) => {
      if (unref(getKingcmaioaKey) == 'rankList' && (val == 3 || val == 4)) handleRankList();
    },
  );
  watch(
    () => activeData.dataType,
    () => {
      if (arrayList.has(unref(getKingcmaioaKey))) {
        getOption.value.defaultValue = [];
        state.list = [];
      }
    },
  );
  watch(
    () => unref(getOption).defaultValue,
    (val) => {
      if (arrayList.has(unref(getKingcmaioaKey))) {
        state.list = cloneDeep(val);
      } else {
        state.value = cloneDeep(val);
      }
      if (unref(getKingcmaioaKey) == 'rankList' && (getOption.value.styleType == 3 || getOption.value.styleType == 4)) handleRankList();
      if (unref(getKingcmaioaKey) == 'timeAxis') handleTimeAxis();
      if (unref(getKingcmaioaKey) == 'video' && getOption.value.styleType == 1 && val.url) state.value = globSetting.apiURL + val.url;
    },
    { immediate: true, deep: true },
  );
  watch(
    () => unref(getOption).sortable,
    () => handleTimeAxis(),
  );
  watch(
    () => unref(getOption).showNumber,
    () => handleTimeAxis(),
  );
  watch(
    () => activeData.propsApi,
    (val) => {
      if (activeData.dataType === 'static' || !val) return;
      state.list = [];
      state.value = '';
      const query = { paramList: getParamList(activeData.templateJson) };
      getDatasetRes(val, query).then((res) => {
        if (arrayList.has(unref(getKingcmaioaKey))) {
          state.list = Array.isArray(res.data?.list) ? res.data.list : [];
          if (unref(getKingcmaioaKey) == 'rankList' && (unref(getOption).styleType == 3 || unref(getOption).styleType == 4)) handleRankList();
          if (unref(getKingcmaioaKey) == 'timeAxis') handleTimeAxis();
        } else {
          state.value = res.data;
        }
      });
    },
  );
  watch(
    () => activeData.mappingConfig,
    () => {
      handleTimeAxis();
    },
    { deep: true },
  );

  function init() {
    if (activeData.dataType === 'dynamic') {
      initDynamicData();
    } else {
      handleData(activeData.option.defaultValue);
    }
  }
  function initDynamicData(searchInfo?) {
    if (activeData.dataType !== 'dynamic' || !activeData.propsApi) return;
    let paramList: any[] = getParamList(activeData.templateJson);
    if (searchInfo && paramList.length) {
      paramList = paramList.map((o) => {
        Object.keys(searchInfo).forEach((key) => {
          if (o.field == key) o.relationField = searchInfo[key];
        });
        return o;
      });
    }
    getDatasetRes(activeData.propsApi, { paramList }).then((res) => {
      const data = Array.isArray(res.data?.list) ? res.data.list : [];
      handleData(data);
    });
  }
  function mappingConfig() {
    const optionData = cloneDeep(state.list) || [];
    if (!activeData.mappingConfig || activeData.dataType === 'static') return optionData;
    if (activeData.kingcmaioaKey == 'timeAxis')
      return optionData.map((o) => ({
        content: o[activeData.mappingConfig[0].value ? activeData.mappingConfig[0].value : 'content'],
        timestamp: o[activeData.mappingConfig[1].value ? activeData.mappingConfig[1].value : 'timestamp'],
      }));
  }
  function handleData(val) {
    const option = activeData.option;
    if (arrayList.has(unref(getKingcmaioaKey))) {
      state.list = cloneDeep(val);
    } else {
      state.value = cloneDeep(val);
    }
    if (unref(getKingcmaioaKey) == 'rankList' && (option.styleType == 3 || option.styleType == 4)) handleRankList();
    if (unref(getKingcmaioaKey) == 'timeAxis') handleTimeAxis();
    if (unref(getKingcmaioaKey) == 'video' && option.styleType == 1 && val.url) state.value = globSetting.apiURL + val.url;
  }
  function handleRankList() {
    state.firstData = {};
    state.secondData = {};
    state.thirdData = {};
    state.otherDataList = [];
    if (state.list && state.list.length) state.firstData = state.list[0];
    if (state.list && state.list.length && state.list.length >= 2) state.secondData = state.list[1];
    if (state.list && state.list.length && state.list.length >= 3) state.thirdData = state.list[2];
    state.otherDataList = cloneDeep(state.list).slice(3, state.list.length);
  }
  function handleTimeAxis() {
    const showNumber = unref(getOption).showNumber || 50;
    const mappingConfigList: any[] = mappingConfig() || [];
    const list = mappingConfigList.slice(0, showNumber);
    state.timeList = cloneDeep(list);
    if (activeData.option.sortable == 2) state.timeList.reverse();
  }

  return {
    CardHeader,
    webLink,
    getOption,
    value,
    list,
    firstData,
    secondData,
    thirdData,
    otherDataList,
    timeList,
    init,
    initDynamicData,
  };
}

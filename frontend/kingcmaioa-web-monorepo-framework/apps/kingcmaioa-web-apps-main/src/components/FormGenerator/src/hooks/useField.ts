import { reactive, toRefs } from 'vue';

import { useDebounceFn } from '@vueuse/core';

import { getDatasetInfo } from '#/api/systemData/dataset';

export function useField(activeData) {
  interface State {
    options: any[];
    allOptions: any[];
  }

  const state = reactive<State>({
    options: [],
    allOptions: [],
  });
  const { options, allOptions } = toRefs(state);
  const debounceOnSearch = useDebounceFn(onSearch, 300);

  function onSearch(searchText: string) {
    state.options = state.allOptions.filter((o) => o.value.toLowerCase().includes(searchText.toLowerCase()));
  }
  function onFocus(searchText) {
    onSearch(searchText);
  }
  function initFieldData() {
    const kingcmaioaKey = activeData.__config__.kingcmaioaKey;
    const list = new Set(['autoComplete', 'popupSelect', 'popupTableSelect']);
    if (list.has(kingcmaioaKey)) {
      if (!activeData.interfaceId) return (state.allOptions = []);
    } else {
      if (activeData.__config__.dataType !== 'dynamic' || !activeData.__config__.propsUrl) return (state.allOptions = []);
    }
    const url = list.has(kingcmaioaKey) ? activeData.interfaceId : activeData.__config__.propsUrl;
    getDatasetInfo(url).then((res) => {
      state.allOptions = res.data.fields.map((o) => ({ value: o.field, label: o.field }));
    });
  }

  return {
    options,
    allOptions,
    debounceOnSearch,
    onFocus,
    initFieldData,
  };
}

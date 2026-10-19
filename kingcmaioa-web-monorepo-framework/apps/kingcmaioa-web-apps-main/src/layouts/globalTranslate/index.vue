<script setup lang="ts">
import { nextTick, reactive, ref } from 'vue';

import { useAccessStore } from '@vben/stores';

import { useFloating } from '@floating-ui/vue';

import { sendTranslate } from '#/api/aiCenter/aiChat';

import { useGlobalSelection } from './useGlobalSelection';

const state = reactive({
  text: '',
  resultText: '',
  show: false,
});
const reference: any = ref(null);
const divRef = ref<HTMLDivElement>();
const accessStore = useAccessStore();
const { floatingStyles } = useFloating(reference, divRef);

useGlobalSelection('translate-popup-container', (text, position, show) => {
  if (!accessStore.accessToken || !show || !divRef.value || (show && !text)) return (state.show = false);
  state.text = text;

  sendTranslate({ keyword: text }).then((res) => {
    const { keyword = '', value = '' } = res.data || {};
    if (state.text !== keyword) return;
    state.resultText = value;
    if (!value || value === '无' || value === '文本无翻译' || value === '文本无语义') return;
    state.show = show;
    nextTick(() => {
      const wWidth = window.innerWidth;
      const wHeight = window.innerHeight;
      const cWidth = (divRef.value as HTMLDivElement).clientWidth;
      const cHeight = (divRef.value as HTMLDivElement).clientHeight;
      const clientX = position.clientX + cWidth >= wWidth ? wWidth - cWidth : position.clientX - cWidth <= 0 ? position.clientX + cWidth / 2 : position.clientX;
      const clientY =
        position.clientY + cHeight >= wHeight ? wHeight - cHeight : position.clientY - cHeight <= 0 ? position.clientY + 12 : position.clientY + 12;
      reference.value = {
        getBoundingClientRect() {
          return {
            width: 0,
            height: 0,
            x: clientX,
            y: clientY,
            top: clientY,
            left: clientX,
            right: clientX,
            bottom: clientY,
          };
        },
      };
    });
  });
});
</script>

<template>
  <div
    ref="divRef"
    class="translate-popup-container"
    :style="{
      display: state.show ? 'block' : 'none',
      ...floatingStyles,
    }">
    {{ state.resultText }}
  </div>
</template>

<style scoped lang="scss">
.translate-popup-container {
  position: absolute;
  z-index: 9999999;
  padding: 12px;
  font-size: 14px;
  white-space: pre-wrap;
  background-color: var(--app-main-background);
  border: 1px solid var(--border-color-base);
  border-radius: 8px;
  box-shadow: 0 2px 8px rgb(0 0 0 / 10%);
}
</style>

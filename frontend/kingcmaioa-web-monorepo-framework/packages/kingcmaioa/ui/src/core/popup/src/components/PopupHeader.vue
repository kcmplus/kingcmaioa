<script lang="ts">
import { defineComponent } from 'vue';

import { BasicTitle } from '@kingcmaioa/ui';

import { $t } from '@vben/locales';

import { ArrowLeftOutlined, FullscreenExitOutlined, FullscreenOutlined } from '@ant-design/icons-vue';
import { Tooltip } from 'ant-design-vue';

import { headerProps } from '../props';

export default defineComponent({
  components: { ArrowLeftOutlined, FullscreenExitOutlined, FullscreenOutlined, BasicTitle, Tooltip },
  emits: ['close', 'ok', 'continue', 'fullscreen'],
  inheritAttrs: false,
  name: 'BasicPopupHeader',
  props: {
    ...headerProps,
    fullScreen: { type: Boolean },
  },
  setup(_, { emit }) {
    const prefixCls = 'kingcmaioa-basic-popup-header';

    function handleOk() {
      emit('ok');
    }
    function handleContinue(e: Event) {
      emit('continue', e);
    }
    function handleClose() {
      emit('close');
    }
    function handleFullScreen(e: Event) {
      e?.stopPropagation();
      e?.preventDefault();
      emit('fullscreen');
    }

    return { handleClose, handleContinue, handleOk, handleFullScreen, prefixCls, t: $t };
  },
});
</script>
<template>
  <div :class="prefixCls">
    <div :class="`${prefixCls}-left`">
      <span v-if="showBackIcon" @click="handleClose">
        <ArrowLeftOutlined :class="`${prefixCls}__back`" />
      </span>
      <slot v-if="$slots.title" name="title"></slot>
      <BasicTitle v-if="!$slots.title" :help-message="helpMessage">
        {{ title }}
      </BasicTitle>
    </div>
    <div :class="`${prefixCls}__toolbar`">
      <slot name="insertToolbar"></slot>
      <template v-if="canFullscreen">
        <Tooltip v-if="fullScreen" :title="t('component.kingcmaioa.common.exitFullScreen')" placement="bottomRight">
          <a-button type="text" @click="handleFullScreen" class="full-screen-btn">
            <FullscreenExitOutlined role="full" />
          </a-button>
        </Tooltip>
        <Tooltip v-else :title="t('component.kingcmaioa.common.fullScreen')" placement="bottom">
          <a-button type="text" @click="handleFullScreen" class="full-screen-btn">
            <FullscreenOutlined role="close" />
          </a-button>
        </Tooltip>
      </template>
      <a-button
        :disabled="confirmLoading"
        :loading="continueLoading"
        :type="continueType"
        class="ml-[10px]"
        @click="handleContinue"
        v-bind="continueButtonProps"
        v-if="showContinueBtn">
        {{ continueText }}
      </a-button>
      <a-button
        :type="okType"
        @click="handleOk"
        v-bind="okButtonProps"
        v-if="showOkBtn"
        :disabled="okButtonProps?.disabled || continueLoading"
        :loading="confirmLoading"
        class="ml-[10px]">
        {{ okText }}
      </a-button>
      <slot name="centerToolbar"></slot>
      <a-button v-bind="cancelButtonProps" v-if="showCancelBtn" class="ml-[10px]" @click="handleClose">
        {{ cancelText }}
      </a-button>
      <slot name="appendToolbar"></slot>
    </div>
  </div>
</template>

<style lang="scss">
.kingcmaioa-basic-popup-header {
  box-sizing: border-box;
  display: flex;
  flex-shrink: 0;
  align-items: center;
  justify-content: space-between;
  height: 60px;
  padding: 0 10px;
  border-bottom: 1px solid var(--border-color-base);

  &-left {
    display: flex;
    align-items: center;
  }

  &__back {
    padding-right: 16px;
    cursor: pointer;

    &:hover {
      color: var(--primary-color);
    }
  }

  &__toolbar {
    display: flex;
    align-items: center;
  }

  .full-screen-btn {
    width: 32px;
    padding: 0;
    line-height: 32px;

    .anticon-fullscreen,
    .anticon-fullscreen-exit {
      font-size: 18px;
    }
  }
}
</style>

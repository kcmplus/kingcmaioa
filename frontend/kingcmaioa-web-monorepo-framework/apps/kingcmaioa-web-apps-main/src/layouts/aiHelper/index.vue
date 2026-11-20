<script lang="ts" setup>
import { reactive, ref, toRefs } from 'vue';

import AiChatModal from './aiChatModal/index.vue';

interface State {
  isHide: boolean;
}

const state = reactive<State>({
  isHide: false,
});
const { isHide } = toRefs(state);
const aiChatModalRef = ref();

function handleClick() {
  if (state.isHide) return (state.isHide = false);
  openChatModal();
}
function openChatModal() {
  aiChatModalRef.value?.openModal();
}
</script>

<template>
  <div class="ai-helper" :class="{ 'ai-helper-hide': isHide }" @click="handleClick">
    <div class="helper-icon">
      <div class="helper-icon-eye eye-left"></div>
      <div class="helper-icon-eye eye-right"></div>
      <div class="hide-icon" v-if="!isHide" @click.stop="isHide = true">
        <i class="icon-ym icon-ym-btn-delete-fill"></i>
      </div>
    </div>
    <div class="helper-text">AI助手</div>
    <Teleport to="body">
      <AiChatModal ref="aiChatModalRef" />
    </Teleport>
  </div>
</template>
<style lang="scss">
.ai-helper {
  position: fixed;
  right: 10px;
  bottom: 60px;
  z-index: 9998;
  width: 48px;
  cursor: pointer;
  transition: all 0.3s ease-in-out;

  &.ai-helper-hide {
    right: -40px;
    transform: rotate(-90deg);
  }

  &:hover {
    .helper-icon {
      .hide-icon {
        display: block;
      }
    }
  }

  .helper-icon {
    position: relative;
    width: 42px;
    height: 42px;
    margin: 0 auto;
    background: url('@/assets/images/ai/helper-icon.png') no-repeat center;
    background-size: cover;
    filter: drop-shadow(0 5px 10px rgb(20 44 72 / 10%));

    .helper-icon-eye {
      position: absolute;
      top: 14px;
      width: 4px;
      height: 5px;
      overflow: hidden;
      background: #222;
      border-radius: 5px;
      animation: eye 4s ease-in-out infinite;
    }

    .eye-left {
      left: 13px;
    }

    .eye-right {
      right: 13px;
    }

    .hide-icon {
      position: absolute;
      top: -12px;
      right: -8px;
      display: none;
      font-size: 12px;
      color: var(--text-color-secondary);
      cursor: pointer;

      .icon-ym {
        font-size: 12px;
      }
    }
  }

  .helper-text {
    width: 48px;
    margin-top: 4px;
    font-size: 12px;
    font-weight: 500;
    line-height: 21px;
    color: #fff;
    text-align: center;
    background: linear-gradient(43deg, #8d57f2 0%, #3847f8 37%, #3866fe 69%, #46b0fd 100%);
    border-radius: 4px;
    box-shadow: 0 5px 10px rgb(20 44 72 / 10%);
  }
}

@keyframes eye {
  0% {
    transform: scaleY(1);
  }

  90% {
    transform: scaleY(1);
  }

  95% {
    transform: scaleY(0);
  }

  100% {
    transform: scaleY(1);
  }
}
</style>

<template>
  <div :class="prefixCls">
    <div class="flex items-center absolute right-4 top-4">
      <!-- <AppDarkModeToggle class="enter-x mr-2" v-if="!sessionTimeout" /> -->
    </div>

    <div class="login-content">
      <div class="login-left hidden xl:block">
        <img class="login-logo" src="../../assets/images/kingcmaioa-title.png" alt="" />
        <img class="login-banner -enter-x" src="../../assets/images/login-banner.png" alt="" />
      </div>
      <div :class="`${prefixCls}-form`" class="enter-x xl:h-full">
        <img class="login-logo -enter-x xl:hidden" src="../../assets/images/kingcmaioa-title.png" alt="" />
        <p class="tips">欢迎使用！</p>
        <LoginForm />
      </div>
    </div>
  </div>
</template>
<script lang="ts" setup>
  import LoginForm from './LoginForm.vue';
  import { useDesign } from '@/hooks/web/useDesign';

  defineProps({
    sessionTimeout: {
      type: Boolean,
    },
  });

  const { prefixCls } = useDesign('login');
</script>
<style lang="less">
  @prefix-cls: ~'@{namespace}-login';
  @logo-prefix-cls: ~'@{namespace}-app-logo';
  @countdown-prefix-cls: ~'@{namespace}-countdown-input';
  @dark-bg: #293146;

  html[data-theme='dark'] {
    .@{prefix-cls} {
      background-color: @dark-bg;
      background-image: url(../../assets/images/login-bg.png);

      .ant-btn:not(.ant-btn-link):not(.ant-btn-primary) {
        border: 1px solid #4a5569;
      }

      &-form {
        background: transparent !important;
      }
    }

    input.fix-auto-fill,
    .fix-auto-fill input {
      box-shadow: inherit !important;
    }
  }

  .@{prefix-cls} {
    width: 100%;
    height: 100%;
    overflow: hidden;
    position: relative;
    display: flex;
    justify-content: center;
    align-items: center;
    background-image: url(../../assets/images/login-bg.png);
    background-repeat: no-repeat;
    background-attachment: scroll;
    background-size: cover;
    background-origin: border-box;
    .@{prefix-cls}-form {
      width: 470px;
      padding: 60px;
      background-color: #fff;
    }

    .@{logo-prefix-cls} {
      position: absolute;
      top: 12px;
      height: 30px;

      &__title {
        font-size: 16px;
        color: #fff;
      }

      img {
        width: 32px;
      }
    }

    .login-content {
      width: auto;
      height: 486px;
      border-radius: 10px;
      box-shadow: 0px 40px 40px rgba(141, 150, 160, 0.1);
      display: flex;
      justify-content: center;
      align-items: center;
      position: relative;
      background: @component-background;
      overflow: hidden;
      .login-left {
        width: 410px;
        height: 100%;
        position: relative;
        padding: 58px 28px 26px;

        .login-logo {
          margin: 0 auto;
          z-index: 5;
        }

        .login-banner {
          width: 100%;
          padding-top: 41px;
        }
      }
      .login-logo {
        margin-bottom: 20px;
      }
      .tips {
        font-size: 24px;
        font-weight: 500;
        color: #262626;
        margin-bottom: 48px;
      }
      .title {
        line-height: 22px;
        color: #606266;
        font-size: 16px;
        margin-bottom: 8px;
      }

      .login-btn {
        width: 350px;
        margin: 0 auto;
        padding-top: 24px;
      }
    }
  }
</style>

<template>
  <Header :class="getHeaderClass">
    <!-- left start -->
    <div :class="`${prefixCls}-left`">
      <!-- logo -->
      <img src="../../assets/images/kingcmaioa.png" alt="" />
      <span>· 租户管理中心</span>
    </div>
    <!-- left end -->

    <!-- right start -->
    <div :class="`${prefixCls}-action`">
      <UserDropDown :theme="getHeaderTheme" />

      <!-- <SettingDrawer v-if="getShowSetting" :class="`${prefixCls}-action__item`" /> -->
    </div>
    <!-- right end -->
  </Header>
</template>
<script lang="ts">
  import { defineComponent, unref, computed, reactive, toRefs } from 'vue';
  import { propTypes } from '@/utils/propTypes';
  import { Layout } from 'ant-design-vue';
  import { useHeaderSetting } from '@/hooks/setting/useHeaderSetting';
  import { useMenuSetting } from '@/hooks/setting/useMenuSetting';
  import { useRootSetting } from '@/hooks/setting/useRootSetting';
  import { UserDropDown } from './components';
  import SettingDrawer from '@/layouts/setting/index.vue';
  import { useAppInject } from '@/hooks/web/useAppInject';
  import { useDesign } from '@/hooks/web/useDesign';
  import { useLocale } from '@/locales/useLocale';
  import { useI18n } from '@/hooks/web/useI18n';
  import { SettingButtonPositionEnum } from '@/enums/appEnum';

  interface State {
    isTwinkle: boolean;
    messageCount: number;
  }

  export default defineComponent({
    name: 'LayoutHeader',
    components: {
      Header: Layout.Header,
      UserDropDown,
      SettingDrawer,
    },
    props: {
      fixed: propTypes.bool,
    },
    setup(props) {
      const { t } = useI18n();
      const { prefixCls } = useDesign('layout-header');
      const { getShowTopMenu, getShowHeaderTrigger, getSplit, getIsMixSidebar } = useMenuSetting();
      const { getUseErrorHandle, getShowSettingButton, getSettingButtonPosition } = useRootSetting();
      const { getHeaderTheme, getShowFullScreen, getShowNotice, getShowContent, getShowBread, getShowHeader, getShowHeaderLogo } = useHeaderSetting();
      const { getShowLocalePicker } = useLocale();
      const { getIsMobile } = useAppInject();
      const state = reactive<State>({
        isTwinkle: false,
        messageCount: 0,
      });

      const getHeaderClass = computed(() => {
        const theme = unref(getHeaderTheme);
        return [
          prefixCls,
          {
            [`${prefixCls}--fixed`]: props.fixed,
            [`${prefixCls}--mobile`]: unref(getIsMobile),
            [`${prefixCls}--${theme}`]: theme,
          },
        ];
      });
      const getShowSetting = computed(() => {
        if (!unref(getShowSettingButton)) {
          return false;
        }
        const settingButtonPosition = unref(getSettingButtonPosition);

        if (settingButtonPosition === SettingButtonPositionEnum.AUTO) {
          return unref(getShowHeader);
        }
        return settingButtonPosition === SettingButtonPositionEnum.HEADER;
      });

      return {
        t,
        ...toRefs(state),
        prefixCls,
        getHeaderClass,
        getShowHeaderLogo,
        getHeaderTheme,
        getShowHeaderTrigger,
        getIsMobile,
        getShowBread,
        getShowContent,
        getSplit,
        getShowTopMenu,
        getShowLocalePicker,
        getShowFullScreen,
        getShowNotice,
        getUseErrorHandle,
        getIsMixSidebar,
        getShowSettingButton,
        getShowSetting,
      };
    },
  });
</script>
<style lang="less">
  @import './index.less';
</style>

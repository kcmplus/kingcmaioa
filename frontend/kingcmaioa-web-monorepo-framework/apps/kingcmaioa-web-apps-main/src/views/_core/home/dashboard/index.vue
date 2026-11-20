<script lang="ts" setup>
import type { TourProps } from 'ant-design-vue';

import { computed, onErrorCaptured, onMounted, reactive, toRefs } from 'vue';

import { ScrollContainer } from '@kingcmaioa/ui';
import { usePopup } from '@kingcmaioa/ui/popup';

import { useUserStore } from '@vben/stores';

import { Tour as ATour, Avatar } from 'ant-design-vue';

import { getHomeData, getMySystem } from '#/api/system/homeData';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';
import FlowParser from '#/views/workFlow/components/FlowParser.vue';

import BarPane from './BarPane.vue';
import BizTodoPane from './BizTodoPane.vue';
import CollectPane from './CollectPane.vue';
import CommonPane from './CommonPane.vue';
import FlowPane from './FlowPane.vue';
import HelpPane from './HelpPane.vue';
import MsgPane from './MsgPane.vue';
import MyAppPane from './MyAppPane.vue';
import NoticePane from './NoticePane.vue';
import RolePiePane from './RolePiePane.vue';
import ServerInfoPane from './ServerInfoPane.vue';
import TeamworkPane from './TeamworkPane.vue';

interface State {
  homeData: any;
  loading: boolean;
  currentStep: number;
  openTour: boolean;
}

const userStore = useUserStore();
const state = reactive<State>({
  homeData: {},
  loading: false,
  currentStep: 0,
  openTour: false,
});
const { loading, homeData, currentStep, openTour } = toRefs(state);
const [registerFlowParser, { openPopup: openFlowParser }] = usePopup();
const steps: TourProps['steps'] = [
  {
    title: '菜单栏功能说明',
    description:
      '1、控制台：即系统的首页，是各项功能的快捷入口，可以快速地处理各项事务。\n' +
      '2、应用中心：一套业务系统就是一个应用，创建应用后可进入应用后台进行在线开发设计。应用后台支持：表单、流程、报表、门户、打印、大屏的在线开发。\n' +
      '3、AI中心：用于配置和管理AI功能与服务，包括：模型管理、模型配置、智能体、智能服务、知识库、MCP服务、工具管理、Skills服务。\n' +
      '4、数据中心：用于提供数据基础设置，包括基准数据类型、控件映射、数据库管理、基准字段管理，以及数据链接、数据建模、数据集、数据服务功能。\n' +
      '5、集成中心：用于集成第三方服务，包括：短信服务、邮件服务、钉钉、飞书、企业微信、微信公众号、群机器人以及OpenApi配置。\n' +
      '6、系统管理：是系统的基础配置和管理工具，包括组织、用户、角色、权限的建立。',
    target: (): any => document.querySelector('#layout-header-menu') || undefined,
  },
  {
    title: '工具栏功能说明',
    description: '工具栏提供全局搜索、收藏、消息、AI、翻译、个人中心等功能入口。',
    target: (): any => document.querySelector('#layout-header-right') || undefined,
  },
];

const getUserInfo: any = computed(() => userStore.getUserInfo || {});
const getSteps: any = computed(() => {
  const newSteps = [...steps];
  if (state.homeData.workFlowEnable) {
    newSteps.push({
      title: '审批中心功能说明',
      description:
        '审批中心是发起流程和处理流程的入口，可以处理与自己有关的流程数据。提供：“我发起的”、“我的待签”、“我的待办”、“我的在办”、“我的已办”、“抄送我的”页面。',
      target: (): any => document.querySelector('#dashboard-header-flow'),
    });
  }
  if (state.homeData.teamworkEnable) {
    newSteps.push({
      title: '协作功能说明',
      description: '协作是系统的全局模块，包含：“日程安排”的创建、设为空模板的打印文件、文件中心的共享。',
      target: (): any => document.querySelector('#dashboard-header-teamwork'),
    });
  }
  if (state.homeData.systemEnable) {
    newSteps.push({
      title: '我的应用功能说明',
      description: '我的应用展示的是你有权限访问的业务系统，点击应用直接进入业务系统前台，访问使用系统',
      target: (): any => document.querySelector('#dashboard-header-my-app'),
    });
  }
  return newSteps;
});
function launch(flowId) {
  const data = {
    id: '',
    flowId,
    opType: '-1',
    isFlow: 1,
  };
  openFlowParser(true, data);
}
function initData() {
  state.loading = true;
  getHomeData()
    .then((res) => {
      for (let i = 0; i < res.data.length; i++) {
        const e = res.data[i];
        state.homeData[`${e.code}Enable`] = e.enable;
        if (['commonUse', 'favorites', 'latelyUse'].includes(e.code)) {
          state.homeData[`${e.code}MenuList`] = e.appList || [];
          state.homeData[`${e.code}FlowList`] = e.flowList || [];
          state.homeData[`${e.code}FlowEnabled`] = e.flowEnabled || false;
        } else if (e.code === 'help') {
          state.homeData[`${e.code}Data`] = e.data?.help || [];
          state.homeData[`${e.code}OtherData`] = e.data?.other || [];
        } else {
          state.homeData[`${e.code}Data`] = e.data;
        }
      }
      state.loading = false;
      state.openTour = !!(userStore.userInfo && !userStore.userInfo?.prevLoginTime);
    })
    .catch(() => {
      state.loading = false;
    });
}
function getMySystemList() {
  getMySystem().then((res) => {
    state.homeData.systemData = res.data || [];
  });
}
function handleCloseTour() {
  state.openTour = false;
  if (!userStore.userInfo?.prevLoginTime) userStore.setUserInfo({ prevLoginTime: 1 });
}

onMounted(() => {
  initData();
});

// 兜底：任一子面板（如业务待办）渲染异常时，避免整页白屏
onErrorCaptured((err) => {
  console.error('[dashboard] pane error captured:', err);
  return false;
});
</script>
<template>
  <div class="dashboard-container" v-loading="loading">
    <ScrollContainer>
      <div class="overflow-hidden p-[-10px]">
        <a-row :gutter="10">
          <a-col :span="24" class="-enter-x" v-if="homeData.welcomeEnable">
            <div class="welcome-pane dashboard-pane">
              <div class="hidden 2xl:block">
                <div class="welcome-pane-text">
                  <div class="welcome-pane-avatar">
                    <Avatar :size="80" :src="getAuthMediaUrl(getUserInfo?.headIcon)" />
                  </div>
                  <div>
                    <div class="welcome-pane-title">Hi，开启高效工作</div>
                    <div class="welcome-pane-desc">让工作有流程、任务有跟进、协同更顺畅</div>
                  </div>
                </div>
              </div>
              <div class="welcome-pane-guide">
                <div class="guide-cap">
                  <img src="@/assets/images/home/cap-left.png" class="guide-cap-img" />
                  <p>OA工作方式</p>
                  <img src="@/assets/images/home/cap-right.png" class="guide-cap-img" />
                </div>
                <div class="guide-list">
                  <div class="guide-item">
                    <img src="@/assets/images/home/welcome-img1.png" class="guide-item-img" />
                    <div class="guide-item-text">
                      <div class="guide-title">流程化办公</div>
                      <div class="guide-desc">审批、申请、事项 统一线上流转</div>
                    </div>
                  </div>
                  <img src="@/assets/images/home/welcome-icon.png" class="guide-icon" />
                  <div class="guide-item guide-item2">
                    <img src="@/assets/images/home/welcome-img2.png" class="guide-item-img" />
                    <div class="guide-item-text">
                      <div class="guide-title">任务制推进</div>
                      <div class="guide-desc">任务明确到人，进度清晰可追踪</div>
                    </div>
                  </div>
                  <img src="@/assets/images/home/welcome-icon.png" class="guide-icon" />
                  <div class="guide-item">
                    <img src="@/assets/images/home/welcome-img3.png" class="guide-item-img" />
                    <div class="guide-item-text">
                      <div class="guide-title">周报同步</div>
                      <div class="guide-desc">每周总结进展，及时同步问题与计划</div>
                    </div>
                  </div>
                  <img src="@/assets/images/home/welcome-icon.png" class="guide-icon" />
                  <div class="guide-item">
                    <img src="@/assets/images/home/welcome-img4.png" class="guide-item-img" />
                    <div class="guide-item-text">
                      <div class="guide-title">团队协同</div>
                      <div class="guide-desc">信息共享、工作协作、结果共担</div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </a-col>
          <a-col :span="16">
            <a-row :gutter="10">
              <a-col class="-enter-x" :span="homeData.teamworkEnable ? 17 : 24" v-if="homeData.workFlowEnable">
                <FlowPane :list="homeData.workFlowData || []" />
              </a-col>
              <a-col class="-enter-x" :span="homeData.workFlowEnable ? 7 : 24" v-if="homeData.teamworkEnable">
                <TeamworkPane :list="homeData.teamworkData || []" />
              </a-col>
            </a-row>
            <BizTodoPane class="-enter-x" v-if="homeData.bizTodoEnable" />
            <MyAppPane :list="homeData.systemData || []" class="-enter-x" @reload="getMySystemList" v-if="homeData.systemEnable" />
            <CollectPane
              class="-enter-x"
              :flow-list="homeData.favoritesFlowList || []"
              :menu-list="homeData.favoritesMenuList || []"
              :flow-enabled="homeData.favoritesFlowEnabled"
              @launch="launch"
              v-if="homeData.favoritesEnable" />
            <a-row :gutter="10">
              <a-col :span="12" class="-enter-x" v-if="homeData.pieChartEnable">
                <div class="dashboard-pane !p-[30px]">
                  <RolePiePane :data="homeData.pieChartData" />
                </div>
              </a-col>
              <a-col :span="12" class="-enter-x" v-if="homeData.columnChartEnable">
                <div class="dashboard-pane !p-[30px]">
                  <BarPane :data="homeData.columnChartData" />
                </div>
              </a-col>
            </a-row>
            <ServerInfoPane class="-enter-x" v-if="homeData.serverEnable" />
          </a-col>
          <a-col :span="8">
            <CommonPane
              class="-enter-x"
              :lately-use-flow-list="homeData.latelyUseFlowList || []"
              :lately-use-menu-list="homeData.latelyUseMenuList || []"
              :common-use-flow-list="homeData.commonUseFlowList || []"
              :common-use-menu-list="homeData.commonUseMenuList || []"
              :flow-enabled="homeData.latelyUseFlowEnabled"
              @launch="launch"
              v-if="homeData.latelyUseEnable && homeData.commonUseEnable" />
            <NoticePane class="-enter-x" :list="homeData.noticeData || []" v-if="homeData.noticeEnable" />
            <MsgPane class="-enter-x" :list="homeData.messageData || []" v-if="homeData.messageEnable" />
            <HelpPane class="-enter-x" :list="homeData.helpData" :other-list="homeData.helpOtherData" v-if="homeData.helpEnable" />
          </a-col>
        </a-row>
      </div>
    </ScrollContainer>
    <FlowParser @register="registerFlowParser" />
    <ATour v-model:current="currentStep" :open="openTour" :steps="getSteps" @close="handleCloseTour" />
  </div>
</template>

<style lang="scss">
.dashboard-container {
  position: relative;
  height: 100%;
  overflow: hidden;
  border-radius: 10px;

  .dashboard-pane {
    padding: 10px 24px 16px;
    margin-bottom: 10px;
    overflow: hidden;
    background-color: var(--component-background);
    border-radius: 10px;
  }

  .welcome-pane {
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 200px;
    padding: 0 30px;
    background: transparent;
    background-size: cover;

    &-text {
      display: flex;
      align-items: center;
      font-size: 16px;
      line-height: 22px;
    }

    &-avatar {
      flex-shrink: 0;
      width: 84px;
      margin-right: 30px;
      overflow: hidden;
      border: 2px solid #fff;
      border-radius: 50%;

      .ant-avatar {
        border: unset;
      }
    }

    &-title {
      margin-bottom: 7px;
      font-size: 36px;
      font-weight: 500;
      line-height: 42px;
    }

    &-desc {
      color: var(--text-color-secondary);
    }

    &-guide {
      .guide-cap {
        display: flex;
        align-items: flex-end;
        justify-content: center;
        margin-bottom: 10px;
        font-size: 20px;
        line-height: 28px;

        p {
          margin: 0 15px;
          font-weight: 500;
        }

        .guide-cap-img {
          width: 390px;
          height: 16px;
        }
      }

      .guide-list {
        display: flex;
        flex-shrink: 0;
        align-items: center;
        width: 1060px;

        .guide-icon {
          flex-shrink: 0;
          width: 92px;
          height: 14px;
          margin: 0 10px;
        }

        .guide-item {
          display: flex;
          flex-shrink: 0;

          &.guide-item2 {
            .guide-item-text {
              width: 140px;
            }
          }

          .guide-item-img {
            flex-shrink: 0;
            width: 62px;
            height: 70px;
          }

          .guide-item-text {
            width: 112px;
            height: 95px;
            padding-top: 7px;

            .guide-title {
              margin-bottom: 4px;
              font-size: 16px;
              font-weight: 500;
              line-height: 22px;
            }

            .guide-desc {
              font-size: 14px;
              line-height: 20px;
              color: var(--text-color-label);
            }

            .link-text {
              display: inline-block;
              margin-top: 4px;

              .icon-ym-right {
                margin-left: 3px;
                font-size: 14px;
                line-height: 20px;
              }
            }
          }
        }
      }
    }
  }

  .dashboard-header {
    display: flex;
    align-items: center;
    height: 50px;
    margin-bottom: 16px;
    border-bottom: 1px solid var(--border-color-base1);

    .dashboard-header-title {
      flex-shrink: 0;
      font-size: 18px;
      font-weight: 500;
    }

    .dashboard-header-subTitle {
      margin-top: 4px;
      margin-left: 20px;
      color: var(--text-color-label);

      span {
        padding: 0 8px;
      }
    }

    .dashboard-header-tabs {
      .header-tabs-item {
        position: relative;
        display: inline-block;
        height: 50px;
        margin-left: 30px;
        font-size: 14px;
        font-weight: 400;
        line-height: 60px;
        cursor: pointer;
        user-select: none;

        &.header-tabs-item-active {
          font-size: 16px;
          font-weight: 500;
          color: var(--primary-color);

          &::after {
            position: absolute;
            bottom: 0;
            left: 0;
            display: block;
            width: 100%;
            height: 3px;
            overflow: hidden;
            content: '';
            background-color: var(--primary-color);
            border-radius: 8px 8px 0 0;
          }
        }
      }
    }

    .dashboard-header-more {
      margin-left: auto;
      font-size: 14px;
      color: var(--text-color-label);
      cursor: pointer;
      user-select: none;

      i {
        margin-left: 2px;
        font-size: 14px;
      }

      &:hover {
        color: var(--primary-color);
      }
    }
  }

  .flow-pane {
    .flow-pane-main {
      display: flex;
      align-items: center;
      justify-content: center;
      height: 96px;

      .add-flow {
        position: relative;
        display: flex;
        flex-shrink: 0;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        height: 96px;
        padding: 0 6px;
        cursor: pointer;

        &:hover {
          color: var(--primary-color);

          .icon-ym {
            background: rgb(40 193 128 / 10%);
          }
        }

        .icon-ym {
          display: flex;
          flex-shrink: 0;
          align-items: center;
          justify-content: center;
          width: 56px;
          height: 56px;
          margin-bottom: 8px;
          overflow: hidden;
          font-size: 28px;
          color: #3dad3d;
          background: rgb(40 193 128 / 4%);
          border-radius: 50%;
        }
      }
    }

    .flow-list {
      display: flex;
      flex: 1;
      align-items: center;
      justify-content: space-between;
      height: 96px;

      & + .add-flow {
        padding-left: 30px;
        margin-left: 24px;

        &::before {
          position: absolute;
          top: 22px;
          left: 0;
          display: block;
          width: 1px;
          height: 50px;
          content: '';
          background: var(--border-color-base);
        }
      }

      .flow-item {
        position: relative;
        cursor: pointer;

        &:hover {
          .flow-item-title {
            color: var(--primary-color);
          }

          .flow-item-icon {
            background: rgb(0 136 249 / 10%);
          }

          &.flow-item-flowToSign {
            .flow-item-icon {
              background: rgb(40 193 128 / 10%);
            }
          }

          &.flow-item-flowTodo {
            .flow-item-icon {
              background: rgb(250 233 213 / 40%);
            }
          }

          &.flow-item-flowDoing {
            .flow-item-icon {
              background: rgb(127 88 232 / 10%);
            }
          }

          &.flow-item-flowDone {
            .flow-item-icon {
              background: rgb(230 246 255 / 59%);
            }
          }

          &.flow-item-flowCirculate {
            .flow-item-icon {
              background: rgb(255 244 237 / 79%);
            }
          }
        }

        &.flow-item-flowToSign {
          .flow-item-icon {
            color: #28c180;
            background: rgb(40 193 128 / 4%);
          }
        }

        &.flow-item-flowTodo {
          .flow-item-icon {
            color: #f29222;
            background: rgb(250 233 213 / 16%);
          }
        }

        &.flow-item-flowDoing {
          .flow-item-icon {
            color: #7f58e8;
            background: rgb(127 88 232 / 4%);
          }
        }

        &.flow-item-flowDone {
          .flow-item-icon {
            color: #19aff2;
            background: rgb(230 246 255 / 39%);
          }
        }

        &.flow-item-flowCirculate {
          .flow-item-icon {
            color: #ea7453;
            background: rgb(255 244 237 / 39%);
          }
        }

        &-icon {
          display: flex;
          flex-shrink: 0;
          align-items: center;
          justify-content: center;
          width: 56px;
          height: 56px;
          margin-bottom: 8px;
          overflow: hidden;
          color: #0088f9;
          background: rgb(0 136 249 / 4%);
          border-radius: 50%;

          i {
            font-size: 28px;
          }
        }

        &-num {
          position: absolute;
          top: 0;
          right: -10px;
        }

        &-title {
          line-height: 20px;
        }
      }
    }
  }

  .teamwork-pane {
    .teamwork-list {
      display: flex;
      align-items: center;
      justify-content: space-around;
      height: 94px;

      .teamwork-item {
        cursor: pointer;

        &:hover {
          color: var(--primary-color);

          .teamwork-item-icon {
            background: rgb(0 136 249 / 10%);
          }

          &.teamwork-item-print {
            .teamwork-item-icon {
              background: rgb(250 233 213 / 40%);
            }
          }

          &.teamwork-item-document {
            .teamwork-item-icon {
              background: rgb(127 88 232 / 10%);
            }
          }
        }

        &.teamwork-item-print {
          .teamwork-item-icon {
            color: #f29222;
            background: rgb(250 233 213 / 16%);
          }
        }

        &.teamwork-item-document {
          .teamwork-item-icon {
            color: #7f58e8;
            background: rgb(127 88 232 / 4%);
          }
        }

        &-icon {
          display: flex;
          align-items: center;
          justify-content: center;
          width: 56px;
          height: 56px;
          margin-bottom: 8px;
          overflow: hidden;
          color: #0088f9;
          background: rgb(0 136 249 / 4%);
          border-radius: 50%;

          i {
            font-size: 28px;
          }
        }

        &-title {
          line-height: 20px;
          text-align: center;
        }
      }
    }
  }

  .common-pane {
    .common-list {
      min-height: 136px;
      padding: 0 10px;
      margin-top: -15px;

      .ant-empty-normal {
        margin-block: 14px;
      }

      .common-item {
        display: flex;
        align-items: center;
        height: 60px;
        padding: 0 15px;
        margin-top: 16px;
        cursor: pointer;
        border-radius: 8px;

        &:hover {
          background-color: var(--app-content-background);
        }

        .common-item-icon {
          display: flex;
          flex-shrink: 0;
          align-items: center;
          justify-content: center;
          width: 32px;
          height: 32px;
          margin-right: 6px;
          font-size: 18px;
          line-height: 32px;
          color: #fff;
          border-radius: 50%;
        }

        .common-item-text {
          flex: 1;
          min-width: 0;

          .common-item-title {
            overflow: hidden;
            text-overflow: ellipsis;
            line-height: 20px;
            white-space: nowrap;
          }

          .common-item-desc {
            margin-top: 4px;
            overflow: hidden;
            text-overflow: ellipsis;
            font-size: 12px;
            line-height: 17px;
            color: var(--text-color-label);
            white-space: nowrap;
          }
        }
      }
    }
  }

  .lately-pane {
    .dashboard-header {
      justify-content: space-between;

      .header-tabs-item {
        &:first-child {
          margin-left: 0;
        }
      }
    }
  }

  .my-app-pane {
    .app-list {
      display: flex;
      flex-wrap: wrap;
      place-content: flex-start flex-start;

      .app-item {
        position: relative;
        width: 140px;
        height: 140px;
        padding: 30px;
        margin: 0 4px 4px;
        overflow: hidden;
        cursor: pointer;
        border-radius: 8px;

        &:hover {
          background-color: var(--app-content-background);

          .item-pin {
            display: block;
          }
        }

        .item-icon {
          width: 56px;
          height: 56px;
          margin: 0 auto 8px;
          overflow: hidden;
          object-fit: cover;
          border-radius: 8px;
        }

        .app-item-title {
          overflow: hidden;
          text-overflow: ellipsis;
          font-size: 14px;
          line-height: 20px;
          color: var(--text-color-label);
          text-align: center;
          white-space: nowrap;
        }

        .item-pin {
          position: absolute;
          top: 14px;
          right: 14px;
          display: none;
          width: 20px;
          height: 20px;
          line-height: 20px;
          text-align: center;

          .icon-ym {
            font-size: 14px;
          }

          &:hover {
            background: var(--component-background);
          }
        }
      }
    }
  }

  .server-info-pane {
    margin-bottom: 0;

    .server-info-item {
      text-align: center;

      .ant-progress {
        padding: 10px 0;
      }
    }
  }

  .msg-pane {
    .msg-list {
      height: 210px;
      overflow: hidden;

      .msg-item {
        display: flex;
        align-items: center;
        margin-bottom: 24px;
        line-height: 20px;

        .item-type {
          flex-shrink: 0;
          padding: 0 4px;
          font-size: 12px;
          line-height: 20px;
          background: rgb(237 238 240 / 39%);
          border-radius: 2px;

          &.item-type-app {
            color: #46d9b7;
            background: rgb(237 238 240 / 39%);
          }

          &.other-icon {
            color: #5792f2;
            background: rgb(237 238 240 / 39%);
          }

          &.item-type-sys {
            color: #f76363;
            background: rgb(231 240 254 / 39%);
          }

          &.item-type-announce {
            color: #e09f0c;
            background: rgb(254 247 231 / 39%);
          }

          &.item-type-flow {
            color: #33cc51;
            background: rgb(235 255 241 / 39%);
          }

          &.item-type-schedule {
            color: #77f;
            background: rgb(231 240 254 / 39%);
          }

          &.item-type-form {
            color: #ea7453;
            background: rgb(255 244 237 / 39%);
          }
        }

        .item-title {
          flex: 1;
          min-width: 0;
          margin: 0 12px;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
          cursor: pointer;

          &:hover {
            color: var(--primary-color);
          }
        }

        .item-user {
          flex-shrink: 0;
          margin-right: 12px;
          color: var(--text-color-secondary);
        }

        .item-time {
          flex-shrink: 0;
          color: var(--text-color-secondary);
        }
      }
    }
  }

  .help-pane {
    .dashboard-header {
      height: 38px;
      border-bottom: unset;
    }

    .help-list {
      margin-top: -6px;

      &.other-help-list {
        .help-item {
          color: var(--primary-color);
        }
      }

      .help-item {
        margin-bottom: 10px;
        overflow: hidden;
        text-overflow: ellipsis;
        line-height: 20px;
        white-space: nowrap;
        cursor: pointer;

        i {
          margin-right: 4px;
          line-height: 20px;
          vertical-align: -1px;
        }

        &:hover {
          color: var(--primary-color);
        }
      }
    }
  }
}

:root {
  .ant-tour {
    width: 600px !important;

    .ant-tour-inner .ant-tour-description {
      white-space: pre-line;
    }
  }
}

.dark,
.dark[data-theme='custom'],
.dark[data-theme='default'] {
  .dashboard-container {
    .flow-item-icon,
    .teamwork-item-icon,
    .add-flow .icon-ym {
      background-color: #333 !important;
    }
  }
}
</style>

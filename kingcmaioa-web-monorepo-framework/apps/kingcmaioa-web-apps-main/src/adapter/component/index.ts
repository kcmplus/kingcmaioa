/**
 * 通用组件共同的使用的基础组件，原先放在 adapter/form 内部，限制了使用范围，这里提取出来，方便其他地方使用
 * 可用于 vben-form、vben-modal、vben-drawer 等组件使用,
 */

import type { ComponentType as BasicComponentType } from '@kingcmaioa/ui/form';

import type { Component } from 'vue';

import type { BaseFormComponentType } from '@vben/common-ui';

import { defineComponent, h, ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import {
  AButton,
  BasicCaption,
  BasicHelp,
  KingcmaioaAlert,
  KingcmaioaBarcode,
  KingcmaioaCascader,
  KingcmaioaCheckbox,
  KingcmaioaCheckboxSingle,
  KingcmaioaColorPicker,
  KingcmaioaCron,
  KingcmaioaDatePicker,
  KingcmaioaDateRange,
  KingcmaioaDivider,
  KingcmaioaEditor,
  KingcmaioaEmpty,
  KingcmaioaIconPicker,
  KingcmaioaIframe,
  KingcmaioaInput,
  KingcmaioaInputNumber,
  KingcmaioaLink,
  KingcmaioaMarkdown,
  KingcmaioaMarkdownViewer,
  KingcmaioaNumberRange,
  KingcmaioaQrcode,
  KingcmaioaRadio,
  KingcmaioaRate,
  KingcmaioaSelect,
  KingcmaioaSlider,
  KingcmaioaSwitch,
  KingcmaioaText,
  KingcmaioaTextarea,
  KingcmaioaTimePicker,
  KingcmaioaTimeRange,
  KingcmaioaTreeSelect,
} from '@kingcmaioa/ui';
import { componentMap } from '@kingcmaioa/ui/form';

import { globalShareState } from '@vben/common-ui';
import { $t } from '@vben/locales';

import { Checkbox as ACheckbox, Radio as ARadio, InputPassword, Mentions, notification, Space } from 'ant-design-vue';

import { createCollectMenu } from '#/api/system/collectMenu';
import {
  KingcmaioaAreaSelect,
  KingcmaioaAutoComplete,
  KingcmaioaCalculate,
  KingcmaioaCarousel,
  KingcmaioaDateCalculate,
  KingcmaioaGroupSelect,
  KingcmaioaI18nInput,
  KingcmaioaImageSelect,
  KingcmaioaLocation,
  KingcmaioaOcr,
  KingcmaioaOpenData,
  KingcmaioaOrganizeSelect,
  KingcmaioaPopupAttr,
  KingcmaioaPopupSelect,
  KingcmaioaPopupTableSelect,
  KingcmaioaPosSelect,
  KingcmaioaRelationForm,
  KingcmaioaRelationFormAttr,
  KingcmaioaRelationQuery,
  KingcmaioaRoleSelect,
  KingcmaioaSign,
  KingcmaioaSignature,
  KingcmaioaUploadFile,
  KingcmaioaUploadImg,
  KingcmaioaUploadImgSingle,
  KingcmaioaUserSelect,
  KingcmaioaUsersSelect,
} from '#/components/Kingcmaioa';
import InputTable from '#/components/Kingcmaioa/InputTable/src/InputTable.vue';
import { useAuthStore, useGeneratorStore } from '#/store';

import { initSetupVbenForm } from '../form';
import { initSetupVxeTable } from '../vxe-table';

const { createMessage } = useMessage();

const withDefaultPlaceholder = <T extends Component>(component: T, type: 'input' | 'select', componentProps: Recordable<any> = {}) => {
  return defineComponent({
    name: component.name,
    inheritAttrs: false,
    setup: (props: any, { attrs, expose, slots }) => {
      const placeholder = props?.placeholder || attrs?.placeholder || $t(`ui.placeholder.${type}`);
      // 透传组件暴露的方法
      const innerRef = ref();
      // const publicApi: Recordable<any> = {};
      expose(
        new Proxy(
          {},
          {
            get: (_target, key) => innerRef.value?.[key],
            has: (_target, key) => key in (innerRef.value || {}),
          },
        ),
      );
      // const instance = getCurrentInstance();
      // instance?.proxy?.$nextTick(() => {
      //   for (const key in innerRef.value) {
      //     if (typeof innerRef.value[key] === 'function') {
      //       publicApi[key] = innerRef.value[key];
      //     }
      //   }
      // });
      h(component, { ...componentProps, placeholder, ...props, ...attrs, ref: innerRef }, slots);
    },
  });
};

// 这里需要自行根据业务组件库进行适配，需要用到的组件都需要在这里类型说明
export type ComponentType = 'DefaultButton' | 'Mentions' | 'PrimaryButton' | 'Space' | BaseFormComponentType | BasicComponentType;

async function initSetupBasicForm() {
  componentMap.set('AreaSelect', KingcmaioaAreaSelect);
  componentMap.set('AutoComplete', KingcmaioaAutoComplete);
  componentMap.set('Calculate', KingcmaioaCalculate);
  componentMap.set('DateCalculate', KingcmaioaDateCalculate);
  componentMap.set('OrganizeSelect', KingcmaioaOrganizeSelect);
  componentMap.set('PosSelect', KingcmaioaPosSelect);
  componentMap.set('GroupSelect', KingcmaioaGroupSelect);
  componentMap.set('RoleSelect', KingcmaioaRoleSelect);
  componentMap.set('UserSelect', KingcmaioaUserSelect);
  componentMap.set('UsersSelect', KingcmaioaUsersSelect);
  componentMap.set('Carousel', KingcmaioaCarousel);
  componentMap.set('Sign', KingcmaioaSign);
  componentMap.set('Signature', KingcmaioaSignature);
  componentMap.set('UploadFile', KingcmaioaUploadFile);
  componentMap.set('UploadImg', KingcmaioaUploadImg);
  componentMap.set('UploadImgSingle', KingcmaioaUploadImgSingle);
  componentMap.set('ImageSelect', KingcmaioaImageSelect);
  componentMap.set('CreateUser', KingcmaioaOpenData);
  componentMap.set('CreateTime', KingcmaioaOpenData);
  componentMap.set('CurrOrganize', KingcmaioaOpenData);
  componentMap.set('CurrPosition', KingcmaioaOpenData);
  componentMap.set('RelationForm', KingcmaioaRelationForm);
  componentMap.set('RelationFormAttr', KingcmaioaRelationFormAttr);
  componentMap.set('PopupSelect', KingcmaioaPopupSelect);
  componentMap.set('PopupTableSelect', KingcmaioaPopupTableSelect);
  componentMap.set('PopupAttr', KingcmaioaPopupAttr);
  componentMap.set('Location', KingcmaioaLocation);
  componentMap.set('InputTable', InputTable);
  componentMap.set('RelationQuery', KingcmaioaRelationQuery);
  componentMap.set('Ocr', KingcmaioaOcr);
}

async function initComponentAdapter() {
  const components: Partial<Record<ComponentType, Component>> = {
    // 如果你的组件体积比较大，可以使用异步加载
    // Button: () =>
    // import('xxx').then((res) => res.Button),

    Button: AButton,
    BasicHelp,
    AutoComplete: KingcmaioaAutoComplete,
    Checkbox: KingcmaioaCheckbox,
    CheckboxSingle: KingcmaioaCheckboxSingle,
    DatePicker: KingcmaioaDatePicker,
    // 自定义默认按钮
    DefaultButton: (props, { attrs, slots }) => {
      return h(AButton, { ...props, attrs, type: 'default' }, slots);
    },
    Divider: KingcmaioaDivider,
    Input: KingcmaioaInput,
    InputNumber: KingcmaioaInputNumber,
    InputPassword: withDefaultPlaceholder(InputPassword, 'input'),
    Mentions: withDefaultPlaceholder(Mentions, 'input'),
    // 自定义主要按钮
    PrimaryButton: (props, { attrs, slots }) => {
      return h(AButton, { ...props, attrs, type: 'primary' }, slots);
    },
    Radio: KingcmaioaRadio,
    Rate: KingcmaioaRate,
    Select: KingcmaioaSelect,
    Space,
    Switch: KingcmaioaSwitch,
    Textarea: withDefaultPlaceholder(KingcmaioaTextarea, 'input'),
    TimePicker: KingcmaioaTimePicker,
    TreeSelect: withDefaultPlaceholder(KingcmaioaTreeSelect, 'select'),
    UploadFile: KingcmaioaUploadFile,
    UploadImg: KingcmaioaUploadImg,
    UploadImgSingle: KingcmaioaUploadImgSingle,
    Alert: KingcmaioaAlert,
    AreaSelect: KingcmaioaAreaSelect,
    Barcode: KingcmaioaBarcode,
    Calculate: KingcmaioaCalculate,
    Cascader: KingcmaioaCascader,
    ColorPicker: KingcmaioaColorPicker,
    Cron: KingcmaioaCron,
    DateCalculate: KingcmaioaDateCalculate,
    DateRange: KingcmaioaDateRange,
    Editor: KingcmaioaEditor,
    GroupSelect: KingcmaioaGroupSelect,
    GroupTitle: BasicCaption,
    IconPicker: KingcmaioaIconPicker,
    Iframe: KingcmaioaIframe,
    Link: KingcmaioaLink,
    Location: KingcmaioaLocation,
    I18nInput: KingcmaioaI18nInput,
    Markdown: KingcmaioaMarkdown,
    MarkdownViewer: KingcmaioaMarkdownViewer,
    NumberRange: KingcmaioaNumberRange,
    OpenData: KingcmaioaOpenData,
    OrganizeSelect: KingcmaioaOrganizeSelect,
    PopupAttr: KingcmaioaPopupAttr,
    PopupSelect: KingcmaioaPopupSelect,
    PopupTableSelect: KingcmaioaPopupTableSelect,
    PosSelect: KingcmaioaPosSelect,
    Qrcode: KingcmaioaQrcode,
    RelationForm: KingcmaioaRelationForm,
    RelationFormAttr: KingcmaioaRelationFormAttr,
    RoleSelect: KingcmaioaRoleSelect,
    Sign: KingcmaioaSign,
    Signature: KingcmaioaSignature,
    Slider: KingcmaioaSlider,
    Text: KingcmaioaText,
    TimeRange: KingcmaioaTimeRange,
    UserSelect: KingcmaioaUserSelect,
    UsersSelect: KingcmaioaUsersSelect,
    Carousel: KingcmaioaCarousel,
    Empty: KingcmaioaEmpty,
    ACheckbox,
    ARadio,
  };

  const api: any = {
    createCollectMenu,
  };

  const store: any = {
    useAuthStore,
    useGeneratorStore,
  };

  // 将组件注册到全局共享状态中
  globalShareState.setComponents(components);

  // 将api注册到全局共享状态中
  globalShareState.setApi(api);

  // 将store注册到全局共享状态中
  globalShareState.setStores(store);

  // 定义全局共享状态中的消息提示
  globalShareState.defineMessage({
    // 复制成功消息提示
    copyPreferencesSuccess: (title, content) => {
      notification.success({
        description: content,
        message: title,
        placement: 'bottomRight',
      });
    },
    createMessage,
  });

  // 初始化BasicForm
  initSetupBasicForm();
  // 初始化表单组件
  initSetupVbenForm();
  // 初始化VxeTable
  initSetupVxeTable();
}

export { initComponentAdapter };

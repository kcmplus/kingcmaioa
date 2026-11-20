import type { Component } from 'vue';

import type { ComponentType } from './types/index';

/**
 * Component list, register here to setting it in the form
 */
// kingcmaioa 组件
import {
  KingcmaioaAlert,
  KingcmaioaBarcode,
  KingcmaioaButton,
  KingcmaioaCascader,
  KingcmaioaCheckbox,
  KingcmaioaCheckboxSingle,
  KingcmaioaColorPicker,
  KingcmaioaCron,
  KingcmaioaDatePicker,
  KingcmaioaDateRange,
  KingcmaioaDivider,
  KingcmaioaEditor,
  BasicCaption as KingcmaioaGroupTitle,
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

import { Input } from 'ant-design-vue';

const componentMap = new Map<ComponentType, Component>();

componentMap.set('Alert', KingcmaioaAlert);
componentMap.set('Button', KingcmaioaButton);
componentMap.set('Cron', KingcmaioaCron);
componentMap.set('Cascader', KingcmaioaCascader);
componentMap.set('ColorPicker', KingcmaioaColorPicker);
componentMap.set('Checkbox', KingcmaioaCheckbox);
componentMap.set('CheckboxSingle', KingcmaioaCheckboxSingle);
componentMap.set('DatePicker', KingcmaioaDatePicker);
componentMap.set('DateRange', KingcmaioaDateRange);
componentMap.set('TimePicker', KingcmaioaTimePicker);
componentMap.set('TimeRange', KingcmaioaTimeRange);
componentMap.set('Divider', KingcmaioaDivider);
componentMap.set('Editor', KingcmaioaEditor);
componentMap.set('GroupTitle', KingcmaioaGroupTitle);
componentMap.set('Input', KingcmaioaInput);
componentMap.set('InputPassword', Input.Password);
componentMap.set('InputSearch', Input.Search);
componentMap.set('Textarea', KingcmaioaTextarea);
componentMap.set('InputNumber', KingcmaioaInputNumber);
componentMap.set('IconPicker', KingcmaioaIconPicker);
componentMap.set('Link', KingcmaioaLink);
componentMap.set('Qrcode', KingcmaioaQrcode);
componentMap.set('Barcode', KingcmaioaBarcode);
componentMap.set('Radio', KingcmaioaRadio);
componentMap.set('Rate', KingcmaioaRate);
componentMap.set('Select', KingcmaioaSelect);
componentMap.set('Slider', KingcmaioaSlider);
componentMap.set('Switch', KingcmaioaSwitch);
componentMap.set('Text', KingcmaioaText);
componentMap.set('TreeSelect', KingcmaioaTreeSelect);
componentMap.set('BillRule', KingcmaioaInput);
componentMap.set('Markdown', KingcmaioaMarkdown);
componentMap.set('MarkdownViewer', KingcmaioaMarkdownViewer);
componentMap.set('ModifyUser', KingcmaioaInput);
componentMap.set('ModifyTime', KingcmaioaInput);
componentMap.set('NumberRange', KingcmaioaNumberRange);
componentMap.set('Iframe', KingcmaioaIframe);

export function add(compName: ComponentType, component: Component) {
  componentMap.set(compName, component);
}

export function del(compName: ComponentType) {
  componentMap.delete(compName);
}

export { componentMap };

import type { Component } from 'vue';
import type { ComponentType } from './types/index';

/**
 * Component list, register here to setting it in the form
 */
import { StrengthMeter } from '@/components/StrengthMeter';
import { CountdownInput } from '@/components/CountDown';
// kingcmaioa 组件
import {
  //   KingcmaioaAlert,
  //   KingcmaioaAreaSelect,
  //   KingcmaioaAutoComplete,
  //   KingcmaioaButton,
  //   KingcmaioaCron,
  //   KingcmaioaCascader,
  //   KingcmaioaColorPicker,
  //   KingcmaioaCheckbox,
  //   KingcmaioaCheckboxSingle,
  KingcmaioaDatePicker,
  KingcmaioaDateRange,
  KingcmaioaTimePicker,
  KingcmaioaTimeRange,
  //   KingcmaioaMonthPicker,
  //   KingcmaioaWeekPicker,
  //   KingcmaioaDivider,
  //   KingcmaioaEditor,
  KingcmaioaGroupTitle,
  //   KingcmaioaIconPicker,
  KingcmaioaInput,
  KingcmaioaInputPassword,
  //   KingcmaioaInputGroup,
  //   KingcmaioaInputSearch,
  KingcmaioaTextarea,
  KingcmaioaInputNumber,
  //   KingcmaioaLink,
  //   KingcmaioaOpenData,
  //   KingcmaioaOrganizeSelect,
  //   KingcmaioaDepSelect,
  //   KingcmaioaPosSelect,
  //   KingcmaioaGroupSelect,
  //   KingcmaioaRoleSelect,
  //   KingcmaioaUserSelect,
  //   KingcmaioaUsersSelect,
  //   KingcmaioaQrcode,
  //   KingcmaioaBarcode,
  KingcmaioaRadio,
  //   KingcmaioaRate,
  KingcmaioaSelect,
  //   KingcmaioaSlider,
  //   KingcmaioaSign,
  KingcmaioaSwitch,
  //   KingcmaioaText,
  //   KingcmaioaTreeSelect,
  //   KingcmaioaUploadFile,
  //   KingcmaioaUploadImg,
  //   KingcmaioaUploadImgSingle,
  //   KingcmaioaRelationForm,
  //   KingcmaioaRelationFormAttr,
  //   KingcmaioaPopupSelect,
  //   KingcmaioaPopupAttr,
  //   KingcmaioaNumberRange,
  //   KingcmaioaCalculate,
  //   KingcmaioaInputTable,
} from '@/components/Kingcmaioa';

const componentMap = new Map<ComponentType, Component>();

// componentMap.set('StrengthMeter', StrengthMeter);
// componentMap.set('InputCountDown', CountdownInput);

// componentMap.set('InputGroup', KingcmaioaInputGroup);
// componentMap.set('InputSearch', KingcmaioaInputSearch);
// componentMap.set('MonthPicker', KingcmaioaMonthPicker);
// componentMap.set('WeekPicker', KingcmaioaWeekPicker);

// componentMap.set('Alert', KingcmaioaAlert);
// componentMap.set('AreaSelect', KingcmaioaAreaSelect);
// componentMap.set('AutoComplete', KingcmaioaAutoComplete);
// componentMap.set('Button', KingcmaioaButton);
// componentMap.set('Cron', KingcmaioaCron);
// componentMap.set('Cascader', KingcmaioaCascader);
// componentMap.set('ColorPicker', KingcmaioaColorPicker);
// componentMap.set('Checkbox', KingcmaioaCheckbox);
// componentMap.set('KingcmaioaCheckboxSingle', KingcmaioaCheckboxSingle);
componentMap.set('DatePicker', KingcmaioaDatePicker);
componentMap.set('DateRange', KingcmaioaDateRange);
componentMap.set('TimePicker', KingcmaioaTimePicker);
componentMap.set('TimeRange', KingcmaioaTimeRange);
// componentMap.set('Divider', KingcmaioaDivider);
// componentMap.set('Editor', KingcmaioaEditor);
componentMap.set('GroupTitle', KingcmaioaGroupTitle);
componentMap.set('Input', KingcmaioaInput);
componentMap.set('InputPassword', KingcmaioaInputPassword);
componentMap.set('Textarea', KingcmaioaTextarea);
componentMap.set('InputNumber', KingcmaioaInputNumber);
// componentMap.set('IconPicker', KingcmaioaIconPicker);
// componentMap.set('Link', KingcmaioaLink);
// componentMap.set('OrganizeSelect', KingcmaioaOrganizeSelect);
// componentMap.set('DepSelect', KingcmaioaDepSelect);
// componentMap.set('PosSelect', KingcmaioaPosSelect);
// componentMap.set('GroupSelect', KingcmaioaGroupSelect);
// componentMap.set('RoleSelect', KingcmaioaRoleSelect);
// componentMap.set('UserSelect', KingcmaioaUserSelect);
// componentMap.set('UsersSelect', KingcmaioaUsersSelect);
// componentMap.set('Qrcode', KingcmaioaQrcode);
// componentMap.set('Barcode', KingcmaioaBarcode);
componentMap.set('Radio', KingcmaioaRadio);
// componentMap.set('Rate', KingcmaioaRate);
componentMap.set('Select', KingcmaioaSelect);
// componentMap.set('Slider', KingcmaioaSlider);
// componentMap.set('Sign', KingcmaioaSign);
componentMap.set('Switch', KingcmaioaSwitch);
// componentMap.set('Text', KingcmaioaText);
// componentMap.set('TreeSelect', KingcmaioaTreeSelect);
// componentMap.set('UploadFile', KingcmaioaUploadFile);
// componentMap.set('UploadImg', KingcmaioaUploadImg);
// componentMap.set('UploadImgSingle', KingcmaioaUploadImgSingle);
// componentMap.set('BillRule', KingcmaioaInput);
// componentMap.set('ModifyUser', KingcmaioaInput);
// componentMap.set('ModifyTime', KingcmaioaInput);
// componentMap.set('CreateUser', KingcmaioaOpenData);
// componentMap.set('CreateTime', KingcmaioaOpenData);
// componentMap.set('CurrOrganize', KingcmaioaOpenData);
// componentMap.set('CurrPosition', KingcmaioaOpenData);
// componentMap.set('RelationForm', KingcmaioaRelationForm);
// componentMap.set('RelationFormAttr', KingcmaioaRelationFormAttr);
// componentMap.set('PopupSelect', KingcmaioaPopupSelect);
// componentMap.set('PopupTableSelect', KingcmaioaPopupSelect);
// componentMap.set('PopupAttr', KingcmaioaPopupAttr);
// componentMap.set('NumberRange', KingcmaioaNumberRange);
// componentMap.set('Calculate', KingcmaioaCalculate);
// componentMap.set('InputTable', KingcmaioaInputTable);

export function add(compName: ComponentType, component: Component) {
  componentMap.set(compName, component);
}

export function del(compName: ComponentType) {
  componentMap.delete(compName);
}

export { componentMap };

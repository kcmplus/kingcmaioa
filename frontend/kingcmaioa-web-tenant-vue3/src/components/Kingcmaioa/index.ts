import { Input } from 'ant-design-vue';
// kingcmaioa 组件
import { BasicCaption } from '@/components/Basic';
import { KingcmaioaDivider } from '@/components/Kingcmaioa/Divider';
import { KingcmaioaInput, KingcmaioaTextarea } from '@/components/Kingcmaioa/Input';
import { KingcmaioaInputNumber } from '@/components/Kingcmaioa/InputNumber';
import { KingcmaioaSelect } from '@/components/Kingcmaioa/Select';
import { KingcmaioaSwitch } from '@/components/Kingcmaioa/Switch';
import { KingcmaioaRadio } from '@/components/Kingcmaioa/Radio';
import { KingcmaioaDatePicker, KingcmaioaDateRange, KingcmaioaTimePicker, KingcmaioaTimeRange } from '@/components/Kingcmaioa/DatePicker';

const KingcmaioaInputPassword = Input.Password;
KingcmaioaInputPassword.name = 'KingcmaioaInputPassword';
const KingcmaioaGroupTitle = BasicCaption;
KingcmaioaGroupTitle.name = 'KingcmaioaGroupTitle';

export {
  KingcmaioaGroupTitle,
  KingcmaioaDivider,
  KingcmaioaInput,
  KingcmaioaTextarea,
  KingcmaioaInputNumber,
  KingcmaioaInputPassword,
  KingcmaioaSelect,
  KingcmaioaSwitch,
  KingcmaioaDatePicker,
  KingcmaioaDateRange,
  KingcmaioaTimePicker,
  KingcmaioaTimeRange,
  KingcmaioaRadio,
};

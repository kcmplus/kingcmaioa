import { withInstall } from '@kingcmaioa/utils';

import DatePicker from './src/DatePicker.vue';
import DateRange from './src/DateRange.vue';
import TimePicker from './src/TimePicker.vue';
import TimeRange from './src/TimeRange.vue';

export const KingcmaioaDatePicker = withInstall(DatePicker);
export const KingcmaioaDateRange = withInstall(DateRange);
export const KingcmaioaTimePicker = withInstall(TimePicker);
export const KingcmaioaTimeRange = withInstall(TimeRange);

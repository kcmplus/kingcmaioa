import type { ExtractPropTypes } from 'vue';

import { withInstall } from '@kingcmaioa/utils';

import { switchProps } from './src/props';
import Switch from './src/Switch.vue';

export const KingcmaioaSwitch = withInstall(Switch);
export declare type SwitchProps = Partial<ExtractPropTypes<typeof switchProps>>;

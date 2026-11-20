import type { ExtractPropTypes } from 'vue';

import { withInstall } from '@kingcmaioa/utils';

import AutoComplete from './src/AutoComplete.vue';
import { autoCompleteProps } from './src/props';

export const KingcmaioaAutoComplete = withInstall(AutoComplete);
export declare type KingcmaioaAutoCompleteProps = Partial<ExtractPropTypes<typeof autoCompleteProps>>;

import type { ExtractPropTypes } from 'vue';

import { withInstall } from '@kingcmaioa/utils';

import { treeSelectProps } from './src/props';
import TreeSelect from './src/TreeSelect.vue';

export const KingcmaioaTreeSelect = withInstall(TreeSelect);
export declare type TreeSelectProps = Partial<ExtractPropTypes<typeof treeSelectProps>>;

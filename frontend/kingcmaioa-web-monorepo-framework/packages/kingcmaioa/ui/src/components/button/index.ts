import type { ExtractPropTypes } from 'vue';

import { withInstall } from '@kingcmaioa/utils';

import Button from './src/Button.vue';
import { buttonProps } from './src/props';

export const KingcmaioaButton = withInstall(Button);
export declare type KingcmaioaButtonProps = Partial<ExtractPropTypes<typeof buttonProps>>;

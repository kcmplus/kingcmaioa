import type { ExtractPropTypes } from 'vue';

import { withInstall } from '@kingcmaioa/utils';

import { qrcodeProps } from './src/props';
import Qrcode from './src/Qrcode.vue';

export const KingcmaioaQrcode = withInstall(Qrcode);
export declare type KingcmaioaQrcodeProps = Partial<ExtractPropTypes<typeof qrcodeProps>>;

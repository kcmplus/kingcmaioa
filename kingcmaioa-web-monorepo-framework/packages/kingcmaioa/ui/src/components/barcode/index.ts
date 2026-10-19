import type { ExtractPropTypes } from 'vue';

import { withInstall } from '@kingcmaioa/utils';

import Barcode from './src/Barcode.vue';
import { barcodeProps } from './src/props';

export const KingcmaioaBarcode = withInstall(Barcode);
export declare type KingcmaioaBarcodeProps = Partial<ExtractPropTypes<typeof barcodeProps>>;

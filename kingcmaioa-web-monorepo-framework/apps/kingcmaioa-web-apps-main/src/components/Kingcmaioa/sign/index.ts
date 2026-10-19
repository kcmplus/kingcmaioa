import { withInstall } from '@kingcmaioa/utils';

import eSign from './src/eSign.vue';
import Sign from './src/Sign.vue';
import signListModal from './src/SignListModal.vue';
import signModal from './src/SignModal.vue';

export const KingcmaioaSign = withInstall(Sign);
export const ESign = withInstall(eSign);
export const SignListModal = withInstall(signListModal);
export const SignModal = withInstall(signModal);

import { withInstall } from '@kingcmaioa/utils';

import cronInner from './EasyCronInner.vue';
import cron from './EasyCronInput.vue';
import cronModal from './EasyCronModal.vue';

export const KingcmaioaCron = withInstall(cron);
export const CronInner = withInstall(cronInner);
export const CronModal = withInstall(cronModal);

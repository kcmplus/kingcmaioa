import type { ExtractPropTypes } from 'vue';

import { withInstall } from '@kingcmaioa/utils';

import ExtraRelationInfo from './src/ExtraRelationInfo.vue';
import { relationFormProps } from './src/props';
import RelationForm from './src/RelationForm.vue';

export const KingcmaioaRelationForm = withInstall(RelationForm);
export const KingcmaioaExtraRelationInfo = withInstall(ExtraRelationInfo);
export declare type RelationFormProps = Partial<ExtractPropTypes<typeof relationFormProps>>;

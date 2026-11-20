import { withInstall } from '@kingcmaioa/utils';

import GroupSelect from './src/GroupSelect.vue';
import OrganizeSelect from './src/OrganizeSelect.vue';
import PosSelect from './src/PosSelect.vue';
import RoleSelect from './src/RoleSelect.vue';
import UserSelect from './src/UserSelect.vue';
import UsersSelect from './src/UsersSelect.vue';

export const KingcmaioaOrganizeSelect = withInstall(OrganizeSelect);
export const KingcmaioaPosSelect = withInstall(PosSelect);
export const KingcmaioaGroupSelect = withInstall(GroupSelect);
export const KingcmaioaRoleSelect = withInstall(RoleSelect);
export const KingcmaioaUserSelect = withInstall(UserSelect);
export const KingcmaioaUsersSelect = withInstall(UsersSelect);

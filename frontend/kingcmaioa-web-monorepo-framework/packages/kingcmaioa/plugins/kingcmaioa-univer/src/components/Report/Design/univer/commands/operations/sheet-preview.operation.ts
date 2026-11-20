import type { IAccessor, ICommand } from '@univerjs/core';

import { CommandType } from '@univerjs/core';

import { KingcmaioaCommandIds } from '../../utils/define';

export const KingcmaioaSheetsPreviewOperation: ICommand = {
  handler: async (_: IAccessor) => {
    return true;
  },
  id: KingcmaioaCommandIds.preview,
  type: CommandType.OPERATION,
};

import type { IAccessor, ICommand } from '@univerjs/core';

import { CommandType } from '@univerjs/core';

import { KingcmaioaSheetsFloatImageService } from '../../services/sheet-float-image.service';
import { KingcmaioaCommandIds } from '../../utils/define';

export const KingcmaioaSheetsInsertFloatImageOperation: ICommand = {
  handler: async (accessor: IAccessor) => {
    const kingcmaioaSheetsFloatImageService = accessor.get(KingcmaioaSheetsFloatImageService);
    kingcmaioaSheetsFloatImageService.insertFloatImage();

    return true;
  },
  id: KingcmaioaCommandIds.insertFloatImage,
  type: CommandType.OPERATION,
};

export const KingcmaioaSheetsInsertedFloatImageOperation: ICommand = {
  handler: async (_: IAccessor) => {
    return true;
  },
  id: KingcmaioaCommandIds.insertedFloatImage,
  type: CommandType.OPERATION,
};

export const KingcmaioaSheetsFocusFloatImageOperation: ICommand = {
  handler: async (_: IAccessor) => {
    return true;
  },
  id: KingcmaioaCommandIds.focusFloatImage,
  type: CommandType.OPERATION,
};

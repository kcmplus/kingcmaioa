import { IMenuButtonItem, MenuItemType } from '@univerjs/ui';

import { KingcmaioaSheetsInsertFloatImageOperation } from '../../commands/operations/sheet-float-image.operation';

export const KingcmaioaSheetsInsertFloatImageMenuFactory = (): IMenuButtonItem => {
  return {
    id: KingcmaioaSheetsInsertFloatImageOperation.id,
    title: 'kingcmaioaSheetInsertFloatImageMenu.title',
    tooltip: 'kingcmaioaSheetInsertFloatImageMenu.tooltip',
    type: MenuItemType.BUTTON,
  };
};

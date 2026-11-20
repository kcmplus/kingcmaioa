import { IMenuButtonItem, MenuItemType } from '@univerjs/ui';

import { KingcmaioaSheetsPreviewOperation } from '../../commands/operations/sheet-preview.operation';

export const KingcmaioaSheetsPreviewMenuFactory = (): IMenuButtonItem => {
  return {
    icon: 'ViewModeSingle',
    id: KingcmaioaSheetsPreviewOperation.id,
    title: 'kingcmaioaSheetPreviewMenu.title',
    tooltip: 'kingcmaioaSheetPreviewMenu.tooltip',
    type: MenuItemType.BUTTON,
  };
};

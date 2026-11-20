import { IMenuButtonItem, IMenuSelectorItem, MenuItemType } from '@univerjs/ui';

import {
  KingcmaioaSheetsDownloadExcelFileOperation,
  KingcmaioaSheetsImportCsvFileOperation,
  KingcmaioaSheetsImportExcelFileOperation,
} from '../../commands/operations/sheet-excel-file.operation';
import { KingcmaioaCommandIds } from '../../utils/define';

export const KingcmaioaSheetsExcelFileMenuFactory = (): IMenuSelectorItem => {
  return {
    icon: 'DirectExportSingle',
    id: KingcmaioaCommandIds.excelFileOperations,
    tooltip: 'kingcmaioaSheetExcelFileMenu.tooltip',
    type: MenuItemType.SUBITEMS,
  };
};

export const KingcmaioaSheetsImportExcelFileMenuFactory = (): IMenuButtonItem => {
  return {
    icon: 'UploadSingle',
    id: KingcmaioaSheetsImportExcelFileOperation.id,
    title: 'kingcmaioaSheetImportExcelFileMenu.title',
    tooltip: 'kingcmaioaSheetImportExcelFileMenu.tooltip',
    type: MenuItemType.BUTTON,
  };
};

export const KingcmaioaSheetsDownloadExcelFileMenuFactory = (): IMenuButtonItem => {
  return {
    icon: 'ExportSingle',
    id: KingcmaioaSheetsDownloadExcelFileOperation.id,
    title: 'kingcmaioaSheetDownloadExcelFileMenu.title',
    tooltip: 'kingcmaioaSheetDownloadExcelFileMenu.tooltip',
    type: MenuItemType.BUTTON,
  };
};

export const KingcmaioaSheetsImportCsvFileMenuFactory = (): IMenuButtonItem => {
  return {
    icon: 'UpperFloorSingle',
    id: KingcmaioaSheetsImportCsvFileOperation.id,
    title: 'kingcmaioaSheetImportCsvFileMenu.title',
    tooltip: 'kingcmaioaSheetImportCsvFileMenu.tooltip',
    type: MenuItemType.BUTTON,
  };
};

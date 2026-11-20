import type { IAccessor, ICommand } from '@univerjs/core';

import { CommandType } from '@univerjs/core';

import { KingcmaioaSheetsExcelFileService } from '../../services/sheet-excel-file.service';
import { KingcmaioaCommandIds } from '../../utils/define';

export const KingcmaioaSheetsImportExcelFileOperation: ICommand = {
  handler: async (_: IAccessor) => {
    return true;
  },
  id: KingcmaioaCommandIds.importExcelFile,
  type: CommandType.OPERATION,
};

export const KingcmaioaSheetsDownloadExcelFileOperation: ICommand = {
  handler: async (_: IAccessor) => {
    return true;
  },
  id: KingcmaioaCommandIds.downloadExcelFile,
  type: CommandType.OPERATION,
};

export const KingcmaioaSheetsImportCsvFileOperation: ICommand = {
  handler: async (accessor: IAccessor) => {
    const kingcmaioaSheetsExcelFileService = accessor.get(KingcmaioaSheetsExcelFileService);
    kingcmaioaSheetsExcelFileService?.handleImportCsv();

    return true;
  },
  id: KingcmaioaCommandIds.importCsvFile,
  type: CommandType.OPERATION,
};

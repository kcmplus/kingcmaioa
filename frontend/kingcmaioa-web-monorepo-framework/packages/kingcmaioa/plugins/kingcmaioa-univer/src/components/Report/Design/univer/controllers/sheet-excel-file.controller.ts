import { Disposable, ICommandService, Inject } from '@univerjs/core';
import { DirectExportSingle, UploadSingle, UpperFloorSingle } from '@univerjs/icons';
import { ComponentManager, IMenuManagerService, RibbonStartGroup } from '@univerjs/ui';

import {
  KingcmaioaSheetsDownloadExcelFileOperation,
  KingcmaioaSheetsImportCsvFileOperation,
  KingcmaioaSheetsImportExcelFileOperation,
} from '../commands/operations/sheet-excel-file.operation';
import { KingcmaioaSheetsExcelFileMenuFactory, KingcmaioaSheetsImportExcelFileMenuFactory } from '../controllers/menus/sheet-excel-file.menu';
import { KingcmaioaCommandIds } from '../utils/define';

export class KingcmaioaSheetsExcelFileController extends Disposable {
  constructor(
    @ICommandService private readonly _commandService: ICommandService,
    @IMenuManagerService private readonly _menuManagerService: IMenuManagerService,
    @Inject(ComponentManager) private readonly _componentManager: ComponentManager,
  ) {
    super();

    this._initCommands();
    this._registerComponents();
    this._initMenus();
  }

  private _initCommands(): void {
    [KingcmaioaSheetsImportExcelFileOperation, KingcmaioaSheetsDownloadExcelFileOperation, KingcmaioaSheetsImportCsvFileOperation].forEach(command => {
      this.disposeWithMe(this._commandService.registerCommand(command));
    });
  }

  private _initMenus(): void {
    this._menuManagerService.mergeMenu({
      [RibbonStartGroup.OTHERS]: {
        [KingcmaioaCommandIds.excelFileOperations]: {
          [KingcmaioaSheetsImportExcelFileOperation.id]: {
            menuItemFactory: KingcmaioaSheetsImportExcelFileMenuFactory,
            order: 0,
          },
          menuItemFactory: KingcmaioaSheetsExcelFileMenuFactory,
          order: 100,
          // [KingcmaioaSheetsDownloadExcelFileOperation.id]: {
          //   order: 1,
          //   menuItemFactory: KingcmaioaSheetsDownloadExcelFileMenuFactory,
          // },
          // [KingcmaioaSheetsImportCsvFileOperation.id]: {
          //   order: 2,
          //   menuItemFactory: KingcmaioaSheetsImportCsvFileMenuFactory,
          // },
        },
      },
    });
  }

  private _registerComponents(): void {
    // 注册按钮图标
    this.disposeWithMe(this._componentManager.register('DirectExportSingle', DirectExportSingle));
    this.disposeWithMe(this._componentManager.register('UploadSingle', UploadSingle));
    // this.disposeWithMe(this._componentManager.register('ExportSingle', ExportSingle));
    this.disposeWithMe(this._componentManager.register('UpperFloorSingle', UpperFloorSingle));
  }
}

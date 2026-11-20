import type { Dependency } from '@univerjs/core';

import { DependentOn, Inject, Injector, LocaleService, Plugin, UniverInstanceType } from '@univerjs/core';
import { UniverSheetsUIPlugin } from '@univerjs/sheets-ui';

import { KingcmaioaSheetsExcelFileController } from '../controllers/sheet-excel-file.controller';
import zhCN from '../locales/zh-CN';
import { KingcmaioaSheetsExcelFileService } from '../services/sheet-excel-file.service';

@DependentOn(UniverSheetsUIPlugin)
export class KingcmaioaSheetsExcelFilePlugin extends Plugin {
  static override pluginName = 'KINGCMAIOA_SHEET_EXCEL_FILE_PLUGIN';
  static override type = UniverInstanceType.UNIVER_SHEET;

  constructor(
    @Inject(Injector) protected readonly _injector: Injector,
    @Inject(LocaleService) private readonly _localeService: LocaleService,
  ) {
    super();

    this._localeService.load({
      zhCN,
    });
  }

  override onStarting(): void {
    ([[KingcmaioaSheetsExcelFileController], [KingcmaioaSheetsExcelFileService]] as Dependency[]).forEach(d => this._injector.add(d));

    this._injector.get(KingcmaioaSheetsExcelFileController);
  }
}

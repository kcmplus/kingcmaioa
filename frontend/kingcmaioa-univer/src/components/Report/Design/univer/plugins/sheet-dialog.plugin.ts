import type { Dependency } from '@univerjs/core';

import { DependentOn, Inject, Injector, LocaleService, Plugin, UniverInstanceType } from '@univerjs/core';
import { UniverSheetsUIPlugin } from '@univerjs/sheets-ui';

import { KingcmaioaSheetsDialogController } from '../controllers/sheet-dialog.controller';
import zhCN from '../locales/zh-CN';

@DependentOn(UniverSheetsUIPlugin)
export class KingcmaioaSheetsDialogPlugin extends Plugin {
  static override pluginName = 'KINGCMAIOA_SHEET_DIALOG_PLUGIN';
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
    ([[KingcmaioaSheetsDialogController]] as Dependency[]).forEach(d => this._injector.add(d));

    this._injector.get(KingcmaioaSheetsDialogController);
  }
}

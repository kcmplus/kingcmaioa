import type { Dependency } from '@univerjs/core';

import { DependentOn, Inject, Injector, LocaleService, Plugin, UniverInstanceType } from '@univerjs/core';
import { UniverSheetsUIPlugin } from '@univerjs/sheets-ui';

import zhCN from '../locales/zh-CN';
import { KingcmaioaSheetsCellImageService } from '../services/sheet-cell-image.service';

@DependentOn(UniverSheetsUIPlugin)
export class KingcmaioaSheetsCellImagePlugin extends Plugin {
  static override pluginName = 'KINGCMAIOA_SHEET_CELL_IMAGE_PLUGIN';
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
    ([[KingcmaioaSheetsCellImageService]] as Dependency[]).forEach(d => this._injector.add(d));
  }
}

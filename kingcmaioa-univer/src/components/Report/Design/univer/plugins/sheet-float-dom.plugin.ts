import type { Dependency } from '@univerjs/core';

import { DependentOn, Inject, Injector, LocaleService, Plugin, UniverInstanceType } from '@univerjs/core';
import { UniverSheetsUIPlugin } from '@univerjs/sheets-ui';

import zhCN from '../locales/zh-CN';
import { KingcmaioaSheetsFloatDomService } from '../services/sheet-float-dom.service';

@DependentOn(UniverSheetsUIPlugin)
export class KingcmaioaSheetsFloatDomPlugin extends Plugin {
  static override pluginName = 'KINGCMAIOA_SHEET_FLOAT_DOM_PLUGIN';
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
    ([[KingcmaioaSheetsFloatDomService]] as Dependency[]).forEach(d => this._injector.add(d));
  }
}

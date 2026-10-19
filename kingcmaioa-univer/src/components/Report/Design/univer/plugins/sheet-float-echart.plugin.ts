import type { Dependency } from '@univerjs/core';

import { DependentOn, Inject, Injector, LocaleService, Plugin, UniverInstanceType } from '@univerjs/core';
import { UniverSheetsUIPlugin } from '@univerjs/sheets-ui';

import { KingcmaioaSheetsFloatEchartController } from '../controllers/sheet-float-echart.controller';
import zhCN from '../locales/zh-CN';
import { KingcmaioaSheetsFloatEchartService } from '../services/sheet-float-echart.service';

@DependentOn(UniverSheetsUIPlugin)
export class KingcmaioaSheetsFloatEchartPlugin extends Plugin {
  static override pluginName = 'KINGCMAIOA_SHEET_FLOAT_ECHART_PLUGIN';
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
    ([[KingcmaioaSheetsFloatEchartController], [KingcmaioaSheetsFloatEchartService]] as Dependency[]).forEach(d => this._injector.add(d));

    this._injector.get(KingcmaioaSheetsFloatEchartController);
  }
}

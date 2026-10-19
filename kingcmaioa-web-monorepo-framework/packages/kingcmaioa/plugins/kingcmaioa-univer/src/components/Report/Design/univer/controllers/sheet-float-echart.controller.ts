import { Disposable, ICommandService, Inject } from '@univerjs/core';
import { ChartSingle, LineChartSingle, PieChartSingle, RadarChartSingle, SystemSingle } from '@univerjs/icons';
import { ComponentManager, IMenuManagerService, RibbonInsertGroup } from '@univerjs/ui';

import {
  KingcmaioaSheetsFocusEchartOperation,
  KingcmaioaSheetsInsertedFloatEchartOperation,
  KingcmaioaSheetsInsertFloatBarEchartOperation,
  KingcmaioaSheetsInsertFloatLineEchartOperation,
  KingcmaioaSheetsInsertFloatPieEchartOperation,
  KingcmaioaSheetsInsertFloatRadarEchartOperation,
} from '../commands/operations/sheet-float-echart.operation';
import univerFloatEchartComponent from '../components/Echart/float.vue';
import { KingcmaioaCommandIds, KingcmaioaUniverFloatEchartKey } from '../utils/define';
import {
  KingcmaioaSheetsFloatEchartMenuFactory,
  KingcmaioaSheetsInsertFloatBarEchartMenuFactory,
  KingcmaioaSheetsInsertFloatLineEchartMenuFactory,
  KingcmaioaSheetsInsertFloatPieEchartMenuFactory,
  KingcmaioaSheetsInsertFloatRadarEchartMenuFactory,
} from './menus/sheet-float-echart.menu';

export class KingcmaioaSheetsFloatEchartController extends Disposable {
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
    [
      KingcmaioaSheetsInsertFloatBarEchartOperation,
      KingcmaioaSheetsInsertFloatLineEchartOperation,
      KingcmaioaSheetsInsertFloatPieEchartOperation,
      KingcmaioaSheetsInsertFloatRadarEchartOperation,
      KingcmaioaSheetsInsertedFloatEchartOperation,
      KingcmaioaSheetsFocusEchartOperation,
    ].forEach(command => {
      this.disposeWithMe(this._commandService.registerCommand(command));
    });
  }

  private _initMenus(): void {
    this._menuManagerService.mergeMenu({
      // 主菜单
      [RibbonInsertGroup.MEDIA]: {
        [KingcmaioaCommandIds.floatEchartOperations]: {
          [KingcmaioaSheetsInsertFloatBarEchartOperation.id]: {
            menuItemFactory: KingcmaioaSheetsInsertFloatBarEchartMenuFactory,
            order: 0,
          },
          [KingcmaioaSheetsInsertFloatLineEchartOperation.id]: {
            menuItemFactory: KingcmaioaSheetsInsertFloatLineEchartMenuFactory,
            order: 1,
          },
          [KingcmaioaSheetsInsertFloatPieEchartOperation.id]: {
            menuItemFactory: KingcmaioaSheetsInsertFloatPieEchartMenuFactory,
            order: 2,
          },
          [KingcmaioaSheetsInsertFloatRadarEchartOperation.id]: {
            menuItemFactory: KingcmaioaSheetsInsertFloatRadarEchartMenuFactory,
            order: 3,
          },
          menuItemFactory: KingcmaioaSheetsFloatEchartMenuFactory,
          order: 1,
        },
      },
    });
  }

  private _registerComponents(): void {
    // 注册图表组件进来
    this.disposeWithMe(this._componentManager.register(KingcmaioaUniverFloatEchartKey, univerFloatEchartComponent, { framework: 'vue3' }));

    // 注册按钮图标
    this.disposeWithMe(this._componentManager.register('SystemSingle', SystemSingle));
    this.disposeWithMe(this._componentManager.register('ChartSingle', ChartSingle));
    this.disposeWithMe(this._componentManager.register('LineChartSingle', LineChartSingle));
    this.disposeWithMe(this._componentManager.register('PieChartSingle', PieChartSingle));
    this.disposeWithMe(this._componentManager.register('RadarChartSingle', RadarChartSingle));
  }
}

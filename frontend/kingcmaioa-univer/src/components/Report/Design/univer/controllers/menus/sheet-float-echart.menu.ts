import { IMenuButtonItem, IMenuSelectorItem, MenuItemType } from '@univerjs/ui';

import {
  KingcmaioaSheetsInsertFloatBarEchartOperation,
  KingcmaioaSheetsInsertFloatLineEchartOperation,
  KingcmaioaSheetsInsertFloatPieEchartOperation,
  KingcmaioaSheetsInsertFloatRadarEchartOperation,
} from '../../commands/operations/sheet-float-echart.operation';
import { KingcmaioaCommandIds } from '../../utils/define';

export const KingcmaioaSheetsFloatEchartMenuFactory = (): IMenuSelectorItem => {
  return {
    icon: 'SystemSingle',
    id: KingcmaioaCommandIds.floatEchartOperations,
    tooltip: 'kingcmaioaSheetFloatEchartMenu.tooltip',
    type: MenuItemType.SUBITEMS,
  };
};

export const KingcmaioaSheetsInsertFloatBarEchartMenuFactory = (): IMenuButtonItem => {
  return {
    icon: 'ChartSingle',
    id: KingcmaioaSheetsInsertFloatBarEchartOperation.id,
    title: 'kingcmaioaSheetInsertFloatBarEchartMenu.title',
    tooltip: 'kingcmaioaSheetInsertFloatBarEchartMenu.tooltip',
    type: MenuItemType.BUTTON,
  };
};

export const KingcmaioaSheetsInsertFloatLineEchartMenuFactory = (): IMenuButtonItem => {
  return {
    icon: 'LineChartSingle',
    id: KingcmaioaSheetsInsertFloatLineEchartOperation.id,
    title: 'kingcmaioaSheetInsertFloatLineEchartMenu.title',
    tooltip: 'kingcmaioaSheetInsertFloatLineEchartMenu.tooltip',
    type: MenuItemType.BUTTON,
  };
};

export const KingcmaioaSheetsInsertFloatPieEchartMenuFactory = (): IMenuButtonItem => {
  return {
    icon: 'PieChartSingle',
    id: KingcmaioaSheetsInsertFloatPieEchartOperation.id,
    title: 'kingcmaioaSheetInsertFloatPieEchartMenu.title',
    tooltip: 'kingcmaioaSheetInsertFloatPieEchartMenu.tooltip',
    type: MenuItemType.BUTTON,
  };
};

export const KingcmaioaSheetsInsertFloatRadarEchartMenuFactory = (): IMenuButtonItem => {
  return {
    icon: 'RadarChartSingle',
    id: KingcmaioaSheetsInsertFloatRadarEchartOperation.id,
    title: 'kingcmaioaSheetInsertFloatRadarEchartMenu.title',
    tooltip: 'kingcmaioaSheetInsertFloatRadarEchartMenu.tooltip',
    type: MenuItemType.BUTTON,
  };
};

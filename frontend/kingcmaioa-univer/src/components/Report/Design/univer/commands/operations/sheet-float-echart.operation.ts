import type { IAccessor, ICommand } from '@univerjs/core';

import { CommandType } from '@univerjs/core';

import { KingcmaioaSheetsFloatEchartService } from '../../services/sheet-float-echart.service';
import { KingcmaioaCommandIds } from '../../utils/define';

export const KingcmaioaSheetsInsertedFloatEchartOperation: ICommand = {
  handler: async (_: IAccessor) => {
    return true;
  },
  id: KingcmaioaCommandIds.insertedFloatEchart,
  type: CommandType.OPERATION,
};

export const KingcmaioaSheetsInsertFloatBarEchartOperation: ICommand = {
  handler: async (accessor: IAccessor) => {
    const kingcmaioaSheetsFloatEchartService = accessor.get(KingcmaioaSheetsFloatEchartService);
    kingcmaioaSheetsFloatEchartService.insertFloatEchart('KingcmaioaUniverFloatBarEchart');

    return true;
  },
  id: KingcmaioaCommandIds.insertFloatBarEchart,
  type: CommandType.OPERATION,
};

export const KingcmaioaSheetsInsertFloatLineEchartOperation: ICommand = {
  handler: async (accessor: IAccessor) => {
    const kingcmaioaSheetsFloatEchartService = accessor.get(KingcmaioaSheetsFloatEchartService);
    kingcmaioaSheetsFloatEchartService.insertFloatEchart('KingcmaioaUniverFloatLineEchart');

    return true;
  },
  id: KingcmaioaCommandIds.insertFloatLineEchart,
  type: CommandType.OPERATION,
};

export const KingcmaioaSheetsInsertFloatPieEchartOperation: ICommand = {
  handler: async (accessor: IAccessor) => {
    const kingcmaioaSheetsFloatEchartService = accessor.get(KingcmaioaSheetsFloatEchartService);
    kingcmaioaSheetsFloatEchartService.insertFloatEchart('KingcmaioaUniverFloatPieEchart');

    return true;
  },
  id: KingcmaioaCommandIds.insertFloatPieEchart,
  type: CommandType.OPERATION,
};

export const KingcmaioaSheetsInsertFloatRadarEchartOperation: ICommand = {
  handler: async (accessor: IAccessor) => {
    const kingcmaioaSheetsFloatEchartService = accessor.get(KingcmaioaSheetsFloatEchartService);
    kingcmaioaSheetsFloatEchartService.insertFloatEchart('KingcmaioaUniverFloatRadarEchart');

    return true;
  },
  id: KingcmaioaCommandIds.insertFloatRadarEchart,
  type: CommandType.OPERATION,
};

export const KingcmaioaSheetsFocusEchartOperation: ICommand = {
  handler: async (_: IAccessor) => {
    return true;
  },
  id: KingcmaioaCommandIds.focusFloatEchart,
  type: CommandType.OPERATION,
};

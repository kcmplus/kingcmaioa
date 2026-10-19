import { KingcmaioaSheetsFloatEchartService } from '../services/sheet-float-echart.service';

export class KingcmaioaFacadeSheetsFloatEchart {
  constructor(private readonly _kingcmaioaSheetsFloatEchartService: KingcmaioaSheetsFloatEchartService) {}

  clearFocusDrawingId() {
    this._kingcmaioaSheetsFloatEchartService.clearFocusDrawingId();
  }

  savePiniaStoreId(value: any) {
    this._kingcmaioaSheetsFloatEchartService.savePiniaStoreId(value);
  }
}

import { KingcmaioaSheetsFloatDomService } from '../services/sheet-float-dom.service';

export class KingcmaioaFacadeSheetsFloatDom {
  constructor(private readonly _kingcmaioaSheetsFloatDomService: KingcmaioaSheetsFloatDomService) {}

  saveFloatEchartItems(data: any) {
    this._kingcmaioaSheetsFloatDomService.saveFloatEchartItems(data);
  }

  saveFloatImageItems(data: any) {
    this._kingcmaioaSheetsFloatDomService.saveFloatImageItems(data);
  }

  savePiniaStoreId(value: any) {
    this._kingcmaioaSheetsFloatDomService.savePiniaStoreId(value);
  }
}

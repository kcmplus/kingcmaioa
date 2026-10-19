import { KingcmaioaSheetsPrintService } from '../services/sheet-print.service';

export class KingcmaioaFacadeSheetsPrint {
  constructor(private readonly _kingcmaioaSheetsPrintService: KingcmaioaSheetsPrintService) {}

  getLayouts(config: any) {
    return this._kingcmaioaSheetsPrintService.getLayouts(config);
  }
}

import { KingcmaioaSheetsRangeService } from '../services/sheet-range.service';

export class KingcmaioaFacadeSheetsRange {
  constructor(private readonly _kingcmaioaSheetsRangeService: KingcmaioaSheetsRangeService) {}

  recoveryRange(row: number, col: number) {
    return this._kingcmaioaSheetsRangeService?.recoveryRange(row, col);
  }
}

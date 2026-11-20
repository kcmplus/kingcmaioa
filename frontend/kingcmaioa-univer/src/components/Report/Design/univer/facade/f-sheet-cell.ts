import { ICellData } from '@univerjs/core';

import { KingcmaioaSheetsCellService } from '../services/sheet-cell.service';

export class KingcmaioaFacadeSheetsCell {
  constructor(private readonly _kingcmaioaSheetsCellService: KingcmaioaSheetsCellService) {}

  getAllCellData() {
    return this._kingcmaioaSheetsCellService?.getAllCellData();
  }

  getCellData(col: number, row: number) {
    return this._kingcmaioaSheetsCellService?.getCellData(col, row);
  }

  getCurrentSheetCellsCustom() {
    return this._kingcmaioaSheetsCellService?.getCurrentSheetCellsCustom();
  }

  getTargetCellSize(col: number, row: number) {
    return this._kingcmaioaSheetsCellService?.getTargetCellSize(col, row);
  }

  refreshRangeCellsView(range: any) {
    this._kingcmaioaSheetsCellService?.refreshRangeCellsView(range);
  }

  setCellData(col: number, row: number, cellData: ICellData) {
    this._kingcmaioaSheetsCellService?.setCellData(col, row, cellData);
  }
}

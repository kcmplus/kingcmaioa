import { KingcmaioaSheetsCellImageService } from '../services/sheet-cell-image.service';

export class KingcmaioaFacadeSheetsCellImage {
  constructor(private readonly _kingcmaioaSheetsCellImageService: KingcmaioaSheetsCellImageService) {}

  insertCellImage(file: File, row: number, col: number, cellData: any) {
    return this._kingcmaioaSheetsCellImageService?.insertCellImage(file, row, col, cellData);
  }
}

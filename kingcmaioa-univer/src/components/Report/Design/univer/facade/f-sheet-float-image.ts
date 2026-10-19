import { KingcmaioaSheetsFloatImageService } from '../services/sheet-float-image.service';
import { KingcmaioaSheetImageIoImplService } from '../services/sheet-image-io-impl.service';

export class KingcmaioaFacadeSheetsFloatImage {
  constructor(
    private readonly _kingcmaioaSheetsFloatImageService: KingcmaioaSheetsFloatImageService,
    private readonly _kingcmaioaSheetImageIoImplService: KingcmaioaSheetImageIoImplService,
  ) {}

  cacheImages() {
    this._kingcmaioaSheetImageIoImplService.cacheImages();
  }

  clearFocusDrawingId() {
    this._kingcmaioaSheetsFloatImageService.clearFocusDrawingId();
  }

  savePiniaStoreId(value: any) {
    this._kingcmaioaSheetsFloatImageService.savePiniaStoreId(value);
  }
}

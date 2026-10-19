import { ICommandService, IImageIoService, Injector, IUniverInstanceService, LifecycleService, Univer } from '@univerjs/core';
import { FUniver } from '@univerjs/core/facade';

import { KingcmaioaFacadeSheetsCell } from '../facade/f-sheet-cell';
import { KingcmaioaFacadeSheetsCellImage } from '../facade/f-sheet-cell-image';
import { KingcmaioaFacadeSheetsFloatDom } from '../facade/f-sheet-float-dom';
import { KingcmaioaFacadeSheetsPrint } from '../facade/f-sheet-print';
import { KingcmaioaFacadeSheetsRange } from '../facade/f-sheet-range';
import { KingcmaioaSheetsCellImageService } from '../services/sheet-cell-image.service';
import { KingcmaioaSheetsCellService } from '../services/sheet-cell.service';
import { KingcmaioaSheetsFloatDomService } from '../services/sheet-float-dom.service';
import { KingcmaioaSheetsFloatEchartService } from '../services/sheet-float-echart.service';
import { KingcmaioaSheetsFloatImageService } from '../services/sheet-float-image.service';
import { KingcmaioaSheetImageIoImplService } from '../services/sheet-image-io-impl.service';
import { KingcmaioaSheetsPrintService } from '../services/sheet-print.service';
import { KingcmaioaSheetsRangeService } from '../services/sheet-range.service';
import { KingcmaioaFacadeSheetsFloatEchart } from './f-sheet-float-echart';
import { KingcmaioaFacadeSheetsFloatImage } from './f-sheet-float-image';

import '@univerjs/sheets/facade';
import '@univerjs/ui/facade';
import '@univerjs/docs-ui/facade';
import '@univerjs/sheets-ui/facade';
import '@univerjs/sheets-filter/facade';
import '@univerjs/engine-formula/facade';
import '@univerjs/sheets-formula/facade';
import '@univerjs/sheets-data-validation/facade';
import '@univerjs/sheets-hyper-link/facade';
import '@univerjs/sheets-hyper-link-ui/facade';
import '@univerjs/watermark/facade';
import '@univerjs/sheets-thread-comment/facade';
import '@univerjs/sheets-crosshair-highlight/facade';

export class KingcmaioaFUniver extends FUniver {
  constructor(injector: Injector, commandService: ICommandService, instanceService: IUniverInstanceService) {
    const lifecycleService = injector.get<LifecycleService>(LifecycleService);
    if (!lifecycleService) {
      throw new Error('LifecycleService 未正确注入');
    }

    super(injector, commandService, instanceService, lifecycleService);
  }

  static newAPI(wrapped: Injector | Univer): KingcmaioaFUniver {
    const injector = wrapped instanceof Univer ? wrapped.__getInjector() : wrapped;
    const commandService = injector.get<ICommandService>(ICommandService);
    const instanceService = injector.get<IUniverInstanceService>(IUniverInstanceService);

    if (!commandService || !instanceService) {
      throw new Error('注入ICommandService或IUniverInstanceService发生错误');
    }

    return new KingcmaioaFUniver(injector, commandService, instanceService);
  }

  getInjector() {
    return this._injector;
  }

  getSheetsCell(): KingcmaioaFacadeSheetsCell | null {
    const kingcmaioaSheetsCellService = this._injector.get(KingcmaioaSheetsCellService);

    if (!kingcmaioaSheetsCellService) {
      return null;
    }

    return this._injector.createInstance(KingcmaioaFacadeSheetsCell, kingcmaioaSheetsCellService);
  }

  getSheetsCellImage(): KingcmaioaFacadeSheetsCellImage | null {
    const kingcmaioaSheetsCellImageService = this._injector.get(KingcmaioaSheetsCellImageService);

    if (!kingcmaioaSheetsCellImageService) {
      return null;
    }

    return this._injector.createInstance(KingcmaioaFacadeSheetsCellImage, kingcmaioaSheetsCellImageService);
  }

  getSheetsFloatDom(): KingcmaioaFacadeSheetsFloatDom | null {
    const kingcmaioaSheetsFloatDomService = this._injector.get(KingcmaioaSheetsFloatDomService);

    if (!kingcmaioaSheetsFloatDomService) {
      return null;
    }

    return this._injector.createInstance(KingcmaioaFacadeSheetsFloatDom, kingcmaioaSheetsFloatDomService);
  }

  getSheetsFloatEchart(): KingcmaioaFacadeSheetsFloatEchart | null {
    const kingcmaioaSheetsFloatEchartService = this._injector.get(KingcmaioaSheetsFloatEchartService);

    if (!kingcmaioaSheetsFloatEchartService) {
      return null;
    }

    return this._injector.createInstance(KingcmaioaFacadeSheetsFloatEchart, kingcmaioaSheetsFloatEchartService);
  }

  getSheetsFloatImage(): KingcmaioaFacadeSheetsFloatImage | null {
    const kingcmaioaSheetsFloatImageService = this._injector.get(KingcmaioaSheetsFloatImageService);
    const kingcmaioaSheetImageIoImplService = this._injector.get(IImageIoService);
    if (!kingcmaioaSheetImageIoImplService) {
      return null;
    }
    if (!kingcmaioaSheetsFloatImageService) {
      return null;
    }

    return this._injector.createInstance(KingcmaioaFacadeSheetsFloatImage, kingcmaioaSheetsFloatImageService, kingcmaioaSheetImageIoImplService as KingcmaioaSheetImageIoImplService);
  }

  getSheetsPrint(): KingcmaioaFacadeSheetsPrint | null {
    const kingcmaioaSheetsPrintService = this._injector.get(KingcmaioaSheetsPrintService);

    if (!kingcmaioaSheetsPrintService) {
      return null;
    }

    return this._injector.createInstance(KingcmaioaFacadeSheetsPrint, kingcmaioaSheetsPrintService);
  }

  getSheetsRange(): KingcmaioaFacadeSheetsRange | null {
    const kingcmaioaSheetsRangeService = this._injector.get(KingcmaioaSheetsRangeService);

    if (!kingcmaioaSheetsRangeService) {
      return null;
    }

    return this._injector.createInstance(KingcmaioaFacadeSheetsRange, kingcmaioaSheetsRangeService);
  }
}

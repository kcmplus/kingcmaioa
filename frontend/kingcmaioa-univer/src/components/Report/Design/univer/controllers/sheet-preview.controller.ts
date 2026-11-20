import { Disposable, ICommandService, Inject } from '@univerjs/core';
import { ViewModeSingle } from '@univerjs/icons';
import { ComponentManager, IMenuManagerService, RibbonStartGroup } from '@univerjs/ui';

import { KingcmaioaSheetsPreviewOperation } from '../commands/operations/sheet-preview.operation';
import { KingcmaioaSheetsPreviewMenuFactory } from '../controllers/menus/sheet-preview.menu';

export class KingcmaioaSheetsPreviewController extends Disposable {
  constructor(
    @ICommandService private readonly _commandService: ICommandService,
    @IMenuManagerService private readonly _menuManagerService: IMenuManagerService,
    @Inject(ComponentManager) private readonly _componentManager: ComponentManager,
  ) {
    super();

    this._initCommands();
    this._registerComponents();
    this._initMenus();
  }

  private _initCommands(): void {
    [KingcmaioaSheetsPreviewOperation].forEach(command => {
      this.disposeWithMe(this._commandService.registerCommand(command));
    });
  }

  private _initMenus(): void {
    this._menuManagerService.mergeMenu({
      // 主菜单
      [RibbonStartGroup.OTHERS]: {
        [KingcmaioaSheetsPreviewOperation.id]: {
          menuItemFactory: KingcmaioaSheetsPreviewMenuFactory,
          order: 99,
        },
      },
      // 右键菜单
      // [ContextMenuPosition.MAIN_AREA]: {
      //   [ContextMenuGroup.OTHERS]: {
      //     [KingcmaioaSheetsPreviewOperation.id]: {
      //       order: 0,
      //       menuItemFactory: KingcmaioaSheetsPreviewMenuFactory,
      //     },
      //   },
      // },
    });
  }

  private _registerComponents(): void {
    // 注册按钮图标
    this.disposeWithMe(this._componentManager.register('ViewModeSingle', ViewModeSingle));
  }
}

// @ts-nocheck 过滤ts校验
import contextPad from 'diagram-js/lib/features/context-pad/ContextPad';
import { escapeCSS } from 'diagram-js/lib/util/EscapeUtil';
import { assign, forEach, isArray } from 'min-dash';
import { attr as domAttr, classes as domClasses, delegate as domDelegate, event as domEvent, domify, query as domQuery } from 'min-dom';

import { bpmnGroup, bpmnLabel } from '../config/variableName';

const entrySelector = '.entry';

function addClasses(element: any, classNames: any) {
  const classes = domClasses(element);

  classNames = isArray(classNames) ? classNames : classNames.split(/\s+/g);

  classNames.forEach((cls: any) => {
    classes.add(cls);
  });
}

class YmContextPad extends contextPad {
  // 重写父类contextPad样式
  _updateAndOpen(target: any) {
    const entries = this.getEntries(target);
    const pad = this.getPad(target);
    const html = pad.html;
    let image;
    forEach(entries, (entry: any, id: any) => {
      let container;
      let textClass = ['svgText'];
      let entryClass = ['entry'];
      if (!entry?.disable && String(entry?.disable) === 'false') {
        textClass = ['svgText-disabled'];
        entryClass = ['entry-disabled'];
      }

      const control = domify(entry.html || `<div class="${entryClass}""  draggable="true"></div>`);
      const grouping = 'default';
      const svg = domify(entry.html || `<span class="${textClass}" >${entry.title}</span>`);
      control.append(svg);
      domAttr(control, 'data-action', id);
      container = domQuery(`[data-group=${escapeCSS(grouping)}]`, html);
      if (!container) {
        container = domify('<div class="group"></div>');
        domAttr(container, 'data-group', grouping);
        html.append(container);
      }
      container.append(control);
      if (entry.className) addClasses(control, entry.className);
      if (entry.title) domAttr(control, 'title', entry.title);
      if (entry.imageUrl) {
        image = domify('<img>');
        domAttr(image, 'src', entry.imageUrl);
        image.style.width = '100%';
        image.style.height = '100%';
        control.append(image);
      }
    });
    domClasses(html).add('open');

    this._current = {
      target,
      entries,
      pad,
    };
    this._eventBus.fire('contextPad.open', { current: this._current });
  }
  arrowOpen(target: any) {
    const arrow = this.getArrow(target);
    const entries = this.getEntries(target);
    const html = arrow.html;

    const container = domify('<div class="rightArrow" id="rightArrow"></div>');
    html.append(container);
    domClasses(html).add('open');
    this._current = {
      target,
      entries,
      pad: arrow,
    };
    this._eventBus.fire('contextPad.open', { current: this._current });
  }
  getArrow(target: any) {
    if (this.isOpen()) {
      return this._current.pad;
    }
    // eslint-disable-next-line unicorn/no-this-assignment, @typescript-eslint/no-this-alias
    const self = this;
    const overlays = this._overlays;
    const html = domify('<div class="ymArrow"></div>');
    const position = this._getPosition(target);
    domDelegate.bind(html, entrySelector, 'click', event => {
      self.trigger('click', event);
    });
    const newPosition = {
      position: {
        top: position.position.top + target.height / 2,
        left: position.position.left,
      },
    };

    const overlaysConfig = assign({ html }, this._overlaysConfig, newPosition);
    // eslint-disable-next-line @typescript-eslint/no-unused-vars
    const overlaysConfig1 = assign({ html }, this._overlaysConfig, position);

    domDelegate.bind(html, '.rightArrow', 'click', event => {
      self._updateAndOpen(target);
      self.trigger('click', event);
    });

    domDelegate.bind(html, entrySelector, 'dragstart', event => {
      self.trigger('dragstart', event);
    });

    // stop propagation of mouse events
    domEvent.bind(html, 'mousedown', (event: any) => {
      event.stopPropagation();
    });
    const activeRootElement = this._canvas.getRootElement();
    this._overlayId = overlays.add(activeRootElement, 'context-pad', overlaysConfig);
    const arrow = overlays.get(this._overlayId);
    this._eventBus.fire('contextPad.create', { target, pad: arrow });

    return arrow;
  }
  getPad(target: any) {
    if (this.isOpen()) return this._current.pad;
    // eslint-disable-next-line unicorn/no-this-assignment, @typescript-eslint/no-this-alias
    const self = this;
    const overlays = this._overlays;
    const html = domify('<div class="djs-context-pad"></div>');
    const position = this._getPosition(target);
    const overlaysConfig = assign(
      {
        html,
      },
      this._overlaysConfig,
      position,
    );

    domDelegate.bind(html, entrySelector, 'click', event => {
      self.trigger('click', event);
    });

    domDelegate.bind(html, entrySelector, 'dragstart', event => {
      self.trigger('dragstart', event);
    });

    // stop propagation of mouse events
    domEvent.bind(html, 'mousedown', (event: any) => {
      event.stopPropagation();
    });

    const activeRootElement = this._canvas.getRootElement();

    this._overlayId = overlays?.add(activeRootElement, 'context-pad', overlaysConfig);

    const pad = overlays.get(this._overlayId);

    this._eventBus.fire('contextPad.create', {
      target,
      pad,
    });

    return pad;
  }
  isShown() {
    return this.isOpen();
  }
  // 打开节点右侧面板
  open(target: any, force: any) {
    if (target.type === bpmnLabel || target.type === bpmnGroup) return;
    if (!force && this.isOpen(target)) return;
    this.close();
    this._updateAndOpen(target);
  }
}
YmContextPad.$inject = ['canvas', 'config.contextPad', 'eventBus', 'overlays'];
export default YmContextPad;

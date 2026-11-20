const AlignElementContextPad = (contextPadProvider: any, element: any) => {
  const type = element.type;
  const { _alignElements: alignElements, _translate: translate, _popupMenu: popupMenu, _rules: rules } = contextPadProvider;

  return defaultContextPad();

  function defaultContextPad() {
    return [];
    // assign({
    //   'align-elements': {
    //     group: 'align-elements',
    //     title: '对齐方式',
    //     action: {
    //       click: function (event: any, elements: any) {
    //         var position = getMenuPosition(elements);

    //         // 展开对齐标签中包含的内容
    //         contextPadProvider._popupMenu.open(elements, 'align-elements', position);
    //       },
    //     },
    //   },
    // });
  }

  function getMenuPosition(elements: any) {
    const Y_OFFSET = 5;
    const diagramContainer = contextPadProvider._canvas.getContainer();
    const pad = contextPadProvider._contextPad.getPad(elements).html;
    const diagramRect = diagramContainer.getBoundingClientRect();
    const padRect = pad.getBoundingClientRect();
    const top = padRect.top - diagramRect.top;
    const left = padRect.left - diagramRect.left;
    const pos = {
      x: left,
      y: top + padRect.height + Y_OFFSET,
    };

    return pos;
  }
};

export default AlignElementContextPad;

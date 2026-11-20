/** 遍历表单设计字段树 */
export function walkFormFields(fields: any[] | undefined, visitor: (field: any) => void) {
  const walk = (list: any[] | undefined) => {
    for (const cur of list || []) {
      visitor(cur);
      const conf = cur?.__config__ || {};
      if (conf.children?.length) walk(conf.children);
      if (cur.children?.length) walk(cur.children);
    }
  };
  walk(fields);
}

/** 表单字段 id / vModel -> 字段配置 */
export function getFormFieldMap(fields: any[] | undefined) {
  const map = new Map<string, any>();
  walkFormFields(fields, (field) => {
    if (field?.id) map.set(field.id, field);
    if (field?.__vModel__) map.set(field.__vModel__, field);
  });
  return map;
}

/** 列表列配置同步下拉选项（含颜色） */
export function mergeSelectColumnOptions(column: any, formFieldMap: Map<string, any>) {
  if (!['checkbox', 'radio', 'select'].includes(column.kingcmaioaKey)) return column;
  const formField = formFieldMap.get(column.prop);
  const formOptions = formField?.options;
  const colHasColor = (column.options || []).some((opt: any) => opt?.bgColor || opt?.color);
  const formHasColor = (formOptions || []).some((opt: any) => opt?.bgColor || opt?.color);
  if (formOptions?.length && (formHasColor || !colHasColor || !column.options?.length)) {
    column.options = formOptions;
  }
  return column;
}

/** 列表列配置同步进度条样式（颜色等） */
export function mergeSliderColumnProps(column: any, formFieldMap: Map<string, any>) {
  if (column.kingcmaioaKey !== 'slider') return column;
  const formField = formFieldMap.get(column.prop);
  if (!formField) return column;
  column.activeColor = formField.activeColor ?? column.activeColor;
  column.trackColor = formField.trackColor ?? column.trackColor;
  column.textColor = formField.textColor ?? column.textColor;
  if (formField.showPercent !== undefined) column.showPercent = formField.showPercent;
  if (formField.barHeight !== undefined) column.barHeight = formField.barHeight;
  column.min = formField.min ?? column.min;
  column.max = formField.max ?? column.max;
  column.step = formField.step ?? column.step;
  return column;
}

/** 列表列配置同步表单设计中的控件属性 */
export function mergeColumnFormProps(column: any, formFieldMap: Map<string, any>) {
  mergeSelectColumnOptions(column, formFieldMap);
  mergeSliderColumnProps(column, formFieldMap);
  return column;
}

class YmBusinessData {
  data: any = { layout: { value: 'horizontal' } };

  getValue(elementId: string = '', key: string = '') {
    if (elementId && key) return (this.data[elementId] && this.data[elementId][key]) || '';
    if (elementId && !key) return this.data[elementId] || '';
    return this.data || {};
  }

  // 设置业务属性参数
  setValue(elementId: string, value: any) {
    this.data[elementId] = this.data[elementId] ? { ...this.data[elementId], ...value } : { ...value };
  }
}

export default YmBusinessData;

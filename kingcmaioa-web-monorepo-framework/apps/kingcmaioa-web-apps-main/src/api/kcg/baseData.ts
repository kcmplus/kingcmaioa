import { defHttp } from '#/api/request';

const TypePrefix = '/api/example/KcgBaseType';
const DataPrefix = '/api/example/KcgBaseData';

export function getBaseTypeList() {
  return defHttp.get({ url: TypePrefix });
}

export function getBaseTypeInfo(id: string) {
  return defHttp.get({ url: `${TypePrefix}/${id}` });
}

export function createBaseType(data: Recordable) {
  return defHttp.post({ url: TypePrefix, data });
}

export function updateBaseType(data: Recordable) {
  return defHttp.put({ url: `${TypePrefix}/${data.id}`, data });
}

export function delBaseType(id: string) {
  return defHttp.delete({ url: `${TypePrefix}/${id}` });
}

export function getBaseDataList(typeId: string, params?: Recordable) {
  return defHttp.get({ url: `${DataPrefix}/${typeId}`, params });
}

export function getBaseDataInfo(id: string) {
  return defHttp.get({ url: `${DataPrefix}/${id}/Info` });
}

export function createBaseData(data: Recordable) {
  return defHttp.post({ url: DataPrefix, data });
}

export function updateBaseData(data: Recordable) {
  return defHttp.put({ url: `${DataPrefix}/${data.id}`, data });
}

export function delBaseData(id: string) {
  return defHttp.delete({ url: `${DataPrefix}/${id}` });
}

/** 商品中心等业务页按下拉编码取选项 */
export function getDictSelectorByCode(typeCode: string) {
  return defHttp.get({ url: `${DataPrefix}/Selector/ByCode/${typeCode}` });
}

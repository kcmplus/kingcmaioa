import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/system/DataBase',
  RelationPrefix = '/api/system/DataTypeRelation',
}

// 获取数据库列表
export function getDataBaseList() {
  return defHttp.get({ url: Api.Prefix });
}
// 新建数据库
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改数据库
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取数据库
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除数据库
export function delDataBase(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}

// 获取数据库关联列表
export function getDataTypeRelationList(data) {
  return defHttp.get({ url: Api.RelationPrefix, data });
}
// 新建数据库关联
export function createDataTypeRelation(data) {
  return defHttp.post({ url: Api.RelationPrefix, data });
}
// 修改数据库关联
export function updateDataTypeRelation(data) {
  return defHttp.put({ url: `${Api.RelationPrefix}/${data.id}`, data });
}
// 获取数据库关联
export function getDataTypeRelationInfo(id) {
  return defHttp.get({ url: `${Api.RelationPrefix}/${id}` });
}
// 删除数据库关联
export function delDataTypeRelation(id) {
  return defHttp.delete({ url: `${Api.RelationPrefix}/${id}` });
}

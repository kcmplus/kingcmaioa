import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/system/BusinessCategory',
}

// 获取业务类别列表
export function getCategoryList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 新增业务类别
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改业务类别
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 删除业务类别
export function delCategory(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 获取业务类别详情
export function getCategoryInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 获取业务类别树 ==>1 一级分类 2 二级分类 3 三级分类
export function getCategoryTree(type = 3) {
  return defHttp.get({ url: `${Api.Prefix}/treeList?type=${type}` });
}
// 根据业务类别父级id获取二级分类列表
export function getCategorySelector(parentId) {
  return defHttp.get({ url: `${Api.Prefix}/selector?parentId=${parentId}` });
}

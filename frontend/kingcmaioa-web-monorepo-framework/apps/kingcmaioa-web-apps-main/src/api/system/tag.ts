import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/system/Tag',
}

// 获取标签列表
export function getTagList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 获取标签详情
export function getTagInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 新增标签
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改标签
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 删除标签
export function delTag(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 导出标签
export function exportTag(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}/Actions/Export` });
}
// 根据code获取标签下拉框
export function getTagSelector(encode?) {
  return defHttp.get({ url: `${Api.Prefix}/selector?enCode=${encode || ''}` });
}

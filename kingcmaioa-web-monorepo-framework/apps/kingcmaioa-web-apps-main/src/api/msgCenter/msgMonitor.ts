import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/message/Monitor',
}

// 获取消息监控列表
export function getMsgMonitorList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 获取详情
export function getInfo(id: string) {
  return defHttp.get({ url: `${Api.Prefix}/detail/${id}` });
}
// 批量删除
export function delMsgMonitor(data) {
  return defHttp.delete({ url: `${Api.Prefix}/batchRemove`, data });
}
// 一键清空
export function emptyMsgMonitor() {
  return defHttp.delete({ url: `${Api.Prefix}/empty` });
}
// 发送记录
export function getSendRecordList(data) {
  return defHttp.get({ url: `${Api.Prefix}/${data.id}/RecordList`, data });
}
// 消息审计
export function getMsgAuditList(day) {
  return defHttp.get({ url: `${Api.Prefix}/Info?day=${day}` });
}
// 重试
export function retry(id) {
  return defHttp.post({ url: `${Api.Prefix}/${id}/Retry` });
}

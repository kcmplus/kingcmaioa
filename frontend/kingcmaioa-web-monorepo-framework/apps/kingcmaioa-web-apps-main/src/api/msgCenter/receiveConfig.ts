import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/message/Receive',
}

// 获取接收配置列表
export function getReceiveList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}

// 保存接收配置
export function saveReceive(data) {
  return defHttp.post({ url: `${Api.Prefix}`, data });
}

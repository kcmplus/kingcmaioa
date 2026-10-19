import request from '@/utils/request'


// 获取应用列表
export function getSystemList(data) {
	return request({
		url: '/api/system/System/userAuthList',
		method: 'get',
		data,
		options: {
			load: true
		}
	})
}
// 获取标签列表
export function getTagList(enCode) {
	return request({
		url: '/api/system/Tag/selector?enCode=' + enCode,
		method: 'get',
		options: {
			load: false
		}
	})
}

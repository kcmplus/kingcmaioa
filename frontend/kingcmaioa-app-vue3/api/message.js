import request from '@/utils/request'

// 获取IM对话列表
export function getIMReply(data) {
	return request({
		url: '/api/message/imreply',
		method: 'Get',
		options: {
			load: true
		},
		data
	})
}
//获取消息列表
export function getMessageList(data) {
	return request({
		url: '/api/message',
		data,
		options: {
			load: false
		}
	})
}
//获取消息列表
export function getUnReadMsgNum(data) {
	return request({
		url: '/api/message/getUnReadMsgNum',
		data,
		options: {
			load: false
		}
	})
}
// 全部已读
export function MessageAllRead(data) {
	return request({
		url: '/api/message/Actions/ReadAll',
		method: 'POST',
		data
	})
}
//消息详情
export function getMessageDetail(id) {
	return request({
		url: `/api/message/ReadInfo/${id}`,
		method: 'get'
	})
}
// 判断是否有查看消息详情权限(消息通知用)
export function checkInfo(taskOperatorId, opType) {
	return request({
		url: `/api/workflow/operator/${taskOperatorId}/Info?opType=${opType}`,
		method: 'get'
	})
}
// 删除会话列表
export function relocation(id) {
	return request({
		url: `/api/message/imreply/relocation/${id}`,
		method: 'delete'
	})
}
// 获取组织下拉框列表
export function getOrgAndPosSelector(data) {
	return request({
		url: '/api/permission/Organize/AsyncPosList',
		method: 'get',
		data,
		options: {
			load: false
		}
	})
}
// 业务类别
export function BusinessCategory() {
	return request({
		url: '/api/system/BusinessCategory',
		method: 'get'
	})
}
//
export function confirmReceipt(id) {
	return request({
		url: `/api/message/Reply/${id}`,
		method: 'post',
		options: {
			load: false
		}
	})
}

export function getMsgTabs(id) {
	return request({
		url: `/api/system/BusinessCategory/treeList?type=${id}`,
		method: 'get',
		options: {
			load: false
		}
	})
}

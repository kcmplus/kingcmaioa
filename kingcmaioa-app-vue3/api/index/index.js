import request from '@/utils/request'
export function getHomeData(id) {
	return request({
		url: `/api/system/HomeData/app`,
		method: 'get',
		options: {
			load: false
		}
	})
}

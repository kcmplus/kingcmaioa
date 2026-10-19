import request from '@/utils/request'

const Prefix = '/api/example/KcgProduct'

export function getList(data, options) {
	return request({
		url: `${Prefix}/getList`,
		method: 'post',
		data,
		options
	})
}

export function getInfo(id) {
	return request({
		url: `${Prefix}/${id}`,
		method: 'get'
	})
}

export function create(data) {
	return request({
		url: Prefix,
		method: 'post',
		data
	})
}

export function update(data) {
	return request({
		url: `${Prefix}/${data.id}`,
		method: 'put',
		data
	})
}

export function del(id) {
	return request({
		url: `${Prefix}/${id}`,
		method: 'DELETE'
	})
}

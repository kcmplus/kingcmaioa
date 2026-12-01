import define from './define'
import {
	useLocale
} from '@/locale/useLocale';

const {
	getBackLocale
} = useLocale();
const host = define.baseURL
const defaultOpt = {
	load: true
}

// 示例
// async xxxx(code) {
//   var res = await this.request({
// 		url: '/api/System/DictionaryData/All',
// 		method: 'GET',
// 		data,
// 		options: {
// 			load: false
// 		}
// 	})
//   if (!res) return
//   console.log(res)
// }

function request(config) {
	config.options = Object.assign({}, defaultOpt, config.options)
	const token = uni.getStorageSync('token') || ''
	const systemCode = uni.getStorageSync('systemCode') || ''
	const locale = getBackLocale()
	let header = {
		"App-Code": systemCode,
		"Content-Type": "application/json;charset=UTF-8",
		"Kingcmaioa-Origin": "app",
		"Vue-Version": "3",
		"Accept-Language": locale,
		...config.header
	}
	header['App-Code'] = encodeURIComponent(header['App-Code'])
	if (token) header['Authorization'] = token
	let url = config.url.indexOf('http') > -1 ? config.url : host + config.url

	if (config.options.load) {
		uni.showLoading({
			title: config.options.loadText || '正在加载',
			mask: true
		})
	}

	return new Promise((resolve, reject) => {
		uni.request({
			url: url,
			data: config.data || {},
			method: config.method || 'GET',
			header: header,
			timeout: define.timeout,
			success: res => {
				if (res.statusCode === 200) {
					if (res.data.code == 200) {
						resolve(res.data)
					} else {
						ajaxError(res.data)
						reject(res.data.msg)
					}
				} else {
					ajaxError(res.data)
					reject(res.errMsg)
				}
				if (config.options.load) {
					uni.hideLoading();
				}
			},
			fail: err => {
				uni.showToast({
					title: '连接服务器失败',
					icon: 'none',
				})
				setTimeout(function() {
					uni.hideLoading();
				}, 2000);
				reject(err)
			}
		})
	})
}

function ajaxError(data) {
	uni.showToast({
		title: data.msg || '请求出错，请重试',
		icon: 'none',
		complete() {
			if (data.code === 600 || data.code === 601 || data.code === 602) {
				setTimeout(() => {
					uni.removeStorageSync('token')
					uni.removeStorageSync('cid')
					uni.removeStorageSync('userInfo')
					uni.removeStorageSync('permissionList')
					uni.removeStorageSync('sysVersion')
					uni.removeStorageSync('dynamicModelExtra')
					uni.reLaunch({
						url: '/pages/login/index'
					})
				}, 1500)
			}
		}
	})
}

export default request

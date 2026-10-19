/* process.env.NODE_ENV设置生产环境模式 */
/* H5、安卓应用、iOS应用、鸿蒙应用接口相关配置*/
// #ifndef MP
const baseURL = process.env.NODE_ENV === "production" ? "" : "http://localhost:30000"
const webSocketUrl = process.env.NODE_ENV === "production" ? "/websocket" :
	"ws://localhost:30000/api/message/websocket"
const report = process.env.NODE_ENV === 'production' ? '/Report' : 'http://localhost:8200'
const pcURL = process.env.NODE_ENV === 'production' ? '' : 'http://localhost:3000'
// #endif

/* 微信小程序接口相关配置 */
// #ifdef MP
const baseURL = "http://localhost:30000"
const webSocketUrl = "ws://localhost:30000/api/message/websocket"
const report = 'http://localhost:8200'
const pcURL = 'http://localhost:3000'
// #endif

const define = {
	copyright: "Copyright @ 2026 高玥贸易有限公司版权所有",
	sysVersion: "V7.0",
	baseURL, // 接口前缀
	report,
	pcURL,
	webSocketUrl,
	comUploadUrl: baseURL + '/api/file/Uploader/',
	timeout: 1000000,
	aMapWebKey: '',
	cipherKey: 'EY8WePvjM5GGwQzn', // 加密key
}
export default define

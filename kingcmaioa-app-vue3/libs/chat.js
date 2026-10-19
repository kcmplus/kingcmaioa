import define from '@/utils/define'
import kingcmaioa from '@/utils/kingcmaioa'
import {
	useChatStoreWithOut
} from '@/store/modules/chat'
import {
	useUserStore
} from '@/store/modules/user'

const chatStore = useChatStoreWithOut()
const userStore = useUserStore()

/**
 * 支付宝小程序 uni.connectSocket 可能不返回 socketTask，或者只支持单实例。
 * 使用全局监听并确保只绑定一次，避免重复处理消息。
 */
let socketTask = null
let isConnecting = false // 防止重复连接
let globalEventsBound = false // 防止全局事件重复绑定

const Socket = {
	conTime: 0,

	initSocket() {
		if (isConnecting) return;
		isConnecting = true;
		//#ifdef MP-ALIPAY
		this.close();
		// 确保全局事件只绑定一次（支付宝小程序使用全局监听）
		if (!globalEventsBound) {
			this.bindGlobalEvents();
			globalEventsBound = true;
		}
		// #endif

		try {
			const token = uni.getStorageSync('token') || ''
			const sys = uni.getStorageSync('systemInfo') || ''
			const userInfo = uni.getStorageSync('userInfo') || {}

			// 1. 创建连接
			const task = uni.connectSocket({
				url: define.webSocketUrl + '/' + encodeURIComponent(token),
				// #ifdef APP
				header: {
					'User-Agent': sys
				},
				// #endif
				success: () => {
					console.log('WebSocket 连接发起成功');
				},
				fail: (err) => {
					console.error('WebSocket 连接发起失败', err);
					isConnecting = false;
				}
			});

			/**
			 * 兼容性处理：
			 * 在支付宝小程序中，uni.connectSocket 可能返回 undefined。
			 * 如果返回 undefined，则需要通过 uni.onSocketOpen 等全局方法来监听。
			 */
			if (task) {
				socketTask = task;
				this.bindTaskEvents();
			} else {
				// 支付宝小程序兼容逻辑：全局事件已在上面绑定，此处无需额外操作
				// 但需要将 socketTask 置为 null，以便 sendMsg 中使用全局发送
				socketTask = null;
			}

			// 无论是否支持 task，都尝试同步到 store（如果 task 为空，store 里的 socket 也会是空，后续调用需注意）
			setTimeout(() => chatStore.setSocket(socketTask), 0)

		} catch (e) {
			console.error('Socket 初始化异常:', e);
			isConnecting = false;
		}
	},

	// 绑定 Task 实例事件（标准 uni-app 流程）
	bindTaskEvents() {
		if (!socketTask) return;

		socketTask.onOpen(() => {
			this.onOpenSuccess();
		});

		socketTask.onMessage((res) => {
			this.handleMessage(res.data);
		});

		socketTask.onClose(() => {
			this.onCloseHandle();
		});

		socketTask.onError((err) => {
			this.onErrorHandle(err);
		});
	},

	// 绑定全局事件（支付宝小程序等不支持 Task 的环境），只应被调用一次
	bindGlobalEvents() {
		uni.onSocketOpen(() => {
			this.onOpenSuccess();
		});

		uni.onSocketMessage((res) => {
			this.handleMessage(res.data);
		});

		uni.onSocketClose(() => {
			this.onCloseHandle();
		});

		uni.onSocketError((err) => {
			this.onErrorHandle(err);
		});
	},

	onOpenSuccess() {
		isConnecting = false;
		this.conTime = 0;
		const userInfo = uni.getStorageSync('userInfo') || {};
		const token = uni.getStorageSync('token') || '';
		const msg = JSON.stringify({
			method: "OnConnection",
			token,
			mobileDevice: true,
			systemId: userInfo.appSystemId
		});
		this.sendMsg(msg);
	},

	onCloseHandle() {
		isConnecting = false;
		socketTask = null;
		chatStore.setSocket(null);
		// 注意：不要重置 globalEventsBound，否则下次 initSocket 会再次绑定全局事件
	},

	onErrorHandle(err) {
		isConnecting = false;
		socketTask = null;
		chatStore.setSocket(null);

		setTimeout(() => {
			this.conTime += 1;
			if (this.conTime <= 10) {
				if (this.conTime >= 3) {
					uni.showToast({
						title: `IM通讯正在连接: 第${this.conTime}次`,
						icon: 'none'
					});
				}
				this.reConnect();
			} else {
				uni.showToast({
					title: 'IM通讯连接失败，请联系管理员',
					icon: 'none'
				});
			}
		}, 1000);
	},

	handleMessage(dataStr) {
		try {
			const data = JSON.parse(dataStr);
			let options = {
				cover: false,
				sound: 'system',
				title: data.title
			};

			switch (data.method) {
				case "initMessage":
					const msgInfo = {
						messageText: data.messageDefaultText || '暂无数据',
						messageCount: Math.max(0, (data.unreadMessageCount || 0) + (data
							.unreadSystemMessageCount || 0) + (data.unreadScheduleCount || 0)),
						messageDate: data.messageDefaultTime || 0,
					};
					let badgeNum = data.unreadTotalCount || 0;
					if (data.unreadNums) {
						data.unreadNums.forEach(item => {
							badgeNum += (item.unreadNum || 0);
						});
					}
					chatStore.setBadgeNum(badgeNum);
					chatStore.setMsgInfo(msgInfo);
					break;
				case "sendMessage":
					chatStore.sendMessage(data);
					break;
				case "receiveMessage":
					// #ifdef APP
					plus.push.createMessage('你有一条聊天消息', {
						...data,
						messageType: 100
					}, options);
					// #endif
					chatStore.receiveMessage(data);
					break;
				case "messageList":
					chatStore.getMessageList(data);
					break;
				case "updateReadMsg":
					chatStore.updateReadMsg(data);
					break;
				case "messagePush":
					// #ifdef APP
					this.handleAppPush(data, options);
					// #endif
					chatStore.messagePush(data);
					break;
				case "closeSocket":
					this.close();
					break;
				case "logout":
					this.handleLogout(data);
					break;
				case "refresh":
					this.handleRefresh();
					break;
			}
		} catch (e) {
			console.error('解析消息失败:', e);
		}
	},
	handleRefresh() {
		uni.showToast({
			title: '您的权限发生变更，正在刷新界面!',
			icon: 'none',
			complete: () => {
				setTimeout(() => {
					setTimeout(() => {
						uni.reLaunch({
							url: '/pages/index/index'
						})
					}, 500)
				}, 1000)
			}
		})
	},
	handleAppPush(data, options) {
		let content = "公告";
		if (data.enCode === "app") {
			content = '应用';
		} else if (data.enCode === "flow") {
			content = '流程';
		} else if (data.enCode === "sys") {
			content = '系统';
		} else if (data.enCode === "announce") {
			content = '公告';
		} else {
			content = '其他';
		}
		uniCloud.callFunction({
			name: 'kingcmaioaPush',
			data: {
				"push_clientid": uni.getStorageSync('push_clientid'),
				"title": data.title,
				"content": `你有一条${content}消息`,
				"payload": {
					data,
					options
				}
			}
		});
	},

	handleLogout(data) {
		uni.showToast({
			title: data.msg || '登录已过期',
			icon: 'none',
			complete: () => {
				setTimeout(() => {
					userStore.resetToken();
					this.close();
					uni.reLaunch({
						url: '/pages/login/index'
					});
				}, 1500);
			}
		});
	},

	sendMsg(data) {
		if (socketTask) {
			socketTask.send({
				data,
				fail: () => {
					console.error('Task 发送失败，尝试重连');
					this.reConnect();
				}
			});
		} else {
			// 支付宝兼容：使用全局发送
			uni.sendSocketMessage({
				data,
				fail: () => {
					console.error('全局发送失败，尝试重连');
					this.reConnect();
				}
			});
		}
	},

	reConnect() {
		this.initSocket();
	},

	close() {
		if (socketTask) {
			socketTask.close();
		} else {
			uni.closeSocket();
		}
		this.onCloseHandle();
	}
};

export default Socket;

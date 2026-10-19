<template>
	<view class="index_v">
		<uni-nav-bar :fixed="true" background-color="#fFF" :border="false" status-bar :title="barTitle" height="44px"
			@clickLeft="openPoup">
			<!-- #ifdef MP-ALIPAY -->
			<template #left>
				<view v-if="isSaas" style="margin-left: 80rpx;font-size: 36rpx;"
					class="icon-ym icon-ym-route-enterprise"></view>
			</template>
			<!-- #endif -->
			<!-- #ifndef MP-ALIPAY -->
			<template #left>
				<view v-if="isSaas" class="icon-ym icon-ym-route-enterprise"></view>
			</template>
			<!-- #endif -->
		</uni-nav-bar>
		<view class="notice-warp">
			<view class="head-tabs u-flex">
				<view class="head-tabs-item" @click="openPage('/pages/workFlow/flowTodo/index','approve')">
					<text class="icon-ym icon-ym-flowTodo-app u-m-r-4 icon-style" />
					<text class="u-font-24 head-tabs-name">审批中心</text>
					<u-badge type="error" :count="count" :absolute="true" :offset="offset" />
				</view>
				<view class="head-tabs-item" @click="openPage('/pages/workFlow/entrustAgent/index','entrust')">
					<text class="icon-ym icon-ym-flowDone-app u-m-r-4 icon-style" />
					<text class="u-font-24 head-tabs-name">委托代理</text>
				</view>
				<view class="head-tabs-item" @click="openPage('/pages/workFlow/schedule/index','schedule')">
					<text class="icon-ym icon-ym-flowDone-app u-m-r-4 icon-style" />
					<text class="u-font-24 head-tabs-name">日程</text>
				</view>
				<view class="head-tabs-item" @click="openPage('/pages/workFlow/document/index','document')">
					<text class="icon-ym icon-ym-flowCopy-app u-m-r-4 icon-style" />
					<text class="u-font-24 head-tabs-name">文件</text>
				</view>
			</view>
		</view>
		<view class="index_content">
			<CommonPane :flowList="homeData.favoritesFlowList || []" :menuList="homeData.favoritesMenuList || []"
				type="collect" @launch="launch" v-if="homeData.favoritesEnable" @openPage="openPage" @addApp="addApp"
				:showAdd="true" :flowEnabled="homeData.flowEnabled" />

			<CommonPane title="最近使用" :flowList="homeData.latelyUseFlowList || []" type="use"
				:menuList="homeData.latelyUseMenuList || []" @launch="launch" v-if="homeData.latelyUseEnable"
				@openPage="openPage" :flowEnabled="homeData.flowEnabled" />

			<CommonPane title="最近常用" :flowList="homeData.commonUseFlowList || []" type="common"
				:menuList="homeData.commonUseMenuList || []" @launch="launch" v-if="homeData.commonUseEnable"
				@openPage="openPage" :flowEnabled="homeData.flowEnabled" />
		</view>
		<CompanyListPopup ref="CompanyListPopup" :list="saasList" @jump="jump" @selectSaas="selectSaas">
		</CompanyListPopup>
		<PasswordPopup @submit="dataFormSubmit" :passwordShow="passwordShow" :formData="baseForm"></PasswordPopup>
	</view>
</template>
<script>
	import {
		getFlowTodoCount
	} from "@/api/workFlow/flowEngine";
	import {
		getHomeData
	} from "@/api/index/index";
	import {
		useUserStore
	} from '@/store/modules/user'
	import {
		useChatStore
	} from '@/store/modules/chat'
	import {
		updatePassword,
		updatePasswordMessage,
		getCurrentSaaslist,
		loginSaas
	} from '@/api/common.js'
	import chat from '@/libs/chat'
	import CommonPane from '@/components/CommonPane'
	import PasswordPopup from './components/PasswordPopup'
	import CompanyListPopup from './components/CompanyListPopup'
	import IndexMixin from "@/pages/index/mixin.js";
	const chatStore = useChatStore()
	export default {
		mixins: [IndexMixin],
		components: {
			CommonPane,
			PasswordPopup,
			CompanyListPopup
		},
		data() {
			return {
				homeData: [],
				count: 0,
				offset: [20, -10],
				menuList: [],
				passwordShow: false,
				baseForm: {
					passwordStrengthLimit: 0,
					passwordLengthMin: false,
					passwordLengthMinNumber: 0,
					containsNumbers: false,
					includeLowercaseLetters: false,
					includeUppercaseLetters: false,
					containsCharacters: false,
					mandatoryModificationOfInitialPassword: 0,
				},
				userInfo: {},
				saasList: [],
				barTitle: '',
				isSaas: false
			};
		},
		onLoad() {
			const chatStore = useChatStore()
			if (!chatStore.getSocket) chat && chat.initSocket()
			const userStore = useUserStore()
			userStore.getCurrentUser().then(() => {
				this.getSystemName()
			}).catch(() => {
				setTimeout(() => {
					userStore.resetToken()
					setTimeout(() => {
						uni.reLaunch({
							url: '/pages/login/index'
						})
					}, 500)
				}, 1000)
			})
		},
		onShow(e) {
			this.init()
		},
		methods: {
			init() {
				this.isSaas = uni.getStorageSync('userInfo')?.isSaas || false
				this.getHomeData()
				this.getFlowCount()
				this.getSystemConfig()
			},
			getCurrentSaaslist() {
				getCurrentSaaslist().then(res => {
					this.saasList = res.data || []
				})
			},
			selectSaas(item) {
				if (item.currentTenant) return
				this.login(item)
			},
			login(item) {
				let parameter = {
					account: item.account,
					tenantId: item.tenantId
				}
				const token = uni.getStorageSync("token");
				loginSaas(parameter, token).then(res => {
					let token = res.data.token
					const userStore = useUserStore()
					userStore.setToken(token)
					this.$nextTick(() => {
						userStore.getCurrentUser().then(res => {
							uni.reLaunch({
								url: '/pages/index/index'
							});
						}).catch((err) => {})
					})
				})
			},
			jump() {
				this.$nextTick(() => {
					this.$refs.CompanyListPopup.$refs.popup.close()
				})
				uni.navigateTo({
					url: '/pages/apply/join/index'
				})
			},
			openPoup() {
				if (!this.isSaas) return
				this.getCurrentSaaslist()
				this.$nextTick(() => {
					this.$refs.CompanyListPopup.$refs.popup.open('top')
				})
			},
			// 获取系统配置
			getSystemConfig() {
				updatePasswordMessage();
				this.userInfo = uni.getStorageSync('userInfo') || {}
				const config = uni.getStorageSync('sysConfigInfo') || {};
				this.$nextTick(() => {
					this.baseForm.passwordStrengthLimit = config.passwordStrengthLimit
					this.baseForm.passwordLengthMin = config.passwordLengthMin
					this.baseForm.passwordLengthMinNumber = config.passwordLengthMinNumber
					this.baseForm.containsNumbers = config.containsNumbers
					this.baseForm.includeLowercaseLetters = config.includeLowercaseLetters
					this.baseForm.containsCharacters = config.containsCharacters
					this.baseForm.mandatoryModificationOfInitialPassword = config
						.mandatoryModificationOfInitialPassword
					if (this.userInfo.changePasswordDate == null && config
						.mandatoryModificationOfInitialPassword == 1)
						this.passwordShow = true;
				})
			},
			dataFormSubmit(query) {
				updatePassword(query).then((res) => {
					const userStore = useUserStore()
					userStore.logout().then(() => {
						uni.reLaunch({
							url: "/pages/login/index",
						});
					});
				})
			},
			//获取并设置应用名称
			getSystemName() {
				const userInfo = uni.getStorageSync("userInfo");
				this.menuList = uni.getStorageSync("menuList");
				this.barTitle = userInfo.systemName
			},
			launch(item) {
				if (item.tabType == 'flow') return this.JumpFlow(item)
				if (item.tabType == 'menu') return this.JumpApply(item)
			},

			handleProperty(list) {
				const loop = (par) => {
					par.map(o => {
						if (o?.propertyJson) {
							let propertyJson = JSON.parse(o.propertyJson);
							this.$set(o, "iconBackground", propertyJson.iconBackgroundColor || "");
							this.$set(o, "moduleId", propertyJson.moduleId || "");
						}
						if (o?.children && o?.children?.length) loop(o.children)
					})
				}
				loop(list)
			},
			JumpFlow(item) {
				const config = {
					id: "",
					flowId: item.id,
					opType: "-1",
					isFlow: 1
				};
				uni.navigateTo({
					url: "/pages/workFlow/flowBefore/index?config=" +
						this.kingcmaioa.base64.encode(JSON.stringify(config))
				});
			},
			//获取审批中心待办条数
			getFlowCount() {
				getFlowTodoCount().then((res) => {
					this.count = res.data.flowTodo || 0;
				})
			},
			getHomeData() {
				if (!this.homeData.length) {
					uni.showLoading({
						title: "加载中",
						mask: true
					})
				}
				getHomeData().then((res) => {
					for (let i = 0; i < res.data.length; i++) {
						const e = res.data[i];
						this.homeData[`${e.code}Enable`] = e.enable;
						this.homeData['flowEnabled'] = e.flowEnabled
						this.handleProperty(e.appList)
						if (['commonUse', 'favorites', 'latelyUse'].includes(e.code)) {
							this.homeData[`${e.code}MenuList`] = e.appList || [];
							this.homeData[`${e.code}FlowList`] = e.flowList || [];
						}
					}
					uni.hideLoading();
				}).catch(() => {
					uni.hideLoading();
				});
			},
			//更多按钮
			openPage(path, type) {
				if (type === 'approve') {
					let workFlowList = this.menuList.filter(o => o.enCode === 'workFlow')
					if (!workFlowList[0]?.children?.length) return this.$u.toast('暂无权限')
				}
				if (!path) return;
				uni.navigateTo({
					url: path,
				});
			},
			//添加按钮
			addApp(path) {
				if (!path) return;
				uni.navigateTo({
					url: path,
				});
			},
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
		padding-bottom: 20rpx;
	}

	.index_v {
		.notice-warp {
			height: 120rpx;
		}

		.index_content {
			width: 100%;
			height: 100%;
			margin-top: 140rpx;
		}

		.head-tabs {
			background-color: #fff;
			width: 100%;
			height: 120rpx;
			justify-content: space-between;
			padding: 0 20rpx;

			.head-tabs-item {
				display: flex;
				justify-content: center;
				font-size: 28rpx;
				color: #303133;
				flex-shrink: 0;
				position: relative;
				align-items: center;
				height: 120rpx;

				.icon-style {
					font-size: 42rpx;
					color: #666666;
				}

				.head-tabs-name {
					color: #303133;
					font-family: PingFang SC;
					margin-left: 6rpx;
				}
			}
		}
	}
</style>

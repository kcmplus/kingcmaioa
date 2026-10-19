<template>
	<view class="my-v" v-if="loading">
		<view class="u-flex user-box">
			<view class="u-m-r-10">
				<u-avatar size="127" @click='openIamgeSelectPopup' :src='getAuthImgUrl(avatarSrc)'></u-avatar>
			</view>
			<view class="u-flex-1 f-right" @click="personalPage('/pages/my/personalData/index')">
				<view class="u-font-36 u-m-l-16">{{baseInfo.realName}}</view>
				<view class="u-m-l-10 u-p-10">
					<u-icon name="arrow-right" color="#969799" size="28"></u-icon>
				</view>
			</view>
		</view>
		<view class="u-m-t-20 my-group-box" v-for="(group, index) in cellGroups" :key="index">
			<view class="my-group-box-inner">
				<u-cell-group :border="false" class="cell-group">
					<view v-for="(item, idx) in group.items" :key="idx">
						<u-cell-item :title="$t(item.title)" @click="openPage(item.page, item.param)"
							:title-style="titleStyle" :border-bottom="item.borderBottom" v-if="getGroups(item)">
							<template #icon>
								<text :class="['icon-ym', item.icon, 'u-m-r-16', 'u-font-32', 'my-list']"
									:style="{ color: item.color }" />
							</template>
						</u-cell-item>
						<!-- #ifndef H5 -->
						<u-cell-item :title="$t(item.title)" @click="scanCode()" :title-style="titleStyle"
							:border-bottom="item.borderBottom" v-if="item.title=='app.my.scanCode'">
							<template #icon>
								<text :class="['icon-ym', item.icon, 'u-m-r-16', 'u-font-32', 'my-list']"
									:style="{ color: item.color }" />
							</template>
						</u-cell-item>
						<!-- #endif -->
					</view>
				</u-cell-group>
			</view>
		</view>
		<view class="u-p-t-20">
			<view class="logout-cell" hover-class="u-cell-hover" @click="logout">{{$t('app.my.logout')}}</view>
		</view>
		<ImageSelectPopup v-model="imageSelectShow" type="Avatar" :allow-clear="false" popup-title="更换头像"
			:selectedImage="avatarSrc" @confirm="handleAvatarConfirm" @close="imageSelectShow=false" />
	</view>
</template>
<script>
	import IndexMixin from './mixin.js'
	import {
		UpdateAvatar,
		UserSettingInfo,
		inviteUrl
	} from '@/api/common'
	import chat from '@/libs/chat.js'
	import {
		useUserStore
	} from '@/store/modules/user'
	import {
		useChatStore
	} from '@/store/modules/chat'
	import ImageSelectPopup from './components/ImageSelectPopup.vue';
	import kingcmaioa from '../../utils/kingcmaioa.js'

	export default {
		mixins: [IndexMixin],
		components: {
			ImageSelectPopup
		},
		data() {
			return {
				titleStyle: {
					color: '#606266'
				},
				avatarSrc: '',
				baseInfo: {},
				loading: false,
				standingSwitch: false,
				cellGroups: [{
						items: [{
								title: '企业信息',
								page: '/pages/my/enterprise/index',
								param: 'enterprise',
								icon: 'icon-ym-zuzhi',
								color: '#6071F5',
								borderBottom: true
							}, {
								title: 'app.my.organization',
								page: '/pages/my/organization/index',
								param: 'position',
								icon: 'icon-ym icon-ym-organize',
								color: '#26C6A1',
								borderBottom: true
							},
							{
								title: 'app.my.switchIdentity',
								page: '/pages/my/identity/index',
								param: 'standing',
								icon: 'icon-ym-position1',
								color: '#F4A02F',
								borderBottom: true
							},
							{
								title: 'app.my.changeSystem',
								page: '/pages/my/changeSystem/index',
								icon: 'icon-ym-header-sys-toggle',
								color: '#3686F2',
								borderBottom: false
							},
						],
					},
					{
						items: [{
								title: 'app.my.personalSetting',
								page: '/pages/my/personalSetting/index',
								icon: 'icon-ym-shezhi',
								color: '#F46E1B',
								borderBottom: true
							},
							{
								title: 'app.my.accountSecurity',
								page: '/pages/my/accountSecurity/index',
								icon: 'icon-ym-secure',
								color: '#26C6A1',
								borderBottom: true
							},
							{
								title: 'app.my.contacts',
								page: '/pages/my/contacts/index',
								icon: 'icon-ym-contacts',
								color: '#6071F5',
								borderBottom: true
							},
							{
								title: 'app.my.chat',
								page: '/pages/message/chat/index',
								icon: 'icon-ym-chat',
								color: '#4CBF2A',
								borderBottom: false
							},
						],
					},
					{
						items: [{
								title: 'app.my.scanCode',
								page: '',
								icon: 'icon-ym-scanCode1',
								color: '#F7AA41',
								borderBottom: true
							},
							{
								title: 'app.my.setting',
								page: '/pages/my/settings/index',
								icon: 'icon-ym-route-appMenu',
								color: '#5944FC',
								borderBottom: false
							},
						],
					},
				],
				imageSelectShow: false,
				isTenant: false
			}
		},
		computed: {
			getAuthImgUrl() {
				return kingcmaioa.getAuthImgUrl
			},
			token() {
				return uni.getStorageSync('token')
			},
			report() {
				return this.define.report
			}
		},
		onLoad() {
			const chatStore = useChatStore()
			if (!chatStore.getSocket) chat.initSocket()
		},
		onShow() {
			UserSettingInfo().then(res => {
				this.baseInfo = res.data || {}
				this.avatarSrc = this.baseInfo.avatar
				this.loading = true
			})
			uni.setNavigationBarTitle({
				title: "我的"
			})
			this.standingSwitch = uni.getStorageSync('sysConfigInfo')?.standingSwitch || 0;
		},
		methods: {
			getGroups(item) {
				if (item.title === 'app.my.scanCode') return false
				if (item.title === 'app.my.switchIdentity' && !this.standingSwitch) return false
				if (item.title === '企业信息' && !this.isTenant) return false
				return true
			},
			openIamgeSelectPopup() {
				this.imageSelectShow = true
			},
			handleAvatarConfirm(val) {
				UpdateAvatar(val).then(res => {
					this.$u.toast(res.msg)
					this.avatarSrc = val
				})
			},
			openPage(path, type) {
				if (!path) return
				let url = !!type ? path + '?majorType=' + type : path
				uni.navigateTo({
					url: url
				})
			},
			personalPage(path) {
				if (!path) return;
				const neededFields = [
					'realName', 'nation', 'gender', 'nativePlace', 'certificatesType',
					'certificatesNumber', 'education', 'birthday', 'telePhone', 'landline',
					'urgentContacts', 'urgentTelePhone', 'postalAddress', 'signature'
				];
				const baseInfo = neededFields.reduce((obj, key) => {
					if (this.baseInfo[key] !== undefined) {
						obj[key] = this.baseInfo[key];
					}
					return obj;
				}, {});
				uni.navigateTo({
					url: `${path}?baseInfo=${JSON.stringify(baseInfo)}`
				});
			},
			isJSON(str) {
				try {
					var obj = JSON.parse(str);
					if (typeof obj == 'object' && obj) {
						return true;
					} else {
						return false;
					}
				} catch (e) {
					return false;
				}
			},
			logout() {
				uni.showModal({
					title: '提示',
					content: '确定退出当前账号吗？',
					success: res => {
						if (res.confirm) {
							const userStore = useUserStore()
							userStore.logout().then(() => {
								uni.closeSocket()
								uni.reLaunch({
									url: '/pages/login/index'
								})
							})
							this.removeAccount()
						}
					}
				})
			},
			removeAccount() {
				let model = uni.getStorageSync('rememberAccount')
				if (!model.remember) {
					model.account = ''
					model.password = ''
					model.remember = false
					uni.setStorageSync('rememberAccount', model)
				}
			},
			scanCode() {
				uni.scanCode({
					success: res => {
						let url = ""
						if (this.isJSON(res.result.trim())) {
							const result = JSON.parse(res.result.trim())
							if (result.t === 'ADP') {
								let config = {
									isPreview: 1,
									moduleId: result.id,
									previewType: result.previewType
								}
								url = '/pages/apply/dynamicModel/index?config=' + this.kingcmaioa.base64.encode(JSON
									.stringify(config))
							}
							if (result.t === 'DFD') {
								url = '/pages/apply/dynamicModel/scanForm?config=' + JSON.stringify(result)
							}
							if (result.t === 'WFP') {
								url = '/pages/workFlow/scanForm/index?config=' + JSON.stringify(result)
							}
							if (result.t === 'report') {
								userInfo = uni.getStorageSync('userInfo') || {}
								const appCode = userInfo.systemCode
								let url_ =
									`${this.report}/preview.html?id=${result.id}&token=${this.token}&appCode=${appCode}&page=1&from=menu`
								url = '/pages/apply/externalLink/index?url=' + encodeURIComponent(url_) +
									'&fullName= ' + result.fullName
							}
							if (result.t === 'portal') {
								url = '/pages/portal/scanPortal/index?id=' + result.id
							}
							if (result.t === 'login') {
								url = '/pages/login/scanLogin?id=' + result.id
							}
						} else if (this.hasInviteUrl(res.result)) {
							const encryption = res.result.split('encryption=')[1];
							inviteUrl(encryption).then(res => {
								if (res.data) {
									url = '/pages/commonPage/join/index?encryption=' + res.data
								}
								uni.navigateTo({
									url,
									fail: (err) => {
										this.$u.toast("暂无此页面")
									}
								})
							}).catch(err => {})
							return
						} else {
							url = '/pages/my/scanResult/index?result=' + res.result
						}
						uni.navigateTo({
							url,
							fail: (err) => {
								this.$u.toast("暂无此页面")
							}
						})
					}
				});
			},
			//校验字符串
			hasInviteUrl(url) {
				const targetPath = "/api/Saas/tenant/InviteUrl?encryption";
				return url.includes(targetPath);
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
	}

	.my-v {
		:deep(.u-cell) {
			height: 112rpx;
			padding: 0;
		}

		.my-group-box {
			.my-group-box-inner {
				background-color: #fff;

				.cell-group {
					/* #ifndef MP-WEIXIN */
					padding: 0 20rpx;
					/* #endif */
					// padding: 0 20rpx;
				}
			}
		}

		.user-box {
			background-color: #fff;
			padding: 0 10rpx 10rpx 20rpx;
			/* #ifdef MP-WEIXIN */
			padding: 0 20rpx 20rpx 20rpx !important;
			/* #endif */
		}

		.logout-cell {
			text-align: center;
			font-size: 32rpx;
			height: 108rpx;
			background-color: #fff;
			color: #D82828;
			line-height: 98rpx;
			font-family: PingFang SC;
		}

		.f-right {
			display: flex;
			flex-direction: row;
			justify-content: space-between;
			align-items: center;
			text-align: center;
		}
	}
</style>

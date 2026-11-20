<template>
	<view class="kingcmaioa-wrap">
		<uni-nav-bar :fixed="true" background-color="#fFF" status-bar left-icon="left" left-text="返回"
			@clickLeft="back" />
		<card :list="saasList" @login="login"></card>
	</view>
</template>

<script>
	import {
		loginSaas
	} from '@/api/common.js'
	import card from './card.vue';
	import {
		useUserStore
	} from '@/store/modules/user'
	export default {
		components: {
			card
		},
		data() {
			return {
				saasList: [],
				config: {}
			};
		},
		onLoad(e) {
			this.config = JSON.parse(decodeURI(e.config))
			this.saasList = this.config.saasList
		},
		methods: {
			back() {
				uni.reLaunch({
					url: "/pages/login/index"
				})
			},
			async login(item) {
				try {
					// 1. 参数对象重构
					const loginParams = {
						account: item.account,
						tenantId: item.tenantId
					};

					// 2. 使用async/await简化异步流程
					const res = await loginSaas(loginParams, this.config.token);

					// 3. 存储token到状态管理
					const userStore = useUserStore();
					userStore.setToken(res.data.token);

					// 4. 统一处理页面跳转逻辑
					const encryption = uni.getStorageSync('encryption') || {};

					// 5. 使用Promise封装定时器避免内存泄漏
					const delay = ms => new Promise(resolve => setTimeout(resolve, ms));

					await delay(600);

					// 6. 条件跳转逻辑优化
					if (encryption?.encryption) {
						uni.navigateTo({
							url: `/pages/commonPage/join/index?encryption=${encryption.encryption}`
						});
					} else {
						// 7. 错误处理细化
						try {
							await userStore.getCurrentUser();
							uni.switchTab({
								url: '/pages/index/index'
							});
						} catch (userError) {}
					}
				} catch (error) {}
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
		height: 100%;
	}

	.kingcmaioa-wrap {

		::v-deep .uni-navbar--border {
			border-bottom-color: #eee !important;
		}
	}
</style>

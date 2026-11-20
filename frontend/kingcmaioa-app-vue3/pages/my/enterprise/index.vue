<template>
	<view class="information-v">
		<view class="notice-warp">
			<u-tabs :list="tabBars" :is-scroll="false" v-model="current" @change="tabChange" height="100">
			</u-tabs>
		</view>
		<view class="content">
			<Form v-if="current == 0" :formData="formData"></Form>
			<card v-if="current == 1" :list="saasList" :showTitle="false" :mode="1" @eventHandling="eventHandling">
			</card>
		</view>
	</view>
</template>

<script>
	import {
		getCurrentSaasinfo,
		getCurrentSaaslist,
		exitSaas
	} from '@/api/common.js'
	import Form from './form.vue';
	import card from '@/pages/login/card.vue';
	export default {
		components: {
			Form,
			card
		},
		data() {
			return {
				tabBars: [{
					name: '企业信息'
				}, {
					name: '加入企业'
				}],
				current: 0,
				baseInfo: {},
				formData: {},
				saasList: []
			};
		},
		onLoad(e) {
			this.current = 0
			this.baseInfo = e.baseInfo && JSON.parse(decodeURIComponent(e.baseInfo))
			this.getCurrentSaasinfo()
		},
		methods: {
			eventHandling(item) {
				let data = {
					account: item.account,
					tenantId: item.tenantId
				}
				exitSaas(data).then(res => {
					this.$u.toast(res.msg)
					this.$nextTick(() => {
						this.getCurrentSaaslist()
					})
				})
			},
			tabChange(index) {
				this.current = index;
				this.getCurrentSaasinfo()
			},
			getCurrentSaasinfo() {
				getCurrentSaasinfo().then(res => {
					this.formData = res.data || {}
					this.saasList = res.data.tenantList || []
				})
			},
			getCurrentSaaslist() {
				getCurrentSaaslist().then(res => {
					this.saasList = res.data || []
				})
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
		height: 100%;
	}

	.notice-warp {
		height: 100rpx;

		.search-box {
			padding: 20rpx;
		}
	}

	.content {
		margin-top: 120rpx;
	}

	.information-v {
		display: flex;
		flex-direction: column;
		padding-bottom: 100rpx;

		::v-deep .buttom-btn {
			width: 100% !important;
		}
	}
</style>

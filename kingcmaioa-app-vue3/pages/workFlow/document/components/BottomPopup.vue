<template>
	<u-popup :maskCloseAble="maskCloseAble" mode="bottom" v-model="showPopup" :safeAreaInsetBottom="safeAreaInsetBottom"
		@close="close">
		<view class="poup-box">
			<view class="poup-head u-flex">
				<text class="icon-ym icon-ym-fail" @tap="close()"></text>
			</view>
			<view class="poup-content u-flex">
				<view v-for="(item,index) in filteredList" :key="index" class="btn_item" @click="onCallback(item.code)">
					<view class="u-m-b-10" :class="item.icon"></view>
					<text>{{item.fullName}}</text>
				</view>
			</view>
		</view>
	</u-popup>
</template>
<script>
	export default {
		props: {
			safeAreaInsetBottom: {
				type: Boolean,
				default: false
			},
			maskCloseAble: {
				type: Boolean,
				default: true
			},
			show: {
				type: Boolean,
				default: false
			},
			showTag: {
				type: Boolean,
				default: false
			},
			activeKey: {
				type: String,
				default: 'all'
			},
			poupData: {
				type: Array,
				default: () => []
			},
		},
		data() {
			return {
				showPopup: false
			}
		},

		watch: {
			show: {
				handler(val) {
					this.showPopup = val
				},
				immediate: true
			}
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			},
			token() {
				return uni.getStorageSync('token')
			},
			filteredList() {
				if (!this.showTag) {
					return this.poupData.filter(item => item.code !== 'tag')
				}
				if (this.activeKey === 'img' || this.activeKey === 'doc') return this.poupData.filter(item => item.code !==
					'move' &&
					item.code !== 'copy')
				return this.poupData
			}
		},
		methods: {
			//文件上传
			onCallback(e) {
				this.$emit('selectedOperation', e)
			},
			close() {
				this.$emit('close');
			}

		}
	}
</script>
<style lang="scss">
	.poup-box {
		width: 100%;
		height: 100%;
		background-color: #fff;
		/* #ifdef MP */
		padding-bottom: 40rpx;

		/* #endif */
		.poup-head {
			width: 100%;
			height: 80rpx;
			border-bottom: 1rpx solid #f2f2f2;
			padding: 0 20rpx;
			justify-content: end;
		}

		.poup-content {
			justify-content: space-around;
			height: 160rpx;
			padding: 20rpx 0;

			.btn_item {
				width: 140rpx;
				height: 120rpx;
				background-color: rgba(242, 242, 242, 0.5);
				color: #303133;
				text-align: center;
				padding: 20rpx;
			}

		}
	}
</style>

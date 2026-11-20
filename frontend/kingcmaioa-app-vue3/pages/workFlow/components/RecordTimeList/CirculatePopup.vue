<template>
	<uni-popup ref="flowStepPopup" background-color="#fff" border-radius="8rpx 8rpx 0 0" :is-mask-click="false">
		<view class="cc-page">
			<!-- 顶部栏 -->
			<view class="cc-header u-flex">
				<text class="cc-title">抄送人员</text>
				<view class="cc-close" @tap="popupClose">×</view>
			</view>
			<!-- 列表 -->
			<scroll-view class="cc-scroll" scroll-y>
				<view v-for="(u, i) in circulateDataList" :key="'u-'+i" class="cc-item">
					<image class="cc-avatar" :src="kingcmaioa.getAuthImgUrl(u.headIcon)" mode="aspectFill"></image>
					<view class="cc-info">
						<text class="cc-name">{{ u.userName }}</text>
						<text
							class="cc-time">{{u.creatorTime?$u.timeFormat(u.creatorTime, 'yyyy-mm-dd hh:MM:ss'):''}}</text>
					</view>
				</view>
			</scroll-view>
		</view>
	</uni-popup>
</template>

<script>
	import kingcmaioa from '@/utils/kingcmaioa'

	export default {
		props: {
			circulateDataList: {
				type: Array,
				default: () => []
			},
			popupTitle: {
				type: String,
				default: ''
			}
		},
		data() {
			return {

			}
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			}
		},
		methods: {
			open() {
				this.$nextTick(() => {
					this.$refs.flowStepPopup.open('bottom')
				})
			},
			popupClose() {
				this.$refs.flowStepPopup.close()
			}
		}
	}
</script>

<style lang="scss" scoped>
	.cc-page {
		height: 1000%;
		background: #fff;
		border-radius: 8rpx;

		/* 顶部栏 */
		.cc-header {
			height: 88rpx;
			padding: 0 20rpx;
			justify-content: space-between;
			border-bottom: 1rpx solid #eee;

			.cc-title {
				font-size: 30rpx;
				color: #111;
				font-weight: 600;
			}

			.cc-close {
				font-size: 44rpx;
				color: #555;
				line-height: 1;
				padding: 0 8rpx;
			}
		}

		/* 列表区域 */
		.cc-scroll {
			height: calc(1200rpx - 188rpx);

			.cc-item {
				display: flex;
				align-items: center;
				gap: 16rpx;
				padding: 20rpx;
				border-bottom: 1rpx solid #f0f0f0;

				.cc-avatar {
					width: 64rpx;
					height: 64rpx;
					border-radius: 50%;
					background: #f2f2f2;
				}

				.cc-info {
					display: flex;
					flex-direction: column;
					gap: 8rpx;

					.cc-name {
						font-size: 26rpx;
						color: #1f1f1f;
					}

					.cc-time {
						font-size: 22rpx;
						color: #8c8c8c;
					}
				}
			}
		}
	}
</style>

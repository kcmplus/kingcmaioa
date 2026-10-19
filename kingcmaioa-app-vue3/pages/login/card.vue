<template>
	<view class="card-v">
		<view class="title" v-if="showTitle">请选择您已加入的企业</view>
		<view v-for="(item,index) in list" :key="index">
			<view class="card-content u-flex" @click="jump(item)" v-if="mode == 0">
				<view class="icon-sty">{{getFirstChar(item.companyName)}}</view>
				<view class="txt u-line-1 u-p-l-20 u-p-r-20">{{item.companyName}}</view>
				<u-icon name="arrow-rightward" size="28"></u-icon>
			</view>
			<view class="company-card u-m-b-20" v-if="mode == 1">
				<view class="company-icon" v-if="showIcon">
					<text class="icon icon-ym icon-ym-echartsTree"></text>
				</view>
				<view class="company-info">
					<view class="company-name">{{item.companyName}}</view>
					<view class="user-info">{{item.account}}</view>
				</view>
				<view v-if="!item.currentTenant" class="logout-btn" @click="eventHandling(item)">
					<text class="logout-text">退出</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		props: {
			list: {
				type: Array,
				default: () => []
			},
			showTitle: {
				type: Boolean,
				default: true
			},
			mode: {
				type: Number,
				default: 0
			},
			showIcon: {
				type: Boolean,
				default: false
			}
		},
		data() {
			return {

			}
		},
		methods: {
			getFirstChar(str) {
				return str[0]
			},
			jump(item) {
				this.$emit("login", item)
			},
			eventHandling(item) {
				this.$emit('eventHandling', item)
			}
		}
	}
</script>

<style lang="scss">
	.card-v {
		padding: 0 20rpx;

		.title {
			color: #262626;
			font-weight: 600;
			font-size: 32rpx;
			height: 88rpx;
			line-height: 88rpx;
			font-family: PingFang SC;
			font-weight: 500;
		}

		.card-content {
			width: 100%;
			padding: 0 20rpx;
			border-radius: 8rpx;
			background-color: #fff;
			height: 128rpx;
			justify-content: space-between;
			margin-bottom: 20rpx;

			.icon-sty {
				width: 64rpx;
				height: 64rpx;
				background-color: aqua;
				text-align: center;
				line-height: 64rpx;
				border-radius: 8rpx;
				background-color: #1883FF;
				color: #fff;
			}

			.txt {
				flex: 1;
				color: #606266;
				font-size: 32rpx;
			}
		}

		.company-card {
			background-color: #ffffff;
			border-radius: 12rpx;
			padding: 20rpx;
			display: flex;
			align-items: center;
			box-shadow: 0 2rpx 8rpx rgba(0, 0, 0, 0.1);
			position: relative;

			.active {
				border: 2rpx solid #007aff;
				background-color: #f0f8ff;
			}

			.company-icon {
				margin-right: 20rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				width: 60rpx;
				height: 60rpx;

				.icon {
					font-size: 48rpx;
					color: #333333;
				}
			}

			.company-info {
				flex: 1;
				display: flex;
				flex-direction: column;
				gap: 8rpx;

				.company-name {
					font-size: 28rpx;
					color: #333333;
					line-height: 1.4;
				}

				.user-info {
					font-size: 24rpx;
					color: #666666;
					line-height: 1.4;
				}
			}

			.logout-btn {
				border-radius: 6rpx;
				background-color: transparent;

				.logout-text {
					font-size: 28rpx;
					color: #ff4757;
					font-weight: 500;
				}
			}
		}

		/* 响应式设计 */
		@media screen and (max-width: 750rpx) {
			.container {
				padding: 15rpx;
			}

			.company-card {
				padding: 25rpx;
			}

			.company-name {
				font-size: 30rpx;
			}
		}
	}
</style>

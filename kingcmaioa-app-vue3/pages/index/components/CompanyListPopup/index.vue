<template>
	<uni-popup ref="popup" background-color="#fff">
		<view class="statusBar" :style="{ height: statusBarHeight }"></view>
		<view class="data-box">
			<view class="scroll-box">
				<view class="select-item u-flex-col" v-for="(item,index) in list" :key="index">
					<view class="enterprise-item u-flex" @click="selectSaas(item)">
						<view class="u-flex left-sty">
							<text class="u-m-l-20 u-line-1"
								:style="{color:item.currentTenant ? '#0177FF' : ''}">{{item.companyName}}</text>
						</view>
						<u-icon name="checkbox-mark" color="#02a7f0" v-if="item.currentTenant"></u-icon>
					</view>
				</view>
			</view>
			<view class="enterprise-item u-flex item-border" @click="jump">
				<view class="u-flex left-sty">
					<view class="left-icon icon-ym icon-ym-join-enterprise"></view>
					<text class="u-m-l-20">加入企业</text>
				</view>
			</view>
		</view>
	</uni-popup>
</template>

<script>
	export default {
		props: {
			list: {
				type: Array,
				default: () => []
			}
		},
		data() {
			return {
				statusBarHeight: uni.getSystemInfoSync().statusBarHeight + 44 + 'px',
			}
		},
		methods: {
			selectSaas(e) {
				this.$emit('selectSaas', e)
			},
			jump() {
				this.$emit('jump')
			}
		}
	}
</script>

<style lang="scss">
	.data-box {
		padding: 0 20rpx;
		max-height: 600rpx;
		overflow: hidden;

		.scroll-box {
			max-height: 360rpx;
			overflow-y: scroll;
		}

		.select-item {
			display: flex;
			align-items: center;
			font-size: 30rpx;
			color: #303133;
			text-align: left;
			overflow-y: scroll;
		}

		.item-border {
			border-top: 1px solid #f0f2f6;
		}

		.enterprise-item {
			width: 100%;
			height: 120rpx;
			justify-content: space-between;

			.left-sty {
				.left-icon {
					width: 60rpx;
					height: 60rpx;
					background-color: #f0f2f6;
					border-radius: 8rpx;
					text-align: center;
					line-height: 60rpx;
				}
			}
		}
	}
</style>

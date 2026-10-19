<template>
	<view class="select-box">
		<view class="u-flex select-box-inner" @click="openSelect">
			<view class="u-flex select-box-scroll-box" @touchmove.stop>
				<scroll-view scroll-x="true" class="scroll-view">
					<view class="select-content" :style="{textAlign:textAlign }">
						<text class="u-line-1" :class="{'disabled':disabled}" v-if="modelValue">{{modelValue}}</text>
						<text v-else class="placeholder-style" :class="{'disabled':disabled}">{{placeholder}}</text>
					</view>
				</scroll-view>
			</view>
			<view class="icon-view">
				<u-icon :name="selectOpen ? 'arrow-up' : 'arrow-right'" size="26"
					:color="disabled?'#9B9B9B':'#c0c4cc'"></u-icon>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		props: {
			modelValue: {
				default: ''
			},
			textAlign: {
				type: String,
				default: 'end'
			},
			placeholder: {
				type: String,
				default: '请选择'
			},
			selectOpen: {
				type: Boolean,
				default: false
			},
			disabled: {
				type: Boolean,
				default: false
			}
		},
		methods: {
			openSelect() {
				this.$emit('openSelect')
			}
		}
	}
</script>

<style lang="scss">
	.select-box {
		height: 78rpx;
		// max-width: 480rpx;
		line-height: 78rpx;

		.select-box-inner {
			.select-box-scroll-box {
				overflow: hidden;
				width: 100%;
				justify-content: space-between;

				.scroll-view {
					flex: 1;
					box-sizing: border-box;
					overflow: hidden;

					.select-content {
						max-width: 480rpx;
						height: 100%;
						line-height: 78rpx;
						padding: 0 8rpx;

						.placeholder-style {
							color: rgb(192, 196, 204);
						}

						.disabled {
							color: #9B9B9B !important;
						}
					}
				}
			}

			.icon-view {
				padding: 0 8rpx;
			}
		}
	}
</style>

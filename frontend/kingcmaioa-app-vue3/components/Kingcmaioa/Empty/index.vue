<template>
	<view class="kingcmaioa-empty" :style="{'z-index':zIndex}">
		<view class="u-flex-col kingcmaioa-empty-inner">
			<image :src="getImageUrl" class="kingcmaioa-empty-inner-img"></image>
			<text class="kingcmaioa-empty-inner-text">{{description||$t('common.noData')}}</text>
		</view>
	</view>
</template>

<script>
	import resources from '@/libs/resources'
	export default {
		name: 'kingcmaioa-empty',
		props: {
			zIndex: {
				type: [String, Number],
				default: 999
			},
			image: {
				type: String,
				default: ''
			},
			description: {
				type: String,
				default: ''
			},
		},
		data() {
			return {
				icon: resources.message.nodata,
			}
		},
		computed: {
			getImageUrl() {
				return this.image || this.icon
			}
		}
	}
</script>

<style lang="scss">
	.kingcmaioa-empty {
		display: flex;
		justify-content: center;
		align-items: center;

		.kingcmaioa-empty-inner {
			width: 154px;
			height: 170px;
			align-items: center;

			.kingcmaioa-empty-inner-text {
				padding: 30rpx 0;
				color: #909399;
			}

			.kingcmaioa-empty-inner-img {
				width: 100%;
				height: 100%;
			}
		}
	}
</style>

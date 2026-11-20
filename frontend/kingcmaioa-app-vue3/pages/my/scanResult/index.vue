<template>
	<view class="scanResult-v">
		<view class="text" v-if="isHttpUrl">
			<web-view :src="result" style="height: 100vh;"></web-view>
		</view>
		<view class="text" v-else>
			<view class="plain-text">{{ result }}</view>
		</view>
	</view>
</template>

<script>
	export default {
		name: 'scanResult',
		data() {
			return {
				result: ''
			}
		},
		computed: {
			isHttpUrl() {
				if (!this.result) return false;
				const str = this.result.trim();
				return str.startsWith('http://') || str.startsWith('https://');
			}
		},
		onLoad(option) {
			this.result = option.result || '';
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #fff;
		height: 100%;
	}

	.scanResult-v {
		height: 100%;
		padding: 0 24rpx;
		display: flex;
		flex-direction: column;

		.text {
			flex: 1;
			overflow: auto;

			.plain-text {
				word-break: break-all;
				white-space: pre-wrap;
				padding: 20rpx 0;
				font-size: 28rpx;
				line-height: 1.5;
				color: #333;
			}
		}
	}
</style>

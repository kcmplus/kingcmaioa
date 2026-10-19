<template>
	<view class="logError-v u-flex-col">
		<view class="error-prompt" v-if="!isDecision">
			<view  class="error-prompt-title u-p-l-20 u-p-r-20">
				错误提示：
			</view>
			<view class="u-p-20 error-content">
				{{config.errorTip}}
			</view>
		</view>
		<view class="error-prompt">
			<view class="error-prompt-title u-p-l-20 u-p-r-20">
				{{this.isDecision ? '节点执行结果：' : '错误内容：' }}
			</view>
			<view class="u-p-20 error-content">
				{{config.errorData}}
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				config: {},
				errorData: [],
				errorTip: {},
				isDecision: false,
			}
		},
		onLoad(e) {
			this.config = JSON.parse(this.kingcmaioa.base64.decode(e.data))
			this.errorData = this.config?.errorData
			this.errorTip = this.config.errorTip
			this.isDecision = this.config?.isDecision
			 uni.setNavigationBarTitle({
			 	title: this.isDecision ? '查看明细' : '异常详情',
			 });
		}
	}
</script>

<style lang="scss">
	.logError-v {
		width: 100vw;

		.error-prompt {
			.error-prompt-title {
				width: 100%;
				height: 80rpx;
				background-color: #edeff6;
				line-height: 80rpx;
				word-break: break-word;
			}

			.error-content {
				word-break: break-word;
				line-height: 50rpx;
				white-space: pre-line;
			}
		}
	}
</style>

<template>
	<view class="personalData-v">
		<view class="content">
			<personalData ref="personalData" :personalData="baseInfo"></personalData>
		</view>
	</view>
</template>
<script>
	import personalData from './components/personalData.vue';
	export default {
		components: {
			personalData,
		},
		data() {
			return {
				baseInfo: {}
			};
		},
		onLoad(e) {
			// #ifdef MP-WEIXIN || APP-HARMONY
			this.baseInfo = JSON.parse(decodeURIComponent(e.baseInfo))
			// #endif
			// #ifndef MP-WEIXIN || APP-HARMONY
			this.baseInfo = JSON.parse(decodeURIComponent(this.kingcmaioa.encodeContent(e.baseInfo)))
			// #endif
		},
		methods: {}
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
		margin-top: 20rpx;
	}

	.personalData-v {
		display: flex;
		flex-direction: column;

		::v-deep .buttom-btn {
			width: 100% !important;
		}
	}
</style>

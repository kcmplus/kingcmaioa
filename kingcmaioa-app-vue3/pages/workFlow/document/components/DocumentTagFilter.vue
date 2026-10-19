<template>
	<view v-if="show" class="document-tag-filter" @click.stop>
		<view class="document-tag-filter__mask" @click="close"></view>
		<view class="document-tag-filter__panel u-p-l-20 u-p-r-20">
			<scroll-view scroll-y="true" class="document-tag-filter__scroll">
				<u-checkbox-group style="width: 100% !important;">
					<u-checkbox v-model="item.checked" :label-disabled="false" v-for="(item, index) in tagDataList"
						:key="index" @change="onFilter(item)" :name="item.fullName"
						style="width: 100% !important;height: 80rpx;">
						<uni-icons class="u-p-l-30" :class="item.icon" :color="item.backgroundColor" size="18" />
						<text class="u-p-l-20">{{ item.fullName }}</text>
					</u-checkbox>
				</u-checkbox-group>
			</scroll-view>
		</view>
	</view>
</template>

<script>
	export default {
		name: 'DocumentTagFilter',
		props: {
			show: {
				type: Boolean,
				default: false
			},
			tagDataList: {
				type: Array,
				default: () => []
			}
		},
		methods: {
			close() {
				this.$emit('update:show', false)
			},
			onFilter(item) {
				this.$emit('filter', item)
			}
		}
	}
</script>

<style lang="scss">
	.document-tag-filter {
		&__mask {
			background-color: rgba(0, 0, 0, 0.6);
			z-index: 10073;
			transition: 0.25s ease-in-out;
			position: fixed;
			transform: scale(1, 1);
			inset: 0;
			margin-top: 240rpx;
		}

		&__panel {
			position: absolute;
			left: 0;
			background-color: #ffffff;
			box-shadow: 0 4rpx 8rpx rgba(0, 0, 0, 0.1);
			border-radius: 0 0 8rpx 8rpx;
			height: 600rpx;
			overflow-y: auto;
			width: 100% !important;
			z-index: 20073;
		}

		&__scroll {
			height: 600rpx;
		}
	}
</style>

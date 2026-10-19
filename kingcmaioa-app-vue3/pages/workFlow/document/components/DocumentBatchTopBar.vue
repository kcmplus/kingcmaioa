<template>
	<view class="u-flex document-batch-top" :class="slideClass" v-show="visible">
		<view class="button-left" @click.stop="onCancel">
			<p class="u-m-t-10 u-font-28">取消</p>
		</view>
		<view class="button-center" @click.stop="onSelect">
			<p class="u-m-t-10 u-font-28">已选中{{ selectedCount }}文件</p>
		</view>
		<view class="button-right u-m-t-12" @click.stop="onCheckAll">
			<p class="icon-ym icon-ym-app-checkAll" :style="{ color: checkedAll ? '#0293fc' : '#303133' }"></p>
		</view>
	</view>
</template>

<script>
	export default {
		name: 'DocumentBatchTopBar',
		props: {
			visible: {
				type: Boolean,
				default: false
			},
			slideClass: {
				type: String,
				default: ''
			},
			selectedCount: {
				type: Number,
				default: 0
			},
			checkedAll: {
				type: Boolean,
				default: false
			}
		},
		methods: {
			onCancel() {
				this.$emit('cancel')
			},
			onSelect() {
				this.$emit('select')
			},
			onCheckAll() {
				this.$emit('check-all')
			}
		}
	}
</script>

<style lang="scss">
	@import '../styles/document-operation.scss';
</style>

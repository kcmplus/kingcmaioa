<template>
	<view class="u-flex document-batch-bottom" :class="slideClass" v-show="visible">
		<view class="button-preIcon" v-for="item in actions" :key="item.code + item.label" @click="onAction(item)">
			<p :class="item.icon + ' u-m-b-8'"></p>
			<p class="u-m-t-10 u-font-24">{{ item.label }}</p>
		</view>
	</view>
</template>

<script>
	import {
		getBottomActions
	} from '../constants/platformActions'

	export default {
		name: 'DocumentBatchBottomBar',
		props: {
			visible: {
				type: Boolean,
				default: false
			},
			slideClass: {
				type: String,
				default: ''
			},
			activeKey: {
				type: String,
				default: 'all'
			},
			selectedCount: {
				type: Number,
				default: 0
			},
			isDetail: {
				type: Boolean,
				default: false
			}
		},
		computed: {
			actions() {
				return getBottomActions(this.activeKey, this.selectedCount, {
					isDetail: this.isDetail
				})
			}
		},
		methods: {
			onAction(item) {
				if (item.code === 'more') {
					this.$emit('more')
					return
				}
				this.$emit('action', item.code)
			}
		}
	}
</script>

<style lang="scss">
	@import '../styles/document-operation.scss';
</style>

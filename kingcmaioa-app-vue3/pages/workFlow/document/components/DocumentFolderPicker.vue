<template>
	<treeCollapse :show="show" v-if="show" :treeData="treeData" :defaultCurrentKey="resolvedDefaultCurrentKey"
		:enableDefaultSelect="enableDefaultSelect" @nodeChange="onNodeChange" mode="right" @close="onClose" width="100%"
		type="doc">
		<template #top>
			<view class="u-flex u-p-l-32 u-p-r-32 document-folder-picker-head">
				<text class="cancel_txt" @click="onClose">取消</text>
				<text class="title">{{ title }}</text>
				<view class="rightBtn">
					<text v-show="confirmVisible" class="btn_txt" @click="onConfirm">{{ confirmText }}</text>
				</view>
			</view>
		</template>
		<template #bottom>
			<view v-if="mode === 'upload'" class="u-p-l-32 u-p-r-32"
				style="height: 88rpx;position: fixed;bottom: 0;width: 100%;">
				<u-button @click="onAddFolder" type="primary" :disabled="!canAddFolder">新建文件夹</u-button>
			</view>
		</template>
	</treeCollapse>
</template>

<script>
	import treeCollapse from '@/components/treeCollapse'

	export default {
		name: 'DocumentFolderPicker',
		components: {
			treeCollapse
		},
		props: {
			show: {
				type: Boolean,
				default: false
			},
			mode: {
				type: String,
				default: 'move'
			},
			treeData: {
				type: Array,
				default: () => []
			},
			title: {
				type: String,
				default: ''
			},
			confirmText: {
				type: String,
				default: ''
			},
			confirmVisible: {
				type: Boolean,
				default: false
			},
			canAddFolder: {
				type: Boolean,
				default: false
			},
			/** 指定默认选中的目录 id，不传则选中树列表第一项 */
			defaultSelectedId: {
				type: [String, Number],
				default: ''
			},
			/** 是否启用默认选中 */
			enableDefaultSelect: {
				type: Boolean,
				default: false
			}
		},
		data() {
			return {
				selectNode: []
			}
		},
		computed: {
			resolvedDefaultCurrentKey() {
				if (!this.enableDefaultSelect) return ''
				const id = this.defaultSelectedId
				if (id === undefined || id === null || id === '') return ''
				return id
			}
		},
		methods: {
			onNodeChange(item) {
				this.selectNode = [item]
				this.$emit('node-change', item)
			},
			onClose() {
				this.$emit('close')
			},
			onConfirm() {
				if (!this.selectNode.length) return this.$u.toast('请选择目录')
				this.$emit('confirm')
			},
			onAddFolder() {
				this.$emit('add-folder')
			}
		}
	}
</script>

<style lang="scss" scoped>
	@import '../styles/document-operation.scss';
</style>

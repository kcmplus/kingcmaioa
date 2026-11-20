<template>
	<u-popup v-model="showApply" :mode="mode" :height="height" @close="close" :width="width"
		:custom-style="customStyle">
		<u-sticky>
			<slot name="top"></slot>
		</u-sticky>

		<view class="tree-main" style="padding-bottom: 80rpx;">
			<ly-tree :props="prop" :node-key="prop.value" :tree-data="treeData" show-node-icon :defaultExpandAll='true'
				:current-node-key="enableDefaultSelect ? defaultCurrentKey : null" ref="tree" @node-click="handleNodeClick"
				@ly-tree-render-completed="onTreeRenderCompleted" :highlight-current="true" />
		</view>
		<slot name="bottom"></slot>
	</u-popup>
</template>

<script>
	import LyTree from './ly-tree.vue'
	let _self;
	export default {
		components: {
			LyTree
		},
		props: {
			type: {
				type: String,
				default: ''
			},
			show: {
				type: Boolean,
				default: false
			},
			treeData: Array,
			mode: {
				type: String,
				default: 'top'
			},
			height: {
				type: String,
				default: '600rpx'
			},
			width: {
				type: String,
				default: '400rpx'
			},
			/** 默认选中的节点 id（对应 treeData 的 id 字段） */
			defaultCurrentKey: {
				type: [String, Number],
				default: ''
			},
			/** 是否启用默认选中 */
			enableDefaultSelect: {
				type: Boolean,
				default: true
			}
		},
		data() {
			return {
				statusBarHeight: uni.getSystemInfoSync().statusBarHeight + 'px',
				showApply: false,
				isReady: false,
				prop: {
					label: 'fullName',
					isLeaf: 'isLeaf',
					value: "id",
					icon: 'avatar'
				},
				customStyle: {
					// #ifdef MP
					// 'margin-top': '160rpx'
					// #endif
					// #ifndef MP
					// 'margin-top': '80rpx'
					// #endif
				}
			}
		},
		watch: {
			show: {
				handler(val) {
					this.showApply = val
					if (val) {
						this.$nextTick(() => this.syncSelectionState())
					}
				},
				immediate: true,
			},
			treeData: {
				handler() {
					if (this.showApply) {
						this.$nextTick(() => this.syncSelectionState())
					}
				},
				deep: true,
			},
			defaultCurrentKey() {
				if (this.showApply) {
					this.$nextTick(() => this.syncSelectionState())
				}
			},
			enableDefaultSelect(val) {
				if (this.showApply) {
					this.$nextTick(() => this.syncSelectionState())
				}
			},
		},
		created() {
			_self = this
			this.isReady = true;
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			}
		},
		methods: {
			findNodeDataById(nodes, id) {
				if (id === undefined || id === null || id === '') return null
				const target = String(id)
				const walk = (list) => {
					for (const node of list || []) {
						if (String(node.id) === target) return node
						const child = walk(node.children)
						if (child) return child
					}
					return null
				}
				return walk(nodes)
			},
			resolveKeyCandidates(key) {
				const candidates = [key, String(key)]
				const num = Number(key)
				if (!Number.isNaN(num)) candidates.push(num)
				if (key === '-1' || key === -1 || key === 0 || key === '0') {
					candidates.push('-1', -1, 0, '0')
				}
				return [...new Set(candidates.filter(v => v !== undefined && v !== null && v !== ''))]
			},
			onTreeRenderCompleted() {
				if (this.enableDefaultSelect) {
					this.applyDefaultSelection()
				}
			},
			syncSelectionState() {
				if (!this.enableDefaultSelect) {
					this.clearCurrentSelection()
					return
				}
				this.applyDefaultSelection()
			},
			clearCurrentSelection() {
				const tree = this.$refs.tree
				if (!tree?.store?.getReady?.()) return
				tree.setCurrentKey(null)
			},
			applyDefaultSelection(retry = 0) {
				if (!this.enableDefaultSelect) {
					this.clearCurrentSelection()
					return
				}
				if (!this.showApply || !this.treeData?.length) return
				const tree = this.$refs.tree
				if (!tree) return
				if (!tree.store?.getReady?.()) {
					if (retry < 20) {
						setTimeout(() => this.applyDefaultSelection(retry + 1), 50)
					}
					return
				}
				const key = this.defaultCurrentKey
				let nodeData = null
				if (key === undefined || key === null || key === '') {
					nodeData = this.treeData[0] || null
				} else {
					for (const candidate of this.resolveKeyCandidates(key)) {
						tree.setCurrentKey(candidate)
						nodeData = tree.getCurrentNode()
						if (nodeData) break
					}
					nodeData = nodeData || this.findNodeDataById(this.treeData, key)
				}
				if (nodeData) {
					tree.setCurrentKey(nodeData.id)
					this.$emit('nodeChange', nodeData)
				}
			},
			handleNodeClick(obj) {
				setTimeout(() => {
					this.$emit('nodeChange', obj.data)
				}, 200)
			},
			close() {
				setTimeout(() => {
					this.$emit('close')
				}, 200)
			}
		}
	}
</script>
<style lang="scss">
	.u-drawer {
		margin-top: 0 !important;
		z-index: 1000 !important;
	}

	::v-deep .u-sticky {
		top: 0 !important;
		left: 0 !important;
		background-color: #fff;
	}

	.tree-main {
		/* #ifdef H5 */
		// margin-top: 80rpx;
		/* #endif */
		/* #ifdef APP */
		// margin-top: 160rpx;
		/* #endif */
	}
</style>

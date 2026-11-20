<template>
	<view class="document-v" :style="{'padding-bottom': show ? '88rpx' : '0','overflow':showAddSelect?'hidden':''}">
		<DocumentBatchTopBar :visible="show && activeKey !== 'recent'" :slide-class="slide2"
			:selected-count="selectFiles.length" :checked-all="checkedAll" @cancel="bottomfun('cancel')"
			@select="bottomfun('select')" @check-all="bottomfun('checkAll')" />
		<NaviGation @inF="navigationInt" @clickItem="backTree" :slabel="props.label" ref="NaviGation"></NaviGation>
		<mescroll-body ref="mescrollRef" @down="downCallback" :down="downOption" :sticky="false" @up="upCallback"
			:up="upOption" :bottombar="false" @init="mescrollInit" top="10">
			<DocList v-model="changeStyle" :documentList="documentList" @goDetail="goDetail"
				@checkboxChange="checkboxChange($event,'detail')"></DocList>
		</mescroll-body>
		<view class="com-addBtn" @click="addFolder()" v-if="!selectFiles.length && activeKey == 'all'">
			<u-icon name="plus" size="48" color="#fff" />
		</view>
		<DocumentBatchBottomBar :visible="show" :slide-class="slide" :active-key="activeKey"
			:selected-count="selectFiles.length" is-detail @action="bottomfun" @more="showMoreOperate" />
		<DocumentRenameDialog ref="inputDialog" :title="modalTitle" :value="modalValue" @input="modalValue = $event"
			@confirm="restName" @close="closeDialog" />
		<DocumentTagEditor :show="showTagPoup" @update:show="showTagPoup = $event" :tag-data-list="tagDataList"
			:selected-count="selectFiles.length" @cancel="close" @confirm="processTag" @change="tagChange" />
		<DocumentFolderPicker :show="showApply" mode="move" :tree-data="folderTreeList" :title="treeCollapseText.name1"
			:confirm-text="treeCollapseText.name2" :confirm-visible="!!selectFiles.length" @node-change="nodeChange"
			@close="close" @confirm="processFiles(treeCollapseText.type)" />
		<KingcmaioaUsersSelect ref="KingcmaioaUsersSelect" @change="shareSubmit" v-model="usersSelectValue" :isInput="false" />
		<AddFilePopup v-if="showAddFilePopup" :show="showAddSelect" @confirm="addSelect" @close="showAddSelect = false"
			title="新建" :confirmBtn="false" :parentId="parentId" :activeKey="activeKey" :categoryRootId="categoryRootId"
			@directUpload="directUpload" @clickUpload="clickUpload" />
		<BottomPopup :show="showBottomPopup" @close="showBottomPopup = false" title="新建" @selectedOperation="handleMore"
			:showTag="showTag" :activeKey="activeKey" :poupData="moreData" />
		<FileUpload ref="lsjUploadRef" :max-count="9" :max-size="5" />
	</view>
</template>
<script>
	import AddFilePopup from './components/AddFilePopup.vue'
	import BottomPopup from './components/BottomPopup.vue'
	import NaviGation from './components/navigation/NaviGation.vue'
	import DocList from './components/DocList.vue'
	import DocumentBatchTopBar from './components/DocumentBatchTopBar.vue'
	import DocumentBatchBottomBar from './components/DocumentBatchBottomBar.vue'
	import DocumentRenameDialog from './components/DocumentRenameDialog.vue'
	import DocumentTagEditor from './components/DocumentTagEditor.vue'
	import DocumentFolderPicker from './components/DocumentFolderPicker.vue'
	import FileUpload from '@/components/FileUpload/index.vue'
	import mixin from "./mixin.js"
	export default {
		mixins: [mixin],
		components: {
			NaviGation,
			DocList,
			AddFilePopup,
			BottomPopup,
			DocumentBatchTopBar,
			DocumentBatchBottomBar,
			DocumentRenameDialog,
			DocumentTagEditor,
			DocumentFolderPicker,
			FileUpload,
		},
		data() {
			return {
				showAddFilePopup: false,
				config: {},
				props: {
					id: 'id',
					label: 'fullName',
					children: 'children',
					multiple: false,
					checkStrictly: false,
					nodes: false,
				}
			}
		},
		onLoad(e) {
			let config = JSON.parse(e.config)
			this.config = JSON.parse(JSON.stringify(config))
			this.parentId = this.config.id
			this.$nextTick(() => {
				this.$refs.NaviGation.pushTreeStack(this.config);
			})
			this.init()
		},
		watch: {
			selectFiles: {
				handler(val) {
					const selected = Array.isArray(val) ? val : []
					const list = this.documentList || []
					if (!selected.length) {
						setTimeout(() => {
							this.show = false
						}, 500)
					}
					this.checkedAll = selected.length > 0 && selected.length === list.length
				},
				immediate: true
			},
		},
		methods: {
			init() {
				this.isDetail = true
				this.categoryRootId = this.config.id
				this.activeKey = this.config.activeKey || 'all'
				this.topId = this.config.topId || ''
				this.curItem = {
					fullName: this.config.fullName || '我的文件',
					code: this.activeKey
				}
				this.changeStyle = this.config.changeStyle
				this.setTitle(this.config.fullName)
				this.showAddFilePopup = true
			},
			navigationInt(e) {
				this.pushTreeStack = e.pushTreeStack;
			},
			backTree(item, index) {
				if (index === -1) {
					this.isDetail = false
					uni.navigateBack()
					return
				}
				if (item.id === this.parentId) return
				this.parentId = item.id
				this.setTitle(item.fullName)
				this.resetList()
			},
			setTitle(fullName) {
				uni.setNavigationBarTitle({
					title: fullName
				})
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
	}

	.document-v {
		padding-bottom: 88rpx;
		height: calc(100vh - 288rpx);

		::v-deep .u-checkbox {
			width: 100% !important;
			height: 80rpx;

			.u-checkbox__label {
				margin-left: 20rpx !important;
			}
		}

		::v-deep .mescroll-empty {
			padding-top: 400rpx;
		}

		::v-deep .u-model__title {
			padding: 20rpx 0;
		}

		::v-deep .u-model__footer__button {
			border-right: 1rpx solid #e4e7ed;
			height: 76rpx;
			line-height: 76rpx;
			font-size: 28rpx;
		}

		.com-addBtn {
			bottom: 320rpx;
			right: 66rpx;
		}
	}
</style>

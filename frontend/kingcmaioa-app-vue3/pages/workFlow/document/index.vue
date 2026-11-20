<template>
	<view class="document-v" :style="{'padding-bottom': show ? '88rpx' : '0','overflow':showAddSelect?'hidden':''}">
		<DocHead @search="search" @change="change" @iconClick="iconClick" @mescrollTop="mescrollTop" showFilter
			@tagPoup="tagPoup" :show-tag-poup="showDropdown">
			<template #filterPoup>
				<DocumentTagFilter :show="showDropdown" :tag-data-list="tagDataList" @update:show="onFilterShowChange"
					@filter="filterTag" />
			</template>
		</DocHead>
		<DocumentBatchTopBar :visible="show" :slide-class="slide2" :selected-count="selectFiles.length"
			:checked-all="checkedAll" @cancel="bottomfun('cancel')" @select="bottomfun('select')"
			@check-all="bottomfun('checkAll')" />
		<mescroll-body ref="mescrollRef" @down="downCallback" :down="downOption" :sticky="false" @up="upCallback"
			:up="upOption" :bottombar="false" @init="mescrollInit" :top="120">
			<DocList :modelValue="changeStyle" :documentList="documentList" @goDetail="goDetail"
				@checkboxChange="checkboxChange" :activeKey="activeKey" :showCheckbox="activeKey !== 'all'">
			</DocList>
		</mescroll-body>
		<view class="com-addBtn" @click="addFolder()"
			v-if="!selectFiles.length && ( activeKey == 'img' || activeKey == 'doc') && !showDropdown">
			<u-icon name="plus" size="48" color="#fff" />
		</view>
		<DocumentBatchBottomBar :visible="show" :slide-class="slide" :active-key="activeKey"
			:selected-count="selectFiles.length" @action="bottomfun" @more="showMoreOperate" />
		<DocumentRenameDialog ref="inputDialog" :title="modalTitle" :value="modalValue" @input="modalValue = $event"
			@confirm="restName" @close="closeDialog" />
		<DocumentTagEditor :show="showTagPoup" @update:show="showTagPoup = $event" :tag-data-list="tagDataList"
			:selected-count="selectFiles.length" @cancel="close" @confirm="processTag" @change="tagChange" />
		<DocumentFolderPicker :show="showApply" mode="move" :tree-data="folderTreeList" :title="treeCollapseText.name1"
			:confirm-text="treeCollapseText.name2" :confirm-visible="!!selectFiles.length" @node-change="nodeChange"
			@close="close" @confirm="processFiles(treeCollapseText.type)" />
		<DocumentFolderPicker :show="showFolderTree" mode="upload" :tree-data="folderTreeList"
			:title="treeCollapseText.name1" :confirm-text="treeCollapseText.name2"
			:confirm-visible="!!treeSelectFolder.length" :can-add-folder="!!treeSelectFolder.length"
			:default-selected-id="folderTreeSelectedId" :enable-default-select="folderTreeAutoSelect"
			@node-change="nodeChange" @close="close" @confirm="performUpload" @add-folder="addSelect('add')" />
		<KingcmaioaUsersSelect ref="KingcmaioaUsersSelect" @change="shareSubmit" v-model="usersSelectValue" :isInput="false" />
		<AddFilePopup :show="showAddSelect" @confirm="addSelect" @close="showAddSelect = false" title="新建"
			:showAddFile="show" :confirmBtn="false" :parentId="parentId" :activeKey="activeKey"
			@directUpload="directUpload" @clickUpload="clickUpload"></AddFilePopup>
		<BottomPopup :show="showBottomPopup" @close="showBottomPopup = false" @selectedOperation="handleMore"
			:showTag="showTag" :activeKey="activeKey" :poupData="moreData" />
		<FileUpload ref="lsjUploadRef" :max-count="9" :max-size="5" />
	</view>
</template>
<script>
	import FileUpload from "@/components/FileUpload/index.vue"
	import DocHead from './components/DocHead.vue'
	import DocList from './components/DocList.vue'
	import AddFilePopup from './components/AddFilePopup.vue'
	import BottomPopup from './components/BottomPopup.vue'
	import DocumentBatchTopBar from './components/DocumentBatchTopBar.vue'
	import DocumentBatchBottomBar from './components/DocumentBatchBottomBar.vue'
	import DocumentRenameDialog from './components/DocumentRenameDialog.vue'
	import DocumentTagEditor from './components/DocumentTagEditor.vue'
	import DocumentFolderPicker from './components/DocumentFolderPicker.vue'
	import DocumentTagFilter from './components/DocumentTagFilter.vue'
	import mixin from "./mixin.js"
	export default {
		mixins: [mixin],
		components: {
			DocHead,
			DocList,
			AddFilePopup,
			BottomPopup,
			FileUpload,
			DocumentBatchTopBar,
			DocumentBatchBottomBar,
			DocumentRenameDialog,
			DocumentTagEditor,
			DocumentFolderPicker,
			DocumentTagFilter
		},
		data() {
			return {
				showDropdown: false
			}
		},
		onLoad(e) {
			this.selectFiles = []
			this.parentId = e.parentId ? e.parentId : 0
			uni.$on("refresh", () => {
				this.mescroll.resetUpScroll();
			})
		},

		watch: {
			selectFiles: {
				handler(val) {
					const selected = Array.isArray(val) ? val : []
					const list = this.documentList || []
					this.checkedAll = selected.length > 0 && selected.length === list.length
					if (!selected.length) this.show = false
				},
				immediate: true
			}
		},
		methods: {
			search(e) {
				this.keyword = e
				this.documentList = [];
				this.mescroll.resetUpScroll();
			},

			mescrollTop(e) {
				this.top = e + 10
			},
			tagPoup(show) {
				this.showDropdown = show
			},
			onFilterShowChange(show) {
				this.showDropdown = show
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
			z-index: 90 !important;
		}

		::v-deep .u-checkbox {
			width: 100% !important;
			height: 80rpx;

			.u-checkbox__label {
				margin-left: 20rpx !important;
			}
		}
	}
</style>

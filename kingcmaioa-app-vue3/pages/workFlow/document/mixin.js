import {
	getDocumentList,
	packDownload,
	resetFileName,
	batchDelete,
	trash,
	recovery,
	trashDelete,
	folderTree,
	folderMove,
	addFolder,
	shareFolder,
	shareFolderList,
	shareTome,
	shareUser,
	shareAdjustment,
	cancelShare,
	fileDetail,
	getRecent,
	getDocumentListType,
	folderCopy,
	setTag
} from '@/api/workFlow/document'
import {
	getTagList
} from "@/api/system";
import resources from '@/libs/resources.js'
import MescrollMixin from '@/uni_modules/mescroll-uni/components/mescroll-uni/mescroll-mixins.js'
import kingcmaioa from '@/utils/kingcmaioa'
import {
	IMG_TYPE_LIST,
	isImageFilename,
	isPreviewableByOpenDocument,
	TAB_ACCEPT_MAP,
	TREE_COLLAPSE_TEXT,
	DOCUMENT_UPLOAD_URL,
	getDocumentAcceptText,
	checkDocumentFileAccept,
	resolveDocumentUploadParentId,
	buildDocumentUploadHeaders,
	resolveDocumentUploadAccept,
	pickListApiByCurrent,
	buildListQuery,
	mapListTimeField,
	getTagChildrenByEnCode,
	parseTagsToArray,
	resolveBatchTagCategory,
	createDocumentActionHandlers,
	runWithConfirm,
	refreshListAfter,
	refreshList,
	toastAndResetList,
	buildDownloadPackPayload,
	handlePackDownloadResult,
	downloadFileToDevice,
	previewPackFile,
	fetchFolderTree,
	moveToFolder,
	copyToFolder,
	createFolder,
	shouldShowBatchActionBar,
	renameSelected,
	syncCheckedToItems,
	buildSelectedIdsForAll,
	submitShare,
	loadSharedUserIds,
	openUserSelect,
	createDocumentApis,
	resolveUploadFormats,
} from './helpers/document'

const LIST_APIS = {
	getDocumentList,
	shareFolderList,
	shareTome,
	trash,
	getRecent,
	getDocumentListType,
}

/**
 * 文档中心页面公共逻辑
 * 供 index.vue、detail.vue 通过 mixins 引入，配合 MescrollMixin 使用
 */
export default {
	mixins: [MescrollMixin],
	data() {
		return {
			documentList: [],
			files: [],
			usersSelectValue: '',
			showApply: false,
			showFolderTree: false,
			folderTreeList: [],
			folderTreeSelectedId: '',
			folderTreeAutoSelect: false,
			modalValue: '',
			keyword: '',
			show: false,
			slide: '',
			slide2: '',
			changeStyle: true,
			checkedAll: false,
			parentId: 0,
			isParent: true,
			showTag: true,
			treeCollapseText: {},
			showTagPoup: false,
			tagDataList: [],
			tagIds: [],
			accept: '',
			downOption: {
				use: true,
				auto: true,
			},
			upOption: {
				page: {
					num: 0,
					size: 50,
					time: null,
				},
				empty: {
					use: true,
					icon: resources.message.nodata,
					tip: this.$t('common.noData'),
					fixed: false,
					top: '560rpx',
				},
				textNoMore: this.$t('app.apply.noMoreData'),
				toTop: {
					bottom: 200,
					right: 80
				}
			},
			moveId: '',
			selectFiles: [],
			selectedItems: [],
			modalType: 'restName',
			showAddSelect: false,
			showBottomPopup: false,
			isDetail: false,
			curItem: {
				fullName: '我的文件',
				code: 'all'
			},
			docTagList: [],
			imgTagList: [],
			activeKey: 'all',
			/** detail 入口文件夹 id，用于上传 accept 判断 */
			categoryRootId: '',
			tags: [],
			treeSelectFolder: [],
			actionType: '',
			moreData: [{
				fullName: '标签',
				code: 'tag',
				icon: 'icon-ym icon-ym-app-move'
			}, {
				fullName: '移动',
				code: 'move',
				icon: 'icon-ym icon-ym-app-move'
			}, {
				fullName: '复制到',
				code: 'copy',
				icon: 'icon-ym icon-ym-app-move'
			}],
			debounceTimer: null,
			topId: ""
		}
	},
	computed: {
		/** 接口基础地址 */
		baseURL() {
			return this.define.baseURL
		},
		/** 重命名 / 新建文件夹弹窗标题 */
		modalTitle() {
			return this.modalType === 'restName' ? '重命名文件' : '新建文件夹'
		},
		/** 上传文件类型不符时的提示文案 */
		getAcceptText() {
			return getDocumentAcceptText(this.uploadAccept)
		},
		/** 当前场景下的上传 accept */
		uploadAccept() {
			return resolveDocumentUploadAccept(this)
		},
		/** 将 accept 配置转换为实际上传允许的扩展名字符串 */
		getFormats() {
			return resolveUploadFormats(this.uploadAccept)
		},
	},
	methods: {
		// ---- 内部初始化 ----

		/** 列表项 checked 同步用的 $set 封装 */
		_checkedSetter() {
			return (obj, key, val) => this.$set(obj, key, val)
		},
		/** 同步 documentList 与 selectFiles 的勾选状态 */
		_syncListChecked(selectedIds) {
			syncCheckedToItems({
				items: this.documentList,
				selectedIds,
				setter: this._checkedSetter(),
			})
		},
		/**
		 * 按图片/文档分类重建 tagDataList
		 * @param {string} category img | doc
		 * @param {{ syncFromTags?: boolean }} options syncFromTags 为 true 时按 this.tags 恢复筛选勾选
		 */
		_applyTagDataList(category, {
			syncFromTags = false
		} = {}) {
			const source = category === 'img' ? this.imgTagList : category === 'doc' ? this.docTagList : null
			if (!source) return
			const tagIdSet = syncFromTags ?
				new Set(parseTagsToArray(this.tags).map(String)) :
				null
			this.tagDataList = (Array.isArray(source) ? source : []).map(o => ({
				...o,
				checked: tagIdSet ? tagIdSet.has(String(o.id)) : false,
			}))
		},
		_syncTagFilterChecked() {
			const tagIdSet = new Set(parseTagsToArray(this.tags).map(String))
			this.tagDataList.forEach(item => {
				this.$set(item, 'checked', tagIdSet.has(String(item.id)))
			})
		},
		/** API 封装 */
		_initApis() {
			if (this._apis) return
			this._apis = createDocumentApis(this, {
				fileDetail,
				shareFolder,
				shareAdjustment,
				shareUser,
				folderTree,
				folderMove,
				folderCopy,
				addFolder,
				resetFileName
			})
		},
		/** 底部批量操作处理器 */
		_initHandlers() {
			this._initApis()
			if (this._actionHandlers) return
			this._actionHandlers = createDocumentActionHandlers(this)
		},
		// ---- 列表 ----

		/** 清空选中状态并重新加载列表 */
		resetList() {
			refreshList(this)
		},

		upCallback(page) {
			const method = pickListApiByCurrent(this.curItem, LIST_APIS)
			const typeValue = TAB_ACCEPT_MAP[this.activeKey] ? this.activeKey : null
			const baseQuery = {
				keyword: this.keyword,
				parentId: this.parentId,
				tags: this.tags,
				topId: this.activeKey === 'share' || this.activeKey === 'shareToMe' ? this.topId : ''
			}
			const query = buildListQuery(typeValue ? {
				...baseQuery,
				type: typeValue,

			} : baseQuery)
			this.getTagList()
			method(query).then(res => {
				this.documentList = []
				this.selectFiles = []
				const list = mapListTimeField(res.data.list, this.activeKey)
				this.documentList = this.documentList.concat(list)
				this.mescroll.endSuccess(list.length)
			})
		},
		/** 顶部 Tab 切换：重置目录、标签筛选与上传类型 */
		change(e, data) {
			this.curItem = data
			this.activeKey = data.code
			this.parentId = 0
			this.topId = ''
			this.tags = []
			this.accept = TAB_ACCEPT_MAP[this.activeKey] || ''
			this.resetList()
			this.handleTagData()
		},
		/** 切换列表 / 宫格展示模式 */
		iconClick() {
			if (this.documentList.length) this.changeStyle = !this.changeStyle
		},
		// ---- 标签 ----

		/** 拉取图片、文档标签字典并分类缓存 */
		getTagList() {
			getTagList('').then(res => {
				const list = res.data?.list || []
				const systemList = getTagChildrenByEnCode(list, 'SysTags')
				const imgList = getTagChildrenByEnCode(list, 'PicTags')
				this.docTagList = getTagChildrenByEnCode(list, 'DocTags')
				this.imgTagList = [...systemList, ...imgList]
			})
		},
		/** 按当前 Tab（图片/文档）初始化筛选标签列表 */
		handleTagData() {
			this._applyTagDataList(this.activeKey)
		},
		/** 打标签弹窗内勾选变化 */
		tagChange({
			detail: {
				value: values
			}
		}) {
			const selectedIds = new Set(values.map(String))
			this.tagDataList.forEach(item => {
				this.$set(item, 'checked', selectedIds.has(String(item.id)))
			})
			this.tagIds = values
		},
		/** 顶部标签筛选：更新 tags 并防抖刷新列表 */
		filterTag(item) {
			this.parentId = 0
			item.checked = !item.checked
			let tagsArray = parseTagsToArray(this.tags)
			if (item.checked) tagsArray.push(item.id)
			else tagsArray = tagsArray.filter(id => id !== item.id)
			this.tags = tagsArray.join(',')
			clearTimeout(this.debounceTimer)
			this.debounceTimer = setTimeout(() => this.resetList(), 600)
		},
		/** 提交批量打标签 */
		processTag() {
			setTag({
				ids: this.selectFiles,
				tagIds: this.tagIds.join(',')
			}).then(res => {
				this.$u.toast(res.msg)
				setTimeout(() => {
					this.close()
					this.resetList()
				}, 1000)
			})
		},
		/** 打开打标签弹窗并回显已选文件的标签 */
		handletagsData() {
			const category = resolveBatchTagCategory(this.selectedItems)
			if (category) this._applyTagDataList(category)
			try {
				if (this.selectedItems.length === 1) {
					this.tagDataList.forEach(tag => {
						this.$set(tag, 'checked', this.selectedItems.some(item =>
							item.tags?.some(t => t.id === tag.id)
						))
					})
				}
			} catch {}
			setTimeout(() => {
				this.showTagPoup = true
			}, 350)
		},
		// ---- 选择与批量操作栏 ----

		/**
		 * 列表勾选变化：同步选中项，延迟展示顶/底批量操作栏
		 * @param {string[]} e 选中的文件 id 列表
		 * @param {string} type 详情页传入 'detail' 时共享 Tab 不响应勾选
		 */
		checkboxChange(e, type) {
			if (type === 'detail' && this.activeKey === 'share') return
			if (e.length) {
				const {
					platform
				} = uni.getSystemInfoSync()
				this.isParent = this.documentList.some(
					doc => e.includes(doc.id) && doc.parentId == '0'
				)
				setTimeout(() => {
					if (!shouldShowBatchActionBar({
							curItem: this.curItem,
							platform
						})) return
					this.slide = 'slide-up'
					this.slide2 = 'slide-up2'
					this.show = true
				}, 150)
			} else {
				this.slide = 'slide-down'
				this.slide2 = 'slide-down2'
			}
			this.selectOperation(e)
		},
		/** 全选 / 取消全选当前列表 */
		checkedAllFun() {
			this.checkedAll = !this.checkedAll
			const selectFiles = this.checkedAll ?
				buildSelectedIdsForAll({
					items: this.documentList
				}) : []
			this.selectOperation(selectFiles)
		},
		/** 同步 selectFiles、列表 checked 状态及 selectedItems */
		selectOperation(value) {
			this.selectFiles = value || []
			this._syncListChecked(this.selectFiles)
			this.selectedItems = this.documentList.filter(item =>
				this.selectFiles.includes(item.id)
			)
			this.showTag = this.containsTypeZero()
		},
		/**
		 * 判断选中项是否均为可打标签的文件（非文件夹且类型一致）
		 * @returns {boolean} 是否显示「标签」操作
		 */
		containsTypeZero() {
			return !!resolveBatchTagCategory(this.selectedItems)
		},
		/** 底栏 / 更多操作统一分发入口 */
		bottomfun(type) {
			this.actionType = type
			this._initHandlers()
			const handler = this._actionHandlers?.[type]
			if (typeof handler === 'function') return handler()
		},
		// ---- 导航 / 打开详情 ----

		/**
		 * 点击列表项：文件夹进子目录；图片/文档预览；其余走下载保存（App 底栏下载同 save 路径）
		 * @param {Object} e 文件/文件夹数据
		 */
		goDetail(e) {
			if (e.type == 0 && this.activeKey != 'doc') {
				if (!this.isDetail) {
					this.selectFiles = []
					this.selectOperation()
					const topId = this.activeKey === 'share' || this.activeKey === 'shareToMe' ? e.id : ''
					this.topId = topId
					uni.navigateTo({
						url: './detail?config=' + JSON.stringify({
							...e,
							activeKey: this.activeKey,
							changeStyle: this.changeStyle,
							topId,
						}),
					})
				} else {
					this.parentId = e.id
					this.setTitle(e.fullName)
					this.pushTreeStack(e)
					this.resetList()
				}
				return
			}
			if (IMG_TYPE_LIST.includes(e.fileExtension)) {
				uni.previewImage({
					urls: [kingcmaioa.getAuthImgUrl(e.uploaderUrl, false)],
					fail: () => uni.showToast({
						title: '预览图片失败',
						icon: 'none'
					})
				})
				return
			}
			if (this.activeKey != 'trash') {
				const fileName = e.fullName || e.name || ''
				// #ifdef MP
				this.downLoad([e.id], 'preview')
				// #endif
				// #ifndef H5 || MP
				if (isPreviewableByOpenDocument(fileName) || isImageFilename(fileName)) {
					this.downLoad([e.id], 'preview')
				} else {
					this.downLoad([e.id], 'download')
				}
				// #endif
				// #ifdef H5
				this.downLoad([e.id])
				// #endif
			}
		},
		// ---- 下载 / 预览 ----

		/**
		 * 打包下载
		 * @param {string[]|string} [id] 文件 id，默认 selectFiles
		 * @param {'preview'|'download'} [mode='download'] preview-先下载再打开；download-保存到本地
		 */
		downLoad(id, mode = 'download') {
			packDownload(buildDownloadPackPayload(id || this.selectFiles)).then(res => {
				handlePackDownloadResult(this, res.data, mode)
			}).catch(() => {})
		},
		downloadFile(data) {
			downloadFileToDevice(this, data)
		},
		previewFile(item) {
			previewPackFile(this, item)
		},
		// ---- 上传 ----

		/** 获取页面上的 FileUpload 实例 */
		_getUploadRef() {
			return this.$refs.lsjUploadRef
		},
		/**
		 * 统一上传入口
		 * @param {Object} [options]
		 * @param {boolean} [options.pickFolder] 是否先弹出目录树（img/doc 根层上传）
		 */
		async startUpload({
			pickFolder = false
		} = {}) {
			if (pickFolder) {
				await this.dynamicName('upLoad')
				this.bottomfun('upLoad')
				this.showAddSelect = false
				return
			}
			this.showAddSelect = false
			// #ifdef MP-ALIPAY
			this._schedulePickFilesAndUpload()
			// #endif
			// #ifndef MP-ALIPAY
			this.pickFilesAndUpload()
			// #endif
		},
		/** AddFilePopup 直接上传（当前目录，不选树） */
		directUpload() {
			this.startUpload({
				pickFolder: false
			})
		},
		/** img/doc Tab：先选上传目录（兼容原 clickUpload） */
		async clickUpload() {
			this.startUpload({
				pickFolder: true
			})
		},
		/** 文件夹树确认后：选文件并上传 */
		performUpload() {
			// #ifdef MP-ALIPAY
			this.showFolderTree = false
			this._schedulePickFilesAndUpload()
			// #endif
			// #ifndef MP-ALIPAY
			this.pickFilesAndUpload()
			// #endif
		},
		// #ifdef MP-ALIPAY
		/**
		 * 支付宝：等弹层关闭后再唤起选文件
		 * @param {Object} [options]
		 * @param {string|number} [options.parentId]
		 */
		_schedulePickFilesAndUpload(options = {}) {
			const run = () => this.pickFilesAndUpload(options)
			this.$nextTick(() => setTimeout(run, 350))
		},
		// #endif
		/** 唤起选文件并批量上传 */
		pickFilesAndUpload({
			parentId
		} = {}) {
			const uploader = this._getUploadRef()
			if (!uploader) return
			const accept = this.uploadAccept
			const chooseOptions = {
				formats: this.getFormats,
				success: (files) => {
					const invalidFiles = files.filter(file => !checkDocumentFileAccept(file, accept))
					if (invalidFiles.length) return this.$u.toast(this.getAcceptText)
					this.files = this.files.concat(files)
					files.forEach(file => {
						if (file.status === 'waiting' || file.status === 'fail') {
							this.uploadDocumentFile(file, {
								parentId
							})
						}
					})
				},
			}
			// #ifdef MP-ALIPAY
			chooseOptions.fail = (err) => {
				const msg = err?.errorMessage || err?.errMsg || ''
				if (msg && !/cancel|取消/i.test(msg)) {
					this.$u.toast(msg)
				}
			}
			// #endif
			// #ifndef MP-ALIPAY
			chooseOptions.fail = () => {}
			// #endif
			uploader.chooseFile(chooseOptions)
		},
		/** 上传单个文件到文档中心 */
		uploadDocumentFile(file, {
			parentId,
			showLoading = true,
			closeFolderTreeOnSuccess = true,
		} = {}) {
			const accept = this.uploadAccept
			if (!checkDocumentFileAccept(file, accept)) {
				this.$u.toast(this.getAcceptText)
				return
			}
			const uploader = this._getUploadRef()
			if (!uploader) return
			const token = uni.getStorageSync('token')
			if (showLoading) {
				uni.showLoading({
					title: '正在上传'
				})
			}
			uploader.upload({
				url: this.baseURL + DOCUMENT_UPLOAD_URL,
				file,
				name: 'file',
				method: 'post',
				header: buildDocumentUploadHeaders(token),
				formData: {
					parentId: resolveDocumentUploadParentId(this, parentId),
					fileName: file.name
				},
				onprogress: (e) => {
					file.status = e.status
					file.progress = e.progress
				},
				success: (e) => {
					file.status = 'success'
					const response = JSON.parse(e.result)
					if (showLoading) uni.hideLoading()
					if (response.code !== 200) return this.$u.toast(response.msg)
					this.onUploadSuccess(response, {
						closeFolderTree: closeFolderTreeOnSuccess
					})
				},
				fail: () => {
					if (showLoading) uni.hideLoading()
					file.status = 'fail'
					file.progress = 0
				}
			})
		},
		/** 上传成功后的统一反馈（AddFilePopup / 目录树上传共用） */
		onUploadSuccess(response, {
			closeFolderTree = true
		} = {}) {
			this.$u.toast(response.msg)
			setTimeout(() => {
				if (closeFolderTree) this.showFolderTree = false
				this.showAddSelect = false
				this.resetList()
			}, 1000)
		},
		/** @deprecated 使用 checkDocumentFileAccept，保留兼容 */
		checkAccept(file) {
			return checkDocumentFileAccept(file, this.uploadAccept)
		},
		/** @deprecated 使用 uploadDocumentFile 内部校验 */
		beforeUpload(file) {
			const isAccept = this.checkAccept(file)
			if (!isAccept) this.$u.toast(this.getAcceptText)
			return isAccept
		},
		/** @deprecated 使用 uploadDocumentFile */
		uploadHandle(file) {
			this.uploadDocumentFile(file)
		},
		// ---- 文件夹树 / 移动 / 复制 ----

		/** 打开文件夹树前重置选中状态 */
		resetFolderTreeSelection() {
			this.treeSelectFolder = []
			this.moveId = ''
			this.folderTreeSelectedId = ''
			this.folderTreeAutoSelect = false
		},
		/** 文件夹树节点选中：记录目标 parentId */
		nodeChange(item) {
			this.treeSelectFolder = [item.id]
			this.moveId = item.id == '-1' ? 0 : item.id
			if (this.showFolderTree) {
				this.folderTreeSelectedId = item.id
			}
		},
		/** 获取文件夹树：移动/复制打开 showApply，上传打开 showFolderTree */
		getFolderTree() {
			this._initApis()
			this.resetFolderTreeSelection()
			fetchFolderTree(this).then((tree) => {
				this.folderTreeList = tree
				if (this.actionType === 'upLoad') this.showFolderTree = true
				else this.showApply = true
			}).catch((err) => {
				this.$u.toast(err?.msg || err?.message || '获取文件夹失败')
			})
		},
		/** 确认移动或复制到目标文件夹 */
		processFiles(type) {
			this._initApis()
			const method = type === 'move' ? moveToFolder : copyToFolder
			method(this).then(res => {
				this.selectFiles = []
				this.$u.toast(res.msg)
				this.$nextTick(() => {
					this.close()
					this.resetList()
					if (this.moveId == 0) uni.$emit('refresh')
				})
			})
		},
		/** 设置文件夹树弹窗标题与操作类型（move / copy / upLoad） */
		dynamicName(e) {
			this.treeCollapseText = TREE_COLLAPSE_TEXT[e] || TREE_COLLAPSE_TEXT.move
			return this.treeCollapseText
		},
		// ---- 共享 ----

		/** 选人后提交共享 */
		shareSubmit(e) {
			this._initApis()
			submitShare(this, e).then(res => toastAndResetList(this, res.msg))
		},
		/** 单选共享时拉取已共享用户并打开选人组件 */
		shareUser() {
			this._initApis()
			loadSharedUserIds(this, this.selectFiles[0]).then((ids) => {
				this.usersSelectValue = ids
				openUserSelect(this)
			})
		},
		/** 取消共享（需二次确认） */
		cancelShare() {
			runWithConfirm(this, {
				title: '提示',
				content: '您确定要取消共享, 是否继续?',
				action: () => cancelShare({
					ids: this.selectFiles
				})
			}).then(({
				confirmed,
				res
			}) => {
				if (confirmed) toastAndResetList(this, res.msg)
			})
		},
		// ---- 删除 / 还原 ----

		/**
		 * 还原或删除选中文件
		 * @param {string} type revert-还原；delete-删除（回收站 Tab 下为彻底删除）
		 */
		recoveryOrDelete(type) {
			const data = {
				ids: this.selectFiles
			}
			let content = '确定要还原选中的文件吗'
			let method = recovery
			if (type !== 'revert') {
				content = '删除后，放入回收站!'
				method = batchDelete
				if (type === 'delete' && this.activeKey === 'trash') {
					content = '删除后数据无法恢复'
					method = trashDelete
				}
			}
			runWithConfirm(this, {
				title: '提示',
				content,
				action: () => method(JSON.stringify(data))
			}).then(({
				confirmed,
				res
			}) => {
				if (!confirmed) return
				this.$u.toast(res.msg)
				refreshListAfter(this, 1000)
			})
		},
		// ---- 新建 / 重命名 ----

		/** 外链/组件上传成功回调 */
		onCallback(e) {
			this.onUploadSuccess(e, {
				closeFolderTree: false
			})
		},
		/** 打开新建弹窗（新建文件夹 / 上传入口） */
		addFolder() {
			this.modalValue = ''
			this.showAddSelect = true
		},
		/** 新建弹窗选项：选择「新建文件夹」时打开输入框 */
		addSelect(item) {
			if (item == 'add') {
				this.modalValue = ''
				this.showAddSelect = false
				this.$refs.inputDialog.open('center')
				this.modalType = 'addFolder'
			}
		},
		/** 在目标目录下创建文件夹 */
		handleAddFolder() {
			this._initApis()
			const keepFolderPickerOpen = this.showFolderTree
			const parentId = this.treeSelectFolder[0] || this.parentId
			createFolder(this, {
				parentId
			}).then(res => {
				this.$u.toast(res.msg)
				this.$nextTick(() => {
					this.modalValue = ''
					this.modalType = 'restName'
					this.closeDialog()
					if (keepFolderPickerOpen) {
						fetchFolderTree(this).then((tree) => {
							if (res.data) {
								this.folderTreeSelectedId = res.data
								this.folderTreeAutoSelect = true
							}
							this.folderTreeList = tree
						})
						return
					}
					this.showFolderTree = false
					this.resetList()
				})
			})
		},
		/** 关闭重命名 / 新建文件夹输入弹窗 */
		closeDialog() {
			this.$refs.inputDialog.close()
		},
		/** 输入弹窗确认：根据 modalType 走新建文件夹或重命名 */
		restName(e) {
			const txt = this.modalType === 'addFolder' ? '文件夹名称不能为空' : '文件名不能为空'
			if (!this.modalValue) return this.$u.toast(txt)
			if (this.modalType === 'addFolder') return this.handleAddFolder()
			if (this.modalType === 'restName') return this.handleRestName()
		},
		/** 提交重命名请求 */
		handleRestName() {
			this._initApis()
			renameSelected(this).then(res => {
				this.$u.toast(res.msg)
				this.$nextTick(() => {
					this.selectFiles = []
					this.closeDialog()
					this.resetList()
				})
			})
		},
		// ---- 更多操作 / 弹窗关闭 ----

		/** 打开底部「更多」操作弹窗 */
		showMoreOperate() {
			this.showBottomPopup = true
		},
		/** 更多弹窗选中项：设置树弹窗文案并分发到底栏操作 */
		async handleMore(e) {
			await this.dynamicName(e)
			this.bottomfun(e)
			this.showBottomPopup = false
		},
		/** 关闭文件夹树、打标签等侧滑弹层并重置相关状态 */
		close() {
			this.showApply = false
			this.showFolderTree = false
			this.showTagPoup = false
			this.treeSelectFolder = []
			this.moveId = ''
			this.folderTreeSelectedId = ''
			this.folderTreeAutoSelect = false
			this._syncTagFilterChecked()
		},
	},
	/** 组件销毁时清除标签筛选防抖定时器 */
	beforeDestroy() {
		clearTimeout(this.debounceTimer)
	}
}

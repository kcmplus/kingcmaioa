/** 图片的扩展名 */
export const IMAGE_EXTS = Object.freeze([
	'png', 'jpg', 'jpeg', 'bmp', 'gif', 'webp', 'svg', 'tiff', 'ico',
])

/** uni.openDocument 预览的办公文档扩展名 */
export const PREVIEW_DOC_EXTS = Object.freeze([
	'doc', 'docx', 'xls', 'xlsx', 'ppt', 'pptx', 'pdf', 'txt',
])

/**
 *  Tab 下列表项应展示的时间字段
 * @type {Record<string, 'creatorTime'|'shareTime'|'deleteTime'>}
 */
export const TIME_FIELD_BY_ACTIVE_KEY = Object.freeze({
	all: 'creatorTime',
	recent: 'creatorTime',
	img: 'creatorTime',
	doc: 'creatorTime',
	share: 'shareTime',
	shareToMe: 'shareTime',
	trash: 'deleteTime',
})

/** 列表内联预览图片时使用的扩展名白名单（与 IMAGE_EXTS 子集，历史兼容） */
export const IMG_TYPE_LIST = ['png', 'jpg', 'jpeg', 'bmp', 'gif']

/**
 * 从文件名或扩展名字符串中解析出小写扩展名
 * @param {string} filenameOrExt 文件名或扩展名
 * @returns {string}
 */
export function normalizeExt(filenameOrExt) {
	if (!filenameOrExt || typeof filenameOrExt !== 'string') return ''
	const raw = filenameOrExt.includes('.') ?
		filenameOrExt.split('.').pop() :
		filenameOrExt
	return String(raw || '').toLowerCase()
}

/**
 * 判断文件名是否为图片类型
 * @param {string} filename
 * @returns {boolean}
 */
export function isImageFilename(filename) {
	const ext = normalizeExt(filename)
	return !!ext && IMAGE_EXTS.includes(ext)
}

/**
 * 判断是否可用 openDocument 打开预览
 * @param {string} filename
 * @returns {boolean}
 */
export function isPreviewableByOpenDocument(filename) {
	const ext = normalizeExt(filename)
	return !!ext && PREVIEW_DOC_EXTS.includes(ext)
}

/**
 * 根据当前 Tab code 获取列表时间字段名
 * @param {string} activeKey Tab 的 code（all / recent / img / doc / share / shareToMe / trash）
 * @returns {string} 接口字段名，默认 creatorTime
 */
export function getTimeFieldByActiveKey(activeKey) {
	return TIME_FIELD_BY_ACTIVE_KEY[activeKey] || 'creatorTime'
}

/**
 * 将上传组件的 accept 通配符转为逗号分隔的扩展名字符串
 * @param {string} accept 如 image/*、doc/*
 * @returns {string}
 */
export function resolveUploadFormats(accept) {
	let formats = accept || ''
	formats = formats.replace('image/*',
		'png,jpg,jpeg,bmp,gif,webp,psd,svg,tiff,ico,HEIC,HEIF,pdf')
	formats = formats.replace('doc/*',
		'txt,doc,docx,odt,rtf,html,md,epub,mobi,xls,xlsx,ppt,pptx,csv')
	return formats
}

/** 图片 / 文档 Tab 切换时对应的 uni 上传 accept */
export const TAB_ACCEPT_MAP = Object.freeze({
	img: 'image/*',
	doc: 'doc/*',
})

/** 文档中心上传接口路径 */
export const DOCUMENT_UPLOAD_URL = '/api/file/Document/Uploader'

/**
 * 「业务图片」根文件夹 id
 * 用于上传 accept 判断（与当前浏览的子目录 parentId 无关）
 */
export const BUSINESS_IMAGE_FOLDER_ID = '814880537029117125'

/**
 * 上传类型不符时的提示文案
 * @param {string} accept
 */
export function getDocumentAcceptText(accept) {
	if (accept?.includes('image/*')) return '请上传图片'
	return '请上传文档格式文件（如 Word、Excel、Pdf、Ppt、Txt等）'
}

/**
 * 校验文件扩展名是否符合 accept
 * @param {{ name?: string }} file
 * @param {string} accept
 */
export function checkDocumentFileAccept(file, accept) {
	if (!accept || accept === '*') return true
	const allowed = resolveUploadFormats(accept).toLowerCase().split(',').filter(Boolean)
	const fileType = file?.name?.includes('.') ?
		file.name.slice(file.name.lastIndexOf('.') + 1).toLowerCase() :
		''
	return allowed.includes(fileType)
}

/**
 * 解析上传目标 parentId：显式传入 > 树选中 > 当前浏览目录
 * @param {Object} ctx mixin 实例
 * @param {string|number} [overrideParentId]
 */
export function resolveDocumentUploadParentId(ctx, overrideParentId) {
	if (overrideParentId !== undefined && overrideParentId !== null && overrideParentId !== '') {
		return overrideParentId
	}
	const fromTree = ctx.treeSelectFolder?.[0]
	if (fromTree !== undefined && fromTree !== null && fromTree !== '') return fromTree
	return ctx.parentId ?? 0
}

/**
 * 文档中心上传请求头
 * @param {string} token
 */
export function buildDocumentUploadHeaders(token) {
	return {
		Authorization: token,
		uid: '27682',
		client: 'app',
		accountid: 'DP',
	}
}

/**
 * 根据 Tab 与入口分类根目录解析上传 accept
 * @param {Object} ctx 需含 activeKey、accept、categoryRootId（可选）
 */
export function resolveDocumentUploadAccept(ctx) {
	const rootId = String(ctx.categoryRootId || '')
	if (ctx.activeKey === 'img' || rootId === BUSINESS_IMAGE_FOLDER_ID) {
		return TAB_ACCEPT_MAP.img
	}
	if (ctx.activeKey === 'doc') return TAB_ACCEPT_MAP.doc
	return ctx.accept || ''
}

/**
 * img/doc Tab 在列表根层上传前需先选择目标文件夹
 * @param {string} activeKey
 */
export function shouldPickFolderBeforeUpload(activeKey) {
	return activeKey === 'img' || activeKey === 'doc'
}

/**
 * 文件夹树侧滑弹窗标题与确认按钮文案
 * @type {Record<'move'|'copy'|'upLoad', { name1: string, name2: string, type: string }>}
 */
export const TREE_COLLAPSE_TEXT = Object.freeze({
	move: {
		name1: '移动',
		name2: '移动到此',
		type: 'move',
	},
	copy: {
		name1: '复制',
		name2: '复制到此',
		type: 'copy',
	},
	upLoad: {
		name1: '文件存储位置',
		name2: '上传到此',
		type: 'upLoad',
	},
})

/** 批量打标签时认定为图片类的扩展名（大写） */
const BATCH_TAG_IMG = new Set([
	'JPEG', 'JPG', 'PNG', 'GIF', 'BMP', 'TIFF', 'WEBP', 'SVG', 'HEIF', 'HEIC', 'RAW', 'ICO', 'PSD',
])

/** 批量打标签时认定为文档类的扩展名（大写） */
const BATCH_TAG_DOC = new Set([
	'TXT', 'DOC', 'DOCX', 'ODT', 'RTF', 'HTML', 'MD', 'EPUB', 'MOBI', 'XLS', 'XLSX', 'PPT', 'PPTX', 'CSV',
	'PDF',
])

/**
 * 标签字典项复制一份并默认未勾选（用于筛选 / 打标签弹窗）
 * @param {Array} list
 * @returns {Array}
 */
export function mapTagsUnchecked(list) {
	return (Array.isArray(list) ? list : []).map(o => ({
		...o,
		checked: false,
	}))
}

/**
 * 从系统标签字典树中取指定 enCode 节点的 children
 * @param {Array} list 标签字典根列表
 * @param {string} enCode 如 SysTags / PicTags / DocTags
 * @returns {Array}
 */
export function getTagChildrenByEnCode(list, enCode) {
	return list.find(item => item.enCode === enCode)?.children || []
}

/**
 * 顶部标签筛选：将 mixin.tags 统一转为 id 数组
 * tags 在运行中可能是数组或逗号分隔字符串
 * @param {string|string[]|number[]} tags
 * @returns {Array}
 */
export function parseTagsToArray(tags) {
	return Array.isArray(tags) ? [...tags] : String(tags || '').split(',').filter(Boolean)
}

/**
 * 批量打标签前校验：选中项须为非文件夹且扩展名同属图片类或文档类
 * @param {Array<{ type: number, fileExtension?: string }>} selectedItems
 * @returns {'img'|'doc'|null} 可打标签的分类，不可打则 null
 */
export function resolveBatchTagCategory(selectedItems) {
	if (!selectedItems?.length) return null
	let category = null
	for (const item of selectedItems) {
		if (item.type === 0) return null
		const ext = (item.fileExtension || '').toUpperCase()
		const cat = BATCH_TAG_IMG.has(ext) ? 'img' : BATCH_TAG_DOC.has(ext) ? 'doc' : null
		if (!cat || (category && category !== cat)) return null
		category = cat
	}
	return category
}

// ---------------------------------------------------------------------------
// 列表查询
// ---------------------------------------------------------------------------

/**
 * 根据当前 Tab 项选择对应的列表接口方法
 * @param {{ code: string }} item curItem，含 Tab 的 code
 * @param {Object} apis 从 @/api/workFlow/document 注入的接口集合
 * @returns {Function} 列表请求函数
 */
export function pickListApiByCurrent(item, apis) {
	const selectCode = item.code
	switch (selectCode) {
		case 'all':
			return apis.getDocumentList
		case 'recent':
			return apis.getRecent
		case 'img':
		case 'doc':
			return apis.getDocumentListType
		case 'share':
			return apis.shareFolderList
		case 'shareToMe':
			return apis.shareTome
		case 'trash':
			return apis.trash
		default:
			return apis.getDocumentList
	}
}

/**
 * 组装列表查询参数（keyword、parentId 及额外字段）
 * @param {Object} params
 * @param {string} [params.keyword]
 * @param {string|number} [params.parentId]
 * @returns {Object}
 */
export function buildListQuery({
	keyword,
	parentId,
	...rest
}) {
	return {
		keyword: keyword ?? '',
		parentId: parentId ?? 0,
		...rest,
	}
}

/**
 * 为列表每一项附加统一展示的 time 字段（DocList 优先读 item.time）
 * @param {Array} list 接口返回的 list
 * @param {string} activeKey 当前 Tab code
 * @returns {Array}
 */
export function mapListTimeField(list, activeKey) {
	const useTime = getTimeFieldByActiveKey(activeKey)
	const src = Array.isArray(list) ? list : []
	return src.map((o) => ({
		...o,
		time: o ? o[useTime] : undefined,
	}))
}

// ---------------------------------------------------------------------------
// 列表刷新 / 确认弹窗
// ---------------------------------------------------------------------------

/**
 * 封装 uni.showModal 为 Promise
 * @param {Object} ctx 组件实例（未使用，保留签名兼容）
 * @param {Object} options
 * @param {string} [options.title]
 * @param {string} [options.content]
 * @returns {Promise<boolean>} 用户是否点击确定
 */
export function confirmModal(ctx, {
	title = '提示',
	content = ''
} = {}) {
	return new Promise((resolve) => {
		uni.showModal({
			title,
			content,
			success: (res) => resolve(!!res.confirm),
			fail: () => resolve(false),
		})
	})
}

/**
 * 二次确认后执行异步操作（删除、取消共享等）
 * @param {Object} ctx 组件实例
 * @param {Object} options
 * @param {string} options.title 弹窗标题
 * @param {string} options.content 弹窗内容
 * @param {Function} options.action 确认后执行的异步函数，应返回接口 Promise
 * @returns {Promise<{ confirmed: boolean, res?: any }>}
 */
export async function runWithConfirm(ctx, {
	title,
	content,
	action
}) {
	const ok = await confirmModal(ctx, {
		title,
		content
	})
	if (!ok) return {
		confirmed: false
	}
	const res = await action()
	return {
		confirmed: true,
		res
	}
}

/**
 * 清空选中状态并触发 mescroll 重新上拉加载
 * @param {Object} ctx mixin 组件实例，需含 mescroll、documentList、selectFiles
 */
export function refreshList(ctx) {
	ctx.$nextTick(() => {
		ctx.selectFiles = []
		ctx.selectFolder = []
		ctx.documentList = []
		ctx.keyword = ""
		ctx.tagIds = []
		if (ctx.mescroll && typeof ctx.mescroll.resetUpScroll === 'function') {
			ctx.mescroll.resetUpScroll()
		}
	})
}

/**
 * 延迟刷新列表（用于 toast 展示后再刷新）
 * @param {Object} ctx
 * @param {number} [delayMs=0] 延迟毫秒，0 表示立即刷新
 */
export function refreshListAfter(ctx, delayMs = 0) {
	if (delayMs > 0) return setTimeout(() => refreshList(ctx), delayMs)
	refreshList(ctx)
}

/**
 * 提示消息后刷新列表
 * @param {Object} ctx
 * @param {string} [msg] toast 文案
 */
export function toastAndResetList(ctx, msg) {
	if (msg) ctx.$u.toast(msg)
	refreshList(ctx)
}

// ---------------------------------------------------------------------------
// 下载 / 预览
// ---------------------------------------------------------------------------

/**
 * 打包下载接口请求体
 * @param {string[]} ids 文件 id 列表
 * @returns {string}
 */
export function buildDownloadPackPayload(ids) {
	return JSON.stringify({
		ids: ids || [],
	})
}

/**
 * 按模式处理 PackDownload 结果（与 document-old/js/download.js 一致）
 * @param {Object} ctx
 * @param {{ url: string, name: string }} data
 * @param {'preview'|'download'} [mode='download']
 */
export function handlePackDownloadResult(ctx, data, mode = 'download') {
	// #ifdef H5
	const fileUrl = ctx.baseURL + data.url + '&name=' + encodeURI(data.name)
	window.location.href = fileUrl
	// #endif

	// #ifdef MP
	ctx.previewFile(data)
	// #endif

	// #ifndef H5 || MP
	if (mode === 'preview') {
		ctx.previewFile(data)
	} else {
		ctx.downloadFile(data)
	}
	// #endif
}

/** App 端下载到设备 */
export function downloadFileToDevice(ctx, data) {
	const {
		url,
		name
	} = data || {}
	if (!url || !name) return ctx.$u.toast('文件下载失败')

	const openDocument = (filePath, fileType) => {
		uni.openDocument({
			filePath,
			fileType,
			showMenu: true,
			success: () => {},
			fail: () => ctx.$u.toast('文件打开失败'),
		})
	}

	uni.downloadFile({
		url: `${ctx.baseURL}${url}&name=${name}`,
		success: (res) => {
			if (res.statusCode !== 200) return ctx.$u.toast('文件下载失败')

			// #ifdef APP-HARMONY
			openDocument(res.tempFilePath)
			// #endif

			// #ifndef APP-HARMONY
			if (typeof plus !== 'undefined' && plus.os && plus.os.name == 'iOS') {
				openDocument(res.tempFilePath)
				return
			}
			uni.saveFile({
				tempFilePath: res.tempFilePath,
				success: (red) => {
					uni.showToast({
						icon: 'none',
						mask: true,
						title: '文件已保存：' + red.savedFilePath,
						duration: 3000,
					})
				},
				fail: () => {},
			})
			// #endif
		},
		fail: () => ctx.$u.toast('文件下载失败'),
	})
}

/** 小程序 / 预览模式：先下载再 openDocument / previewImage */
export function previewPackFile(ctx, item) {
	const isDoc = isPreviewableByOpenDocument(item && item.name)
	const isImage = isImageFilename(item && item.name)
	if (!isDoc && !isImage) return ctx.$u.toast('该文件类型无法打开')

	const fileType = normalizeExt(item && item.name)
	const url = `${ctx.baseURL}${item.url}&name=${encodeURIComponent(item.name)}`

	uni.showLoading({
		title: '加载中...'
	})
	uni.downloadFile({
		url,
		timeout: 60000,
		success: (res) => {
			uni.hideLoading()
			if (res.statusCode !== 200) return ctx.$u.toast('文件下载失败（' + res.statusCode + '）')
			if (!res.tempFilePath) return ctx.$u.toast('文件获取失败')

			if (isDoc) {
				uni.openDocument({
					filePath: res.tempFilePath,
					fileType,
					showMenu: true,
					fail: (err) => {
						if (err.errMsg && err.errMsg.includes('file data is empty')) {
							return ctx.$u.toast('文件内容为空，无法打开')
						}
						ctx.$u.toast('该文件类型无法打开')
					},
				})
				return
			}
			if (isImage) {
				uni.previewImage({
					urls: [res.tempFilePath],
					fail: () =>
						uni.showToast({
							title: '预览图片失败',
							icon: 'none',
						}),
				})
			}
		},
		fail: () => {
			uni.hideLoading()
			ctx.$u.toast('该文件类型无法打开')
		},
	})
}

// ---------------------------------------------------------------------------
// 文件夹
// ---------------------------------------------------------------------------

/**
 * 拉取文件夹树并补充图标字段
 * img/doc Tab 时 id 传空字符串以拉取分类根树；其余 Tab 传当前 parentId
 * @param {Object} ctx 需含 activeKey、parentId、selectFiles、_apis.folderTree
 * @returns {Promise<Array>} 树形数据
 */
export async function fetchFolderTree(ctx) {
	const data = {
		id: ctx.activeKey == 'img' || ctx.activeKey == 'doc' ? '' : ctx.parentId,
		ids: ctx.selectFiles,
		type: ctx.activeKey
	}
	const res = await ctx._apis.folderTree(data)
	const list = (res && res.data && res.data.list) ? res.data.list : []
	const tree = JSON.parse(JSON.stringify(list)) || []
	const loop = (arr) => {
		arr.forEach((o) => {
			o.icon = 'icon-ym icon-ym-folder'
			if (o && o.children && Array.isArray(o.children)) loop(o.children)
		})
	}
	loop(tree)
	return tree
}

/**
 * 批量移动到目标文件夹
 * @param {Object} ctx 需含 selectFiles、moveId、_apis.folderMove
 */
export async function moveToFolder(ctx) {
	const data = {
		ids: ctx.selectFiles,
		id: ctx.moveId,
	}
	return ctx._apis.folderMove(data)
}

/**
 * 批量复制到目标文件夹
 * @param {Object} ctx 需含 selectFiles、moveId、_apis.folderCopy
 */
export async function copyToFolder(ctx) {
	const data = {
		ids: ctx.selectFiles,
		id: ctx.moveId,
	}
	return ctx._apis.folderCopy(data)
}

/**
 * 在指定 parentId 下新建文件夹
 * @param {Object} ctx 需含 parentId、modalValue、_apis.addFolder
 * @param {Object} [parameter] 覆盖 parentId 等字段（如树选择的上传目录）
 */
export async function createFolder(ctx, parameter) {
	const item = {
		id: '',
		parentId: ctx.parentId,
		type: 0,
		fullName: ctx.modalValue,
		...parameter
	}
	return ctx._apis.addFolder(item)
}

// ---------------------------------------------------------------------------
// 选择 / 批量栏 / 重命名 / 共享
// ---------------------------------------------------------------------------

/**
 * 是否展示顶/底批量操作栏（平台与 Tab 差异）
 * @param {Object} options
 * @param {{ code: string }} options.curItem 当前 Tab 项
 * @param {string} options.platform uni.getSystemInfoSync().platform
 * @returns {boolean}
 */
export function shouldShowBatchActionBar({
	curItem,
	platform
}) {
	return true
}

/**
 * 提交重命名：从当前列表匹配选中项组装 payload
 * parentId 须取被重命名文件自身的 parentId，不能用页面浏览目录 ctx.parentId
 * （recent/img/doc 等 Tab 下 ctx.parentId 固定为 0）
 * @param {Object} ctx 需含 documentList、selectFiles、selectedItems、modalValue、_apis.resetFileName
 */
export async function renameSelected(ctx) {
	const selectedId = ctx.selectFiles?.[0]
	if (!selectedId) return
	const item = (ctx.documentList || []).find(o => o && o.id === selectedId) ||
		ctx.selectedItems?.find(o => o && o.id === selectedId)
	const payload = item ? {
		id: item.id,
		parentId: item.parentId ?? 0,
		type: item.type,
		fullName: ctx.modalValue,
	} : {
		id: selectedId,
		parentId: ctx.selectedItems?.[0]?.parentId ?? ctx.parentId ?? 0,
		fullName: ctx.modalValue,
	}
	return ctx._apis.resetFileName(payload)
}

/**
 * 将 selectedIds 同步到列表项的 checked 字段（Vue2 需通过 setter 触发 $set）
 * @param {Object} options
 * @param {Array} options.items documentList
 * @param {string[]} options.selectedIds selectFiles
 * @param {Function} options.setter (obj, key, val) => void
 */
export function syncCheckedToItems({
	items,
	selectedIds,
	setter
}) {
	const list = Array.isArray(items) ? items : []
	const selected = Array.isArray(selectedIds) ? selectedIds : []
	const set = typeof setter === 'function' ? setter : (obj, key, val) => (obj[key] = val)

	for (let i = 0; i < list.length; i++) {
		const item = list[i]
		const checked = selected.includes(item && item.id)
		set(item, 'checked', checked)
	}
}

/**
 * 全选：收集当前列表所有项 id
 * @param {Object} options
 * @param {Array} options.items documentList
 * @returns {string[]}
 */
export function buildSelectedIdsForAll({
	items
}) {
	const list = Array.isArray(items) ? items : []
	const ids = []
	for (let i = 0; i < list.length; i++) {
		const item = list[i]
		if (item && item.id != null) ids.push(item.id)
	}
	return ids
}

/**
 * 根据 Tab 与选中数量选择共享接口（新建共享 vs 调整已共享人员）
 * @param {Object} ctx 需含 curItem、selectFiles、_apis
 * @returns {Function}
 */
export function pickShareSubmitApi(ctx) {
	return (ctx.curItem.code === 'share' || ctx.selectFiles.length === 1) ?
		ctx._apis.shareAdjustment :
		ctx._apis.shareFolder
}

/**
 * 提交共享：将选中文件共享给指定用户
 * @param {Object} ctx
 * @param {string|string[]} userIds 选人组件返回值
 */
export async function submitShare(ctx, userIds) {
	const api = pickShareSubmitApi(ctx)
	const data = {
		ids: ctx.selectFiles,
		userIds,
	}
	return api(data)
}

/**
 * 查询单个文件已共享的用户 id 列表（用于回显选人组件）
 * @param {Object} ctx
 * @param {string} fileId
 * @returns {Promise<string[]>}
 */
export async function loadSharedUserIds(ctx, fileId) {
	const res = await ctx._apis.shareUser(fileId)
	const list = res && res.data && Array.isArray(res.data.list) ? res.data.list : []
	return list.map((item) => item.shareUserId).filter(Boolean)
}

/**
 * 打开 KingcmaioaUsersSelect 选人弹窗
 * @param {Object} ctx 需含 $refs.KingcmaioaUsersSelect
 */
export function openUserSelect(ctx) {
	ctx.$nextTick(() => {
		ctx.$refs.KingcmaioaUsersSelect.openSelect()
	})
}

// ---------------------------------------------------------------------------
// API 封装 / 底部操作分发
// ---------------------------------------------------------------------------

/**
 * 在页面 ctx 上挂载文档 API 封装（懒加载，挂到 ctx._apis）
 * @param {Object} ctx mixin 组件实例
 * @param {Object} deps 从 @/api/workFlow/document 传入的原始接口方法
 * @returns {Object} 含 loadCurrentName 等扩展方法的 apis 对象
 */
export function createDocumentApis(ctx, deps) {
	const apis = {
		...(deps || {})
	}
	/** 拉取当前选中第一项的文件名（重命名弹窗回显） */
	apis.loadCurrentName = async () => {
		const id = ctx.selectFiles && ctx.selectFiles[0]
		if (!id) return ''
		if (typeof apis.fileDetail !== 'function') return ''
		const res = await apis.fileDetail(id)
		return (res && res.data && res.data.fullName) ? res.data.fullName : ''
	}
	return apis
}

/**
 * 底部批量操作栏按钮与「更多」菜单的统一处理器映射
 * 由 mixin.bottomfun(type) 按 type 查找并调用
 * @param {Object} ctx mixin 组件实例
 * @returns {Record<string, Function>} 如 down / restName / delete / move / copy / upLoad 等
 */
export function createDocumentActionHandlers(ctx) {
	/** 打开选人组件（共享） */
	const openUserSelectHandler = () => {
		ctx.usersSelectValue = ''
		ctx.$nextTick(() => {
			ctx.$refs.KingcmaioaUsersSelect.openSelect()
		})
	}

	/** 取消批量选择并同步列表勾选状态 */
	const clearSelection = () => {
		ctx.selectFiles = []
		ctx.selectOperation(ctx.selectFiles)
	}

	/**
	 * 打开重命名弹窗：先用列表项名称回显，再尝试接口拉取最新名称
	 */
	const openRenameDialog = async () => {
		const id = ctx.selectFiles[0]
		if (!id) return
		ctx._initApis()
		ctx.modalValue = ctx.selectedItems?.[0]?.fullName || ''
		ctx.modalType = 'restName'
		try {
			const name = await ctx._apis.loadCurrentName()
			if (name) ctx.modalValue = name
		} catch {}
		ctx.$nextTick(() => {
			ctx.$refs.inputDialog.open()
		})
	}

	return {
		/** 下载 / 预览（打包） */
		down() {
			ctx.downLoad(undefined, 'download')
		},
		preview() {
			ctx.downLoad(undefined, 'preview')
		},
		/** 重命名：打开输入弹窗 */
		restName() {
			return openRenameDialog()
		},
		/** 全选 / 取消全选 */
		checkAll() {
			ctx.checkedAllFun()
		},
		/** 回收站还原 */
		revert() {
			ctx.recoveryOrDelete('revert')
		},
		/** 删除（普通 Tab 进回收站；回收站 Tab 彻底删除） */
		delete() {
			ctx.recoveryOrDelete('delete')
		},
		/** 共享：单选先拉已共享用户再选人；多选直接选人 */
		share() {
			if (ctx.selectFiles.length > 1) return openUserSelectHandler()
			ctx.shareUser()
			openUserSelectHandler()
		},
		/** 取消共享 */
		shareCancel() {
			return ctx.cancelShare()
		},
		/** 移动到文件夹 */
		move() {
			ctx.getFolderTree('move')
		},
		/** 复制到文件夹 */
		copy() {
			ctx.getFolderTree('copy')
		},
		/** 选择上传目标文件夹 */
		upLoad() {
			ctx.getFolderTree('upLoad')
		},
		/** 批量打标签 */
		tag() {
			ctx.handletagsData()
		},
		/** 取消批量选择 */
		cancel() {
			clearSelection()
		}
	}
}

/**
 * 批量操作底栏按钮配置
 * @param {string} activeKey 当前分类 code
 * @param {number} selectedCount 已选文件数
 * @param {{ isDetail?: boolean }} options
 */

/** 小程序底栏展示「预览」；鸿蒙与 iOS/Android 一样展示「下载」 */
export function usePreviewMode() {
	// #ifdef MP
	return true
	// #endif
	// #ifndef MP
	return false
	// #endif
}

function action(code, icon, label) {
	return {
		code,
		icon,
		label
	}
}

const PREVIEW_ACTION = action('preview', 'icon-ym icon-ym-app-download', '预览')
const DOWNLOAD_ACTION = action('down', 'icon-ym icon-ym-app-download', '下载')

/** 预览模式：单选时展示「预览」 */
function appendPreviewAction(actions, selectedCount, isPreview) {
	if (isPreview && selectedCount === 1) actions.push(PREVIEW_ACTION)
}

/** 非预览模式，或 shareToMe 等需单独展示「下载」 */
function appendDownloadAction(actions, selectedCount) {
	if (selectedCount > 0) actions.push(DOWNLOAD_ACTION)
}

export function getBottomActions(activeKey, selectedCount, options = {}) {
	const {
		isDetail = false
	} = options
	const isPreview = usePreviewMode()
	const count = selectedCount || 0
	const actions = []
	const isImgDoc = activeKey === 'img' || activeKey === 'doc'
	const isAll = activeKey === 'all'

	if (activeKey === 'recent') {
		actions.push(action('share', 'icon-ym icon-ym-app-share', '共享'))
		if (isPreview) {
			appendPreviewAction(actions, count, isPreview)
		} else {
			appendDownloadAction(actions, count)
		}
	}

	if (isImgDoc || isAll) {
		if (isPreview) {
			appendPreviewAction(actions, count, isPreview)
		} else {
			appendDownloadAction(actions, count)
		}
		actions.push(action('share', 'icon-ym icon-ym-app-share', '共享'))
		actions.push(action('delete', 'icon-ym icon-ym-app-delete', '删除'))
		if (count === 1) actions.push(action('restName', 'icon-ym icon-ym-app-rename', '重命名'))
		if (isDetail ? isAll : isImgDoc) {
			actions.push(action('more', 'icon-ym icon-ym-more', '更多'))
		}
	}

	if (activeKey === 'share') {
		actions.push(action('shareCancel', 'icon-ym icon-ym-app-share', '取消共享'))
		if (count === 1) actions.push(action('share', 'icon-ym icon-ym-app-share', '共享'))
	}

	if (activeKey === 'trash') {
		actions.push(action('revert', 'icon-ym icon-ym-recovery', '还原'))
		actions.push(action('delete', 'icon-ym icon-ym-app-delete', '删除'))
	}

	if (activeKey === 'shareToMe') {
		appendPreviewAction(actions, count, isPreview)
		appendDownloadAction(actions, count)
	}

	return actions
}

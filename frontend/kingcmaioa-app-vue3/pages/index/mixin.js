import {
	useChatStore
} from '@/store/modules/chat'
export default {
	onShow() {
		this.setTabBarBadge()
	},
	methods: {
		JumpApply(item) {
			if (item.type == 1) {
				getChildList(item.id).then(res => {
					this.listChild = res.data || []
					this.handleProperty(this.listChild)
					this.$nextTick(() => {
						uni.navigateTo({
							url: "/pages/apply/catalog/index?config=" +
								this.kingcmaioa.base64.encode(JSON.stringify(this.listChild[0])),
							fail: (err) => {
								this.$u.toast("暂无此页面");
							},
						});
					})
				})
				return;
			}
			let url = ''
			// 2-页面 11-回传表单
			if (item.type == 2 || item.type == 11) {
				if (!item.pageAddress) {
					this.$u.toast("暂无此页面");
					return;
				}
				url = item.pageAddress + "?menuId=" + item.id + "&fullName=" + item.fullName
			}
			//  3-在线表单 9-流程
			if (item.type == 3 || item.type == 9) {
				if (!item.moduleId) {
					this.$u.toast("暂无此页面");
					return;
				}
				url = "/pages/apply/dynamicModel/index?config=" + this.kingcmaioa.base64.encode(JSON.stringify(item))
			}
			// 外链
			if (item.type == 7) {
				if (!item.pageAddress) {
					this.$u.toast("暂无此页面");
					return;
				}
				url = "/pages/apply/externalLink/index?url=" + encodeURIComponent(item.pageAddress) + "&fullName=" +
					item.fullName + "&type=" + item.type
			}
			// 报表(原)
			if (item.type == 5) {
				if (!item.moduleId) {
					this.$u.toast("暂无此页面");
					return;
				}
				userInfo = uni.getStorageSync('userInfo') || {}
				const appCode = userInfo.systemCode
				const urlPre = encodeURIComponent(
					`${this.report}/preview.html?id=${item.moduleId}&token=${this.token}&appCode=${appCode}&page=1&from=menu`
				)
				url = "/pages/apply/externalLink/index?url=" + urlPre + "&fullName=" + item.fullName + "&type=" +
					item.type
			}
			// 报表
			if (item.type == 10) {
				if (!item.moduleId) {
					this.$u.toast("暂无此页面");
					return;
				}
				const urlPre = encodeURIComponent(
					`${this.pcURL}/reportPreview?id=${item.moduleId}&token=${this.token}&from=app`
				);
				url = "/pages/apply/externalLink/index?url=" + urlPre + "&fullName=" + item.fullName + "&type=" +
					item.type
			}
			// 门户
			if (item.type == 8) {
				if (!item.moduleId) {
					this.$u.toast("暂无此页面");
					return;
				}
				url = "/pages/portal/scanPortal/index?id=" + item.moduleId + "&portalType=1&fullName=" +
					item.fullName
			}
			if (!url) return;
			uni.navigateTo({
				url,
				fail: () => {
					this.$u.toast("暂无此页面");
				},
			});
		},
		setTabBarBadge() {
			const chatStore = useChatStore()
			const badgeNum = chatStore.getBadgeNum || 0
			if (badgeNum) {
				uni.setTabBarBadge({
					index: 2,
					text: badgeNum > 99 ? '99+' : badgeNum.toString()
				});
			} else {
				uni.removeTabBarBadge({
					index: 2
				});
			}
		}
	}
}

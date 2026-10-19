<template>
	<view class="message-v">
		<view class="nav-bar-box">
			<uni-nav-bar :fixed="true" :statusBar="true" :border="false" height="44px">
				<block #default>
					<view class="u-flex slot-wrap">
						<view class="title">{{$t('app.tabBar.message')}}</view>
						<view class="nav-icon u-m-l-10" @click="readAll">
							<text class="icon-ym icon-ym-clean" />
						</view>
					</view>
				</block>
			</uni-nav-bar>
		</view>
		<view class="notice-warp" :style="{'top':topSearch,'height':noticeWarpH+'px'}">
			<view class="search-box ">
				<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72"
					:show-action="false" @change="search" bg-color="#f0f2f6" shape="square">
				</u-search>
			</view>
			<view class="sticky-box-tabs">
				<view class="status-box">
					<view class="status-icon" @click="togglePopup">
						<uni-icons type="bars" size="22" color="#3C3C3C"></uni-icons>
					</view>
				</view>
				<view class="tabs-box">
					<u-tabs class="u-tab-box" :list="tablist" :current="current" @change="tabChange" :offset="offset"
						name="fullName">
					</u-tabs>
				</view>
			</view>
			<view class="filter-popup" v-show="showPopup">
				<view class="popup-mask" :style="{ top: popupMaskTop + 'px' }" @click="showPopup = false"></view>
				<view class="popup-container u-p-20">
					<view class="u-flex static-block">
						<view v-for="(item,index) in staticTagList" :key="index" class="tag" @click="handleClick(item)"
							:class="item.selected ? 'selected' : ''">
							{{item.name}}
						</view>
					</view>
					<view class="dynamic-block u-flex-col" v-if="current != 0 && dynamicTagList.length">
						<text class="tetle" style="text-align: left;">业务小类</text>
						<view class="u-flex static-block">
							<view v-for="(item,index) in dynamicTagList" :key="index" class="tag"
								@click="handleDynamicClick(item)" :class="item.selected ? 'selected' : ''">
								{{item.fullName}}
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<mescroll-body ref="mescrollRef" @init="mescrollInit" @down="downCallback" @up="upCallback" :down="downOption"
			:up="upOption" :bottombar="false" :top="mescrollTop">
			<view class="message-list">
				<view class="u-flex message-item u-border-bottom " v-for="(item, i) in list" :key="i"
					@click="detail(item)">
					<view class="message-item-img message-item-icon u-flex u-row-center" :class="item.enCode + '-icon'">
						<view v-if="item.enCode == 'app'" class="icon-ym icon-ym-route-appMenu"></view>
						<view v-else-if="item.enCode == 'flow'" class="icon-ym icon-ym-generator-flow"></view>
						<view v-else-if="item.enCode == 'sys'" class="icon-ym icon-ym-flow-node-system-task">
						</view>
						<view v-else-if="item.enCode == 'announce'" class="icon-ym icon-ym-generator-notice"></view>
						<view v-else class="icon-ym icon-ym-tree-normal1"></view>
						<text class="redDot" v-if="!item.isRead"></text>
					</view>
					<view class="message-item-txt">
						<view class="message-item-title u-flex">
							<text class="title u-line-1">{{item.title}}</text>
						</view>
						<view class="u-flex u-row-between message-item-cell">
							<text>{{item.releaseUser}}</text>
							<text
								class="u-font-24">{{item.releaseTime?$u.timeFormat(item.releaseTime, 'mm-dd hh:MM'):''}}</text>
						</view>
					</view>
				</view>
			</view>
		</mescroll-body>
	</view>
</template>

<script>
	import {
		getMessageList,
		getMessageDetail,
		checkInfo,
		getUnReadMsgNum,
		MessageAllRead,
		BusinessCategory,
		getMsgTabs
	} from '@/api/message.js'
	import resources from '@/libs/resources.js'
	import MescrollMixin from "@/uni_modules/mescroll-uni/components/mescroll-uni/mescroll-mixins.js";
	import {
		useChatStore
	} from '@/store/modules/chat'
	const chatStore = useChatStore()
	export default {
		mixins: [MescrollMixin],
		data() {
			return {
				// #ifdef MP-ALIPAY
				mescrollTop: uni.getSystemInfoSync().statusBarHeight + 150,
				// #endif
				// #ifndef MP-ALIPAY
				mescrollTop: 0,
				// #endif
				dynamicTagList: [],
				originalDynamicTagList: [], // 保存原始业务分类树形数据
				staticTagList: [{
					name: "未读",
					code: "unread",
					selected: true
				}, {
					name: "全部",
					code: "all",
					selected: false
				}, {
					name: "已读",
					code: "read",
					selected: false
				}, ],
				showPopup: false,
				topSearch: '80px',
				appTopHeight: 0,
				offset: [5, 8],
				downOption: {
					use: true,
					auto: true
				},
				upOption: {
					page: {
						num: 0,
						size: 20,
						time: null
					},
					empty: {
						use: true,
						icon: resources.message.nodata,
						tip: this.$t('common.noData'),
						fixed: false,
						top: "640rpx",
					},
					textNoMore: this.$t('app.apply.noMoreData'),
				},
				keyword: '',
				list: [],
				current: 0,
				tablist: [],
				isRead: 0,

				noticeWarpH: 0,
				categoryId: ""
			}
		},
		computed: {
			// 遮罩起始位置：与 notice-warp 底部对齐（iOS 上 boundingClientRect.bottom 不可靠）
			popupMaskTop() {
				return this.appTopHeight + this.noticeWarpH
			},
		},
		onLoad(option) {
			this.getBusinessCategory()
			this.getMsgTabs()
		},
		mounted() {
			this.getContentHeight()
		},
		onShow() {
			this.$nextTick(() => {
				this.mescroll.resetUpScroll();
			})
		},
		methods: {
			upCallback(page) {
				let query = {
					currentPage: page.num,
					pageSize: page.size,
					keyword: this.keyword,
					isRead: this.isRead,
					category: this.categoryId || ""
				}
				getMessageList(query, {
					load: page.num == 1
				}).then(res => {
					this.mescroll.endSuccess(res.data.list.length);
					if (page.num == 1) this.list = [];
					const list = res.data.list;
					this.list = this.list.concat(list);
				}).catch(() => {
					this.mescroll.endErr();
				})
			},
			getMsgTabs() {
				getMsgTabs(1).then(res => {
					let list = res.data?.list
					this.tablist = [{
						enCode: "all",
						fullName: "全部"
					}, ...list]
					this.$nextTick(() => {
						this.getUnReadMsgNum()
					})
				})
			},
			getUnReadMsgNum() {
				getUnReadMsgNum().then(res => {
					const data = res.data
					this.tablist.forEach((o, i) => {
						const item = this.tablist[i]
						if (item.enCode == 'all') item.count = data.unReadMsgNum
						if (item.enCode == 'app') item.count = data.unReadAppNum
						if (item.enCode == 'sys') item.count = data.unReadSysNum
						if (item.enCode == 'announce') item.count = data.unReadNoticNum
						if (item.enCode == 'flow') item.count = data.unReadFlowNum
						if (item.enCode == 'other') item.count = data.unReadOtherNum
					})
					chatStore.setMsgInfoNum(Number(data.unReadNum))
				})
			},
			//获取业务类别
			getBusinessCategory() {
				BusinessCategory().then(res => {
					this.originalDynamicTagList = res.data.list || [];
					this.updateDynamicTagListByCurrentTab();
				})
			},

			updateDynamicTagListByCurrentTab() {
				const currentTab = this.tablist[this.current];
				if (!currentTab || currentTab.enCode === 'all') {
					this.dynamicTagList = [];
					return;
				}
				const matched = this.originalDynamicTagList.find(o => o.enCode === currentTab.enCode);
				if (matched && matched.children) {
					this.dynamicTagList = matched.children.map(child => ({
						...child,
						selected: false
					}));
				} else {
					this.dynamicTagList = [];
				}
			},
			handleDynamicClick(item) {
				const isCurrentlySelected = item.selected === true;
				this.dynamicTagList = this.dynamicTagList.map(o => ({
					...o,
					selected: isCurrentlySelected ? false : (o.enCode === item.enCode)
				}));
				const selectedItem = this.dynamicTagList.find(o => o.selected);
				this.categoryId = selectedItem ? selectedItem.id : ""
				this.list = [];
				this.mescroll.resetUpScroll();
			},
			search() {
				this.searchTimer && clearTimeout(this.searchTimer)
				this.searchTimer = setTimeout(() => {
					this.list = [];
					this.mescroll.resetUpScroll();
				}, 300)
			},
			tabChange(e) {
				this.current = e
				this.categoryId = this.tablist[e]?.id
				this.updateDynamicTagListByCurrentTab();
				this.list = [];
				this.mescroll.resetUpScroll();
			},
			async getContentHeight() {
				const windowHeight = this.$u.sys().windowHeight;
				// 获取元素尺寸
				const [navBarHeight, noticeWarpRect, searchBoxRect, stickyBoxTabsRect] = await Promise.all([
					this.$uGetRect('.nav-bar-box'),
					this.$uGetRect('.notice-warp'),
					this.$uGetRect('.search-box'),
					this.$uGetRect('.sticky-box-tabs')
				]);

				// 计算高度
				const appTopHeight = navBarHeight.height;
				const searchBoxHeight = searchBoxRect.height;
				const stickyBoxTabsHeight = stickyBoxTabsRect.height;

				// 设置组件数据
				this.topSearch = `${appTopHeight}px`;
				this.appTopHeight = appTopHeight;
				this.noticeWarpH = searchBoxHeight + stickyBoxTabsHeight;
				this.mescrollTop = appTopHeight + searchBoxHeight + stickyBoxTabsHeight + 10;
			},
			readAll() {
				const query = {
					keyword: this.keyword,
					isRead: this.isRead
				}
				MessageAllRead(query).then(res => {
					if (this.isRead === 0) {
						this.list = [];
						this.mescroll.resetUpScroll();
					} else {
						for (let i = 0; i < this.list.length; i++) {
							this.$set(this.list[i], 'isRead', '1')
						}
					}
					this.getUnReadMsgNum()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					});
				})
			},
			togglePopup() {
				if (!this.showPopup && !this.noticeWarpH) {
					this.getContentHeight()
				}
				this.showPopup = !this.showPopup;
			},

			handleClick(item) {
				this.staticTagList = this.staticTagList.map(o => ({
					...o,
					selected: o.code === item.code
				}))
				if (item.code === 'all') this.isRead = ''
				else if (item.code === 'read') this.isRead = 1
				else if (item.code === 'unread') this.isRead = 0
				// 重置列表并刷新
				this.list = []
				this.mescroll.resetUpScroll()
			},
			detail(item) {
				if (item.type == 1 || item.type == 3) {
					if (!item.isRead) {
						item.isRead = 1
						chatStore.setMsgInfoNum()
						uni.$on('initUnReadMsgNum', () => {
							this.getUnReadMsgNum()
						})
					}
					uni.navigateTo({
						url: '/pages/message/messageDetail/index?id=' + item.id
					});
				} else {
					getMessageDetail(item.id).then(res => {
						if (!item.isRead) {
							item.isRead = 1
							chatStore.setMsgInfoNum()
							this.$nextTick(() => {
								this.getUnReadMsgNum()
							})
						}
						if (item.type == 6) {
							uni.showToast({
								title: '请至PC端查看详情',
								icon: 'none'
							});
							return
						}
						let data = res.data || {};
						let bodyText = data.bodyText ? JSON.parse(data.bodyText) : {};
						// 日程
						if (item.type == 4) {
							if (bodyText.type == 3) return
							let groupId = bodyText.groupId || ''
							uni.navigateTo({
								url: `/pages/workFlow/schedule/detail?groupId=${groupId}&id=${bodyText.id}`
							});
							return
						}
						// 表单
						if (item.type == 5) {
							const bodyText = res.data.bodyText ? JSON.parse(res.data.bodyText) : {};
							const formTemplateId = bodyText.formTemplateId || '';
							const formDataId = bodyText.formDataId || '';
							if (!formTemplateId || !formDataId) return;
							const config = {
								btnType: 'btn_edit',
								modelId: formTemplateId,
								menuId: '',
								id: formDataId,
								formPage: 'message'
							}
							const url = '/pages/apply/dynamicModel/form?config=' + this.kingcmaioa.base64.encode(JSON
								.stringify(config))
							uni.navigateTo({
								url: url
							})
							return
						}
						// 流程
						if (item.type == 2) {
							if (!data.bodyText) return;
							let config = {
								id: data.id,
								flowId: bodyText.flowId,
								opType: bodyText.opType,
								taskId: bodyText.taskId,
								operatorId: bodyText.operatorId,
							}
							if (item.flowType == 1) {
								checkInfo(config.operatorId || config.taskId, config.opType).then(res => {
									config.opType = res.data.opType;
									setTimeout(() => {
										uni.navigateTo({
											url: '/pages/workFlow/flowBefore/index?config=' +
												this.kingcmaioa.base64.encode(JSON.stringify(
													config))
										});
									}, 300)
								})
							} else {
								if (bodyText.type == 0) return
								let url = '/pages/workFlow/entrustAgent/index'
								let i = bodyText.type == 1 ? 0 : bodyText.type == 2 ? 1 : bodyText.type == 3 ? 2 :
									3
								setTimeout(() => {
									uni.navigateTo({
										url: url + '?index=' + i
									});
								}, 300)
							}
						}

					})
				}
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
		padding: 0 !important;
	}

	.message-v {
		height: 100%;

		:deep(.u-border-bottom):after {
			border-bottom-width: 0px
		}

		.u-tab-item {
			padding: 0px 24rpx !important;
		}

		.slot-wrap {
			.title {
				font-size: 32rpx;
				font-weight: bold;
			}

			.nav-icon {
				width: 44rpx;
				height: 44rpx;
				background: rgb(240, 242, 246);
				border-radius: 50%;
				display: flex;
				align-items: center;
				justify-content: center;

				text {
					font-size: 32rpx;
				}
			}
		}


		.sticky-box-tabs {
			width: 100%;
			display: flex;
			flex-direction: row;
			background-color: #fff;
			align-items: center;

			.tabs-box {
				width: 90%;
			}

			.status-box {
				width: 10%;
				text-align: center;
				padding: 28rpx 18rpx;

				.status-icon {
					width: 100%;
					align-items: center;
					font-size: 24rpx;
				}
			}
		}

		/* 弹窗样式 */
		.filter-popup {
			position: absolute;
			top: 100%;
			left: 0;
			right: 0;
			z-index: 1000;

			.popup-mask {
				position: fixed;
				left: 0;
				right: 0;
				bottom: 0;
				background-color: rgba(0, 0, 0, 0.3);
				z-index: 999;
			}

			.popup-container {
				position: relative;
				width: 100%;
				max-height: 600rpx;
				background-color: #fff;
				box-shadow: 0 16rpx 48rpx rgba(0, 0, 0, 0.1);
				z-index: 1000;
				overflow-y: auto;

				.static-block {
					width: 100%;
					flex-wrap: wrap;

					.tag {
						min-width: 140rpx;
						height: 66rpx;
						background-color: #f2f2f2;
						line-height: 66rpx;
						border-radius: 60rpx;
						margin-right: 20rpx;
						padding: 0rpx 30rpx;
					}

					.selected {
						color: #fff;
						background-color: #3B87F7;
					}
				}

				.dynamic-block {
					width: 100%;
					margin-top: 32rpx;

					.tetle {
						font-size: 28rpx;
						font-weight: 500;
						color: #303133;
						margin-bottom: 20rpx;
						display: block;
						text-align: left;
					}

					.static-block {
						display: flex;
						flex-wrap: wrap;
						align-items: center;
						gap: 20rpx; // 统一控制间距，替代 margin-right/margin-bottom

						.tag {
							flex-shrink: 0;
							padding: 0 32rpx;
							height: 66rpx;
							line-height: 66rpx;
							background-color: #f2f2f6;
							border-radius: 60rpx;
							font-size: 26rpx;
							color: #333;
							transition: all 0.2s;
							white-space: nowrap;

							&.selected {
								background-color: #3B87F7;
								color: #fff;
							}
						}
					}
				}
			}
		}

		.message-list {
			padding: 0 20rpx;
			background-color: #fff;

			.message-item {
				height: 132rpx;

				.message-item-img {
					width: 96rpx;
					height: 96rpx;
					margin-right: 16rpx;
					flex-shrink: 0;
					border-radius: 50%;
					background-color: #3B87F7;
					position: relative;

					.icon-ym {
						color: #fff;
						font-size: 50rpx;
					}

					&.app-icon {
						background-color: #46d9b7;
					}

					&.flow-icon {
						background-color: #f8a858;
					}

					&.sys-icon {
						background-color: #f76363;
					}

					&.announce-icon {
						background-color: #e09f0c;
					}

					&.schedule-icon {
						background-color: #77f;
					}

					&.form-icon {
						background-color: #ea7453;
					}

					&.other-icon {
						background-color: #5792f2;
					}

					.redDot {
						height: 16rpx;
						width: 16rpx;
						border-radius: 50%;
						background: #FE5146;
						display: inline-block;
						flex-shrink: 0;
						position: absolute;
						right: 2rpx;
						top: 2rpx;
					}
				}

				.message-item-txt {
					width: calc(100% - 112rpx);

					.message-item-title {
						line-height: 46rpx;
						margin-bottom: 6rpx;

						.title {
							font-size: 28rpx;
						}
					}

					.message-item-cell {
						color: #909399;
						font-size: 24rpx;
					}
				}
			}
		}
	}
</style>

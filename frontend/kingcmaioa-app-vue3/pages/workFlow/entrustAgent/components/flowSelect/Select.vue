<template>
	<u-popup class="kingcmaioa-tree-select-popup" :maskCloseAble="maskCloseAble" mode="right" :popup="false"
		v-model="showPopup" :safeAreaInsetBottom="safeAreaInsetBottom" width="100%" @close="handleClose">
		<view class="kingcmaioa-tree-select-body">
			<view class="kingcmaioa-tree-select-title">
				<text class="icon-ym icon-ym-report-icon-preview-pagePre u-font-40 backIcon"
					@click="handleCancel"></text>
				<view class="title">{{title || $t('app.my.flowSelect')}}</view>
			</view>
			<view class="kingcmaioa-tree-select-search">
				<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72"
					:show-action="false" @change="handleSearch" bg-color="#f0f2f6" shape="square">
				</u-search>
			</view>
			<view class="kingcmaioa-tree-selected">
				<view class="kingcmaioa-tree-selected-head">
					<view>{{$t('component.kingcmaioa.common.selected')}}</view>
					<view v-if="multiple" class="clear-btn" @click="cleanAll">{{$t('component.kingcmaioa.common.clearAll')}}
					</view>
				</view>
				<view class="kingcmaioa-tree-selected-box">
					<scroll-view scroll-y="true" style="max-height: 180rpx;height: 180rpx;">
						<view class="kingcmaioa-tree-selected-list">
							<view class="u-selectTag u-selectTag-flow" v-for="(list,index) in selectList" :key="index">
								<view class="kingcmaioa-tree-selected-content">
									<view class="name-box">
										<view class="name">{{list.fullName}}</view>
										<u-icon name="close" class="close" @click='delSelect(index)'></u-icon>
									</view>
									<view class="organize">{{list.organize || ''}}</view>
								</view>
							</view>
						</view>
					</scroll-view>
				</view>
			</view>
			<view class="sticky-tabs">
				<u-tabs ref="tabs" :list="tabsList" :current="tabIndex" @change="tabChange" :is-scroll="true"
					name="fullName">
				</u-tabs>
			</view>
			<view class="kingcmaioa-tree-select-tree">
				<scroll-view :style="{height: '100%'}" :refresher-enabled="false" :refresher-threshold="100"
					:scroll-with-animation='true' :refresher-triggered="triggered" @scrolltolower="handleScrollToLower"
					:scroll-y="true">
					<view class="lists_box list_top">
						<view class="list-cell-txt" v-for="(list,index) in list" :key="index"
							@click="handleNodeClick(list)">
							<view class="u-font-30 content">
								<view class="nameSty">{{list.fullName}}
								</view>
							</view>
						</view>
						<KingcmaioaEmpty v-if="list.length<1 && !loading"></KingcmaioaEmpty>
						<view v-if="loading" class="loading-tip">{{$t('common.loadingText')}}</view>
					</view>
				</scroll-view>
			</view>
			<!-- 底部按钮 -->
			<view class="kingcmaioa-tree-select-actions">
				<u-button class="buttom-btn" @click="handleCancel">{{$t('common.cancelText')}}</u-button>
				<u-button class="buttom-btn" type="primary" @click="handleConfirm">{{$t('common.okText')}}</u-button>
			</view>
		</view>
	</u-popup>
</template>

<script>
	import {
		getSystemList
	} from '@/api/system'
	import {
		getFlowSelector
	} from '@/api/workFlow/flowEngine'

	export default {
		props: {
			selectType: {
				type: String,
				default: 'all'
			},
			selectedData: {
				type: Array,
				default () {
					return [];
				}
			},
			// 通过双向绑定控制组件的弹出与收起
			modelValue: {
				type: Boolean,
				default: false
			},
			// 弹出的z-index值
			zIndex: {
				type: [String, Number],
				default: 0
			},
			safeAreaInsetBottom: {
				type: Boolean,
				default: false
			},
			// 是否允许通过点击遮罩关闭Picker
			maskCloseAble: {
				type: Boolean,
				default: true
			},
			// 多选
			multiple: {
				type: Boolean,
				default: false
			},
			// 顶部标题
			title: {
				type: String,
				default: ''
			},
		},
		data() {
			return {
				tabIndex: 0,
				tabsList: [],
				keyword: '',
				selectList: [],
				list: [],
				pagination: {
					currentPage: 1,
					pageSize: 20
				},
				total: 0,
				systemId: '',
				triggered: false,
				showPopup: false,
				loading: false,
				searchTimer: null
			};
		},
		watch: {
			modelValue: {
				immediate: true,
				handler(val) {
					this.showPopup = val;
					if (val) {
						// 每次打开弹窗时重置所有状态并刷新数据
						this.init();
					}
				}
			},
			showPopup(val) {
				// 同步父组件的v-model
				this.$emit('update:modelValue', val);
			}
		},
		created() {
			// 初始化时加载系统分类
			this.loadSystemList();
		},
		methods: {
			// 初始化弹窗数据
			async init() {
				// 重置选中项（根据传入的selectedData重新设置）
				this.selectList = JSON.parse(JSON.stringify(this.selectedData || []));
				// 重置搜索关键词
				this.keyword = '';
				// 重置分页
				this.resetPagination();
				// 清空列表数据
				this.list = [];
				// 重置选项卡索引
				this.tabIndex = 0;
				// 确保系统分类列表已加载
				if (!this.tabsList.length) {
					await this.loadSystemList();
				} else {
					// 更新当前系统ID
					this.updateSystemIdByTabIndex();
				}
				// 重新加载数据
				this.loadData();
			},
			// 加载系统分类列表
			loadSystemList() {
				return getSystemList().then(res => {
					this.tabsList = [{
						id: 0,
						encode: "all",
						fullName: "全部流程",
					}, ...res.data];
					this.updateSystemIdByTabIndex();
				}).catch(err => {
					console.error('加载系统分类失败', err);
				});
			},
			// 根据当前tab索引更新systemId
			updateSystemIdByTabIndex() {
				if (this.tabsList.length > this.tabIndex) {
					const currentTab = this.tabsList[this.tabIndex];
					this.systemId = !currentTab.id ? '' : currentTab.id;
				} else {
					this.systemId = '';
				}
			},
			// 重置分页参数
			resetPagination() {
				this.pagination = {
					currentPage: 1,
					pageSize: 20
				};
				this.total = 0;
			},
			// 加载流程列表数据
			loadData() {
				if (this.loading) return;
				this.loading = true;
				const query = {
					currentPage: this.pagination.currentPage,
					pageSize: this.pagination.pageSize,
					keyword: this.keyword,
					category: "", // 如果需要分类筛选可扩展
					isAuthority: 1,
					isDelegate: 1,
					systemId: this.systemId
				};
				getFlowSelector(query).then(res => {
					const list = res.data.list || [];
					list.map((o) => {
						o.fullName = o.fullName + '/' + o.enCode;
					});
					if (this.pagination.currentPage === 1) {
						this.list = list;
					} else {
						this.list = this.list.concat(list);
					}
					this.pagination = res.data.pagination;
					this.total = this.pagination.total;
				}).catch(err => {
					console.error('加载流程列表失败', err);
					if (this.pagination.currentPage === 1) this.list = [];
				}).finally(() => {
					this.loading = false;
				});
			},
			// 删除已选项
			delSelect(index) {
				this.selectList.splice(index, 1);
			},
			// 清空所有已选项
			cleanAll() {
				this.selectList = [];
			},
			// 点击某一项
			handleNodeClick(obj) {
				if (!this.multiple) this.selectList = [];
				const isExist = this.selectList.some(item => item.id === obj.id);
				if (!isExist) {
					this.selectList.push(obj);
				} else if (this.multiple) {
					// 多选模式下，如果已存在则移除（可选逻辑，目前不做移除，保持原样）
					// 可根据需求开启下面的代码
					// const index = this.selectList.findIndex(item => item.id === obj.id);
					// if (index !== -1) this.selectList.splice(index, 1);
				}
			},
			// 搜索处理（防抖）
			handleSearch() {
				this.searchTimer && clearTimeout(this.searchTimer);
				this.searchTimer = setTimeout(() => {
					this.resetPagination();
					this.list = [];
					this.loadData();
				}, 300);
			},
			// 切换选项卡
			tabChange(index) {
				if (this.tabIndex === index) return;
				this.tabIndex = index;
				this.updateSystemIdByTabIndex();
				this.resetPagination();
				this.list = [];
				this.loadData();
			},
			// 滚动到底部加载更多
			handleScrollToLower() {
				if (this.loading) return;
				if (this.pagination.currentPage * this.pagination.pageSize < this.total) {
					this.pagination.currentPage++;
					this.loadData();
				} else if (this.total > 0) {
					uni.showToast({
						title: this.$t('common.noMoreData'),
						icon: 'none'
					});
				}
			},
			// 确认选择
			handleConfirm() {
				this.$emit('confirm', this.selectList);
				this.closePopup();
			},
			// 取消选择
			handleCancel() {
				this.$emit('cancel');
				this.closePopup();
			},
			// 关闭弹窗（遮罩关闭时调用）
			handleClose() {
				this.closePopup();
			},
			// 关闭弹窗内部方法
			closePopup() {
				this.showPopup = false;
				// 清空搜索关键词，避免下次打开残留
				this.keyword = '';
			}
		}
	};
</script>

<style lang="scss">
	/* 原有样式保持不变，此处仅展示关键部分 */
	.lists_box {
		height: 100%;

		.list-cell-txt {
			display: flex;
			box-sizing: border-box;
			width: 100%;
			padding: 20rpx 32rpx;
			overflow: hidden;
			color: $u-content-color;
			font-size: 28rpx;
			line-height: 48rpx;
			background-color: #fff;
		}

		.loading-tip {
			text-align: center;
			padding: 20rpx;
			color: #999;
			font-size: 28rpx;
		}
	}

	/* #ifdef MP-ALIPAY */
	.kingcmaioa-tree-select-actions {
		position: fixed;
		bottom: 0;
	}

	.kingcmaioa-tree-select-body {
		height: 100%;
		display: flex;
		flex-direction: column;

		.kingcmaioa-tree-select-title {
			display: flex;
			align-items: center;
			height: 100rpx;
			padding: 0 16rpx !important;

			.backIcon {
				font-size: 40rpx;
				color: #000;
			}

			.title {
				flex: 1;
				text-align: center;
				padding-right: 40rpx;
				font-size: 32rpx;
			}
		}

		.kingcmaioa-tree-select-search {
			padding: 10px 12px;
		}

		.kingcmaioa-tree-selected {
			width: 100%;
			padding: 0 44rpx 0;

			.kingcmaioa-tree-selected-head {
				width: 100%;
				height: 60rpx;
				display: flex;
				justify-content: space-between;

				.clear-btn {
					color: #2979ff;
				}
			}

			.kingcmaioa-tree-selected-box {
				width: 100%;
				display: flex;
				border: 1rpx dashed #c0c4cc;

				.kingcmaioa-tree-selected-list {
					display: flex;
					justify-content: flex-start;
					flex-wrap: wrap;
					padding-top: 10rpx;

					.u-selectTag {
						width: 310rpx;
						border: 1px solid #2194fa;
						background-color: #e8f4fe;
						line-height: 40rpx;
						margin: 10rpx;
						padding-left: 10rpx;
						display: flex;
						align-items: center;
						border-radius: 8rpx;

						&.u-selectTag-flow {
							.kingcmaioa-tree-selected-content {
								width: 100%;
								margin-left: 0;
							}
						}

						.kingcmaioa-tree-selected-content {
							width: 74%;
							margin-left: 10rpx;

							.name-box {
								color: #353535;
								display: flex;

								.name {
									flex: 1;
									white-space: nowrap;
									overflow: hidden;
									text-overflow: ellipsis;
									font-size: 24rpx;
								}

								.close {
									width: 26px;
									padding-right: 8rpx;
									justify-content: flex-end;
									color: #2194fa;
								}
							}

							.organize {
								color: #a0a1a1;
								white-space: nowrap;
								overflow: hidden;
								text-overflow: ellipsis;
								font-size: 20rpx;
							}
						}
					}
				}
			}
		}

		.kingcmaioa-tree-select-tree {
			flex: 1;
			overflow: auto;
		}
	}

	/* #endif */

	.list-cell-txt {
		.content {
			width: 85%;
			margin-left: 15rpx;
		}
	}
</style>

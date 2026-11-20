<template>
	<u-popup class="kingcmaioa-tree-select-popup" :maskCloseAble="maskCloseAble" mode="right" v-model="showPopup"
		:safeAreaInsetBottom="safeAreaInsetBottom" @close="close" :z-index="uZIndex" width="100%">
		<view class="kingcmaioa-tree-select-body">
			<view class="kingcmaioa-tree-select-title">
				<text class="icon-ym icon-ym-report-icon-preview-pagePre u-font-40 backIcon" @tap="close"></text>
				<view class="title">选择用户</view>
			</view>
			<view class="kingcmaioa-tree-select-search">
				<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72"
					:show-action="false" @change="search()" bg-color="#f0f2f6" shape="square">
				</u-search>
			</view>
			<view class="kingcmaioa-tree-selected">
				<view class="kingcmaioa-tree-selected-head">
					<view>{{$t('component.kingcmaioa.common.selected')}}</view>
					<view v-if="multiple" class="clear-btn" @click="cleanAll">
						{{$t('component.kingcmaioa.common.clearAll')}}
					</view>
				</view>
				<view class="kingcmaioa-tree-selected-box">
					<scroll-view scroll-y="true" style="max-height: 240rpx;">
						<view class="kingcmaioa-tree-selected-list">
							<view class="u-selectTag" v-for="(list,index) in selectList" :key="index">
								<u-avatar class="avatar" :src="kingcmaioa.getAuthImgUrl(list.headIcon)" mode="circle"
									size="mini"></u-avatar>
								<view class="kingcmaioa-tree-selected-content">
									<view class="name-box">
										<view class="name">{{list.fullName}}</view>
										<u-icon name="close" class="close" @click='delSelect(index)'></u-icon>
									</view>
									<view class="organize">{{list.organize}}</view>
								</view>
							</view>
						</view>
					</scroll-view>
				</view>
			</view>
			<view class="listTitle" v-if="selectType !== 'all'">全部数据</view>
			<view class="kingcmaioa-tree-select-tree">
				<scroll-view class="scroll-view" :refresher-enabled="false" :refresher-threshold="100"
					:scroll-with-animation='true' :refresher-triggered="triggered" @scrolltolower="handleScrollToLower"
					:scroll-y="true">
					<view class="lists_box">
						<view class="list-cell-txt u-border-bottom" v-for="(list,index) in list" :key="index"
							@click="onSelect(list)">
							<u-avatar class="avatar" :src="kingcmaioa.getAuthImgUrl(list.headIcon)" mode="circle"
								size="default"></u-avatar>
							<view class="u-font-30 content">
								<view>{{list.fullName}}</view>
								<view class="organize">{{list.organize}}</view>
							</view>
						</view>
						<KingcmaioaEmpty v-if="list.length<1"></KingcmaioaEmpty>
					</view>
				</scroll-view>
			</view>
			<!-- 底部按钮 -->
			<view class="kingcmaioa-tree-select-actions">
				<u-button class="buttom-btn" @click="close()">{{$t('common.cancelText')}}</u-button>
				<u-button class="buttom-btn" type="primary" @click="handleConfirm">{{$t('common.okText')}}</u-button>
			</view>
		</view>
	</u-popup>
</template>
<script>
	/**
	 * tree-select 树形选择器
	 * @property {Boolean} v-model 布尔值变量，用于控制选择器的弹出与收起
	 * @property {Boolean} safe-area-inset-bottom 是否开启底部安全区适配(默认false)
	 * @property {String} cancel-color 取消按钮的颜色（默认#606266）
	 * @property {String} confirm-color 确认按钮的颜色(默认#2979ff)
	 * @property {String} confirm-text 确认按钮的文字
	 * @property {String} cancel-text 取消按钮的文字
	 * @property {Boolean} mask-close-able 是否允许通过点击遮罩关闭Picker(默认true)
	 * @property {String Number} z-index 弹出时的z-index值(默认10075)
	 * @event {Function} confirm 点击确定按钮，返回当前选择的值
	 */
	const defaultProps = {
		label: 'fullName',
		value: 'id',
		icon: 'icon',
		children: 'children'
	}
	import {
		getTaskUserList
	} from '@/api/workFlow/flowBefore'
	import kingcmaioa from '@/utils/kingcmaioa'

	export default {
		name: "comment-tree-select",
		props: {
			taskId: {
				type: String,
				default: ''
			},
			selectType: {
				type: String,
				default: 'all'
			},
			clearable: {
				type: Boolean,
				default: false
			},
			query: {
				type: Object,
				default: () => ({})
			},
			selectedData: {
				type: Array,
				default () {
					return [];
				}
			},
			// 是否显示边框
			border: {
				type: Boolean,
				default: true
			},
			// 通过双向绑定控制组件的弹出与收起
			modelValue: {
				type: Boolean,
				default: false
			},
			// "取消"按钮的颜色
			cancelColor: {
				type: String,
				default: '#606266'
			},
			// "确定"按钮的颜色
			confirmColor: {
				type: String,
				default: '#2979ff'
			},
			// 弹出的z-index值
			zIndex: {
				type: [String, Number],
				default: 999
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
			props: {
				type: Object,
				default: () => ({
					label: 'fullName',
					value: 'id',
					icon: 'icon',
					children: 'children',
					isLeaf: 'isLeaf'
				})
			},
			//多选
			multiple: {
				type: Boolean,
				default: false
			},
			// 顶部标题
			title: {
				type: String,
				default: ''
			},
			// 取消按钮的文字
			cancelText: {
				type: String,
				default: '取消'
			},
			// 确认按钮的文字
			confirmText: {
				type: String,
				default: '确认'
			}
		},
		data() {
			return {
				triggered: false,
				selectList: [],
				keyword: '',
				current: 0,
				list: [],
				pagination: {
					currentPage: 1,
					pageSize: 20
				},
				total: 0,
				height: 0,
				showPopup: false
			};
		},
		watch: {
			// 在select弹起的时候，重新初始化所有数据
			modelValue: {
				immediate: true,
				handler(val) {
					this.showPopup = val
					if (val) setTimeout(() => this.getInfoList(), 10);
				}
			},
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			},
			uZIndex() {
				// 如果用户有传递z-index值，优先使用
				return this.zIndex ? this.zIndex : this.$u.zIndex.popup;
			},
			realProps() {
				return {
					...defaultProps,
					...this.props
				}
			}
		},
		created() {
			setTimeout(() => {
				this.triggered = true;
			}, 1000)
		},
		methods: {
			handleScrollToLower() {
				this.getInfoList()
			},
			getInfoList() {
				this.pagination.keyword = this.keyword
				getTaskUserList(this.taskId, this.pagination).then(res => {
					const list = res.data.list;
					if (!list.length && this.pagination.currentPage != 1) return uni.showToast({
						title: '没有更多信息啦！',
						icon: 'none'
					});
					this.list = this.list.concat(list);
					this.pagination.currentPage++
				})
			},
			onSelect(list) {
				if (!this.multiple) this.selectList = []
				let flag = false;
				for (let i = 0; i < this.selectList.length; i++) {
					if (this.selectList[i].id === list.id) {
						flag = true;
						return
					}
				};
				!flag && this.selectList.push(list)
			},
			search() {
				this.searchTimer && clearTimeout(this.searchTimer)
				this.searchTimer = setTimeout(() => {
					this.pagination = {
						currentPage: 1,
						pageSize: 20
					}
					this.pagination.keyword = this.keyword
					getTaskUserList(this.taskId, this.pagination).then(res => {
						const list = res.data.list;
						this.list = list
						this.pagination = res.data.pagination
						this.total = this.pagination.total
					})
				}, 300)
			},
			delSelect(index) {
				this.selectList.splice(index, 1);
			},
			cleanAll() {
				this.selectList = [];
			},
			handleConfirm() {
				this.keyword = '';
				this.$emit('confirm', this.selectList);
				this.close();
			},
			close() {
				this.$emit('close');
			}
		}
	};
</script>
<style lang="scss">
	/* #ifdef MP-ALIPAY */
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
			padding: 0 20rpx 0;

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
				border-bottom: 1rpx solid #c0c4cc;

				.select-list {
					max-height: 150rpx;
					padding-top: 10rpx;
					justify-content: flex-start;
					flex-wrap: wrap;

					.u-selectTag {
						margin-bottom: 10rpx;
						margin-left: 10rpx;
					}
				}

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
								text-overflow: ellipsis
							}
						}
					}
				}

				.user-select-list {
					max-height: 240rpx;
					display: flex;
					justify-content: flex-start;
					flex-wrap: wrap;
					padding-top: 10rpx;
				}
			}
		}

		.kingcmaioa-tree-select-tree {
			flex: 1;
			overflow: auto;

			.list-box {
				height: 100%;

				.list-item {
					display: flex;
					width: 100%;
					padding: 0 10px;
					box-sizing: border-box;

					.radio-label {
						display: flex;
						width: 100%;
					}

					.list-item-content {
						flex: 1;
					}
				}
			}
		}
	}

	.kingcmaioa-tree-select-actions {
		position: fixed;
		bottom: 0;
	}

	/* #endif */
	.kingcmaioa-user-content {
		flex: 1;
		display: flex;
		flex-direction: column;

		.swiper-box {
			flex: 1;

		}
	}

	.listTitle {
		padding: 10rpx 30rpx;
		font-size: 32rpx;
	}

	.scroll-view {
		height: 100%;
	}

	.lists_box {
		height: 100%;

		.nodata {
			height: 100%;
			margin: auto;
			align-items: center;
			justify-content: center;
			color: #909399;
		}

		.list-cell-txt {
			display: flex;
			box-sizing: border-box;
			width: 100%;
			padding: 20rpx 32rpx;
			overflow: hidden;
			color: $u-content-color;
			font-size: 28rpx;
			line-height: 24px;
			background-color: #fff;

			.content {
				width: 85%;
				margin-left: 15rpx;

				.organize {
					white-space: nowrap;
					overflow: hidden; //超出的文本隐藏
					text-overflow: ellipsis
				}
			}
		}
	}
</style>

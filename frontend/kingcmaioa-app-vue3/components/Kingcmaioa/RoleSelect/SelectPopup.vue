<template>
	<u-popup class="kingcmaioa-tree-select-popup" mode="right" v-model="showPopup" @close="close" :z-index="uZIndex"
		width="100%">
		<view class="kingcmaioa-tree-select-body">
			<view class="kingcmaioa-tree-select-title">
				<text class="icon-ym icon-ym-report-icon-preview-pagePre backIcon" @tap="close()"></text>
				<view class="title">角色选择</view>
			</view>
			<view class="kingcmaioa-tree-select-search">
				<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72"
					:show-action="false" @change="handleSearch" bg-color="#f0f2f6" shape="square">
				</u-search>
			</view>
			<view class="kingcmaioa-tree-selected">
				<view class="kingcmaioa-tree-selected-head">
					<view>{{$t('component.kingcmaioa.common.selected')}}({{selectedList.length||0}})</view>
					<view v-if="multiple" class="clear-btn" @click="removeAll">
						{{$t('component.kingcmaioa.common.clearAll')}}
					</view>
				</view>
				<view class="kingcmaioa-tree-selected-box">
					<scroll-view scroll-y="true" class="select-list">
						<u-tag closeable @close="handleRemove(index)" v-for="(item,index) in selectedList" :key="index"
							:text="item.fullName" class="u-selectTag" />
					</scroll-view>
				</view>
			</view>
			<view class="kingcmaioa-tree-selected-line"></view>
			<view class="kingcmaioa-tree-selected-tabs">
				<view class="tab-item tab-item-active">用户角色</view>
			</view>
			<view class="kingcmaioa-tree-select-tree">
				<scroll-view :scroll-y="true" style="height: calc(100% - 88rpx)">
					<view class="kingcmaioa-selcet-list" v-if="options.length">
						<view class="kingcmaioa-selcet-cell" v-for="item in options" :key="item.id"
							@click="handleNodeClick(item)">
							<view class="kingcmaioa-selcet-cell-action">
								<lyCheckbox :type="multiple ? 'checkbox' : 'radio'"
									:checked="selectedIds.includes(item.id)" />
							</view>
							<view class="kingcmaioa-selcet-cell-name">
								{{item.fullName}}
							</view>
						</view>
					</view>
					<Empty class="h-full" v-else />
				</scroll-view>
			</view>
			<!-- 底部按钮 -->
			<view class="kingcmaioa-tree-select-actions">
				<u-button class="buttom-btn" @click="close()">{{$t('common.cancelText')}}</u-button>
				<u-button class="buttom-btn" type="primary" @click="handleConfirm()">{{$t('common.okText')}}</u-button>
			</view>
		</view>
	</u-popup>
</template>

<script>
	import lyCheckbox from '@/components/ly-tree/components/ly-checkbox.vue';
	import Empty from '../Empty/index.vue'

	export default {
		components: {
			lyCheckbox,
			Empty
		},
		props: {
			getOptions: {
				type: Function,
			},
			selectedData: {
				type: Array,
				default: () => []
			},
			// 通过双向绑定控制组件的弹出与收起
			modelValue: {
				type: Boolean,
				default: false
			},
			// 弹出的z-index值
			zIndex: {
				type: [String, Number],
				default: 99999
			},
			multiple: {
				type: Boolean,
				default: false
			}
		},
		data() {
			return {
				moving: false,
				selectedList: [],
				selectedIds: [],
				keyword: '',
				showPopup: false,
				options: [],
				cacheData: [],
			};
		},
		watch: {
			modelValue: {
				handler(val) {
					this.showPopup = val
					if (val) setTimeout(() => this.init(), 10);
				},
				immediate: true
			},
			selectedList: {
				handler(val) {
					this.selectedIds = val.map((o) => o.id);
				},
				deep: true
			},
		},
		computed: {
			uZIndex() {
				// 如果用户有传递z-index值，优先使用
				return this.zIndex ? this.zIndex : this.$u.zIndex.popup;
			},
		},
		methods: {
			init() {
				this.keyword = ''
				this.selectedList = JSON.parse(JSON.stringify(this.selectedData))
				if (this.getOptions) {
					this.getOptions().then(res => {
						this.options = res || []
						this.cacheData = res || []
					})
				} else {
					this.options = []
					this.cacheData = []
				}
			},
			handleNodeClick(data) {
				const index = this.selectedList.findIndex((o) => o.id === data.id);
				if (index !== -1) return this.selectedList.splice(index, 1);
				this.multiple ? this.selectedList.push(data) : (this.selectedList = [data]);
			},
			handleRemove(index) {
				this.selectedList.splice(index, 1);
			},
			removeAll() {
				this.selectedList = [];
			},
			handleConfirm() {
				this.$emit('confirm', this.selectedList, this.selectedIds);
				this.close();
			},
			close() {
				this.$emit('close');
			},
			handleSearch(val) {
				this.options = this.cacheData.filter((o) => o.fullName.includes(val));
			},
		}
	};
</script>
<style lang="scss">
	/* #ifdef MP-ALIPAY */
	.kingcmaioa-tree-select-actions {
		position: fixed;
		bottom: 0;
		height: 88rpx;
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
				border: 1rpx dashed #c0c4cc;
				height: 150rpx;

				.select-list {
					max-height: 150rpx;
					padding: 10rpx;
					justify-content: flex-start;
					flex-wrap: wrap;
					box-sizing: border-box;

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

				.user-select-list {
					max-height: 240rpx;
					display: flex;
					justify-content: flex-start;
					flex-wrap: wrap;
					padding-top: 10rpx;
				}
			}
		}

		.kingcmaioa-tree-selected-line {
			height: 20rpx;
			background-color: #eaecf0;
			margin-top: 8rpx;
		}

		.kingcmaioa-tree-selected-tabs {
			height: 70rpx;
			padding: 0 20rpx;
			border-bottom: 1rpx solid #e4e4e7;
			display: flex;
			align-items: center;

			.tab-item {
				line-height: 66rpx;
				margin-right: 30rpx;
				border-bottom: 4rpx solid transparent;

				&.tab-item-active {
					z-index: 1;
					color: #2979ff;
					border-bottom: 4rpx solid #2979ff;
				}
			}
		}

		.kingcmaioa-tree-select-tree {
			flex: 1;
			overflow: auto;

			.ly-tree {
				padding: 0 20rpx 20rpx;
			}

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

			.kingcmaioa-selcet-list {
				padding: 0 20rpx;
			}

			.kingcmaioa-selcet-cell {
				height: 70rpx;
				border-bottom: 1rpx solid #e4e4e7;
				display: flex;
				align-items: center;

				.kingcmaioa-selcet-cell-action {
					height: 70rpx;
					display: flex;
					align-items: center;
					position: relative;
					margin-right: 16rpx;
					flex-shrink: 0;

					.ly-radio,
					.ly-checkbox {
						padding-right: 0;
					}

					&::after {
						position: absolute;
						display: block;
						content: '';
						left: 0;
						top: 0;
						height: 100%;
						width: 100%;
						z-index: 1;
					}
				}

				.kingcmaioa-selcet-cell-avatar {
					margin-right: 10rpx;
				}

				.kingcmaioa-selcet-cell-icon {
					margin-right: 10rpx;
				}

				.kingcmaioa-selcet-cell-name {
					flex: 1;
					overflow: hidden;
					text-overflow: ellipsis;
					white-space: nowrap;
				}
			}
		}
	}

	/* #endif */
	.scroll-view {
		height: 100%;
	}
</style>

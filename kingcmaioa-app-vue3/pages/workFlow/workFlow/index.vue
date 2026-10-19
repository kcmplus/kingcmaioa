<template>
	<view class="workFlow-v">
		<u-sticky>
			<view class="workFlow_head">
				<view class="u-p-20">
					<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72"
						:show-action="false" @change="search" bg-color="#f0f2f6" shape="square" />
				</view>
				<CommonTabs :list="categoryList" @change="change" :current="current" ref="CommonTabs"></CommonTabs>
			</view>
		</u-sticky>
		<mescroll-body ref="mescrollRef" @down="downCallback" :down="downOption" :sticky="false" @up="upCallback"
			:up="upOption" :bottombar="false" @init="mescrollInit">
			<view class="workFlow-list u-m-t-20">
				<view class="part">
					<view class="caption u-line-1" v-if="list.length >= 1">
						{{ current === 0 ? "全部流程" : fullName }}
					</view>
					<view class="u-flex u-flex-wrap">
						<view class="item u-flex-col u-col-center" v-for="(child, ii) in list" :key="ii"
							@click="Jump(child)">
							<text class="u-font-40 item-icon" :class="child.icon"
								:style="{ background: child.iconBackground || '#008cff' }" />
							<text class="u-font-24 u-line-1 item-text">{{ child.fullName }}</text>
						</view>
					</view>
				</view>
			</view>
		</mescroll-body>
		<MultSelect :show="show" :list="selector" @confirm="confirm" @close="show = false" isFlow />
	</view>
</template>
<script>
	import {
		getFlowSelector,
		getFlowTodoCount
	} from "@/api/workFlow/flowEngine";
	import MultSelect from '@/components/MultSelect'
	import CommonTabs from '@/components/CommonTabs'
	import resources from "@/libs/resources.js";
	import MescrollMixin from "@/uni_modules/mescroll-uni/components/mescroll-uni/mescroll-mixins.js";
	import {
		useUserStore
	} from '@/store/modules/user'
	import {
		useBaseStore
	} from '@/store/modules/base'
	const baseStore = useBaseStore()
	export default {
		mixins: [MescrollMixin],
		components: {
			MultSelect,
			CommonTabs
		},
		data() {
			return {
				selector: [],
				show: false,
				activeFlow: {},
				count: 0,
				downOption: {
					use: true,
					auto: true,
				},
				className: "",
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
						top: "560rpx",
					},
					textNoMore: this.$t('app.apply.noMoreData'),
				},
				keyword: "",
				category: "",
				current: 0,
				categoryList: [],
				list: [],
				fullName: "",
				loading: false,
				userInfo: {}
			};
		},
		onLoad() {
			this.getPaymentMethodOptions();
			this.userInfo = uni.getStorageSync('userInfo') || {}
			this.setFlowTodoCount()
			this.getPaymentMethodOptions();
			this.list = [];
			this.keyword = ""
		},
		onUnload() {
			uni.$off("updateUsualList");
		},
		onHide() {
			this.restTabs()
		},
		methods: {
			restTabs() {
				this.current = 0;
				this.category = ""
			},
			change(i) {
				this.list = [];
				this.current = i
				this.category = this.categoryList[i].id || "";
				this.mescroll.resetUpScroll();
			},
			setFlowTodoCount() {
				const query = {
					flowCirculateType: [],
					flowDoneType: [],
					toBeReviewedType: [],
				}
				getFlowTodoCount(query).then((res) => {
					this.count = res.data.toBeReviewed || 0;
				})
			},
			upCallback(page) {
				let query = {
					currentPage: page.num,
					pageSize: page.size,
					keyword: this.keyword,
					category: this.category == 0 ? "" : this.category,
					flowType: 0,
					systemId: this.userInfo.systemId
				};
				this.loading = false;
				getFlowSelector(query, {
					load: page.num == 1,
				}).then((res) => {
					let resData = res.data.list || [];
					this.mescroll.endSuccess(resData.length);
					if (page.num == 1) this.list = [];
					const list = resData.map((o) => ({
						show: false,
						...o,
					}));
					this.list = this.list.concat(list);
					this.loading = true;
				}).catch(() => {
					this.mescroll.endErr();
				});
			},
			search() {
				this.searchTimer && clearTimeout(this.searchTimer);
				this.searchTimer = setTimeout(() => {
					this.list = [];
					this.mescroll.resetUpScroll();
				}, 300);
			},
			getPaymentMethodOptions() {
				baseStore.getDictionaryData({
					sort: "businessType",
				}).then((res) => {
					const firstItem = {
						fullName: "全部流程",
						id: ''
					}
					this.categoryList = [firstItem, ...(res || [])]
				});
			},
			confirm(e) {
				this.activeFlow = e[0];
				this.Jump();
			},
			Jump(item) {
				const config = {
					id: "",
					flowId: item.id,
					opType: "-1",
					isFlow: 1
				};
				uni.navigateTo({
					url: "/pages/workFlow/flowBefore/index?config=" +
						this.kingcmaioa.base64.encode(JSON.stringify(config))
				});
			}
		},
	};
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
	}

	.workFlow-v {
		.workFlow_head {
			background-color: #fff;
		}

		.common-block {
			background: #fff;
			margin-bottom: 20rpx;

			.caption {
				padding: 0 32rpx;
				line-height: 100rpx;
				justify-content: space-between;

				.caption-left {
					font-size: 36rpx;
					font-weight: bold;
				}

				.caption-right {}
			}

			.item {
				// margin-bottom: 32rpx;
				padding: 1rem 0;
				width: 25%;

				.item-icon {
					width: 88rpx;
					height: 88rpx;
					margin-bottom: 8rpx;
					line-height: 88rpx;
					text-align: center;
					border-radius: 20rpx;
					color: #fff;
					font-size: 56rpx;

					&.more {
						background: #ececec;
						color: #666666;
						font-size: 50rpx;
					}
				}

				.item-text {
					width: 100%;
					text-align: center;
					padding: 0 16rpx;
				}
			}
		}

		.notice-warp {
			height: 210rpx;

			.search-box {
				// padding: 20rpx;
			}
		}

		.head-tabs {
			width: 100%;
			padding: 0 32rpx;
			height: 100rpx;
			justify-content: space-between;

			.head-tabs-item {
				width: 25%;
				display: flex;
				justify-content: center;
				font-size: 28rpx;
				color: #303133;
				flex-shrink: 0;
				position: relative;
				align-items: center;

				.icon-style {
					font-size: 46rpx;
					color: #666666;
				}

				.head-tabs-name {
					color: #303133;
					font-family: PingFang SC;
				}
			}
		}

		.workFlow-nodata {
			position: absolute;
			top: 450rpx;
			width: 100%;
			text-align: center;
			z-index: 100;
			background-color: #f0f2f6;
		}
	}
</style>

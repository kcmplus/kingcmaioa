<template>
	<view class="contacts-v">
		<mescroll-body ref="mescrollRef" @init="mescrollInit" @down="downCallback" @up="upCallback" :sticky="true"
			:down="downOption" :up="upOption" :bottombar="false">
			<view class="search-box search-box_sticky">
				<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72"
					:show-action="false" @change="search" bg-color="#f0f2f6" shape="square">
				</u-search>
			</view>
			<view class="list-cell u-p-l-20 u-p-r-20" v-for="(item, i) in list" :key="i" @click="detail(item)">
				<view class="u-border-bottom list-item u-font-28 u-flex">
					<u-avatar :src="kingcmaioa.getAuthImgUrl(item.headIcon)"></u-avatar>
					<view class="list-cell-txt">
						<view class="u-font-30 u-m-b-4" style="color: #303133;font-size: 28rpx;">
							{{item.realName}}/{{item.account}}
						</view>
						<view class="u-font-24 department u-m-t-4">{{item.department}}</view>
					</view>
				</view>
			</view>
		</mescroll-body>
	</view>
</template>

<script>
	import {
		getUserSelector
	} from '@/api/common.js'
	import resources from '@/libs/resources.js'
	import MescrollMixin from "@/uni_modules/mescroll-uni/components/mescroll-uni/mescroll-mixins.js";
	import kingcmaioa from '@/utils/kingcmaioa'

	export default {
		mixins: [MescrollMixin],
		data() {
			return {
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
						fixed: true,
						top: "300rpx",
					},
					textNoMore: this.$t('app.apply.noMoreData'),
				},
				keyword: '',
				list: [],
				organizeId: '',
				organizeName: '',
				positionId: ''
			}
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			}
		},
		onLoad(e) {
			const config = JSON.parse(decodeURIComponent(e.config))
			this.organizeId = config.organizeId
			this.organizeName = config.organizeName
			this.positionId = config.positionId
			uni.setNavigationBarTitle({
				title: config.organizeName
			})
		},
		methods: {
			upCallback(page) {
				let query = {
					currentPage: page.num,
					pageSize: page.size,
					keyword: this.keyword,
					enabledMark: 12,
					organizeId: this.organizeId,
					organizeName: this.organizeName,
					positionId: this.positionId || ""
				}
				getUserSelector(query).then(res => {
					this.mescroll.endSuccess(res.data.list.length);
					if (page.num == 1) this.list = [];
					const list = res.data.list || [];
					this.list = this.list.concat(list);
				}).catch(() => {
					this.mescroll.endErr();
				})
			},
			search() {
				// 节流,避免输入过快多次请求
				this.searchTimer && clearTimeout(this.searchTimer)
				this.searchTimer = setTimeout(() => {
					this.list = [];
					this.mescroll.resetUpScroll();
				}, 300)
			},
			detail(item) {
				uni.navigateTo({
					url: '/pages/my/userDetail/index?data=' + encodeURIComponent(JSON.stringify(
						item))
				})
			},
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #eef0f4;
	}

	.contacts-v {

		.organization {
			width: 100%;
			background-color: #fff;
			padding: 20rpx;
			font-size: 32rpx;
		}

		.list-cell {
			width: 100%;
			background-color: #fff;

			.list-item {
				box-sizing: border-box;
				overflow: hidden;
				color: $u-content-color;
				height: 136rpx;

				.list-cell-txt {
					margin-left: 20rpx;

					.department {
						color: #909399;
						font-size: 24rpx;
					}
				}
			}
		}
	}
</style>

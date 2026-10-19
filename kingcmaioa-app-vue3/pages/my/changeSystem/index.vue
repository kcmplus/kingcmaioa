<template>
	<view class="change-system-v">
		<view class="u-p-l-20 u-p-r-20 change-system-search">
			<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72" :show-action="false"
				@change="onSearchChange" bg-color="#f0f2f6" shape="square" style="width: 100%;">
			</u-search>
		</view>
		<scroll-view class="tab-scroll" scroll-x="true" :show-scrollbar="false">
			<view class="tab-scroll-inner">
				<view v-for="(item, index) in tabList" :key="index" class="tab-item"
					:class="activeId === item.id ? 'active' : ''" @click="handelClickTag(item.id)">
					<text class="tab-icon" :class="item.icon" :style="{ color: item.backgroundColor || '#008cff' }" />
					<text class="tab-text">{{ item.fullName }}</text>
				</view>
			</view>
		</scroll-view>
		<view class="system-box u-m-t-20">
			<view class="system-container" v-if="systemList.length">
				<view class="item u-flex-col u-col-center" v-for="(item, i) in systemList" :key="i"
					@click="handelClick(item)">
					<image class="item-icon" :src="kingcmaioa.getAuthImgUrl(item.icon)" mode="aspectFill"></image>
					<text class="u-font-24 u-line-1 item-text"
						:style="{color:userInfo.systemId==item.id?'#008cff':''}">{{item.fullName}}</text>
				</view>
			</view>
			<KingcmaioaEmpty v-else />
		</view>
	</view>
</template>

<script>
	import {
		getSystemList,
		getTagList
	} from "@/api/system";
	import {
		setMajor,
	} from "@/api/common";
	import kingcmaioa from '@/utils/kingcmaioa'

	export default {
		data() {
			return {
				keyword: '',
				systemList: [],
				userInfo: {},
				tabList: [],
				activeId: '-1'
			}
		},
		onShow() {
			this.keyword = ''
			this.activeId = '-1'
			this.getUserInfo()
			this.getTabList()
			this.init()
		},
		methods: {
			handelClickTag(id) {
				this.activeId = id
				this.init()
			},
			onSearchChange(val) {
				this.init()
			},
			getTabList() {
				getTagList('AppTags').then((res) => {
					const item = {
						fullName: '全部应用',
						id: '-1'
					}
					const list = res.data.list || []
					this.tabList = [item, ...list];
				});
			},
			init() {
				getSystemList({
					keyword: this.keyword,
					tagId: this.activeId
				}).then(res => {
					this.systemList = res.data || []
				})
			},
			async getUserInfo() {
				this.userInfo = uni.getStorageSync('userInfo') || {}
			},
			handelClick(item) {
				if (item.id === this.userInfo.systemId) return
				let query = {
					majorId: item.id,
					majorType: "system",
					menuType: 1,
				};
				setMajor(query).then((res) => {
					this.$u.toast(res.msg);
					uni.setStorageSync('systemCode', item.enCode)
					setTimeout(() => {
						uni.reLaunch({
							url: "/pages/index/index"
						})
					}, 500)
				}).catch((err) => {
					this.$u.toast(err);
				});
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
		height: 100%;
	}

	.tab-scroll {
		width: 100%;
		white-space: nowrap;
		background: #fff;
		border-bottom: 1px solid #eee;

		.tab-scroll-inner {
			display: flex;
			padding: 0 10rpx;
		}

		.tab-item {
			flex: none;
			display: flex;
			align-items: center;
			justify-content: center;
			min-width: 120rpx;
			height: 80rpx;
			padding: 0 20rpx;
			font-size: 28rpx;
			color: #666;
		}


		.tab-item.active {
			color: #008cff;
			font-weight: bold;
			position: relative;
		}


		.tab-item.active::after {
			content: "";
			position: absolute;
			bottom: 0;
			left: 50%;
			transform: translateX(-50%);
			width: 40rpx;
			height: 6rpx;
			background: #008cff;
			border-radius: 3rpx;
		}

		.tab-icon {
			font-size: 28rpx;
			margin-right: 8rpx;
		}

		.tab-content {
			padding: 20rpx;
		}

	}

	.change-system-v {
		height: 100%;
		display: flex;
		flex-direction: column;

		.change-system-search {
			background-color: #fff;
			width: 100%;
			height: 120rpx;
			line-height: 120rpx;
		}

		.system-box {
			background-color: #fff;
		}

		.system-container {
			display: flex;
			flex-direction: row;
			flex-wrap: wrap;
			overflow: auto;
			padding-top: 20rpx;
		}

		.item {
			margin-bottom: 32rpx;
			width: 25%;

			.item-icon {
				width: 88rpx;
				height: 88rpx;
				margin-bottom: 8rpx;
				border-radius: 20rpx;
			}

			.item-text {
				width: 100%;
				text-align: center;
				padding: 0 16rpx;
			}
		}
	}
</style>

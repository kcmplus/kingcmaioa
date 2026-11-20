<template>
	<view class="notice-warp" :style="{ height: noticeWarpH + 'px' }">
		<view class="search-box" v-if="curTabData.code !== 'img' && curTabData.code !== 'doc'">
			<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72" :show-action="false"
				@change="search" bg-color="#f0f2f6" shape="square" />
		</view>
		<view class="u-flex right-search-box" v-if="curTabData.code == 'img' || curTabData.code == 'doc'">
			<view class="search-box">
				<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72"
					:show-action="false" @change="search" bg-color="#f0f2f6" shape="square" />
			</view>
			<view v-if="showFilter" class="u-flex filter-btn" @click="toggleDropdown">
				<text class="u-font-28">筛选</text>
				<text class="icon-ym icon-ym-filter u-font-26"></text>
			</view>
		</view>
		<!-- 下拉筛选框，顶部与search-box底部无缝衔接 -->
		<view class="" @click.stop>
			<slot name="filterPoup"></slot>
		</view>
		<CommonTabs class="commonTabs" :list="categoryList" @change="change" :current="current" ref="CommonTabs"
			:icon="icon" type="doc" @iconClick="iconClick">
		</CommonTabs>
	</view>
</template>

<script>
	import CommonTabs from "@/components/CommonTabs";
	export default {
		components: {
			CommonTabs,
		},
		props: {
			showFilter: {
				type: Boolean,
				default: false,
			},
			showTagPoup: {
				type: Boolean,
				default: false,
			},
		},
		data() {
			return {
				icon: "icon-ym icon-ym-thumb-mode",
				keyword: "",
				current: 0,
				categoryList: [{
						fullName: "我的文件",
						code: "all"
					},
					{
						fullName: "最近",
						code: "recent"
					},
					{
						fullName: "图片",
						code: "img"
					},
					{
						fullName: "文档",
						code: "doc"
					},
					{
						fullName: "我的共享",
						code: "share"
					},
					{
						fullName: "共享给我",
						code: "shareToMe"
					},
					{
						fullName: "回收站",
						code: "trash"
					}
				],
				commonTabsHeight: 0,
				searchBoxHeight: 0,
				noticeWarpH: 0,
				showDropdown: false, // 控制下拉框显示
				curTabData: {},
				list: []
			};
		},
		mounted() {
			this.getContentHeight();
		},
		watch: {
			showTagPoup: {
				handler(val) {
					this.showDropdown = val
				},
				immediate: true,
				deep: true
			}
		},
		methods: {
			async getContentHeight() {
				// 修正获取顺序：search-box 在前，commonTabs 在后
				const [searchBox, commonTabs] = await Promise.all([
					this.$uGetRect(".search-box"),
					this.$uGetRect(".commonTabs"),
				]);
				this.searchBoxHeight = searchBox.height;
				this.commonTabsHeight = commonTabs.height;
				this.noticeWarpH = this.searchBoxHeight + this.commonTabsHeight;

				// #ifdef MP
				this.$emit("mescrollTop", this.commonTabsHeight + 10);
				// #endif
				// #ifndef MP
				this.$emit("mescrollTop", this.noticeWarpH);
				// #endif
			},
			search() {
				this.searchTimer && clearTimeout(this.searchTimer);
				this.searchTimer = setTimeout(() => {
					this.$emit("search", this.keyword);
				}, 300);
			},
			change(e) {
				this.current = e;
				let item = this.categoryList[this.current]
				this.keyword = "";
				this.curTabData = item
				this.$emit("change", this.current, item);
			},
			iconClick(e) {
				this.$emit("iconClick");
			},
			toggleDropdown() {
				this.showDropdown = !this.showDropdown;
				this.$emit("tagPoup", this.showDropdown);
			},
		},
	};
</script>

<style lang="scss">
	.notice-warp {
		z-index: 9;
		position: fixed;
		top: var(--window-top);
		left: 0;
		width: 100%;
		height: 200rpx;
		font-size: 26rpx;
		text-align: center;
		background-color: #fff;
	}

	.search-box {
		background-color: #fff;
	}

	.right-search-box {
		width: 100%;
		background-color: #fff;

		.search-box {
			background-color: #fff;
			flex: 1;
			width: 100%;
		}
	}

	.filter-btn {
		height: 70rpx;
		text-align: center;
		line-height: 70rpx;
		padding-right: 20rpx;
		background-color: #ffffff;
	}

	.dropdown-box {
		position: absolute;
		left: 0;
		width: 100%;
		background-color: #ffffff;
		z-index: 12;
		box-shadow: 0 4rpx 8rpx rgba(0, 0, 0, 0.1);
		border-radius: 0 0 8rpx 8rpx;
		height: 600rpx;
		overflow-y: auto;
	}

	.dropdown-placeholder {
		padding: 30rpx;
		text-align: center;
		color: #999;
	}
</style>

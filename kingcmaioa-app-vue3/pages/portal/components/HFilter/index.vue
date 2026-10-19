<template>
	<view class="filter-v">
		<view class="u-m-b-20 filter-box" v-for="(item,index) in filterList" :key="index">
			<text>{{item.fullName}}</text>
			<u-input v-model="item.defaultValue" class="u-m-t-10" placeholder="输入" border @blur="blur"></u-input>
		</view>
		<view class="u-flex u-m-t-20 btn" v-if="showOperateBtn">
			<button size="mini" type="primary" class="u-m-r-8" @click="search">查询</button>
			<button size="mini" type="default" class="u-m-l-8" @click="reset">重置</button>
		</view>
	</view>
</template>

<script>
	export default {
		props: {
			config: {
				type: Object,
				default: () => {}
			},
			portalId: {
				type: String,
				default: ""
			}
		},
		data() {
			return {
				option: {},
				filterList: [],
				showOperateBtn: false
			}
		},
		created() {
			this.init()
		},
		methods: {
			init() {
				this.option = JSON.parse(JSON.stringify(this.config.option))
				this.showOperateBtn = this.option.showActionButtonGroup
				this.filterList = JSON.parse(JSON.stringify(this.option.filterList))
			},
			arrayToObject() {
				return this.filterList.reduce((acc, item) => {
					if (item && item.id !== undefined) acc[item.id] = item.defaultValue;
					return acc;
				}, {});
			},
			blur() {
				this.search()
			},
			search() {
				const relations = {};
				this.filterList.forEach((o) => {
					o.filterInfo.forEach((e) => {
						relations[e.id] = Reflect.has(relations, e.id) ? {
							...relations[e.id],
							[e.field]: this.arrayToObject()[o.id]
						} : {
							[e.field]: this.arrayToObject()[o.id]
						};
					});
				});
				Object.keys(relations).forEach((key) => {
					uni.$emit(`portal${this.portalId}${key}`, relations[key]);
				});
			},
			reset() {
				this.option = JSON.parse(JSON.stringify(this.config.option))
				this.filterList = JSON.parse(JSON.stringify(this.option.filterList))
				this.search()
			}
		}
	}
</script>

<style lang="scss">
	.filter-v {
		width: 100%;
		height: 100%;
		padding: 20rpx;
		display: flex;
		flex-direction: column;
		align-items: end;

		.filter-box {
			width: 100%;
		}
	}
</style>

<template>
	<view class="dataBoard-v">
		<view class="dataBoard-box">
			<u-swiper :list="list" v-if="swiper" height="300" mode='rect'
				:indicator-pos="option.carouselIndicatorPosition" :autoplay="option.carouselAutoplay"
				:interval="option.carouselInterval" :img-mode="option.imageFillStyle" :title="true"
				:title-style="option.titleStyle" @click="swiperC" :props="{image:'imageUrl',title:'text'}"
				:effect3d="option.carouselType">
			</u-swiper>
		</view>
	</view>
</template>

<script>
	import kingcmaioa from '@/utils/kingcmaioa'
	import {
		getDatasetRes
	} from '@/api/common'

	export default {
		props: {
			config: {
				type: Object,
				default: () => {}
			}
		},
		data() {
			return {
				option: {},
				propsApi: '',
				list: [],
				swiper: false
			}
		},
		created() {
			this.init()
			uni.$off('proRefresh')
			uni.$on('proRefresh', () => {
				this.initData()
			})
		},
		methods: {
			init() {
				this.option = JSON.parse(JSON.stringify(this.config.option))
				this.option.titleStyle = {
					"text-align": this.option.textLeft,
					"font-size": this.option.textFontSize * 2 + 'rpx',
					"font-weight": this.option.textFontWeight ? 700 : 400,
					'color': this.option.textFontColor,
					'background-color': this.option.textBgColor
				}
				this.option.carouselIndicatorPosition = this.option.carouselIndicatorPosition ===
					"bottomRight" ? "bottomCenter" : this.option.carouselIndicatorPosition ===
					"topLeft" ? "topCenter" : "none"
				this.initData()
				if (!this.config.allRefresh.autoRefresh && this.config.refresh.autoRefresh) {
					setInterval(this.initData, this.config.refresh.autoRefreshTime * 60000)
				}
			},
			async initData() {
				this.swiper = false
				let list = JSON.parse(JSON.stringify(this.option.appDefaultValue));
				for (let i = 0; i < list.length; i++) {
					let ele = list[i]
					ele.text = ele.textDefaultValue
					if (ele.textDefaultValueI18nCode) ele.text = this.$t(ele.textDefaultValueI18nCode)
					if (ele.dataType == 3) {
						const res = await getDatasetRes(ele.propsApi, {})
						ele.imageUrl = res?.data ? res.data : ''
					}
					if (ele.dataType == 1) ele.imageUrl = kingcmaioa.getAuthImgUrl(ele.imageUrl)
				}
				this.list = list;
				this.$nextTick(() => {
					this.swiper = true
				})
			},
			swiperC(e) {
				if (this.config.platform === 'mp') return
				let item = this.option.appDefaultValue[e]
				if (!item.appLinkType) return
				if (!item.linkType) return
				if (item.appLinkType == 2) return uni.navigateTo({
					url: `/pages/apply/externalLink/index?url=${encodeURIComponent(item.appUrlAddress)}`,
					fail: (err) => {
						this.$u.toast("暂无此页面")
					}
				})
				if (item.appLinkType == 1) {
					let data = {
						linkType: item.appLinkType,
						type: item.appType,
						urlAddress: item.urlAddress,
						pageAddress: item.urlAddress,
						propsApi: item.propsApi,
						id: item.moduleId,
						fullName: item.textDefaultValue || "",
						...JSON.parse(item.appPropertyJson)
					}
					this.kingcmaioa.commonJumpApply(data, {
						$u: this.$u,
						report: this.define.report,
						pcURL: this.define.pcURL
					})
				}
			}
		}
	}
</script>
<style lang="scss">
	.dataBoard-v {
		padding: 20rpx;

		.dataBoard-box {
			margin: 20rpx 0;
		}
	}
</style>

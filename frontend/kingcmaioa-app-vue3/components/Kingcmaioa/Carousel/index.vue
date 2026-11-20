<template>
	<view class="kingcmaioa-carousel">
		<view class="kingcmaioa-carousel-main" v-if="show">
			<u-swiper :list="list" :height="height * 2" mode='rect'
				:indicator-pos="indicatorPosition === 'topLeft' ? 'topCenter': 'bottomCenter'" :autoplay="autoplay"
				:interval="interval" :img-mode="imgMode" @click="swiperC" :props="{image:'imageUrl',title:'text'}"
				:title="true" :title-style="{textAlign:'center'}"></u-swiper>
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
			},
			height: {
				type: Number,
				default: 300
			},
			interval: {
				type: Number,
				default: 3000
			},
			indicatorPosition: {
				type: String,
				default: "none"
			},
			imageFillStyle: {
				type: String,
				default: "cover"
			},
			autoplay: {
				type: Boolean,
				default: false
			},
			imgList: {
				type: Array,
				default: () => []
			},
			direction: {
				type: String,
				default: "horizontal"
			},
			arrow: {
				type: String,
				default: "never"
			}
		},
		data() {
			return {
				option: {},
				propsApi: '',
				list: [],
				show: false
			}
		},
		watch: {
			imgList: {
				handler() {
					this.initData()
				},
				immediate: true,
				deep: true
			}
		},
		computed: {
			imgMode() {
				if (this.imageFillStyle === 'contain') return 'aspectFit'
				if (this.imageFillStyle === 'cover') return 'aspectFill'
				return 'scaleToFill'
			}
		},
		methods: {
			async initData() {
				this.show = false
				const imgList = this.$u.deepClone(this.imgList);
				for (const ele of imgList) {
					if (ele.textI18nCode) ele.text = this.$t(ele.textI18nCode)
					if (ele.dataType == 1) ele.imageUrl = kingcmaioa.getAuthImgUrl(ele.imageUrl)
					if (ele.dataType == 3) {
						const res = await getDatasetRes(ele.propsApi);
						ele.imageUrl = res?.data?.list ? res.data.list : [];
					}
				}
				this.list = imgList;
				this.show = true
			},
			swiperC(e) {
				let item = this.list[e]
				if (!item.appLinkType) return
				if (item.appLinkType == 2) return uni.navigateTo({
					url: `/pages/apply/externalLink/index?url=${encodeURIComponent(item.appUrlAddress)}`,
					fail: (err) => {
						this.$u.toast("暂无此页面")
					}
				})
				if (item.appLinkType == 1) {
					let data = {
						linkType: item.appLinkType,
						type: Number(item.appType),
						urlAddress: item.appUrlAddress,
						pageAddress: item.appUrlAddress,
						propsApi: item.propsApi,
						id: item.appModuleId,
						fullName: "",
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
	.kingcmaioa-carousel {
		width: 100%;
		// padding: 0 20rpx;

		.kingcmaioa-carousel-main {
			margin: 20rpx 0;
		}
	}
</style>

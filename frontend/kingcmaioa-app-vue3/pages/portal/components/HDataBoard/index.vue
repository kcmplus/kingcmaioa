<template>
	<view class="HTodo-v" :key="key">
		<view class="HTodo-box u-flex">
			<view class="HTodo-list u-flex" :style="{'flex-wrap':option.appStyleType==1?'nowrap':'wrap'}">
				<view class="u-flex-col HTodo-list-item" v-for="(item,index) in list" :key="index" @click="jump(item)"
					:style="option.style">
					<view class=" u-m-b-8">
						<view :class="item.icon" class="icon"
							:style="{'background-color':item.iconColor||item.iconBgColor || '#008cff'}"></view>
					</view>
					<view class="u-line-1 title"
						:style="{'font-size':option.labelFontSize,'color':option.labelFontColor,'font-weight':option.labelFontWeight?700:400}">
						{{item.fullName}}
					</view>
					<view class="u-line-1 title"
						:style="{'font-size':option.valueFontSize,'color':option.valueFontColor,'font-weight':option.valueFontWeight?700:400}">
						{{item.num+' '}}
						<text
							:style="{'font-size':option.unitFontSize,'color':option.unitFontColor,'font-weight':option.unitFontWeight?700:400}">{{item.unit}}</text>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>
<script>
	import {
		getDatasetRes
	} from '@/api/common'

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
				propsApi: '',
				key: +new Date(),
				list: []
			}
		},
		created() {
			this.init()
			uni.$off('proRefresh')
			uni.$on('proRefresh', () => {
				this.initData()
			})
		},
		mounted() {
			uni.$on(`portal${this.portalId}${this.config.i}`, (searchInfo) => {
				this.initData(searchInfo)
			})
		},
		methods: {
			init() {
				this.list = JSON.parse(JSON.stringify(this.config.option.appDefaultValue)).map(item => ({
					...item,
					urlAddress: this.resolvedURL(item.urlAddress, item.num)
				}));
				this.initData()
				if (!this.config.allRefresh.autoRefresh && this.config.refresh.autoRefresh) {
					setInterval(this.initData, this.config.refresh.autoRefreshTime * 60000)
				}
			},
			resolvedURL(urlAddress, val) {
				if (!urlAddress) return;
				return urlAddress.replaceAll(/\$\{[^{}]+\}/g, (match) => {
					const key = match.slice(2, -1);
					return key == 'Field' || key == 'field' ? val : match;
				});
			},
			initData(searchInfo) {
				this.option = JSON.parse(JSON.stringify(this.config.option));
				this.list.forEach(item => {
					if (item.fullNameI18nCode) {
						item.fullName = this.$t(item.fullNameI18nCode);
					}
				});
				const style = {
					width: '238rpx'
				};
				if (this.option.appStyleType === 2) {
					style.width = `${100 / this.option.appRowNumber}%`;
					if (this.option.appShowBorder) {
						style['border-right'] = '2rpx solid #f0f2f6';
						style['border-bottom'] = '2rpx solid #f0f2f6';
					}
				}
				this.option.style = style;
				this.list = this.list.filter(item => !item.noShow);
				if (this.config.dataType === 'dynamic') {
					this.prepareParamList(searchInfo);
				} else {
					this.handleAttrs();
				}
			},
			//处理远端参数
			prepareParamList(searchInfo) {
				if (!this.config.propsApi) return;
				this.list.forEach(item => {
					item.num = '';
				});
				let paramList = this.kingcmaioa.getParamList(this.config.templateJson);
				if (searchInfo && paramList.length) {
					paramList = paramList.map((o) => {
						Object.keys(searchInfo).forEach((key) => {
							if (o.field == key) o.relationField = searchInfo[key];
						});
						return o;
					});
				}
				this.fetchInterfaceData(paramList)
			},
			//请求远端
			fetchInterfaceData(paramList) {
				getDatasetRes(this.config.propsApi, {
					paramList
				}).then(res => {
					for (let i = 0; i < this.list.length; i++) {
						this.list[i].num = this.list[i].field ? res.data[this.list[i].field] : '';
						this.list[i].urlAddress = this.resolvedURL(this.list[i].urlAddress, this.list[i].num);
					}
					this.handleAttrs()
				})
			},
			handleAttrs() {
				this.option.valueFontSize = `${this.option.valueFontSize * 2}rpx`;
				this.option.unitFontSize = `${this.option.unitFontSize * 2}rpx`;
				this.option.appDefaultValue = this.list
				this.key = +new Date()
			},
			jump(item) {
				this.kingcmaioa.solveAddressParam(item, this.config)
				if (this.config.platform === 'mp') return
				let url;
				if (item.linkType == 1 && item.type == 3) {
					let data = {
						id: item.moduleId,
						moduleId: item.moduleId,
						urlAddress: item.urlAddress,
						...JSON.parse(item.propertyJson)
					}
					url = '/pages/apply/dynamicModel/index?config=' +
						this.kingcmaioa.base64.encode(JSON.stringify(data))
				} else if (item.linkType == 1 && item.type == 2) {
					url = item.urlAddress
				} else if (item.linkType == 1 && item.type == 8) {
					let propertyJson = JSON.parse(item.propertyJson)
					uni.navigateTo({
						url: "/pages/portal/scanPortal/index?id=" + propertyJson.moduleId + "&protalType=1" +
							"&fullName=" + item.fullName,
						fail: (err) => {},
					});
					return
				} else {
					if (!item.urlAddress) return
					url = '/pages/apply/externalLink/index?url=' + encodeURIComponent(item.urlAddress) +
						'&fullName= ' + item.fullName
				}
				uni.navigateTo({
					url: url,
					fail: (err) => {
						// this.$u.toast("暂无此页面")
					}
				})
			},
		}
	}
</script>
<style lang="scss">
	.HTodo-v {
		width: 100%;
		height: 100%;

		.HTodo-box {
			width: 100%;
			overflow-x: scroll;

			.HTodo-list {
				.HTodo-list-item {
					align-items: center;
					padding: 16rpx 20rpx;

					.title {
						width: 100%;
						text-align: center;
					}

					.icon {
						width: 90rpx;
						height: 90rpx;
						font-size: 60rpx;
						color: #fff;
						text-align: center;
						line-height: 90rpx;
						border-radius: 16rpx;
					}
				}
			}
		}
	}
</style>

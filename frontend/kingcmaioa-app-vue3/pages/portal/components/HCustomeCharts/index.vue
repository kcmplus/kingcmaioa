<template>
	<view class="charts" v-if="show">
		<charts :config="config" :key="key" ref="charts"></charts>
	</view>
</template>
<script>
	import charts from './charts.vue'
	import {
		getDatasetRes
	} from '@/api/common'
	export default {
		components: {
			charts
		},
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
				key: +new Date(),
				show: false
			}
		},
		created() {
			this.init()
		},
		mounted() {
			uni.$on(`portal${this.portalId}${this.config.i}`, (searchInfo) => {
				this.init(searchInfo)
			})
		},
		methods: {
			init(searchInfo) {
				if (this.config.appDataType === 'dynamic') {
					this.prepareParamList(searchInfo);
				} else {
					this.initializeView();
				}
			},
			// 提取视图初始化逻辑
			initializeView() {
				this.show = true;
				this.key = Date.now();
			},
			//处理远端参数
			prepareParamList(searchInfo) {
				if (!this.config.propsApi) return;
				let list = this.list || []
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
					this.config.appOption = Object.assign({},
						this.config.appOption,
						res.data
					);
					this.initializeView();
				})
			}
		}
	}
</script>
<style lang="scss">
	.charts {
		padding: 20rpx;
	}
</style>

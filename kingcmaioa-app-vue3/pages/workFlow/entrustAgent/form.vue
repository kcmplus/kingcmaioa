<template>
	<view class="kingcmaioa-wrap personalData">
		<view class="u-p-l-20 u-p-r-20 content">
			<u-form :model="dataForm" :errorType="['toast']" label-width="180" label-align="left" ref="dataForm">
				<u-form-item :label="titleList[config.current]" prop='toUserId' required>
					<KingcmaioaUserSelect v-if="getTypeValue() === 1 " v-model="dataForm.toUserId" multiple
						:placeholder="$t('common.chooseText')" :disabled="disabled" @change="toChangeUser" />
					<userSelect v-else v-model="dataForm.toUserId" multiple :placeholder="$t('common.chooseText')"
						:disabled="disabled" @change="toChangeUser" :type="getTypeValue()" />
				</u-form-item>
				<u-form-item :label="config.current == 2 ? '代理流程' : '委托流程'">
					<FlowSelect v-model="dataForm.flowId" :placeholder="$t('app.my.allFlow')" multiple
						@change="onChange" :disabled="disabled" clearable :current="config.current" />
				</u-form-item>
				<u-form-item label="开始时间" prop='startTime' required>
					<KingcmaioaDatePicker v-model="dataForm.startTime" :placeholder="$t('common.chooseTextPrefix')"
						:disabled="disabled" @change="change" format="yyyy-MM-dd HH:mm:ss" />
				</u-form-item>
				<u-form-item label="结束时间" prop='endTime' required>
					<KingcmaioaDatePicker v-model="dataForm.endTime" :placeholder="$t('common.chooseTextPrefix')"
						@change="change" :disabled="disabled" format="yyyy-MM-dd HH:mm:ss" />
				</u-form-item>
				<u-form-item label="委托说明">
					<u-input input-align='right' v-model="dataForm.description" type="textarea"
						:placeholder="$t('common.inputTextPrefix')" :disabled="disabled" />
				</u-form-item>
			</u-form>
		</view>
		<view class="flowBefore-actions">
			<u-button class="buttom-btn" type="primary" @click="entrustStop"
				v-if="config.status == 1">{{$t('app.my.stop')}}</u-button>
			<template v-else>
				<u-button class="buttom-btn" @click="getResult('cancel')">{{$t('common.cancelText')}}</u-button>
				<u-button class="buttom-btn" type="primary"
					@click="getResult('confirm')">{{$t('common.okText')}}</u-button>
			</template>
		</view>
	</view>
</template>

<script>
	import {
		UpdateUser
	} from '@/api/common'
	import {
		Create,
		Update,
		FlowDelegateInfo
	} from '@/api/workFlow/entrust.js'
	import FlowSelect from './components/flowSelect/index.vue'
	import userSelect from './components/userSelect/index.vue'
	export default {
		components: {
			FlowSelect,
			userSelect
		},
		data() {
			return {
				showBtn: false,
				showctionSheet: false,
				show: false,
				props: {
					label: 'fullName',
					value: 'enCode'
				},
				dataForm: {
					id: '',
					toUserId: [],
					flowId: [],
					description: '',
					startTime: '',
					endTime: '',
					flowName: '',
					toUserName: '',
					type: 0,
				},
				typeOptions: [{
					enCode: "0",
					fullName: '发起委托'
				}, {
					enCode: "1",
					fullName: '审批委托'
				}],
				userInfo: {},
				rules: {
					toUserId: [{
						required: true,
						message: `受委托人不能为空`,
						trigger: ['change', 'blur'],
						type: 'array'
					}],
					endTime: [{
						required: true,
						message: '结束时间不能为空',
						trigger: 'blur',
						type: 'number'
					}],
					startTime: [{
						required: true,
						message: '开始时间不能为空',
						trigger: 'blur',
						type: 'number'
					}]
				},
				disabled: false,
				config: {},
				titleList: ['受委托人', '委托人', '代理人', '被代理人'],
				type: 0,
				sysConfigInfo: {} // 添加初始值，避免 undefined
			}
		},
		onLoad(e) {
			this.userInfo = uni.getStorageSync('userInfo') || {}
			this.sysConfigInfo = uni.getStorageSync('sysConfigInfo') || {}
			if (e.data) this.config = JSON.parse(decodeURIComponent(e?.data));
			if (this.config) this.init()
		},
		methods: {
			getTypeValue() {
				if (!this.sysConfigInfo || !this.config) return undefined;
				const key = this.config.type === 0 ? 'delegateScope' : 'proxyScope';
				return this.sysConfigInfo[key];
			},
			init() {
				// 初始化配置
				this.type = this.config.type ?? 0 // 统一转为数字类型
				this.dataForm.id = this.config.id ?? ''

				// 状态处理优化
				this.config.status ??= 0
				this.disabled = this.config.status === 1

				// 系统配置处理（使用可选链操作符增强健壮性）
				const {
					delegateScope,
					proxyScope
				} = uni.getStorageSync('sysConfigInfo') || {}

				// 类型映射处理（确保sysConfigInfo存在）
				if (this.sysConfigInfo) {
					const typeKey = this.type === 0 ? 'delegateScope' : 'proxyScope'
					this.type = this.sysConfigInfo[typeKey] ?? 0
				}

				// 导航栏标题设置
				uni.setNavigationBarTitle({
					title: this.dataForm.id ? this.$t('common.editText') : this.$t('common.addText')
				})

				// 验证规则初始化
				const setValidationRules = () => {
					this.rules.toUserId[0].message = `${this.config.current === 2 ? '代理人' : '受委托人'}不能为空`
					if (this.config.current !== 2) {
						this.rules.type = [{
							required: true,
							message: '委托类型不能为空',
							trigger: ['change', 'blur'],
							type: 'number'
						}]
					}
				}
				this.type = this.dataForm.type
				// 表单初始化
				const initForm = async () => {
					if (this.dataForm.id) {
						try {
							const res = await FlowDelegateInfo(this.dataForm.id)
							this.dataForm = {
								...res.data,
								flowId: res.data?.flowId?.split(',') || []
							}
							this.type = this.dataForm.type
						} catch (error) {
							console.error('数据加载失败:', error)
						}
					}
					setValidationRules()
					this.$nextTick(() => {
						this.$refs.dataForm.setRules(this.rules)
					})
				}

				// 执行初始化
				initForm()
				this.getTypeValue()
				// 统一设置数据类型
				this.dataForm.type = Number(this.type) || 0
			},
			entrustStop() {
				let currTime = Math.round(new Date())
				uni.showModal({
					title: '提示',
					content: '结束后,流程不再进行委托!',
					success: (res) => {
						if (res.confirm) {
							entrustStop(this.dataForm.id).then(res => {
								this.dataForm.endTime = currTime
								uni.$emit('refresh')
								uni.navigateBack()
							})
						}
					}
				})
			},
			onChange(id, listData) {
				if (listData && listData.length) {
					let arr = []
					listData.forEach(item => {
						arr.push(item.fullName)
					})
					this.dataForm.flowName = arr.join(",")
				} else {
					this.dataForm.flowName = "全部流程"
				}
			},
			change(val, list) {
				this.$nextTick(() => {
					this.$emit('change', this.dataForm)
				})
			},
			toChangeUser(id, selectedData) {
				this.dataForm.toUserName = selectedData.map(user => user.fullName).join(',');
				return this.dataForm.toUserName
			},
			// 点击确定或者取消
			getResult(event = null) {
				// #ifdef MP-WEIXIN
				if (this.moving) return;
				// #endif
				this.keyword = '';
				if (event === 'cancel') return this.close();
				this.submit()
			},
			close() {
				uni.navigateBack();
			},
			submit() {
				let startTime = this.dataForm.startTime;
				let endTime = this.dataForm.endTime;
				this.dataForm.type = this.config.type || 0
				this.$refs.dataForm.validate(valid => {
					if (valid) {
						if (startTime > endTime) return this.$u.toast('开始时间不能大于等于结束时间')
						const formMethod = this.dataForm.id ? Update : Create
						let params = {
							...this.dataForm
						}
						params.flowId = this.dataForm.flowId ? this.dataForm.flowId.join(",") : ""
						if (!params.flowId) params.flowName = "全部流程"
						formMethod(params).then(res => {
							uni.showToast({
								title: res.msg,
								complete: () => {
									setTimeout(() => {
										uni.$emit('refreshDetail')
										uni.navigateBack()
									}, 1500)
								}
							});
						}).catch()
					}
				});
			},
			onTypeChange() {
				this.dataForm.flowId = []
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
	}

	.content {
		background-color: #fff;

		:deep(.u-form-item) {
			min-height: 112rpx;
		}

		.u-form {
			padding: 0;
		}

		.tag-box {
			flex-wrap: wrap;
			justify-content: space-between;
			width: 100%;
		}
	}
</style>

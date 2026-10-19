<template>
	<view class="kingcmaioa-wrap kingcmaioa-wrap-workflow">
		<uni-nav-bar :fixed="true" background-color="#fFF" status-bar left-icon="left" left-text="返回"
			@clickLeft="back" />
		<u-form :model="dataForm" :rules="rules" ref="dataForm" :errorType="['toast']" label-position="top"
			label-width="150">
			<view class="form-item-box ">
				<view class="page-title u-p-l-20">企业申请</view>
				<u-form-item label="企业名称" prop="companyName" :border-bottom="false" required>
					<u-input v-model="dataForm.companyName" placeholder="企业名称" input-align="left" border></u-input>
				</u-form-item>
				<u-form-item label="联系人" prop="userName" :border-bottom="false" required>
					<u-input v-model="dataForm.userName" placeholder="请输入姓名" input-align="left" border
						:clearable="true"></u-input>
				</u-form-item>
				<view>
					<u-form-item label="联系电话" prop="mobile" :border-bottom="false" required>
						<view class="" style="width: 100%;">
							<u-input v-model="dataForm.mobile" placeholder="请输入手机号" input-align="left" border></u-input>
						</view>
					</u-form-item>
					<u-form-item prop="mobileCode" :border-bottom="false" class="special">
						<view class="u-flex u-p-l-24 u-p-r-16 smsCode">
							<u-input placeholder="请输入验证码" v-model="dataForm.mobileCode" type="text"
								border-color="#F0F1F3" placeholder-style="#9D9D9D" :custom-style="customStyleInput"
								height="84rpx" style="width: 100%" />
							<u-button size="mini" @click="getCode" :custom-style="customStyle">{{ codeTips }}</u-button>
						</view>
					</u-form-item>
				</view>
			</view>
		</u-form>
		<view class="buttom-actions">
			<u-button class="buttom-btn" type="primary" @click.stop="submit" :loading="loading">提交申请</u-button>
		</view>
		<u-verification-code seconds="60" ref="uCode" @change="codeChange"></u-verification-code>
	</view>
</template>
<script>
	import {
		getMobileCode,
		applySaas
	} from '@/api/common.js'
	export default {
		data() {
			return {
				codeTips: "获取验证码",
				customStyleInput: {
					borderRight: "none",
					flex: 1,
					marginRight: "24rpx",
				},
				customStyle: {
					height: "58rpx",
					backgroundColor: "#e5f1ff",
					color: "#0177FF",
				},
				loading: false,
				dataForm: {
					userName: '',
					companyName: "",
					mobile: '',
					mobileCode: ''
				},
				rules: {
					companyName: [{
							required: true,
							message: '企业名称不能为空',
							trigger: 'blur'
						}, // 正则判断为字母或数字
						{
							pattern: /^[0-9a-zA-Z\u4e00-\u9FFF]+$/,
							// 正则检验前先将值转为字符串
							transform(value) {
								return String(value);
							},
							message: '企业名称只能包含字母或数字,汉字'
						},
						{
							min: 1,
							max: 50,
							message: '企业名称不能超过50个字符'
						},
					],
					userName: [{
						required: true,
						message: '联系人不能为空',
						trigger: 'blur'
					}, {
						pattern: /^[0-9a-zA-Z\u4e00-\u9FFF]+$/,
						// 正则检验前先将值转为字符串
						transform(value) {
							return String(value);
						},
						message: '联系人只能包含字母或数字,汉字'
					}, {
						min: 1,
						max: 15,
						message: '联系人不能超过15个字符'
					}, ],
					mobile: [{
						required: true,
						message: '联系电话不能为空',
						trigger: 'blur',
					}],
					mobileCode: [{
						required: true,
						message: '验证码不能为空',
						trigger: 'blur',
					}]
				}
			}
		},
		onReady() {
			this.$nextTick(() => {
				this.$refs.dataForm.setRules(this.rules);
			})

		},
		onLoad() {
			const userInfo = uni.getStorageSync('userInfo') || {}
			this.dataForm = {
				...this.dataForm,
				saasAppId: userInfo.saasAppId,
				saasAppName: userInfo.saasAppName
			}
		},
		methods: {
			codeChange(text) {
				this.codeTips = text;
			},
			validateChinesePhone(phone) {
				const regex = /^(?:(?:\+|00)86)?1[3-9]\d{9}$/;
				return regex.test(phone);
			},
			getCode() {
				if (!this.dataForm.mobile) return this.$u.toast('联系电话不能为空')
				if (!this.validateChinesePhone(this.dataForm.mobile)) return this.$u.toast('请输入正确的联系电话')
				if (this.$refs.uCode.canGetCode) {
					uni.showLoading({
						title: '正在获取验证码',
						mask: true
					})
					getMobileCode(this.dataForm.mobile).then(res => {
						uni.hideLoading();
						this.$u.toast('验证码已发送');
						this.$refs.uCode.start();
						this.dataForm.mobileCode = res.data
					})
				} else {
					this.$u.toast("倒计时结束后再发送");
				}
			},
			back() {
				uni.reLaunch({
					url: "/pages/login/index"
				})
			},
			submit() {
				this.$refs.dataForm.validate(valid => {
					if (valid) {
						this.loading = true
						let data = {
							...this.dataForm,
						}
						applySaas(data).then(res => {
							this.$u.toast(res.msg)
							setTimeout(() => {
								uni.navigateBack()
							}, 1000)
						}).catch(err => {
							this.loading = false
						})
					} else {
						this.loading = false
					}
				});
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
		height: 100%;
		padding-bottom: 20rpx;
	}

	.kingcmaioa-wrap {
		padding-bottom: 88rpx;

		::v-deep .uni-navbar--border {
			border-bottom-color: #eee !important;
		}
	}

	.form-item-box {
		::v-deep .u-form-item {
			line-height: 40rpx !important;
		}

		.special {
			padding: 0 20rpx !important;

			.smsCode {
				// border-color: rgb(240, 241, 243) !important;
				width: 100%;
				height: 42px;
				border: 1rpx solid #dcdfe6;
				border-radius: 8rpx;
			}

			.code-box {
				width: 100%;
			}
		}

		.page-title {
			min-height: 88rpx;
			line-height: 88rpx;
			font-size: 38rpx;
			font-weight: 600;
			padding: 40rpx 0 20rpx 0;
		}
	}
</style>

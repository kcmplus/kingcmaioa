<template>
	<view class="kingcmaioa-wrap kingcmaioa-wrap-workflow">
		<uni-nav-bar :fixed="true" background-color="#fFF" status-bar left-icon="left" left-text="返回"
			@clickLeft="back" />
		<u-form :model="dataForm" :rules="rules" ref="dataForm" :errorType="['toast']" label-position="top"
			label-width="150">
			<view class="form-item-box u-m-t-20">
				<view class="page-title u-p-l-20">加入企业</view>
				<u-form-item label="租户号" prop="tenantId" :border-bottom="false" required>
					<u-input v-model="dataForm.tenantId" placeholder="租户号" input-align="left" border :clearable="true"
						disabled></u-input>
				</u-form-item>
				<u-form-item label="企业名称" prop="companyName" :border-bottom="false" required>
					<u-input v-model="dataForm.companyName" placeholder="企业名称" input-align="left" border
						disabled></u-input>
				</u-form-item>
				<u-form-item label="应用编码" prop="appId" :border-bottom="false" required>
					<u-input v-model="dataForm.appId" placeholder="应用编码" input-align="left" border disabled></u-input>
				</u-form-item>
				<u-form-item label="应用名称" prop="appName" :border-bottom="false" required>
					<u-input v-model="dataForm.appName" placeholder="应用名称" input-align="left" border disabled></u-input>
				</u-form-item>
				<view>
					<u-form-item label="您在该应用下的账号及密码" prop="account" :border-bottom="false" required>
						<view class="" style="width: 100%;">
							<u-input v-model="dataForm.account" placeholder="请输入账号" input-align="left" border></u-input>
						</view>
					</u-form-item>
					<u-form-item prop="password" :border-bottom="false" class="special">
						<u-input type="password" v-model="dataForm.password" placeholder="请输入密码" input-align="left"
							border></u-input>
					</u-form-item>
				</view>
			</view>
		</u-form>
		<view class="buttom-actions">
			<u-button class="buttom-btn" type="primary" @click.stop="submit" :loading="loading">确定</u-button>
		</view>
	</view>
</template>
<script>
	import md5Libs from "@/uni_modules/vk-uview-ui/libs/function/md5";
	import {

		getCurrentSaasjoin
	} from '@/api/common.js'
	export default {
		data() {
			return {
				loading: false,
				encryption: "",
				dataForm: {
					tenantId: '',
					appId: '',
					appName: '',
					companyName: "",
					account: '',
					password: ''
				},
				rules: {
					tenantId: [{
						required: true,
						message: '租户号不能为空',
						trigger: 'blur'
					}],
					appId: [{
						required: true,
						message: '应用编码不能为空',
						trigger: 'blur'
					}],
					account: [{
						required: true,
						message: '账号不能为空',
						trigger: 'blur',
					}],
					password: [{
						required: true,
						message: '密码不能为空',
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
		onLoad(e) {
			const token = uni.getStorageSync('token') || ''
			if (!token) {
				uni.setStorageSync('encryption', e)
				setTimeout(() => {
					uni.navigateTo({
						url: "/pages/login/index"
					})
					return
				}, 600)
			}
			const decryptedData = this.kingcmaioa.aesEncryption.decrypt(e.encryption)
			if (!decryptedData) return
			const decrypt = JSON.parse(decryptedData)
			this.encryption = decrypt
			this.dataForm = {
				...this.encryption
			}
		},
		methods: {
			back() {
				uni.navigateBack()
			},
			submit() {

				this.$refs.dataForm.validate(valid => {
					if (valid) {
						this.loading = true
						const password = md5Libs.md5(this.dataForm.password);
						const encryptPassword = this.kingcmaioa.aesEncryption.encrypt(password);
						let data = {
							...this.dataForm,
							password: encryptPassword
						}
						getCurrentSaasjoin(data).then(res => {
							this.$u.toast(res.msg)
							setTimeout(() => {
								uni.switchTab({
									url: "/pages/index/index"
								})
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

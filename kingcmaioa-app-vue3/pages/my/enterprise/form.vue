<template>
	<view class="form-v">
		<u-form :model="formData" :errorType="['toast']" label-position="left" label-width="150" label-align="left"
			ref="formData">
			<view class="title u-m-t-20">基础信息</view>
			<view class="form-card">
				<u-form-item label="租户号">
					<u-input input-align='right' placeholder="请输入" disabled v-model="formData.enCode"></u-input>
				</u-form-item>
				<u-form-item label="企业名称">
					<u-input input-align='right' v-model="formData.companyName" placeholder="请输入" disabled></u-input>
				</u-form-item>
				<u-form-item label="联系人">
					<u-input input-align='right' v-model="formData.userName" placeholder="请输入" disabled>
					</u-input>
				</u-form-item>
				<u-form-item label="联系电话">
					<u-input input-align='right' v-model="formData.mobile" placeholder="请输入" disabled>
					</u-input>
				</u-form-item>
				<u-form-item label="有效期">
					<u-input input-align='right' v-model="formData.validTime" placeholder="请输入" disabled>
					</u-input>
				</u-form-item>
				<u-form-item label="状态">
					<u-input input-align='right' v-model="enabled" placeholder="请输入" disabled>
					</u-input>
				</u-form-item>
				<u-form-item label="企业简介">
					<u-input input-align='right' v-model="formData.description" placeholder="请输入" type="textarea"
						disabled />
				</u-form-item>
			</view>
			<view class="u-m-t-40 title">应用信息</view>
			<view class="form-card ">
				<u-form-item label="App ID">
					<u-input input-align='right' v-model="formData.appId" placeholder="请输入" disabled></u-input>
				</u-form-item>
				<u-form-item label="应用成员数量" label-width="200">
					<u-input input-align='right' v-model="memberNum" placeholder="请输入" disabled></u-input>
				</u-form-item>
			</view>
		</u-form>
	</view>
</template>

<script>
	export default {
		props: {
			formData: {
				type: Object,
				default: () => {}
			}
		},

		data() {
			return {
				time: '',
				enabled: "启用"
			}
		},
		computed: {
			memberNum() {
				return (this.formData.memberNum == null || this.formData.memberNum == 0) ? '不限制' : this.formData.memberNum;
			}
		},
		watch: {
			formData: {
				handler(val) {
					this.enabled = this.formData.enabledMark == 1 ? "启用" : "关闭"
				},
				immediate: true,
				deep: true
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f0f2f6;
		height: 100%;
	}

	.form-v {
		padding: 0 20rpx;

		.title {
			width: 100%;
			padding-bottom: 20rpx;
		}

		.form-card {
			background-color: #fff;
			border-radius: 8rpx;

			.u-form-item {
				padding: 20rpx;
			}
		}
	}
</style>

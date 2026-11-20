<template>
	<view class="vx-form-page">
		<view class="vx-block">
			<view class="vx-title">商品图片</view>
			<KingcmaioaUploadImg v-model="imageList" :limit="5" />
		</view>

		<view class="vx-block">
			<view class="vx-title">商品标识</view>
			<u-form :model="form" label-width="160" label-position="left">
				<u-form-item label="SKU" required>
					<u-input v-model="form.skuCode" :disabled="!!id" placeholder="留空自动生成" input-align="right" />
				</u-form-item>
				<u-form-item label="SPU">
					<u-input v-model="form.spuCode" placeholder="可选" input-align="right" />
				</u-form-item>
				<u-form-item label="商品名称" required>
					<u-input v-model="form.productName" placeholder="请输入" input-align="right" />
				</u-form-item>
				<u-form-item label="简称">
					<u-input v-model="form.shortName" placeholder="小屏展示" input-align="right" />
				</u-form-item>
				<u-form-item label="条码">
					<u-input v-model="form.barcode" placeholder="EAN-13/UPC" input-align="right" />
				</u-form-item>
				<u-form-item label="商品类型" required>
					<KingcmaioaSelect v-model="form.productType" :options="productTypeOptions" input-align="right" />
				</u-form-item>
				<u-form-item label="商品属性" required>
					<KingcmaioaSelect v-model="form.materialType" :options="materialOptions" input-align="right" />
				</u-form-item>
			</u-form>
		</view>

		<view class="vx-block">
			<view class="vx-title">分类与品牌</view>
			<u-form :model="form" label-width="160">
				<u-form-item label="一级类目" required>
					<KingcmaioaSelect v-model="form.category1" :options="categoryOptions" input-align="right" />
				</u-form-item>
				<u-form-item label="二级类目" required>
					<u-input v-model="form.category2" placeholder="如：速食面" input-align="right" />
				</u-form-item>
				<u-form-item label="三级类目">
					<u-input v-model="form.category3" input-align="right" />
				</u-form-item>
				<u-form-item label="品牌" required>
					<KingcmaioaSelect v-model="form.brand" :options="brandOptions" input-align="right" />
				</u-form-item>
				<u-form-item label="标签">
					<u-input v-model="form.productTags" placeholder="逗号分隔" input-align="right" />
				</u-form-item>
			</u-form>
		</view>

		<view class="vx-block">
			<view class="vx-title">价格与说明</view>
			<u-form :model="form" label-width="160">
				<u-form-item label="基本售价" required>
					<u-input v-model="form.salePrice" type="digit" input-align="right" />
				</u-form-item>
				<u-form-item label="市场价">
					<u-input v-model="form.marketPrice" type="digit" input-align="right" />
				</u-form-item>
				<u-form-item label="采购价">
					<u-input v-model="form.purchasePrice" type="digit" input-align="right" @change="recalcCost" />
				</u-form-item>
				<u-form-item label="头程费用">
					<u-input v-model="form.firstMileFee" type="digit" input-align="right" @change="recalcCost" />
				</u-form-item>
				<u-form-item label="成本价">
					<u-input v-model="form.costPrice" type="digit" disabled input-align="right" placeholder="头程+采购价" />
				</u-form-item>
				<u-form-item label="保价金额">
					<u-input v-model="form.protectedPrice" type="digit" input-align="right" />
				</u-form-item>
				<u-form-item label="币种" required>
					<KingcmaioaSelect v-model="form.currency" :options="currencyOptions" input-align="right" />
				</u-form-item>
				<u-form-item label="销售状态">
					<KingcmaioaSelect v-model="form.saleStatus" :options="statusOptions" input-align="right" />
				</u-form-item>
				<u-form-item label="商品描述" label-position="top">
					<u-input v-model="form.productDesc" type="textarea" :height="120" />
				</u-form-item>
				<u-form-item label="订单备注" label-position="top">
					<u-input v-model="form.orderRemark" type="textarea" :height="80" />
				</u-form-item>
				<u-form-item label="内部备注" label-position="top">
					<u-input v-model="form.internalRemark" type="textarea" :height="80" />
				</u-form-item>
			</u-form>
		</view>

		<view class="vx-block">
			<view class="vx-title">供应商摘要</view>
			<u-form :model="form" label-width="160">
				<u-form-item label="默认供应商">
					<u-input v-model="form.defaultSupplierName" disabled input-align="right" placeholder="PC端维护" />
				</u-form-item>
				<u-form-item label="供应商编码">
					<u-input v-model="form.defaultSupplierCode" disabled input-align="right" />
				</u-form-item>
				<u-form-item label="采购价">
					<u-input v-model="form.purchasePrice" type="digit" input-align="right" />
				</u-form-item>
			</u-form>
		</view>

		<view class="vx-footer">
			<u-button type="primary" :custom-style="{ background: '#7367f0', borderColor: '#7367f0' }" :loading="saving" @click="submit">
				保存
			</u-button>
		</view>
	</view>
</template>

<script>
import { create, getInfo, update } from '@/api/kcg/productCenter'

function toOptions(list) {
	return list.map((o) => ({ fullName: o.label, id: o.value }))
}

export default {
	data() {
		return {
			id: '',
			saving: false,
			imageList: [],
			form: {
				skuCode: '',
				spuCode: '',
				productName: '',
				shortName: '',
				barcode: '',
				productType: 'standard',
				materialType: 'finished',
				category1: '',
				category2: '',
				category3: '',
				brand: '',
				productTags: '',
				salePrice: '',
				marketPrice: '',
				purchasePrice: '',
				firstMileFee: '',
				costPrice: '',
				protectedPrice: '',
				currency: 'CNY',
				saleStatus: 'pending',
				productDesc: '',
				orderRemark: '',
				internalRemark: '',
				defaultSupplierId: '',
				defaultSupplierCode: '',
				defaultSupplierName: ''
			},
			productTypeOptions: toOptions([
				{ label: '标准商品', value: 'standard' },
				{ label: '组合商品', value: 'combo' },
				{ label: '服务商品', value: 'service' },
				{ label: '称重商品', value: 'weigh' }
			]),
			materialOptions: toOptions([
				{ label: '成品', value: 'finished' },
				{ label: '半成品', value: 'semi' },
				{ label: '原材料', value: 'raw' },
				{ label: '包材', value: 'pack' }
			]),
			categoryOptions: toOptions([
				{ label: '方便食品', value: 'instant' },
				{ label: '休闲食品', value: 'snack' },
				{ label: '乳制品', value: 'dairy' },
				{ label: '饮料', value: 'beverage' }
			]),
			brandOptions: toOptions([
				{ label: 'KCG美味厨房', value: 'kcg' },
				{ label: '三只松鼠', value: 'sanzhisongshu' },
				{ label: '伊利', value: 'yili' },
				{ label: '农夫山泉', value: 'nongfu' },
				{ label: '乐事', value: 'lays' },
				{ label: '康师傅', value: 'kangshifu' }
			]),
			currencyOptions: toOptions([
				{ label: 'CNY', value: 'CNY' },
				{ label: 'USD', value: 'USD' },
				{ label: 'HKD', value: 'HKD' }
			]),
			statusOptions: toOptions([
				{ label: '待上架', value: 'pending' },
				{ label: '在售', value: 'onsale' },
				{ label: '暂停销售', value: 'paused' },
				{ label: '已停用', value: 'disabled' }
			])
		}
	},
	onLoad(query) {
		this.id = query.id || ''
		uni.setNavigationBarTitle({ title: this.id ? '编辑商品' : '新增商品' })
		if (this.id) this.loadInfo()
	},
	methods: {
		parseImages(raw) {
			if (!raw) return []
			try {
				const arr = typeof raw === 'string' ? JSON.parse(raw) : raw
				return Array.isArray(arr) ? arr : []
			} catch (e) {
				return []
			}
		},
		recalcCost() {
			const buy = Number(this.form.purchasePrice)
			const freight = Number(this.form.firstMileFee)
			const hasBuy = this.form.purchasePrice !== '' && !Number.isNaN(buy)
			const hasFreight = this.form.firstMileFee !== '' && !Number.isNaN(freight)
			if (hasBuy || hasFreight) {
				this.form.costPrice = String(((hasBuy ? buy : 0) + (hasFreight ? freight : 0)).toFixed(4))
			} else {
				this.form.costPrice = ''
			}
		},
		loadInfo() {
			getInfo(this.id).then((res) => {
				const data = res.data || {}
				Object.keys(this.form).forEach((k) => {
					if (data[k] !== undefined && data[k] !== null) this.form[k] = String(data[k])
				})
				this.imageList = this.parseImages(data.productImages)
				this.recalcCost()
			})
		},
		validate() {
			if (!this.form.productName) return '请输入商品名称'
			if (!this.form.productType) return '请选择商品类型'
			if (!this.form.materialType) return '请选择商品属性'
			if (!this.form.category1) return '请选择一级类目'
			if (!this.form.category2) return '请输入二级类目'
			if (!this.form.brand) return '请选择品牌'
			if (this.form.salePrice === '' || this.form.salePrice === null) return '请输入基本售价'
			return ''
		},
		submit() {
			const err = this.validate()
			if (err) {
				uni.showToast({ title: err, icon: 'none' })
				return
			}
			this.recalcCost()
			const payload = {
				...this.form,
				id: this.id || undefined,
				salePrice: Number(this.form.salePrice),
				marketPrice: this.form.marketPrice === '' ? null : Number(this.form.marketPrice),
				purchasePrice: this.form.purchasePrice === '' ? null : Number(this.form.purchasePrice),
				firstMileFee: this.form.firstMileFee === '' ? null : Number(this.form.firstMileFee),
				costPrice: this.form.costPrice === '' ? null : Number(this.form.costPrice),
				protectedPrice: this.form.protectedPrice === '' ? null : Number(this.form.protectedPrice),
				productImages: JSON.stringify(this.imageList || [])
			}
			this.saving = true
			const req = this.id ? update(payload) : create(payload)
			req
				.then(() => {
					uni.showToast({ title: '保存成功', icon: 'success' })
					setTimeout(() => uni.navigateBack(), 500)
				})
				.finally(() => {
					this.saving = false
				})
		}
	}
}
</script>

<style lang="scss" scoped>
.vx-form-page {
	min-height: 100vh;
	background: #f8f7fa;
	padding: 24rpx 24rpx 160rpx;
}
.vx-block {
	background: #fff;
	border-radius: 20rpx;
	padding: 8rpx 24rpx 16rpx;
	margin-bottom: 24rpx;
	border: 1px solid #ebe9f1;
}
.vx-title {
	padding: 20rpx 0 8rpx;
	font-weight: 700;
	color: #5d596c;
	border-left: 6rpx solid #7367f0;
	padding-left: 16rpx;
	margin: 12rpx 0 8rpx;
}
.vx-footer {
	position: fixed;
	left: 0;
	right: 0;
	bottom: 0;
	padding: 20rpx 32rpx calc(20rpx + env(safe-area-inset-bottom));
	background: #fff;
	border-top: 1px solid #ebe9f1;
}
</style>

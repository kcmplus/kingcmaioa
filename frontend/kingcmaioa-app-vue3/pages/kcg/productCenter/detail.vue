<template>
	<view class="vx-detail">
		<view class="vx-hero">
			<view class="vx-thumb">
				<image v-if="img" :src="kingcmaioa.getAuthImgUrl(img)" mode="aspectFill" />
				<text v-else>{{ (info.productName || '?').slice(0, 1) }}</text>
			</view>
			<view class="vx-hero-text">
				<view class="name">{{ info.productName || '-' }}</view>
				<view class="sub">{{ info.shortName || info.skuCode || '—' }}</view>
				<view class="tags">
					<text class="tag">{{ statusLabel }}</text>
					<text class="tag soft">{{ materialLabel }}</text>
				</view>
			</view>
		</view>

		<view class="vx-block">
			<view class="row"><text class="k">SKU</text><text class="v">{{ info.skuCode || '-' }}</text></view>
			<view class="row"><text class="k">SPU</text><text class="v">{{ info.spuCode || '-' }}</text></view>
			<view class="row"><text class="k">条码</text><text class="v">{{ info.barcode || '-' }}</text></view>
			<view class="row"><text class="k">品牌</text><text class="v">{{ brandLabel }}</text></view>
			<view class="row"><text class="k">类目</text><text class="v">{{ categoryText }}</text></view>
			<view class="row"><text class="k">基本售价</text><text class="v price">{{ info.salePrice ?? '-' }} {{ info.currency || 'CNY' }}</text></view>
			<view class="row"><text class="k">市场价</text><text class="v">{{ info.marketPrice ?? '-' }}</text></view>
			<view class="row"><text class="k">采购价</text><text class="v">{{ info.purchasePrice ?? '-' }}</text></view>
			<view class="row"><text class="k">头程费用</text><text class="v">{{ info.firstMileFee ?? '-' }}</text></view>
			<view class="row"><text class="k">成本价</text><text class="v">{{ info.costPrice ?? '-' }}</text></view>
			<view class="row"><text class="k">标签</text><text class="v">{{ info.productTags || '-' }}</text></view>
			<view class="row col"><text class="k">描述</text><text class="v">{{ info.productDesc || '-' }}</text></view>
			<view class="row col"><text class="k">订单备注</text><text class="v">{{ info.orderRemark || '-' }}</text></view>
			<view class="row col"><text class="k">内部备注</text><text class="v">{{ info.internalRemark || '-' }}</text></view>
		</view>

		<view class="vx-actions">
			<u-button type="primary" :custom-style="{ background: '#7367f0', borderColor: '#7367f0' }" @click="goEdit">编辑</u-button>
		</view>
	</view>
</template>

<script>
import { getInfo } from '@/api/kcg/productCenter'

const STATUS = { pending: '待上架', onsale: '在售', paused: '暂停销售', disabled: '已停用' }
const MATERIAL = { finished: '成品', semi: '半成品', raw: '原材料', pack: '包材' }
const BRAND = {
	kcg: 'KCG美味厨房',
	sanzhisongshu: '三只松鼠',
	yili: '伊利',
	nongfu: '农夫山泉',
	lays: '乐事',
	kangshifu: '康师傅'
}
const CAT = { instant: '方便食品', snack: '休闲食品', dairy: '乳制品', beverage: '饮料' }

export default {
	data() {
		return {
			id: '',
			info: {},
			img: ''
		}
	},
	computed: {
		statusLabel() {
			return STATUS[this.info.saleStatus] || this.info.saleStatus || '-'
		},
		materialLabel() {
			return MATERIAL[this.info.materialType] || this.info.materialType || '-'
		},
		brandLabel() {
			return BRAND[this.info.brand] || this.info.brand || '-'
		},
		categoryText() {
			const l1 = CAT[this.info.category1] || this.info.category1 || '-'
			const parts = [l1]
			if (this.info.category2) parts.push(this.info.category2)
			if (this.info.category3) parts.push(this.info.category3)
			return parts.join(' / ')
		}
	},
	onLoad(query) {
		this.id = query.id || ''
		if (this.id) this.load()
	},
	methods: {
		load() {
			getInfo(this.id).then((res) => {
				this.info = res.data || {}
				try {
					const arr = typeof this.info.productImages === 'string' ? JSON.parse(this.info.productImages) : this.info.productImages
					const first = Array.isArray(arr) ? arr[0] : null
					this.img = typeof first === 'string' ? first : first?.url || first?.thumbUrl || ''
				} catch (e) {
					this.img = ''
				}
			})
		},
		goEdit() {
			uni.navigateTo({ url: `/pages/kcg/productCenter/form?id=${this.id}` })
		}
	}
}
</script>

<style lang="scss" scoped>
.vx-detail {
	min-height: 100vh;
	background: #f8f7fa;
	padding: 24rpx 24rpx 160rpx;
}
.vx-hero {
	display: flex;
	gap: 24rpx;
	padding: 28rpx;
	border-radius: 20rpx;
	background: linear-gradient(135deg, rgba(115, 103, 240, 0.14), #fff);
	border: 1px solid #ebe9f1;
	margin-bottom: 24rpx;
}
.vx-thumb {
	width: 120rpx;
	height: 120rpx;
	border-radius: 20rpx;
	background: #fff;
	overflow: hidden;
	display: flex;
	align-items: center;
	justify-content: center;
	color: #7367f0;
	font-size: 44rpx;
	font-weight: 700;
	flex-shrink: 0;
	image {
		width: 100%;
		height: 100%;
	}
}
.name {
	font-size: 34rpx;
	font-weight: 700;
	color: #4b465c;
}
.sub {
	margin-top: 8rpx;
	color: #a5a3ae;
	font-size: 24rpx;
}
.tags {
	margin-top: 12rpx;
}
.tag {
	display: inline-block;
	margin-right: 12rpx;
	padding: 4rpx 14rpx;
	border-radius: 8rpx;
	background: rgba(115, 103, 240, 0.16);
	color: #7367f0;
	font-size: 22rpx;
	&.soft {
		background: rgba(40, 199, 111, 0.14);
		color: #28c76f;
	}
}
.vx-block {
	background: #fff;
	border-radius: 20rpx;
	border: 1px solid #ebe9f1;
	padding: 8rpx 24rpx;
}
.row {
	display: flex;
	justify-content: space-between;
	padding: 22rpx 0;
	border-bottom: 1px solid #f3f2f7;
	&.col {
		flex-direction: column;
		gap: 8rpx;
	}
	.k {
		color: #a5a3ae;
		font-size: 26rpx;
	}
	.v {
		color: #4b465c;
		font-size: 26rpx;
		text-align: right;
		max-width: 70%;
		&.price {
			font-weight: 700;
		}
	}
	&.col .v {
		text-align: left;
		max-width: 100%;
	}
}
.vx-actions {
	position: fixed;
	left: 0;
	right: 0;
	bottom: 0;
	padding: 20rpx 32rpx calc(20rpx + env(safe-area-inset-bottom));
	background: #fff;
	border-top: 1px solid #ebe9f1;
}
</style>

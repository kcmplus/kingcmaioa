<template>
	<view class="vx-page">
		<view class="vx-search-bar">
			<u-search
				v-model="keyword"
				placeholder="搜索商品/SKU/条码"
				:show-action="true"
				action-text="搜索"
				bg-color="#fff"
				@search="onSearch"
				@custom="onSearch"
			/>
		</view>

		<mescroll-uni ref="mescrollRef" @init="mescrollInit" @down="downCallback" @up="upCallback" top="100" :up="upOption">
			<view class="vx-list">
				<view v-for="item in list" :key="item.id" class="vx-card" @click="goDetail(item.id)">
					<view class="vx-card-main">
						<view class="vx-thumb">
							<image v-if="firstImg(item.productImages)" :src="kingcmaioa.getAuthImgUrl(firstImg(item.productImages))" mode="aspectFill" />
							<text v-else class="vx-fallback">{{ (item.productName || '?').slice(0, 1) }}</text>
						</view>
						<view class="vx-info">
							<view class="vx-name u-line-1">{{ item.productName }}</view>
							<view class="vx-sub u-line-1">{{ item.shortName || item.skuCode || item.barcode }}</view>
							<view class="vx-meta">
								<text class="vx-price">{{ item.salePrice ?? '-' }} {{ item.currency || 'CNY' }}</text>
								<text class="vx-badge" :class="statusClass(item.saleStatus)">{{ statusLabel(item.saleStatus) }}</text>
							</view>
						</view>
					</view>
					<view class="vx-card-foot">
						<text>{{ catLabel(item.category1) }}{{ item.category2 ? ' / ' + item.category2 : '' }}</text>
						<view class="vx-actions" @click.stop>
							<text class="act" @click="goEdit(item.id)">编辑</text>
							<text class="act danger" @click="onDelete(item)">删除</text>
						</view>
					</view>
				</view>
			</view>
		</mescroll-uni>

		<view class="com-addBtn vx-fab" @click="goAdd">
			<u-icon name="plus" size="48" color="#fff" />
		</view>
	</view>
</template>

<script>
import MescrollMixin from '@/uni_modules/mescroll-uni/components/mescroll-uni/mescroll-mixins.js'
import { getList, del } from '@/api/kcg/productCenter'

const STATUS_MAP = {
	pending: { label: '待上架', cls: 'warn' },
	onsale: { label: '在售', cls: 'ok' },
	paused: { label: '暂停', cls: 'muted' },
	disabled: { label: '停用', cls: 'err' }
}
const CAT_MAP = {
	instant: '方便食品',
	snack: '休闲食品',
	dairy: '乳制品',
	beverage: '饮料'
}

export default {
	mixins: [MescrollMixin],
	data() {
		return {
			keyword: '',
			list: [],
			upOption: {
				page: { size: 10 },
				noMoreSize: 5,
				empty: { tip: '暂无商品' }
			}
		}
	},
	methods: {
		firstImg(raw) {
			if (!raw) return ''
			try {
				const arr = typeof raw === 'string' ? JSON.parse(raw) : raw
				const first = Array.isArray(arr) ? arr[0] : null
				return typeof first === 'string' ? first : first?.thumbUrl || first?.url || ''
			} catch (e) {
				return ''
			}
		},
		statusLabel(v) {
			return (STATUS_MAP[v] || { label: v || '-' }).label
		},
		statusClass(v) {
			return (STATUS_MAP[v] || { cls: 'muted' }).cls
		},
		catLabel(v) {
			return CAT_MAP[v] || v || '-'
		},
		onSearch() {
			this.list = []
			this.mescroll.resetUpScroll()
		},
		upCallback(page) {
			getList(
				{
					keyword: this.keyword,
					currentPage: page.num,
					pageSize: page.size
				},
				{ load: false }
			)
				.then((res) => {
					const data = res.data || {}
					const rows = data.list || []
					this.mescroll.endSuccess(rows.length)
					if (page.num === 1) this.list = []
					this.list = this.list.concat(rows)
					this.kingcmaioa.prepareImageUrls(rows.map(item => this.firstImg(item.productImages))).then(() => this.$forceUpdate())
				})
				.catch(() => {
					this.mescroll.endErr()
				})
		},
		goAdd() {
			uni.navigateTo({ url: '/pages/kcg/productCenter/form' })
		},
		goEdit(id) {
			uni.navigateTo({ url: `/pages/kcg/productCenter/form?id=${id}` })
		},
		goDetail(id) {
			uni.navigateTo({ url: `/pages/kcg/productCenter/detail?id=${id}` })
		},
		onDelete(item) {
			uni.showModal({
				title: '提示',
				content: `确定删除「${item.productName}」吗？`,
				success: (r) => {
					if (!r.confirm) return
					del(item.id).then(() => {
						uni.showToast({ title: '已删除', icon: 'success' })
						this.onSearch()
					})
				}
			})
		}
	}
}
</script>

<style lang="scss" scoped>
.vx-page {
	min-height: 100vh;
	background: #f8f7fa;
}
.vx-search-bar {
	padding: 16rpx 24rpx;
	background: #fff;
	border-bottom: 1px solid #ebe9f1;
}
.vx-list {
	padding: 24rpx;
}
.vx-card {
	background: #fff;
	border-radius: 20rpx;
	margin-bottom: 24rpx;
	border: 1px solid #ebe9f1;
	box-shadow: 0 8rpx 24rpx rgba(75, 70, 92, 0.06);
	overflow: hidden;
}
.vx-card-main {
	display: flex;
	padding: 24rpx;
	gap: 20rpx;
}
.vx-thumb {
	width: 96rpx;
	height: 96rpx;
	border-radius: 16rpx;
	overflow: hidden;
	background: #f3f2f7;
	display: flex;
	align-items: center;
	justify-content: center;
	flex-shrink: 0;
	image {
		width: 100%;
		height: 100%;
	}
}
.vx-fallback {
	color: #7367f0;
	font-weight: 700;
	font-size: 36rpx;
}
.vx-info {
	flex: 1;
	min-width: 0;
}
.vx-name {
	font-size: 30rpx;
	font-weight: 600;
	color: #4b465c;
}
.vx-sub {
	margin-top: 6rpx;
	font-size: 24rpx;
	color: #a5a3ae;
}
.vx-meta {
	margin-top: 12rpx;
	display: flex;
	align-items: center;
	justify-content: space-between;
}
.vx-price {
	font-weight: 700;
	color: #4b465c;
}
.vx-badge {
	font-size: 22rpx;
	padding: 4rpx 14rpx;
	border-radius: 8rpx;
	&.ok {
		background: rgba(40, 199, 111, 0.16);
		color: #28c76f;
	}
	&.warn {
		background: rgba(255, 159, 67, 0.16);
		color: #ff9f43;
	}
	&.err {
		background: rgba(234, 84, 85, 0.16);
		color: #ea5455;
	}
	&.muted {
		background: #f3f2f7;
		color: #a5a3ae;
	}
}
.vx-card-foot {
	display: flex;
	justify-content: space-between;
	align-items: center;
	padding: 16rpx 24rpx;
	border-top: 1px solid #f0eef5;
	font-size: 24rpx;
	color: #a5a3ae;
}
.vx-actions .act {
	margin-left: 24rpx;
	color: #7367f0;
	&.danger {
		color: #ea5455;
	}
}
.vx-fab {
	background: #7367f0 !important;
}
</style>

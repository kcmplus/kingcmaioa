<template>
	<view class="seg-container" :style="containerStyle">
		<view class="seg-thumb" :style="thumbStyle">
			<text class="seg-text active" :style="activeTextStyle">{{ currentLabel }}</text>
		</view>
		<view v-for="(item, idx) in list" :key="'seg-'+idx" class="seg-item" :style="itemStyle(idx)"
			@tap="onSelect(item)">
			<text class="seg-text">{{ item.name }}</text>
		</view>
	</view>
</template>

<script>
	export default {
		name: 'SegmentSwitch',
		props: {
			// 容器高度（rpx）
			height: {
				type: Number,
				default: 72
			},
			// 文字字号（rpx）
			fontSize: {
				type: Number,
				default: 26
			},
			// 容器背景色
			bgColor: {
				type: String,
				default: '#f2f3f5'
			},
			// 滑块背景色
			buttonColor: {
				type: String,
				default: '#ffffff'
			},
			// 激活文字颜色（滑块内）
			activeColor: {
				type: String,
				default: '#ff8c00'
			},
			// 未激活文字颜色（底层）
			inactiveColor: {
				type: String,
				default: '#9aa1ae'
			},
			// 选项数组
			// 例如：[{ name:'待发货' }, { name:'待付款' }, { name:'待评价' }]
			list: {
				type: Array,
				default: () => ([])
			},
			// 当前激活索引
			current: {
				type: Number,
				default: 0
			},
			// 滑块与容器统一边距（rpx）上下左右一致
			thumbMarginRpx: {
				type: Number,
				default: 6
			},
			// 容器圆角（rpx），-1 表示自动为 height/2
			containerRadiusRpx: {
				type: Number,
				default: -1
			},
			// 滑块圆角（rpx），-1 表示自动为 滑块高度/2
			thumbRadiusRpx: {
				type: Number,
				default: -1
			}
		},
		data() {
			return {
				// 容器实际宽度（px）
				wrapWidth: 0,
				// 每个段位宽度（px）
				segWidth: 0,
				// 滑块 left 值（px）
				thumbLeft: 0,
				// thumbMarginRpx 转换的 px 值
				thumbMarginPx: 0
			}
		},
		computed: {
			// 容器内联样式
			containerStyle() {
				const r = this.containerRadiusRpx >= 0 ? this.containerRadiusRpx : this.height / 2;
				return `height:${this.height}rpx;background:${this.bgColor};border-radius:${r}rpx;padding:0 ${this.thumbMarginRpx}rpx`;
			},
			// 滑块内联样式
			thumbStyle() {
				const heightRpx = this.height - this.thumbMarginRpx * 2;
				const radius = this.thumbRadiusRpx >= 0 ? this.thumbRadiusRpx : heightRpx / 2;
				return `height:${heightRpx}rpx;top:${this.thumbMarginPx}px;left:${this.thumbLeft}px;width:${this.segWidth - this.thumbMarginPx*2}px;background:${this.buttonColor};border-radius:${radius}rpx`;
			},
			// 激活文字的样式
			activeTextStyle() {
				return `color:${this.activeColor};font-size:${this.fontSize}rpx`;
			},
			// 当前激活项对应的文案
			currentLabel() {
				const it = this.list[this.current];
				return it ? (it.name ?? '') : '';
			}
		},
		watch: {
			// 高度改变时重新测量
			height() {
				this.$nextTick(() => this.measure());
			},
			// 边距改变时重新测量
			thumbMarginRpx() {
				this.$nextTick(() => this.measure());
			},
			// 列表改变时重新测量
			list: {
				deep: true,
				handler() {
					this.$nextTick(() => this.measure());
				}
			},
			// current 改变时移动滑块
			current() {
				this.updateThumbLeft();
			}
		},
		onReady() {
			// 等待节点渲染完毕再测量
			this.$nextTick(() => this.measure());
		},
		methods: {
			// 触发布局重算（外部可能在面板上改参数）
			reflow() {
				this.$nextTick(() => this.measure());
			},
			// 测量容器宽度并计算每段宽度与 px 边距
			measure() {
				const q = uni.createSelectorQuery().in(this);
				q.select('.seg-container').boundingClientRect(rect => {
					if (!rect) return;
					this.wrapWidth = rect.width;
					const scale = this.wrapWidth / 750; // 设计基准 750，对应 rpx->px
					this.thumbMarginPx = this.thumbMarginRpx * scale;
					const innerWidth = this.wrapWidth - this.thumbMarginPx * 2;
					this.segWidth = innerWidth / Math.max(1, this.list.length);
					this.updateThumbLeft();
				}).exec();
			},
			// 根据 current 计算滑块的 left（px）
			updateThumbLeft() {
				this.thumbLeft = this.thumbMarginPx + this.current * this.segWidth + this.thumbMarginPx;
			},
			// 底层项的样式：颜色由 inactiveColor 控制
			itemStyle() {
				return `flex:1;justify-content:center;align-items:center;color:${this.inactiveColor};font-size:${this.fontSize}rpx`;
			},
			// 点击某一项，派发 change 事件
			onSelect(item) {
				this.$emit('change', item);
			}
		}
	}
</script>

<style lang="scss">
	.seg-container {
		position: relative;
		display: flex;
		box-shadow: 0 8rpx 18rpx rgba(0, 0, 0, .06) inset, 0 6rpx 12rpx rgba(0, 0, 0, .04);

		.seg-thumb {
			position: absolute;
			display: flex;
			align-items: center;
			justify-content: center;
			transition: left .18s ease;
			box-shadow: 0 6rpx 14rpx rgba(0, 0, 0, .08);

			.seg-text {
				font-weight: 600;
				color: inherit;
				max-width: 100%;
				overflow: hidden;
				text-overflow: ellipsis;
				white-space: nowrap;
			}

			.active {
				color: inherit;
			}
		}

		.seg-item {
			display: flex;
			height: 100%;
			align-items: center;
			justify-content: center;
			overflow: hidden;
		}
	}
</style>

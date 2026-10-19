<template>
	<view class="kingcmaioa-progress-slider" :class="{'is-disabled': disabled}">
		<view
			class="progress-track"
			:class="{'is-interactive': !disabled}"
			:style="{
				backgroundColor: trackColor,
				height: barHeight + 'rpx',
				borderRadius: barHeight / 2 + 'rpx'
			}"
			@touchstart.stop="onTouchStart"
			@touchmove.stop.prevent="onTouchMove"
			@touchend.stop="onTouchEnd">
			<view
				class="progress-fill"
				:style="{
					width: percent + '%',
					backgroundColor: activeColor,
					borderRadius: barHeight / 2 + 'rpx'
				}" />
		</view>
		<view v-if="showPercent" class="progress-text" :style="{ color: textColor }">{{ displayPercent }}</view>
	</view>
</template>
<script>
	export default {
		name: 'kingcmaioa-slider',
		props: {
			modelValue: {
				type: [Number, String],
				default: 0
			},
			min: {
				type: Number,
				default: 0
			},
			max: {
				type: Number,
				default: 100
			},
			step: {
				type: Number,
				default: 1
			},
			disabled: {
				type: Boolean,
				default: false
			},
			activeColor: {
				type: String,
				default: '#4A6FA5'
			},
			trackColor: {
				type: String,
				default: '#EBEFF5'
			},
			textColor: {
				type: String,
				default: '#8C9BAB'
			},
			showPercent: {
				type: Boolean,
				default: true
			},
			barHeight: {
				type: Number,
				default: 16
			}
		},
		data() {
			return {
				innerValue: 0,
				trackRect: null
			}
		},
		computed: {
			percent() {
				const range = this.max - this.min
				if (range <= 0) return 0
				const val = Math.min(this.max, Math.max(this.min, Number(this.innerValue) || 0))
				return Math.round(((val - this.min) / range) * 100)
			},
			displayPercent() {
				return `${this.percent}%`
			}
		},
		watch: {
			modelValue: {
				handler(val) {
					this.innerValue = val
				},
				immediate: true,
				deep: true
			}
		},
		methods: {
			snapValue(ratio) {
				const range = this.max - this.min
				let val = this.min + ratio * range
				if (this.step > 0) {
					val = Math.round((val - this.min) / this.step) * this.step + this.min
				}
				return Math.min(this.max, Math.max(this.min, val))
			},
			updateValue(val) {
				if (this.disabled) return
				this.innerValue = val
				this.$emit('update:modelValue', val)
				this.$emit('change', val)
			},
			getValueFromTouch(event) {
				const touch = event.touches && event.touches[0]
				if (!touch) return this.innerValue
				const query = uni.createSelectorQuery().in(this)
				return new Promise((resolve) => {
					query.select('.progress-track').boundingClientRect((rect) => {
						if (!rect || !rect.width) {
							resolve(this.innerValue)
							return
						}
						const ratio = Math.min(1, Math.max(0, (touch.clientX - rect.left) / rect.width))
						resolve(this.snapValue(ratio))
					}).exec()
				})
			},
			async onTouchStart(event) {
				if (this.disabled) return
				const val = await this.getValueFromTouch(event)
				this.updateValue(val)
			},
			async onTouchMove(event) {
				if (this.disabled) return
				const val = await this.getValueFromTouch(event)
				this.updateValue(val)
			},
			onTouchEnd() {}
		}
	}
</script>
<style lang="scss" scoped>
	.kingcmaioa-progress-slider {
		width: 100%;
		padding: 8rpx 0;

		.progress-track {
			position: relative;
			width: 100%;
			overflow: hidden;

			&.is-interactive {
				cursor: pointer;
			}
		}

		.progress-fill {
			position: absolute;
			top: 0;
			left: 0;
			height: 100%;
			transition: width 0.2s ease;
		}

		.progress-text {
			margin-top: 10rpx;
			font-size: 24rpx;
			line-height: 1;
			text-align: left;
		}

		&.is-disabled {
			.progress-track.is-interactive {
				cursor: default;
			}
		}
	}
</style>

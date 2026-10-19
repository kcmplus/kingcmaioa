<template>
	<view class="kingcmaioa-switch">
		<u-switch v-model="innerValue" :active-value="activeValue" :inactive-value="inactiveValue" :disabled="disabled"
			:class="{'kingcmaioa-switch-disabled':disabled}" @change="onChange" :size="size"></u-switch>
	</view>

</template>
<script>
	export default {
		name: 'kingcmaioa-switch',
		props: {
			modelValue: {
				type: [String, Number, Boolean],
			},
			activeValue: {
				type: [String, Number, Boolean],
				default: 1
			},
			inactiveValue: {
				type: [String, Number, Boolean],
				default: 0
			},
			size: {
				default: 40
			},
			disabled: {
				type: Boolean,
				default: false
			},
		},
		data() {
			return {
				innerValue: ''
			}
		},
		watch: {
			modelValue: {
				handler(val) {
					this.innerValue = !!Number(val)
				},
				immediate: true,
			}
		},
		methods: {
			onChange(val) {
				this.$emit('update:modelValue', val)
				this.$emit('change', val)
			},
		}
	}
</script>
<style scoped lang="scss">
	.kingcmaioa-switch {
		width: 100%;
		display: flex;
		justify-content: flex-end;
		align-items: center;

		:deep(.u-switch--disabled) {
			background-color: #E6E6E6 !important;
			border-color: #D9D9D9 !important;
		}

		.kingcmaioa-switch-disabled {
			:deep(.u-switch__node) {
				background-color: #E6E6E6 !important;
				border-color: #D9D9D9 !important;
			}
		}

	}
</style>

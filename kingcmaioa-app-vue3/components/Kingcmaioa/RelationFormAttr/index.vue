<template>
	<view class="kingcmaioa-relation-form-attr">
		<u-input v-model="innerValue" input-align='right' disabled :placeholder="placeholder" />
	</view>
</template>

<script>
	import {
		useBaseStore
	} from '@/store/modules/base'
	const baseStore = useBaseStore()
	export default {
		name: 'kingcmaioa-relation-form-attr',
		props: {
			modelValue: {
				type: [String, Number],
				default: ''
			},
			showField: {
				type: String,
				default: ''
			},
			relationField: {
				type: String,
				default: ''
			},
			type: {
				type: String,
				default: 'relationFormAttr'
			},
			isStorage: {
				type: Number,
				default: 0
			},
		},
		data() {
			return {
				innerValue: '',
				placeholder: ''
			}
		},
		computed: {
			relationData() {
				return baseStore.relationData
			}
		},
		watch: {
			relationData: {
				handler(val) {
					if (!this.showField || !this.relationField) return
					let obj = val[this.relationField] || {}
					this.innerValue = obj[this.showField] ? obj[this.showField] : ''
					this.$emit('change', this.innerValue)
				},
				deep: true
			},
			innerValue(val) {
				this.$emit('update:modelValue', val)
			}
		},
		created() {
			const placeholder = this.type === 'relationFormAttr' ? this.isStorage ? this.$t(
					'component.kingcmaioa.relationFormAttr.storage') : this.$t('component.kingcmaioa.relationFormAttr.unStorage') :
				this.isStorage ? this.$t('component.kingcmaioa.popupAttr.storage') : this.$t(
					'component.kingcmaioa.popupAttr.unStorage')
			this.placeholder = placeholder
		}
	}
</script>

<style lang="scss" scoped>
	.kingcmaioa-relation-form-attr {
		width: 100%;
		text-align: right;
	}
</style>

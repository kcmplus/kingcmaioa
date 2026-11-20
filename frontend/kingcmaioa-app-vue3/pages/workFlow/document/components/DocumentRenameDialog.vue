<template>
	<uni-popup ref="inputDialog" type="dialog" class="document-rename-popup diyPopup">
		<uni-popup-dialog ref="inputClose" mode="input" :title="title" placeholder="请输入内容" before-close
			@confirm="onConfirm" @close="onClose" class="popup-dialog">
			<view class="u-p-t-20 u-p-b-20" style="width: 100%;">
				<u-input v-model="innerValue" placeholder="请输入" :auto-height="false" maxlength="99999"
					:clearable="true" :border="true" style="width: 100%;" @input="onInput" />
			</view>
		</uni-popup-dialog>
	</uni-popup>
</template>

<script>
	export default {
		name: 'DocumentRenameDialog',
		props: {
			title: {
				type: String,
				default: ''
			},
			value: {
				type: String,
				default: ''
			}
		},
		data() {
			return {
				innerValue: ''
			}
		},
		watch: {
			value: {
				handler(val) {
					this.innerValue = val || ''
				},
				immediate: true
			}
		},
		methods: {
			syncFromProp() {
				this.innerValue = this.value || ''
			},
			open(position = 'center') {
				this.syncFromProp()
				this.$nextTick(() => {
					this.$refs.inputDialog.open(position)
				})
			},
			close() {
				this.$refs.inputDialog.close()
			},
			onInput(val) {
				this.innerValue = val
				this.$emit('input', val)
			},
			onConfirm(e) {
				this.$emit('confirm', e)
			},
			onClose() {
				this.$emit('close')
			}
		}
	}
</script>

<style lang="scss" scoped>
	@import '../styles/document-operation.scss';
</style>

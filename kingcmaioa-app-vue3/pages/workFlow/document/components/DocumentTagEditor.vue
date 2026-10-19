<template>
	<u-popup v-model="innerShow" mode="bottom">
		<view class="document-tag-editor">
			<view class="u-flex u-p-l-20 u-p-r-20" style="justify-content: space-between;height: 88rpx;">
				<text style="color: #2979ff;" @click="onCancel">取消</text>
				<text>标签</text>
				<text style="color: #2979ff;" v-if="selectedCount" @click="onConfirm">确定</text>
			</view>
			<checkbox-group @click.stop @change="onChange">
				<label class="checkbox-label" v-for="(item, index) in tagDataList" :key="index">
					<view class="u-flex">
						<checkbox :value="item.id" :checked="item.checked" activeBackgroundColor="#0177FF"
							iconColor="#fff" style="transform:scale(0.7)" />
						<view>{{ item.fullName }}</view>
					</view>
				</label>
			</checkbox-group>
		</view>
	</u-popup>
</template>

<script>
	export default {
		name: 'DocumentTagEditor',
		props: {
			show: {
				type: Boolean,
				default: false
			},
			tagDataList: {
				type: Array,
				default: () => []
			},
			selectedCount: {
				type: Number,
				default: 0
			}
		},
		computed: {
			innerShow: {
				get() {
					return this.show
				},
				set(val) {
					this.$emit('update:show', val)
				}
			}
		},
		methods: {
			onCancel() {
				this.$emit('cancel')
			},
			onConfirm() {
				this.$emit('confirm')
			},
			onChange(e) {
				this.$emit('change', e)
			}
		}
	}
</script>

<style lang="scss" scoped>
	@import '../styles/document-operation.scss';
</style>

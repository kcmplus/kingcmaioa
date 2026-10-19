<template>
	<view class="kingcmaioa-upload-img">
		<view :class="'kingcmaioa-upload kingcmaioa-upload-'+align">
			<template v-if="fileList.length">
				<view class="u-list-item u-preview-wrap" v-for="(item, index) in fileList" :key="index">
					<view v-if="!disabled&&!detailed" class="u-delete-icon" @tap.stop="deleteItem(index)">
						<u-icon class="u-icon" name="close" size="20" color="#ffffff"></u-icon>
					</view>
					<image class="u-preview-image" :src="kingcmaioa.getAuthImgUrl(item.url)" mode="aspectFill"
						@tap.stop="doPreviewImage(index)"></image>
					<view class="imgMake" v-if="showImgMake"></view>
				</view>
			</template>
			<u-upload v-if="!detailed" width="150" height="150" :action="baseURL+'/api/file/Uploader/annexpic'"
				:header="uploadHeaders" @on-list-change="onListChange" :max-count="realLimit" :show-upload-list="false"
				:show-progress="false" :deletable="deletable" :uploadText='buttonText' @on-success="onSuccess"
				@on-error="handleError" ref="uUpload" :file-list="lists" :disabled='disabled'
				:class="{'kingcmaioa-upload-disabled':disabled}">
			</u-upload>
		</view>
	</view>
</template>

<script>
	import kingcmaioa from '@/utils/kingcmaioa'
	import {
		getOcrData
	} from '@/api/apply/visualDev.js'
	export default {
		name: 'kingcmaioa-upload-img',
		props: {
			modelValue: {
				type: String,
				default: ""
			},
			limit: {
				type: Number,
				default: 1
			},
			disabled: {
				type: Boolean,
				default: false
			},
			detailed: {
				type: Boolean,
				default: false
			},
			ocrType: {
				type: String,
				default: ''
			},
			align: {
				type: String,
				default: 'right'
			},
			buttonText: {
				type: String,
				default: '点击上传'
			}
		},
		data() {
			return {
				showImgMake: false,
				fileList: [],
				realLimit: 0,
				deletable: true,
				uploadHeaders: {
					Authorization: ''
				},
				lists: []
			}
		},
		watch: {
			limit(val) {
				this.realLimit = val
			},
			modelValue: {
				immediate: true,
				handler(val) {
					if (!val) return this.fileList = []
					this.fileList = [{
						url: val
					}]
				}
			}
		},
		created() {
			this.uploadHeaders.Authorization = uni.getStorageSync('token')
			this.$nextTick(() => {
				this.lists = this.fileList || []
			})
			this.realLimit = this.limit
			if (this.disabled) this.deletable = false
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			}
		},
		methods: {
			onSuccess(data, index, lists, name) {
				if (data.code == 200) {
					this.fileList.push({
						name: lists[index].file.name,
						fileId: data.data.name,
						url: data.data.url
					})
					let ocrData = {
						type: this.ocrType,
						url: data.data.url
					}
					this.showImgMake = true
					getOcrData(ocrData).then(res => {
						this.$emit('update:modelValue', data.data.url);
						this.$emit('change', data.data.url, res.data);
						this.showImgMake = false
					}).catch(err => {
						this.showImgMake = false
					})
				} else {
					lists.splice(index, 1)
					this.$u.toast(data.msg)
				}
			},
			handleError(res, index, lists, name) {
				lists.splice(index, 1)
			},
			deleteItem(index) {
				uni.showModal({
					title: '提示',
					content: '您确定要删除此项吗？',
					success: res => {
						if (res.confirm) {
							this.$refs.uUpload.remove(index);
							this.fileList.splice(index, 1)
							this.$emit('update:modelValue', "")
							this.$emit('change', this.fileList)
							uni.showToast({
								title: '移除成功',
								icon: 'none'
							});
						}
					}
				});
			},
			onListChange(lists) {
				this.lists = lists || [];
			},
			doPreviewImage(index = 0) {
				const images = this.fileList.map(item => kingcmaioa.getAuthImgUrl(item.url));
				uni.previewImage({
					urls: images,
					current: images[index],
					success: () => {},
					fail: () => {
						uni.showToast({
							title: '预览图片失败',
							icon: 'none'
						});
					}
				});
			},
		}
	}
</script>
<style lang="scss" scoped>
	.kingcmaioa-upload-img {
		width: 100%;

		.kingcmaioa-upload {
			width: 100%;
			display: flex;
			flex-wrap: wrap;
			align-items: center;

			&.kingcmaioa-upload-right {
				justify-content: flex-end;
			}

			&.kingcmaioa-upload-left {
				justify-content: flex-start;
			}

			:deep(.u-upload) {
				.u-list-item {
					margin: 0 !important;
				}
			}

			.kingcmaioa-upload-disabled {
				:deep(.u-add-wrap) {
					color: #E6E6E6 !important;
					border-color: #D9D9D9 !important;
				}

				:deep(.u-add-tips) {
					color: #9B9B9B !important;
				}

				:deep(.u-icon) {
					color: #9B9B9B !important;
				}
			}

			.u-preview-wrap {
				width: 150rpx;
				height: 150rpx;
				border: 1px solid #ebecee;
				overflow: hidden;
				margin: 10rpx;
				background: rgb(244, 245, 246);
				position: relative;
				border-radius: 10rpx;
				/* #ifndef APP-NVUE */
				display: flex;
				/* #endif */
				align-items: center;
				justify-content: center;

				.u-preview-image {
					display: block;
					width: 100%;
					height: 100%;
					border-radius: 10rpx;
					margin: 0
				}

				.u-delete-icon {
					position: absolute;
					top: 10rpx;
					right: 10rpx;
					z-index: 10;
					background-color: $u-type-error;
					border-radius: 100rpx;
					width: 44rpx;
					height: 44rpx;
					/* #ifndef APP-NVUE */
					display: flex;
					/* #endif */
					align-items: center;
					justify-content: center;
				}

				.imgMake {
					width: 76px;
					height: 76px;
					background-color: #000000;
					opacity: 0.3;
					color: #fff;
					border-radius: 8rpx;
					position: absolute;
					top: 0;
					z-index: 99;

					&::before {
						content: " ";
						display: inline-block;
						width: 36rpx;
						height: 36rpx;
						border: 4rpx solid;
						border-color: #f9f9f9 #f7f7f7 transparent;
						border-radius: 50%;
						animation: loading 1s linear both infinite;
						position: absolute;
						top: calc(50% - 20rpx);
						left: calc(50% - 20rpx);
					}
				}

				.u-icon {
					/* #ifndef APP-NVUE */
					display: flex;
					/* #endif */
					align-items: center;
					justify-content: center;
				}
			}
		}

		@keyframes loading {

			0% {
				transform: rotate(0);
			}

			100% {
				transform: rotate(360deg);
			}
		}
	}
</style>

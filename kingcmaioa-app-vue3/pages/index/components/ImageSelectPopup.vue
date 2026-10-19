<template>
	<u-popup class="kingcmaioa-tree-select-popup" mode="right" v-model="showPopup" width="100%" @close="close">
		<view class="kingcmaioa-tree-select-body">
			<view class="kingcmaioa-tree-select-title">
				<text class="icon-ym icon-ym-report-icon-preview-pagePre backIcon" @tap="close()"></text>
				<view class="title">{{ popupTitle}}</view>
			</view>
			<view class="image-popup-body">
				<view class="image-popup-cap">自定义</view>
				<view class="img-list">
					<view class="img-item add-item" @click="uploadImg()">
						<u-icon name="plus" size="40" color="#888"></u-icon>
					</view>
					<view class="img-item" :class="{ active: item === selected }" v-for="(item, i) in list" :key="i"
						@click="selected = item">
						<image :src="getAuthImgUrl(item)" mode="aspectFill" class="img-item-img" />
						<view v-if="item === selected" class="icon-checked">
							<u-icon name="checkmark" size="16" color="#fff" class="checked"></u-icon>
						</view>
					</view>
				</view>
				<view class="image-popup-cap">系统内置</view>
				<view class="img-list">
					<view class="img-item" :class="{ active: item === selected }" v-for="(item, i) in sysImgList"
						:key="i" @click="selected = item">
						<image :src="getAuthImgUrl(item)" mode="aspectFill" class="img-item-img" />
						<view v-if="item === selected" class="icon-checked">
							<u-icon name="checkmark" size="16" color="#fff" class="checked"></u-icon>
						</view>
					</view>
				</view>
				<KingcmaioaEmpty v-if="!sysImgList.length" />
			</view>
			<!-- 底部按钮 -->
			<view class="kingcmaioa-tree-select-actions">
				<u-button class="buttom-btn" @click="close()">{{$t('common.cancelText')}}</u-button>
				<u-button class="buttom-btn" type="primary" @click="handleConfirm()">{{$t('common.okText')}}</u-button>
			</view>
		</view>
	</u-popup>
</template>
<script>
	import {
		getIconList
	} from '@/api/workFlow/document'
	import kingcmaioa from '@/utils/kingcmaioa'

	export default {
		props: {
			selectedImage: {
				type: String,
				default: ''
			},
			type: {
				type: String,
				default: 'Avatar'
			},
			// 通过双向绑定控制组件的弹出与收起
			modelValue: {
				type: Boolean,
				default: false
			},
			popupTitle: {
				type: String,
				default: '选择图片'
			},
			// 弹出的z-index值
			zIndex: {
				type: [String, Number],
				default: 0
			},
			allowClear: {
				default: true,
				type: Boolean
			},
		},
		data() {
			return {
				selected: '',
				showPopup: false,
				list: [],
				sysImgList: [],
			};
		},
		watch: {
			// 在select弹起的时候，重新初始化所有数据
			modelValue: {
				handler(val) {
					this.showPopup = val
					if (val) setTimeout(() => this.init(), 10);
				},
				immediate: true
			},
		},
		computed: {
			getAuthImgUrl() {
				return kingcmaioa.getAuthImgUrl
			},
			uZIndex() {
				// 如果用户有传递z-index值，优先使用
				return this.zIndex ? this.zIndex : this.$u.zIndex.popup;
			},
		},
		methods: {
			init() {
				this.list = []
				this.sysImgList = []
				this.selected = this.selectedImage || ''
				this.getList();
				this.getSysImgList();
			},
			getList() {
				getIconList({
					tag: this.type,
					type: 1
				}).then((res) => {
					this.list = res.data.list || [];
				});
			},
			getSysImgList() {
				getIconList({
					tag: this.type,
					type: 0
				}).then((res) => {
					this.sysImgList = res.data.list || [];
				});
			},
			uploadImg() {
				uni.chooseImage({
					count: 1,
					sizeType: ['original', 'compressed'],
					success: (res) => {
						// #ifdef H5
						let isAccept = new RegExp('image/*').test(res.tempFiles[0].type)
						if (!isAccept) return this.$u.toast(`请上传图片`)
						// #endif
						let tempFilePaths = res.tempFilePaths[0]
						uni.uploadFile({
							url: this.define.baseURL + '/api/file/Document/UploadIcon',
							filePath: tempFilePaths,
							name: 'file',
							header: {
								'Authorization': uni.getStorageSync('token')
							},
							formData: {
								tag: this.type
							},
							success: (uploadFileRes) => {
								const data = JSON.parse(uploadFileRes.data)
								if (data.code === 200) {
									const imageUrl = data.data.url;
									this.selected = imageUrl
									this.list.unshift(imageUrl);
								} else {
									this.$u.toast(data.msg)
								}
							},
							fail: (err) => {
								this.$u.toast('头像更换失败')
							}
						});
					}
				});
			},
			handleConfirm() {
				this.$emit('confirm', this.selected);
				this.close();
			},
			close() {
				this.$emit('close', false);
			},
		}
	};
</script>
<style lang="scss">
	.kingcmaioa-tree-select-actions {
		position: fixed;
		bottom: 0;
	}

	.kingcmaioa-tree-select-body {

		height: 100%;
		display: flex;
		flex-direction: column;

		.image-popup-body {
			flex: 1;
			overflow: auto;
			padding: 20rpx 20rpx 108rpx;
		}

		.image-popup-cap {
			margin-bottom: 20rpx;
		}

		.img-list {
			display: grid;
			grid-template-columns: repeat(auto-fill, 100rpx);
			grid-auto-rows: 100rpx;
			gap: 10rpx;
			justify-content: space-between;
			margin-bottom: 20rpx;
		}

		.img-item {
			position: relative;
			width: 100rpx;
			height: 100rpx;
			overflow: hidden;
			cursor: pointer;
			border-radius: 10rpx;

			&.add-item {
				display: flex;
				align-items: center;
				justify-content: center;
				border: 1rpx #888888 dashed;
			}

			.img-item-img {
				width: 100rpx;
				height: 100rpx;
			}

			.icon-checked {
				position: absolute;
				right: 0;
				bottom: 0;
				display: block;
				width: 16rpx;
				height: 16rpx;
				border: 16rpx solid $u-type-primary;
				border-top: 16rpx solid transparent !important;
				border-left: 16rpx solid transparent !important;
				border-bottom-right-radius: 8rpx;

				.checked {
					position: absolute;
					top: -1rpx;
					left: -1rpx;
				}
			}

			&.active {
				border: 1px solid $u-type-primary;
				box-shadow: 0 0 6rpx rgb(6 58 108 / 26%);
			}
		}
	}

	.scroll-view {
		height: 100%;
	}
</style>

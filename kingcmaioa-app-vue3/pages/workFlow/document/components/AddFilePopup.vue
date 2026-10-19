<template>
	<u-popup :maskCloseAble="maskCloseAble" mode="bottom" v-model="showPopup" :safeAreaInsetBottom="safeAreaInsetBottom"
		@close="close">
		<view class="poup-box">
			<view class="poup-head u-flex">
				<text class="left-txt" v-if="cancelBtn" :style="{ color: cancelColor }"
					@tap="close()">{{cancelText}}</text>
				<text class="title">{{title}}</text>
				<text class="right-txt" v-if="confirmBtn" :style="{ color: confirmColor }" @tap.stop="handleConfirm()"
					@touchmove.stop="">{{confirmText}}</text>
			</view>
			<view class="poup-content">
				<scroll-view :scroll-y="true" class="scroll-view-sty">
					<view class="poup-content-item u-flex" @click="radioGroupChange('add')" v-if="showAddFile">
						<text class="u-m-r-20 u-font-28 icon-ym icon-ym-add-folder"></text>
						<text>新建文件夹</text>
					</view>
					<!-- #ifndef  MP-ALIPAY -->
					<view v-if="needPickFolder" class="poup-content-item u-flex kingcmaioa-file-box" @click="clickUpload">
						<text class="u-m-r-20 icon-ym icon-ym-generator-menu"></text>
						<text>上传文件</text>
					</view>
					<view v-else class="poup-content-item u-flex kingcmaioa-file-box" @click="directUpload">
						<text class="u-m-r-20 icon-ym icon-ym-generator-menu"></text>
						<text>上传文件</text>
					</view>
					<!-- #endif -->
				</scroll-view>
			</view>
		</view>
	</u-popup>
</template>
<script>
	import {
		shouldPickFolderBeforeUpload,
	} from '../helpers/document'

	export default {
		props: {
			height: {
				type: [Number, String],
				default: ''
			},
			cancelBtn: {
				type: Boolean,
				default: true
			},
			confirmBtn: {
				type: Boolean,
				default: true
			},
			showAddFile: {
				type: Boolean,
				default: true
			},
			show: {
				type: Boolean,
				default: false
			},
			cancelColor: {
				type: String,
				default: '#606266'
			},
			confirmColor: {
				type: String,
				default: '#2979ff'
			},
			safeAreaInsetBottom: {
				type: Boolean,
				default: false
			},
			maskCloseAble: {
				type: Boolean,
				default: true
			},
			title: {
				type: String,
				default: ''
			},
			activeKey: {
				type: String,
				default: ''
			},
			parentId: {
				type: [String, Number],
				default: 0
			},
			/** detail 入口文件夹 id，子目录导航后仍指向顶层分类（如业务图片） */
			categoryRootId: {
				type: [String, Number],
				default: ''
			},
			cancelText: {
				type: String,
				default: '取消'
			},
			confirmText: {
				type: String,
				default: '确认'
			}
		},
		data() {
			return {
				showPopup: false,
				option: {},
				id: '',
			}
		},
		watch: {
			show: {
				handler(val) {
					this.showPopup = val
				},
				immediate: true
			}
		},
		computed: {
			/** img/doc Tab 需先选上传目录 */
			needPickFolder() {
				return shouldPickFolderBeforeUpload(this.activeKey)
			},
		},
		methods: {
			radioGroupChange(e) {
				this.$emit('confirm', e)
			},
			/** 直接上传到当前 parentId */
			directUpload() {
				this.$emit('directUpload')
			},
			/** 先选目录再上传（img/doc） */
			clickUpload() {
				this.$emit('clickUpload')
			},
			close() {
				this.$emit('close');
			}
		}
	}
</script>
<style lang="scss">
	.poup-box {
		width: 100%;
		height: 100%;
		background-color: #fff;
		/* #ifdef MP */
		padding-bottom: 40rpx;

		/* #endif */
		.poup-head {
			width: 100%;
			height: 80rpx;
			border-bottom: 1rpx solid #f2f2f2;
			padding: 0 20rpx;

			.left-txt {
				flex: 0.9;
			}

			.title {
				flex: 1;
			}
		}

		.poup-content {
			.scroll-view-sty {
				height: 100%;

				.poup-content-item {
					width: 100%;
					height: 100rpx;
					padding: 0 20rpx;
					border-bottom: 1rpx solid #f2f2f2;
				}
			}

			.kingcmaioa-file-box {
				text-align: left !important;
			}
		}


	}
</style>

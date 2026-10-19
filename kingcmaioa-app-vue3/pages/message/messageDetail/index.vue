<template>
	<view class="messageDetail-v u-p-l-20 u-p-r-20">
		<view class="u-flex-col u-border-bottom u-p-b-40 u-m-b-40">
			<text class="u-m-b-16 u-font-32 txt">{{info.title}}</text>
			<view>
				<text class="releaseUser u-font-24 ">{{info.releaseUser}}</text>
				<text
					class="releaseUser u-font-24 u-m-l-16">{{ info.releaseTime?$u.timeFormat(info.releaseTime, 'yyyy-mm-dd hh:MM:ss'):''}}</text>
			</view>
		</view>
		<view class="u-p-b-16 excerpt" v-if="info.excerpt">
			{{info.excerpt}}
		</view>
		<view class="messageDetail-content u-p-b-20 ">
			<mp-html :content="info.bodyText" />
		</view>
		<view class="file-box">
			<view class="file-list u-flex" v-for="(item,index) in fileList" :key="index" @click="openFile(item)">
				<view class="file-list-l">
					<u-icon name="attach" color="#969799"></u-icon>
					<text class="fileName">{{item.name}}</text>
				</view>
				<!-- #ifndef MP || APP-HARMONY -->
				<u-icon name="download" color="#969799"></u-icon>
				<!-- #endif -->
			</view>
		</view>
		<view class="receipt-fixed-btn" v-if="info.replyStatus==1">
			<u-button type="primary" @click="handleReceipt">点击回执</u-button>
		</view>
		<view class="receipt-fixed-btn receipt-text" v-else-if="info.replyStatus==2">
			<text class="icon-ym icon-ym-extend-check-circle-o" />
			<text>已回执</text>
		</view>
	</view>
</template>

<script>
	const imgTypeList = ['png', 'jpg', 'jpeg', 'bmp', 'gif']
	import {
		getMessageDetail,
		confirmReceipt
	} from '@/api/message.js'
	import {
		getDownloadUrl
	} from '@/api/common'
	import kingcmaioa from '@/utils/kingcmaioa'
	export default {
		data() {
			return {
				info: {},
				fileList: [],
			}
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			}
		},
		onLoad(option) {
			this.initDetail(option.id)
		},
		methods: {
			initDetail(id) {
				getMessageDetail(id).then(res => {
					this.info = res.data;
					this.fileList = JSON.parse(this.info.files)
					uni.$emit('initUnReadMsgNum')
				})
			},
			// 处理回执点击
			handleReceipt() {
				confirmReceipt(this.info.id).then((res => {
					uni.showToast({
						title: res.msg,
						icon: 'none'
					});
					if (res.code === 200) this.info.replyStatus = 2;
				}))
			},
			previewImage(item) {
				if (!item.url) return
				const url = kingcmaioa.getAuthImgUrl(item.url)
				uni.previewImage({
					urls: [url],
					current: url,
					success: () => {},
					fail: () => {
						uni.showToast({
							title: '预览图片失败',
							icon: 'none'
						});
					}
				});
			},
			openFile(item) {
				if (item.fileExtension && imgTypeList.includes(item.fileExtension)) return this.previewImage(item)
				getDownloadUrl('annex', item.fileId).then(res => {
					// #ifdef H5
					window.location.href = this.baseURL + res.data.url + '&name=' + item.name;
					// #endif

					// #ifdef MP
					this.previewFile(res.data)
					// #endif

					// #ifndef H5 || MP
					this.downloadFile(res.data);
					// #endif
				})

			},
			downloadFile(data) {
				const {
					url,
					name
				} = data;
				const fileExt = name.split('.').pop().toLowerCase();
				const handleDownload = () => {
					uni.downloadFile({
						url: `${this.baseURL}${url}&name=${name}`,
						success: (res) => {
							if (res.statusCode !== 200) return this.$u.toast('文件下载失败');

							// #ifdef APP-HARMONY
							openDocument(res.tempFilePath)
							// #endif

							// #ifndef APP-HARMONY
							if (plus.os.name == 'iOS') {
								openDocument(res.tempFilePath)
								return
							}

							/* 安卓 */
							uni.saveFile({
								tempFilePath: res.tempFilePath,
								success: red => {
									uni.showToast({
										icon: 'none',
										mask: true,
										title: '文件已保存：' + red.savedFilePath, //保存路径
										duration: 3000,
									});
								},
								fail(err) {}
							});
							// #endif
						},
						fail: (err) => {
							this.$u.toast('文件下载失败');
						}
					})
				}

				const openDocument = (filePath) => {
					uni.openDocument({
						filePath,
						showMenu: true,
						success: () => {},
						fail: (err) => {
							this.$u.toast('文件打开失败');
						}
					});
				}
				handleDownload();
			},
			previewFile(item) {
				let fileTypes = ['doc', 'xls', 'ppt', 'pdf', 'docx', 'xlsx', 'pptx', 'txt']
				const match = item.name.match(/\.([^/.]+)$/);
				const fileType = match ? match[1] : "";
				if (fileTypes.includes(fileType)) {
					uni.downloadFile({
						url: `${this.baseURL}${item.url}&name=${item.name}`,
						success: (res) => {
							let filePath = res.tempFilePath;
							uni.openDocument({
								filePath,
								showMenu: true,
								success: (res) => {}
							});
						},
						fail(err) {
							this.$u.toast('失败文件类型')
						}
					});
				} else {
					this.$u.toast('该文件类型无法打开')
				}
			}
		}
	}
</script>

<style lang="scss">
	.messageDetail-v {
		position: relative;
		height: 100%;
		padding-bottom: 120rpx;

		.excerpt {
			word-break: break-all;
		}

		.txt {
			font-weight: 700;
		}

		.messageDetail-content {
			color: #606266;
			word-break: break-all;
		}

		.releaseUser {
			color: #606266;
		}

		.file-box {
			.file-list {
				margin-top: 20rpx;
				justify-content: space-between;
				height: 60rpx;

				.file-list-l {
					.fileName {
						margin-left: 10rpx;
					}
				}
			}
		}



		.receipt-fixed-btn {
			position: fixed;
			right: 30rpx;
			bottom: 60rpx;
			z-index: 999;

			&.receipt-text {
				color: #008cff;
			}
		}
	}
</style>

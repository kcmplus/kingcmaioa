<template>
	<view class="record-v">
		<view class="discuss_box" v-if="commentList.length">
			<view class="u-flex-col discuss_list" v-for="(item,index) in commentList" :key="index">
				<view class="u-flex discuss_txt">
					<view class="discuss_txt_left u-flex">
						<u-avatar :src="kingcmaioa.getAuthImgUrl(item.creatorUserHeadIcon)"></u-avatar>
						<span class="uName">
							<span class="comment-header-color">{{item.creatorUser}}</span>
							<span v-if="item.replyUser">
								<span class="replyText comment-content-color">回复</span>
								<span class="replyText comment-header-color">{{ item.replyUser }}</span>
								<span class="replyText"> <span class="icon-ym icon-ym-chat"
										@click="openReplyText(item.replyText)"></span></span>
							</span>
						</span>
					</view>
				</view>
				<view class="u-flex-col discuss_content">
					<view class="msg-text">
						<view v-for="(item2,j) in item.text" :key="j">
							<text class="txt comment-content-color" v-if="item2.type=='text'">{{item2.content}}</text>
							<image class="msg-text-emoji" :src="item2.content" v-if="item2.type=='emjio'" />
						</view>
					</view>
					<KingcmaioaUploadImg v-model="item.image" disabled detailed align='left' v-if="item.isDel != 2" />
					<view v-for='(file,f) in item.file' :key="f" class="kingcmaioa-file-item u-type-primary u-flex u-line-1"
						@click="downLoad(file)">
						<view class="u-line-1" style="margin-bottom: 10rpx;">
							{{file.name}}
						</view>
					</view>
				</view>
				<view class="u-flex discuss_txt time_button">
					<text
						class="discuss_txt_left u-flex comment-creator-time">{{$u.timeFormat(item.creatorTime,'yyyy-mm-dd hh:MM:ss')}}</text>
					<view>
						<text v-if="item.isDel == 1" class="del" @click.stop="delComment(item.id, index)">删除</text>
						<text v-if="item.isDel != 2" class="reply" @click.stop="handleReply(item.id)">回复</text>
					</view>
				</view>
				<u-divider half-width="100%" :margin-top="32" :margin-bottom="32" :use-slot="false"
					v-if="index != commentList.length-1" />
			</view>
		</view>
		<KingcmaioaEmpty v-else />
	</view>
</template>

<script>
	const imgTypeList = ['png', 'jpg', 'jpeg', 'bmp', 'gif']
	import {
		getCommentList,
		delComment
	} from '@/api/workFlow/flowEngine'
	import {
		getDownloadUrl
	} from '@/api/common'
	import kingcmaioa from '@/utils/kingcmaioa'
	import {
		emojiList,
		imagesMap
	} from '../../flowBefore/emoji'
	export default {
		props: {
			taskId: {
				type: [String, Number],
				default: ''
			},
		},
		data() {
			return {
				emojiList: emojiList,
				commentList: []
			}
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			}
		},
		methods: {
			getCommentList() {
				let query = {
					currentPage: 1,
					pageSize: 100000,
					sort: 'desc',
					sidx: '',
					taskId: this.taskId
				}
				getCommentList(query).then(res => {
					this.commentList = [];
					const list = res.data.list.map((o) => {
						o.image = JSON.parse(o.image)
						o.file = JSON.parse(o.file)
						o.text = this.replaceEmoji(o.text)
						return o
					})
					this.commentList = this.commentList.concat(list);
				}).catch((err) => {})
			},
			openReplyText(replyText) {
				uni.showModal({
					content: replyText,
					showCancel: false,
					success: res => {}
				})
			},
			replaceEmoji(str) { //替换表情符号为图片
				if (!str) return ''
				let replacedStr = str.replace(/\[([^(\]|\[)]*)\]/g, item => 'kingcmaioakingcmaioa' + item + 'kingcmaioakingcmaioa');
				let strArr = replacedStr.split(/kingcmaioakingcmaioakingcmaioakingcmaioa|kingcmaioakingcmaioa/g)
				strArr = strArr.filter(o => o)
				let contentList = []
				for (let i = 0; i < strArr.length; i++) {
					let item = {
						content: strArr[i],
						type: 'emjio'
					}
					if (/\[([^(\]|\[)]*)\]/.test(strArr[i])) {
						let content = ''
						for (let j = 0; j < this.emojiList.length; j++) {
							let row = this.emojiList[j];
							if (row.alt == strArr[i]) {
								content = this.getEmojiUrl(row.url)
								break
							}
						}
						item = {
							content: content,
							type: 'emjio'
						}
					} else {
						item = {
							content: strArr[i],
							type: 'text'
						}
					}
					contentList.push(item)
				}
				return contentList
			},
			getEmojiUrl(url) {
				return imagesMap[url.replace('.', '')]
			},
			delComment(id, i) {
				uni.showModal({
					title: '提示',
					content: '确定删除?',
					success: (res) => {
						if (res.confirm) {
							delComment(id).then(res => {
								this.getCommentList()
								this.commentList.splice(i, 1)
							})
						}
					}
				})
			},
			handleReply(id) {
				this.$emit('handleReply', id)
			},
			downLoad(item) {
				if (item.fileExtension && imgTypeList.includes(item.fileExtension)) return this.previewImage(item)
				getDownloadUrl('annex', item.fileId).then(res => {

					// #ifdef H5
					const fileUrl = this.baseURL + res.data.url + '&name=' + item.name;
					window.location.href = fileUrl;
					// #endif

					// #ifdef MP
					this.previewFile(res.data)
					// #endif

					// #ifndef H5 || MP
					this.downloadFile(res.data);
					// #endif
				})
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
						}
					});
				} else {
					this.$u.toast('该文件类型无法打开')
				}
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
			}
		}
	}
</script>

<style lang="scss">
	.record-v {
		height: 100%;
		background-color: #fff;


		.msg-text {
			border-radius: 4rpx 30rpx 30rpx 30rpx;
			padding: 16rpx 32rpx;
			display: flex;
			align-items: center;
			font-size: 14px;
			line-height: 17px;
			font-family: PingFang SC;
			word-break: break-word;
			flex-wrap: wrap;
			background-color: #fff;

			.msg-text-emoji {
				vertical-align: top;
				width: 48rpx;
				height: 48rpx;
				display: inline-block;
			}
		}

		.discuss_box {
			padding: 20rpx;

			.discuss_list {

				.time_button {
					padding-left: 110rpx;
					margin-top: 20rpx;
					padding-right: 10rpx;
				}

				.discuss_txt {
					width: 100%;
					justify-content: space-between;

					.discuss_txt_left {
						.uName {
							margin-left: 8px;
							font-size: 14px;
							font-family: PingFang SC;
							line-height: 17rpx;

							.replyText {
								margin-left: 8px;
							}
						}
					}

					.del {
						color: red;
						margin-left: 20px;
					}

					.reply {
						margin-left: 20px;
					}

				}

				.discuss_content {
					font-size: 12px;
					padding-left: 70rpx;

					.img_box {
						margin: 40rpx 0;
					}
				}
			}
		}
	}
</style>

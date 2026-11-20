<template>
	<view class="kingcmaioa-file">
		<view class="kingcmaioa-file-box" :style="{textAlign:align}" @click="onClick">
			<slot>
				<view class="kingcmaioa-file-box-line">
					<text class="u-m-r-20 icon-ym icon-ym-generator-menu"></text>
					<text>上传文件</text>
				</view>
			</slot>
		</view>
		<FileUpload ref="lsjUploadRef"></FileUpload>
	</view>
</template>
<script>
	const imgTypeList = ['png', 'jpg', 'jpeg', 'bmp', 'gif']
	import FileUpload from "@/components/FileUpload/index.vue"
	export default {
		name: 'kingcmaioa-upload-img',
		inheritAttrs: false,
		components: {
			FileUpload
		},
		props: {
			disabled: {
				type: Boolean,
				default: false
			},
			limit: {
				type: [Number, String],
				default: 9
			},
			fileSize: {
				type: Number,
				default: 5
			},
			accept: {
				type: [Number, String],
				default: 'image/*'
			},
			parentId: {
				type: [Number, String],
				default: 0
			},
			pathType: {
				type: String,
				default: 'defaultPath'
			},
			isAccount: {
				type: Number,
				default: 0
			},
			folder: {
				type: String,
				default: ''
			},
			vModel: {
				type: String,
				default: ''
			},
			detailed: {
				type: Boolean,
				default: false
			},
			align: {
				type: String,
				default: 'right'
			},
			sortRule: {
				type: Array,
				default: () => ([])
			},
			timeFormat: {
				type: String,
				default: ''
			},
			childId: {
				type: String,
				default: ''
			}
		},
		data() {
			return {
				fileList: [],
				params: {
					pathType: this.pathType,
					isAccount: this.isAccount,
					folder: this.folder,
					sortRule: (this.sortRule || []).join(),
					timeFormat: this.timeFormat
				},
				files: []
			}
		},
		watch: {
			parentId: {
				handler(val) {
					this.params.parentId = val
				},
				immediate: true
			}
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			},
			comUploadUrl() {
				return this.define.comUploadUrl
			},
			getAcceptText() {
				if (this.accept.includes('image/*')) return '请上传图片';
				return '请上传文档格式文件（如 Word、Excel、Pdf、Ppt、Txt等）';
			},
			getFormats() {
				let formats = this.accept
				formats = formats.replace("image/*", 'png,jpg,jpeg,bmp,gif,webp,psd,svg,tiff,ico,HEIC,HEIF,pdf')
				formats = formats.replace("video/*", 'avi,wmv,mpg,mpeg,mov,rm,ram,swf,flv,mp4,wma,rm,rmvb,flv,mpg,mkv')
				formats = formats.replace("doc/*", 'txt,doc,docx,odt,rtf,html,md,epub,mobi,xls,xlsx,ppt,pptx,csv')
				formats = formats.replace("audio/*", 'mp3,wav,aif,midi,m4a')
				return formats
			},
		},

		methods: {
			onClick() {
				this.$refs.lsjUploadRef.chooseFile({
					count: this.limit,
					size: this.fileSize,
					formats: this.getFormats,
					success: (files) => {
						this.files = this.files.concat(files);
						this.files.forEach(file => {
							if (file.status === 'waiting' || file.status === 'fail') this.uploadHandle(
								file);
						})
					},
					fail: (err) => {}
				})
			},
			checkAccept(file) {
				if (!this.accept || this.accept === '*') return true;
				const allowed = this.getFormats.toLowerCase().split(',');
				const fileType = file.name.includes('.') ? file.name.slice(file.name.lastIndexOf('.') + 1)
					.toLowerCase() : '';
				if (allowed.includes(fileType)) return true;
				return false;
			},
			beforeUpload(file) {
				const isAccept = this.checkAccept(file);
				if (!isAccept) {
					this.$u.toast(this.getAcceptText)
					return isAccept;
				}
				return isAccept;
			},
			uploadHandle(file) {
				if (!this.beforeUpload(file)) return
				const token = uni.getStorageSync('token')
				uni.showLoading({
					title: "正在上传"
				})
				this.$refs.lsjUploadRef.upload({
					url: this.baseURL + '/api/file/Document/Uploader',
					file,
					name: 'file',
					method: 'post',
					header: {
						'Authorization': token,
						'uid': '27682',
						'client': 'app',
						'accountid': 'DP',
					},
					formData: {
						...this.params,
						"fileName": file.name
					},
					onprogress: (e) => {
						file.status = e.status;
						file.progress = e.progress;
					},
					success: (e) => {
						file.status = 'success';
						let response = JSON.parse(e.result)
						if (response.code !== 200) {
							uni.hideLoading()
							this.$u.toast(response.msg)
							return
						}
						this.$emit('callback', response)
					},
					fail: (e) => {
						uni.hideLoading()
						file.status = 'fail';
						file.progress = 0;
					}
				});
			}
		}
	}
</script>

<style lang="scss" scoped>
	.kingcmaioa-file {
		width: 100%;

		.kingcmaioa-file-box {
			text-align: left !important;

			.kingcmaioa-file-box-line {
				height: 80rpx !important;
				line-height: 80rpx;

				.lsj-file {
					.hFile {
						input {
							height: 23px !important;
						}
					}
				}
			}

			.tipText {
				color: #606266;
				word-break: break-all;
				line-height: 48rpx;
			}

			.kingcmaioa-file-item {
				justify-content: space-between;
				flex-direction: row;

				.kingcmaioa-file-item-txt {
					width: 230rpx;
					flex: auto;
				}

				.showLeft {
					text-align: left;
				}

				.closeBox {
					height: 60rpx;
					align-items: flex-end;
					justify-content: space-evenly;
					flex: 0.2;

					.closeTxt {
						width: 36rpx;
						height: 36rpx;
						border-radius: 50%;
						background-color: #fa3534;
						color: #FFFFFF;
						font-size: 20rpx;
						align-items: center;
						justify-content: center;
						line-height: 36rpx;
					}
				}
			}
		}
	}
</style>

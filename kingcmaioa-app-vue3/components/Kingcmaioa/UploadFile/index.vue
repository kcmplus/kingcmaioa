<template>
	<view class="kingcmaioa-file">
		<!-- 上传组件：仅在编辑模式显示 -->
		<FileUpload v-if="isEdit" ref="lsjUploadRef"></FileUpload>
		<view class="kingcmaioa-file-box" :style="{textAlign:align}">
			<!-- 按钮区域：非详情模式下显示（编辑或禁用） -->
			<view class="u-m-r-10 u-m-b-10" v-if="!isDetail">
				<u-button size="mini" v-if="isDisabled" class="kingcmaioa-file-disabled">{{buttonText}}</u-button>
				<u-button size="mini" v-else @click="onClick">{{buttonText}}</u-button>
			</view>
			<!-- #ifndef MP || APP-HARMONY -->
			<view v-if="showDownloadAllBtn" class="kingcmaioa-file-alldon u-m-b-10" @click="downloadAll">
				<u-icon name="download" color="#1a90ff"></u-icon>全部下载
			</view>
			<!-- #endif -->
			<view v-for='(item,index) in fileList' :key="index" class="kingcmaioa-file-item u-type-primary u-flex u-line-1"
				@tap='downLoad(item)'>
				<view class="kingcmaioa-file-item-txt u-line-1" v-if="item.fileSize">
					{{item.name+'（'+`${kingcmaioa.toFileSize(item.fileSize)}`+' ）'}}
				</view>
				<view class="kingcmaioa-file-item-txt u-line-1" v-else>{{item.name}}</view>
				<!-- 删除图标：仅在编辑模式显示 -->
				<view class="closeBox u-flex-col" @click.stop="delFile(index)" v-if="isEdit">
					<text class="icon-ym icon-ym-nav-close closeTxt u-flex"></text>
				</view>
			</view>
			<view class="tipText u-p-l-20" v-if="tipText">
				{{tipText}}
			</view>
		</view>
	</view>
</template>

<script>
	import {
		getDownloadUrl,
		getPackDownloadUrl
	} from '@/api/common'
	import kingcmaioa from '@/utils/kingcmaioa'
	import FileUpload from "@/components/FileUpload/index.vue"
	const imgTypeList = ['png', 'jpg', 'jpeg', 'bmp', 'gif']
	export default {
		name: 'kingcmaioa-upload-img',
		inheritAttrs: false,
		components: {
			FileUpload
		},
		props: {
			modelValue: {
				type: Array,
				default: () => ([])
			},
			disabled: {
				type: Boolean,
				default: false
			},
			showDownloadAll: {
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
			sizeUnit: {
				type: String,
				default: 'MB'
			},
			accept: {
				type: String,
				default: ''
			},
			pathType: {
				type: String,
				default: 'defaultPath'
			},
			tipText: {
				type: String,
				default: ''
			},
			isAccount: {
				type: Number,
				default: 0
			},
			folder: {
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
			buttonText: {
				type: String,
				default: '点击上传'
			}
		},
		data() {
			return {
				files: [],
				percent: '',
				fileList: [],
				// 上传接口参数
				option: {},
				params: {
					pathType: this.pathType,
					isAccount: this.isAccount,
					folder: this.folder,
					sortRule: (this.sortRule || []).join(),
					timeFormat: this.timeFormat,
				},
				// 选择文件后是否立即自动上传，true=选择后立即上传
				size: 30,
				list: [],
				deletable: false,
				lsjUpload: 'lsjUpload' + this.$u.guid(3, false, 2),
			}
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			},
			// 是否为详情模式
			isDetail() {
				return this.detailed === true
			},
			// 是否为禁用模式（非详情下的禁用）
			isDisabled() {
				return !this.isDetail && this.disabled === true
			},
			// 是否为编辑模式（非详情且非禁用）
			isEdit() {
				return !this.isDetail && !this.isDisabled
			},
			showDownloadAllBtn() {
				//#ifdef APP
				if (plus.os.name === 'iOS') return false
				//#endif
				return this.showDownloadAll && this.fileList.length
			},
			comUploadUrl() {
				return this.define.comUploadUrl
			},
			getFormats() {
				let formats = this.accept
				formats = formats.replace("image/*", 'png,jpg,jpeg,bmp,gif,webp,psd,svg,tiff')
				formats = formats.replace("video/*", 'avi,wmv,mpg,mpeg,mov,rm,ram,swf,flv,mp4,wma,rm,rmvb,flv,mpg,mkv')
				formats = formats.replace("audio/*", 'mp3,wav,aif,midi,m4a')
				return formats
			},
		},
		created() {
			const token = uni.getStorageSync('token')
			this.option = {
				url: this.baseURL + '/api/file/Uploader/annex',
				name: 'file',
				header: {
					'Authorization': token,
					'uid': '27682',
					'client': 'app',
					'accountid': 'DP',
				},
				data: this.params
			}
		},
		watch: {
			modelValue: {
				handler(val) {
					this.fileList = JSON.parse(JSON.stringify(val));
				},
				immediate: true
			}
		},
		methods: {
			onClick() {
				this.$refs.lsjUploadRef.chooseFile({
					count: this.limit,
					size: this.fileSize,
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
			uploadHandle(file) {
				const token = uni.getStorageSync('token')
				this.$refs.lsjUploadRef.upload({
					url: this.baseURL + '/api/file/Uploader/annex',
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
						fileName: file.name
					},
					onprogress: (e) => {
						file.status = e.status;
						file.progress = e.progress;
					},
					success: (e) => {
						file.status = 'success';
						let response = JSON.parse(e.result)
						if (response.code !== 200) return this.$u.toast(response.msg)
						this.$u.toast('附件上传成功')
						this.fileList.push({
							name: e.name,
							fileId: response.data.name,
							url: response.data.url,
							fileExtension: response.data.fileExtension,
							fileSize: response.data.fileSize
						})
						this.$emit('update:modelValue', this.fileList)
						this.$emit('change', this.fileList)
					},
					fail: (e) => {
						file.status = 'fail';
						file.progress = 0;
					}
				});
			},
			downloadAll() {
				let fileData = []
				this.fileList.forEach(item => {
					fileData.push({
						fileId: item.fileId,
						fileName: item.name
					})
				})
				getPackDownloadUrl('annex', fileData).then(res => {
					const fileUrl = this.baseURL + res.data.downloadVo.url + '&name=' + res.data.downloadVo.name;
					// #ifdef H5
					window.location.href = fileUrl;
					// #endif

					// #ifdef MP || APP-HARMONY
					this.$u.toast('全部下载仅支持安卓')
					return
					// #endif

					// #ifndef MP || APP-HARMONY || H5
					if (plus.os.name == 'iOS') return this.$u.toast('全部下载仅支持安卓')
					this.downloadFile(res.data.downloadVo);
					// #endif
				})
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
			// 移除某个文件
			delFile(index) {
				uni.showModal({
					title: '提示',
					content: '是否删除该文件？',
					success: res => {
						if (res.confirm) {
							this.fileList.splice(index, 1)
							this.$emit('update:modelValue', this.fileList)
							this.$emit('change', this.fileList)
							this.fileList.length >= this.fileCount ? this.deletable = true : this.deletable =
								false
						} else if (res.cancel) {}
					}
				});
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

<style lang="scss" scoped>
	.kingcmaioa-file {
		width: 100%;

		.kingcmaioa-file-box {

			.kingcmaioa-file-box-line {
				height: 70rpx;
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

		.kingcmaioa-file-disabled {
			background-color: #E6E6E6 !important;
			border-color: #D9D9D9 !important;
			color: #9B9B9B !important;
		}

		.kingcmaioa-file-alldon {
			color: #1a90ff;
			font-size: 28rpx;
			margin-right: 18rpx;
		}
	}
</style>

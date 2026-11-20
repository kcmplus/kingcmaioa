<template>
	<view v-if="list.length">
		<view class="doc-list" v-if="modelValue">
			<checkbox-group @change="checkboxChange" @click.stop>
				<label class="item-label" v-for="(item,index) in list" :key="index">
					<view class="u-flex item-label-left " @click.stop="goDetail(item)">
						<view class="doc-icon">
							<u-image :src="getRecordImg(item.fileExtension,item.uploaderUrl)" width="74" height="74" />
						</view>
						<view class="text">
							<p class="u-m-l-10 u-m-b-8 u-font-28 name u-line-1">{{item.fullName}}</p>
							<view class="u-flex">
								<p class="u-m-l-10 u-m-t-8 u-font-24 time">
									{{ (item.time || item.creatorTime) ? kingcmaioa.toDate(item.time || item.creatorTime, 'yyyy-MM-dd HH:mm:ss') : '' }}
								</p>
								<p class="u-m-l-10 u-m-t-8 u-font-24 time u-line-1"
									v-if="activeKey === 'img' || activeKey === 'doc' || activeKey === 'recent'">
									{{item.fileLocation}}
								</p>
							</view>
							<view class=" tag_box u-p-t-10" v-if="item.tags?.length">
								<u-tag class="u-m-l-10 u-m-r-10 u-m-b-10" v-for="tag,index in item.tags" :key="index"
									:text="tag.fullName" />
							</view>
						</view>
					</view>
					<checkbox v-if="showCheckbox" :value="item.id" :checked="item.checked"
						activeBackgroundColor="#0177FF" iconColor="#fff" style="transform:scale(0.7)" />
				</label>
			</checkbox-group>
		</view>
		<view class="u-flex u-p-l-20 u-p-r-20 doc-list2 u-p-t-20" v-else>
			<checkbox-group @change="checkboxChange" @click.stop class="checkbox-group">
				<label class="group-label" v-for="(item,index) in list" :key="index">
					<view class="u-flex-col doc-list-inner" @click.stop="goDetail(item)">
						<view class="doc-icon u-flex">
							<u-image :src="getRecordImg(item.fileExtension,item.uploaderUrl)" width="84" height="84" />
						</view>
						<view class="u-flex doc-name" @click.stop>
							<view class="u-line-1 name">{{item.fullName}}</view>
							<checkbox v-show="showCheckbox" :value="item.id" :checked="item.checked"
								activeBackgroundColor="#0177FF" iconColor="#fff" style="transform:scale(0.7)" />
						</view>
					</view>
				</label>
			</checkbox-group>
		</view>
	</view>
</template>
<script>
	import resources from "@/libs/resources.js";
	const wordTypeList = ['doc', 'docx'];
	const excelTypeList = ['xls', 'xlsx'];
	const pptTypeList = ['ppt', 'pptx'];
	const pdfTypeList = ['pdf'];
	const zipTypeList = ['rar', 'zip', 'arj', 'z', '7z'];
	const txtTypeList = ['txt', 'log'];
	const codeTypeList = ['html', 'cs', 'xml'];
	const imgTypeList = ['png', 'jpg', 'jpeg', 'bmp', 'gif'];
	const videoTypeList = ['avi', 'wmv', 'mpg', 'mpeg', 'mov', 'rm', 'ram', 'swf', 'flv', 'mp4', 'mp3', 'wma', 'avi', 'rm',
		'rmvb', 'flv', 'mpg', 'mkv'
	];
	const previewTypeList = [...wordTypeList, ...excelTypeList, ...pptTypeList, ...pdfTypeList];
	export default {
		name: 'DocList',
		props: {
			modelValue: {
				type: Boolean,
				default: true
			},
			documentList: {
				type: Array,
				default: () => []
			},
			activeKey: {
				type: String,
				default: "all"
			},
			showCheckbox: {
				type: Boolean,
				default: true
			}
		},
		data() {
			return {
				list: [],
				wordImg: resources.document.wordImg,
				excelImg: resources.document.excelImg,
				pptImg: resources.document.pptImg,
				pdfImg: resources.document.pdfImg,
				rarImg: resources.document.rarImg,
				txtImg: resources.document.txtImg,
				codeImg: resources.document.codeImg,
				imageImg: resources.document.imageImg,
				audioImg: resources.document.audioImg,
				blankImg: resources.document.blankImg,
				folderImg: resources.document.folderImg
			}
		},
		watch: {
			documentList: {
				handler(val) {
					this.list = val
				},
				immediate: true,
				deep: true
			}
		},
		methods: {
			getRecordImg(ext, url) {
				if (!ext) return this.folderImg;
				if (ext) ext = ext.replace('.', '');
				if (wordTypeList.includes(ext)) return this.wordImg;
				if (excelTypeList.includes(ext)) return this.excelImg;
				if (pptTypeList.includes(ext)) return this.pptImg;
				if (pdfTypeList.includes(ext)) return this.pdfImg;
				if (zipTypeList.includes(ext)) return this.rarImg;
				if (txtTypeList.includes(ext)) return this.txtImg;
				if (codeTypeList.includes(ext)) return this.codeImg;
				if (imgTypeList.includes(ext)) return this.kingcmaioa.getAuthImgUrl(url);
				if (videoTypeList.includes(ext)) return this.audioImg;
				return this.blankImg;
			},
			goDetail(item) {
				this.$emit('goDetail', item)
			},
			checkboxChange(e) {
				this.$emit('checkboxChange', e.detail.value)
			}
		}
	}
</script>

<style lang="scss">
	.doc-list {
		background-color: #FFFFFF;
		position: relative;
		width: 100%;
		display: flex;
		flex-direction: column;
		padding: 0 20rpx;

		.item-label {
			position: relative;
			display: flex;
			flex-direction: row;
			align-items: center;
			border-bottom: 1rpx solid #f0f2f6;
			min-height: 126rpx;
			padding: 10rpx 0;

			.item-label-left {
				flex: 1;
				width: 90%;

				.doc-icon {
					width: 74rpx;
					height: 74rpx;

					img {
						width: 100%;
						height: 100%;
					}
				}

				.text {
					width: 80%;

					.name {
						color: #303133;
					}

					.time {
						flex: 1;
						color: #909399;
					}
				}
			}

			.uni-checkbox-wrapper {
				.uni-checkbox-input {
					margin: 0 !important;
				}
			}
		}
	}

	.doc-list2 {
		background-color: #fff;

		.doc-list-inner {
			width: 100%;
			background-color: #f2f3f7;
			padding: 12rpx 12rpx 0 12rpx;
			margin-bottom: 20rpx;
			border-radius: 8rpx;

			.doc-icon {
				width: 100%;
				background-color: #FFFFFF;
				border-radius: 8rpx;
				height: 160rpx;
				justify-content: center;
			}

			.doc-name {
				width: 100%;
				height: 73rpx;

				.name {
					text-align: left;
					flex: 1;
				}

				::v-deep .uni-checkbox-wrapper {
					.uni-checkbox-input {
						margin: 0;
					}
				}
			}
		}
	}

	.checkbox-group {
		display: flex;
		flex-wrap: wrap;
		width: 100%;
		justify-content: space-between;

		.group-label {
			width: 48%;
		}

		::v-deep .uni-label-pointer {
			width: 48%;
			display: flex;
			text-align: center;
		}
	}
</style>

<template>
	<view class="lsj-upload">
		<!-- #ifndef MP -->
		<view id="render" ref="render" :config="config" v-html="inputHtml" :uploadParams="uploadParams"
			:renderInput="renderInput" :renderFile="renderFile" :change:config="render.initConfig"
			:change:renderFile="render.renderFileHandle" :change:uploadParams="render.uploadHandle"
			:change:renderInput="render.chooseFileHandle">
		</view>
		<!-- #endif -->
	</view>
</template>
<script>
	/** 选文件默认配置（与 renderjs DefOpitons 字段保持一致） */
	const DEFAULT_CHOOSE_OPTIONS = Object.freeze({
		count: 9,
		size: 10,
		type: 'all',
		accept: '',
		multiple: true,
		formats: '',
	})

	export default {
		name: 'lsj-upload',
		props: {
			/**
			 * 是否输出调试日志
			 */
			debug: {
				type: Boolean,
				default: false,
			},
			/**
			 * 同名文件是否覆盖（false 时自动重命名为 name(1).ext）
			 */
			distinct: {
				type: Boolean,
				default: true,
			},
			/** 单次最多可选文件数（chooseFile 入参可覆盖） */
			maxCount: {
				type: Number,
				default: DEFAULT_CHOOSE_OPTIONS.count,
			},
			/** 单文件大小上限，单位 MB（chooseFile 入参 size 可覆盖） */
			maxSize: {
				type: Number,
				default: DEFAULT_CHOOSE_OPTIONS.size,
			},
			/** 允许扩展名，逗号分隔，如 png,jpg,pdf */
			formats: {
				type: String,
				default: DEFAULT_CHOOSE_OPTIONS.formats,
			},
			/** 原生 input accept，如 image/*（主要 App renderjs 使用） */
			accept: {
				type: String,
				default: DEFAULT_CHOOSE_OPTIONS.accept,
			},
			/** uni.chooseFile 的 type：all / image / video / file */
			chooseType: {
				type: String,
				default: DEFAULT_CHOOSE_OPTIONS.type,
			},
			/** 是否允许多选（count > 1 时生效） */
			multiple: {
				type: Boolean,
				default: DEFAULT_CHOOSE_OPTIONS.multiple,
			},
			/** 上传表单文件字段名（upload 入参 name 可覆盖） */
			fieldName: {
				type: String,
				default: 'file',
			},
			/** 禁用选文件 / 上传 */
			disabled: {
				type: Boolean,
				default: false,
			},
		},
		data() {
			return {
				isIniting: false,
				isUpdating: false,
				isProcessing: false,
				initQueue: [],
				uploadQueue: [],
				taskQueue: [],
				chooseFileSuccess: null,
				chooseFileFail: null,
				uploadEventMap: new Map,
				baseEventMap: new Map,
				arrayBufferEventMap: new Map,
				tempFilePathEventMap: new Map,
				inputHtml: '',
				inputId: '',
				option: {},
				uploadParams: '{}',
				handleName: '',
				handleType: '',
				params: {},
			};
		},
		computed: {
			config() {
				return {
					debug: this.debug,
					distinct: this.distinct
				}
			},
			renderInput() {
				return {
					id: this.inputId,
					html: this.inputHtml,
					option: this.option,
				}
			},
			renderFile() {
				return {
					name: this.handleName,
					type: this.handleType,
					params: this.params
				}
			}
		},
		methods: {
			/**
			 * 合并 props 与 chooseFile 入参，入参优先级更高
			 * @param {Object} overrides chooseFile 调用时传入的选项（不含 success/fail）
			 */
			resolveChooseOptions(overrides = {}) {
				return {
					count: overrides.count ?? this.maxCount,
					size: overrides.size ?? this.maxSize,
					type: overrides.type ?? this.chooseType,
					formats: overrides.formats ?? this.formats,
					accept: overrides.accept ?? this.accept,
					multiple: overrides.multiple ?? this.multiple,
				}
			},
			/** 将 formats 字符串转为各平台 extension 参数 */
			buildExtensionList(formats, withDot = true) {
				const list = String(formats || '')
					.split(',')
					.map(s => s.trim())
					.filter(Boolean)
				if (!list.length) return []
				return withDot ? list.map(ext => (ext.startsWith('.') ? ext : `.${ext}`)) : list
			},
			/** 为选中文件附加 waiting 状态 */
			wrapChosenFiles(files) {
				return (files || []).map(file => {
					file.status = 'waiting'
					file.progress = 0
					return file
				})
			},
			/** 选文件失败回调 */
			emitChooseFileFail(err) {
				if (this.chooseFileFail) {
					this.chooseFileFail(err || {
						status: 'fail',
						files: []
					})
				}
			},
			// #ifdef MP-ALIPAY
			/** 从路径推断文件名 */
			inferFileName(path) {
				if (!path) return `file_${Date.now()}`
				const base = String(path).substring(path.lastIndexOf('/') + 1)
				return base || `file_${Date.now()}`
			},
			/** 支付宝 chooseImage 结果归一化为 { name, path, size } */
			normalizeChooseImageResult(res) {
				const paths = res?.tempFilePaths || res?.apFilePaths || []
				if (Array.isArray(res?.tempFiles) && res.tempFiles.length) {
					return res.tempFiles.map((file, index) => {
						const path = file.path || paths[index]
						let name = file.name || this.inferFileName(path)
						if (/\.image$/i.test(name)) {
							name = name.replace(/\.image$/i, '.jpg')
						}
						return {
							name,
							path,
							size: file.size,
						}
					})
				}
				return paths.map(path => {
					let name = this.inferFileName(path)
					if (/\.image$/i.test(name)) {
						name = name.replace(/\.image$/i, '.jpg')
					}
					return {
						name,
						path,
					}
				})
			},
			/** 是否应按图片方式选文件 */
			isImageChooseMode(type, formats) {
				if (type === 'image') return true
				if (type === 'video' || type === 'file') return false
				const imageExts = new Set([
					'png', 'jpg', 'jpeg', 'gif', 'bmp', 'webp', 'psd', 'svg', 'tiff', 'ico',
					'heic', 'heif', 'raw',
				])
				const docOnlyExts = new Set([
					'txt', 'doc', 'docx', 'odt', 'rtf', 'html', 'md', 'epub', 'mobi',
					'xls', 'xlsx', 'ppt', 'pptx', 'csv',
				])
				const list = String(formats || '')
					.split(',')
					.map(s => s.trim().toLowerCase())
					.filter(Boolean)
				if (!list.length) return false
				const hasImageExt = list.some(ext => imageExts.has(ext))
				const hasDocOnlyExt = list.some(ext => docOnlyExts.has(ext))
				if (hasImageExt && !hasDocOnlyExt) return true
				return list.every(ext => imageExts.has(ext))
			},
			/** 支付宝选文件成功：大小过滤并回调 */
			finishChooseFileSelection(tempFiles, size, {
				allowMissingSize = false
			} = {}) {
				const maxBytes = 1024 * 1024 * Math.abs(size)
				const successFiles = (tempFiles || []).filter(f => {
					if (allowMissingSize && (f?.size === undefined || f?.size === null)) return true
					return f?.size !== undefined && f.size <= maxBytes
				})
				const failFiles = (tempFiles || []).filter(f => f?.size && f.size > maxBytes)
				if (failFiles.length > 0) {
					this.toToast(`文件大小请勿超过${size}M`)
				}
				if (this.chooseFileSuccess) {
					this.chooseFileSuccess(this.wrapChosenFiles(successFiles))
				}
			},
			/** 支付宝选文件失败：用户取消不提示 */
			emitAlipayChooseFail(err) {
				const msg = err?.errorMessage || err?.errMsg || ''
				if (msg && !/cancel|取消|error:\s*11|error:\s*15/i.test(msg)) {
					this.toToast(msg)
				}
				this.emitChooseFileFail(err)
			},
			/** 支付宝小程序选文件：图片用 chooseImage，其它用 chooseFileFromDisk */
			chooseFileOnAlipay(option) {
				// 与 mixin 关弹层延迟配合，避免弹层遮挡导致系统选文件无反应
				setTimeout(() => this.invokeAlipayChooseFile(option), 50)
			},
			invokeAlipayChooseFile(option) {
				const {
					count,
					type,
					formats,
					size
				} = option
				const onFail = (err) => this.emitAlipayChooseFail(err)
				const onSuccess = (tempFiles) => this.finishChooseFileSelection(tempFiles, size, {
					allowMissingSize: true
				})
				const chooseImageApi = (typeof my !== 'undefined' && typeof my.chooseImage === 'function') ?
					my.chooseImage.bind(my) :
					uni.chooseImage.bind(uni)

				if (this.isImageChooseMode(type, formats)) {
					chooseImageApi({
						count: Math.min(Math.max(count || 1, 1), 9),
						sourceType: ['album', 'camera'],
						success: (res) => onSuccess(this.normalizeChooseImageResult(res)),
						fail: onFail,
					})
					return
				}
				if (type === 'video') {
					uni.chooseVideo({
						sourceType: ['album', 'camera'],
						success: (res) => {
							onSuccess([{
								name: res.tempFile?.name || this.inferFileName(res.tempFilePath),
								path: res.tempFilePath,
								size: res.size,
							}])
						},
						fail: onFail,
					})
					return
				}
				if (typeof my === 'undefined' || typeof my.chooseFileFromDisk !== 'function') {
					this.toToast('请升级支付宝客户端后重试（需支持选择本地文件）')
					onFail({
						errMsg: 'chooseFileFromDisk not supported'
					})
					return
				}
				my.chooseFileFromDisk({
					success: (res) => {
						if (!res?.apFilePath) {
							onFail({
								errMsg: 'chooseFileFromDisk: empty result'
							})
							return
						}
						onSuccess([{
							name: res.fileName || this.inferFileName(res.apFilePath),
							path: res.apFilePath,
						}])
					},
					fail: onFail,
				})
			},
			// #endif
			chooseFile(e = {}) {
				if (this.disabled) {
					this.toToast('当前不可上传')
					if (typeof e.fail === 'function') e.fail({
						errMsg: 'upload disabled'
					})
					return
				}
				const {
					success,
					fail,
					...rawOption
				} = e
				this.chooseFileSuccess = typeof success === 'function' ? success : null
				this.chooseFileFail = typeof fail === 'function' ? fail : null
				const option = this.resolveChooseOptions(rawOption)
				this.option = option

				// #ifdef APP-PLUS
				this.inputId = +new Date
				this.inputHtml = `<input type="file" id="lsj-file-${this.inputId}" name="lsj-file" style="opacity:0" />`
				// #endif
				// #ifndef APP-PLUS
				// #ifdef MP-ALIPAY
				this.chooseFileOnAlipay(option)
				// #endif
				// #ifndef MP-ALIPAY
				const {
					count,
					type,
					formats,
					size
				} = option
				let chooseFn = uni.chooseFile
				let extension = this.buildExtensionList(formats, true)
				// #ifdef MP-WEIXIN || MP-QQ
				chooseFn = wx.chooseMessageFile
				extension = this.buildExtensionList(formats, false)
				// #endif
				if (typeof chooseFn !== 'function') {
					this.toToast('当前平台不支持选择文件')
					this.emitChooseFileFail({
						errMsg: 'chooseFile not supported'
					})
					return
				}
				const chooseParams = {
					count,
					type,
					success: ({
						tempFiles
					}) => {
						const maxBytes = 1024 * 1024 * Math.abs(size)
						const successFiles = tempFiles.filter(f => f?.size !== undefined && f.size <= maxBytes)
						const failFiles = tempFiles.filter(f => f?.size && f.size > maxBytes)
						if (failFiles.length > 0) {
							this.toToast(`文件大小请勿超过${size}M`)
						}
						if (this.chooseFileSuccess) {
							this.chooseFileSuccess(this.wrapChosenFiles(successFiles))
						}
					},
					fail: (err) => {
						if (this.chooseFileFail) {
							this.chooseFileFail(err || {
								status: 'fail',
								files: []
							})
						}
					},
				}
				if (formats) {
					chooseParams.extension = extension
				}
				chooseFn(chooseParams)
				// #endif
				// #endif
			},
			deleted(e) {
				if (!e?.name) {
					throw Error('abort ERROR: file is undefined')
				}
				this.resetHandle();
				this.handleName = e.name;
				this.handleType = 'deleted';
			},
			clear() {
				this.resetHandle();
				this.handleName = '';
				this.handleType = 'clear';
			},
			abort(e) {
				if (!e?.name) {
					throw Error('abort ERROR: file is undefined')
				}
				// #ifdef APP-PLUS
				this.resetHandle();
				this.handleName = e.name;
				this.handleType = 'abort';
				// #endif
				// #ifndef APP-PLUS
				try {
					const cuXmlRequest = this.uploadEventMap.get(e.name)?.xmlRequest;
					if (cuXmlRequest) {
						cuXmlRequest?.abort()
					}
				} catch (error) {
					console.error(error);
				}

				// #endif
			},
			wxReadFile(params, encoding) {
				// #ifdef MP
				uni.getFileSystemManager().readFile({
					filePath: params?.file.path,
					encoding,
					success: (res) => {
						if (params?.success && typeof params?.success === 'function') {
							return params.success({
								name: params.file.name,
								result: res.data
							})
						}
					},
					fail: params?.fail
				})
				// #endif
				// #ifndef MP
				const reader = new FileReader();
				reader.onload = (event) => {
					params?.success?.({
						name: params?.file.name,
						result: event.target.result
					});
				};
				if (encoding) {
					reader.readAsDataURL(params?.file);
				} else {
					reader.readAsArrayBuffer(params?.file);
				}
				// #endif
			},
			resetHandle() {
				this.handleName = '';
				this.handleType = '';
			},
			processInitQueue() {
				if (this.isIniting || this.initQueue.length === 0) {
					return;
				}
				this.isIniting = true;
				const {
					handleName,
					handleType
				} = this.initQueue.shift();
				setTimeout(() => {
					this.resetHandle();
					this.handleName = handleName;
					this.handleType = handleType;
					this.$nextTick(() => {
						this.isIniting = false;
						this.processInitQueue();
					});
				}, 300);
			},
			initHandle({
				params,
				ob,
				handleType,
				types = ['success', 'fail', 'onprogress']
			}) {
				try {
					if (!params?.file || !params?.file?.name) {
						throw Error('ERROR: file is undefined')
					}
					const callFunctions = this.getCallBackFn(params, types);
					ob.set(params.file.name, {
						fileChunks: [], // 存储所有分片
						totalChunks: 0, // 总分片数
						receivedIndexes: new Set(), // 当前已接收的分片索引
						...callFunctions // 回调函数
					});

					this.initQueue.push({
						handleName: params.file?.name,
						handleType
					});
					if (!this.isIniting) {
						this.processInitQueue();
					}
				} catch (error) {
					console.error(error.message);
				}
			},
			getCallBackFn(params, types) {
				let o = {};
				if (types.includes('success') && params?.success && typeof params?.success === 'function') {
					o['success'] = params?.success;
				}
				if (types.includes('fail') && params?.fail && typeof params?.fail === 'function') {
					o['fail'] = params?.fail;
				}
				if (types.includes('onprogress') && params?.onprogress && typeof params?.onprogress === 'function') {
					o['onprogress'] = params?.onprogress;
				}
				return o;
			},
			addChunks(result, item) {
				const {
					chunk,
					index,
					totalChunks
				} = result;
				if (item.totalChunks === 0) {
					item.totalChunks = totalChunks;
				}
				if (!item.receivedIndexes.has(index)) {
					item.fileChunks[index] = chunk;
					item.receivedIndexes.add(index);
				}
				return item;
			},
			executeEnd(e, maps) {
				this.executeCallBackFn(e, maps, ['success', 'fail']);
				this.baseEventMap.delete(e.name);
				this.resetHandle();
			},
			executeCallBackFn(e, maps, types) {
				const o = maps.get(e.name);
				if (!o) {
					return;
				}
				const [type] = types.filter(_ => e.status === _);
				if (type && typeof o[type] === 'function') {
					o[type](e);
				}
			},
			getArrayBuffer(params) {
				if (!params?.file || !params?.file?.name) {
					throw Error('ERROR: file is undefined')
				}
				// #ifdef APP-PLUS
				this.initHandle({
					params,
					handleType: 'getArrayBuffer',
					ob: this.arrayBufferEventMap
				})
				// #endif
				// #ifndef APP-PLUS
				this.wxReadFile(params);
				// #endif
			},
			getArrayBufferCallBack(e) {
				if (e.status === 'fail') {
					return this.executeEnd(e, this.arrayBufferEventMap);
				}
				if (e.status === 'success') {
					const item = this.addChunks(e.result, this.arrayBufferEventMap.get(e.name))
					if (item.receivedIndexes.size === item.totalChunks) {
						this.debug && console.log('分片结束');
						const chunks = item.fileChunks.filter(chunk => chunk !== undefined);
						const base64 = chunks.join('');
						e.result = this.base64ToArrayBuffer(base64);
						e.chunks = chunks;
						return this.executeEnd(e, this.arrayBufferEventMap);
					}
				}
			},
			getBase(params) {
				if (!params?.file || !params?.file?.name) {
					throw Error('ERROR: file is undefined')
				}
				// #ifdef APP-PLUS
				this.initHandle({
					params,
					handleType: 'getBase',
					ob: this.baseEventMap
				})
				// #endif
				// #ifndef APP-PLUS
				this.wxReadFile(params, 'base64');
				// #endif
			},
			/**
			 * 将 base64 转换为 File 对象
			 * @param {String} base64Data - base64字符串，可以是带前缀的，如 data:image/png;base64,iVBORw...
			 * @param {String} fileName - 自定义文件名，比如 'image.png'
			 * @returns {File} 返回 File 对象
			 */
			base64ToFile(base64Data, fileName, fileType) {
				// 如果没有前缀，你可以手动传入 mime 或根据业务设置默认值
				let mime = fileType || 'application/octet-stream'; // 默认二进制流，也可以根据情况设置如 'image/png'
				let byteString = atob(base64Data);
				let arrayBuffer = new ArrayBuffer(byteString.length);
				let uint8Array = new Uint8Array(arrayBuffer);
				for (let i = 0; i < byteString.length; i++) {
					uint8Array[i] = byteString.charCodeAt(i);
				}
				let blob = new Blob([arrayBuffer], {
					type: mime
				});
				let file = new File([blob], fileName, {
					type: mime
				});
				return file;
			},
			base64ToArrayBuffer(base64) {
				const binaryString = atob(base64);
				const bytes = new Uint8Array(binaryString.length);
				for (let i = 0; i < binaryString.length; i++) {
					bytes[i] = binaryString.charCodeAt(i);
				}
				return bytes.buffer;
			},
			base64ToPath(base64, fileName) {
				return new Promise((resolve, reject) => {
					// #ifdef APP-PLUS
					const docDir = plus.io.convertLocalFileSystemURL('_doc/');
					plus.io.resolveLocalFileSystemURL(docDir, (dirEntry) => {
						dirEntry.getFile(
							fileName, {
								create: true
							},
							(fileEntry) => {
								fileEntry.createWriter(
									async (writer) => {
											const chunkSize = 10 * 1024 * 1024;
											let currentIndex = 0;

											try {
												const writeChunk = (chunk) => {
													return new Promise((res, rej) => {
														writer.onerror = (e) => rej(e);
														writer.onwrite = () => res();
														writer.writeAsBinary(chunk);
													});
												};

												while (currentIndex < base64.length) {
													console.log('已写入：' + currentIndex);
													const chunk = base64.substring(currentIndex,
														currentIndex + chunkSize);
													currentIndex += chunk.length;
													await writeChunk(chunk);
												}

												this.debug && console.log('文件写入成功:',
													`_doc/${fileName}`);
												resolve(`_doc/${fileName}`);
											} catch (e) {
												console.error('文件写入失败:', e.toString());
												reject(e);
											}
										},
										(error) => {
											console.error('创建文件写入器失败:', error.toString());
											reject(error);
										}
								);
							},
							(error) => {
								console.error('获取文件条目失败:', error.toString());
								reject(error);
							}
						);
					}, (error) => {
						console.error('解析目录失败:', error.toString());
						reject(error);
					});
					// #endif

					// #ifndef APP-PLUS
					reject(new Error('该功能仅支持 App 端！'));
					// #endif
				});
			},
			getBaseCallBack(e) {
				if (e.status === 'fail') {
					return this.executeEnd(e, this.baseEventMap);
				}
				if (e.status === 'success') {
					const item = this.addChunks(e.result, this.baseEventMap.get(e.name))
					if (item.receivedIndexes.size === item.totalChunks) {
						this.debug && console.log('分片结束');
						const chunks = item.fileChunks.filter(chunk => chunk !== undefined);
						e.result = chunks.join('');
						e.chunks = chunks;
						return this.executeEnd(e, this.baseEventMap);
					}
				}
			},
			processTaskQueue() {
				if (this.isIniting) {
					setTimeout(() => {
						this.processTaskQueue();
					}, 500);
					return;
				}
				if (this.isProcessing || this.taskQueue.length === 0) {
					return;
				}
				this.isProcessing = true;
				const {
					handleName,
					handleType,
					params
				} = this.taskQueue.shift();
				setTimeout(() => {
					this.resetHandle();
					this.handleName = handleName;
					this.handleType = handleType;
					this.params = params;
					this.$nextTick(() => {
						this.isProcessing = false;
						this.processTaskQueue();
					});
				}, 200);
			},
			asyncFileTempFilePath(name, tempFilePath) {
				this.taskQueue.push({
					handleType: 'asyncFileTempFilePath',
					handleName: name,
					params: {
						tempFilePath
					}
				});
				if (!this.isProcessing) {
					this.processTaskQueue();
				}
			},
			async getTempFilePathCallBack(e) {
				if (e.status === 'fail') {
					return this.executeEnd(e, this.tempFilePathEventMap);
				}
				try {
					if (e.status === 'success') {
						if (e?.result?.tempFilePath) {
							e.result = e?.result?.tempFilePath;
							return this.executeEnd(e, this.tempFilePathEventMap);
						}
						const item = this.addChunks(e.result, this.tempFilePathEventMap.get(e.name))
						if (item.receivedIndexes.size === item.totalChunks) {
							this.debug && console.log('分片结束');
							const chunks = item.fileChunks.filter(chunk => chunk !== undefined);
							const base64 = chunks.join('');
							e.chunks = chunks;
							// const arrayBuffer = this.base64ToArrayBuffer(base64);
							// #ifdef H5
							e.result = this.base64ToFile(base64, e.name, e.fileType);
							// #endif
							// #ifdef APP-PLUS
							this.debug && console.log('文件写入_doc/');
							e.result = await this.base64ToPath(
								base64,
								e.name,
							);
							this.asyncFileTempFilePath(e.name, e.result);
							// #endif
							return this.executeEnd(e, this.tempFilePathEventMap);
						}
					}
				} catch (error) {
					console.log(error);
				}
			},
			getTempFilePath(params) {
				if (!params?.file || !params?.file?.name) {
					throw Error('ERROR: file is undefined')
				}
				// #ifdef APP-PLUS
				this.initHandle({
					params,
					handleType: 'getTempFilePath',
					ob: this.tempFilePathEventMap
				})
				// #endif
				// #ifndef APP-PLUS
				try {
					if (params?.success && typeof params?.success === 'function') {
						return params.success({
							name: params.file.name,
							result: params.file.path
						})
					}
				} catch (error) {
					if (params?.fail && typeof params?.fail === 'function') {
						return params.fail(error)
					}
				}

				// #endif
			},
			processQueue() {
				if (this.isUpdating || this.uploadQueue.length === 0) {
					return;
				}
				this.isUpdating = true;
				const form = this.uploadQueue.shift();
				form._uuid = `${+new Date}-${Math.random()}`;
				setTimeout(() => {
					this.uploadParams = JSON.stringify(form);
					this.$nextTick(() => {
						this.isUpdating = false;
						this.processQueue();
					});
				}, 300);
			},
			upload(params = {}) {
				if (this.disabled) {
					const err = new Error('upload disabled')
					if (typeof params.fail === 'function') return params.fail(err)
					return
				}
				const payload = {
					name: this.fieldName,
					method: 'post',
					...params,
				}
				// #ifdef APP-PLUS
				try {
					if (!payload?.url) {
						throw Error('upload ERROR: url is undefined')
					}
					if (!payload?.file || !payload?.file?.name) {
						throw Error('upload ERROR: file is undefined')
					}
					const {
						success,
						onprogress,
						fail,
						...form
					} = payload
					const callFunctions = this.getCallBackFn(payload, ['success', 'fail', 'onprogress'])
					this.uploadEventMap.set(payload.file.name, callFunctions)
					this.uploadQueue.push(form)
					this.processQueue()

				} catch (error) {
					console.error(error.message)
					if (payload?.fail && typeof payload.fail === 'function') {
						return payload.fail(error)
					}
				}
				// #endif
				// #ifndef APP-PLUS
				return this.wxUpload(payload)
				// #endif
			},
			wxUpload(params) {
				try {
					if (!params?.url) {
						throw Error('upload ERROR: url is undefined')
					}
					if (!params?.file || !params.file?.name || !params?.file?.path) {
						throw Error('upload ERROR: file is undefined')
					}

					const {
						success,
						onprogress,
						fail,
						url,
						file,
						...form
					} = params;

					const uploadOptions = {
						url,
						filePath: file.path,
						success: e => {
							this.uploadEventMap.delete(params.file.name);
							if (e?.statusCode !== 200) {
								this.uploadEventMap.delete(params.file.name);
								return fail(e);
							}
							return success({
								name: params.file.name,
								status: 'success',
								message: '上传完成',
								result: e?.data,
							});
						},
						fail: e => {
							this.uploadEventMap.delete(params.file.name);
							return fail(e);
						},
						...form
					}
					// #ifdef MP-ALIPAY
					const fileExt = String(file.name || '').split('.').pop()?.toLowerCase()
					const imageExts = ['png', 'jpg', 'jpeg', 'gif', 'bmp', 'webp', 'svg', 'ico', 'heic', 'heif']
					if (imageExts.includes(fileExt)) {
						uploadOptions.fileType = 'image'
					}
					// #endif
					let xmlRequest = uni.uploadFile(uploadOptions);
					this.uploadEventMap.set(params.file.name, {
						xmlRequest
					});
					xmlRequest.onProgressUpdate(({
						progress = 0
					}) => {
						if (progress <= 100) {
							onprogress({
								name: params.file.name,
								progress
							})
						}
					})

				} catch (error) {
					console.error(error.message);
					if (params?.fail && typeof params?.fail === 'function') {
						return params.fail(error);
					}
				}
			},
			uploadCallBack(e) {
				try {
					this.executeCallBackFn(e, this.uploadEventMap, ['success', 'fail'])
					this.uploadEventMap.delete(e.name);
				} catch (error) {
					console.error('upload', error);
				}
			},
			uploadProgress(e) {
				try {
					this.debug && console.log('上传中', e);
					this.executeCallBackFn(e, this.uploadEventMap, ['onprogress'])
				} catch (error) {
					console.error('Progress', error);
				}
			},
			changeFile(files) {
				if (files?.length) {
					if (this.chooseFileSuccess && typeof this.chooseFileSuccess === 'function') {
						this.chooseFileSuccess(this.wrapChosenFiles(files))
					}
				} else if (this.chooseFileFail && typeof this.chooseFileFail === 'function') {
					this.chooseFileFail({
						status: 'fail',
						files: []
					})
				}
				this.inputHtml = ''
			},
			openDocument({
				file,
				...params
			}) {
				if (!file) {
					throw '未传入文件'
				}
				this.getTempFilePath({
					file,
					success: (e) => {
						// #ifndef H5
						uni.openDocument({
							filePath: e.result,
							success: (res) => {
								if (params?.success && typeof params?.success === 'function') {
									return params.success(res);
								}
							},
							fail: (error) => {
								console.error('打开文档失败', error);
								if (params?.fail && typeof params?.fail === 'function') {
									return params.fail(error);
								}
							}
						});
						// #endif
						// #ifdef H5
						window.open(e.result, '_blank');
						// #endif
					},
					fail: (error) => {
						console.error('打开文档失败', error);
						if (params?.fail && typeof params?.fail === 'function') {
							return params.fail(error);
						}
					}
				})

			},
			toToast(msg) {
				if (msg) {
					uni.showToast({
						title: msg,
						icon: 'none',
						duration: 3000
					})
				}
			}
		}
	}
</script>

<script lang="renderjs" module="render">
	class DefOpitons {
		constructor() {
			// 本次选择文件个数上限
			this.count = 9;
			// 单个文件大小上限
			this.size = 10;
			// input file原生属性
			this.accept = '';
			// 是否允许多选
			this.multiple = true;
			// 允许选择的格式，空等于不限制,多个以逗号隔开,例如 'png,jpg,jpeg'
			this.formats = '';
		}
	}

	export default {
		data() {
			return {
				configs: {},
				options: {},
				fileDom: null,
				files: new Map(),
				xmls: new Map()
			}
		},
		methods: {
			initConfig(config) {
				this.configs = config;
			},
			generalFail({
				name,
				methodName
			}, error) {
				this.$ownerInstance.callMethod(methodName, {
					name,
					status: 'fail',
					message: error?.message || error
				});
			},
			renderFileHandle(e) {
				switch (e?.type) {
					case 'deleted':
						if (e?.name) {
							this.configs?.debug && console.log('删除文件：', e.name);
							this.files.delete(e.name);
						}
						break;
					case 'clear':
						this.configs?.debug && console.log('清空文件');
						this.files.clear();
						break;
					case 'getBase':
						this.executeToBase(e);
						break;
					case 'getArrayBuffer':
						this.executeToArrayBuffer(e);
						break;
					case 'getTempFilePath':
						this.executeToTempFilePath(e);
						break;
					case 'asyncFileTempFilePath':
						this.files.get(e.name)['tempFilePath'] = e?.params?.tempFilePath;
						break;
					case 'abort':
						if (this.xmls.get(e.name)) {
							this.xmls.get(e.name)?.abort();
							console.log('已终止上传' + e.name);
						}
						break;
					default:
						break;
				}
			},
			async executeToTempFilePath(e) {
				const methodName = 'getTempFilePathCallBack';
				try {
					if (!this.files.has(e?.name)) {
						throw '文件未找到';
					}
					if (this.files.get(e.name)?.tempFilePath) {
						const result = {
							tempFilePath: this.files.get(e.name).tempFilePath
						}
						this.$ownerInstance.callMethod(methodName, {
							name: e.name,
							status: 'success',
							result
						})
						return;
					}
					this.executeToArrayBuffer(e, methodName);
				} catch (error) {
					console.error(error);
					this.generalFail({
						name: e.name,
						methodName
					}, error);
				}

			},
			async executeToArrayBuffer(e, methodName = 'getArrayBufferCallBack') {
				try {
					const fileType = this.files.get(e.name)?.file?.type;
					const file = this.files.get(e.name)?.file;
					const chunkSize = 5 * 1024 * 1024;

					const totalSize = file.size;
					const totalChunks = Math.ceil(totalSize / chunkSize);
					console.log('debug', this.configs?.debug);
					for (let i = 0; i < totalChunks; i++) {
						this.configs?.debug && console.log('切片:' + i);
						const start = i * chunkSize;
						const end = Math.min(start + chunkSize, totalSize);
						const chunk = file.slice(start, end);

						const base64Chunk = await this.sliceToBase64(chunk);

						this.$ownerInstance.callMethod(methodName, {
							name: e.name,
							fileType,
							status: 'success',
							result: {
								chunk: base64Chunk,
								index: i,
								totalChunks,
							}
						});
					}
				} catch (error) {
					this.generalFail({
						name: e.name,
						methodName
					}, error);
				}
			},
			async executeToBase(e, methodName = 'getBaseCallBack') {
				try {
					const fileType = this.files.get(e.name)?.file?.type;
					const file = this.files.get(e.name)?.file;
					const chunkSize = 5 * 1024 * 1024;
					const totalSize = file.size;
					const totalChunks = Math.ceil(totalSize / chunkSize);
					for (let i = 0; i < totalChunks; i++) {
						this.configs?.debug && console.log('切片:' + i);
						const start = i * chunkSize;
						const end = Math.min(start + chunkSize, totalSize);
						const chunk = file.slice(start, end);

						const base64Chunk = await this.sliceToBase64(chunk);

						this.$ownerInstance.callMethod(methodName, {
							name: e.name,
							fileType,
							status: 'success',
							result: {
								chunk: base64Chunk,
								index: i,
								totalChunks,
							}
						});
					}
				} catch (error) {
					console.error(error);
					this.generalFail({
						name: e.name,
						methodName
					}, error);
				}
			},
			chooseFileHandle(e) {
				if (!e?.html) {
					return;
				}
				this.options = Object.assign(new DefOpitons, e.option);
				if (Number(this.options?.count) < 1) {
					this.$ownerInstance.callMethod('changeFile', []);
					return;
				}
				this.configs?.debug && console.log('chooseFile', this.options);

				this.$nextTick(() => {
					this.fileDom = document.getElementById(`lsj-file-${e.id}`);
					this.fileDom.accept = this.options.accept;
					this.fileDom.multiple = Number(this.options?.count) > 1 ? this.options.multiple : false;
					this.fileDom.value = '';
					this.fileDom.onchange = async (event) => {
						const Files = event.target.files;
						let newFiles = [];
						for (let i = 0, len = Files.length; i < len; i++) {
							const file = Files[i];
							if (this.options?.count && newFiles.length >= Number(this.options.count)) {
								this.$ownerInstance.callMethod('toToast', `只允许选择${this.options.count}个文件`);
								this.fileDom.value = '';
								break;
							}
							try {
								newFiles.push(await this.addFile(file));

							} catch (error) {
								console.error(error);
							}
						}
						this.$ownerInstance.callMethod('changeFile', newFiles);
					};
					this.fileDom.click();

				});


			},
			addFile(file) {
				return new Promise((resolve, reject) => {
					if (file) {
						let fileName = file.name;
						let newFileName = fileName;
						// 限制文件格式
						const suffix = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
						const formats = this.options.formats && (this.options.formats.toLowerCase());
						this.configs?.debug && console.log('添加文件', fileName, '大小', file.size, '格式', suffix);
						if (formats && !formats.includes(suffix)) {
							this.$ownerInstance.callMethod('toToast', `不支持上传${suffix.toUpperCase()}格式文件`);
							return reject();
						}
						// 限制文件大小
						if (file.size > 1024 * 1024 * Math.abs(this.options.size)) {
							this.$ownerInstance.callMethod('toToast', `文件大小请勿超过${this.options.size}M`);
							return reject();
						}
						try {
							if (!this.configs?.distinct) {
								while (this.files.has(newFileName)) {
									const lastDotIndex = fileName.lastIndexOf('.');
									let nameWithoutExt = fileName.substring(0, lastDotIndex);
									let extension = fileName.substring(lastDotIndex);
									let counter = 1;
									while (this.files.has(`${nameWithoutExt}(${counter})${extension}`)) {
										counter++;
									}
									newFileName = `${nameWithoutExt}(${counter})${extension}`;
								}
							}
						} catch (e) {
							newFileName = Date.now() + '_' + newFileName;
						}
						this.files.set(newFileName, {
							file,
							name: newFileName,
							size: file.size,
							progress: 0,
							status: 'waiting'
						});
						return resolve(this.files.get(newFileName));

					}
				})
			},
			fileToArrayBuffer(name) {
				return new Promise((resolve, reject) => {
					if (!this.files.has(name)) {
						throw '文件未找到';
					}
					const file = this.files.get(name).file;
					const reader = new FileReader();
					reader.onload = (e) => {
						let base64 = e.target.result;
						resolve(base64.split(',')[1])
					};
					reader.onerror = (e) => reject(e);
					reader.readAsDataURL(file);
				});
			},
			fileToBase(name) {
				return new Promise((resolve, reject) => {
					if (!this.files.has(name)) {
						throw '文件未找到';
					}
					// 已转过base无需重复转换
					if (this.files.get(name)?.base64) {
						this.configs?.debug && console.log('读取缓存base64');
						return resolve(this.files.get(name).base64.replace(/[\r\n]/g, ""));
					}
					const file = this.files.get(name).file;
					const reader = new FileReader();
					reader.onload = (e) => {
						let base64 = e.target.result;
						let item = this.files.get(name);
						item['base64'] = base64;
						this.files.set(name, item);
						resolve(base64.replace(/[\r\n]/g, ""));
					};
					reader.onerror = (e) => reject(e);
					reader.readAsDataURL(file);
				})
			},
			sliceToBase64(slice) {
				return new Promise((resolve, reject) => {
					const reader = new FileReader();
					reader.onload = (e) => {
						resolve(e.target.result.split(',')[1]);
					};
					reader.onerror = (e) => reject(e);
					reader.readAsDataURL(slice);
				});
			},
			isContentTypeJson(header) {
				try {
					const contentType = header && header['Content-Type'];
					return contentType && contentType.includes('application/json');
				} catch (error) {
					return false
				}
			},
			async uploadHandle(param) {
				const params = JSON.parse(param);
				if (!params.file?.name) {
					return;
				}
				if (params.file?.status === 'onprogress') {
					console.error('该文件状态为上传中，请勿重复提交，若不需要此过滤，请前往插件源码删除该判断');
					return;
				}
				this.configs?.debug && console.log('params', params);

				if (!this.files.has(params.file?.name)) {
					this.$ownerInstance.callMethod('uploadCallBack', {
						name: params.file.name,
						status: 'fail',
						message: '文件未找到',
					});
					return;
				}
				const {
					url,
					name = 'file',
					method = 'post',
					toBase = false,
					header = {},
					formData = {},
				} = params;

				let form = new FormData();
				for (let keys in formData) {
					form.append(keys, formData[keys]);
				}

				if (toBase) {
					const base64 = await this.fileToBase(params.file.name);
					form.append(name, base64);
				} else {
					const file = this.files.get(params.file.name).file;
					form.append(name, file);
				}
				let xmlRequest = new XMLHttpRequest();
				this.xmls.set(params.file.name, xmlRequest);
				xmlRequest.upload.addEventListener(
					'progress',
					event => {
						if (event.lengthComputable) {
							let progress = Math.ceil((event.loaded * 100) / event.total)
							if (progress <= 100) {
								this.$ownerInstance.callMethod('uploadProgress', {
									status: 'onprogress',
									name: params.file.name,
									progress
								});
							}
						}
					},
					false
				);
				xmlRequest.ontimeout = () => {
					console.error('请求超时')
					this.$ownerInstance.callMethod('uploadCallBack', {
						name: params.file.name,
						status: 'fail',
						message: '请求超时'
					});
					this.xmls.delete(params.file.name);
				}
				xmlRequest.onerror = event => {
					console.error(event);
				};
				xmlRequest.onreadystatechange = event => {
					if (xmlRequest.readyState == 4) {
						this.configs?.debug && console.log('接口是否支持跨域', xmlRequest.withCredentials);
						if (xmlRequest.status == 200) {
							this.configs?.debug && console.log('上传完成：' + xmlRequest.responseText)
							this.$ownerInstance.callMethod('uploadCallBack', {
								name: params.file.name,
								status: 'success',
								message: '上传完成',
								result: xmlRequest.responseText,
							});
							this.xmls.delete(params.file.name);
							return;
						}
						console.error('ERROR：上传失败 HTTP status:' + xmlRequest.status)
						this.xmls.delete(params.file.name);
						this.$ownerInstance.callMethod('uploadCallBack', {
							name: params.file.name,
							status: 'fail',
							message: '上传失败',
							result: xmlRequest.status
						});
					}
				}
				xmlRequest.open(method, url, true);
				for (let keys in header) {
					xmlRequest.setRequestHeader(keys, header[keys])
				}
				if (this.isContentTypeJson(header)) {
					const formObject = {};
					for (let [key, value] of form.entries()) {
						formObject[key] = value;
					}
					xmlRequest.send(JSON.stringify(formObject))
				} else {
					xmlRequest.send(form)
				}
			}
		}
	}
</script>
<style scoped>
	.lsj-upload {
		position: fixed;
		z-index: -1;
		top: -100px;
	}
</style>

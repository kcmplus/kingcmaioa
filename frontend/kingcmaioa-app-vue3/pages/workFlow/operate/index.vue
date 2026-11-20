<template>
	<view class="flow-popup-content">
		<u-form ref="dataForm" :model="dataForm" :label-width="200" :errorType="['toast']">
			<view class="content">
				<view class='free-flow-box' v-if="config.isFreeFlow && dataForm.freeFlowConfig">
					<view class="free-flow-title">下节点审批设置</view>
					<u-form-item label="审批类型" prop="freeType" required v-if="oneSelfEndApproval">
						<KingcmaioaRadio v-model="dataForm.freeFlowConfig.freeType" :options="freeOptions"></KingcmaioaRadio>
					</u-form-item>
					<template v-if="dataForm.freeFlowConfig.freeType === 0">
						<u-form-item label="审批人" prop="approvers" required>
							<KingcmaioaUserSelect v-model="dataForm.freeFlowConfig.approvers" multiple placeholder="请选择" />
						</u-form-item>
						<u-form-item label="审批方式" prop="freeType" required>
							<KingcmaioaRadio v-model="dataForm.freeFlowConfig.counterSign" :options="options"></KingcmaioaRadio>
						</u-form-item>
						<view class='free-box-title' v-if="dataForm.freeFlowConfig.counterSign === 1">
							<view class="free-flow-title">设置会签流转规则</view>
							<view class="u-p-20">
								<view class="free-flow-bg">同意规则</view>
								<u-form-item label="类型">
									<KingcmaioaRadio v-model="dataForm.freeFlowConfig.counterSignConfig.auditType"
										:options="auditTypeOptions"></KingcmaioaRadio>
								</u-form-item>
								<u-form-item label="会签比例"
									v-if="dataForm.freeFlowConfig.counterSignConfig.auditType == 1">
									<view class="u-flex-col free-box">
										<KingcmaioaSelect :options="ratioList"
											v-model="dataForm.freeFlowConfig.counterSignConfig.auditRatio" />
										<text class="u-m-l-10 free-box-txt">达到会签比例则通过</text>
									</view>
								</u-form-item>
								<u-form-item label="会签人数"
									v-if="dataForm.freeFlowConfig.counterSignConfig.auditType === 2">
									<view class="u-flex-col free-box">
										<KingcmaioaInputNumber v-model="dataForm.freeFlowConfig.counterSignConfig.auditNum"
											:precision="0" :min="1" placeholder="请输入人数" type="number" />
										<text class="u-m-l-10 free-box-txt">达到会签人数时通过</text>
									</view>
								</u-form-item>
							</view>
							<view class="u-p-20">
								<view class="free-flow-bg">不同意规则</view>
								<u-form-item label="类型">
									<KingcmaioaRadio v-model="dataForm.freeFlowConfig.counterSignConfig.rejectType"
										:options="rejectTypeOptions"></KingcmaioaRadio>
								</u-form-item>
								<u-form-item label="会签比例"
									v-if="dataForm.freeFlowConfig.counterSignConfig.rejectType == 1">
									<view class="u-flex-col free-box">
										<KingcmaioaSelect :options="ratioList"
											v-model="dataForm.freeFlowConfig.counterSignConfig.rejectRatio" />
										<text class="u-m-l-10 free-box-txt">达到会签比例时拒绝</text>
									</view>
								</u-form-item>
								<u-form-item label="会签人数"
									v-if="dataForm.freeFlowConfig.counterSignConfig.rejectType === 2">
									<view class="u-flex-col free-box">
										<KingcmaioaInputNumber v-model="dataForm.freeFlowConfig.counterSignConfig.rejectNum"
											:precision="0" :min="1" placeholder="请输入人数" type="number" />
										<text class="u-m-l-10 free-box-txt">达到会签人数时拒绝</text>
									</view>
								</u-form-item>
								<u-form-item label="计算方式" v-if="dataForm.freeFlowConfig.counterSign === 1">
									<KingcmaioaRadio v-model="dataForm.freeFlowConfig.counterSignConfig.calculateType"
										:options="calculateTypeOptions" />
								</u-form-item>
							</view>
						</view>
					</template>
				</view>
				<template
					v-if="config.isFreeFlow && dataForm.freeFlowConfig ? dataForm.freeFlowConfig.freeType === 1 : true">
					<u-form-item label="分支选择" prop="branchList" required v-if="isBranch">
						<KingcmaioaSelect v-model="dataForm.branchList" @change="branchChange" placeholder="请选择审批分支"
							:options="branchList" multiple :props="props" />
					</u-form-item>
					<u-form-item class="back-item" label="退回节点" v-if="config.type === 'back' && config.backType"
						prop="backNodeCode" required>
						<view class="u-flex-col back-item-inner">
							<KingcmaioaSelect v-model="dataForm.backNodeCode" :options="config.backNodeList" :props="props"
								:disabled="config.backNodeCode != 2" />
							<view class="u-m-t-20 selectNode u-flex" v-if="config.backType == 3">
								<u-radio-group v-model="dataForm.backType">
									<u-radio v-for="(item, index) in list" :key="index" :name="item.name"
										:disabled="item.disabled">
										{{ item.fullName }}
									</u-radio>
								</u-radio-group>
							</view>
						</view>
					</u-form-item>
					<u-form-item label="转审给谁" prop="handleIds"
						v-if="['transfer'].includes(config.type) && propertiesType !== 'processing'" required>
						<KingcmaioaUserSelect v-model=" dataForm.handleIds" />
					</u-form-item>
					<u-form-item label="转办给谁" prop="handleIds"
						v-if="['transfer'].includes(config.type) && propertiesType === 'processing'" required>
						<KingcmaioaUserSelect v-model=" dataForm.handleIds" />
					</u-form-item>
					<u-form-item label="协办给谁" prop="handleVal" v-if="['assist'].includes(config.type)" required>
						<KingcmaioaUserSelect v-model=" dataForm.handleVal" multiple @change="changeUserSelect" />
					</u-form-item>
					<view v-if="config.type === 'freeApprover'">
						<u-form-item label="加签人员" prop="addSignUserIdList" required>
							<KingcmaioaUserSelect v-model="dataForm.addSignUserIdList" multiple />
						</u-form-item>
						<u-form-item label="加签类型">
							<KingcmaioaSelect :options="typeList" v-model="dataForm.addSignType"
								@change="freeApproverChange" />
						</u-form-item>
						<u-form-item label="审批方式">
							<KingcmaioaRadio v-model="dataForm.counterSign" :options="options" />
						</u-form-item>
						<u-form-item label="会签比例" v-if="dataForm.counterSign == 1">
							<view class="u-flex-col free-box">
								<KingcmaioaSelect :options="ratioList" v-model="dataForm.auditRatio" />
								<text class="u-m-l-10 free-box-txt">达到会签比例则通过</text>
							</view>
						</u-form-item>
					</view>
					<template v-for="(item, index) in candidateList" :key="index" v-if="showCandidate">
						<u-form-item :label="item.nodeName+ '审批人'" :required="!item.selected" :border-bottom="false">
							<u-input type="select" v-model="item.fullName" placeholder="请选择审批候选人" input-align="right"
								@click="openSelect(item)" />
						</u-form-item>
						<u-form-item label="已选审批人" v-if="item.selected">
							<u-input type="textarea" v-model="item.selected" class="textarea" border disabled
								placeholder="" />
						</u-form-item>
					</template>
					<view class="free-flow-title" v-if="config.isFreeFlow && (showOpinion && showApproval )">审批信息</view>
					<u-form-item v-if="showOpinion" :label="opinionTitle">
						<HandleOpinion :commonList="commonList" v-model="dataForm.handleOpinion"
							@addCommonWords="addCommonWords" :showCommon="false"></HandleOpinion>
					</u-form-item>
					<u-form-item :prop="config.opinionRequired ? 'handleOpinion' : ''"
						:required="config.opinionRequired" label-position="top" :label="opinionTitle"
						v-if="showApproval && config.hasOpinion">
						<HandleOpinion :commonList="commonList" v-model="dataForm.handleOpinion"
							@addCommonWords="addCommonWords"></HandleOpinion>
					</u-form-item>
					<template v-if="config.approvalField.length">
						<u-form-item label-position="left" :label="item.fieldName"
							v-for="(item,index) in config.approvalField" :key="index">
							<KingcmaioaInput v-if="item.kingcmaioaKey=='input'" v-model="item.value" />
							<KingcmaioaTextarea v-if="item.kingcmaioaKey=='textarea'" v-model="item.value" />
							<KingcmaioaInputNumber v-if="item.kingcmaioaKey=='inputNumber'" v-model="item.value" />
						</u-form-item>
					</template>
					<u-form-item :prop="signRule ? 'signImg' : '' " :required="signRule" v-if="config.hasSign">
						<KingcmaioaSign v-model="dataForm.signImg" signType="ApprovalSign" />
					</u-form-item>
					<!-- #ifndef APP-HARMONY  || MP-ALIPAY -->
					<u-form-item v-if="config.hasFile">
						<view class="uploadFile">
							<KingcmaioaUploadFile v-model="dataForm.fileList" :limit="3" align="left" />
						</view>
					</u-form-item>
					<!-- #endif -->
					<!-- #ifdef APP-HARMONY  || MP-ALIPAY -->
					<u-form-item v-if="config.hasFile">
						<view class="uploadFile">
							<KingcmaioaUploadFileH v-model="dataForm.fileList" :limit="3" align="left" />
						</view>
					</u-form-item>
					<!-- #endif -->
					<u-form-item label="抄送人员" v-if="showCustomCopy">
						<KingcmaioaUserSelect v-model="copyIds" multiple />
					</u-form-item>
				</template>
			</view>
		</u-form>
		<view class="flowBefore-actions">
			<CustomButton class="u-flex buttom-btn-left-inner" :btnText="$t('common.cancelText')"
				btnIcon="icon-ym icon-ym-add-cancel" customIcon />
			<u-button class="buttom-btn" type="primary" @click="confirm('confirm')">{{$t('common.okText')}}
			</u-button>
		</view>
	</view>
</template>
<script>
	import CustomButton from '@/components/CustomButton'
	import HandleOpinion from './components/HandleOpinion.vue'
	import {
		getSelector,
		Create
	} from '@/api/commonWords'
	export default {
		components: {
			HandleOpinion,
			CustomButton
		},
		data() {
			return {
				copyIds: [],
				selectList: [],
				candidateList: [],
				commonList: [],
				title: '',
				label: '',
				name: {
					'reject': '拒绝',
					'launchRecall': '撤回',
					'auditRecall': '撤回',
					'audit': '同意',
					'back': '退回',
					'freeApprover': '加签',
					'transfer': '转审'
				},
				ratioList: [{
					fullName: '10%',
					id: 10
				}, {
					fullName: '20%',
					id: 20
				}, {
					fullName: '30%',
					id: 30
				}, {
					fullName: '40%',
					id: 40
				}, {
					fullName: '50%',
					id: 50
				}, {
					fullName: '60%',
					id: 60
				}, {
					fullName: '70%',
					id: 70
				}, {
					fullName: '80%',
					id: 80
				}, {
					fullName: '90%',
					id: 90
				}, {
					fullName: '100%',
					id: 100
				}],
				typeList: [{
					fullName: '审批前',
					id: 1
				}, {
					fullName: '审批后',
					id: 2
				}],
				options: [{
						fullName: '或签',
						id: 0
					}, {
						fullName: '会签',
						id: 1
					},
					{
						fullName: "依次审批",
						id: 2,
					}
				],
				list: [{
						fullName: "重新审批",
						disabled: false,
						name: 1,
					},
					{
						fullName: "直接提交给我",
						disabled: false,
						name: 2,
					},
				],
				props: {
					label: 'nodeName',
					value: 'nodeCode'
				},
				showCommonWords: false,
				dataForm: {
					auditRatio: 100,
					counterSign: 0,
					addSignType: 1,
					handleIds: '',
					handleVal: [],
					addSignUserIdList: '',
					fileList: [],
					handleOpinion: "",
					signImg: "",
					copyIds: "",
					branchList: [],
					candidateList: {},
					backNodeCode: "",
					backType: 1,
					freeFlowConfig: {
						freeType: 0,
						isEnd: false,
						approvers: [],
						counterSign: 0,
						counterSignConfig: {
							auditType: 1,
							auditRatio: 100,
							auditNum: 1,
							rejectType: 0,
							rejectRatio: 10,
							rejectNum: 1,
							calculateType: 1,
						},
					},
				},
				config: {},
				show: false,
				selectVal: {},
				isCandidates: false,
				rules: {
					branchList: [{
						required: true,
						message: '请选择分支',
						type: 'array',
						trigger: 'blur,change'
					}],
					backNodeCode: [{
						required: true,
						message: '请选择退回节点',
						trigger: 'blur,change'
					}],
					signImg: [{
						required: true,
						message: '请签名',
						trigger: 'blur,change'
					}],
					addSignUserIdList: [{
						required: true,
						message: '请选择加签人员',
						type: 'array',
						trigger: 'blur,change'
					}],
					handleIds: [{
						required: true,
						message: '请选择人员',
						trigger: 'blur,change'
					}],
					handleVal: [{
						required: true,
						message: '请选择协办人员',
						trigger: 'blur,change',
						type: 'array'
					}],
					handleOpinion: [{
						required: true,
						message: '请输入意见',
						trigger: 'blur,change'
					}]
				},
				isCandidate: false,
				propertiesType: '',
				oneSelfEndApproval: false,
				freeOptions: [{
					fullName: '添加审批节点',
					id: 0
				}, {
					fullName: '不添加审批节点',
					id: 1
				}],
				auditTypeOptions: [{
					fullName: '按比例',
					id: 1
				}, {
					fullName: '按人数',
					id: 2
				}],
				rejectTypeOptions: [{
					fullName: '无',
					id: 0
				}, {
					fullName: '按比例',
					id: 1
				}, {
					fullName: '按人数',
					id: 2
				}],
				calculateTypeOptions: [{
						id: 1,
						fullName: '实时计算'
					},
					{
						id: 2,
						fullName: '延后计算'
					},
				]
			};
		},
		computed: {
			isBranch() {
				let show = false
				if (this.candidateType !== 3) show = true;
				this.branchList = this.config.branchList || [];
				if (!this.branchList.length) show = false;
				if (this.config.type === 'freeApprover' && this.dataForm.addSignType === 1) show = false;
				return show
			},
			showApproval() {
				return ['audit', 'reject', 'approvalButton'].includes(this.config.type)
			},
			showCustomCopy() {
				return this.config.isCustomCopy && ['audit', 'reject'].includes(this.config.type)
			},
			showCandidate() {
				return !['transfer', 'revoke', 'recall', 'back', 'assist'].includes(this.config.type) && this.isCandidate
			},
			showOpinion() {
				const list = ['transfer', 'assist', 'revoke', 'auditRecall', 'launchRecall', 'back', 'freeApprover']
				return list.includes(this.config.type)
			},
			opinionTitle() {
				const typeMap = {
					'transfer': '转审原因',
					'revoke': '撤销原因',
					'assist': '协办原因',
					'back': '退回意见',
					'freeApprover': '加签意见',
					'launchRecall': '撤回原因',
					'auditRecall': '撤回原因',
					'audit': '审批意见',
					'reject': '审批意见'
				};
				const specialTypeMap = {
					'transfer': {
						label: '转办原因'
					},
					'audit': {
						label: '办理意见'
					}
				};
				const setFormRules = (rules) => {
					this.$nextTick(() => {
						this.$refs.dataForm.setRules(rules);
					});
				};
				const type = this.config.type;
				let resultLabel = typeMap[type] || '';
				if (specialTypeMap[type] && this.propertiesType === 'processing') resultLabel = specialTypeMap[type].label;
				return resultLabel;
			},
			fileLabel() {
				const type = this.config.type;
				const typeMap = {
					'auditRecall': '撤回附件',
					'freeApprover': '加签附件',
					'back': '退回附件',
					'transfer': '转审附件',
					'audit': '审批附件',
					'reject': '审批附件'
				};
				if (type === 'transfer' && this.propertiesType === 'processing') return '转办附件';
				if (type === 'audit' && this.propertiesType === 'processing') return '办理附件';
				const result = typeMap[type] || '';
				return result;
			},
			signRule() {
				return this.config.hasSign && (['audit', 'reject'].includes(this.config.type))
			}
		},
		onLoad(data) {
			try {
				this.config = JSON.parse(decodeURIComponent(data.config));
			} catch (err) {
				this.config = JSON.parse(data.config);
			}
			uni.$on("confirm", (data, nodeCode) => {
				this.selectConfirm(data, nodeCode);
			});
			this.init()
			this.getSelector()
		},
		onReady() {
			this.$refs.dataForm.setRules(this.rules);
		},
		methods: {
			init() {
				this.candidateType = this.config.candidateType; /* 1==分支 2==候选人 3==直接通过*/
				this.candidateList = this.config.candidateList || [];
				this.propertiesType = this.config?.propertiesType;
				this.oneSelfEndApproval = this.config?.oneSelfEndApproval;
				this.getSelector()
				this.handleLabel()
				this.config.candidateList.map(o => {
					this.isCandidates = o.isCandidates
				})
				this.copyIds = this.config?.circulateUser || ''
				this.dataForm.backNodeCode = this.config?.backNodeList?.length ? this.config.backNodeList[0].nodeCode : '';
				if (this.candidateType != 3) this.isCandidate = true;
				this.branchList = this.config.branchList || [];
				if (this.candidateType == 1) {
					let list = [];
					this.isCandidate = false;
					const defaultList = this.candidateList;
					for (let i = 0; i < this.dataForm.branchList.length; i++) {
						inner: for (let j = 0; j < this.branchList.length; j++) {
							let o = this.branchList[j];
							if (this.dataForm.branchList[i] === o.nodeCode && o.isCandidates) {
								this.isCandidate = true;
								list.push({
									...o,
									label: o.nodeName + "审批人",
								});
								break inner;
							}
						}
						this.candidateList = [...defaultList, ...list];
					}
				}
				this.userInfo = uni.getStorageSync("userInfo") || {};
				this.dataForm.signImg = this.userInfo.signImg;
				let freeFlowConfig = this.dataForm.freeFlowConfig
				this.dataForm.freeFlowConfig = null;
				if (this.config.isFreeFlow) {
					this.dataForm.freeFlowConfig = {
						...freeFlowConfig
					}
				}
				if (this.config.type === 'freeApprover' && this.dataForm.addSignType == '1') this.isCandidates = false
			},
			handleLabel() {
				const config = this.config;
				const {
					type,
					propertiesType
				} = config;
				const typeMapping = {
					'transfer': {
						title: propertiesType === 'processing' ? '转办' : '转审',
						label: '转审'
					},
					'assist': {
						title: '协办',
						label: '协办'
					},
					'revoke': {
						title: '撤销流程',
						label: '撤销'
					},
					'launchRecall': {
						title: '撤回流程',
						label: '撤回'
					},
					'reject': {
						title: '审批拒绝',
						label: '拒绝'
					},
					'audit': (propertiesType) => ({
						title: propertiesType === 'processing' ? '办理' : '审批',
						label: '审批'
					}),
					'auditRecall': {
						title: '撤回审核',
						label: '撤回'
					},
					'freeApprover': {
						title: '加签',
						label: '加签'
					},
					'back': {
						title: '退回',
						label: '退回'
					},
				};
				const getTitleAndLabel = (typeKey, propertiesType) => {
					const mapping = typeMapping[typeKey];
					if (typeof mapping === 'function') return mapping(propertiesType);
					return mapping || {
						title: '',
						label: ''
					};
				};
				const {
					title,
					label
				} = getTitleAndLabel(type, propertiesType);
				this.title = title;
				this.label = label;
				uni.setNavigationBarTitle({
					title: this.title
				});
			},
			changeUserSelect(e) {
				this.dataForm.handleIds = e.join()
			},
			branchChange(e, list) {
				this.dataForm.branchList = e;
				this.candidateList = []
				this.init();
			},
			openSelect(item) {
				item.formData = this.config.formData;
				item.taskId = this.config.operatorId;
				item.selectList = item.selectList || [];
				item.candidateList = JSON.stringify(this.candidateList);
				item.delegateUser = this.config.delegateUser
				uni.navigateTo({
					url: "/pages/workFlow/candiDateUserSelect/index?data=" +
						encodeURIComponent(JSON.stringify(item)),
				});
			},
			selectConfirm(data, nodeCode) {
				let users = [];
				const item = this.candidateList.filter(o => o.nodeCode == nodeCode)[0] || {}
				item.value = data.map(o => o.id) || []
				item.fullName = (data.map(o => o.fullName) || []).join(',') || ''
				item.selectList = data || []
				for (let i = 0; i < this.candidateList.length; i++) {
					for (let j = 0; j < data.length; j++) {
						if (data[j].nodeCode === this.candidateList[i].nodeCode) {
							users.push(data[j].id);
						}
					}
				}
				this.$set(this.dataForm.candidateList, nodeCode, users);
			},
			getSelector() {
				setTimeout(() => {
					getSelector().then(res => {
						this.commonList = res.data.list || []
					})
				}, 200)
			},
			confirmCommonWord(e) {
				this.dataForm.handleOpinion = e.commonWordsText
			},
			handlePress(e) {
				this.$emit('handlePress')
			},
			addCommonWords() {
				let data = {
					commonWordsText: this.dataForm.handleOpinion,
					commonWordsType: 1
				}
				Create(data).then(res => {
					this.$u.toast(res.msg);
				})
			},
			freeApproverChange(e) {
				this.isCandidates = false;
				if (this.config.hasFreeApprover && e == 2 && this.candidateList.length) this.isCandidates = true;
			},
			confirm() {
				if (this.config.type === 'freeApprover') {
					this.dataForm.addSignParameter = {
						'addSignUserIdList': this.dataForm.addSignUserIdList,
						'auditRatio': this.dataForm.auditRatio,
						'counterSign': this.dataForm.counterSign,
						'addSignType': this.dataForm.addSignType
					}
				}
				if (!this.config.hasSign) delete this.dataForm.signImg
				this.dataForm.copyIds = Array.isArray(this.copyIds) && this.copyIds.length ? this.copyIds.join() : '';
				if (this.config.backType !== 3) this.dataForm.backType = this.config.backType
				let data = {
					...this.dataForm,
					eventType: ['auditRecall', 'launchRecall'].includes(this.config.type) ? 'recall' : this.config
						.type,
					approvalField: this.config.approvalField
				}
				if (this.isCandidates || this.isCandidate) {
					let candidateList = {};
					for (let i = 0; i < this.candidateList.length; i++) {
						let item = this.candidateList[i]
						if (!item.selected && !item.value?.length && (this.config.isFreeFlow && data.freeFlowConfig
								.freeType === 1 || !this.config.isFreeFlow)) return this.$u.toast('候选人不能为空')
						candidateList[item.nodeCode] = item.value || [];
					}
					data.candidateList = candidateList;
				}
				if (this.config.isFreeFlow) {
					data.freeFlowConfig.isEnd = data.freeFlowConfig.freeType === 0 ? false : true
					if (!data.freeFlowConfig?.isEnd && !data.freeFlowConfig?.approvers?.length) return this.$u.toast(
						'下节点审批人不能为空')
				}
				this.$refs.dataForm.validate(valid => {
					if (valid) {
						uni.$emit('operate', data)
						setTimeout(() => {
							uni.navigateBack()
						}, 500)
					}
				});
			}
		}
	}
</script>

<style lang="scss">
	page {
		height: 100%;
		background-color: #fff !important;
	}

	::v-deep .u-form-item--left {
		align-items: flex-start !important;
	}

	::v-deep .u-form-item {
		// line-height: 1.5rem !important;
	}

	.textarea {
		background-color: #f5f5f5;
	}

	::v-deep .u-input--border {
		border: 1rpx solid #f5f5f5 !important;
	}

	.buttom-btn-left-inner {
		width: 50% !important;
	}

	.free-box {
		width: 100%;

		.free-box-txt {
			text-align: end;
		}
	}

	.free-flow-box {
		.free-flow-bg {
			background-color: #f2f2f2;
			padding: 16rpx;
		}
	}

	.free-flow-title {
		margin-top: 16rpx;
		font-weight: bold;
	}

	.flow-popup-content {
		padding-bottom: 88rpx;

		::v-deep .u-form {
			.content {
				.u-form-item {
					.u-form-item__body {
						.u-form-item--left {
							// align-items: center !important;
						}
					}
				}
			}
		}

		.signature-box {
			border-top: none;
		}

		.content {
			padding: 0 20rpx;

			.back-item {
				.back-item-inner {
					justify-content: end;
					width: 100%;

					.selectNode {
						width: 100%;
						justify-content: flex-end;
					}
				}
			}

			.head-title {
				height: 80rpx;
				justify-content: space-between;
				color: #333333;
			}

			.uploadFile {
				width: 100%;
				padding-bottom: 8rpx;
				border-top: 1rpx solid #fbfbfc;
			}
		}
	}
</style>

<template>
	<KingcmaioaText v-if="config.kingcmaioaKey=='text'" :content="item.content" :textStyle="item.textStyle" />
	<KingcmaioaGroupTitle v-else-if="config.kingcmaioaKey=='groupTitle'" :content="item.content"
		:content-position="item.contentPosition" :helpMessage="item.helpMessage" @groupIcon="clickIcon(item)" />
	<KingcmaioaDivider v-else-if="config.kingcmaioaKey=='divider'" :content="item.content" />
	<view class="kingcmaioa-card" v-else-if="config.kingcmaioaKey==='card'||config.kingcmaioaKey==='row'">
		<view class="kingcmaioa-card-cap u-line-1 u-flex" v-if="item.header" @click="clickIcon(item)">
			{{item.header}}
			<u-icon :name="config.tipLabel? 'question-circle-fill':''" class="u-m-l-10" color="#a0acb7" />
		</view>
		<template v-for="(child, index) in config.children" :key="child.__config__.renderKey">
			<item v-if="!child.__config__.noShow&& child.__config__.isVisibility" :itemData="child"
				:ref="child.__vModel__?child.__vModel__: 'ref'+item.__config__.formId" :formConf="formConf"
				:formData="formData" @input="setValue" @clickIcon='clickIcon' @clickFun="onChildClick"
				@collapse-change="onChildCollapseChange" @tab-change='onChildTabChange' />
		</template>
	</view>
	<!-- 步骤条 -->
	<view v-else-if="config.kingcmaioaKey==='steps'">
		<view class="step-container">
			<u-steps :list="config.children" :mode="item.simple ? 'dot' :'number'" name="title"
				@change="onStepChange($event,item)" :current="stepCurrent">
			</u-steps>
		</view>
		<view v-for="(it,i) in config.children" :key='i'>
			<view v-show="i == stepCurrent">
				<template v-for="(child, index) in it.__config__.children" :key="child.__config__.renderKey">
					<item v-if="!child.__config__.noShow&& child.__config__.isVisibility" :itemData="child"
						:formConf="formConf" :formData="formData"
						:ref="child.__vModel__?child.__vModel__: 'ref'+item.__config__.formId" @input="setValue"
						@clickIcon='clickIcon' @clickFun="onChildClick" @collapse-change="onChildCollapseChange" />
				</template>
			</view>
		</view>
	</view>
	<view class="u-p-l-20 u-p-r-20" v-else-if="config.kingcmaioaKey==='carousel'">
		<KingcmaioaCarousel :height="item.height" :interval="item.interval" :indicatorPosition="item.indicatorPosition"
			:imageFillStyle="item.imageFillStyle" :arrow="item.arrow" :direction="item.direction"
			:autoplay="item.autoplay" :imgList="item.imgList">
		</KingcmaioaCarousel>
	</view>
	<view class="kingcmaioa-tab" v-else-if="config.kingcmaioaKey==='tab'">
		<u-tabs is-scroll :list="config.children" name="title" v-model="tabCurrent" @change="onTabChange"
			:key="tabKey" />
		<view v-for="(it,i) in config.children" :key='i'>
			<view v-show="i == tabCurrent">
				<template v-for="(child, index) in it.__config__.children" :key="child.__config__.renderKey">
					<item v-if="!child.__config__.noShow&& child.__config__.isVisibility" :itemData="child"
						:formConf="formConf" :formData="formData"
						:ref="child.__vModel__?child.__vModel__: 'ref'+item.__config__.formId" @input="setValue"
						@clickIcon='clickIcon' @clickFun="onChildClick" @collapse-change="onChildCollapseChange"
						@tab-change='onChildTabChange' />
				</template>
			</view>
		</view>
	</view>
	<view v-else-if="config.kingcmaioaKey==='collapse'">
		<!-- #ifndef MP-ALIPAY -->
		<u-collapse ref="collapseRef" :head-style="{'padding-left':'20rpx'}" :accordion="item.accordion">
			<u-collapse-item v-for="(it, i) in config.children" :key="i" :title="it.title" :ref="'collapseItemRef_'+i"
				:open="config.active && config.active.indexOf(it.name)>-1" @change="onCollapseChange">
				<template v-for="(child, index) in it.__config__.children" :key="child.__config__.renderKey">
					<item v-if="!child.__config__.noShow&& child.__config__.isVisibility" :itemData="child"
						:formConf="formConf" :formData="formData"
						:ref="child.__vModel__?child.__vModel__: 'ref'+item.__config__.formId" @input="setValue"
						@clickIcon='clickIcon' @clickFun="onChildClick" @collapse-change="onChildCollapseChange"
						@tab-change='onChildTabChange' />
				</template>
			</u-collapse-item>
		</u-collapse>
		<!-- #endif -->
	</view>
	<view v-else-if="config.kingcmaioaKey==='table'">
		<child-table v-if="config.isVisibility" v-model="value" :config="item" :ref="item.__vModel__"
			:formData='formData' @input="setValue" />
	</view>
	<u-form-item v-else-if="config.kingcmaioaKey=='popupSelect' || config.kingcmaioaKey=='relationForm'" :label=" realLabel"
		class="popup-select" :prop="item.__vModel__" :required="config.required" :label-width="labelWidth"
		:left-icon="leftIcon" :left-icon-style="{'color':'#a8aaaf'}" @clickIcon="clickIcon(item)">
		<!-- 弹窗选择 -->
		<KingcmaioaPopupSelect v-if="config.kingcmaioaKey=='popupSelect'" v-model="value" :placeholder="item.placeholder"
			:disabled="item.disabled" :interfaceId="item.interfaceId" :formData="formData"
			:templateJson="item.templateJson" :columnOptions="item.columnOptions" :extraOptions="item.extraOptions"
			:relationField="item.relationField" :propsValue="item.propsValue" :hasPage="item.hasPage"
			:pageSize="item.pageSize"
			:vModel="config.tableName ? item.__vModel__ + '_kingcmaioaTable_' + config.tableName + (config.isSubTable ? '0' : '1') : config.__vModel__"
			:popupTitle="item.popupTitle" @change="onChange" />
		<!-- 关联表单 -->
		<KingcmaioaRelationForm v-if="config.kingcmaioaKey=='relationForm'" v-model="value" :placeholder="item.placeholder"
			:disabled="item.disabled" :modelId="item.modelId" :columnOptions="item.columnOptions"
			:extraOptions="item.extraOptions" :relationField="item.relationField" :hasPage="item.hasPage"
			:pageSize="item.pageSize" :queryType="item.queryType"
			:vModel="config.tableName ? item.__vModel__ + '_kingcmaioaTable_' + config.tableName + (config.isSubTable ? '0' : '1') : item.__vModel__"
			:popupTitle="item.popupTitle" @change="onChange" :propsValue="item.propsValue" />
	</u-form-item>
	<u-form-item v-else :label=" realLabel" :prop="item.__vModel__" :required="config.required"
		:label-width="labelWidth" :left-icon="leftIcon" :left-icon-style="{'color':'#a8aaaf'}"
		@clickIcon="clickIcon(item)">
		<!--OCR识别-->
		<KingcmaioaOcr v-if="ocrDataList.includes(config.kingcmaioaKey)" v-model="value" @change="onChange"
			:ocrType="config.kingcmaioaKey" :align="item.align" :disabled="item.disabled" />
		<KingcmaioaInput v-if="config.kingcmaioaKey=='input'" v-model="value" :showPassword="item.showPassword"
			:placeholder="item.placeholder" :maxlength="item.maxlength" :showCount="item.showCount"
			:disabled="item.disabled" :clearable='item.clearable' :useScan="item.useScan"
			:addonBefore="item.addonBefore" :addonAfter="item.addonAfter" @change="onChange" @blur="onBlur" />
		<KingcmaioaTextarea v-if="config.kingcmaioaKey=='textarea'" v-model="value" :placeholder="item.placeholder"
			:maxlength="item.maxlength" :showCount="item.showCount" :disabled="item.disabled"
			:clearable='item.clearable' @change="onChange" @blur="onBlur" />
		<!--数字输入步进器-->
		<KingcmaioaInputNumber v-if="config.kingcmaioaKey=='inputNumber'" v-model="value" :step='item.step'
			:max='item.max||999999999999999' :min='item.min||-999999999999999' :disabled="item.disabled"
			:placeholder="item.placeholder" :isAmountChinese="item.isAmountChinese" :thousands="item.thousands"
			:addonAfter="item.addonAfter" :addonBefore="item.addonBefore" :controls="item.controls"
			:precision="item.precision" @change="onChange" @blur="onBlur" />
		<!-- 开关-->
		<KingcmaioaSwitch v-if="config.kingcmaioaKey=='switch'" v-model="value" :disabled="item.disabled" @change="onChange" />
		<!-- 单选框组 -->
		<KingcmaioaRadio v-if="config.kingcmaioaKey=='radio'" v-model="value" :options="item.options" :props="item.props"
			:disabled="item.disabled" :direction='item.direction' @change="onChange" />
		<!-- 多选框组 -->
		<KingcmaioaCheckbox v-if="config.kingcmaioaKey=='checkbox'" v-model="value" :options="item.options" :props="item.props"
			:disabled="item.disabled" :direction='item.direction' @change="onChange" />
		<!-- 下拉选择 -->
		<KingcmaioaSelect v-if="config.kingcmaioaKey=='select'" v-model="value" :placeholder="item.placeholder"
			:options="item.options" :props="item.props" :multiple="item.multiple" :disabled="item.disabled"
			@change="onChange" :filterable="item.filterable" />
		<!-- 级联选择 -->
		<KingcmaioaCascader v-if="config.kingcmaioaKey=='cascader'" v-model="value" :placeholder="item.placeholder"
			:options="item.options" :props="item.props" :disabled="item.disabled" :multiple="item.multiple"
			:filterable='item.filterable' :clearable='item.clearable' :showAllLevels="item.showAllLevels"
			@change="onChange" />
		<KingcmaioaDatePicker v-if="config.kingcmaioaKey=='datePicker'" v-model="value" :placeholder="item.placeholder"
			:disabled="item.disabled" :format="item.format" :startTime="item.startTime" :endTime='item.endTime'
			@change="onChange" />
		<KingcmaioaTimePicker v-if="config.kingcmaioaKey=='timePicker'" v-model="value" :placeholder="item.placeholder"
			:disabled="item.disabled" :format="item.format" :startTime="item.startTime" :endTime='item.endTime'
			@change="onChange" />
		<!-- #ifndef APP-HARMONY || MP-ALIPAY -->
		<KingcmaioaUploadFile v-if="config.kingcmaioaKey=='uploadFile'" v-model="value" :disabled="item.disabled"
			:limit="item.limit" :sizeUnit="item.sizeUnit" :fileSize="item.fileSize" :pathType="item.pathType"
			:isAccount="item.isAccount" :folder="item.folder" :accept="item.accept" :tipText="item.tipText"
			:showDownloadAll="true" @change="onChange" :sortRule="item.sortRule" :timeFormat="item.timeFormat"
			:buttonText='item.buttonText' />
		<!-- #endif -->
		<!-- #ifdef APP-HARMONY -->
		<KingcmaioaUploadFileH v-if="config.kingcmaioaKey=='uploadFile'" v-model="value" :disabled="item.disabled"
			:limit="item.limit" :sizeUnit="item.sizeUnit" :fileSize="item.fileSize" :pathType="item.pathType"
			:isAccount="item.isAccount" :folder="item.folder" :accept="item.accept" :tipText="item.tipText"
			@change="onChange" :sortRule="item.sortRule" :timeFormat="item.timeFormat" :buttonText='item.buttonText' />
		<!-- #endif -->
		<!-- 图片上传 -->
		<KingcmaioaUploadImg v-if="config.kingcmaioaKey=='uploadImg'" v-model="value" :disabled="item.disabled" :limit="item.limit"
			:sizeUnit="item.sizeUnit" :fileSize="item.fileSize" :pathType="item.pathType" :isAccount="item.isAccount"
			:folder="item.folder" :tipText="item.tipText" @change="onChange" :sortRule="item.sortRule"
			:timeFormat="item.timeFormat" :buttonText='item.buttonText' />
		<!-- 颜色选择 -->
		<!-- #ifndef MP-ALIPAY -->
		<KingcmaioaColorPicker v-if="config.kingcmaioaKey=='colorPicker'" v-model="value" :colorFormat="item.colorFormat"
			:disabled="item.disabled" @change="onChange" />
		<!-- #endif -->
		<KingcmaioaRate v-if="config.kingcmaioaKey=='rate'" v-model="value" :max="item.count" :allowHalf="item.allowHalf"
			:disabled="item.disabled" @change="onChange" />
		<KingcmaioaSlider
			v-if="config.kingcmaioaKey=='slider'"
			v-model="value"
			:step="item.step"
			:min="item.min"
			:max="item.max"
			:activeColor="item.activeColor"
			:trackColor="item.trackColor"
			:textColor="item.textColor"
			:showPercent="item.showPercent !== false"
			:barHeight="item.barHeight"
			:disabled="item.disabled"
			@change="onChange" />
		<!-- #ifndef MP-ALIPAY -->
		<KingcmaioaBarcode v-if="config.kingcmaioaKey=='barcode'" :staticText="item.staticText" :width="item.width"
			:height="item.height" :format="item.format" :dataType="item.dataType" :lineColor="item.lineColor"
			:background="item.background" :relationField="item.relationField" :formData="formData" />
		<KingcmaioaQrcode v-if="config.kingcmaioaKey=='qrcode'" :staticText="item.staticText" :width="item.width"
			:dataType="item.dataType" :colorDark="item.colorDark" :colorLight="item.colorLight"
			:relationField="item.relationField" :formData="formData" />
		<!-- #endif -->
		<KingcmaioaOrganizeSelect v-if="config.kingcmaioaKey=='organizeSelect'" v-model="value" :multiple="item.multiple"
			:placeholder="item.placeholder" :disabled="item.disabled" :ableIds="item.ableIds"
			:selectType="item.selectType" @change="onChange" />
		<KingcmaioaPosSelect v-if="config.kingcmaioaKey=='posSelect'" v-model="value" :multiple="item.multiple"
			:placeholder="item.placeholder" :disabled="item.disabled" :ableIds="item.ableIds"
			:selectType="item.selectType" @change="onChange" />
		<KingcmaioaUserSelect v-if="config.kingcmaioaKey=='userSelect'" v-model="value" :multiple="item.multiple"
			:placeholder="item.placeholder" :disabled="item.disabled" :selectType="item.selectType"
			:ableIds="item.ableIds" :clearable="item.clearable" :ableRelationIds="item.ableRelationIds"
			@change="onChange" />
		<KingcmaioaUsersSelect v-if="config.kingcmaioaKey=='usersSelect'" v-model="value" :placeholder="item.placeholder"
			:disabled="item.disabled" :clearable="item.clearable" @change="onChange" />
		<KingcmaioaRoleSelect v-if="config.kingcmaioaKey=='roleSelect'" v-model="value" :vModel='item.__vModel__'
			:multiple="item.multiple" :disabled="item.disabled" :placeholder="item.placeholder" :ableIds="item.ableIds"
			:selectType="item.selectType" @change="onChange" />
		<KingcmaioaGroupSelect v-if="config.kingcmaioaKey=='groupSelect'" v-model="value" :vModel='item.__vModel__'
			:multiple="item.multiple" :disabled="item.disabled" :ableIds="item.ableIds" :selectType="item.selectType"
			:placeholder="item.placeholder" @change="onChange" />
		<!-- 下拉树形 -->
		<KingcmaioaTreeSelect v-if="config.kingcmaioaKey=='treeSelect'" v-model="value" :options="item.options" :props="item.props"
			:multiple="item.multiple" :placeholder="item.placeholder" :disabled="item.disabled"
			:filterable="item.filterable" @change="onChange" />
		<KingcmaioaAutoComplete v-if="config.kingcmaioaKey=='autoComplete'" v-model="value" :disabled="item.disabled"
			:interfaceName="item.interfaceName" :placeholder="item.placeholder" :interfaceId="item.interfaceId"
			:total="item.total" :templateJson="item.templateJson" :formData='formData'
			:relationField="item.relationField" :propsValue="item.propsValue" :clearable='item.clearable'
			@change="onChange" @blur="onBlur" />
		<KingcmaioaAreaSelect v-if="config.kingcmaioaKey=='areaSelect'" v-model="value" :placeholder="item.placeholder"
			:level="item.level" :disabled="item.disabled" :multiple="item.multiple" @change="onChange" />
		<KingcmaioaRelationFormAttr v-if="config.kingcmaioaKey=='relationFormAttr'" v-model="value" :showField="item.showField"
			:relationField="item.relationField" :isStorage='item.isStorage' @change="onChange" />
		<!-- 下拉表格 -->
		<KingcmaioaPopupSelect v-if="config.kingcmaioaKey=='popupTableSelect'" v-model="value" :placeholder="item.placeholder"
			:disabled="item.disabled" :interfaceId="item.interfaceId" :formData="formData"
			:templateJson="item.templateJson" :columnOptions="item.columnOptions" :relationField="item.relationField"
			:propsValue="item.propsValue" :hasPage="item.hasPage" :pageSize="item.pageSize"
			:vModel="config.tableName ? item.__vModel__ + '_kingcmaioaTable_' + config.tableName + (config.isSubTable ? '0' : '1') : config.__vModel__"
			:popupTitle="item.popupTitle" :multiple="item.multiple" @change="onChange" />
		<KingcmaioaPopupAttr v-if="config.kingcmaioaKey=='popupAttr'" v-model="value" :showField="item.showField"
			:relationField="item.relationField" :isStorage='item.isStorage' @change="onChange" />
		<!-- 计算公式 -->
		<KingcmaioaCalculate v-if="config.kingcmaioaKey=='calculate'" v-model="value" :expression='item.expression'
			:vModel='item.__vModel__' :config='item.__config__' :formData='formData' :precision="item.precision"
			:isAmountChinese="item.isAmountChinese" :thousands="item.thousands" :roundType="item.roundType"
			:dateCalConfig="item.dateCalConfig" :type="item.type" />
		<!-- 日期计算公式 -->
		<KingcmaioaDateCalculate v-if="config.kingcmaioaKey=='dateCalculate'" v-model="value" :expression='item.expression'
			:vModel='item.__vModel__' :config='item.__config__' :formData='formData'
			:startRelationField="item.startRelationField" :startTimeValue="item.startTimeValue"
			:startTimeType="item.startTimeType" :format="item.format" />
		<!-- 签名 -->
		<!-- #ifndef MP-ALIPAY -->
		<KingcmaioaSign v-if="config.kingcmaioaKey=='sign'" v-model="value" :disabled="item.disabled" :fieldKey="item.__vModel__"
			@change="onChange" :isInvoke="item.isInvoke" />
		<!-- #endif -->
		<!-- 签章 -->
		<KingcmaioaSignature v-if="config.kingcmaioaKey=='signature'" v-model="value" :disabled="item.disabled" @change="onChange"
			:ableIds="item.ableIds" />
		<KingcmaioaLocation v-if="config.kingcmaioaKey=='location'" v-model="value" :autoLocation="item.autoLocation"
			:adjustmentScope="item.adjustmentScope" :enableLocationScope="item.enableLocationScope"
			:enableDesktopLocation="item.enableDesktopLocation" :locationScope="item.locationScope"
			:disabled="item.disabled" :clearable='item.clearable' @change="onChange" />
		<KingcmaioaOpenData v-if="isSystem" v-model="value" :type="item.type" :showLevel="item.showLevel" />
		<KingcmaioaInput v-if="config.kingcmaioaKey==='modifyUser'||config.kingcmaioaKey==='modifyTime'" v-model="value"
			placeholder="系统自动生成" disabled />
		<KingcmaioaLink v-if="config.kingcmaioaKey=='link'" :content="item.content" :href="item.href" :target='item.target'
			:textStyle="item.textStyle" @click="onClick" />
		<!-- 富文本 -->
		<!-- #ifndef MP-ALIPAY -->
		<KingcmaioaEditor v-if="config.kingcmaioaKey=='editor'" v-model="value" :disabled="item.disabled"
			:placeholder="item.placeholder" />
		<!-- #endif -->
		<KingcmaioaButton v-if="config.kingcmaioaKey=='button'" :buttonText="item.buttonText" :align="item.align" :type="item.type"
			:disabled="item.disabled" @click="onClick($event)" />
		<KingcmaioaAlert v-if="config.kingcmaioaKey=='alert'" :type="item.type" :title="item.title" :tagIcon='item.tagIcon'
			:showIcon="item.showIcon" :closable="item.closable" :description="item.description"
			:closeText="item.closeText" />
		<!--end  labelwidth=0-->
	</u-form-item>
</template>

<script>
	import {
		ocrList
	} from '@/utils/ocrMap.js';
	import childTable from './childTable.vue'
	// #ifdef MP
	import Item from './Item.vue' //兼容小程序
	// #endif
	const systemList = ['createUser', 'createTime', 'currOrganize', 'currPosition', 'billRule']
	const specialList = ['link', 'editor', 'button', 'alert']
	export default {
		name: 'Item',
		inject: ["parameter"],
		emits: ['input', 'clickIcon', 'clickFun', 'collapseChange', 'tab-change', 'onCollapseChange'],
		components: {
			childTable,
			// #ifdef MP
			Item
			// #endif
		},
		data() {
			return {
				value: undefined,
				tabCurrent: 0,
				stepCurrent: 0,
				tabKey: +new Date(),
				extraObj: {}
			}
		},
		props: {
			itemData: {
				type: Object,
				required: true
			},
			formConf: {
				type: Object,
				required: true
			},
			formData: {
				type: Object,
				required: true
			},
		},
		computed: {
			ocrDataList() {
				return ocrList
			},
			item() {
				const item = uni.$u.deepClone(this.itemData)
				this.initI18n(item)
				return item
			},
			config() {
				return this.item.__config__
			},
			isSystem() {
				return systemList.indexOf(this.config.kingcmaioaKey) > -1
			},
			labelWidth() {
				if (specialList.indexOf(this.config.kingcmaioaKey) > -1) return 0
				return this.config.labelWidth ? this.config.labelWidth * 1.5 : undefined
			},
			label() {
				return this.config.showLabel && specialList.indexOf(this.config.kingcmaioaKey) < 0 ? this.config.label : ''
			},
			realLabel() {
				return this.label ? (this.label + (this.formConf.labelSuffix || '')) : ''
			},
			leftIcon() {
				return this.config.tipLabel && this.label && this.config.showLabel ? "question-circle-fill" : ""
			}
		},
		watch: {
			value(val) {
				this.item.__config__.defaultValue = val
				this.$emit('input', this.item)
			}
		},
		created() {
			this.initData()
		},
		mounted() {
			if (this.config.kingcmaioaKey === 'collapse') {
				uni.$on('initCollapse', () => {
					this.$refs.collapseRef && this.$refs.collapseRef.init()
				})
				this.$nextTick(() => {
					this.getCollapseQueryRect()
				})
			}
		},
		methods: {
			getCollapseQueryRect() {
				setTimeout(() => {
					try {
						const keys = Object.keys(this.$refs || {}).filter(k => k.startsWith(
							'collapseItemRef_'))
						if (!keys.length) return
						const refs = keys.map(k => this.$refs[k]).filter(Boolean)[0]
						Promise.all(refs.map(r => {
							try {
								return (r && typeof r.queryRect === 'function') ? r
									.queryRect() :
									Promise.resolve(null)
							} catch (e) {
								return Promise.resolve(null)
							}
						})).catch(() => {})
					} catch (e) {}
				}, 100)
			},
			initI18n(item) {
				const config = item.__config__
				if (item.placeholderI18nCode) item.placeholder = this.$t(item.placeholderI18nCode);
				if (config.tipLabelI18nCode) config.tipLabel = this.$t(config.tipLabelI18nCode)
				if (item.__config__.label && item.__config__.labelI18nCode) item.__config__.label = this.$t(item
					.__config__
					.labelI18nCode);
				if (item.__config__.tipLabel && item.__config__.tipLabelI18nCode) item.__config__.tipLabel = this
					.$t(item
						.__config__.tipLabelI18nCode);
				if (['groupTitle', 'divider', 'link', 'text'].includes(config.kingcmaioaKey)) {
					if (item.contentI18nCode) item.content = this.$t(item.contentI18nCode);
					if (item.helpMessageI18nCode) item.helpMessage = this.$t(item.helpMessageI18nCode);
				}
				if (config.kingcmaioaKey === 'button' && item.buttonTextI18nCode) item.buttonText = this.$t(item
					.buttonTextI18nCode);
				if (config.kingcmaioaKey === 'alert') {
					if (item.titleI18nCode) item.title = this.$t(item.titleI18nCode);
					if (item.descriptionI18nCode) item.description = this.$t(item.descriptionI18nCode);
					if (item.closeTextI18nCode) item.closeText = this.$t(item.closeTextI18nCode);
				}
				if (config.kingcmaioaKey === 'card') {
					if (item.headerI18nCode) item.header = this.$t(item.headerI18nCode);
				}
				if (['tab', 'collapse', 'steps'].includes(config.kingcmaioaKey)) {
					if (config.children && config.children.length) {
						for (let i = 0; i < config.children.length; i++) {
							if (config.children[i].titleI18nCode) config.children[i].title =
								this.$t(config.children[i].titleI18nCode);
						}
					}
					if (item.headerI18nCode) item.header = this.$t(item.headerI18nCode);
				}
				if (config.kingcmaioaKey === 'table') {
					if (config.children && config.children.length) {
						for (let i = 0; i < config.children.length; i++) {
							this.initI18n(config.children[i])
						}
					}
				}
			},
			onStepChange(index, item) {
				if (this.stepCurrent === index) return
				item.__config__.active = index
				this.stepCurrent = index
				this.$nextTick(() => {
					uni.$emit('updateCode')
					uni.$emit('initCollapse')
				})
			},
			initData() {
				if (this.config.kingcmaioaKey === 'steps') this.stepCurrent = this.config.active
				if (this.config.kingcmaioaKey != 'tab') return this.value = this.config.defaultValue
				for (var i = 0; i < this.config.children.length; i++) {
					if (this.config.active == this.config.children[i].name) {
						this.tabCurrent = i
						break
					}
				}
			},
			onBlur(val) {
				this.setScriptFunc(val, this.item, 'blur')
			},
			onChange(val, data) {
				const kingcmaioaKey = this.item.__config__.kingcmaioaKey
				this.extraObj = data
				this.$nextTick(() => {
					this.setScriptFunc(data || val, this.item)
				})
				if (['popupSelect', 'relationForm'].includes(kingcmaioaKey)) {
					this.setTransferFormData(data || val, this.item.__config__, kingcmaioaKey)
				}
				if (this.ocrDataList.includes(kingcmaioaKey)) {
					this.parameter.handleOcrChange(data, this.item.__config__);
				}
				this.$nextTick(() => {
					uni.$emit('subChange', this.item, data || val)
				})
			},
			setScriptFunc(val, data, type = 'change') {
				if (data && data.on && data.on[type]) {
					const func = this.kingcmaioa.getScriptFunc(data.on[type]);
					if (!func) return
					func.call(this, {
						data: val,
						...this.parameter
					})
				}
			},
			setTransferFormData(data, config, kingcmaioaKey) {
				if (!config.transferList.length) return;
				for (let index = 0; index < config.transferList.length; index++) {
					const element = config.transferList[index];
					this.parameter.setFormData(element.sourceValue, data[element.targetField]);
				}
			},
			onTabChange(index) {
				if (this.tabCurrent === index) return
				this.tabCurrent = index;
				const id = this.item.__config__.children[index].name
				this.$emit('tab-change', this.item, id)
				this.$nextTick(() => {
					uni.$emit('updateCode')
					uni.$emit('initCollapse')
				})
			},
			onChildTabChange(item, id) {
				this.$emit('tab-change', item, id)
			},
			onCollapseChange(data) {
				this.$emit('collapse-change', this.item, data)
				this.$nextTick(() => {
					uni.$emit('initCollapse')
				})
			},
			onChildCollapseChange(item, id) {
				this.$emit('collapse-change', item, id)
			},
			setValue(item, data) {
				this.$emit('input', item, data)
			},
			onClick(e) {
				this.$emit('clickFun', this.item, e || '')
			},
			onChildClick(e, item) {
				this.$emit('clickFun', item, e || '')
			},
			clickIcon(e) {
				this.$emit('clickIcon', e)
			}
		}
	}
</script>
<style lang="scss" scoped>
	.form-item-box {
		padding: 0 20rpx;
	}

	.popup-select {
		::v-deep .u-form-item--left {
			align-items: flex-start !important;
		}
	}
</style>

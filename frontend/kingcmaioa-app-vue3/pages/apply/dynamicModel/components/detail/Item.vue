<template>
	<view :class="{'item-card':config.kingcmaioaKey==='card'}"
		v-if="!config.noShow && (!config.visibility || (Array.isArray(config.visibility) && config.visibility.includes('app')))">
		<template v-if="config.layout==='colFormItem'">
			<KingcmaioaText v-if="config.kingcmaioaKey=='text'" :content="item.content" :textStyle="item.textStyle" />
			<KingcmaioaDivider v-else-if="config.kingcmaioaKey==='divider'" :content="item.content" />
			<KingcmaioaGroupTitle v-else-if="config.kingcmaioaKey=='groupTitle'" :content="item.content"
				:content-position="item.contentPosition" :helpMessage="item.helpMessage" @groupIcon="clickIcon(item)" />
			<u-form-item v-else-if="config.kingcmaioaKey==='popupSelect' || config.kingcmaioaKey==='relationForm'"
				:label="realLabel" :prop="item.__vModel__" class="popup-select" :label-width="labelWidth"
				:left-icon="leftIcon" :left-icon-style="{'color':'#a8aaaf'}" @clickIcon="clickIcon(item)">
				<view class="detail-text-box" v-if="config.kingcmaioaKey==='popupSelect'">
					<view class="kingcmaioa-detail-text">
						{{formData[item.__vModel__]}}
					</view>
					<DisplayList v-if="Object.keys(extraObj).length" :extraObj="extraObj"
						:extraOptions="item.extraOptions">
					</DisplayList>
				</view>
				<view class="detail-text-box" @click.native="toDetail(item)" v-if="config.kingcmaioaKey==='relationForm'">
					<view class="kingcmaioa-detail-text" style="color:rgb(41, 121, 255)">
						{{formData[item.__vModel__]}}
					</view>
					<DisplayList v-if="Object.keys(extraObj).length" :extraObj="extraObj"
						:extraOptions="item.extraOptions">
					</DisplayList>
				</view>
			</u-form-item>
			<u-form-item v-else :label="realLabel" :prop="item.__vModel__" :label-width="labelWidth"
				:left-icon="leftIcon" :left-icon-style="{'color':'#a8aaaf'}" @clickIcon="clickIcon(item)">
				<KingcmaioaUploadImg v-if="config.kingcmaioaKey==='uploadImg'" v-model="config.defaultValue" detailed />
				<view v-else-if="config.kingcmaioaKey=='uploadFile'" class="kingcmaioa-detail-text">
					<!-- #ifndef APP-HARMONY || MP-ALIPAY -->
					<KingcmaioaUploadFile v-model="config.defaultValue" detailed :showDownloadAll="true" />
					<!-- #endif -->
				</view>
				<view v-else-if="config.kingcmaioaKey=='colorPicker'">
					<!-- #ifndef APP-HARMONY || MP-ALIPAY -->
					<KingcmaioaColorPicker v-model="config.defaultValue" :colorFormat="item.colorFormat" disabled />
					<!-- #endif -->
				</view>
				<view v-else-if="config.kingcmaioaKey=='editor'">
					<!-- #ifndef APP-HARMONY || MP-ALIPAY -->
					<KingcmaioaEditor v-model="config.defaultValue" detailed />
					<!-- #endif -->
				</view>
				<view v-else-if="config.kingcmaioaKey=='barcode'">
					<!-- #ifndef APP-HARMONY || MP-ALIPAY -->
					<KingcmaioaBarcode :staticText="item.staticText" :width="item.width" :height="item.height"
						:format="item.format" :dataType="item.dataType" :lineColor="item.lineColor"
						:background="item.background" :relationField="item.relationField+'_id'" :formData="formData" />
					<!-- #endif -->
				</view>
				<view v-else-if="config.kingcmaioaKey=='qrcode'">
					<!-- #ifndef APP-HARMONY || MP-ALIPAY -->
					<KingcmaioaQrcode :staticText="item.staticText" :width="item.width" :dataType="item.dataType"
						:colorDark="item.colorDark" :colorLight="item.colorLight"
						:relationField="item.relationField+'_id'" :formData="formData" />
					<!-- #endif -->
				</view>
				<KingcmaioaRate v-else-if="config.kingcmaioaKey==='rate'" v-model="config.defaultValue" :max="item.count"
					:allowHalf="item.allowHalf" disabled />
				<KingcmaioaInputNumber v-else-if="config.kingcmaioaKey=='inputNumber'" v-model="config.defaultValue"
					:step='item.step' :max='item.max||999999999999999' :min='item.min||-999999999999999'
					:disabled="item.disabled" :placeholder="item.placeholder" :isAmountChinese="item.isAmountChinese"
					:thousands="item.thousands" :addonAfter="item.addonAfter" :addonBefore="item.addonBefore"
					:controls="item.controls" :precision="item.precision" detailed />
				<KingcmaioaCalculate v-else-if="config.kingcmaioaKey==='calculate'" :expression='item.expression'
					:vModel='item.__vModel__' :config='config' :formData='formData' v-model="config.defaultValue"
					:precision="item.precision" :isAmountChinese="item.isAmountChinese" :thousands="item.thousands"
					:roundType="item.roundType" :dateCalConfig="getDateCalConfig(item.dateCalConfig)"
					:type="item.type" />
				<KingcmaioaDateCalculate v-else-if="config.kingcmaioaKey==='dateCalculate'" :expression='item.expression'
					:formData='formData' v-model="config.defaultValue"
					:startRelationField="item.startRelationField+'_kingcmaioaId'" :startTimeType="item.startTimeType"
					:startTimeValue="item.startTimeValue" :format="item.format" />
				<KingcmaioaLink v-else-if="config.kingcmaioaKey=='link'" :content="item.content" :href="item.href"
					:target='item.target' :textStyle="item.textStyle" />
				<KingcmaioaAlert v-else-if="config.kingcmaioaKey=='alert'" :type="item.type" :title="item.title"
					:tagIcon='item.tagIcon' :showIcon="item.showIcon" :closable="item.closable"
					:description="item.description" :closeText="item.closeText" />
				<KingcmaioaButton v-else-if="config.kingcmaioaKey=='button'" :buttonText="item.buttonText" :align="item.align"
					:type="item.type" :disabled="item.disabled" />
				<KingcmaioaSlider
					v-else-if="config.kingcmaioaKey=='slider'"
					v-model="config.defaultValue"
					:step="item.step"
					:min="item.min||0"
					:max="item.max||100"
					:activeColor="item.activeColor"
					:trackColor="item.trackColor"
					:textColor="item.textColor"
					:showPercent="item.showPercent !== false"
					:barHeight="item.barHeight"
					disabled />
				<KingcmaioaOcr v-else-if="ocrDataList.includes(config.kingcmaioaKey)" v-model="config.defaultValue" detailed
					disabled showOverflow :useMask="config.useMask" :maskConfig="config.maskConfig" align='right' />
				<view v-else-if="config.kingcmaioaKey=='sign'" class="kingcmaioa-detail-text">
					<!-- #ifndef APP-HARMONY || MP-ALIPAY -->
					<KingcmaioaSign v-model="config.defaultValue" detailed />
					<!-- #endif -->
				</view>
				<KingcmaioaSignature v-else-if="config.kingcmaioaKey=='signature'" v-model="config.defaultValue" detailed />
				<KingcmaioaLocation v-else-if="config.kingcmaioaKey=='location'" v-model="config.defaultValue"
					:enableLocationScope="item.enableLocationScope" detailed />
				<KingcmaioaCarousel v-else-if="config.kingcmaioaKey==='carousel'" :height="item.height" :interval="item.interval"
					:indicatorPosition="item.indicatorPosition" :imageFillStyle="item.imageFillStyle"
					:arrow="item.arrow" :direction="item.direction" :autoplay="item.autoplay" :imgList="item.imgList">
				</KingcmaioaCarousel>

				<!--end  labelwidth=0-->
				<template v-else>
					<KingcmaioaInput v-if="config.kingcmaioaKey=='input'" v-model="config.defaultValue" detailed
						:useMask="item.useMask" :maskConfig="item.maskConfig" :addonBefore="item.addonBefore"
						:addonAfter="item.addonAfter" />
					<view class="kingcmaioa-detail-text" v-else>{{ getValue(item) }}</view>
				</template>
			</u-form-item>
		</template>
		<template v-else>
			<view class="kingcmaioa-card" v-if="config.kingcmaioaKey==='card'||config.kingcmaioaKey==='row'">
				<view class="kingcmaioa-card-cap u-line-1 u-flex" v-if="item.header" @click="clickIcon(item)">
					{{item.header}}
					<u-icon :name="config.tipLabel? 'question-circle-fill':''" class="u-m-l-10" color="#a0acb7" />
				</view>
				<Item v-for="(child, index) in config.children" :key="config.renderKey+index" :itemData="child"
					:formConf="formConf" :formData="formData" @toDetail="toDetail" @clickIcon='clickIcon' />
			</view>
			<template v-if="config.kingcmaioaKey==='table'">
				<view class="kingcmaioa-table">
					<view class="kingcmaioa-table-title u-line-1" @click="clickIcon(item)">
						{{config.label}}
						<u-icon v-if="config.tipLabel" :name="'question-circle-fill'" class="u-m-l-10"
							color="#a0acb7" />
					</view>
					<view v-for="(column,columnIndex) in config.defaultValue" :key="columnIndex">
						<view class="kingcmaioa-table-item-title">
							<view class="kingcmaioa-table-item-title-num">({{columnIndex+1}})</view>
						</view>
						<view class="form-item-box" v-for="(childItem,cIndex) in config.children" :key="cIndex">
							<u-form-item :label="childItem.__config__.showLabel?childItem.__config__.label:''"
								:label-width="childItem.__config__.labelWidth ? childItem.__config__.labelWidth * 1.5 : undefined"
								@clickIcon="clickIcon(childItem)"
								:left-icon='childItem.__config__.tipLabel &&childItem.__config__.showLabel&& childItem.__config__.label? "question-circle-fill":""'
								:left-icon-style="{'color':'#a0acb7'}"
								v-if="!childItem.__config__.noShow&&(!childItem.__config__.visibility|| (Array.isArray(childItem.__config__.visibility) && childItem.__config__.visibility.includes('app')))">
								<template
									v-if="['relationFormAttr','popupAttr'].includes(childItem.__config__.kingcmaioaKey)">
									<view class="kingcmaioa-detail-text" v-if="!childItem.__vModel__">
										{{ column[childItem.relationField.split('_kingcmaioaTable_')[0]+'_'+childItem.showField] }}
									</view>
									<view class="kingcmaioa-detail-text" v-else>
										{{column[childItem.__vModel__]}}
									</view>
								</template>
								<view v-else-if="childItem.__config__.kingcmaioaKey==='relationForm'" class="kingcmaioa-detail-text"
									style="color:rgb(41, 121, 255)"
									@click.native="toTableDetail(childItem,column[childItem.__vModel__+'_kingcmaioaId'])">
									{{column[childItem.__vModel__]}}
								</view>
								<view v-else-if="childItem.__config__.kingcmaioaKey=='sign'" class="kingcmaioa-detail-text">
									<!-- #ifndef APP-HARMONY || MP-ALIPAY -->
									<KingcmaioaSign v-model="column[childItem.__vModel__]" detailed />
									<!-- #endif -->
								</view>
								<KingcmaioaSignature v-else-if="childItem.__config__.kingcmaioaKey=='signature'"
									v-model="column[childItem.__vModel__]" detailed />
								<KingcmaioaLocation v-else-if="childItem.__config__.kingcmaioaKey=='location'"
									v-model="column[childItem.__vModel__]"
									:enableLocationScope="item.enableLocationScope" detailed />
								<view v-else-if="childItem.__config__.kingcmaioaKey==='uploadFile'" class="kingcmaioa-detail-text">
									<!-- #ifndef APP-HARMONY || MP-ALIPAY -->
									<KingcmaioaUploadFile v-model="column[childItem.__vModel__]" detailed
										:showDownloadAll="true" />
									<!-- #endif -->
								</view>
								<KingcmaioaUploadImg v-else-if="childItem.__config__.kingcmaioaKey==='uploadImg'"
									v-model="column[childItem.__vModel__]" detailed />
								<KingcmaioaInputNumber v-else-if="childItem.__config__.kingcmaioaKey=='inputNumber'"
									v-model="column[childItem.__vModel__]" :step='childItem.step' :max='childItem.max'
									:min='childItem.min' :disabled="childItem.disabled"
									:placeholder="childItem.placeholder" :isAmountChinese="childItem.isAmountChinese"
									:thousands="childItem.thousands" :addonAfter="childItem.addonAfter"
									:addonBefore="childItem.addonBefore" :controls="childItem.controls"
									:precision="childItem.precision" detailed />
								<KingcmaioaCalculate v-else-if="childItem.__config__.kingcmaioaKey==='calculate'"
									:expression='childItem.expression' :vModel='childItem.__vModel__'
									:config='childItem.__config__' :formData='formData' :roundType="childItem.roundType"
									:dateCalConfig="getDateCalConfig(childItem.dateCalConfig)" :type="childItem.type"
									v-model="column[childItem.__vModel__]" :precision="childItem.precision"
									:isAmountChinese="childItem.isAmountChinese" :thousands="childItem.thousands"
									:rowIndex="columnIndex" />
								<KingcmaioaDateCalculate v-else-if="childItem.__config__.kingcmaioaKey==='dateCalculate'"
									:expression='childItem.expression' :vModel='childItem.__vModel__'
									:config='childItem.__config__' :formData='formData'
									v-model="column[childItem.__vModel__]"
									:startRelationField="childItem.startRelationField+'_kingcmaioaId'"
									:startTimeType="childItem.startTimeType" :startTimeValue="childItem.startTimeValue"
									:format="childItem.format" :rowIndex="columnIndex" />
								<KingcmaioaRate v-else-if="childItem.__config__.kingcmaioaKey==='rate'" :max="childItem.count"
									v-model="column[childItem.__vModel__]" :allowHalf="childItem.allowHalf" disabled />
								<KingcmaioaSlider
									v-else-if="childItem.__config__.kingcmaioaKey=='slider'"
									v-model="column[childItem.__vModel__]"
									:step="childItem.step"
									:min="childItem.min||0"
									:max="childItem.max||100"
									:activeColor="childItem.activeColor"
									:trackColor="childItem.trackColor"
									:textColor="childItem.textColor"
									:showPercent="childItem.showPercent !== false"
									:barHeight="childItem.barHeight"
									disabled />
								<template v-else>
									<KingcmaioaInput v-if="childItem.__config__.kingcmaioaKey=='input'"
										v-model="column[childItem.__vModel__]" detailed :useMask="childItem.useMask"
										:maskConfig="childItem.maskConfig" :addonBefore="childItem.addonBefore"
										:addonAfter="childItem.addonAfter" />
									<view class="kingcmaioa-detail-text" v-else>{{column[childItem.__vModel__]}}</view>
								</template>
							</u-form-item>
						</view>
					</view>
					<view class="kingcmaioa-table-item" v-if="item.showSummary && summaryField.length">
						<view class="kingcmaioa-table-item-title u-flex u-row-between">
							<text class="kingcmaioa-table-item-title-num">{{item.__config__.label}}合计</text>
						</view>
						<view class=" u-p-l-20 u-p-r-20 form-item-box">
							<u-form-item v-for="(item,index) in summaryField" :label="item.__config__.label"
								:key="item.__vModel__">
								<u-input input-align='right' v-model="item.value" disabled />
							</u-form-item>
						</view>
					</view>
				</view>
			</template>
			<view v-else-if="config.kingcmaioaKey==='steps'" style="background-color: #fff;padding:15px 0">
				<view class="step-container">
					<u-steps :list="config.children" name="title" :mode="item.simple ? 'dot' :'number'"
						@change="onStepChange($event,item)" :current="stepCurrent">
					</u-steps>
				</view>
				<view v-for="(itemSub,i) in config.children" :key='i'>
					<view v-if="i === stepCurrent">
						<Item v-for="(childItem, childIndex) in itemSub.__config__.children" :key="childIndex"
							:itemData="childItem" :formConf="formConf" :formData="formData" @toDetail="toDetail"
							@clickIcon='clickIcon' />
					</view>
				</view>
			</view>
			<view class="kingcmaioa-tab" v-if="config.kingcmaioaKey==='tab'">
				<u-tabs is-scroll :list="config.children" name="title" v-model="tabCurrent" @change="onTabChange" />
				<view v-for="(pane,i) in config.children" :key='i'>
					<view v-show="i == tabCurrent">
						<Item v-for="(childItem, childIndex) in pane.__config__.children" :key="childIndex"
							:itemData="childItem" :formConf="formConf" :formData="formData" @toDetail="toDetail"
							@clickIcon='clickIcon' />
					</view>
				</view>
			</view>
			<template v-if="config.kingcmaioaKey==='collapse'">
				<u-collapse :head-style="{'padding-left':'20rpx'}" :accordion="item.accordion" ref="collapseRef">
					<u-collapse-item :title="pane.title" v-for="(pane, i) in config.children" :key="i"
						:ref="'collapseItemRef_'+i" :open="config.active && config.active.indexOf(pane.name)>-1">
						<Item v-for="(child, j) in pane.__config__.children" :key="child.__config__.renderKey"
							:itemData="child" :formConf="formConf" :formData="formData" @toDetail="toDetail"
							@clickIcon='clickIcon' />
					</u-collapse-item>
				</u-collapse>
			</template>
		</template>
	</view>
</template>
<script>
	import {
		ocrList
	} from '@/utils/ocrMap.js';
	import {
		getRelationFormDetail,
		getDatasetDataInfoByIds
	} from '@/api/common.js'
	// #ifdef MP
	import Item from './Item.vue' //兼容小程序
	// #endif
	import DisplayList from '@/components/displayList'
	const specialList = ['link', 'editor', 'button', 'alert']
	export default {
		name: 'Item',
		components: {
			// #ifdef MP
			Item,
			// #endif
			DisplayList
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
			getRelationField() {
				const config = this.item.__config__;
				if (!['barcode', 'qrcode'].includes(config.kingcmaioaKey) || this.item.dataType !== 'relation' ||
					!this.item.relationField) return '';
				const list = this.item.relationField.split(',');
				for (let i = 0; i < list.length; i++) {
					list[i] += '_kingcmaioaId';
				}
				return list.join(',');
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
		data() {
			return {
				tabCurrent: 0,
				tableData: [],
				summaryField: [],
				stepCurrent: 0,
				extraObj: {}
			}
		},
		created() {
			this.handleSummary()
			this.handleTab()
		},
		mounted() {
			if (this.config.kingcmaioaKey === 'collapse') {
				this.$refs.collapseRef && this.$refs.collapseRef.init()
			}
			uni.$on('initCollapse', () => {
				this.$refs.collapseRef && this.$refs.collapseRef.init()
			})
			this.getDataChange()
			this.getDatasetDataInfoByIds()
			this.$nextTick(() => {
				this.getCollapseQueryRect()
			})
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
			onStepChange(index, item) {
				if (this.stepCurrent === index) return
				item.__config__.active = index
				this.stepCurrent = index
				this.$nextTick(() => {
					uni.$emit('updateCode')
					uni.$emit('initCollapse')
				})
			},
			initI18n(item) {
				const config = item.__config__
				if (item.placeholderI18nCode) {
					//#ifdef MP-WEIXIN
					item.placeholder = this.$t(item.placeholderI18nCode);
					//#endif
					//#ifndef MP-WEIXIN
					item.placeholder = this.$t(item.placeholderI18nCode, item.placeholder);
					//#endif
				}
				if (item.__config__.label && item.__config__.labelI18nCode) {
					//#ifdef MP-WEIXIN
					item.__config__.label = this.$t(item.__config__.labelI18nCode);
					//#endif
					//#ifndef MP-WEIXIN
					item.__config__.label = this.$t(item.__config__.labelI18nCode, item.__config__.label);
					//#endif
				}
				if (item.__config__.tipLabel && item.__config__.tipLabelI18nCode) {
					//#ifdef MP-WEIXIN
					item.__config__.tipLabel = this.$t(item.__config__.tipLabelI18nCode);
					//#endif
					//#ifndef MP-WEIXIN
					item.__config__.tipLabel = this.$t(item.__config__.tipLabelI18nCode, item.__config__.tipLabel);
					//#endif
				}
				if (['groupTitle', 'divider', 'link', 'text'].includes(config.kingcmaioaKey)) {
					if (item.contentI18nCode) {
						//#ifdef MP-WEIXIN
						item.content = this.$t(item.contentI18nCode);
						//#endif
						//#ifndef MP-WEIXIN
						item.content = this.$t(item.contentI18nCode, item.content);
						//#endif
					}
					if (item.helpMessageI18nCode) {
						//#ifdef MP-WEIXIN
						item.helpMessage = this.$t(item.helpMessageI18nCode);
						//#endif
						//#ifndef MP-WEIXIN
						item.helpMessage = this.$t(item.helpMessageI18nCode, item.helpMessage);
						//#endif
					}
				}
				if (config.kingcmaioaKey === 'button') {
					if (item.buttonTextI18nCode) {
						//#ifdef MP-WEIXIN
						item.buttonText = this.$t(item.buttonTextI18nCode);
						//#endif
						//#ifndef MP-WEIXIN
						item.buttonText = this.$t(item.buttonTextI18nCode.item.buttonText);
						//#endif
					}
				}
				if (config.kingcmaioaKey === 'alert') {
					if (item.titleI18nCode) {
						//#ifdef MP-WEIXIN
						item.title = this.$t(item.titleI18nCode);
						//#endif
						//#ifndef MP-WEIXIN
						item.title = this.$t(item.titleI18nCode, item.title);
						//#endif
					}
					if (item.descriptionI18nCode) {
						//#ifdef MP-WEIXIN
						item.description = this.$t(item.descriptionI18nCode);
						//#endif
						//#ifndef MP-WEIXIN
						item.description = this.$t(item.descriptionI18nCode, item.description);
						//#endif
					}
					if (item.closeTextI18nCode) {
						//#ifdef MP-WEIXIN
						item.closeText = this.$t(item.closeTextI18nCode);
						//#endif
						//#ifndef MP-WEIXIN
						item.closeText = this.$t(item.closeTextI18nCode, item.closeText);
						//#endif
					}
				}
				if (config.kingcmaioaKey === 'card') {
					if (item.headerI18nCode) {
						//#ifdef MP-WEIXIN
						item.header = this.$t(item.headerI18nCode);
						//#endif
						//#ifndef MP-WEIXIN
						item.header = this.$t(item.headerI18nCode, item.header);
						//#endif
					}
				}
				if (['tab', 'collapse', 'steps'].includes(config.kingcmaioaKey)) {
					if (config.children && config.children.length) {
						for (let i = 0; i < config.children.length; i++) {
							if (config.children[i].titleI18nCode) {
								//#ifdef MP-WEIXIN
								config.children[i].title =
									this.$t(config.children[i].titleI18nCode);
								//#endif
								//#ifndef MP-WEIXIN
								config.children[i].title =
									this.$t(config.children[i].titleI18nCode, config.children[i].title);
								//#endif
							}
						}
					}
					if (item.headerI18nCode) {
						//#ifdef MP-WEIXIN
						item.header = this.$t(item.headerI18nCode);
						//#endif
						//#ifndef MP-WEIXIN
						item.header = this.$t(item.headerI18nCode, item.header);
						//#endif
					}
				}
				if (config.kingcmaioaKey === 'table') {
					if (config.children && config.children.length) {
						for (let i = 0; i < config.children.length; i++) {
							this.initI18n(config.children[i])
						}
					}
				}
			},
			handleTab() {
				if (this.config.kingcmaioaKey === 'steps') return this.stepCurrent = this.config.active
				if (this.config.kingcmaioaKey !== 'tab') return
				for (var i = 0; i < this.config.children.length; i++) {
					if (this.config.active == this.config.children[i].name) {
						this.tabCurrent = i
						break
					}
				}
			},
			getDataChange() {
				if (this.config.kingcmaioaKey === 'relationForm' && this.config.defaultValue) {
					let query = {
						id: this.formData[this.item.__vModel__ + '_kingcmaioaId'],
					};
					if (this.item.propsValue) query = {
						...query,
						propsValue: this.item.propsValue
					};
					getRelationFormDetail(this.item.modelId, query).then(res => {
						if ((!res.data || !res.data.data) || res.data.data === "undefined") return
						let data = JSON.parse(res.data?.data)
						this.extraObj = data
					})
				}
			},
			getDatasetDataInfoByIds() {
				if (this.config.kingcmaioaKey === 'popupSelect' && this.config.defaultValue) {
					let query = {
						ids: [this.config.defaultValue],
						interfaceId: this.item.interfaceId,
						propsValue: this.item.propsValue,
						relationField: this.item.relationField,
						paramList: this.getParamList()
					}
					getDatasetDataInfoByIds(this.item.interfaceId, query).then(res => {
						const data = res.data && res.data.length ? res.data[0] : {};
						this.extraObj = data
					})
				}
			},
			getParamList() {
				let templateJson = this.item.templateJson
				if (!this.formData) return templateJson
				for (let i = 0; i < templateJson.length; i++) {
					if (templateJson[i].relationField && templateJson[i].sourceType == 1) {
						if (templateJson[i].relationField.includes('-')) {
							let tableVModel = templateJson[i].relationField.split('-')[0]
							let childVModel = templateJson[i].relationField.split('-')[1]
							templateJson[i].defaultValue = this.formData[tableVModel] && this.formData[tableVModel][this
								.rowIndex
							] && this.formData[tableVModel][this.rowIndex][childVModel] || ''
						} else {
							templateJson[i].defaultValue = this.formData[templateJson[i].relationField] || ''
						}
					}
				}
				return templateJson
			},
			handleSummary() {
				if (this.item.__config__.kingcmaioaKey !== 'table') return
				const val = this.item.__config__.defaultValue
				let summaryField = this.item.summaryField || []
				this.summaryField = []
				this.tableData = this.item.__config__.children || []
				for (let i = 0; i < summaryField.length; i++) {
					for (let o = 0; o < this.tableData.length; o++) {
						const item = this.tableData[o]
						if (this.tableData[o].__vModel__ === summaryField[i] && !item.__config__.noShow) {
							this.summaryField.push({
								value: '',
								...item
							})
						}
					}
				}
				this.$nextTick(() => this.getTableSummaries(val, this.item))
			},
			toThousands(val, column) {
				if (val) {
					let valList = val.toString().split('.')
					let num = Number(valList[0])
					let newVal = column.thousands ? num.toLocaleString() : num
					return valList[1] ? newVal + '.' + valList[1] : newVal
				} else {
					return val
				}
			},
			getTableSummaries(newVal, config) {
				for (let i = 0; i < this.summaryField.length; i++) {
					let val = 0
					for (let j = 0; j < newVal.length; j++) {
						if (newVal[j][this.summaryField[i].__vModel__]) {
							let data = isNaN(newVal[j][this.summaryField[i].__vModel__]) ? 0 :
								Number(newVal[j][this.summaryField[i].__vModel__])
							val += data
						}
					}
					let realVal = val && !Number.isInteger(val) ? Number(val).toFixed(2) : val;
					if (this.summaryField[i].thousands) realVal = Number(realVal).toLocaleString('zh')
					this.summaryField[i].value = realVal
				}
			},
			clickIcon(e) {
				this.$emit('clickIcon', e)
			},
			onTabChange(index) {
				if (this.tabCurrent === index) return
				this.tabCurrent = index;
				this.$emit('tab-change', this.item, index)
				this.$nextTick(() => {
					uni.$emit('initCollapse')
					uni.$emit('updateCode')
				})
			},
			doPreviewImage(current, imageList) {
				const images = imageList.map(item => this.kingcmaioa.getAuthImgUrl(item.url));
				uni.previewImage({
					urls: images,
					current: current,
					success: () => {},
					fail: () => {
						uni.showToast({
							title: '预览图片失败',
							icon: 'none'
						});
					}
				});
			},
			toDetail(item) {
				const data = {
					...item,
					...(item.__config__.kingcmaioaKey === 'relationForm' ? {
						sourceRelationForm: true,
						propsValue: item.propsValue
					} : {})
				};
				this.$emit('toDetail', data)
			},
			toTableDetail(item, value) {
				item.__config__.defaultValue = value
				this.$emit('toDetail', item)
			},
			getValue(item) {
				if (Array.isArray(item.__config__.defaultValue)) {
					if (['timeRange', 'dateRange'].includes(item.__config__.kingcmaioaKey)) {
						return item.__config__.defaultValue.join('')
					}
					return item.__config__.defaultValue.join()
				}
				return item.__config__.defaultValue
			},
			getDateCalConfig(dateCalConfig) {
				return {
					...dateCalConfig,
					startRelationField: dateCalConfig.startRelationField + '_kingcmaioaId',
					endRelationField: dateCalConfig.endRelationField + '_kingcmaioaId'
				}
			}
		}
	}
</script>
<style lang="scss">
	.detail-text-box {
		width: 100%;
	}
</style>

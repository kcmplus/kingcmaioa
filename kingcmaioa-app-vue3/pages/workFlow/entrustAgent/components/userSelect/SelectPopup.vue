<template>
	<u-popup class="kingcmaioa-tree-select-popup" mode="right" v-model="showPopup" width="100%" @close="close">
		<view class="kingcmaioa-tree-select-body">
			<view class="kingcmaioa-tree-select-title">
				<text class="icon-ym icon-ym-report-icon-preview-pagePre backIcon" @tap="close()"></text>
				<view class="title">选择用户</view>
			</view>
			<view class="kingcmaioa-tree-select-search">
				<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72"
					@clear="handleSearch" :show-action="false" @change="handleSearch" bg-color="#f0f2f6" shape="square">
				</u-search>
			</view>
			<view class="kingcmaioa-tree-selected">
				<view class="kingcmaioa-tree-selected-head">
					<view>{{$t('component.kingcmaioa.common.selected')}}({{selectedList.length||0}})</view>
					<view v-if="multiple" class="clear-btn" @click="setCheckAll">
						{{$t('component.kingcmaioa.common.clearAll')}}
					</view>
				</view>
				<view class="kingcmaioa-tree-selected-box">
					<scroll-view scroll-y="true" class="select-list">
						<u-tag closeable @close="delSelect(index)" v-for="(item,index) in selectedList" :key="index"
							:text="item.orgNameTree" class="u-selectTag" />
					</scroll-view>
				</view>
			</view>
			<view class="kingcmaioa-tree-selected-line"></view>
			<view class="kingcmaioa-tree-selected-tabs">
				<view class="tab-item" :class="{'tab-item-active':activeKey==='user'}">
					用户
				</view>
			</view>
			<view class="kingcmaioa-tree-select-tree">
				<scroll-view :scroll-y="true" style="height: 100%" :refresher-enabled="false" :refresher-threshold="100"
					:scroll-with-animation='true' :refresher-triggered="triggered" @scrolltolower="handleScrollToLower">
					<view class="kingcmaioa-selcet-list" v-if="userList.length">
						<view class="kingcmaioa-selcet-cell" v-for="item in userList" :key="item.id"
							@click.stop="handleUserNodeClick(item)">
							<view class="kingcmaioa-selcet-cell-action">
								<lyCheckbox :type="multiple ? 'checkbox' : 'radio'"
									:checked="selectedIds.includes(item.id)" />
							</view>
							<u-avatar class="kingcmaioa-selcet-cell-avatar" :src="kingcmaioa.getAuthImgUrl(item.headIcon)"
								mode="circle" size="44" v-if="activeKey==='user'"></u-avatar>
							<view class="kingcmaioa-selcet-cell-name">
								{{item.orgNameTree}}
							</view>
						</view>
					</view>
					<KingcmaioaEmpty class="h-full" v-else />
				</scroll-view>
			</view>
			<!-- 底部按钮 -->
			<view class="kingcmaioa-tree-select-actions">
				<u-button class="buttom-btn" @click="close()">{{$t('common.cancelText')}}</u-button>
				<u-button class="buttom-btn" type="primary"
					@click.stop="handleConfirm()">{{$t('common.okText')}}</u-button>
			</view>
		</view>
	</u-popup>
</template>
<script>
	import {
		getReceiveUserList
	} from '@/api/common'
	import lyCheckbox from '@/components/ly-tree/components/ly-checkbox.vue';
	import {
		useBaseStore
	} from '@/store/modules/base'
	import kingcmaioa from '@/utils/kingcmaioa'

	export default {
		props: {
			selectedData: {
				type: Array,
				default: () => []
			},
			// 通过双向绑定控制组件的弹出与收起
			modelValue: {
				type: Boolean,
				default: false
			},
			// 弹出的z-index值
			zIndex: {
				type: [String, Number],
				default: 0
			},
			props: {
				type: Object,
				default: () => ({
					label: 'fullName',
					value: 'id',
					icon: 'icon',
					children: 'children',
					isLeaf: 'isLeaf'
				})
			},
			multiple: {
				type: Boolean,
				default: true
			},
			hasSys: {
				type: Boolean,
				default: false
			},
			type: {
				type: [String, Number],
				default: 0
			}
		},
		components: {
			lyCheckbox
		},
		data() {
			return {
				moving: false,
				selectedList: [],
				selectedIds: [],
				keyword: '',
				showPopup: false,
				lazyOptions: [],
				activeKey: 'user',
				hasPage: false,
				pagination: {
					hasPage: 1,
					currentPage: 1,
					pageSize: 20
				},
				triggered: false,
				finish: false,
				list: [],
				userList: [],
				scrollTop: 0,
				currStep: 0,
			};
		},
		watch: {
			// 在select弹起的时候，重新初始化所有数据
			modelValue: {
				handler(val) {
					this.showPopup = val
					this.keyword = ""
					if (val) setTimeout(() => this.init(), 10);
				},
				immediate: true
			},
			selectedList: {
				handler(val) {
					this.selectedIds = val.map((o) => o.id);
					this.$refs.tree && this.$refs.tree.setCheckedKeys(this.selectedIds)
				},
				deep: true
			},
		},
		computed: {
			baseURL() {
				return this.define.baseURL
			},
			uZIndex() {
				// 如果用户有传递z-index值，优先使用
				return this.zIndex ? this.zIndex : this.$u.zIndex.popup;
			},
			realProps() {
				return {
					...defaultProps,
					...this.props
				}
			},
		},
		methods: {
			init() {
				this.hasPage = 0
				this.currStep = 0
				this.activeKey = 'user'
				this.resetQuery()
				this.$nextTick(() => {
					this.triggered = true
				})
				this.selectedList = JSON.parse(JSON.stringify(this.selectedData))
				this.getUserList()
			},
			resetQuery() {
				this.userList = []
				this.finish = false
				this.pagination.currentPage = 1
			},
			handleScroll(e) {
				this.scrollTop = e.detail.scrollTop
			},
			goTop() {
				this.scrollTop = 0
			},
			handleScrollToLower() {
				if (this.finish || this.activeKey !== 'user') return
				this.getUserList()
			},
			getUserList() {
				let data = {
					keyword: this.keyword,
					...this.pagination,
					type: this.type
				}
				getReceiveUserList(data).then(res => {
					const list = (res.data.list || []).map((o) => ({
						...o,
						id: o.id,
						orgNameTree: o.orgNameTree || o.fullName
					}));
					if (list.length < this.pagination.pageSize) this.finish = true;
					this.userList = this.userList.concat(list);
					this.pagination.currentPage++
				})
			},
			handleUserNodeClick(data) {
				const index = this.selectedList.findIndex((o) => o.id === data.id);
				if (index !== -1) return this.selectedList.splice(index, 1);
				this.multiple ? this.selectedList.push(data) : (this.selectedList = [data]);
			},
			delSelect(index) {
				this.selectedList.splice(index, 1);
			},
			setCheckAll() {
				this.selectedIds = []
				this.selectedList = []
			},
			handleConfirm() {
				this.$emit('confirm', this.selectedList, this.selectedIds);
				this.close();
			},
			close() {
				this.$emit('close', false);
			},
			handleSearch(val) {
				this.keyword = val || ""
				this.hasPage = !!val
				this.currStep = val ? 1 : 0
				this.goTop()
				if (this.activeKey != 'user') this.activeKey = 'user'
				this.$nextTick(() => {
					this.resetQuery()
					this.$u.debounce(this.getUserList, 300)
				})
			},
		}
	};
</script>

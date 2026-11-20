<template>
	<u-popup class="kingcmaioa-tree-select-popup" mode="right" v-model="showPopup" width="100%" @close="close">
		<view class="kingcmaioa-tree-select-body">
			<view class="kingcmaioa-tree-select-title">
				<text class="icon-ym icon-ym-report-icon-preview-pagePre backIcon" @tap="close()"></text>
				<view class="title">选择用户</view>
			</view>
			<view class="kingcmaioa-tree-select-search">
				<u-search :placeholder="$t('app.apply.pleaseKeyword')" v-model="keyword" height="72"
					:show-action="false" @change="handleSearch" bg-color="#f0f2f6" shape="square">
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
				<view class="tab-item" :class="{'tab-item-active':activeKey==='user'}" @click="toggloActive('user')">
					用户
				</view>
				<view class="tab-item" :class="{'tab-item-active':activeKey==='position'}"
					@click="toggloActive('position')">
					组织岗位
				</view>
				<view class="tab-item" :class="{'tab-item-active':activeKey==='role'}" @click="toggloActive('role')">
					角色
				</view>
				<view class="tab-item" :class="{'tab-item-active':activeKey==='group'}" @click="toggloActive('group')">
					用户组
				</view>
				<view class="tab-item" :class="{'tab-item-active':activeKey==='system'}" @click="toggloActive('system')"
					v-if="hasSys">
					动态参数
				</view>
			</view>
			<view class="kingcmaioa-tree-selected-breadcrumb" v-if="['user','position'].includes(activeKey)">
				<view class="breadcrumb-item" :class="{'breadcrumb-item-active':!currStep}" @click="handleToFirst()"
					v-if="activeKey==='user'">
					用户组
				</view>
				<view class="breadcrumb-item" :class="{'breadcrumb-item-active':!currStep}" @click="handleToFirst()"
					v-if="activeKey==='position'">
					组织岗位
				</view>
				<view class="icon-ym icon-ym-caret-right breadcrumb-item" v-if="currStep"></view>
				<view class="breadcrumb-item" :class="{'breadcrumb-item-active':currStep}"
					v-if="currStep && activeKey==='user'">
					用户列表
				</view>
				<view class="breadcrumb-item" :class="{'breadcrumb-item-active':currStep}"
					v-if="currStep && activeKey==='position'">
					动态参数
				</view>
			</view>
			<view class="kingcmaioa-tree-select-tree">
				<scroll-view :scroll-y="true" style="height: 100%" :scroll-top="scrollTop" @scroll="handleScroll"
					v-if="(!hasPage && !currStep) && ['user','position'].includes(activeKey)">
					<ly-tree ref="tree" :props="realProps" :node-key="realProps.value" :load="loadNode" lazy
						:tree-data="lazyOptions" show-node-icon :defaultExpandAll='false'
						@node-click="handleTreeNodeClick" :expandOnClickNode="false" :checkOnClickNode="false"
						v-if="activeKey==='position'" />
					<block v-else>
						<view class="kingcmaioa-selcet-list" v-if="list.length">
							<view class="kingcmaioa-selcet-cell" v-for="item in list" :key="item.id"
								@click="handleNodeClick(item)">
								<view class="kingcmaioa-selcet-cell-icon" :class='item.icon'></view>
								<view class="kingcmaioa-selcet-cell-name">
									{{item.fullName}}
								</view>
							</view>
						</view>
						<Empty class="h-full" v-else />
					</block>
				</scroll-view>
				<scroll-view :scroll-y="true" style="height: 100%" :refresher-enabled="false" :refresher-threshold="100"
					:scroll-with-animation='true' :refresher-triggered="triggered" @scrolltolower="handleScrollToLower"
					v-if="hasPage||currStep||!['user','position'].includes(activeKey)">
					<view class="kingcmaioa-selcet-list" v-if="userList.length">
						<view class="kingcmaioa-selcet-cell" v-for="item in userList" :key="item.id"
							@click="handleUserNodeClick(item)">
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
					<Empty class="h-full" v-else />
				</scroll-view>
			</view>
			<!-- 底部按钮 -->
			<view class="kingcmaioa-tree-select-actions">
				<u-button class="buttom-btn" @click="close()">{{$t('common.cancelText')}}</u-button>
				<u-button class="buttom-btn" type="primary" @click="handleConfirm()">{{$t('common.okText')}}</u-button>
			</view>
		</view>
	</u-popup>
</template>
<script>
	import {
		getOrgAndPosSelector,
		getUserSelector,
		getSelectedUserList
	} from '@/api/common'
	import lyCheckbox from '@/components/ly-tree/components/ly-checkbox.vue';
	import Empty from '../Empty/index.vue'
	import {
		useBaseStore
	} from '@/store/modules/base'
	import kingcmaioa from '@/utils/kingcmaioa'

	const baseStore = useBaseStore()
	const defaultProps = {
		label: 'fullName',
		value: 'id',
		icon: 'icon',
		children: 'children'
	}
	const defaultUserQuery = {
		enabledMark: 12,
		groupId: '',
		organizeId: '',
		positionId: '',
		roleId: '',
	};
	const systemFieldList = [{
		fullName: '当前用户',
		id: '@userId',
		orgNameTree: '当前用户'
	}];
	const organizeSubList = [{
			fullName: '当前组织',
			id: '--org',
			orgNameTree: ''
		},
		{
			fullName: '当前组织及子组织',
			id: '--subOrg',
			orgNameTree: '及子组织'
		},
		{
			fullName: '当前组织及子孙组织',
			id: '--progenyOrg',
			orgNameTree: '及子孙组织'
		},
	];
	const positionSubList = [{
			fullName: '当前岗位',
			id: '--pos',
			orgNameTree: ''
		},
		{
			fullName: '当前岗位及子岗位',
			id: '--subPos',
			orgNameTree: '及子岗位'
		},
		{
			fullName: '当前岗位及子孙岗位',
			id: '--progenyPos',
			orgNameTree: '及子孙岗位'
		},
	];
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
		},
		components: {
			lyCheckbox,
			Empty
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
				userQuery: {},
			};
		},
		watch: {
			// 在select弹起的时候，重新初始化所有数据
			modelValue: {
				handler(val) {
					this.showPopup = val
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
			selectedData: {
				handler(val) {
					if (val) setTimeout(() => this.init(), 10);
				},
				deep: true
			}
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
				this.keyword = ""
				this.hasPage = 0
				this.currStep = 0
				this.activeKey = 'user'
				this.resetQuery()
				this.$nextTick(() => {
					this.triggered = true
				})
				this.selectedList = JSON.parse(JSON.stringify(this.selectedData))
				this.getGroupList()

			},
			handleToFirst() {
				if (!this.currStep) return
				this.currStep = 0
				this.hasPage = false
				this.keyword = ''
				this.resetQuery()
			},
			resetQuery() {
				this.userList = []
				this.finish = false
				this.pagination.currentPage = 1
			},
			loadNode(node, resolve) {
				const id = node.key || '0'
				const type = node?.data?.type || 'organize'
				const data = {
					id,
					type
				}
				getOrgAndPosSelector(data).then(res => {
					const list = res.data?.list || []
					resolve(list)
				})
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
					...this.userQuery
				}
				getUserSelector(data).then(res => {
					const list = (res.data.list || []).map((o) => ({
						...o,
						id: `${o.id}--user`,
						orgNameTree: o.orgNameTree || o.fullName
					}));
					if (list.length < this.pagination.pageSize) this.finish = true;
					this.userList = this.userList.concat(list);
					this.pagination.currentPage++
				})
			},
			handleTreeNodeClick(item) {
				const data = item.data
				this.currStep = 1
				this.getSubData(data)
			},
			getSubData(item) {
				const subList = item.type === 'organize' ? organizeSubList : positionSubList;
				const data = [];
				for (const element of subList) {
					data.push({
						...item,
						fullName: element.fullName,
						icon: '',
						id: `${item.id}${element.id}`,
						orgNameTree: item.orgNameTree + element.orgNameTree
					});
				}
				this.userList = data;
			},
			handleNodeClick(data) {
				this.userQuery = {
					...defaultUserQuery,
					'groupId': data.id
				};
				this.currStep = 1
				this.keyword = ''
				this.resetQuery()
				this.getUserList()
			},
			handleUserNodeClick(data) {
				const index = this.selectedList.findIndex((o) => o.id === data.id);
				if (index !== -1) return this.selectedList.splice(index, 1);
				this.multiple ? this.selectedList.push(data) : (this.selectedList = [data]);
			},
			delSelect(index) {
				this.selectedList.splice(index, 1);
				this.selectedIds.splice(index, 1);
			},
			setCheckAll() {
				this.selectedIds = []
				this.selectedList = []
			},
			handleConfirm() {
				if (!this.selectedList.length || !this.selectedIds.length) return this.$u.toast('请选择用户');
				this.$emit('confirm', this.selectedList, this.selectedIds);
				this.close();
			},
			close() {
				this.$emit('close', false);
			},
			toggloActive(key) {
				if (this.activeKey === key) return
				this.currStep = 0
				this.keyword = ''
				this.resetQuery()
				this.$nextTick(async () => {
					this.activeKey = key
					this.goTop()
					if (this.activeKey === 'group') {
						const res = await baseStore.getGroupList()
						this.userList = res.map((o) => ({
							...o,
							id: `${o.id}--group`,
							orgNameTree: o.orgNameTree || o.fullName
						}));
					}
					if (this.activeKey === 'role') {
						const res = await baseStore.getRoleList()
						this.userList = res.map((o) => ({
							...o,
							id: `${o.id}--role`,
							orgNameTree: o.orgNameTree || o.fullName
						}));
						return
					}
					if (this.activeKey === 'system') this.userList = systemFieldList
				})
			},
			async getGroupList() {
				const list = await baseStore.getGroupList()
				this.list = [{
					fullName: '全部用户',
					icon: 'icon-ym icon-ym-generator-group1',
					id: ''
				}, ...list]
			},
			handleSearch(val) {
				this.keyword = val
				this.hasPage = !!val
				this.currStep = val ? 1 : 0
				this.goTop()
				if (this.activeKey != 'user') this.activeKey = 'user'
				this.$nextTick(() => {
					if (this.keyword) {
						this.userQuery = {
							...defaultUserQuery
						};
						this.getGroupList()
						this.resetQuery()
						this.$u.debounce(this.getUserList, 300)
					}
				})
			},
		}
	};
</script>
<style lang="scss">
	/* #ifdef MP-ALIPAY */
	.kingcmaioa-tree-select-actions {
		position: fixed;
		bottom: 0;
	}

	.kingcmaioa-tree-select-body {
		height: 100%;
		display: flex;
		flex-direction: column;

		.kingcmaioa-tree-select-title {
			display: flex;
			align-items: center;
			height: 100rpx;
			padding: 0 16rpx !important;

			.backIcon {
				font-size: 40rpx;
				color: #000;
			}

			.title {
				flex: 1;
				text-align: center;
				padding-right: 40rpx;
				font-size: 32rpx;
			}
		}

		.kingcmaioa-tree-select-search {
			padding: 10px 12px;
		}

		.kingcmaioa-tree-selected {
			width: 100%;
			padding: 0 20rpx 0;

			.kingcmaioa-tree-selected-head {
				width: 100%;
				height: 60rpx;
				display: flex;
				justify-content: space-between;

				.clear-btn {
					color: #2979ff;
				}
			}

			.kingcmaioa-tree-selected-box {
				width: 100%;
				display: flex;
				border-bottom: 1rpx solid #c0c4cc;

				.select-list {
					max-height: 150rpx;
					padding: 10rpx 0px 10rpx;
					justify-content: flex-start;
					flex-wrap: wrap;

					.u-selectTag {
						margin-bottom: 10rpx;
						margin-left: 10rpx;
					}
				}

				.kingcmaioa-tree-selected-list {
					display: flex;
					justify-content: flex-start;
					flex-wrap: wrap;
					padding-top: 10rpx;

					.u-selectTag {
						width: 310rpx;
						border: 1px solid #2194fa;
						background-color: #e8f4fe;
						line-height: 40rpx;
						margin: 10rpx;
						padding-left: 10rpx;
						display: flex;
						align-items: center;
						border-radius: 8rpx;

						&.u-selectTag-flow {
							.kingcmaioa-tree-selected-content {
								width: 100%;
								margin-left: 0;
							}
						}

						.kingcmaioa-tree-selected-content {
							width: 74%;
							margin-left: 10rpx;

							.name-box {
								color: #353535;
								display: flex;

								.name {
									flex: 1;
									white-space: nowrap;
									overflow: hidden;
									text-overflow: ellipsis;
									font-size: 24rpx;
								}

								.close {
									width: 26px;
									padding-right: 8rpx;
									justify-content: flex-end;
									color: #2194fa;
								}
							}

							.organize {
								color: #a0a1a1;
								white-space: nowrap;
								overflow: hidden;
								text-overflow: ellipsis;
								font-size: 20rpx;
							}
						}
					}
				}

				.user-select-list {
					max-height: 240rpx;
					display: flex;
					justify-content: flex-start;
					flex-wrap: wrap;
					padding-top: 10rpx;
				}
			}
		}

		.kingcmaioa-tree-selected-line {
			height: 20rpx;
			background-color: #eaecf0;
			margin-top: 8rpx;
		}

		.kingcmaioa-tree-selected-tabs {
			height: 70rpx;
			padding: 0 20rpx;
			border-bottom: 1rpx solid #e4e4e7;
			display: flex;
			align-items: center;

			.tab-item {
				line-height: 66rpx;
				margin-right: 30rpx;
				border-bottom: 4rpx solid transparent;

				&.tab-item-active {
					z-index: 1;
					color: #2979ff;
					border-bottom: 4rpx solid #2979ff;
				}
			}
		}

		.kingcmaioa-tree-selected-breadcrumb {
			height: 70rpx;
			padding: 0 20rpx;
			background-color: #eaecf0;
			display: flex;
			align-items: center;

			.breadcrumb-item {
				margin-right: 10rpx;

				&.icon-ym {
					font-size: 20rpx;
					margin-right: 10rpx;
					color: #a0a1a1;
				}

				&.breadcrumb-item-active {
					color: #2979ff;
				}
			}
		}

		.kingcmaioa-tree-select-tree {
			flex: 1;
			overflow: auto;

			.ly-tree {
				padding: 0 20rpx 20rpx;
			}

			.list-box {
				height: 100%;

				.list-item {
					display: flex;
					width: 100%;
					padding: 0 10px;
					box-sizing: border-box;

					.radio-label {
						display: flex;
						width: 100%;
					}

					.list-item-content {
						flex: 1;
					}
				}
			}

			.kingcmaioa-selcet-list {
				padding: 0 20rpx;
			}

			.kingcmaioa-selcet-cell {
				height: 70rpx;
				border-bottom: 1rpx solid #e4e4e7;
				display: flex;
				align-items: center;

				.kingcmaioa-selcet-cell-action {
					height: 70rpx;
					display: flex;
					align-items: center;
					position: relative;
					margin-right: 16rpx;
					flex-shrink: 0;

					.ly-radio,
					.ly-checkbox {
						padding-right: 0;
					}

					&::after {
						position: absolute;
						display: block;
						content: '';
						left: 0;
						top: 0;
						height: 100%;
						width: 100%;
						z-index: 1;
					}
				}

				.kingcmaioa-selcet-cell-avatar {
					margin-right: 10rpx;
				}

				.kingcmaioa-selcet-cell-icon {
					margin-right: 10rpx;
				}

				.kingcmaioa-selcet-cell-name {
					flex: 1;
					overflow: hidden;
					text-overflow: ellipsis;
					white-space: nowrap;
				}
			}
		}
	}

	/* #endif */
	.scroll-view {
		height: 100%;
	}
</style>

/**
 * opType
 * -1 - 我发起的新建/编辑
 * 0 - 我发起的详情
 * 1 - 待签事宜
 * 2 - 待办事宜
 * 3 - 在办事宜
 * 4 - 已办事宜
 * 5 - 抄送事宜
 * 6 - 流程监控
 */

const defaultTabsList = [{
	fullName: '在办',
	category: '2',
	key: 2,
	enCode: "flowDoing",
	children: [{
			name: '全部',
			status: ''
		},
		{
			name: '协办',
			status: '7'
		},
		{
			name: '退回',
			status: '5'
		},
		{
			name: '超时',
			status: '-2'
		}
	],
}, {
	fullName: '发起',
	category: null,
	key: 3,
	enCode: "flowLaunch",
	children: [{
			name: '全部',
			status: ''
		},
		{
			name: '待提交',
			status: '0'
		},
		{
			name: '进行中',
			status: '1'
		},
		{
			name: '已完成',
			status: '2'
		}
	],
}, {
	fullName: '已办',
	category: '3',
	key: 4,
	enCode: "flowDone",
	children: [{
			name: '全部',
			status: ''
		},
		{
			name: '同意',
			status: '1'
		},
		{
			name: '拒绝',
			status: '2'
		},
		{
			name: '转审',
			status: '3'
		},
		{
			name: '加签',
			status: '4'
		},
		{
			name: '退回',
			status: '5'
		}
	],
}, {
	fullName: '抄送',
	category: '4',
	key: 5,
	enCode: "flowCirculate",
	children: [{
			name: '全部',
			status: ''
		},
		{
			name: '已读',
			status: '1'
		},
		{
			name: '未读',
			status: '0'
		}
	],
}]

import {
	getOperatorList,
	getFlowLaunchList
} from '@/api/workFlow/template'
export default {
	data() {
		return {
			mescrollTop: 206,
			statusList: [],
			tabsList: [],
			current: 0,
			subsectionIndex: 0,
			status: '',
			sysConfigInfo: {},
			menuList: []
		}
	},
	onLoad(e) {
		this.sysConfigInfo = uni.getStorageSync('sysConfigInfo') || {}
		this.getTabList()
		/* 从门户来到工作流 */
		e?.activeCode ? this.getActive(e?.activeCode) : this.change(0)
	},
	methods: {
		getTabList() {
			const configToCheck = [{
					fullName: '待办',
					category: '1',
					key: 1,
					enCode: "flowTodo",
					children: [{
							name: '全部',
							status: ''
						},
						{
							name: '协办',
							status: '7'
						},
						{
							name: '退回',
							status: '5'
						},
						{
							name: '超时',
							status: '-2'
						}
					],
				},
				{
					fullName: '待签',
					category: '0',
					key: 0,
					enCode: "flowToSign",
					children: []
				},
			];
			const tabsList = JSON.parse(JSON.stringify((defaultTabsList)))
			configToCheck.forEach(config => {
				if (this.sysConfigInfo[config.enCode === 'flowToSign' ? 'flowSign' : config.enCode])
					return tabsList.unshift(config);
			});
			this.menuList = uni.getStorageSync("menuList");
			let workFlowList = this.menuList.filter(o => o.enCode === 'workFlow')
			if (!workFlowList.length) return
			let menuData = workFlowList[0]?.children
			this.tabsList = tabsList.filter(tab =>
				menuData.some(menu => menu.enCode === 'workFlow.' + tab.enCode)
			);
		},
		getActive(activeCode) {
			let i = this.tabsList.findIndex(o => o.enCode === activeCode)
			this.change(i)
		},
		/* tab1 */
		change(index) {
			this.current = index;
			const item = this.tabsList[index]
			this.category = item?.category || null
			this.statusList = item.children || []
			this.mescrollTop = this.statusList.length ? 310 / 2 : 206 / 2
			this.status = ''
			this.keyword = ''
			this.subsectionIndex = 0
			this.resetUpScroll()
		},
		/* tab2 */
		subsection(e) {
			let item = this.statusList[e]
			this.status = item.status
			this.subsectionIndex = e
			this.resetUpScroll()
		},
		resetUpScroll() {
			this.$nextTick(() => {
				this.list = [];
				this.mescroll.resetUpScroll();
			})
		},
		/* 列表数据 */
		upCallback(page) {
			let methods = this.category ? getOperatorList : getFlowLaunchList;
			let query = {
				currentPage: page.num,
				pageSize: page.size,
				keyword: this.keyword,
				category: this.tabsList[this.current].category,
				status: this.status
			}
			methods(query, {
				load: page.num == 1
			}).then(res => {
				this.mescroll.endSuccess(res.data.list.length);
				if (page.num == 1) this.list = [];
				const list = res.data.list.map(o => ({
					'flowStatus': this.getFlowStatus(o.status),
					'opType': this.setOpType(o.status),
					'swipeAction': this.swipeAction(o.status),
					...o
				}))
				this.list = this.list.concat(list);
			}).catch(() => {
				this.mescroll.endErr();
			})
		},
		swipeAction(status) {
			let swipeAction = true
			if (this.tabsList[this.current].key === 3 && !this.category && (status == '0' || status == '9'))
				swipeAction = false
			return swipeAction
		},
		/* 设置opType */
		setOpType(status) {
			if (this.tabsList[this.current].key == 3) return status == '0' || status == '9' || status == '8' ? '-1' : 0
			if (this.tabsList[this.current].key == 0) return 1
			if (this.tabsList[this.current].key == 1) return 2
			if (this.tabsList[this.current].key == 2) return 3
			if (this.tabsList[this.current].key == 4) return 4
			if (this.tabsList[this.current].key == 5) return 5
		}
	}
}

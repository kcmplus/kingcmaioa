<script lang="ts" setup>
import { computed, onMounted, reactive, ref, toRefs, watch } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { createImgPreview, ScrollContainer } from '@kingcmaioa/ui';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';
import { downloadByUrl, toFileSize } from '@kingcmaioa/utils';

import { Breadcrumb, BreadcrumbItem } from 'ant-design-vue';

import { getTagSelector } from '#/api/system/tag';
import {
  batchDeleteDocument,
  download,
  getAllList,
  getImgDocList,
  getRecentList,
  getShareOutList,
  getShareTomeList,
  getTrashList,
  shareCancel,
  trashDelete,
  trashRecovery,
} from '#/api/teamwork/document';
import audioImg from '#/assets/images/document/audio.png';
import blankImg from '#/assets/images/document/blank.png';
import codeImg from '#/assets/images/document/code.png';
import excelImg from '#/assets/images/document/excel.png';
import folderImg from '#/assets/images/document/folder.png';
import imageImg from '#/assets/images/document/image.png';
import pdfImg from '#/assets/images/document/pdf.png';
import pptImg from '#/assets/images/document/ppt.png';
import rarImg from '#/assets/images/document/rar.png';
import txtImg from '#/assets/images/document/txt.png';
import wordImg from '#/assets/images/document/word.png';
import { $t } from '#/locales';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

import FileUploader from './FileUploader.vue';
import FolderTagList from './FolderTagList.vue';
import FolderTree from './FolderTree.vue';
import FolderTreeSave from './FolderTreeSave.vue';
import Form from './Form.vue';
import Preview from './Preview.vue';
import UserBox from './UserBox.vue';

interface State {
  activeKey: string;
  levelList: any[];
  showMode: number;
  selectedRowKeys: string[];
  searchInfo: any;
  list: any[];
  loading: boolean;
  isIndeterminate: boolean;
  checkAll: boolean;
  fileType: number;
  selectedTypeCategory: 'DOCUMENT' | 'SYSTEM' | false; // 新增：选中文件的类型分类结果
  docList: any[];
  imgList: any[];
  tagList: any[];
}

defineOptions({ name: 'TeamworkDocument' });

const leftList = [
  { id: 'all', fullName: '我的文件', icon: 'icon-ym icon-ym-folder-filled' },
  { id: 'recently', fullName: '最近', icon: 'icon-ym icon-ym-history-filled' },
  { id: 'img', fullName: '图片', icon: 'icon-ym icon-ym-image-filled' },
  { id: 'doc', fullName: '文档', icon: 'icon-ym icon-ym-file-filled' },
  { id: 'shareOut', fullName: '我的共享', icon: 'icon-ym icon-ym-share-filled' },
  { id: 'shareTome', fullName: '共享给我', icon: 'icon-ym icon-ym-shareMe-filled' },
  { id: 'trash', fullName: '回收站', icon: 'icon-ym icon-ym-trash-filled' },
];
const allColumns = [
  { title: '文件名', dataIndex: 'fullName', minWidth: 100, slots: { default: 'fullName' } },
  { title: '', dataIndex: 'tags', minWidth: 100, showOverflow: false, slots: { default: 'tags' } },
  { title: '', dataIndex: 'isShare', width: 35, slots: { default: 'isShare' } },
  { title: '大小', dataIndex: 'fileSize', width: 90, slots: { default: 'fileSize' } },
  { title: '创建日期', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
];
const shareOutColumns = [
  { title: '文件名', dataIndex: 'fullName', minWidth: 100, slots: { default: 'fullName' } },
  { title: '大小', dataIndex: 'fileSize', width: 90, slots: { default: 'fileSize' } },
  { title: '共享日期', dataIndex: 'shareTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '操作', dataIndex: 'action', width: 50, slots: { default: 'action' } },
];
const shareTomeColumns = [
  { title: '文件名', dataIndex: 'fullName', minWidth: 100, slots: { default: 'fullName' } },
  { title: '大小', dataIndex: 'fileSize', width: 90, slots: { default: 'fileSize' } },
  { title: '共享日期', dataIndex: 'shareTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
  { title: '共享人员', dataIndex: 'creatorUserId', width: 120 },
];
const trashColumns = [
  { title: '文件名', dataIndex: 'fullName', minWidth: 100, slots: { default: 'fullName' } },
  { title: '大小', dataIndex: 'fileSize', width: 90, slots: { default: 'fileSize' } },
  { title: '删除日期', dataIndex: 'deleteTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
];
const newColumns = [
  { title: '文件名', dataIndex: 'fullName', minWidth: 100, slots: { default: 'fullName' } },
  { title: '', dataIndex: 'tags', minWidth: 100, showOverflow: false, slots: { default: 'tags' } },
  { title: '', dataIndex: 'isShare', width: 35, slots: { default: 'isShare' } },
  { title: '文件位置', dataIndex: 'fileLocation', width: 150 },
  { title: '大小', dataIndex: 'fileSize', width: 90, slots: { default: 'fileSize' } },
  { title: '创建日期', dataIndex: 'creatorTime', width: 150, format: 'date|YYYY-MM-DD HH:mm:ss' },
];

const wordTypeList = ['doc', 'docx'];
const excelTypeList = ['xls', 'xlsx', 'csv'];
const pptTypeList = ['ppt', 'pptx'];
const pdfTypeList = ['pdf'];
const zipTypeList = new Set(['7z', 'arj', 'rar', 'z', 'zip']);
const txtTypeList = new Set(['log', 'rtf', 'txt']);
const codeTypeList = new Set(['cs', 'html', 'xml']);
const imgTypeList = new Set(['bmp', 'gif', 'jpeg', 'jpg', 'png', 'webp']);
const videoTypeList = new Set(['avi', 'avi', 'flv', 'flv', 'mkv', 'mov', 'mp3', 'mp4', 'mpeg', 'mpg', 'mpg', 'ram', 'rm', 'rm', 'rmvb', 'swf', 'wma', 'wmv']);
const previewTypeList = new Set([...excelTypeList, ...pdfTypeList, ...pptTypeList, ...txtTypeList, ...wordTypeList]);
const tagTypeList = new Set([...imgTypeList, ...previewTypeList]);
const { createMessage, createConfirm } = useMessage();
const fileUploaderRef = ref<any>(null);
const filePreviewRef = ref<any>(null);
const state = reactive<State>({
  activeKey: 'all',
  levelList: [],
  showMode: 1, // 1 列表模式 2 缩略模式
  selectedRowKeys: [],
  searchInfo: {
    keyword: '',
    parentId: '0',
    tags: '',
  },
  list: [],
  loading: false,
  isIndeterminate: false,
  checkAll: false,
  fileType: 0, // 0 文件夹 1 文件
  selectedTypeCategory: false, // 新增：选中文件的类型分类结果
  docList: [],
  imgList: [],
  tagList: [],
});
const { activeKey, levelList, showMode, selectedRowKeys, searchInfo, list, loading, isIndeterminate, checkAll, fileType, selectedTypeCategory, tagList } =
  toRefs(state);
// 右键菜单相关状态
const [registerFormModal, { openModal: openFormModal }] = useModal();
const [registerUserBox, { openModal: openUserBox }] = useModal();
const [registerFolderTree, { openModal: openFolderTree }] = useModal();
const [registerFolderTreeSave, { openModal: openFolderTreeSave }] = useModal();
const [registerFolderTagList, { openModal: openFolderTagList }] = useModal();
const [registerForm, { resetFields }] = useForm({
  baseColProps: { span: 8 },
  showActionButtonGroup: true,
  showAdvancedButton: true,
  compact: true,
  schemas: [
    {
      field: 'keyword',
      label: $t('common.keyword'),
      component: 'Input',
      componentProps: {
        placeholder: $t('common.enterKeyword'),
        submitOnPressEnter: true,
      },
    },
  ],
});

const [registerTable, { clearSelectedRowKeys }] = useVxeTable({
  clickToRowSelect: false,
  showTableSetting: false,
  pagination: false,
  immediate: false,
});

const getTableBindValue = computed(() => {
  const data: any = { loading: state.loading, onSelectionChange, dataSource: state.list, columns: getColumns() };
  if (!(state.activeKey === 'all' && state.levelList.length <= 1)) data.rowSelection = { type: 'checkbox' };
  return data;
});
const getAccept = computed(() => {
  if ((state.activeKey === 'all' && state.levelList.some((o) => o.fullName === '业务图片')) || state.activeKey === 'img') return 'image/*';
  if (state.activeKey === 'doc') {
    const list = [...previewTypeList];
    let accept = '';
    for (const [i, element] of list.entries()) {
      accept += `${i ? ',' : ''}.${element}`;
    }
    return accept;
  }
  return '*';
});

watch(
  () => state.activeKey,
  () => {
    init();
    state.searchInfo.tags = '';
    state.tagList = state.activeKey === 'img' ? state.imgList : state.activeKey === 'doc' ? state.docList : [];
  },
);

function checkType(record) {
  return tagTypeList.has(record.fileExtension);
}
function getApi() {
  if (state.activeKey === 'shareOut') return getShareOutList;
  if (state.activeKey === 'shareTome') return getShareTomeList;
  if (state.activeKey === 'trash') return getTrashList;
  if (state.activeKey === 'recently') return getRecentList;
  if (state.activeKey === 'img' || state.activeKey === 'doc') return getImgDocList;
  return getAllList;
}
function getColumns() {
  if (state.activeKey === 'img' || state.activeKey === 'doc' || state.activeKey === 'recently') return newColumns;
  if (state.activeKey === 'shareOut') return shareOutColumns;
  if (state.activeKey === 'shareTome') return shareTomeColumns;
  if (state.activeKey === 'trash') return trashColumns;
  return allColumns;
}
function handleJump(item, i) {
  state.searchInfo.parentId = item.id;
  state.levelList = state.levelList.slice(0, i + 1);
  handleReset();
}
function handleSubmit(values) {
  state.searchInfo.keyword = values?.keyword || '';
  if (state.searchInfo.keyword) resetBreadcrumb();
  initData();
}
function handleReset() {
  state.searchInfo.keyword = '';
  initData();
}
// 上传文件
function uploadFile() {
  fileUploaderRef.value?.openUploader();
}
// 上传文件到指定文件夹
function uploadFileTo(parentId) {
  state.searchInfo.parentId = parentId;
  uploadFile();
}
function addFolder() {
  openFormModal(true, { parentId: state.searchInfo.parentId, id: '' });
}
function handleRename(id?) {
  const ids = id || state.selectedRowKeys[0];
  openFormModal(true, { parentId: state.searchInfo.parentId, id: ids });
}
// 文件点击
function onRecordClick(record) {
  if (state.activeKey === 'trash') return;
  record.type ? handlePreview(record) : openFolder(record);
}
// 预览
function handlePreview(record) {
  // 图片预览
  if (imgTypeList.has(record.fileExtension)) {
    const imageList = [getAuthMediaUrl(record.uploaderUrl)];
    createImgPreview({ imageList });
    return;
  }
  if (previewTypeList.has(record.fileExtension)) {
    // 文件预览
    const file = {
      name: record.fullName,
      fileId: record.filePath,
      fileVersionId: null,
      url: record.uploaderUrl,
    };
    filePreviewRef.value?.init(file);
    return;
  }
  if (!record.id) return;
  download([record.id]).then((res) => {
    downloadByUrl({ url: res.data.url, fileName: res.data.name });
  });
}
// 批量共享
function handleShare() {
  if (state.selectedRowKeys.length === 1) return handleSingleShare(state.selectedRowKeys[0]);
  openUserBox(true, { ids: state.selectedRowKeys, isBatch: true });
}
// 单个共享
function handleSingleShare(id) {
  if (!id) return;
  openUserBox(true, { ids: [id], isBatch: false });
}
// 移动到
function handleMoveTo(id?) {
  const ids = id ? [id] : state.selectedRowKeys;
  openFolderTree(true, { ids, parentId: state.searchInfo.parentId, type: 'move', activeKey: state.activeKey });
}
// 复制到
function handleCopyTo(id?) {
  const ids = id ? [id] : state.selectedRowKeys;
  openFolderTree(true, { ids, parentId: state.searchInfo.parentId, type: 'copy', activeKey: state.activeKey });
}
// 标签选择
function handleTagList(id?: string, record?: any) {
  const ids = id ? [id] : state.selectedRowKeys;
  if (!ids.length) return;

  const fileRecord = record || state.list.find((o) => o.id === ids[0]);
  if (!record) record = fileRecord;
  const fileExtension = fileRecord?.fileExtension || '';
  const tagsId = fileRecord?.tags?.map((o) => o.id) || [];
  openFolderTagList(true, {
    ids,
    fileExtension,
    parentId: record.parentId,
    type: record.type,
    fullName: record.fullName,
    tagsId,
    tagList: handleTagListData(fileExtension),
  });
}
// 处理标签弹窗数据
function handleTagListData(fileExtension) {
  if (imgTypeList.has(fileExtension)) return state.imgList;
  if (previewTypeList.has(fileExtension)) return state.docList;
}
// 获取标签列表
function getTagList() {
  getTagSelector().then((res) => {
    const list = res.data?.list || [];
    const findData = (code) => list.find((item) => item.enCode === code)?.children || [];
    state.imgList = [...findData('SysTags'), ...findData('PicTags')];
    state.docList = findData('DocTags');
  });
}
// 打开文件夹
function openFolder(record) {
  state.searchInfo.parentId = record.id;
  state.levelList.push(record);
  state.selectedRowKeys = [];
  handleReset();
}
// 获取文件图标
function getRecordImg(ext, url = '') {
  if (!ext) return folderImg;
  if (ext) ext = ext.replace('.', '');
  if (wordTypeList.includes(ext)) return wordImg;
  if (excelTypeList.includes(ext)) return excelImg;
  if (pptTypeList.includes(ext)) return pptImg;
  if (pdfTypeList.includes(ext)) return pdfImg;
  if (zipTypeList.has(ext)) return rarImg;
  if (txtTypeList.has(ext)) return txtImg;
  if (codeTypeList.has(ext)) return codeImg;
  if (imgTypeList.has(ext)) return url ? getAuthMediaUrl(url) : imageImg;
  if (videoTypeList.has(ext)) return audioImg;
  return blankImg;
}
// 下载
function handleDownload(id?: number | string) {
  const ids = id ? [id] : state.selectedRowKeys;
  download(ids).then((res) => {
    downloadByUrl({ url: res.data.url, fileName: res.data.name });
  });
}
// 删除
function handleDelete(id?: number | string) {
  const ids = id ? [id] : state.selectedRowKeys;
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '您确定要把所选文件放入回收站, 是否继续?',
    onOk: () => {
      batchDeleteDocument(ids).then((res) => {
        createMessage.success(res.msg).then(() => {
          initData();
        });
      });
    },
  });
}
// 取消共享
function handleUnshare(id?: number | string) {
  const ids = id ? [id] : state.selectedRowKeys;
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '您确定要取消共享, 是否继续?',
    onOk: () => {
      shareCancel(ids).then((res) => {
        createMessage.success(res.msg).then(() => {
          initData();
        });
      });
    },
  });
}
// 还原
function handleRecovery(id?: number | string) {
  const ids = id ? [id] : state.selectedRowKeys;
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '您确定要还原选中的文件?',
    onOk: () => {
      trashRecovery(ids).then((res) => {
        createMessage.success(res.msg).then(() => {
          initData();
        });
      });
    },
  });
}
// 彻底删除
function handleTrashDel(id?: number | string) {
  const ids = id ? [id] : state.selectedRowKeys;
  createConfirm({
    iconType: 'warning',
    title: '提示',
    content: '文件删除后将无法恢复，您确定要彻底删除所选文件吗?',
    onOk: () => {
      trashDelete(ids).then((res) => {
        createMessage.success(res.msg).then(() => {
          initData();
        });
      });
    },
  });
}
// 切换展示模式
function toggleShowMode(type) {
  state.showMode = type;
  handleCheckedChange(state.selectedRowKeys);
}
// 缩略模式下全选
function handleCheckAllChange(e) {
  const val = e.target.checked;
  state.selectedRowKeys = val ? state.list.map((o) => o.id) : [];
  handleSelectedTypeCategory();
  state.isIndeterminate = false;
}
// 缩略模式下单选
function handleCheckedChange(val) {
  const checkedCount = val.length;
  state.checkAll = !!checkedCount && checkedCount === state.list.length;
  state.isIndeterminate = !!checkedCount && checkedCount < state.list.length;
  handleSelectedTypeCategory();
}

// 处理选中的文件类型分类结果
function handleSelectedTypeCategory() {
  const keys = state.selectedRowKeys;
  const fileRecord = state.list.find((o) => o.id === keys[0]);
  state.fileType = fileRecord?.type || 0;
  if (!keys || keys.length === 0) {
    state.selectedTypeCategory = false;
    return;
  }

  // 获取选中的所有文件记录
  const selectedRecords = state.list.filter((item) => keys.includes(item.id));
  if (selectedRecords.some((item) => item.type === 0)) {
    state.selectedTypeCategory = false;
    return;
  }

  // 判断每个文件的类型
  let hasDocument = false;
  let hasImage = false;

  for (const record of selectedRecords) {
    const ext = record.fileExtension?.toLowerCase().replace('.', '');
    if (imgTypeList.has(ext)) {
      hasImage = true;
    } else if (previewTypeList.has(ext)) {
      hasDocument = true;
    } else {
      // 既不是图片也不是文档（如压缩包、音频、其他），直接返回 false
      state.selectedTypeCategory = false;
      return;
    }

    // 如果同时出现了图片和文档，直接返回 false
    if (hasImage && hasDocument) {
      state.selectedTypeCategory = false;
      return;
    }
  }

  // 根据结果设置分类
  if (hasImage) {
    state.selectedTypeCategory = 'SYSTEM';
  } else if (hasDocument) {
    state.selectedTypeCategory = 'DOCUMENT';
  } else {
    state.selectedTypeCategory = false;
  }
}

// 选择文件
function onSelectionChange({ keys }) {
  state.selectedRowKeys = keys;
  handleSelectedTypeCategory();
}
function initData() {
  state.loading = true;
  state.list = [];
  state.selectedRowKeys = [];
  clearSelectedRowKeys();
  handleCheckedChange(state.selectedRowKeys);
  if (state.activeKey === 'img' || state.activeKey === 'doc') state.searchInfo.type = state.activeKey;
  if (state.activeKey === 'shareOut' || state.activeKey === 'shareTome') state.searchInfo.topId = levelList.value[1]?.id || '';
  getApi()(state.searchInfo)
    .then((res) => {
      state.list = res.data.list || [];
      state.loading = false;
    })
    .catch(() => {
      state.list = [];
      state.loading = false;
    });
}
function resetBreadcrumb() {
  const activeItem = leftList.find((o) => o.id === state.activeKey);
  state.levelList = [{ id: '0', fullName: activeItem?.fullName }];
  state.searchInfo.parentId = '0';
}
function init() {
  resetBreadcrumb();
  resetFields();
}
function handleTagClick(item) {
  item.checked = !item.checked;
  let tagsArray = Array.isArray(state.searchInfo.tags) ? [...state.searchInfo.tags] : state.searchInfo.tags.split(',').filter(Boolean);
  if (item.checked) {
    tagsArray.push(item.id);
  } else {
    tagsArray = tagsArray.filter((id) => id !== item.id);
  }
  state.searchInfo.tags = tagsArray.join(',');
  initData();
}

onMounted(() => {
  init();
  getTagList();
});
</script>

<template>
  <div class="kingcmaioa-content-wrapper document-wrapper bg-white">
    <a-tabs v-model:active-key="activeKey" tab-position="left" class="common-left-tabs">
      <a-tab-pane v-for="tab in leftList" :key="tab.id">
        <template #tab><i :class="tab.icon"></i>{{ tab.fullName }}</template>
      </a-tab-pane>
    </a-tabs>
    <div class="document-container">
      <Breadcrumb class="!mb-[10px]">
        <BreadcrumbItem v-if="levelList.length > 1" @click="handleJump(levelList[levelList.length - 2], levelList.length - 2)">
          <a>返回上一级</a>
        </BreadcrumbItem>
        <BreadcrumbItem v-for="(item, i) in levelList" :key="i">
          <span v-if="i + 1 >= levelList.length">{{ item.fullName }}</span>
          <a v-else @click="handleJump(item, i)">{{ item.fullName }}</a>
        </BreadcrumbItem>
      </Breadcrumb>
      <div class="kingcmaioa-common-search-box">
        <a-dropdown v-if="activeKey === 'img' || activeKey === 'doc'" trigger="click">
          <template #overlay>
            <a-menu class="tag-dropdown-menu">
              <a-menu-item v-for="tag in tagList" :key="tag.id">
                <div class="dropdown-menu-item" @click.stop="handleTagClick(tag)">
                  <span class="dropdown-menu-text"><i :class="tag.icon" :style="{ color: tag.backgroundColor || '#008cff' }"></i>{{ tag.fullName }}</span>
                  <a-checkbox v-model:checked="tag.checked" />
                </div>
              </a-menu-item>
            </a-menu>
          </template>
          <span class="filter-btn">
            <span class="icon-ym icon-ym-filter"></span>
            <span>筛选</span>
          </span>
        </a-dropdown>
        <BasicForm class="search-form flex-1" @register="registerForm" @submit="handleSubmit" @reset="handleReset" />
        <div class="kingcmaioa-common-search-box-right">
          <template v-if="!selectedRowKeys.length">
            <template v-if="activeKey === 'all' && searchInfo.parentId !== '0'">
              <a-button pre-icon="icon-ym icon-ym-add-folder" @click="addFolder()">新建文件夹</a-button>
              <a-button type="primary" pre-icon="icon-ym icon-ym-upload1" @click="uploadFile()" class="ml-[10px]">上传文件</a-button>
            </template>
            <template v-if="activeKey === 'img' || activeKey === 'doc'">
              <a-button type="primary" pre-icon="icon-ym icon-ym-upload1" @click="openFolderTreeSave(true, { type: activeKey })" class="ml-[10px]">
                上传文件
              </a-button>
            </template>
            <a-tooltip>
              <template #title>{{ showMode === 1 ? '缩略模式' : '列表模式' }}</template>
              <i class="mode-icon icon-ym icon-ym-thumb-mode" @click="toggleShowMode(2)" v-show="showMode === 1"></i>
              <i class="mode-icon icon-ym icon-ym-tile-mode" @click="toggleShowMode(1)" v-show="showMode === 2"></i>
            </a-tooltip>
          </template>
          <template v-else>
            <a-space-compact block>
              <template v-if="['recently', 'all', 'img', 'doc'].includes(activeKey)">
                <template v-if="!(activeKey == 'all' && levelList.length <= 1)">
                  <a-button pre-icon="icon-ym icon-ym-app-share" @click="handleShare()">共享</a-button>
                  <a-button pre-icon="icon-ym icon-ym-app-download" @click="handleDownload()">下载</a-button>
                </template>
                <template v-if="!(activeKey == 'recently' || (activeKey == 'all' && levelList.length <= 1))">
                  <a-button pre-icon="icon-ym icon-ym-app-delete" @click="handleDelete()">删除</a-button>
                  <a-button pre-icon="icon-ym icon-ym-app-rename" @click="handleRename()" v-if="selectedRowKeys.length === 1">重命名</a-button>
                  <a-dropdown trigger="hover">
                    <template #overlay>
                      <a-menu>
                        <a-menu-item v-if="fileType !== 0 && selectedTypeCategory" key="1" @click="handleTagList()">标签</a-menu-item>
                        <template v-if="activeKey === 'all'">
                          <a-menu-item v-if="activeKey == 'all'" key="2" @click="handleCopyTo()">复制到</a-menu-item>
                          <a-menu-item v-if="activeKey == 'all'" key="3" @click="handleMoveTo()">移动</a-menu-item>
                        </template>
                      </a-menu>
                    </template>
                    <a-button class="flex items-center"><i class="icon-ym icon-ym-more !text-[22px]"></i>更多</a-button>
                  </a-dropdown>
                </template>
              </template>
              <template v-if="activeKey === 'shareOut'">
                <a-button pre-icon="icon-ym icon-ym-share-cancel" @click="handleUnshare()" v-if="levelList.length <= 1">取消共享</a-button>
              </template>
              <template v-if="activeKey === 'shareTome'">
                <a-button pre-icon="icon-ym icon-ym-app-download" @click="handleDownload()">下载</a-button>
              </template>
              <template v-if="activeKey === 'trash'">
                <a-button pre-icon="icon-ym icon-ym-recovery" @click="handleRecovery()">还原</a-button>
                <a-button pre-icon="icon-ym icon-ym-app-delete" @click="handleTrashDel()">删除</a-button>
              </template>
            </a-space-compact>
          </template>
        </div>
      </div>
      <BasicVxeTable @register="registerTable" v-bind="getTableBindValue" v-show="showMode === 1">
        <template #fullName="{ record }">
          <a-dropdown trigger="contextmenu" :disabled="activeKey === 'all' && record?.parentId == '0'">
            <span class="document-fileName" :class="{ 'link-fullName': record.type }" @click="onRecordClick(record)">
              <img :src="getRecordImg(record.fileExtension)" class="file-img" />
              {{ record.fullName }}
            </span>
            <template #overlay>
              <a-menu>
                <a-menu-item @click="onRecordClick(record)" v-if="activeKey !== 'trash'">
                  {{ record.type != 0 && checkType(record) ? '预览' : '打开' }}
                </a-menu-item>
                <template v-if="['recently', 'all', 'img', 'doc'].includes(activeKey)">
                  <a-menu-item @click="handleDownload(record.id)">下载</a-menu-item>
                  <a-menu-item @click="handleSingleShare(record.id)">共享</a-menu-item>
                  <template v-if="activeKey !== 'recently' && record?.parentId != '0'">
                    <a-menu-item @click="handleTagList(record.id, record)" v-if="record.type != 0 && checkType(record)">标签</a-menu-item>
                    <a-menu-item @click="handleRename(record.id)">重命名</a-menu-item>
                    <template v-if="activeKey === 'all'">
                      <a-menu-item @click="handleCopyTo(record.id)">复制到</a-menu-item>
                      <a-menu-item @click="handleMoveTo(record.id)">移动</a-menu-item>
                    </template>
                    <a-menu-item @click="handleDelete(record.id)">删除</a-menu-item>
                  </template>
                </template>
                <template v-if="activeKey === 'shareOut'">
                  <a-menu-item @click="handleUnshare(record.id)" v-if="levelList.length <= 1">取消共享</a-menu-item>
                </template>
                <template v-if="activeKey === 'shareTome'">
                  <a-menu-item @click="handleDownload(record.id)">下载</a-menu-item>
                </template>
                <template v-if="activeKey === 'trash'">
                  <a-menu-item @click="handleRecovery(record.id)">还原</a-menu-item>
                  <a-menu-item @click="handleTrashDel(record.id)">删除</a-menu-item>
                </template>
              </a-menu>
            </template>
          </a-dropdown>
        </template>
        <template #tags="{ record }">
          <div>
            <a-tag :color="tag.backgroundColor" v-for="tag in record.tags" :key="tag" class="!mb-[10px] !mr-[10px]">
              <template #icon>
                <span :class="tag.icon"></span>
              </template>
              {{ tag.fullName }}
            </a-tag>
          </div>
        </template>
        <template #isShare="{ record }">
          <span v-if="record.isShare" title="共享文件"><i class="icon-ym icon-ym-share-filled i-default"></i></span>
          <span v-else></span>
        </template>
        <template #fileSize="{ record }">
          {{ toFileSize(record.fileSize) }}
        </template>
        <template #action="{ record }">
          <a-button type="link" size="small" @click="handleSingleShare(record.id)" class="!px-0" v-if="levelList.length <= 1">共享</a-button>
        </template>
      </BasicVxeTable>
      <div class="document-list-header" v-show="showMode === 2">
        <a-checkbox :indeterminate="isIndeterminate" v-model:checked="checkAll" :disabled="!list.length" @change="handleCheckAllChange">全选</a-checkbox>
      </div>
      <a-checkbox-group v-model:value="selectedRowKeys" class="document-list" @change="handleCheckedChange" v-show="showMode === 2">
        <ScrollContainer v-loading="loading">
          <div class="document-list-main">
            <a-dropdown trigger="contextmenu" v-for="record in list" :key="record.id" :disabled="activeKey === 'all' && record?.parentId == '0'">
              <div class="document-item" :class="{ active: selectedRowKeys.includes(record.id) }" @click="onRecordClick(record)">
                <img :src="getRecordImg(record.fileExtension, record.uploaderUrl)" class="document-item-img" />
                <p class="document-item-title" :title="record.fullName">{{ record.fullName }}</p>
                <div class="check-icon" @click.stop>
                  <a-checkbox :value="record.id" />
                </div>
              </div>
              <template #overlay>
                <a-menu>
                  <a-menu-item @click="onRecordClick(record)" v-if="activeKey !== 'trash'">
                    {{ record.type != 0 && checkType(record) ? '预览' : '打开' }}
                  </a-menu-item>
                  <template v-if="['recently', 'all', 'img', 'doc'].includes(activeKey)">
                    <a-menu-item @click="handleDownload(record.id)">下载</a-menu-item>
                    <a-menu-item @click="handleSingleShare(record.id)">共享</a-menu-item>
                    <template v-if="activeKey !== 'recently' && record?.parentId != '0'">
                      <a-menu-item @click="handleTagList(record.id, record)" v-if="record.type != 0 && checkType(record)">标签</a-menu-item>
                      <a-menu-item @click="handleRename(record.id)">重命名</a-menu-item>
                      <template v-if="activeKey === 'all'">
                        <a-menu-item @click="handleCopyTo(record.id)">复制到</a-menu-item>
                        <a-menu-item @click="handleMoveTo(record.id)">移动</a-menu-item>
                      </template>
                      <a-menu-item @click="handleDelete(record.id)">删除</a-menu-item>
                    </template>
                  </template>
                  <template v-if="activeKey === 'shareOut'">
                    <a-menu-item @click="handleUnshare(record.id)" v-if="levelList.length <= 1">取消共享</a-menu-item>
                  </template>
                  <template v-if="activeKey === 'shareTome'">
                    <a-menu-item @click="handleDownload(record.id)">下载</a-menu-item>
                  </template>
                  <template v-if="activeKey === 'trash'">
                    <a-menu-item @click="handleRecovery(record.id)">还原</a-menu-item>
                    <a-menu-item @click="handleTrashDel(record.id)">删除</a-menu-item>
                  </template>
                </a-menu>
              </template>
            </a-dropdown>
          </div>
          <kingcmaioa-empty v-if="!list.length" />
        </ScrollContainer>
      </a-checkbox-group>
    </div>
    <FileUploader ref="fileUploaderRef" :parent-id="searchInfo.parentId" @file-success="initData" :accept="getAccept" />
    <Form @register="registerFormModal" @reload="initData" />
    <UserBox @register="registerUserBox" @reload="initData" />
    <FolderTree @register="registerFolderTree" @reload="initData" />
    <FolderTreeSave @register="registerFolderTreeSave" @reload="initData" @add-folder="addFolder" @upload-to="uploadFileTo" />
    <FolderTagList @register="registerFolderTagList" @reload="initData" />
    <Preview ref="filePreviewRef" />
  </div>
</template>

<style lang="scss">
.document-wrapper {
  :deep(.ant-table-container),
  .ant-table-container {
    .ant-table-cell::before {
      display: none !important;
    }
  }

  .document-container {
    display: flex;
    flex: 1;
    flex-direction: column;
    height: 100%;
    padding-top: 20px;
    overflow: hidden;

    .icon-ym {
      font-size: 14px;
    }
  }

  .kingcmaioa-common-search-box {
    display: flex;
    align-items: center;
    margin-bottom: 10px;

    .filter-btn {
      padding: 0 10px;
      margin-bottom: 10px;
      cursor: pointer;

      .filter-icon {
        margin-right: 1px;
      }
    }

    .kingcmaioa-common-search-box-right {
      top: 10px;
      display: flex;
      align-items: center;

      .mode-icon {
        margin-left: 10px;
        font-size: 18px;
        line-height: 32px;
        cursor: pointer;

        &:hover {
          color: var(--primary-color);
        }
      }
    }
  }

  .document-list-header {
    flex-shrink: 0;
    margin-top: -10px;
    margin-right: 10px;
    line-height: 40px;
    border-bottom: 1px solid var(--border-color-base1);
  }

  .document-list {
    flex: 1;
    width: 100%;
    padding-bottom: 10px;
    overflow: hidden;

    .document-list-main {
      display: flex;
      flex-wrap: wrap;
      place-content: flex-start flex-start;
      height: 100%;
      padding: 20px 10px 0 0;
    }

    .document-item {
      position: relative;
      width: 100px;
      height: 100px;
      padding: 5px;
      margin: 0 20px 40px;
      overflow: hidden;
      cursor: pointer;
      border-radius: var(--radius);

      &:hover {
        background-color: var(--app-content-background);

        .check-icon {
          display: block;
        }
      }

      &.active {
        .check-icon {
          display: block;
        }
      }

      .document-item-img {
        width: 60px;
        height: 60px;
        margin: 0 auto 6px;
      }

      .document-item-title {
        overflow: hidden;
        text-overflow: ellipsis;
        font-size: 14px;
        color: var(--text-color-label);
        text-align: center;
        white-space: nowrap;
      }

      .check-icon {
        position: absolute;
        top: 2px;
        right: 4px;
        display: none;
      }
    }
  }

  .file-tag {
    padding: 0 10px;
  }

  .document-fileName {
    cursor: pointer;

    &.link-fullName {
      &:hover {
        color: var(--primary-color);
      }
    }

    .file-img {
      display: inline-block;
      width: 16px;
      height: 16px;
      vertical-align: -3px;
    }
  }
}
</style>
<style lang="scss" scoped>
.tag-dropdown-menu {
  width: 180px;
  max-height: 300px;
  overflow: auto;

  .dropdown-menu-item {
    display: flex;
    align-items: center;
    justify-content: space-between;

    .dropdown-menu-text {
      display: flex;
      align-items: center;

      i {
        margin-right: 8px;
      }
    }
  }
}
</style>

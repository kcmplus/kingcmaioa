/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.StrPool;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.google.common.collect.ImmutableList;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import com.kingcmaioa.base.entity.TagEntity;
import com.kingcmaioa.base.model.tag.TagInfoVo;
import com.kingcmaioa.base.service.TagService;
import com.kingcmaioa.base.util.OptimizeUtil;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.DocumentEntity;
import com.kingcmaioa.entity.DocumentLogEntity;
import com.kingcmaioa.entity.DocumentShareEntity;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.extend.service.DocumentApi;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.model.task.FileModel;
import com.kingcmaioa.model.MergeChunkDto;
import com.kingcmaioa.model.UploaderVO;
import com.kingcmaioa.model.document.DocumentConst;
import com.kingcmaioa.model.document.DocumentCrForm;
import com.kingcmaioa.model.document.DocumentFolderTreeModel;
import com.kingcmaioa.model.document.DocumentFolderTreeVO;
import com.kingcmaioa.model.document.DocumentIdModel;
import com.kingcmaioa.model.document.DocumentInfoVO;
import com.kingcmaioa.model.document.DocumentListVO;
import com.kingcmaioa.model.document.DocumentShareForm;
import com.kingcmaioa.model.document.DocumentSuserListVO;
import com.kingcmaioa.model.document.DocumentTagModel;
import com.kingcmaioa.model.document.DocumentTrashListVO;
import com.kingcmaioa.model.document.DocumentUpForm;
import com.kingcmaioa.model.document.DocumentUploader;
import com.kingcmaioa.model.document.FlowFileModel;
import com.kingcmaioa.model.document.IconFileModel;
import com.kingcmaioa.model.document.PageDocument;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.DocumentLogService;
import com.kingcmaioa.service.DocumentService;
import com.kingcmaioa.service.FileService;
import com.kingcmaioa.service.impl.DocumentServiceImpl;
import com.kingcmaioa.util.FilePathUtil;
import com.kingcmaioa.util.FileUploadUtils;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UpUtil;
import com.kingcmaioa.util.UploaderUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.XSSEscape;
import com.kingcmaioa.util.treeutil.SumTree;
import com.kingcmaioa.util.treeutil.newtreeutil.TreeDotUtils;
import com.kingcmaioa.workflow.service.WorkFlowApi;
import lombok.Cleanup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.dromara.x.file.storage.core.FileInfo;
import org.jetbrains.annotations.NotNull;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 文档管理
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@Slf4j
@Tag(name = "知识管理", description = "Document")
@RestController
@RequestMapping("/api/file/Document")
@RequiredArgsConstructor
public class DocumentController extends SuperController<DocumentService, DocumentEntity> implements DocumentApi {
    
    private final DocumentService documentService;
    
    private final ConfigValueUtil configValueUtil;
    
    private final UserService userService;
    
    private final DocumentLogService documentLogService;
    
    private final WorkFlowApi workFlowApi;
    
    private final FileService fileService;
    
    private final TagService tagService;
    
    @NotNull
    private static List<DocumentListVO> changeName(List<DocumentListVO> dataRes) {
        dataRes = dataRes.stream().peek(t -> {
            String fullName = t.getFullName();
            if (t.getSortCode() != null && t.getSortCode() != 0) {
                if (t.getType() == 1 && (StringUtils.isNotEmpty(fullName) && fullName.contains("."))) {
                    Long sortCode = t.getSortCode();
                    fullName = fullName.substring(0, fullName.lastIndexOf(".")) + "(" + (sortCode) + ")"
                            + fullName.substring(fullName.lastIndexOf("."));
                } else {
                    fullName = t.getFullName() + "(" + (t.getSortCode()) + ")";
                }
                
            }
            t.setFullName(fullName);
        }).collect(Collectors.toList());
        return dataRes;
    }
    
    @NotNull
    private static String getType(DocumentEntity info) {
        String prefix = DocumentConst.BASE_URL;
        String uploaderUrl = info.getUploaderUrl();
        if (StringUtils.isEmpty(uploaderUrl)) {
            return "";
        }
        String type = "";
        if (uploaderUrl.startsWith(prefix)) {
            int start = prefix.length();
            int end = uploaderUrl.indexOf("/", start);
            if (end == -1) {
                end = uploaderUrl.length();
            }
            type = uploaderUrl.substring(start, end);
        }
        return type;
    }
    
    private static void setDocumentName(DocumentEntity entity) {
        if (entity.getSortCode() != null && entity.getSortCode() > 0) {
            String fullName = entity.getFullName();
            if (entity.getType() == 0) {
                
                entity.setFullName(fullName + "(" + entity.getSortCode() + ")");
            } else if (entity.getType() == 1 && fullName.contains(".")) {
                entity.setFullName(fullName.substring(0, fullName.lastIndexOf(".")) + "(" + entity.getSortCode() + ")"
                        + fullName.substring(fullName.lastIndexOf(".")));
            }
        }
    }
    
    /**
     * 列表
     *
     * @param id 主键
     */
    @Operation(summary = "详情")
    @GetMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<DocumentInfoVO> info(@PathVariable("id") String id) throws DataException {
        DocumentEntity entity = documentService.getInfo(id);
        
        if (null != entity.getSortCode() && entity.getSortCode() > 0L) {
            String fullName = entity.getFullName();
            Long sortCode = entity.getSortCode();
            if (entity.getType() == 1 && fullName.contains(".")) {
                fullName = fullName.substring(0, fullName.lastIndexOf(".")) + "(" + sortCode + ")" + fullName.substring(
                        fullName.lastIndexOf("."));
                
            } else {
                fullName = fullName + "(" + sortCode + ")";
            }
            entity.setFullName(fullName);
        }
        if (!Objects.equals(entity.getCreatorUserId(), UserProvider.getLoginUserId())) {
            return ActionResult.fail(MsgCode.AD104.get());
        }
        DocumentInfoVO vo = JsonUtil.getJsonToBean(entity, DocumentInfoVO.class);
        //截取后缀
        if (Objects.equals(vo.getType(), 1) && vo.getFullName().contains(".")) {
            vo.setFullName(vo.getFullName().substring(0, vo.getFullName().lastIndexOf(".")));
        }
        return ActionResult.success(vo);
    }
    
    /**
     * 新建
     *
     * @param documentCrForm 新建模型
     */
    @Operation(summary = "新建")
    @PostMapping
    @Parameter(name = "documentCrForm", description = "知识模型", required = true)
    public ActionResult<Object> create(@RequestBody @Valid DocumentCrForm documentCrForm) {
        DocumentEntity entity = JsonUtil.getJsonToBean(documentCrForm, DocumentEntity.class);
        if (documentService.isExistByFullName(documentCrForm.getFullName(), entity.getId(),
                documentCrForm.getParentId())) {
            return ActionResult.fail(MsgCode.EXIST004.get());
        }
        entity.setEnabledMark(1);
        DocumentEntity documentEntity = documentService.create(entity);
        return ActionResult.success(MsgCode.SU001.get(), documentEntity);
    }
    
    /**
     * 修改
     *
     * @param id             主键
     * @param documentUpForm 修改模型
     */
    @Operation(summary = "修改")
    @PutMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "documentUpForm", description = "知识模型", required = true)
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid DocumentUpForm documentUpForm) {
        String updateName = documentUpForm.getFullName() != null ? documentUpForm.getFullName() : "";
        DocumentEntity entity = documentService.getInfo(id);
        String fullName = entity.getFullName() != null ? entity.getFullName() : "";
        if (!Objects.equals(entity.getCreatorUserId(), UserProvider.getLoginUserId())) {
            return ActionResult.fail(MsgCode.AD104.get());
        }
        if (StringUtils.isNotEmpty(updateName) && !fullName.equals(updateName)) {
            entity.setSortCode(0L);
            
            //文件处理
            if (Objects.equals(entity.getType(), 1) && StringUtil.isNotEmpty(entity.getFileExtension())) {
                updateName = updateName + StrPool.DOT + entity.getFileExtension();
                List<DocumentEntity> documentEntities = documentService.getListByTypeAndParentId(entity.getParentId(),
                        entity.getType());
                if (CollUtil.isNotEmpty(documentEntities)) {
                    for (DocumentEntity documentEntity : documentEntities) {
                        String entityFullName = documentEntity.getFullName();
                        if (documentEntity.getSortCode() != null && documentEntity.getSortCode() > 0L) {
                            entityFullName = entityFullName.substring(0, entityFullName.lastIndexOf(".")) + "("
                                    + documentEntity.getSortCode() + ")" + entityFullName.substring(
                                    entityFullName.lastIndexOf("."));
                        }
                        if (entityFullName.equals(updateName) && !documentEntity.getId().equals(id)) {
                            return ActionResult.fail(MsgCode.FA078.get());
                        }
                    }
                }
                
            }
            //文件夹处理
            if (Objects.equals(entity.getType(), 0)) {
                List<DocumentEntity> documentEntities = documentService.getListByTypeAndParentId(entity.getParentId(),
                        entity.getType());
                if (CollUtil.isNotEmpty(documentEntities)) {
                    for (DocumentEntity documentEntity : documentEntities) {
                        String documentEntityFullName = documentEntity.getFullName();
                        if (documentEntity.getSortCode() != null && documentEntity.getSortCode() > 0L) {
                            documentEntityFullName = documentEntityFullName + "(" + documentEntity.getSortCode() + ")";
                        }
                        if (documentEntityFullName.equals(updateName) && !documentEntity.getId().equals(id)) {
                            return ActionResult.fail(MsgCode.FA078.get());
                        }
                    }
                }
            }
            if (documentService.isExistByFullName(updateName, id, entity.getParentId())) {
                return ActionResult.fail(MsgCode.FA078.get());
            }
        } else if (StringUtils.isNotEmpty(updateName) && fullName.equals(updateName) && entity.getSortCode() != null
                && entity.getSortCode() > 0L) {
            entity.setSortCode(0L);
        }
        
        if (null != documentUpForm.getTagIds()) {
            entity.setTagId(documentUpForm.getTagIds());
        }
        entity.setFullName(updateName);
        boolean flag = documentService.update(id, entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA002.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "修改标签")
    @PutMapping("/tag")
    public ActionResult<Object> tagUpdate(@RequestBody @Valid DocumentTagModel documentTagModel) {
        List<String> ids = documentTagModel.getIds();
        List<DocumentEntity> list = documentService.getListByIds(ids);
        list = list.stream().peek(t -> t.setTagId(documentTagModel.getTagIds())).collect(Collectors.toList());
        documentService.updateBatchById(list);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除
     *
     * @param id 主键
     */
    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        DocumentEntity entity = documentService.getInfo(id);
        if (entity != null) {
            List<DocumentEntity> allList = documentService.getAllList(entity.getId());
            if (!allList.isEmpty()) {
                return ActionResult.fail(MsgCode.FA016.get());
            }
            if (!Objects.equals(entity.getCreatorUserId(), UserProvider.getLoginUserId())) {
                return ActionResult.fail(MsgCode.AD104.get());
            }
            documentService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
    @Operation(summary = "复制到")
    @PostMapping("/Actions/Copy/{toId}")
    public ActionResult<Object> copy(@RequestBody DocumentShareForm obj, @PathVariable String toId) {
        List<String> ids = obj.getIds();
        for (String id : ids) {
            documentService.copyFile(id, toId);
        }
        
        return ActionResult.success(MsgCode.SU007.get());
    }
    
    @Operation(summary = "最近")
    @GetMapping("/recent")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<Object> recent(@RequestParam String keyword) {
        List<DocumentListVO> dataRes = documentService.getRecent(keyword);
        dataRes = changeName(dataRes);
        
        ListVO<DocumentListVO> listVO = new ListVO<>();
        listVO.setList(dataRes);
        return ActionResult.success(listVO);
    }
    
    @Operation(summary = "图片或文档")
    @GetMapping("/list")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<Object> pictureOrDocument(@RequestParam("keyword") String keyword,
            @RequestParam("type") String type, @RequestParam("tags") String tags) {
        List<DocumentListVO> dataRes = documentService.getPictureOrDocument(keyword, type, tags);
        dataRes = changeName(dataRes);
        
        ListVO<DocumentListVO> listVO = new ListVO<>();
        listVO.setList(dataRes);
        return ActionResult.success(listVO);
    }
    
    /**
     * 列表
     */
    @Operation(summary = "获取知识管理列表（文件夹树）")
    @PostMapping("/FolderTree")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<ListVO<DocumentFolderTreeVO>> folderTree(@RequestBody DocumentIdModel model) {
        List<DocumentEntity> data = documentService.getFolderList(model);
        data.sort(Comparator.comparing(DocumentEntity::getCreatorTime).reversed());
        List<DocumentFolderTreeModel> treeList = new ArrayList<>();
        for (DocumentEntity entity : data) {
            DocumentFolderTreeModel treeModel = new DocumentFolderTreeModel();
            treeModel.setId(entity.getId());
            if (entity.getSortCode() != null && entity.getSortCode() != 0) {
                String fullName = DocumentServiceImpl.getFullName(entity);
                treeModel.setFullName(fullName);
            } else {
                treeModel.setFullName(entity.getFullName());
            }
            
            treeModel.setParentId(entity.getParentId());
            treeModel.setIcon("fa fa-folder");
            treeList.add(treeModel);
        }
        List<SumTree<DocumentFolderTreeModel>> trees = TreeDotUtils.convertListToTreeDotFilter(treeList);
        List<DocumentFolderTreeVO> listVO = JsonUtil.getJsonToList(trees, DocumentFolderTreeVO.class);
        if (StringUtils.isNotEmpty(model.getType()) && "doc".equals(model.getType())) {
            listVO = listVO.stream()
                    .filter(t -> !t.getFullName().equals(DocumentConst.BUSINESS_IMAGE))
                    .collect(Collectors.toList());
        }
        ListVO<DocumentFolderTreeVO> vo = new ListVO<>();
        vo.setList(listVO);
        return ActionResult.success(vo);
    }
    
    /**
     * 列表（全部文档）
     *
     * @param page 分页模型
     */
    @Operation(summary = "获取知识管理列表（全部文档）")
    @GetMapping
    public ActionResult<ListVO<DocumentListVO>> allList(PageDocument page) {
        List<DocumentEntity> data = documentService.getAllList(page.getParentId());
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            data = documentService.getSearchAllList(page.getKeyword());
        }
        List<DocumentListVO> list = data.stream().map(t -> {
            DocumentListVO jsonToBean = JsonUtil.getJsonToBean(t, DocumentListVO.class);
            if (t.getSortCode() != null && t.getSortCode() != 0) {
                String fullName = jsonToBean.getFullName();
                if (t.getType() == 1 && (StringUtils.isNotEmpty(fullName) && fullName.contains("."))) {
                    fullName = fullName.substring(0, fullName.lastIndexOf(".")) + "(" + (t.getSortCode()) + ")"
                            + fullName.substring(fullName.lastIndexOf("."));
                } else if (t.getType() == 0 && StringUtils.isNotEmpty(fullName)) {
                    fullName = fullName + "(" + (t.getSortCode()) + ")";
                }
                jsonToBean.setFullName(fullName);
            }
            
            String tagId = t.getTagId();
            if (StringUtils.isNotEmpty(tagId)) {
                String[] split = tagId.split(",");
                List<TagInfoVo> infoListByIds = tagService.getInfoListByIds(
                        Arrays.stream(split).collect(Collectors.toList()));
                jsonToBean.setTags(infoListByIds);
            }
            return jsonToBean;
        }).collect(Collectors.toList());
        
        //读取允许文件预览类型
        String allowPreviewType = configValueUtil.getAllowPreviewFileType();
        String[] fileType = allowPreviewType.split(",");
        for (DocumentListVO documentListVO : list) {
            //文件预览类型检验
            String s = Arrays.stream(fileType)
                    .filter(type -> type.equals(documentListVO.getFileExtension()))
                    .findFirst()
                    .orElse(null);
            documentListVO.setIsPreview(s);
        }
        
        ListVO<DocumentListVO> vo = new ListVO<>();
        vo.setList(list);
        return ActionResult.success(vo);
    }
    
    /**
     * 列表（共享给我）
     *
     * @param page 分页模型
     */
    @Operation(summary = "获取知识管理列表（共享给我）")
    @GetMapping("/ShareTome")
    public ActionResult<Object> shareTomeList(PageDocument page) {
        List<DocumentShareEntity> shareTomeList = documentService.getShareTomeList();
        List<String> ids = shareTomeList.stream().map(DocumentShareEntity::getDocumentId).collect(Collectors.toList());
        List<DocumentEntity> list = documentService.getInfoByIds(ids);
        
        List<String> userIds = list.stream().map(DocumentEntity::getCreatorUserId).collect(Collectors.toList());
        List<UserEntity> userNames = userService.getUserName(userIds);
        List<DocumentListVO> dataRes = new ArrayList<>();
        if (StringUtil.isNotEmpty(page.getParentId()) && !"0".equals(page.getParentId())) {
            List<DocumentListVO> listVOS = documentService.getChildListUserName(page.getParentId(), true);
            DocumentShareEntity documentShareEntity = documentService.getShareByParentId(page.getParentId());
            for (DocumentListVO item : listVOS) {
                if (documentShareEntity != null) {
                    item.setShareTime(documentShareEntity.getShareTime());
                    UserEntity userEntity = userNames.stream()
                            .filter(t -> t.getId().equals(documentShareEntity.getCreatorUserId()))
                            .findFirst()
                            .orElse(null);
                    item.setCreatorUserId(
                            userEntity != null ? userEntity.getRealName() + "/" + userEntity.getAccount() : "");
                }
                String creatorUserName = item.getCreatorUserName();
                String creatorUserAccount = item.getCreatorUserAccount();
                item.setCreatorUserId(creatorUserName + "/" + creatorUserAccount);
                dataRes.add(item);
            }
        } else {
            for (DocumentEntity datum : list) {
                if (StringUtil.isNotEmpty(page.getKeyword())) {
                    DocumentShareEntity documentShareEntity = shareTomeList.stream()
                            .filter(t -> t.getDocumentId().equals(datum.getId()))
                            .findFirst()
                            .orElse(null);
                    if (documentShareEntity != null && Objects.equals(datum.getType(), 0)) {
                        
                        List<DocumentEntity> childList = new ArrayList<>();
                        documentService.getChildSrcList(datum.getId(), childList, 1);
                        for (DocumentEntity item : childList) {
                            DocumentListVO documentListVO = BeanUtil.copyProperties(item, DocumentListVO.class);
                            if (item.getFullName().contains(page.getKeyword()) && Objects.equals(item.getEnabledMark(),
                                    1) && !Objects.equals(item.getType(), 0)) {
                                documentListVO.setShareTime(documentShareEntity.getShareTime());
                                UserEntity userEntity = userNames.stream()
                                        .filter(t -> t.getId().equals(documentShareEntity.getCreatorUserId()))
                                        .findFirst()
                                        .orElse(null);
                                documentListVO.setCreatorUserId(
                                        userEntity != null ? userEntity.getRealName() + "/" + userEntity.getAccount()
                                                : "");
                                dataRes.add(documentListVO);
                            }
                        }
                    } else {
                        boolean isChoice = false;
                        if (datum.getType() == 1) {
                            if (datum.getSortCode() == null || datum.getSortCode() == 0) {
                                if (datum.getFullName().contains(page.getKeyword())) {
                                    isChoice = true;
                                }
                            } else {
                                String fullName = datum.getFullName();
                                
                                fullName = fullName.substring(0, fullName.lastIndexOf(".")) + "(" + datum.getSortCode()
                                        + ")" + fullName.substring(fullName.lastIndexOf(".") + 1);
                                
                                if (fullName.contains(page.getKeyword())) {
                                    isChoice = true;
                                }
                            }
                            if (isChoice) {
                                DocumentListVO documentListVO = BeanUtil.copyProperties(datum, DocumentListVO.class);
                                documentListVO.setShareTime(documentShareEntity.getShareTime());
                                UserEntity userEntity = userNames.stream()
                                        .filter(t -> t.getId().equals(documentShareEntity.getCreatorUserId()))
                                        .findFirst()
                                        .orElse(null);
                                documentListVO.setCreatorUserId(
                                        userEntity != null ? userEntity.getRealName() + "/" + userEntity.getAccount()
                                                : "");
                                dataRes.add(documentListVO);
                            }
                        }
                        
                    }
                } else {
                    DocumentShareEntity documentShareEntity = shareTomeList.stream()
                            .filter(t -> t.getDocumentId().equals(datum.getId()))
                            .findFirst()
                            .orElse(null);
                    if (documentShareEntity != null) {
                        DocumentListVO documentListVO = BeanUtil.copyProperties(datum, DocumentListVO.class);
                        documentListVO.setShareTime(documentShareEntity.getShareTime());
                        UserEntity userEntity = userNames.stream()
                                .filter(t -> t.getId().equals(documentShareEntity.getCreatorUserId()))
                                .findFirst()
                                .orElse(null);
                        documentListVO.setCreatorUserId(
                                userEntity != null ? userEntity.getRealName() + "/" + userEntity.getAccount() : "");
                        dataRes.add(documentListVO);
                    }
                }
            }
        }
        Map<String, Date> earliestMap = dataRes.stream()
                .filter(t -> t.getShareTime() != null)
                .collect(Collectors.groupingBy(DocumentListVO::getId, Collectors.collectingAndThen(
                        Collectors.minBy(Comparator.comparing(DocumentListVO::getShareTime)),
                        opt -> opt.map(DocumentListVO::getShareTime).orElse(null))));
        dataRes.forEach(vo -> {
            Date earliest = earliestMap.get(vo.getId());
            if (earliest != null) {
                vo.setShareTime(earliest);
            }
        });
        dataRes = changeName(dataRes);
        dataRes.sort(Comparator.comparingInt(DocumentListVO::getType)
                .thenComparing(Comparator.comparing(DocumentListVO::getShareTime).reversed()));
        ListVO<DocumentListVO> vo = new ListVO<>();
        vo.setList(dataRes);
        return ActionResult.success(vo);
    }
    
    /**
     * 列表（回收站）
     *
     * @param page 分页模型
     */
    @Operation(summary = "获取知识管理列表（回收站）")
    @GetMapping("/Trash")
    public ActionResult<ListVO<DocumentTrashListVO>> trashList(Page page) {
        List<DocumentTrashListVO> dataRes = documentService.getTrashList(page.getKeyword());
        dataRes = dataRes.stream().peek(t -> {
            String fullName = t.getFullName();
            if (t.getSortCode() != null && t.getSortCode() != 0) {
                if (t.getType() == 1 && (StringUtils.isNotEmpty(fullName) && fullName.contains("."))) {
                    Long sortCode = t.getSortCode();
                    fullName = fullName.substring(0, fullName.lastIndexOf(".")) + "(" + (sortCode) + ")"
                            + fullName.substring(fullName.lastIndexOf("."));
                } else {
                    fullName = t.getFullName() + "(" + (t.getSortCode()) + ")";
                }
                
            }
            t.setFullName(fullName);
        }).collect(Collectors.toList());
        
        ListVO<DocumentTrashListVO> vo = new ListVO<>();
        vo.setList(dataRes);
        return ActionResult.success(vo);
    }
    
    /**
     * 列表（共享人员）
     *
     * @param documentId 文档主键
     */
    @Operation(summary = "获取知识管理列表（共享人员）")
    @GetMapping("/ShareUser/{documentId}")
    @Parameter(name = "documentId", description = "文档主键", required = true)
    public ActionResult<ListVO<DocumentSuserListVO>> shareUserList(@PathVariable("documentId") String documentId) {
        List<DocumentShareEntity> data = documentService.getShareUserList(documentId);
        List<DocumentSuserListVO> list = JsonUtil.getJsonToList(data, DocumentSuserListVO.class);
        ListVO<DocumentSuserListVO> vo = new ListVO<>();
        vo.setList(list);
        return ActionResult.success(vo);
    }
    
    /**
     * app上传文件
     *
     * @param documentUploader 上传模型
     */
    @Operation(summary = "知识管理上传文件")
    @PostMapping("/Uploader")
    public ActionResult<Object> uploader(DocumentUploader documentUploader) throws DataException {
        String fileType = UpUtil.getFileType(documentUploader.getFile());
        //验证类型
        if (!OptimizeUtil.fileType(configValueUtil.getAllowUploadFileType(), fileType)) {
            return ActionResult.fail(MsgCode.FA017.get());
        }
        
        //上传
        uploaderVO(documentUploader);
        return ActionResult.success(MsgCode.SU015.get());
    }
    
    @Operation(summary = "上传业务图片文件")
    @PostMapping("/UploadIcon")
    public ActionResult<Object> uploadIcon(IconFileModel model) throws DataException {
        //上传
        MultipartFile file = model.getFile();
        String fileType = UpUtil.getFileType(model.getFile());
        MergeChunkDto mergeChunkDto = new MergeChunkDto();
        mergeChunkDto.setType(FileTypeConstant.DOCUMENT);
        mergeChunkDto.setFileType(fileType);
        UploaderVO uploaderVO = fileService.uploadFile(mergeChunkDto, model.getFile());
        DocumentEntity entity = new DocumentEntity();
        entity.setType(1);
        entity.setFullName(file.getOriginalFilename());
        //头像文件默认图片文件夹下
        List<DocumentEntity> documentEntities = documentService.getInfoByName(
                ImmutableList.of(DocumentConst.BUSINESS_IMAGE));
        List<DocumentEntity> data = documentService.getAllList(documentEntities.get(0).getId());
        data = data.stream()
                .filter(t -> null != t.getFullName() && entity.getFullName().equals(t.getFullName()))
                .collect(Collectors.toList());
        if (!data.isEmpty()) {
            String fullName = entity.getFullName();
            Long l = data.stream()
                    .map(SuperExtendEntity::getSortCode)
                    .filter(Objects::nonNull)
                    .max(Comparator.naturalOrder())
                    .orElse(0L);
            fullName = fullName.substring(0, fullName.lastIndexOf(".")) + "(" + (l + 1) + ")";
            entity.setFullName(fullName);
        }
        entity.setParentId(documentEntities.get(0).getId());
        entity.setFileExtension(fileType);
        entity.setFilePath(uploaderVO.getName());
        entity.setFileSize(String.valueOf(model.getFile().getSize()));
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        entity.setEnabledMark(1);
        TagEntity tagEntity = tagService.getInfoByEnCode(model.getTag());
        entity.setTagId(tagEntity.getId());
        entity.setUploaderUrl(UploaderUtil.uploaderImg("/api/file/Image/document/", uploaderVO.getName()));
        documentService.create(entity);
        return ActionResult.success(uploaderVO);
    }
    
    @Operation(summary = "获取头像")
    @GetMapping("/getIcon")
    public ActionResult<Object> getHeadIcon(@RequestParam String tag, @RequestParam Integer type) {
        List<String> list;
        if (type == 0) {
            list = documentService.getSystemIcon(tag);
        } else {
            list = documentService.getIconListByTag(tag);
        }
        ListVO<String> listVO = new ListVO<>();
        listVO.setList(list);
        return ActionResult.success(listVO);
    }
    
    /**
     * 分片组装
     *
     * @param mergeChunkDto 合并模型
     */
    @Operation(summary = "分片组装")
    @PostMapping("/merge")
    public ActionResult<Object> merge(MergeChunkDto mergeChunkDto) {
        String identifier = XSSEscape.escapePath(mergeChunkDto.getIdentifier());
        String path = FileUploadUtils.getLocalBasePath() + configValueUtil.getTemporaryFilePath();
        String filePath = XSSEscape.escapePath(path + identifier);
        String partFile = XSSEscape.escapePath(filePath + File.separator + mergeChunkDto.getFileName());
        try {
            @Cleanup FileOutputStream destTempfos = new FileOutputStream(partFile);
            List<File> mergeFileList = FileUtil.getFile(new File(filePath));
            
            for (int i = 0; i < mergeFileList.size(); i++) {
                String chunkName = identifier.concat("-") + (i + 1);
                File files = new File(filePath, chunkName);
                if (files.exists()) {
                    FileUtils.copyFile(files, destTempfos);
                }
            }
            File partFiles = new File(partFile);
            if (partFiles.exists()) {
                MultipartFile multipartFile = FileUtil.createFileItem(partFiles);
                uploaderVO(new DocumentUploader(multipartFile, mergeChunkDto.getParentId()));
                FileUtil.deleteTmp(multipartFile);
            }
            destTempfos.close();
            FileUtils.deleteQuietly(new File(filePath));
        } catch (IOException e) {
            log.error("合并分片失败: {}", e.getMessage());
            throw new DataException(MsgCode.FA033.get());
        }
        return ActionResult.success(MsgCode.SU015.get());
    }
    
    @Operation(summary = "流程归档文件上传接口")
    @PostMapping("/UploadBlob")
    public ActionResult<Object> uploadBlob(DocumentUploader dub) throws DataException {
        uploaderVO(dub);
        workFlowApi.updateIsFile(dub.getTaskId());
        return ActionResult.success(MsgCode.SU015.get());
    }
    
    /**
     * 获取下载文件链接
     *
     * @param id 主键
     */
    @Operation(summary = "获取下载文件链接")
    @PostMapping("/Download/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<Object> download(@PathVariable("id") String id) {
        DocumentEntity entity = documentService.getInfo(id);
        if (entity != null) {
            String name = entity.getFilePath();
            String fileName = name + "#" + FileTypeConstant.DOCUMENT + "#" + entity.getFullName() + "."
                    + entity.getFileExtension();
            DownloadVO vo = DownloadVO.builder()
                    .name(entity.getFullName())
                    .url(UploaderUtil.uploaderFile(fileName))
                    .build();
            return ActionResult.success(vo);
        }
        return ActionResult.fail(MsgCode.FA018.get());
    }
    
    /**
     * 列表（我的分享）
     *
     * @param page 分页模型
     */
    @Operation(summary = "知识管理（我的共享列表）")
    @GetMapping("/Share")
    public ActionResult<ListVO<DocumentListVO>> shareOutList(PageDocument page) {
        List<DocumentEntity> data = documentService.getShareOutList();
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            List<DocumentEntity> dataSearch = new ArrayList<>();
            for (DocumentEntity datum : data) {
                if (Objects.equals(datum.getType(), 0)) {
                    List<DocumentEntity> childList = new ArrayList<>();
                    documentService.getChildSrcList(datum.getId(), childList, 1);
                    List<DocumentEntity> collect = childList.stream()
                            .filter(t -> !Objects.equals(t.getType(), 0))
                            .peek(t -> t.setShareTime(datum.getShareTime()))
                            .collect(Collectors.toList());
                    dataSearch.addAll(collect);
                } else {
                    dataSearch.add(datum);
                }
                
            }
            data = dataSearch.stream()
                    .filter(t -> t.getFullName().contains(page.getKeyword()))
                    .collect(Collectors.toList());
        } else if (StringUtil.isNotEmpty(page.getParentId()) && !"0".equals(page.getParentId())) {
            data = documentService.getAllList(page.getParentId());
        }
        data = data.stream().peek(t -> {
            String fullName = t.getFullName();
            if (t.getSortCode() != null && t.getSortCode() != 0) {
                if (t.getType() == 1 && (StringUtils.isNotEmpty(fullName) && fullName.contains("."))) {
                    Long sortCode = t.getSortCode();
                    fullName = fullName.substring(0, fullName.lastIndexOf(".")) + "(" + (sortCode) + ")"
                            + fullName.substring(fullName.lastIndexOf("."));
                } else {
                    fullName = t.getFullName() + "(" + (t.getSortCode()) + ")";
                }
                
            }
            t.setFullName(fullName);
        }).collect(Collectors.toList());
        //获取顶层共享文件
        List<DocumentEntity> topList = documentService.getShareOutList();
        //如果是下级信息
        if (page.getParentId() != null && !"0".equals(page.getParentId()) && page.getTopId() != null) {
            List<DocumentEntity> collect = topList.stream()
                    .filter(t -> t.getId().equals(page.getTopId()))
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(collect)) {
                data = data.stream()
                        .peek(t -> t.setShareTime(collect.get(0).getShareTime()))
                        .collect(Collectors.toList());
            }
        }
        List<DocumentListVO> list = JsonUtil.getJsonToList(data, DocumentListVO.class);
        ListVO<DocumentListVO> vo = new ListVO<>();
        vo.setList(list);
        return ActionResult.success(vo);
    }
    
    /**
     * 获取全部下载文件链接（打包下载）
     */
    @Operation(summary = "打包下载")
    @PostMapping("/PackDownload")
    public ActionResult<Object> packDownloadUrl(@RequestBody DocumentShareForm obj) {
        //单个文件直接下载
        if (obj.getIds().size() == 1) {
            DocumentEntity entity = documentService.getInfo(obj.getIds().get(0));
            setDocumentName(entity);
            String type = getType(entity);
            if (!Objects.equals(entity.getType(), 0)) {
                String name = entity.getFilePath();
                String fileName = name + "#" + (StringUtils.isNotEmpty(type) ? type : FileTypeConstant.DOCUMENT) + "#"
                        + entity.getFullName() + "." + entity.getFileExtension();
                DownloadVO vo = DownloadVO.builder()
                        .name(entity.getFullName())
                        .url(UploaderUtil.uploaderFile(fileName))
                        .build();
                return ActionResult.success(vo);
            }
        }
        String servicePath = FilePathUtil.getFilePath(FileTypeConstant.FILEZIPDOWNTEMPPATH);
        String tempFilePath =
                FileUploadUtils.getLocalBasePath() + FilePathUtil.getFilePath(FileTypeConstant.FILEZIPDOWNTEMPPATH);
        String zipFileSrc = "Package_" + RandomUtil.uuId();
        String zipFileName = zipFileSrc + ".zip";
        String mainPath = servicePath + zipFileSrc + File.separator;
        String absMainPath = tempFilePath + zipFileSrc;
        new File(absMainPath).mkdirs();
        //递归生成文件夹下的文件
        createdFiles(obj.getIds(), mainPath);
        
        String filePath = tempFilePath + zipFileName;
        //打包
        FileUtil.toZip(filePath, true, tempFilePath + zipFileSrc);
        //删除源文件
        FileUtil.deleteFileAll(new File(tempFilePath + zipFileSrc));
        
        //上传压缩包到服务器
        MultipartFile multipartFile = FileUtil.createFileItem(new File(XSSEscape.escapePath(filePath)));
        FileInfo fileInfo = FileUploadUtils.uploadFile(
                new FileParameter(FilePathUtil.getFilePath(FileTypeConstant.FILEZIPDOWNTEMPPATH), zipFileName),
                multipartFile);
        // 删除压缩包
        FileUtil.deleteFileAll(new File(tempFilePath + zipFileName));
        
        //获取服务器下载路径
        DownloadVO vo = DownloadVO.builder()
                .name(zipFileName)
                .url(UploaderUtil.uploaderFile(fileInfo.getFilename() + "#" + FileTypeConstant.FILEZIPDOWNTEMPPATH))
                .build();
        return ActionResult.success(vo);
    }
    
    /**
     * 递归获取文件夹下的文件
     */
    private void createdFiles(List<String> fileIdList, String mainPath) {
        HashMap<String, Integer> map = new HashMap<>();
        List<DocumentEntity> listByIds = documentService.getListByIds(fileIdList);
        //将sortCode为0或者null的排后面
        listByIds.sort(Comparator.<DocumentEntity, Integer>comparing(d -> {
            Long code = d.getSortCode();
            if (code == null) {
                return 2;
            }
            if (code == 0L) {
                return 1;
            }
            return 0;
        }).thenComparing(DocumentEntity::getSortCode, Comparator.nullsLast(Comparator.reverseOrder())));
        for (DocumentEntity info : listByIds) {
            setDocumentName(info);
            String fileId =
                    StringUtil.isNotEmpty(info.getFilePath()) ? XSSEscape.escape(info.getFilePath()).trim() : "";
            String fileName = XSSEscape.escapePath(info.getFullName()).trim();
            if (map.containsKey(fileName)) {
                map.put(fileName, map.get(fileName) + 1);
            } else {
                map.put(fileName, 0);
            }
            if (Objects.equals(info.getType(), 0)) {
                //文件夹
                File file = new File(FileUploadUtils.getLocalBasePath() + mainPath + fileName);
                if (!file.exists()) {
                    file.mkdir();
                }
                List<DocumentEntity> allList = documentService.getChildList(info.getId(), true);
                List<String> collect = allList.stream().map(DocumentEntity::getId).collect(Collectors.toList());
                createdFiles(collect, mainPath + fileName + File.separator);
            } else {
                try {
                    File localFile = new File(FileUploadUtils.getLocalBasePath() + mainPath, fileName);
                    // 打包下载防止重名
                    if (localFile.exists()) {
                        String changeName = fileName;
                        int dotIndex = changeName.lastIndexOf(".");
                        String name;
                        Integer num = map.get(changeName);
                        if (dotIndex > -1) {
                            String ext = changeName.substring(dotIndex);
                            name = changeName.substring(0, dotIndex);
                            String addName = name + "(" + num + ")";
                            changeName = addName + ext;
                            boolean b = false;
                            do {
                                if (map.containsKey(changeName)) {
                                    num = num + 1;
                                    addName = name + "(" + num + ")";
                                    changeName = addName + ext;
                                } else {
                                    b = true;
                                    map.put(fileName, num);
                                }
                            } while (!b);
                        } else {
                            changeName += "(" + num + ")";
                            boolean b = false;
                            do {
                                if (map.containsKey(changeName)) {
                                    num = num + 1;
                                    changeName += "(" + num + ")";
                                } else {
                                    b = true;
                                    map.put(fileName, num);
                                }
                            } while (!b);
                        }
                        fileName = changeName;
                    }
                    String type = getType(info);
                    //文件
                    FileUploadUtils.downloadFileToLocal(new FileParameter(
                            FilePathUtil.getFilePath(StringUtils.isNotBlank(type) ? type : FileTypeConstant.DOCUMENT),
                            fileId).setLocaFilelPath(mainPath).setLocalFileName(fileName));
                } catch (Exception e) {
                    log.error(e.getMessage(), e);
                }
            }
        }
    }
    
    /**
     * 批量删除
     */
    @Operation(summary = "批量删除")
    @PostMapping("/BatchDelete")
    @Parameter(name = "ids", description = "主键", required = true)
    public ActionResult<Object> batchDelete(@RequestBody DocumentShareForm obj) {
        for (String id : obj.getIds()) {
            DocumentEntity entity = documentService.getInfo(id);
            if (entity != null) {
                if (!Objects.equals(entity.getCreatorUserId(), UserProvider.getLoginUserId())) {
                    return ActionResult.fail(MsgCode.AD104.get());
                }
                List<DocumentEntity> allList = new ArrayList<>();
                documentService.getChildSrcList(entity.getId(), allList, 1);
                allList.add(entity);
                //添加删除记录
                DocumentLogEntity logent = new DocumentLogEntity();
                logent.setDocumentId(id);
                List<String> collect = allList.stream().map(DocumentEntity::getId).collect(Collectors.toList());
                logent.setChildDocument(String.join(",", collect));
                documentLogService.save(logent);
                for (DocumentEntity item : allList) {
                    documentService.delete(item);
                }
            }
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 回收站（彻底删除）
     */
    @Operation(summary = "回收站（彻底删除）")
    @PostMapping("/Trash")
    @Parameter(name = "ids", description = "主键数组", required = true)
    public ActionResult<Object> trashdelete(@RequestBody DocumentShareForm obj) {
        documentService.trashdelete(obj.getIds());
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 回收站（还原文件）
     */
    @Operation(summary = "回收站（还原文件）")
    @PostMapping("/Trash/Actions/Recovery")
    @Parameter(name = "ids", description = "主键数组", required = true)
    @DSTransactional
    public ActionResult<Object> trashRecovery(@RequestBody DocumentShareForm obj) {
        documentService.trashRecoveryConstainSrc(obj.getIds());
        return ActionResult.success(MsgCode.SU010.get());
    }
    
    /**
     * 共享文件（创建）
     *
     * @param documentShareForm 分享模型
     */
    @Operation(summary = "分享文件/文件夹")
    @PostMapping("/Actions/Share")
    @Parameter(name = "documentShareForm", description = "分享模型", required = true)
    public ActionResult<Object> shareCreate(@RequestBody DocumentShareForm documentShareForm) {
        documentService.sharecreate(documentShareForm);
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    /**
     * 取消共享
     *
     * @param obj 主键值
     */
    @Operation(summary = "取消分享文件/文件夹")
    @PostMapping("/Actions/CancelShare")
    @Parameter(name = "ids", description = "主键", required = true)
    public ActionResult<Object> shareCancel(@RequestBody DocumentShareForm obj) {
        documentService.shareCancel(obj.getIds());
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    @Operation(summary = "共享用户调整")
    @PostMapping("/Actions/ShareAdjustment/{id}")
    @Parameter(name = "id", description = "文档主键", required = true)
    @Parameter(name = "userIds", description = "共享用户组", required = true)
    public ActionResult<Object> shareAdjustment(@PathVariable("id") String id, @RequestBody DocumentShareForm obj) {
        if (!obj.getUserIds().isEmpty()) {
            documentService.shareAdjustment(id, obj.getUserIds());
        }
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    @Operation(summary = "移动文件/文件夹")
    @PutMapping("/Actions/MoveTo/{toId}")
    @Parameter(name = "ids", description = "主键", required = true)
    @Parameter(name = "toId", description = "将要移动到Id", required = true)
    @DSTransactional
    public ActionResult<Object> moveTo(@RequestBody DocumentShareForm obj, @PathVariable("toId") String toId) {
        List<String> allIds = new ArrayList<>(obj.getIds());
        List<DocumentEntity> childList = new ArrayList<>();
        for (String oneId : obj.getIds()) {
            documentService.getChildSrcList(oneId, childList, 1);
        }
        allIds.addAll(childList.stream().map(DocumentEntity::getId).collect(Collectors.toList()));
        if (allIds.contains(toId)) {
            return ActionResult.fail(MsgCode.ETD103.get());
        }
        
        for (String id : obj.getIds()) {
            boolean flag = documentService.moveTo(id, toId);
            if (!flag) {
                return ActionResult.fail(MsgCode.FA002.get());
            }
        }
        
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 封装上传附件 流程归档-文件上传
     */
    private void uploaderVO(DocumentUploader documentUploader) {
        MultipartFile file = documentUploader.getFile();
        String parentId = documentUploader.getParentId();
        String taskId = documentUploader.getTaskId();
        String s = StringUtil.isNotEmpty(documentUploader.getFileName()) ? documentUploader.getFileName()
                : file.getOriginalFilename();
        String fileName = StringUtil.isNotEmpty(documentUploader.getTaskId()) ? documentUploader.getTaskId() : s;
        String fileType = UpUtil.getFileType(file);
        String creatorUserId = "";
        List<String> userList = new ArrayList<>();
        if (StringUtil.isNotEmpty(taskId)) {
            try { //获取流程信息
                FileModel fileModel = workFlowApi.getFileModel(taskId);
                fileName = fileModel.getFilename();
                creatorUserId = fileModel.getUserId();
                userList.addAll(fileModel.getUserList());
                fileType = "pdf";
                
                List<DocumentEntity> allList = documentService.getAllList("0", creatorUserId);
                DocumentEntity documentEntity = allList.stream()
                        .filter(t -> Objects.equals(t.getType(), 0) && FileModel.FOLDER_NAME.equals(t.getFullName()))
                        .findFirst()
                        .orElse(null);
                if (Objects.isNull(documentEntity)) {
                    List<DocumentEntity> documentEntities = documentService.getInfoByName(
                            ImmutableList.of(DocumentConst.DEFAULT_FOLDER));
                    documentEntity = new DocumentEntity();
                    documentEntity.setFullName(FileModel.FOLDER_NAME);
                    documentEntity.setType(0);
                    documentEntity.setParentId(documentEntities.get(0).getId());
                    documentEntity.setCreatorUserId(creatorUserId);
                    documentService.create(documentEntity);
                }
                parentId = documentEntity.getId();
            } catch (Exception e) {
                throw new DataException(MsgCode.FA001.get());
            }
        }
        
        List<DocumentEntity> data = documentService.getAllList(parentId);
        String finalFileName = fileName;
        data = data.stream().filter(t -> {
            assert finalFileName != null;
            if (null != t.getFullName() && finalFileName.equals(t.getFullName())) {
                if (t.getSortCode() == null) {
                    t.setSortCode(0L);
                }
                return true;
            }
            return false;
            
        }).collect(Collectors.toList());
        long sortCode = 0L;
        if (!data.isEmpty()) {
            
            //找最大值
            long max = data.stream().map(SuperExtendEntity::getSortCode).max(Comparator.naturalOrder()).orElse(0L);
            sortCode = max + 1L;
            List<Long> collect = data.stream().map(SuperExtendEntity::getSortCode).collect(Collectors.toList());
            for (long i = 0; i < max; i++) {
                if (!collect.contains(i)) {
                    sortCode = i;
                    break;
                }
            }
            
        }
        String baseName = fileName.substring(0, fileName.lastIndexOf("."));
        String ext = fileName.substring(fileName.lastIndexOf("."));
        if (sortCode != 0L) {
            
            String newFileName;
            boolean b;
            do {
                newFileName = baseName + "(" + sortCode + ")" + ext;
                //双层验证
                b = documentService.checkName(newFileName, parentId);
                if (!b) {
                    b = documentService.checkRealName(fileName, parentId, sortCode);
                }
                if (b) {
                    sortCode++;
                }
            } while (b);
        } else {
            boolean a;
            boolean checked = documentService.checkRealName(fileName, parentId, sortCode);
            if (checked) {
                sortCode = 1L;
                String newFileName;
                do {
                    newFileName = baseName + "(" + sortCode + ")" + ext;
                    //双层验证
                    a = documentService.checkName(newFileName, parentId);
                    if (!a) {
                        a = documentService.checkRealName(fileName, parentId, sortCode);
                    }
                    if (a) {
                        sortCode++;
                    }
                } while (a);
            }
            
        }
        //上传
        MergeChunkDto mergeChunkDto = new MergeChunkDto();
        mergeChunkDto.setType(FileTypeConstant.DOCUMENT);
        mergeChunkDto.setFileType(fileType);
        UploaderVO uploaderVO = fileService.uploadFile(mergeChunkDto, file);
        DocumentEntity entity = new DocumentEntity();
        entity.setType(1);
        entity.setFullName(fileName);
        entity.setParentId(parentId);
        entity.setFileExtension(fileType);
        entity.setFilePath(uploaderVO.getName());
        entity.setFileSize(String.valueOf(file.getSize()));
        entity.setCreatorUserId(creatorUserId);
        entity.setSortCode(sortCode);
        entity.setEnabledMark(1);
        String desc = null;
        TaskEntity taskEntity = workFlowApi.getInfoSubmit(taskId, TaskEntity::getId, TaskEntity::getTemplateId);
        if (null != taskEntity) {
            desc = taskId + "-" + taskEntity.getTemplateId();
        }
        entity.setDescription(desc);
        entity.setUploaderUrl(UploaderUtil.uploaderImg("/api/file/Image/document/", uploaderVO.getName()));
        documentService.create(entity);
        if (StringUtil.isNotEmpty(taskId)) {
            DocumentShareForm documentShareForm = new DocumentShareForm();
            documentShareForm.setUserIds(userList);
            ArrayList<String> strings = new ArrayList<>();
            strings.add(entity.getId());
            documentShareForm.setIds(strings);
            documentShareForm.setCreatorUserId(creatorUserId);
            documentService.sharecreate(documentShareForm);
        }
    }
    
    /**
     * 判断是否存在归档文件
     *
     * @param taskId 流程任务主键
     */
    @Override
    public Boolean checkFlowFile(String taskId) {
        QueryWrapper<DocumentEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().like(DocumentEntity::getDescription, taskId);
        return documentService.count(wrapper) < 1;
    }
    
    /**
     * 获取归档文件
     *
     * @param model 参数
     */
    @Override
    public List<Map<String, Object>> getFlowFile(FlowFileModel model) {
        return documentService.getFlowFile(model);
    }
}

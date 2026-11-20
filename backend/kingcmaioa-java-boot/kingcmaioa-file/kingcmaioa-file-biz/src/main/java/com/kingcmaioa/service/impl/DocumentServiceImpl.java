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
package com.kingcmaioa.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.base.entity.SuperEntity;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import com.kingcmaioa.base.entity.TagEntity;
import com.kingcmaioa.base.model.tag.TagInfoVo;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.TagService;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.emnus.SysParamEnum;
import com.kingcmaioa.entity.DocumentEntity;
import com.kingcmaioa.entity.DocumentLogEntity;
import com.kingcmaioa.entity.DocumentShareEntity;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.mapper.DocumentMapper;
import com.kingcmaioa.message.enums.MsgConfigCodeEnum;
import com.kingcmaioa.message.model.SentMessageForm;
import com.kingcmaioa.message.service.SendMsgService;
import com.kingcmaioa.model.FileListVO;
import com.kingcmaioa.model.document.DocumentConst;
import com.kingcmaioa.model.document.DocumentIdModel;
import com.kingcmaioa.model.document.DocumentListVO;
import com.kingcmaioa.model.document.DocumentShareForm;
import com.kingcmaioa.model.document.DocumentTrashListVO;
import com.kingcmaioa.model.document.FlowFileModel;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.DocumentLogService;
import com.kingcmaioa.service.DocumentService;
import com.kingcmaioa.service.DocumentShareService;
import com.kingcmaioa.util.FileUploadUtils;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 知识文档
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@Service
@RequiredArgsConstructor
public class DocumentServiceImpl extends SuperServiceImpl<DocumentMapper, DocumentEntity> implements DocumentService {
    
    private final DocumentShareService documentShareService;
    
    private final PositionService positionService;
    
    private final OrganizeService organizeService;
    
    private final ConfigValueUtil configValueUtil;
    
    private final DocumentLogService documentLogService;
    
    private final TagService tagService;
    
    private final SendMsgService sendMsgApi;
    
    private final UserService userService;
    
    @Value("${config.ImageFileType}")
    public String imageTypes;
    
    @Value("${config.DocumentFileType}")
    public String documentTypes;
    
    private static boolean hasSort(List<DocumentEntity> list, DocumentEntity info) {
        //验证名称
        List<DocumentEntity> data = list.stream()
                .filter(t -> null != t.getFullName() && t.getFullName().equals(info.getFullName()))
                .peek(t -> {
                    if (t.getSortCode() == null) {
                        t.setSortCode(0L);
                    }
                })
                .collect(Collectors.toList());
        //是否拼接
        boolean isChanged = false;
        boolean hasSolve = false;
        //有数据说明重复
        if (CollectionUtils.isNotEmpty(data)) {
            String fullName = info.getFullName();
            Long sortCode = info.getSortCode();
            if (fullName != null && sortCode != null && sortCode != 0L) {
                String sortCodeStr = "(" + sortCode + ")";
                if (info.getType() == 0) {
                    fullName = fullName + sortCodeStr;
                } else if (info.getType() == 1) {
                    int lastDot = fullName.lastIndexOf(".");
                    if (lastDot >= 0) {
                        fullName = new StringBuilder(fullName).insert(lastDot, sortCodeStr).toString();
                    }
                }
                isChanged = true;
            }
            long l = data.stream()
                    .map(SuperExtendEntity::getSortCode)
                    .filter(Objects::nonNull)
                    .max(Comparator.naturalOrder())
                    .orElse(0L);
            
            info.setFullName(fullName);
            //判断拼接是否重复
            if (isChanged) {
                List<DocumentEntity> collect = list.stream().filter(t -> {
                    if (null != t.getFullName()) {
                        if (t.getFullName().equals(info.getFullName())) {
                            return true;
                        }
                        if (t.getSortCode() != null && t.getSortCode() > 0) {
                            if (t.getType() == 0) {
                                return (t.getFullName() + "(" + t.getSortCode() + ")").equals(info.getFullName());
                            } else if (t.getType() == 1 && t.getFullName().contains(".")) {
                                return (t.getFullName().substring(0, t.getFullName().lastIndexOf(".")) + "("
                                        + t.getSortCode() + ")" + t.getFullName()
                                        .substring(t.getFullName().lastIndexOf("."))).equals(info.getFullName());
                                
                            }
                        }
                    }
                    return false;
                }).collect(Collectors.toList());
                if (CollUtil.isEmpty(collect)) {
                    info.setSortCode(0L);
                } else {
                    if (collect.size() == 1) {
                        info.setSortCode(1L);
                    } else {
                        String finalFullName = fullName;
                        long code = collect.stream()
                                .peek(t -> {
                                    if (t.getSortCode() != null && t.getSortCode() > 0 && (!t.getFullName()
                                            .equals(finalFullName))) {
                                        t.setSortCode(0L);
                                    }
                                })
                                .map(SuperExtendEntity::getSortCode)
                                .filter(Objects::nonNull)
                                .max(Comparator.naturalOrder())
                                .orElse(0L);
                        info.setSortCode(code + 1);
                    }
                }
                
            } else {
                long newSortCode = l;
                List<Long> sortList = data.stream().map(SuperExtendEntity::getSortCode).collect(Collectors.toList());
                for (long i = 0; i < l; i++) {
                    if (!sortList.contains(i)) {
                        newSortCode = i;
                        break;
                    }
                }
                if (newSortCode == l) {
                    info.setSortCode(l + 1);
                } else {
                    info.setSortCode(newSortCode);
                }
                
            }
            hasSolve = true;
        }
        return hasSolve;
    }
    
    public static String getFullName(DocumentEntity t) {
        String fullName = t.getFullName();
        if (t.getType() == 0) {
            fullName += "(" + t.getSortCode() + ")";
        } else if (t.getType() == 1 && t.getFullName().contains(".")) {
            fullName =
                    fullName.substring(0, fullName.lastIndexOf(".")) + "(" + t.getSortCode() + ")" + fullName.substring(
                            fullName.lastIndexOf("."));
        }
        return fullName;
    }
    
    @Override
    public List<DocumentEntity> getFolderList(DocumentIdModel model) {
        QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(DocumentEntity::getCreatorUserId, UserProvider.getUser().getUserId())
                .eq(DocumentEntity::getType, 0)
                .eq(DocumentEntity::getEnabledMark, 1)
                .orderByDesc(DocumentEntity::getCreatorTime);
        if (CollUtil.isNotEmpty(model.getIds())) {
            queryWrapper.lambda().notIn(DocumentEntity::getId, model.getIds());
        }
        List<DocumentEntity> documentEntities = this.getInfoByName(
                ImmutableList.of(DocumentConst.BUSINESS_IMAGE, DocumentConst.BUSINESS_DOC,
                        DocumentConst.DEFAULT_FOLDER));
        List<DocumentEntity> list = list(queryWrapper);
        for (DocumentEntity documentEntity : documentEntities) {
            boolean b = list.stream().anyMatch(t -> t.getId().equals(documentEntity.getId()));
            if (!b) {
                list.add(documentEntity);
            }
        }
        if (StringUtils.isNotEmpty(model.getId())) {
            Map<String, DocumentEntity> collect = list.stream()
                    .collect(Collectors.toMap(SuperBaseEntity::getId, t -> t));
            DocumentEntity topDocument = getTopDocument(model.getId(), collect);
            return getAllChild(topDocument, model.getIds());
        } else {
            return list;
        }
        
    }
    
    private List<DocumentEntity> getAllChild(DocumentEntity topDocument, List<String> ids) {
        UserInfo user = UserProvider.getUser();
        List<DocumentEntity> childList = CollUtil.newArrayList();
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        wrapper.eq(DocumentEntity::getType, 0);
        wrapper.eq(DocumentEntity::getParentId, topDocument.getId());
        wrapper.eq(DocumentEntity::getCreatorUserId, user.getUserId());
        if (CollUtil.isNotEmpty(ids)) {
            wrapper.notIn(DocumentEntity::getId, ids);
        }
        List<DocumentEntity> list = list(wrapper);
        childList.add(topDocument);
        if (CollUtil.isEmpty(list)) {
            return childList;
        }
        for (DocumentEntity documentEntity : list) {
            List<DocumentEntity> allChild = getAllChild(documentEntity, ids);
            childList.addAll(allChild);
        }
        return childList;
    }
    
    /**
     * 获取顶级id
     *
     * @param id
     * @return
     */
    public DocumentEntity getTopDocument(String id, Map<String, DocumentEntity> collect) {
        DocumentEntity documentEntity = collect.get(id);
        if (Objects.equals(documentEntity.getParentId(), "0")) {
            return documentEntity;
        }
        return getTopDocument(documentEntity.getParentId(), collect);
        
    }
    
    @Override
    public List<DocumentEntity> getAllList(String parentId) {
        return this.getChildList(parentId, false);
    }
    
    @Override
    public List<DocumentEntity> getAllList(String parentId, String userId) {
        QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(DocumentEntity::getEnabledMark, 1)
                .eq(DocumentEntity::getParentId, parentId)
                .eq(DocumentEntity::getCreatorUserId, userId)
                .orderByAsc(DocumentEntity::getType)
                .orderByDesc(DocumentEntity::getCreatorTime);
        return this.list(queryWrapper);
    }
    
    @Override
    public List<DocumentEntity> getChildList(String parentId, boolean isShare) {
        QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
        if ((!isShare) && !"0".equals(parentId)) {
            queryWrapper.lambda().eq(DocumentEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        }
        queryWrapper.lambda()
                .eq(DocumentEntity::getEnabledMark, 1)
                .eq(DocumentEntity::getParentId, parentId)
                .orderByAsc(DocumentEntity::getType)
                .orderByDesc(DocumentEntity::getCreatorTime);
        return this.list(queryWrapper);
    }
    
    @Override
    public List<DocumentListVO> getChildListUserName(String parentId, boolean isShare) {
        MPJLambdaWrapper<DocumentEntity> queryWrapper = JoinWrappers.lambda(DocumentEntity.class);
        queryWrapper.leftJoin(UserEntity.class, UserEntity::getId, DocumentEntity::getCreatorUserId);
        queryWrapper.selectAs(UserEntity::getRealName, DocumentListVO::getCreatorUserName);
        queryWrapper.selectAs(UserEntity::getAccount, DocumentListVO::getCreatorUserAccount);
        queryWrapper.selectAs(DocumentEntity::getId, DocumentListVO::getId);
        queryWrapper.selectAs(DocumentEntity::getCreatorUserId, DocumentListVO::getCreatorUserId);
        queryWrapper.selectAs(DocumentEntity::getType, DocumentListVO::getType);
        queryWrapper.selectAs(DocumentEntity::getFilePath, DocumentListVO::getFilePath);
        queryWrapper.selectAs(DocumentEntity::getUploaderUrl, DocumentListVO::getUploaderUrl);
        queryWrapper.selectAs(DocumentEntity::getIsShare, DocumentListVO::getIsShare);
        queryWrapper.selectAs(DocumentEntity::getCreatorTime, DocumentListVO::getCreatorTime);
        queryWrapper.selectAs(DocumentEntity::getFullName, DocumentListVO::getFullName);
        queryWrapper.selectAs(DocumentEntity::getParentId, DocumentListVO::getParentId);
        queryWrapper.selectAs(DocumentEntity::getShareTime, DocumentListVO::getShareTime);
        queryWrapper.selectAs(DocumentEntity::getFileExtension, DocumentListVO::getFileExtension);
        queryWrapper.selectAs(DocumentEntity::getFileSize, DocumentListVO::getFileSize);
        queryWrapper.selectAs(DocumentEntity::getSortCode, DocumentListVO::getSortCode);
        if (!isShare) {
            queryWrapper.and(t -> t.eq(DocumentEntity::getCreatorUserId, UserProvider.getUser().getUserId()));
        }
        queryWrapper.and(t -> t.eq(DocumentEntity::getEnabledMark, 1).eq(DocumentEntity::getParentId, parentId));
        queryWrapper.orderByAsc(DocumentEntity::getType);
        queryWrapper.orderByAsc(DocumentEntity::getCreatorTime);
        
        return this.selectJoinList(DocumentListVO.class, queryWrapper);
    }
    
    @Override
    public List<DocumentEntity> getSearchAllList(String keyword) {
        QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(keyword)) {
            queryWrapper.lambda().like(DocumentEntity::getFullName, keyword);
            queryWrapper.lambda().eq(DocumentEntity::getType, 1);
        }
        queryWrapper.lambda()
                .eq(DocumentEntity::getCreatorUserId, UserProvider.getUser().getUserId())
                .eq(DocumentEntity::getEnabledMark, 1)
                .orderByAsc(DocumentEntity::getType)
                .orderByDesc(DocumentEntity::getCreatorTime);
        return this.list(queryWrapper);
    }
    
    @Override
    public List<DocumentTrashListVO> getTrashList(String keyword) {
        MPJLambdaWrapper<DocumentLogEntity> wrapper = new MPJLambdaWrapper<>(DocumentLogEntity.class).leftJoin(
                        DocumentEntity.class, DocumentEntity::getId, DocumentLogEntity::getDocumentId)
                .select(DocumentLogEntity::getId, DocumentLogEntity::getDocumentId)
                .select(DocumentEntity::getFullName, DocumentEntity::getDeleteTime, DocumentEntity::getFileSize,
                        DocumentEntity::getType, DocumentEntity::getFileExtension, DocumentEntity::getUploaderUrl);
        if (StringUtil.isNotEmpty(keyword)) {
            wrapper.like(DocumentEntity::getFullName, keyword);
            
        }
        wrapper.selectAs(DocumentEntity::getSortCode, DocumentTrashListVO::getSortCode);
        wrapper.eq(DocumentLogEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        wrapper.orderByAsc(DocumentEntity::getType).orderByDesc(DocumentLogEntity::getCreatorTime);
        return documentLogService.selectJoinList(DocumentTrashListVO.class, wrapper);
    }
    
    @Override
    public List<DocumentEntity> getShareOutList() {
        QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(DocumentEntity::getCreatorUserId, UserProvider.getUser().getUserId())
                .eq(DocumentEntity::getEnabledMark, 1)
                .gt(DocumentEntity::getIsShare, 0)
                .orderByAsc(DocumentEntity::getType)
                .orderByDesc(DocumentEntity::getShareTime);
        return this.list(queryWrapper);
    }
    
    @Override
    public List<DocumentShareEntity> getShareTomeList() {
        UserInfo user = UserProvider.getUser();
        
        //获取用户角色
        List<String> roleIds = getRoleIds(user);
        //获取用户组织
        List<String> organizeIds = getOrganizeIds(user);
        //获取用户岗位
        List<String> permissionIds = getPermissionIds(user);
        //获取用户组
        List<String> userGroupIds = getUserGroupIds(user);
        roleIds.addAll(organizeIds);
        roleIds.addAll(permissionIds);
        roleIds.addAll(userGroupIds);
        roleIds.add(user.getUserId() + "--" + PermissionConst.USER);
        QueryWrapper<DocumentShareEntity> shareWrapper = new QueryWrapper<>();
        shareWrapper.lambda().in(DocumentShareEntity::getShareUserId, roleIds);
        return documentShareService.list(shareWrapper);
    }
    
    private List<String> getUserGroupIds(UserInfo user) {
        return user.getGroupIds()
                .stream()
                .map(item -> item + "--" + PermissionConst.GROUP)
                .collect(Collectors.toList());
    }
    
    /**
     * 获取用户所在岗位ids
     *
     * @param userInfo 用户信息
     * @return 用户岗位ids
     */
    private List<String> getPermissionIds(UserInfo userInfo) {
        
        List<PositionEntity> list = positionService.list();
        List<String> collect = userInfo.getPositionIds();
        List<String> strings = collect.stream()
                .flatMap(item -> Stream.of(item + "--" + SysParamEnum.POS.getCode(),
                        item + "--" + SysParamEnum.SUBPOS.getCode(), item + "--" + SysParamEnum.PROGENYPOS.getCode()))
                .collect(Collectors.toList());
        List<String> fatherPositionList = findFatherPositionList(collect, list);
        fatherPositionList.addAll(strings);
        return fatherPositionList.stream().distinct().collect(Collectors.toList());
        
    }
    
    /**
     * 获取用户所在组织ids
     *
     * @param userInfo 用户
     * @return 返回用户所在组织ids
     */
    private List<String> getOrganizeIds(UserInfo userInfo) {
        
        List<OrganizeEntity> list = organizeService.list();
        List<String> collect = userInfo.getOrganizeIds();
        List<String> strings = collect.stream()
                .map(item -> item + "--" + SysParamEnum.ORG.getCode())
                .collect(Collectors.toList());
        
        List<String> stringArrayList = findFatherOrganizeList(collect, list);
        stringArrayList.addAll(strings);
        return stringArrayList.stream().distinct().collect(Collectors.toList());
    }
    
    private List<String> findFatherOrganizeList(List<String> collect, List<OrganizeEntity> list) {
        
        List<String> stringArrayList = new ArrayList<>();
        List<String> grandFatherList = new ArrayList<>();
        for (String string : collect) {
            List<OrganizeEntity> collected = list.stream()
                    .filter(item -> item.getId().equals(string))
                    .collect(Collectors.toList());
            if (collected.isEmpty() || "-1".equals(collected.get(0).getParentId()) || StringUtil.isEmpty(
                    collected.get(0).getParentId())) {
                continue;
            }
            OrganizeEntity info = collected.get(0);
            grandFatherList.add(info.getParentId());
            String faId = info.getParentId() + "--" + SysParamEnum.SUBORG.getCode();
            String grandFaId = info.getParentId() + "--" + SysParamEnum.PROGENYORG.getCode();
            stringArrayList.add(faId);
            stringArrayList.add(grandFaId);
        }
        Map<String, OrganizeEntity> map = list.stream().collect(Collectors.toMap(OrganizeEntity::getId, o -> o));
        grandFatherList = getAllGrandFather(grandFatherList, map);
        for (String string : grandFatherList) {
            if (map.containsKey(string)) {
                OrganizeEntity organizeEntity = map.get(string);
                String gfaId = organizeEntity.getId() + "--" + SysParamEnum.PROGENYORG.getCode();
                stringArrayList.add(gfaId);
            }
            
        }
        return stringArrayList;
    }
    
    private List<String> getAllGrandFather(List<String> grandFatherList, Map<String, OrganizeEntity> map) {
        if (grandFatherList.isEmpty()) {
            return Collections.emptyList();
        }
        List<String> list = new ArrayList<>();
        for (String string : grandFatherList) {
            if (map.containsKey(string)) {
                OrganizeEntity organizeEntity = map.get(string);
                if (!"1".equals(organizeEntity.getParentId())) {
                    list.add(organizeEntity.getParentId());
                }
            }
            
        }
        List<String> allGrandFather = getAllGrandFather(list, map);
        grandFatherList.addAll(allGrandFather);
        return grandFatherList;
    }
    
    private List<String> findFatherPositionList(List<String> collect, List<PositionEntity> list) {
        
        List<String> stringArrayList = new ArrayList<>();
        List<String> grandFatherList = new ArrayList<>();
        for (String string : collect) {
            List<PositionEntity> collected = list.stream()
                    .filter(item -> item.getId().equals(string))
                    .collect(Collectors.toList());
            if (collected.isEmpty() || "-1".equals(collected.get(0).getParentId()) || StringUtil.isEmpty(
                    collected.get(0).getParentId())) {
                continue;
            }
            PositionEntity info = collected.get(0);
            grandFatherList.add(info.getParentId());
            String faId = info.getParentId() + "--" + SysParamEnum.SUBPOS.getCode();
            String grandFaId = info.getParentId() + "--" + SysParamEnum.PROGENYPOS.getCode();
            stringArrayList.add(faId);
            stringArrayList.add(grandFaId);
        }
        for (String string : grandFatherList) {
            List<PositionEntity> collected = list.stream()
                    .filter(item -> item.getId().equals(string))
                    .collect(Collectors.toList());
            if (collected.isEmpty() || "-1".equals(collected.get(0).getParentId()) || StringUtil.isEmpty(
                    collected.get(0).getParentId())) {
                continue;
            }
            PositionEntity info = collected.get(0);
            
            String gfaId = info.getParentId() + "--" + SysParamEnum.PROGENYPOS.getCode();
            stringArrayList.add(gfaId);
        }
        return stringArrayList;
    }
    
    /**
     * 获取用户所有角色
     *
     * @param userInfo 用户id
     * @return 返回用户所有角色
     */
    private List<String> getRoleIds(UserInfo userInfo) {
        return userInfo.getRoleIds()
                .stream()
                .map(item -> item + "--" + PermissionConst.ROLE)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<DocumentEntity> getInfoByIds(List<String> ids) {
        if (CollectionUtils.isNotEmpty(ids)) {
            QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(DocumentEntity::getId, ids);
            queryWrapper.lambda().eq(DocumentEntity::getEnabledMark, 1);
            queryWrapper.lambda().orderByAsc(DocumentEntity::getType).orderByDesc(DocumentEntity::getCreatorTime);
            return this.list(queryWrapper);
        }
        return new ArrayList<>();
    }
    
    @Override
    public List<DocumentShareEntity> getShareUserList(String documentId) {
        QueryWrapper<DocumentShareEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DocumentShareEntity::getDocumentId, documentId);
        return documentShareService.list(queryWrapper);
    }
    
    @Override
    public DocumentEntity getInfo(String id) {
        QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DocumentEntity::getId, id);
        return this.getOne(queryWrapper);
    }
    
    @Override
    public void delete(DocumentEntity entity) {
        entity.setDeleteTime(new Date());
        entity.setDeleteUserId(UserProvider.getUser().getUserId());
        entity.setEnabledMark(0);
        this.updateById(entity);
        
    }
    
    @Override
    public DocumentEntity create(DocumentEntity entity) {
        entity.setId(RandomUtil.uuId());
        if (StringUtils.isBlank(entity.getCreatorUserId())) {
            entity.setCreatorUserId(UserProvider.getUser().getUserId());
        }
        entity.setEnabledMark(1);
        this.save(entity);
        return entity;
    }
    
    @Override
    public boolean update(String id, DocumentEntity entity) {
        entity.setId(id);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getUser().getUserId());
        return this.updateById(entity);
    }
    
    @Override
    @DSTransactional
    public void sharecreate(DocumentShareForm documentShareForm) {
        List<String> ids = documentShareForm.getIds();
        List<String> userIds = documentShareForm.getUserIds();
        String creatorUserId = documentShareForm.getCreatorUserId();
        if (CollectionUtils.isEmpty(ids) || CollectionUtils.isEmpty(userIds)) {
            return;
        }
        for (String docId : ids) {
            DocumentEntity entity = this.getInfo(docId);
            if (entity != null) {
                //共享当前文件或者文件夹（文件夹内部文件可以直接查询）
                int n = (entity.getIsShare() == null ? 0 : entity.getIsShare()) + userIds.size();
                entity.setIsShare(n);
                entity.setShareTime(new Date());
                this.updateById(entity);
                for (String userId : userIds) {
                    DocumentShareEntity one = documentShareService.getByDocIdAndShareUserId(docId, userId);
                    if (one != null) {
                        one.setShareTime(new Date());
                        documentShareService.updateById(one);
                        continue;
                    }
                    DocumentShareEntity documentShare = new DocumentShareEntity();
                    documentShare.setId(RandomUtil.uuId());
                    documentShare.setDocumentId(docId);
                    documentShare.setShareUserId(userId);
                    documentShare.setShareTime(new Date());
                    documentShare.setCreatorUserId(creatorUserId);
                    documentShareService.save(documentShare);
                }
                // 发送消息
                sendMsg(userIds, entity);
            }
        }
    }
    
    @Override
    @DSTransactional
    public void shareCancel(List<String> documentIds) {
        for (String documentId : documentIds) {
            QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(DocumentEntity::getId, documentId);
            DocumentEntity entity = this.getOne(queryWrapper);
            if (entity != null) {
                entity.setIsShare(0);
                entity.setShareTime(new Date());
                this.updateById(entity);
                QueryWrapper<DocumentShareEntity> wrapper = new QueryWrapper<>();
                wrapper.lambda().eq(DocumentShareEntity::getDocumentId, documentId);
                documentShareService.remove(wrapper);
            }
        }
    }
    
    @Override
    @DSTransactional
    public void shareAdjustment(String id, List<String> userIds) {
        DocumentEntity entity = this.getInfo(id);
        if (entity != null) {
            entity.setIsShare(userIds.size());
            entity.setShareTime(new Date());
            this.updateById(entity);
            QueryWrapper<DocumentShareEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().eq(DocumentShareEntity::getDocumentId, entity.getId());
            documentShareService.remove(wrapper);
            for (String userId : userIds) {
                DocumentShareEntity documentShare = new DocumentShareEntity();
                documentShare.setId(RandomUtil.uuId());
                documentShare.setDocumentId(id);
                documentShare.setShareUserId(userId);
                documentShare.setShareTime(new Date());
                documentShareService.save(documentShare);
            }
            // 发送消息
            sendMsg(userIds, entity);
        }
    }
    
    private void sendMsg(List<String> userIds, DocumentEntity entity) {
        SentMessageForm msgForm = new SentMessageForm(MsgConfigCodeEnum.DOC_SHARE.get(), UserProvider.getUser(),
                userService.getUserIdList(userIds));
        Map<String, Object> map = new HashMap<>();
        String fullName = entity.getFullName();
        if (entity.getSortCode() != null && entity.getSortCode() > 0) {
            fullName = getFullName(entity);
        }
        map.put("@DocumentName", fullName);
        msgForm.setParameterMap(map);
        sendMsgApi.sendMessage(msgForm);
    }
    
    @Override
    @DSTransactional
    public void trashdelete(List<String> folderIds) {
        List<String> pathList = new ArrayList<>();
        for (String logId : folderIds) {
            DocumentLogEntity logEntity = documentLogService.getById(logId);
            DocumentEntity entity = this.getInfo(logEntity.getDocumentId());
            if (entity != null) {
                if (Objects.equals(entity.getType(), 0)) {
                    String childDocument = logEntity.getChildDocument();
                    String[] allFile = childDocument.split(",");
                    for (String item : allFile) {
                        this.removeById(item);
                    }
                } else {
                    this.removeById(logEntity.getDocumentId());
                }
                pathList.add(configValueUtil.getDocumentFilePath() + entity.getFilePath());
            }
            documentLogService.removeById(logEntity);
        }
        //先移除数据再移除文件，以便回滚（移除文件夹里面的文件也会删除所以不用递归）
        for (String path : pathList) {
            FileUtil.deleteFile(path);
        }
    }
    
    @Override
    @DSTransactional
    public void trashRecoveryConstainSrc(List<String> ids) {
        for (String logId : ids) {
            DocumentLogEntity logEntity = documentLogService.getById(logId);
            if (logEntity == null) {
                continue;
            }
            DocumentEntity entity = this.getInfo(logEntity.getDocumentId());
            if (entity != null) {
                if (!"0".equals(entity.getParentId())) {
                    //查询父级菜单是否存在，如果存在还原到原菜单里，如果不存在则放在最外层
                    DocumentEntity parentInfo = this.getInfo(entity.getParentId());
                    if (parentInfo == null) {
                        List<DocumentEntity> documentEntities = this.getInfoByName(
                                ImmutableList.of(DocumentConst.DEFAULT_FOLDER));
                        parentInfo = documentEntities.get(0);
                        entity.setParentId(parentInfo.getId());
                    }
                    List<DocumentEntity> list = this.getAllList(entity.getParentId());
                    boolean b = hasSort(list, entity);
                    if (!b) {
                        noSort(list, entity);
                    }
                    
                    Long sortCode = entity.getSortCode();
                    String fullName = entity.getFullName();
                    if (sortCode != null && sortCode != 0L) {
                        if (entity.getType() == 1) {
                            String baseName = fullName.substring(0, fullName.lastIndexOf("."));
                            String ext = fullName.substring(fullName.lastIndexOf("."));
                            String newFileName;
                            boolean a;
                            do {
                                newFileName = baseName + "(" + sortCode + ")" + ext;
                                a = this.checkName(newFileName, entity.getParentId());
                                if (a) {
                                    sortCode++;
                                }
                            } while (a);
                        } else {
                            String newFileName;
                            boolean a;
                            do {
                                newFileName = fullName + "(" + sortCode + ")";
                                a = this.checkName(newFileName, entity.getParentId());
                                if (a) {
                                    sortCode++;
                                }
                            } while (a);
                        }
                        
                        entity.setSortCode(sortCode);
                    }
                    this.updateById(entity);
                    this.trashRecovery(entity.getId(), Objects.equals(parentInfo.getEnabledMark(), 0));
                } else {
                    this.trashRecovery(entity.getId(), false);
                }
                String childDocument = logEntity.getChildDocument();
                List<String> childList = Arrays.stream(childDocument.split(","))
                        .filter(t -> !t.equals(entity.getId()))
                        .collect(Collectors.toList());
                //还原文件夹内的所有文件。
                for (String item : childList) {
                    this.trashRecovery(item, false);
                }
            }
            documentLogService.removeById(logEntity);
        }
    }
    
    @Override
    public boolean trashRecovery(String id, boolean initParent) {
        UpdateWrapper<DocumentEntity> updateWrapper = new UpdateWrapper<>();
        if (initParent) {
            updateWrapper.lambda().set(DocumentEntity::getParentId, "0");
        }
        updateWrapper.lambda().set(DocumentEntity::getEnabledMark, 1);
        updateWrapper.lambda().set(DocumentEntity::getDeleteTime, null);
        updateWrapper.lambda().set(DocumentEntity::getDeleteUserId, null);
        updateWrapper.lambda().eq(DocumentEntity::getId, id);
        return this.update(updateWrapper);
    }
    
    private List<DocumentEntity> getAllChild(DocumentEntity topDocument) {
        UserInfo user = UserProvider.getUser();
        List<DocumentEntity> childList = new ArrayList<>();
        
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        wrapper.eq(DocumentEntity::getParentId, topDocument.getId());
        wrapper.eq(DocumentEntity::getCreatorUserId, user.getUserId());
        List<DocumentEntity> directChildren = list(wrapper);
        
        if (CollUtil.isEmpty(directChildren)) {
            return childList;
        }
        
        for (DocumentEntity child : directChildren) {
            childList.add(child);
            childList.addAll(getAllChild(child));
        }
        
        return childList;
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id, String parentId) {
        String userId = UserProvider.getUser().getUserId();
        QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(DocumentEntity::getFullName, fullName)
                .eq(DocumentEntity::getEnabledMark, 1)
                .and(w -> w.eq(SuperExtendEntity::getSortCode, 0).or().isNull(SuperExtendEntity::getSortCode))
                .eq(DocumentEntity::getCreatorUserId, userId);
        queryWrapper.lambda().eq(DocumentEntity::getParentId, parentId);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(DocumentEntity::getId, id);
        }
        return this.count(queryWrapper) > 0;
    }
    
    @Override
    public void getChildSrcList(String pId, List<DocumentEntity> list, Integer enabledMark) {
        QueryWrapper<DocumentEntity> queryWrapper = new QueryWrapper<>();
        if (enabledMark != null) {
            queryWrapper.lambda().eq(DocumentEntity::getEnabledMark, enabledMark);
        }
        queryWrapper.lambda()
                .eq(DocumentEntity::getParentId, pId)
                .orderByAsc(DocumentEntity::getType)
                .orderByDesc(DocumentEntity::getCreatorTime);
        List<DocumentEntity> allList = this.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(allList)) {
            list.addAll(allList);
            for (DocumentEntity doc : allList) {
                this.getChildSrcList(doc.getId(), list, enabledMark);
            }
        }
    }
    
    @Override
    public DocumentShareEntity getShareByParentId(String parentId) {
        List<DocumentShareEntity> shareTomeList = this.getShareTomeList();
        
        return this.getDocByParentId(parentId, shareTomeList);
        
    }
    
    @Override
    public DocumentShareEntity getDocByParentId(String parentId, List<DocumentShareEntity> shareTomeList) {
        List<DocumentShareEntity> collect = shareTomeList.stream()
                .filter(t -> t.getDocumentId().equals(parentId))
                .collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(collect)) {
            return collect.get(0);
        }
        DocumentEntity info = this.getInfo(parentId);
        return getDocByParentId(info.getParentId(), shareTomeList);
    }
    
    @Override
    public boolean moveTo(String id, String toId) {
        DocumentEntity entity = this.getInfo(id);
        if (!entity.getParentId().equals(toId)) {
            List<DocumentEntity> list = this.getAllList(toId);
            boolean b = hasSort(list, entity);
            if (!b) {
                noSort(list, entity);
            }
            
            Long sortCode = entity.getSortCode();
            String fullName = entity.getFullName();
            if (sortCode != null && sortCode != 0L) {
                if (entity.getType() == 1) {
                    String baseName = fullName.substring(0, fullName.lastIndexOf("."));
                    String ext = fullName.substring(fullName.lastIndexOf("."));
                    String newFileName;
                    boolean a;
                    do {
                        newFileName = baseName + "(" + sortCode + ")" + ext;
                        a = this.checkName(newFileName, toId);
                        if (a) {
                            sortCode++;
                        }
                    } while (a);
                } else {
                    String newFileName;
                    boolean a;
                    do {
                        newFileName = fullName + "(" + sortCode + ")";
                        a = this.checkName(newFileName, toId);
                        if (a) {
                            sortCode++;
                        }
                    } while (a);
                }
                
                entity.setSortCode(sortCode);
            }
        }
        
        entity.setParentId(toId);
        this.updateById(entity);
        return true;
    }
    
    @Override
    public void copyFile(String id, String destinationId) {
        DocumentEntity entity = getInfo(id);
        List<DocumentEntity> list = this.getAllList(destinationId);
        boolean b = hasSort(list, entity);
        if (!b) {
            noSort(list, entity);
        }
        Long sortCode = entity.getSortCode();
        String fullName = entity.getFullName();
        if (sortCode != null && sortCode != 0L) {
            if (entity.getType() == 1) {
                String baseName = fullName.substring(0, fullName.lastIndexOf("."));
                String ext = fullName.substring(fullName.lastIndexOf("."));
                String newFileName;
                boolean a;
                do {
                    newFileName = baseName + "(" + sortCode + ")" + ext;
                    a = this.checkName(newFileName, destinationId);
                    if (a) {
                        sortCode++;
                    }
                } while (a);
            } else {
                String newFileName;
                boolean a;
                do {
                    newFileName = fullName + "(" + sortCode + ")";
                    a = this.checkName(newFileName, destinationId);
                    if (a) {
                        sortCode++;
                    }
                } while (a);
            }
            
            entity.setSortCode(sortCode);
        }
        
        //寻找子文档
        List<DocumentEntity> childList = getAllChild(entity).stream()
                .filter(t -> !t.getId().equals(id))
                .collect(Collectors.toList());
        childList.add(entity);
        //生成新映射关系
        Map<String, String> map = childList.stream()
                .collect(Collectors.toMap(SuperBaseEntity::getId, node -> UUID.randomUUID().toString()));
        //创建新文档
        List<DocumentEntity> documentEntityList = childList.stream().map(t -> {
            DocumentEntity newBean = JsonUtil.getJsonToBean(t, DocumentEntity.class);
            if (t.getId().equals(id)) {
                newBean.setParentId(destinationId);
            } else {
                if (map.containsKey(t.getParentId())) {
                    newBean.setParentId(map.get(t.getParentId()));
                }
            }
            if (map.containsKey(newBean.getId())) {
                newBean.setId(map.get(t.getId()));
            }
            newBean.setIsShare(0);
            newBean.setCreatorTime(new Date());
            newBean.setLastModifyTime(new Date());
            return newBean;
            
        }).collect(Collectors.toList());
        baseMapper.insertOrUpdate(documentEntityList);
    }
    
    private void noSort(List<DocumentEntity> list, DocumentEntity info) {
        if (info.getSortCode() == null || info.getSortCode() <= 0) {
            List<DocumentEntity> collect = list.stream().filter(t -> {
                String fullName;
                if (t.getSortCode() != null && t.getSortCode() > 0) {
                    fullName = getFullName(t);
                    return info.getFullName().equals(fullName);
                }
                return false;
            }).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(collect)) {
                info.setSortCode(1L);
            }
        } else {
            List<DocumentEntity> collect = list.stream().filter(t -> {
                String fullName = getFullName(info);
                if (t.getSortCode() != null && t.getSortCode() < 0) {
                    return t.getFullName().equals(fullName);
                }
                return false;
            }).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(collect)) {
                info.setFullName(getFullName(info));
                info.setSortCode(1L);
            }
        }
        
    }
    
    @Override
    public List<DocumentListVO> getRecent(String keyword) {
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotEmpty(keyword)) {
            wrapper.like(DocumentEntity::getFullName, keyword);
        }
        wrapper.eq(DocumentEntity::getType, 1);
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        wrapper.orderByDesc(DocumentEntity::getCreatorTime);
        wrapper.eq(SuperEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        List<DocumentEntity> documentEntities = baseMapper.selectList(wrapper);
        List<DocumentListVO> documentListVOList = documentEntities.stream().map(t -> {
            DocumentListVO jsonToBean = JsonUtil.getJsonToBean(t, DocumentListVO.class);
            String tagId = t.getTagId();
            getTagList(tagId, jsonToBean);
            return jsonToBean;
        }).collect(Collectors.toList());
        List<DocumentEntity> list = list();
        Map<String, DocumentEntity> collect = list.stream().collect(Collectors.toMap(DocumentEntity::getId, t -> t));
        for (DocumentListVO documentListVO : documentListVOList) {
            String fileLocation = getFileLocation(documentListVO.getParentId(), collect);
            documentListVO.setFileLocation(fileLocation);
            
        }
        return documentListVOList;
    }
    
    private void getTagList(String tagId, DocumentListVO jsonToBean) {
        if (StringUtils.isNotEmpty(tagId)) {
            String[] split = tagId.split(",");
            List<TagInfoVo> infoListByIds = tagService.getInfoListByIds(
                    Arrays.stream(split).collect(Collectors.toList()));
            jsonToBean.setTags(infoListByIds);
        }
    }
    
    private String getFileLocation(String parentId, Map<String, DocumentEntity> collect) {
        
        if (StringUtils.isNotEmpty(parentId) && !"0".equals(parentId)) {
            DocumentEntity documentEntity = collect.get(parentId);
            if (BeanUtil.isEmpty(documentEntity)) {
                return "";
            }
            String fileLocation = getFileLocation(documentEntity.getParentId(), collect);
            if (StringUtils.isNotEmpty(fileLocation)) {
                return fileLocation + "/" + documentEntity.getFullName();
            } else {
                return documentEntity.getFullName();
            }
            
        } else if (StringUtils.isNotEmpty(parentId) && "0".equals(parentId)) {
            return "";
        }
        return "";
    }
    
    @Override
    public List<DocumentListVO> getPictureOrDocument(String keyword, String type, String tags) {
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        if ("img".equals(type)) {
            String[] split = imageTypes.split(",");
            wrapper.in(DocumentEntity::getFileExtension, Arrays.stream(split).collect(Collectors.toList()));
        } else if ("doc".equals(type)) {
            String[] split = documentTypes.split(",");
            wrapper.in(DocumentEntity::getFileExtension, Arrays.stream(split).collect(Collectors.toList()));
        }
        
        if (StringUtils.isNotEmpty(tags)) {
            String[] split = tags.split(",");
            for (String tag : split) {
                wrapper.like(DocumentEntity::getTagId, tag);
            }
        }
        
        if (StringUtils.isNotEmpty(keyword)) {
            wrapper.like(DocumentEntity::getFullName, keyword);
        }
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        wrapper.eq(SuperEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        wrapper.orderByDesc(DocumentEntity::getCreatorTime);
        List<DocumentEntity> documentEntities = baseMapper.selectList(wrapper);
        
        List<DocumentEntity> list = list();
        Map<String, DocumentEntity> collect = list.stream().collect(Collectors.toMap(DocumentEntity::getId, t -> t));
        if (CollectionUtils.isNotEmpty(documentEntities)) {
            return documentEntities.stream().map(t -> {
                DocumentListVO jsonToBean = JsonUtil.getJsonToBean(t, DocumentListVO.class);
                String fileLocation = getFileLocation(t.getParentId(), collect);
                jsonToBean.setFileLocation(fileLocation);
                getTagList(t.getTagId(), jsonToBean);
                return jsonToBean;
            }).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }
    
    @Override
    public List<DocumentEntity> getListByIds(List<String> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(DocumentEntity::getId, ids);
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public List<DocumentEntity> getInfoByName(List<String> names) {
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(DocumentEntity::getFullName, names);
        wrapper.eq(DocumentEntity::getParentId, "0");
        return this.baseMapper.selectList(wrapper);
        
    }
    
    @Override
    public List<String> getSystemIcon(String tag) {
        String type;
        switch (tag.toLowerCase()) {
            case FileTypeConstant.AVATAR:
                type = FileTypeConstant.AVATAR;
                break;
            case FileTypeConstant.PROJECTLOGO:
                type = FileTypeConstant.PROJECTLOGO;
                break;
            case FileTypeConstant.AIMODELICON:
                type = FileTypeConstant.AIMODELICON;
                break;
            case FileTypeConstant.DATABASEICON:
                type = FileTypeConstant.DATABASEICON;
                break;
            default:
                return Collections.emptyList();
            
        }
        
        List<FileListVO> fileList = FileUploadUtils.getFileList(
                new FileParameter().setRemotePath(type).setRecursive(true));
        
        return fileList.stream().map(t -> {
            String name = t.getFileName();
            return "/api/file/Image/" + type + "/" + name;
        }).collect(Collectors.toList());
    }
    
    @Override
    public List<String> getIconListByTag(String tag) {
        TagEntity tagEntity = tagService.getInfoByEnCode(tag);
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DocumentEntity::getTagId, tagEntity.getId());
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        wrapper.eq(SuperEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        return baseMapper.selectList(wrapper).stream().map(DocumentEntity::getUploaderUrl).collect(Collectors.toList());
    }
    
    @Override
    public List<DocumentEntity> getListByTypeAndParentId(String parentId, Integer type) {
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DocumentEntity::getParentId, parentId);
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        wrapper.eq(SuperEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        wrapper.eq(DocumentEntity::getType, type);
        wrapper.gt(SuperExtendEntity::getSortCode, 0L);
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public boolean checkName(String newFileName, String parentId) {
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DocumentEntity::getFullName, newFileName);
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        wrapper.eq(SuperEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        wrapper.and(w -> w.eq(SuperExtendEntity::getSortCode, 0L).or().isNull(SuperExtendEntity::getSortCode));
        wrapper.eq(DocumentEntity::getParentId, parentId);
        
        return baseMapper.selectCount(wrapper) > 0;
    }
    
    @Override
    public boolean checkRealName(String fileName, String parentId, long sortCode) {
        LambdaQueryWrapper<DocumentEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DocumentEntity::getFullName, fileName);
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        wrapper.eq(SuperEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        wrapper.eq(SuperExtendEntity::getSortCode, sortCode);
        wrapper.eq(DocumentEntity::getParentId, parentId);
        
        LambdaQueryWrapper<DocumentEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        queryWrapper.eq(SuperEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        queryWrapper.eq(DocumentEntity::getType, 1);
        queryWrapper.gt(SuperExtendEntity::getSortCode, 0L);
        queryWrapper.eq(DocumentEntity::getParentId, parentId);
        List<DocumentEntity> list = baseMapper.selectList(queryWrapper);
        if (CollUtil.isEmpty(list)) {
            return baseMapper.selectCount(wrapper) > 0;
        }
        if (sortCode != 0L) {
            fileName = fileName.substring(0, fileName.lastIndexOf(".")) + "(" + sortCode + ")" + fileName.substring(
                    fileName.lastIndexOf("."));
        }
        List<String> collect = list.stream().map(t -> {
            String fullName = t.getFullName();
            Long tSortCode = t.getSortCode();
            if (fullName.contains(".")) {
                fullName =
                        fullName.substring(0, fullName.lastIndexOf(".")) + "(" + tSortCode + ")" + fullName.substring(
                                fullName.lastIndexOf("."));
                return fullName;
            }
            return fullName;
        }).collect(Collectors.toList());
        return baseMapper.selectCount(wrapper) > 0 || collect.contains(fileName);
    }
    
    @Override
    public List<Map<String, Object>> getFlowFile(FlowFileModel model) {
        String userId = model.getUserId();
        String templateId = model.getTemplateId();
        
        QueryWrapper<DocumentShareEntity> shareWrapper = new QueryWrapper<>();
        shareWrapper.lambda().like(DocumentShareEntity::getShareUserId, userId);
        List<DocumentShareEntity> shareList = documentShareService.list(shareWrapper);
        List<String> docIds = new ArrayList<>();
        if (CollUtil.isNotEmpty(shareList)) {
            docIds = shareList.stream().map(DocumentShareEntity::getDocumentId).collect(Collectors.toList());
        }
        QueryWrapper<DocumentEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(DocumentEntity::getEnabledMark, 1).like(DocumentEntity::getDescription, templateId);
        List<String> finalDocIds = docIds;
        wrapper.lambda().and(t -> {
            t.eq(DocumentEntity::getCreatorUserId, userId);
            if (!finalDocIds.isEmpty()) {
                t.or(e -> e.in(DocumentEntity::getId, finalDocIds));
            }
        });
        
        wrapper.lambda().orderByDesc(DocumentEntity::getCreatorTime);
        Page<DocumentEntity> page = this.page(new Page<>(1, 5), wrapper);
        List<DocumentEntity> documentList = page.getRecords();
        List<Map<String, Object>> list = new ArrayList<>();
        if (!documentList.isEmpty()) {
            for (DocumentEntity document : documentList) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", document.getId());
                map.put("fileName", document.getFullName());
                map.put("fileDate", document.getCreatorTime());
                map.put("uploaderUrl", document.getUploaderUrl());
                list.add(map);
            }
        }
        return list;
    }
}

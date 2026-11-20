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
package com.kingcmaioa.permission.service.impl;

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.CodeConst;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.emnus.SysParamEnum;
import com.kingcmaioa.permission.entity.AuthorizeEntity;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PermissionGroupEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.RoleRelationEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.permission.mapper.AuthorizeMapper;
import com.kingcmaioa.permission.mapper.OrganizeMapper;
import com.kingcmaioa.permission.mapper.PermissionGroupMapper;
import com.kingcmaioa.permission.mapper.PositionMapper;
import com.kingcmaioa.permission.mapper.RoleRelationMapper;
import com.kingcmaioa.permission.mapper.UserRelationMapper;
import com.kingcmaioa.permission.model.permissiongroup.PaginationPermissionGroup;
import com.kingcmaioa.permission.service.CodeNumService;
import com.kingcmaioa.permission.service.PermissionGroupService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PermissionGroupServiceImpl extends SuperServiceImpl<PermissionGroupMapper, PermissionGroupEntity>
        implements PermissionGroupService {
    
    private final CodeNumService codeNumService;
    
    private final AuthorizeMapper authorizeMapper;
    
    private final PositionMapper positionMapper;
    
    private final OrganizeMapper organizeMapper;
    
    private final RoleRelationMapper roleRelationMapper;
    
    private final UserRelationMapper userRelationMapper;
    
    @Override
    public List<PermissionGroupEntity> list(PaginationPermissionGroup pagination) {
        return this.baseMapper.list(pagination);
    }
    
    @Override
    public List<PermissionGroupEntity> list(boolean filterEnabledMark, List<String> ids) {
        return this.baseMapper.list(filterEnabledMark, ids);
    }
    
    @Override
    public List<PermissionGroupEntity> list(List<String> ids) {
        return this.baseMapper.list(ids);
    }
    
    @Override
    public PermissionGroupEntity info(String id) {
        return this.baseMapper.info(id);
    }
    
    @Override
    public boolean create(PermissionGroupEntity entity) {
        if (StringUtil.isEmpty(entity.getEnCode())) {
            entity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.QXJH),
                    code -> this.isExistByEnCode(code, null)));
        }
        return this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, PermissionGroupEntity entity) {
        if (StringUtil.isEmpty(entity.getEnCode())) {
            entity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.QXJH),
                    code -> this.isExistByEnCode(code, null)));
        }
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public boolean delete(PermissionGroupEntity entity) {
        return this.baseMapper.delete(entity);
    }
    
    @Override
    public boolean isExistByFullName(String id, PermissionGroupEntity entity) {
        return this.baseMapper.isExistByFullName(id, entity);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    public PermissionGroupEntity permissionMember(String id) {
        return this.baseMapper.permissionMember(id);
    }
    
    @Override
    public List<PermissionGroupEntity> getPermissionGroupByObjectId(String objectId, String objectType) {
        List<PermissionGroupEntity> permissionGroupEntities = this.list(true, null)
                .stream()
                .filter(t -> StringUtil.isNotEmpty(t.getPermissionMember()))
                .collect(Collectors.toList());
        String id = objectId + "--" + objectType;
        return permissionGroupEntities.stream()
                .filter(entity -> entity.getPermissionMember().contains(id))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<String> setAuthByIds(String id, List<String> ids) {
        List<AuthorizeEntity> hasAuthList = authorizeMapper.getListByObjectId(Collections.singletonList(id));
        Set<String> orgIds = new HashSet<>();
        Set<String> posIds = new HashSet<>();
        Set<String> roleIds = new HashSet<>();
        Set<String> objectIds = new HashSet<>();
        for (String s : ids) {
            if (s.contains("--")) {
                String[] split = s.split("--");
                String thisId = split[0];
                String thisType = split[1];
                if (SysParamEnum.ORG.getCode().equals(thisType)) {
                    orgIds.add(thisId);
                }
                if (SysParamEnum.POS.getCode().equals(thisType)) {
                    posIds.add(thisId);
                }
                if (SysParamEnum.ROLE.getCode().equals(thisType)) {
                    roleIds.add(thisId);
                }
            }
        }
        List<PositionEntity> posList = positionMapper.getListByIds(new ArrayList<>(posIds));
        for (PositionEntity item : posList) {
            posIds.addAll(Arrays.asList(item.getPositionIdTree().split(",")));
            orgIds.add(item.getOrganizeId());
        }
        
        List<OrganizeEntity> orgList = organizeMapper.getListByIds(new ArrayList<>(orgIds));
        for (OrganizeEntity item : orgList) {
            orgIds.addAll(Arrays.asList(item.getOrganizeIdTree().split(",")));
        }
        objectIds.addAll(posIds);
        objectIds.addAll(orgIds);
        objectIds.addAll(roleIds);
        addAuthList(posIds, hasAuthList, PermissionConst.POSITION);
        addAuthList(orgIds, hasAuthList, PermissionConst.ORGANIZE);
        addAuthList(roleIds, hasAuthList, PermissionConst.ROLE);
        
        Set<String> userIds = roleRelationMapper.getListByRoleId(new ArrayList<>(roleIds), null)
                .stream()
                .map(RoleRelationEntity::getObjectId)
                .collect(Collectors.toSet());
        List<String> orgUser = userRelationMapper.getListByObjectIdAll(new ArrayList<>(objectIds))
                .stream()
                .map(UserRelationEntity::getUserId)
                .collect(Collectors.toList());
        userIds.addAll(orgUser);
        return new ArrayList<>(userIds);
    }
    
    /**
     * 添加权限
     *
     */
    private void addAuthList(Set<String> roleIds, List<AuthorizeEntity> hasAuthList, String role) {
        for (String objectId : roleIds) {
            List<AuthorizeEntity> thisAuth = authorizeMapper.getListByObjectId(objectId, null);
            Set<String> list2Keys = thisAuth.stream()
                    .map(item -> item.getItemId() + "|" + item.getItemType())
                    .collect(Collectors.toSet());
            hasAuthList.forEach(t -> {
                if (StringUtil.isEmpty(t.getItemId())) {
                    return;
                }
                if (!list2Keys.contains(t.getItemId() + "|" + t.getItemType())) {
                    AuthorizeEntity authorizeEntity = new AuthorizeEntity();
                    authorizeEntity.setId(RandomUtil.uuId());
                    authorizeEntity.setObjectId(objectId);
                    authorizeEntity.setObjectType(role);
                    authorizeEntity.setItemType(t.getItemType());
                    authorizeEntity.setItemId(t.getItemId());
                    authorizeMapper.insert(authorizeEntity);
                }
            });
        }
    }
}

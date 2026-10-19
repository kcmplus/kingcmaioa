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

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.CodeConst;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.permission.entity.AuthorizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.RoleEntity;
import com.kingcmaioa.permission.entity.StandingEntity;
import com.kingcmaioa.permission.mapper.AuthorizeMapper;
import com.kingcmaioa.permission.mapper.PositionMapper;
import com.kingcmaioa.permission.mapper.RoleMapper;
import com.kingcmaioa.permission.mapper.StandingMapper;
import com.kingcmaioa.permission.model.standing.StandingModel;
import com.kingcmaioa.permission.model.standing.StandingPagination;
import com.kingcmaioa.permission.service.CodeNumService;
import com.kingcmaioa.permission.service.StandingService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 身份管理impl
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/3/4 18:24:09
 */
@Service
@RequiredArgsConstructor
public class StandingServiceImpl extends SuperServiceImpl<StandingMapper, StandingEntity> implements StandingService {
    
    private final CodeNumService codeNumService;
    
    private final RoleMapper roleMapper;
    
    private final PositionMapper positionMapper;
    
    private final AuthorizeMapper authorizeMapper;
    
    @Override
    public List<StandingEntity> getList(StandingPagination pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public void crete(StandingEntity entity) {
        if (StringUtil.isEmpty(entity.getEnCode())) {
            entity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.SF),
                    code -> this.isExistByEnCode(code, null)));
        }
        this.baseMapper.crete(entity);
    }
    
    @Override
    public Boolean update(String id, StandingEntity entity) {
        if (StringUtil.isEmpty(entity.getEnCode())) {
            entity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.SF),
                    code -> this.isExistByEnCode(code, null)));
        }
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public StandingEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void delete(StandingEntity entity) {
        this.baseMapper.deleteById(entity);
        //绑定关系删除
        authorizeMapper.deleteByItemIds(Collections.singletonList(entity.getId()));
    }
    
    @Override
    public Boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public Boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    public List<StandingEntity> getListByIds(List<String> idList) {
        return this.baseMapper.getListByIds(idList);
    }
    
    @Override
    public List<RoleEntity> getRolePage(StandingPagination pagination) {
        MPJLambdaWrapper<RoleEntity> queryWrapper = JoinWrappers.lambda(RoleEntity.class);
        queryWrapper.leftJoin(AuthorizeEntity.class, AuthorizeEntity::getObjectId, RoleEntity::getId);
        queryWrapper.selectAll(RoleEntity.class);
        if (!StringUtil.isEmpty(pagination.getKeyword())) {
            queryWrapper.and(t -> t.like(RoleEntity::getEnCode, pagination.getKeyword())
                    .or()
                    .like(RoleEntity::getFullName, pagination.getKeyword()));
        }
        queryWrapper.eq(AuthorizeEntity::getItemId, pagination.getId());
        queryWrapper.eq(AuthorizeEntity::getObjectType, PermissionConst.ROLE);
        queryWrapper.isNotNull(RoleEntity::getId);
        
        queryWrapper.orderByAsc(RoleEntity::getGlobalMark).orderByDesc(AuthorizeEntity::getId);
        Page<RoleEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<RoleEntity> data = roleMapper.selectJoinPage(page, RoleEntity.class, queryWrapper);
        return pagination.setData(data.getRecords(), page.getTotal());
    }
    
    @Override
    public List<PositionEntity> getPosPage(StandingPagination pagination) {
        MPJLambdaWrapper<PositionEntity> queryWrapper = JoinWrappers.lambda(PositionEntity.class);
        queryWrapper.leftJoin(AuthorizeEntity.class, AuthorizeEntity::getObjectId, PositionEntity::getId);
        queryWrapper.selectAll(PositionEntity.class);
        if (!StringUtil.isEmpty(pagination.getKeyword())) {
            queryWrapper.and(t -> t.like(PositionEntity::getEnCode, pagination.getKeyword())
                    .or()
                    .like(PositionEntity::getFullName, pagination.getKeyword()));
        }
        queryWrapper.eq(AuthorizeEntity::getItemId, pagination.getId());
        queryWrapper.eq(AuthorizeEntity::getObjectType, PermissionConst.POSITION);
        queryWrapper.isNotNull(PositionEntity::getId);
        
        queryWrapper.orderByDesc(AuthorizeEntity::getId);
        Page<PositionEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<PositionEntity> data = positionMapper.selectJoinPage(page, PositionEntity.class, queryWrapper);
        return pagination.setData(data.getRecords(), page.getTotal());
    }
    
    @Override
    public List<StandingModel> getByObjectIds(List<String> objectIds) {
        //获取用户所有权限
        List<AuthorizeEntity> authorizeList = authorizeMapper.getListByObjectId(objectIds);
        List<AuthorizeEntity> standingList = authorizeList.stream()
                .filter(t -> PermissionConst.STAND.equals(t.getItemType()))
                .collect(Collectors.toList());
        List<String> standingIds = standingList.stream().map(AuthorizeEntity::getItemId).collect(Collectors.toList());
        Map<String, List<AuthorizeEntity>> collect = standingList.stream()
                .collect(Collectors.groupingBy(AuthorizeEntity::getItemId));
        List<StandingEntity> listByIds = this.getListByIds(standingIds);
        List<StandingModel> list = JsonUtil.getJsonToList(listByIds, StandingModel.class);
        for (StandingModel item : list) {
            List<AuthorizeEntity> all = collect.get(item.getId());
            List<String> posIds = all.stream()
                    .filter(t -> PermissionConst.POSITION.equals(t.getObjectType()))
                    .map(AuthorizeEntity::getObjectId)
                    .collect(Collectors.toList());
            List<String> roleIds = all.stream()
                    .filter(t -> PermissionConst.ROLE.equals(t.getObjectType()))
                    .map(AuthorizeEntity::getObjectId)
                    .collect(Collectors.toList());
            List<String> listPos = new ArrayList<>(posIds);
            listPos.retainAll(objectIds);
            item.setPosIds(listPos);
            List<String> listRole = new ArrayList<>(roleIds);
            listRole.retainAll(objectIds);
            item.setRoleIds(listRole);
        }
        return list;
    }
}

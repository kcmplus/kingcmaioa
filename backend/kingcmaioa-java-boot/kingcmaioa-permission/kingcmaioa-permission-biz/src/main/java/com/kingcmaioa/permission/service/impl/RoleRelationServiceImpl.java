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

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.RoleEntity;
import com.kingcmaioa.permission.entity.RoleRelationEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.permission.mapper.PositionMapper;
import com.kingcmaioa.permission.mapper.RoleMapper;
import com.kingcmaioa.permission.mapper.RoleRelationMapper;
import com.kingcmaioa.permission.mapper.UserMapper;
import com.kingcmaioa.permission.mapper.UserRelationMapper;
import com.kingcmaioa.permission.model.position.PosConModel;
import com.kingcmaioa.permission.model.rolerelaiton.AddRolesForm;
import com.kingcmaioa.permission.model.rolerelaiton.RoleListPage;
import com.kingcmaioa.permission.model.rolerelaiton.RoleRelationForm;
import com.kingcmaioa.permission.model.rolerelaiton.RoleRelationOrgVo;
import com.kingcmaioa.permission.model.rolerelaiton.RoleRelationPage;
import com.kingcmaioa.permission.model.rolerelaiton.RoleRelationUserVo;
import com.kingcmaioa.permission.service.RoleRelationService;
import com.kingcmaioa.permission.util.UserUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 用户关系
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@Service
@RequiredArgsConstructor
public class RoleRelationServiceImpl extends SuperServiceImpl<RoleRelationMapper, RoleRelationEntity>
        implements RoleRelationService {
    
    private final UserUtil userUtil;
    
    private final UserMapper userMapper;
    
    private final PositionMapper positionMapper;
    
    private final UserRelationMapper userRelationMapper;
    
    private final RoleMapper roleMapper;
    
    @Override
    public List<RoleRelationEntity> getListPage(RoleListPage pagination) {
        return this.baseMapper.getListPage(pagination);
    }
    
    @Override
    public List<RoleRelationUserVo> getUserPage(RoleRelationPage pagination) {
        return this.baseMapper.getUserPage(pagination);
    }
    
    @Override
    public List<RoleRelationOrgVo> getOrgPage(RoleRelationPage pagination) {
        return this.baseMapper.getOrgPage(pagination);
    }
    
    @Override
    public List<RoleRelationOrgVo> getPosPage(RoleRelationPage pagination) {
        return this.baseMapper.getPosPage(pagination);
    }
    
    @Override
    public List<RoleRelationEntity> getListByObjectId(String objectId, String objectType) {
        return this.baseMapper.getListByObjectId(objectId, objectType);
    }
    
    @Override
    public List<RoleRelationEntity> getListByObjectId(List<String> objectId, String objectType) {
        return this.baseMapper.getListByObjectId(objectId, objectType);
    }
    
    @Override
    public List<RoleRelationEntity> getListByRoleId(String roleId, String objectType) {
        return this.baseMapper.getListByRoleId(roleId, objectType);
    }
    
    @Override
    public List<RoleRelationEntity> getListByRoleId(List<String> roleId, String objectType) {
        return this.baseMapper.getListByRoleId(roleId, objectType);
    }
    
    @Override
    public ActionResult<Object> roleAddObjectIds(RoleRelationForm form) {
        if (CollUtil.isEmpty(form.getIds())) {
            return ActionResult.fail(MsgCode.SYS134.get());
        }
        String roleId = form.getRoleId();
        RoleEntity info = roleMapper.getInfo(roleId);
        if (info == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        
        String type = form.getType();
        List<String> ids = new ArrayList<>(form.getIds());
        List<String> errList1 = new ArrayList<>();
        List<String> objectIds = new ArrayList<>();
        
        //角色-移除数据库已有数据。
        List<RoleRelationEntity> listByRoleId = this.getListByRoleId(roleId, type);
        Set<String> roleSet = listByRoleId.stream().map(RoleRelationEntity::getObjectId).collect(Collectors.toSet());
        Set<String> adminIds = userMapper.getAdminList().stream().map(UserEntity::getId).collect(Collectors.toSet());
        ids = ids.stream().filter(t -> !roleSet.contains(t)).collect(Collectors.toList());
        
        //用户角色约束判断
        PosConModel posConModel = new PosConModel();
        if (Objects.equals(info.getIsCondition(), 1)) {
            posConModel = JsonUtil.getJsonToBean(info.getConditionJson(), PosConModel.class);
            posConModel.init();
        }
        //用户基数限制
        if (posConModel.getNumFlag() && (!ids.isEmpty() && posConModel.getUserNum() <= roleSet.size())) {
            return ActionResult.fail(MsgCode.SYS135.get(MsgCode.PS006.get()));
        }
        
        for (String objectId : ids) {
            if (adminIds.contains(objectId)) {
                errList1.add("超管不能添加");
            } else {
                List<String> errList2 = checkRole(objectId, type, roleId, posConModel);
                if (errList2.isEmpty()) {
                    //达到用户基数限制跳出循环
                    if (posConModel.getNumFlag() && posConModel.getUserNum() <= (objectIds.size() + roleSet.size())) {
                        errList1.add(MsgCode.SYS135.get(MsgCode.PS006.get()));
                        break;
                    }
                    objectIds.add(objectId);
                    setEntity(objectId, roleId, type);
                } else {
                    errList1.addAll(errList2);
                }
            }
            
        }
        //修改关系-相关用户踢下线
        this.delCurUser(type, objectIds);
        
        if (CollUtil.isNotEmpty(errList1) && CollUtil.isNotEmpty(objectIds)) {
            return ActionResult.success(MsgCode.SYS139.get());
        } else if (CollUtil.isNotEmpty(errList1)) {
            return ActionResult.fail(MsgCode.DB019.get());
        }
        return ActionResult.success(MsgCode.SU018.get());
    }
    
    private void setEntity(String objectId, String roleId, String type) {
        RoleRelationEntity entity = new RoleRelationEntity();
        entity.setId(RandomUtil.uuId());
        entity.setObjectId(objectId);
        entity.setRoleId(roleId);
        entity.setObjectType(type);
        this.save(entity);
    }
    
    private @NotNull List<String> checkRole(String objectId, String type, String roleId, PosConModel posConModel) {
        List<String> errList2 = new ArrayList<>();
        
        //角色约束判断
        if (PermissionConst.USER.equals(type)) {
            List<RoleRelationEntity> userRoleList = this.getListByObjectId(objectId, PermissionConst.USER);
            List<String> thisUserRole = userRoleList.stream()
                    .map(RoleRelationEntity::getRoleId)
                    .collect(Collectors.toList());
            List<RoleEntity> roleList = roleMapper.getListByIds(thisUserRole);
            //用户现有角色和当前互斥
            for (RoleEntity role : roleList) {
                if (Objects.equals(role.getIsCondition(), 1)) {
                    PosConModel conModelP = JsonUtil.getJsonToBean(role.getConditionJson(), PosConModel.class);
                    conModelP.init();
                    if (conModelP.getMutualExclusionFlag() && conModelP.getMutualExclusion().contains(roleId)) {
                        errList2.add(MsgCode.SYS137.get());
                    }
                }
            }
            //互斥
            if (posConModel.getMutualExclusionFlag() && posConModel.getMutualExclusion()
                    .stream()
                    .anyMatch(thisUserRole::contains)) {
                errList2.add(MsgCode.SYS137.get());
            }
            //先决
            if (posConModel.getPrerequisiteFlag() && !new HashSet<>(thisUserRole).containsAll(
                    posConModel.getPrerequisite())) {
                errList2.add(MsgCode.SYS138.get());
            }
        }
        return errList2;
    }
    
    @Override
    public void delete(RoleRelationForm form) {
        List<RoleRelationEntity> list = this.baseMapper.getListByForm(form);
        if (CollUtil.isEmpty(list)) {
            return;
        }
        for (RoleRelationEntity item : list) {
            this.removeById(item);
        }
        //一次移除只能是用类型数据
        List<String> objectIds = list.stream().map(RoleRelationEntity::getObjectId).collect(Collectors.toList());
        //修改关系-相关用户踢下线
        this.delCurUser(form.getType(), objectIds);
    }
    
    @Override
    public void objectAddRoles(AddRolesForm form) {
        this.baseMapper.objectAddRoles(form);
        this.delCurUser(form.getType(), Collections.singletonList(form.getObjectId()));
    }
    
    @Override
    public void objectDeleteRoles(AddRolesForm form) {
        this.baseMapper.objectDeleteRoles(form);
        this.delCurUser(form.getType(), Collections.singletonList(form.getObjectId()));
    }
    
    private void delCurUser(String type, List<String> objectIds) {
        //修改关系-相关用户踢下线
        List<String> userIds = new ArrayList<>();
        if (PermissionConst.USER.equals(type)) {
            userIds.addAll(objectIds);
        }
        if (PermissionConst.POSITION.equals(type)) {
            List<PositionEntity> listByOrgIds = positionMapper.getListByIds(objectIds);
            List<String> positionIds = listByOrgIds.stream().map(PositionEntity::getId).collect(Collectors.toList());
            List<UserRelationEntity> listByObjectIdAll = userRelationMapper.getListByObjectIdAll(positionIds);
            userIds.addAll(listByObjectIdAll.stream().map(UserRelationEntity::getUserId).collect(Collectors.toList()));
        }
        if (CollUtil.isNotEmpty(userIds)) {
            userUtil.delCurUser(MsgCode.PS010.get(), userIds);
        }
    }
}

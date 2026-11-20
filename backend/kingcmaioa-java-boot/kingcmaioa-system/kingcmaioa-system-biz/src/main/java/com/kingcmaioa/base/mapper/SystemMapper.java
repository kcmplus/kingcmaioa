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
package com.kingcmaioa.base.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.model.AppAuthorizationModel;
import com.kingcmaioa.base.model.base.SystemPageVO;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.permission.model.user.WorkHandoverModel;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 系统
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Mapper
public interface SystemMapper extends SuperMapper<SystemEntity> {
    
    default List<SystemEntity> getList() {
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemEntity::getEnabledMark, 1);
        queryWrapper.lambda().orderByAsc(SystemEntity::getSortCode).orderByDesc(SystemEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<SystemEntity> getList(SystemPageVO pageVO) {
        UserInfo user = UserProvider.getUser();
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        String keyword = pageVO.getKeyword();
        if (StringUtil.isNotEmpty(keyword)) {
            queryWrapper.lambda()
                    .and(t -> t.like(SystemEntity::getFullName, keyword)
                            .or()
                            .like(SystemEntity::getEnCode, keyword)
                            .or()
                            .like(SystemEntity::getDescription, keyword));
        }
        // 过滤掉系统应用
        if (pageVO.isFilterMain()) {
            queryWrapper.lambda().ne(SystemEntity::getIsMain, 1);
        }
        //判断标签选择
        if (StringUtils.isNotEmpty(pageVO.getTagId()) && !"-1".equals(pageVO.getTagId())) {
            queryWrapper.lambda().like(SystemEntity::getTagId, pageVO.getTagId());
        }
        //判断权限列表
        if (pageVO.getType() != null) {
            if (Boolean.TRUE.equals(user.getIsDevRole())) {
                if (Objects.equals(pageVO.getType(), 1)) {
                    queryWrapper.lambda()
                            .and(t -> t.eq(SystemEntity::getUserId, user.getUserId())
                                    .or()
                                    .like(SystemEntity::getAuthorizeId, user.getUserId())
                                    .or()
                                    .eq(SystemEntity::getAuthorizeId, PermissionConst.ALL_DEV_USER));
                } else if (Objects.equals(pageVO.getType(), 2)) {
                    queryWrapper.lambda().eq(SystemEntity::getUserId, user.getUserId());
                } else if (Objects.equals(pageVO.getType(), 3)) {
                    queryWrapper.lambda().ne(SystemEntity::getUserId, user.getUserId());
                    queryWrapper.lambda()
                            .and(t -> t.like(SystemEntity::getAuthorizeId, user.getUserId())
                                    .or()
                                    .eq(SystemEntity::getAuthorizeId, PermissionConst.ALL_DEV_USER));
                }
            } else {
                if (Objects.equals(pageVO.getType(), 3)) {
                    return Collections.emptyList();
                }
                if (Boolean.FALSE.equals(user.getIsAdministrator()) || Objects.equals(pageVO.getType(), 2)) {
                    queryWrapper.lambda().eq(SystemEntity::getUserId, user.getUserId());
                }
            }
        }
        if ("DESC".equalsIgnoreCase(pageVO.getSort())) {
            //降序
            queryWrapper.lambda().orderByDesc(SystemEntity::getCreatorTime);
        } else {
            //升序
            queryWrapper.lambda().orderByAsc(SystemEntity::getCreatorTime);
        }
        return this.selectList(queryWrapper);
    }
    
    default List<SystemEntity> getListByIdsKey(List<String> ids, String keyword, String tagId) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(SystemEntity::getId, ids);
        boolean flag = false;
        if (StringUtil.isNotEmpty(keyword)) {
            flag = true;
            queryWrapper.lambda()
                    .and(t -> t.like(SystemEntity::getFullName, keyword)
                            .or()
                            .like(SystemEntity::getEnCode, keyword)
                            .or()
                            .like(SystemEntity::getDescription, keyword));
        }
        
        if (StringUtils.isNotEmpty(tagId) && !"-1".equals(tagId)) {
            queryWrapper.lambda().eq(SystemEntity::getTagId, tagId);
        }
        if (flag) {
            queryWrapper.lambda().orderByDesc(SystemEntity::getLastModifyTime);
        } else {
            queryWrapper.lambda().orderByAsc(SystemEntity::getSortCode).orderByDesc(SystemEntity::getCreatorTime);
        }
        return this.selectList(queryWrapper);
    }
    
    default SystemEntity getInfo(String id) {
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default Boolean isExistFullName(String id, String fullName) {
        if (StringUtil.isEmpty(fullName)) {
            return false;
        }
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemEntity::getFullName, fullName);
        if (StringUtil.isNotEmpty(id)) {
            queryWrapper.lambda().ne(SystemEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default Boolean isExistEnCode(String id, String enCode) {
        if (StringUtil.isEmpty(enCode)) {
            return false;
        }
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemEntity::getEnCode, enCode);
        if (StringUtil.isNotEmpty(id)) {
            queryWrapper.lambda().ne(SystemEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default Boolean create(SystemEntity entity) {
        String userId = UserProvider.getUser().getUserId();
        if (StringUtil.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setIsMain(0);
        entity.setCreatorUserId(userId);
        entity.setCreatorTime(new Date());
        entity.setUserId(userId);
        return SqlHelper.retBool(this.insert(entity));
    }
    
    default Boolean update(String id, SystemEntity entity) {
        entity.setId(id);
        if (entity.getIsMain() == null) {
            entity.setIsMain(0);
        }
        entity.setLastModifyUserId(UserProvider.getUser().getUserId());
        entity.setLastModifyTime(new Date());
        return SqlHelper.retBool(this.updateById(entity));
    }
    
    default List<SystemEntity> getListByIds(List<String> list, List<String> moduleAuthorize) {
        List<SystemEntity> systemList = new ArrayList<>(16);
        if (!list.isEmpty()) {
            QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
            if (moduleAuthorize != null && !moduleAuthorize.isEmpty()) {
                queryWrapper.lambda().notIn(SystemEntity::getId, moduleAuthorize);
            }
            queryWrapper.lambda().in(SystemEntity::getId, list);
            queryWrapper.lambda().eq(SystemEntity::getEnabledMark, 1);
            queryWrapper.lambda().orderByAsc(SystemEntity::getSortCode).orderByDesc(SystemEntity::getCreatorTime);
            return this.selectList(queryWrapper);
        }
        return systemList;
    }
    
    default List<SystemEntity> getListByIds(List<String> list, List<String> moduleAuthorize, int type) {
        List<SystemEntity> systemList = new ArrayList<>(16);
        if (!list.isEmpty()) {
            QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
            if (moduleAuthorize != null && !moduleAuthorize.isEmpty()) {
                queryWrapper.lambda().notIn(SystemEntity::getId, moduleAuthorize);
            }
            queryWrapper.lambda().in(SystemEntity::getId, list);
            if (type == 1) {
                queryWrapper.lambda().eq(SystemEntity::getEnabledMark, 1);
            }
            queryWrapper.lambda().orderByAsc(SystemEntity::getSortCode).orderByDesc(SystemEntity::getCreatorTime);
            return this.selectList(queryWrapper);
        }
        return systemList;
    }
    
    default SystemEntity getInfoByEnCode(String enCode) {
        if (StringUtil.isEmpty(enCode)) {
            return null;
        }
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemEntity::getEnCode, enCode);
        return this.selectOne(queryWrapper);
    }
    
    default List<SystemEntity> findSystemAdmin(List<String> moduleAuthorize) {
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        if (moduleAuthorize != null && !moduleAuthorize.isEmpty()) {
            queryWrapper.lambda().notIn(SystemEntity::getId, moduleAuthorize);
        }
        queryWrapper.lambda().orderByAsc(SystemEntity::getSortCode).orderByDesc(SystemEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default void workHandover(WorkHandoverModel workHandoverModel) {
        String userId = workHandoverModel.getFromId();
        List<String> appList = workHandoverModel.getAppList();
        String appHandoverUser = workHandoverModel.getAppHandoverUser();
        List<SystemEntity> listByIds = this.getListByIds(appList, null);
        for (SystemEntity entity : listByIds) {
            if (Objects.equals(entity.getUserId(), userId)) {
                entity.setUserId(appHandoverUser);
            }
            if (StringUtil.isNotEmpty(entity.getAuthorizeId())) {
                String[] userIds = entity.getAuthorizeId().split(",");
                String author = String.join(",",
                        Arrays.stream(userIds).map(s -> s.equals(userId) ? appHandoverUser : s).toArray(String[]::new));
                entity.setAuthorizeId(author);
            }
            this.updateById(entity);
        }
    }
    
    default void changeSystemAuthorizion(AppAuthorizationModel model) {
        String systemId = model.getSystemId();
        String createUserId = model.getCreateUserId();
        SystemEntity info = this.getInfo(systemId);
        
        if (StringUtil.isNotEmpty(createUserId)) {
            info.setUserId(createUserId);
        }
        this.updateById(info);
    }
    
    default List<SystemEntity> getListByCreUser(String userId) {
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemEntity::getUserId, userId);
        queryWrapper.lambda().eq(SystemEntity::getEnabledMark, 1);
        return selectList(queryWrapper);
    }
    
    default List<SystemEntity> getMainList() {
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemEntity::getEnabledMark, 1);
        queryWrapper.lambda().eq(SystemEntity::getIsMain, 1);
        queryWrapper.lambda().orderByAsc(SystemEntity::getSortCode).orderByDesc(SystemEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
}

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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.ModuleDataEntity;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.consts.DeviceType;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

/**
 * 单据规则
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Mapper
public interface ModuleDataMapper extends SuperMapper<ModuleDataEntity> {
    
    default List<ModuleDataEntity> getList(String category, List<String> moduleIds) {
        UserInfo userInfo = UserProvider.getUser();
        QueryWrapper<ModuleDataEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModuleDataEntity::getCreatorUserId, userInfo.getUserId());
        queryWrapper.lambda().eq(ModuleDataEntity::getModuleType, category);
        queryWrapper.lambda().in(ModuleDataEntity::getModuleId, moduleIds);
        return this.selectList(queryWrapper);
    }
    
    default void create(String moduleId) {
        UserInfo userInfo = UserProvider.getUser();
        boolean pc = DeviceType.PC.getDevice().equals(userInfo.getLoginDevice());
        ModuleDataEntity entity = new ModuleDataEntity();
        entity.setId(RandomUtil.uuId());
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        entity.setEnabledMark(1);
        entity.setModuleId(moduleId);
        entity.setSystemId(pc ? userInfo.getSystemId() : userInfo.getAppSystemId());
        entity.setModuleType(pc ? KingcmaioaConst.WEB : KingcmaioaConst.APP);
        this.insert(entity);
    }
    
    default ModuleDataEntity getInfo(String objectId) {
        UserInfo userInfo = UserProvider.getUser();
        boolean pc = DeviceType.PC.getDevice().equals(userInfo.getLoginDevice());
        QueryWrapper<ModuleDataEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ModuleDataEntity::getModuleId, objectId)
                .eq(ModuleDataEntity::getCreatorUserId, userInfo.getUserId());
        queryWrapper.lambda().eq(ModuleDataEntity::getModuleType, pc ? KingcmaioaConst.WEB : KingcmaioaConst.APP);
        return this.selectOne(queryWrapper);
    }
    
    default boolean isExistByObjectId(String moduleId) {
        UserInfo userInfo = UserProvider.getUser();
        boolean pc = DeviceType.PC.getDevice().equals(userInfo.getLoginDevice());
        QueryWrapper<ModuleDataEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ModuleDataEntity::getModuleId, moduleId)
                .eq(ModuleDataEntity::getModuleType, pc ? KingcmaioaConst.WEB : KingcmaioaConst.APP)
                .eq(ModuleDataEntity::getCreatorUserId, userInfo.getUserId());
        return this.selectCount(queryWrapper) > 0;
    }
    
    default void deleteByModuleId(String moduleId) {
        QueryWrapper<ModuleDataEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModuleDataEntity::getModuleId, moduleId);
        this.deleteByIds(selectList(queryWrapper));
    }
}

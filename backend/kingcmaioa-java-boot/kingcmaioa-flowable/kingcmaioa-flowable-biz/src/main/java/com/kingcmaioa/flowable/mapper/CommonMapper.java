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
package com.kingcmaioa.flowable.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.flowable.entity.CommonEntity;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/5/22 20:30
 */
@Mapper
public interface CommonMapper extends SuperMapper<CommonEntity> {
    
    default List<CommonEntity> getCommonByUserId(String userId) {
        QueryWrapper<CommonEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CommonEntity::getCreatorUserId, userId);
        return this.selectList(queryWrapper);
    }
    
    default int setCommonFLow(String flowId) {
        
        UserInfo userInfo = UserProvider.getUser();
        String userId = userInfo.getUserId();
        
        QueryWrapper<CommonEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CommonEntity::getFlowId, flowId).eq(CommonEntity::getCreatorUserId, userId);
        List<CommonEntity> list = this.selectList(queryWrapper);
        
        if (CollUtil.isNotEmpty(list)) {
            this.deleteByIds(list);
            return 2;
        } else {
            CommonEntity entity = new CommonEntity();
            entity.setId(RandomUtil.uuId());
            entity.setFlowId(flowId);
            entity.setCreatorUserId(userId);
            this.insert(entity);
        }
        return 1;
    }
    
    default void deleteFlow(String flowId) {
        if (StringUtil.isNotEmpty(flowId)) {
            QueryWrapper<CommonEntity> common = new QueryWrapper<>();
            common.lambda().eq(CommonEntity::getFlowId, flowId);
            this.delete(common);
        }
    }
}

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
import com.kingcmaioa.base.entity.DataSetRelationEntity;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 数据集关联mapper
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/7 9:15:22
 */
@Mapper
public interface DataSetRelationMapper extends SuperMapper<DataSetRelationEntity> {
    
    default List<DataSetRelationEntity> getList(String interfaceId) {
        QueryWrapper<DataSetRelationEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DataSetRelationEntity::getInterfaceId, interfaceId);
        return this.selectList(queryWrapper);
    }
    
    default List<DataSetRelationEntity> getListByObjectId(String objectId) {
        QueryWrapper<DataSetRelationEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DataSetRelationEntity::getObjectId, objectId);
        return this.selectList(queryWrapper);
    }
    
    default void saveRelation(List<String> interfaceIds, String objectId, String objectType) {
        if (StringUtil.isNotEmpty(objectId)) {
            //移除旧关联数据
            QueryWrapper<DataSetRelationEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(DataSetRelationEntity::getObjectId, objectId);
            List<DataSetRelationEntity> setList = this.selectList(queryWrapper);
            this.deleteByIds(setList);
            //添加新关联数据
            if (!CollUtil.isEmpty(interfaceIds)) {
                for (String interfaceId : interfaceIds) {
                    DataSetRelationEntity entity = new DataSetRelationEntity();
                    entity.setId(RandomUtil.uuId());
                    entity.setInterfaceId(interfaceId);
                    entity.setObjectId(objectId);
                    entity.setObjectType(objectType);
                    this.insert(entity);
                }
            }
        }
    }
}

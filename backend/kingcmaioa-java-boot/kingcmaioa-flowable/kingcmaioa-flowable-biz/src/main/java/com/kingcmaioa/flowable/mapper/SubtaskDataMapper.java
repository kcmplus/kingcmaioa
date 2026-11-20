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
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.flowable.entity.SubtaskDataEntity;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/12/6 15:32
 */
@Mapper
public interface SubtaskDataMapper extends SuperMapper<SubtaskDataEntity> {
    
    default List<SubtaskDataEntity> getList(String parentId, String parentCode) {
        QueryWrapper<SubtaskDataEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(SubtaskDataEntity::getParentId, parentId)
                .eq(SubtaskDataEntity::getNodeCode, parentCode)
                .orderByAsc(SubtaskDataEntity::getSortCode);
        return this.selectList(queryWrapper);
    }
    
    default void save(List<FlowModel> subTaskData) {
        if (CollUtil.isEmpty(subTaskData)) {
            return;
        }
        List<SubtaskDataEntity> list = new ArrayList<>();
        for (int i = 0; i < subTaskData.size(); i++) {
            FlowModel model = subTaskData.get(i);
            SubtaskDataEntity entity = new SubtaskDataEntity();
            entity.setId(RandomUtil.uuId());
            entity.setParentId(model.getParentId());
            entity.setNodeCode(model.getSubCode());
            entity.setSubtaskJson(JsonUtil.getObjectToString(model));
            int sortCode = i + 1;
            entity.setSortCode((long) sortCode);
            list.add(entity);
        }
        if (CollUtil.isNotEmpty(list)) {
            this.insert(list);
        }
    }
}

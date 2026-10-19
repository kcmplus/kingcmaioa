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
import com.kingcmaioa.base.entity.BillNumEntity;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 单据递增序号
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/9/4 9:26:52
 */
@Mapper
public interface BillNumMapper extends SuperMapper<BillNumEntity> {
    
    default void saveBillNum(BillNumEntity entity) {
        if (entity.getId() == null) {
            entity.setId(RandomUtil.uuId());
        }
        this.insertOrUpdate(entity);
    }
    
    default BillNumEntity getBillNum(String ruleId, String visualId, String flowId) {
        QueryWrapper<BillNumEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BillNumEntity::getRuleId, ruleId);
        queryWrapper.lambda().eq(BillNumEntity::getVisualId, visualId);
        if (StringUtil.isNotEmpty(flowId)) {
            queryWrapper.lambda().eq(BillNumEntity::getFlowId, flowId);
        } else {
            queryWrapper.lambda().isNull(BillNumEntity::getFlowId);
        }
        List<BillNumEntity> list = this.selectList(queryWrapper);
        if (!list.isEmpty()) {
            return list.stream().findFirst().orElse(null);
        }
        return null;
    }
    
    default void removeByRuleId(String ruleId, String visualId, String flowId) {
        QueryWrapper<BillNumEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BillNumEntity::getRuleId, ruleId);
        queryWrapper.lambda().eq(BillNumEntity::getVisualId, visualId);
        if (StringUtil.isNotEmpty(flowId)) {
            queryWrapper.lambda().eq(BillNumEntity::getFlowId, flowId);
        } else {
            queryWrapper.lambda().isNull(BillNumEntity::getFlowId);
        }
        this.deleteByIds(this.selectList(queryWrapper));
    }
}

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
package com.kingcmaioa.base.service.impl;

import com.kingcmaioa.base.entity.BillNumEntity;
import com.kingcmaioa.base.mapper.BillNumMapper;
import com.kingcmaioa.base.service.BillNumService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 单据递增序号
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/9/4 9:28:31
 */
@Service
public class BillNumServiceImpl extends SuperServiceImpl<BillNumMapper, BillNumEntity> implements BillNumService {
    
    @Override
    public void saveBillNum(BillNumEntity entity) {
        this.baseMapper.saveBillNum(entity);
    }
    
    @Override
    public BillNumEntity getBillNum(String ruleId, String visualId, String flowId) {
        return this.baseMapper.getBillNum(ruleId, visualId, flowId);
    }
    
    @Override
    public void removeByRuleId(String ruleId, String visualId, String flowId) {
        this.baseMapper.removeByRuleId(ruleId, visualId, flowId);
    }
}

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
package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.ContractEntity;
import com.kingcmaioa.mapper.ContractMapper;
import com.kingcmaioa.service.ContractService;
import com.kingcmaioa.util.RandomUtil;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 9:47
 */
@Service
public class ContractServiceImpl extends SuperServiceImpl<ContractMapper, ContractEntity> implements ContractService {
    
    @Override
    public List<ContractEntity> getlist(Pagination pagination) {
        return getBaseMapper().getlist(pagination);
    }
    
    @Override
    public ContractEntity getInfo(String id) {
        return this.getById(id);
    }
    
    @Override
    @DSTransactional
    public void create(ContractEntity entity) {
        entity.setId(RandomUtil.uuId());
        this.save(entity);
    }
    
    @Override
    @DSTransactional
    public void update(ContractEntity entity) {
        this.updateById(entity);
    }
    
    @Override
    public void delete(ContractEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }
}

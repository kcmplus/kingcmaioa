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
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.service.BillRuleService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.ProductEntity;
import com.kingcmaioa.entity.ProductEntryEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.ProductEntryMapper;
import com.kingcmaioa.mapper.ProductMapper;
import com.kingcmaioa.model.product.ProductPagination;
import com.kingcmaioa.service.ProductService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 销售订单 版本： V3.1.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2021-07-10 10:40:59
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl extends SuperServiceImpl<ProductMapper, ProductEntity> implements ProductService {
    
    private final BillRuleService billRuleService;
    
    private final ProductEntryMapper productEntryMapper;
    
    @Override
    public List<ProductEntity> getList(ProductPagination productPagination) {
        return this.baseMapper.getList(productPagination);
    }
    
    @Override
    public ProductEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    @DSTransactional(rollbackFor = Exception.class)
    public void create(ProductEntity entity, List<ProductEntryEntity> productEntryList) throws DataException {
        UserInfo userInfo = UserProvider.getUser();
        String code = billRuleService.getBillNumber("OrderNumber", false);
        entity.setEnCode(code);
        //类型
        entity.setType("市场活动");
        //制单
        entity.setSalesmanId(userInfo.getUserId());
        entity.setSalesmanName(userInfo.getUserName());
        entity.setSalesmanDate(new Date());
        //状态
        entity.setAuditState(1);
        entity.setGoodsState(1);
        entity.setCloseState(1);
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        entity.setId(RandomUtil.uuId());
        this.save(entity);
        for (ProductEntryEntity product : productEntryList) {
            product.setId(RandomUtil.uuId());
            product.setActivity("市场部全国香风健康奢护");
            product.setType("市场活动");
            product.setUtil("支");
            product.setCommandType("唯一码");
            product.setProductId(entity.getId());
            productEntryMapper.insert(product);
        }
    }
    
    @Override
    @DSTransactional(rollbackFor = Exception.class)
    public boolean update(String id, ProductEntity entity, List<ProductEntryEntity> productEntryList) {
        entity.setId(id);
        entity.setLastModifyUserId(UserProvider.getUser().getUserId());
        entity.setLastModifyTime(new Date());
        QueryWrapper<ProductEntryEntity> entryWrapper = new QueryWrapper<>();
        entryWrapper.lambda().eq(ProductEntryEntity::getProductId, entity.getId());
        productEntryMapper.delete(entryWrapper);
        for (ProductEntryEntity product : productEntryList) {
            product.setId(RandomUtil.uuId());
            product.setProductId(entity.getId());
            productEntryMapper.insert(product);
        }
        return this.updateById(entity);
    }
    
    @Override
    @DSTransactional(rollbackFor = Exception.class)
    public void delete(ProductEntity entity) {
        if (entity != null) {
            QueryWrapper<ProductEntryEntity> entryWrapper = new QueryWrapper<>();
            entryWrapper.lambda().eq(ProductEntryEntity::getProductId, entity.getId());
            productEntryMapper.delete(entryWrapper);
            this.removeById(entity.getId());
        }
    }
    
}

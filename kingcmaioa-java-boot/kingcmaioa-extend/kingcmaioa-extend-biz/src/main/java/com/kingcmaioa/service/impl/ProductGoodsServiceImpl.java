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

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.ProductGoodsEntity;
import com.kingcmaioa.mapper.ProductGoodsMapper;
import com.kingcmaioa.model.productgoods.ProductGoodsPagination;
import com.kingcmaioa.service.ProductGoodsService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 产品商品 版本： V3.1.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2021-07-10 15:57:50
 */
@Service
public class ProductGoodsServiceImpl extends SuperServiceImpl<ProductGoodsMapper, ProductGoodsEntity>
        implements ProductGoodsService {
    
    @Override
    public List<ProductGoodsEntity> getGoodList(String type) {
        return this.baseMapper.getGoodList(type);
    }
    
    @Override
    public List<ProductGoodsEntity> getList(ProductGoodsPagination goodsPagination) {
        return this.baseMapper.getList(goodsPagination);
    }
    
    @Override
    public ProductGoodsEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(ProductGoodsEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, ProductGoodsEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(ProductGoodsEntity entity) {
        this.baseMapper.delete(entity);
    }
    
}

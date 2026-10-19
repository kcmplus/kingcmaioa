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

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.ProductEntryEntity;
import com.kingcmaioa.mapper.ProductEntryMapper;
import com.kingcmaioa.service.ProductEntryService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 销售订单明细 版本： V3.1.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2021-07-10 10:40:59
 */
@Service
public class ProductEntryServiceImpl extends SuperServiceImpl<ProductEntryMapper, ProductEntryEntity>
        implements ProductEntryService {
    
    @Override
    public List<ProductEntryEntity> getProductentryEntityList(String id) {
        return this.baseMapper.getProductentryEntityList(id);
    }
    
    @Override
    public List<ProductEntryEntity> getProductentryEntityList(Pagination pagination) {
        return this.baseMapper.getProductentryEntityList(pagination);
    }
    
}

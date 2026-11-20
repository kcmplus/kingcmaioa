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
package com.kingcmaioa.message.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.IntgSupplierEntity;
import com.kingcmaioa.message.entity.PaginationSupplier;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface IntgSupplierMapper extends SuperMapper<IntgSupplierEntity> {
    
    default List<IntgSupplierEntity> getList(PaginationSupplier page) {
        QueryWrapper<IntgSupplierEntity> queryWrapper = new QueryWrapper<>();
        String keyword = page.getKeyword();
        if (StringUtil.isNotEmpty(keyword)) {
            queryWrapper.lambda()
                    .like(IntgSupplierEntity::getFullName, keyword)
                    .or()
                    .like(IntgSupplierEntity::getEnCode, keyword);
        }
        if (page.getCategory() != null) {
            queryWrapper.lambda().eq(IntgSupplierEntity::getCategory, page.getCategory());
        }
        queryWrapper.lambda()
                .orderByAsc(SuperExtendEntity::getSortCode)
                .orderByDesc(IntgSupplierEntity::getCreatorTime);
        return this.selectList(queryWrapper);
    }
    
    default List<IntgSupplierEntity> list() {
        QueryWrapper<IntgSupplierEntity> queryWrapper = new QueryWrapper<>();
        return this.selectList(queryWrapper);
    }
}

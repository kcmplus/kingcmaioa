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
package com.kingcmaioa.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.ProductclassifyEntity;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

/**
 * 产品分类 版本： V3.1.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2021-07-10 14:34:04
 */
@Mapper
public interface ProductclassifyMapper extends SuperMapper<ProductclassifyEntity> {
    
    default List<ProductclassifyEntity> getList() {
        QueryWrapper<ProductclassifyEntity> queryWrapper = new QueryWrapper<>();
        return selectList(queryWrapper);
    }
    
    default ProductclassifyEntity getInfo(String id) {
        QueryWrapper<ProductclassifyEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductclassifyEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default void create(ProductclassifyEntity entity) {
        entity.setId(RandomUtil.uuId());
        entity.setCreatorUserId(UserProvider.getUser().getUserId());
        entity.setCreatorTime(new Date());
        this.insert(entity);
    }
    
    default boolean update(String id, ProductclassifyEntity entity) {
        entity.setId(id);
        entity.setLastModifyUserId(UserProvider.getUser().getUserId());
        entity.setLastModifyTime(new Date());
        return this.updateById(entity) > 0;
    }
    
    default void delete(ProductclassifyEntity entity) {
        if (entity != null) {
            this.deleteById(entity.getId());
        }
    }
    
}

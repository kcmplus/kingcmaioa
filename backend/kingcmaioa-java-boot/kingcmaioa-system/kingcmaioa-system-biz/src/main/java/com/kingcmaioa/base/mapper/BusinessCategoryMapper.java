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

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.model.businesscategory.PaginationCategory;
import com.kingcmaioa.util.JsonUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BusinessCategoryMapper extends SuperMapper<BusinessCategoryEntity> {
    
    default List<BusinessCategoryEntity> getFilterList(PaginationCategory paginationCategory) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotEmpty(paginationCategory.getKeyword())) {
            wrapper.like(BusinessCategoryEntity::getFullName, paginationCategory.getKeyword())
                    .or()
                    .like(BusinessCategoryEntity::getEnCode, paginationCategory.getKeyword());
        }
        if (null != paginationCategory.getEnabledMark()) {
            wrapper.eq(BusinessCategoryEntity::getEnabledMark, 1);
        }
        return selectList(wrapper);
    }
    
    default List<BusinessCategoryEntity> getCategoryListByEncode(List<String> encodeList) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(BusinessCategoryEntity::getEnCode, encodeList);
        return selectList(wrapper);
    }
    
    default BusinessCategoryEntity getByEncode(String enCode) {
        LambdaQueryWrapper<BusinessCategoryEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BusinessCategoryEntity::getEnCode, enCode);
        return this.selectOne(wrapper);
    }
    
    default BusinessCategoryEntity getByCategory(String category) {
        String id = category;
        if (category.contains("[")) {
            List<String> jsonToList = JsonUtil.getJsonToList(category, String.class);
            if (!jsonToList.isEmpty()) {
                id = jsonToList.get(jsonToList.size() - 1);
            }
        }
        return selectById(id);
    }
}

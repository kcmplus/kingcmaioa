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
package com.kingcmaioa.base.service;

import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.model.businesscategory.BusinessCategoryTreeModel;
import com.kingcmaioa.base.model.businesscategory.BusinessCategoryVo;
import com.kingcmaioa.base.model.businesscategory.BusinessSelectorVo;
import com.kingcmaioa.base.model.businesscategory.PaginationCategory;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface BusinessCategoryService extends SuperService<BusinessCategoryEntity> {
    
    void create(BusinessCategoryEntity entity);
    
    boolean check(String fullName, String parentId, String id, boolean type);
    
    void deleteById(String id);
    
    BusinessCategoryVo getInfo(String id);
    
    List<BusinessCategoryTreeModel> getListModel(PaginationCategory paginationCategory);
    
    List<BusinessSelectorVo> getSelectorModel(String type);
    
    List<BusinessCategoryEntity> getListByParentIds(List<String> ids);
    
    List<BusinessCategoryEntity> getListByIds(List<String> ids);
    
    List<BusinessCategoryEntity> getCategoryByEncode(String category);
    
    boolean checkEncode(String enCode, String id, boolean b);
    
    BusinessCategoryEntity getInfoByEnCode(String enCode);
    
    List<BusinessCategoryEntity> getListByEncodeList(@NotNull List<String> collect);
    
    List<BusinessCategoryEntity> getChildList(String subCategoryId);
}

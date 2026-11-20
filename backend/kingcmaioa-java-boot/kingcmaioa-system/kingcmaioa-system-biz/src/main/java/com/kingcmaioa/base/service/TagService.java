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

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.TagEntity;
import com.kingcmaioa.base.model.tag.PaginationTag;
import com.kingcmaioa.base.model.tag.TagInfoVo;
import com.kingcmaioa.base.model.tag.TagListModel;
import com.kingcmaioa.exception.DataException;

import java.util.List;

public interface TagService extends SuperService<TagEntity> {
    
    boolean checkFullName(String fullName, String id, String parentId);
    
    List<TagEntity> getAllList();
    
    List<TagListModel> getListModel(PaginationTag paginationTag);
    
    void deleteById(String id);
    
    TagInfoVo getInfo(String id);
    
    List<TagEntity> getSelectorList(String enCode);
    
    List<TagEntity> getList(PaginationTag paginationTag);
    
    boolean create(TagEntity entity);
    
    void setAutoEnCode(TagEntity entity);
    
    ActionResult<Object> importData(List<TagEntity> tagEntityList, Integer type) throws DataException;
    
    List<TagEntity> getListById(String id);
    
    List<TagInfoVo> getInfoListByIds(List<String> ids);
    
    /**
     * 下拉框参数为空的情况
     *
     * @return
     */
    List<TagListModel> getModelList();
    
    TagEntity getInfoByEnCode(String tag);
    
    boolean checkEnCode(String enCode, String id);
    
    void update(TagEntity entity);
}

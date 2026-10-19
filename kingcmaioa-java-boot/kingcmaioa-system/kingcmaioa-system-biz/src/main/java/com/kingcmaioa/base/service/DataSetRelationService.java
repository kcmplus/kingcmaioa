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

import com.kingcmaioa.base.entity.DataSetRelationEntity;
import com.kingcmaioa.base.model.dataset.DataForm;

import java.util.List;

/**
 * 数据集关联
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/7 9:15:47
 */
public interface DataSetRelationService extends SuperService<DataSetRelationEntity> {
    
    List<DataSetRelationEntity> getList(String interfaceId);
    
    boolean create(DataSetRelationEntity entity);
    
    boolean update(String id, DataSetRelationEntity entity);
    
    boolean delete(String id);
    
    /**
     * 根据数据id获取数据集id列表
     *
     * @param objectId 数据id
     */
    List<String> getListByObjectId(String objectId);
    
    /**
     * 保存数据集id
     *
     * @param form 表单数据
     */
    void saveRelation(DataForm form);
}

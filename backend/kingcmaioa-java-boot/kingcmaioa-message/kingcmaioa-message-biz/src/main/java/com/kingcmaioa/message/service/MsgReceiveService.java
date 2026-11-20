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
package com.kingcmaioa.message.service;

import com.kingcmaioa.base.model.businesscategory.ReceiveVo;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.message.entity.MsgReceiveEntity;
import com.kingcmaioa.message.model.receive.ReceiveModel;

import java.util.List;

public interface MsgReceiveService extends SuperService<MsgReceiveEntity> {
    
    /**
     * 根据二维数据查询内容
     *
     * @param topCategory 一级分类id
     * @param subCategory 二级分类id
     * @return
     */
    List<ReceiveVo> getReceiveList(String topCategory, String subCategory, Integer type);
    
    void saveByIds(ReceiveModel model);
}

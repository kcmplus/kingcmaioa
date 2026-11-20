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

import com.kingcmaioa.base.entity.SystemShareEntity;
import com.kingcmaioa.base.model.share.SystemShareVo;

import java.util.List;

/**
 * 跨应用数据Service
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2025/7/30 16:22:57
 */
public interface SystemShareService extends SuperService<SystemShareEntity> {
    
    /**
     * 获取跨应用数据
     *
     */
    List<SystemShareEntity> getList();
    
    /**
     * 保存数据
     *
     */
    void save(List<String> ids);
    
    /**
     * 获取回显数据
     *
     */
    List<SystemShareVo> selectedList(List<String> ids);
    
    /**
     * 获取下拉数据
     *
     */
    List<SystemShareVo> selector();
}

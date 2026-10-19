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

import com.kingcmaioa.base.entity.VisualKitEntity;
import com.kingcmaioa.base.model.visualkit.KitPagination;
import com.kingcmaioa.base.model.visualkit.KitTreeVo;
import com.kingcmaioa.base.model.visualkit.VisualKitForm;

import java.util.List;

/**
 * 表单套件
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/22 11:10:30
 */
public interface VisualKitService extends SuperService<VisualKitEntity> {
    
    /**
     * 列表查询
     *
     */
    List<VisualKitEntity> getList(KitPagination page);
    
    /**
     * 名称编码是否重复
     *
     */
    void saveCheck(VisualKitEntity visualKitEntity, Boolean fullNameCheck, Boolean encodeCheck);
    
    Boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 创建
     *
     */
    void create(VisualKitForm form);
    
    /**
     * 修改
     *
     */
    boolean update(String id, VisualKitForm form);
    
    List<KitTreeVo> selectorList();
    
    /**
     * 复制
     *
     */
    void actionsCopy(String id);
    
    /**
     * 导入套件
     *
     */
    String importData(VisualKitEntity entity, Integer type);
}

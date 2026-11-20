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

import com.kingcmaioa.base.entity.VisualAliasEntity;
import com.kingcmaioa.base.model.VisualAliasForm;
import com.kingcmaioa.base.util.common.AliasModel;
import com.kingcmaioa.model.visualjson.TableModel;

import java.util.List;
import java.util.Map;

/**
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/4/13 14:05:19
 */
public interface VisualAliasService extends SuperService<VisualAliasEntity> {
    
    List<VisualAliasEntity> getList(String visualId);
    
    /**
     * 获取表 别名列表
     *
     */
    List<TableModel> getAliasInfo(String id);
    
    /**
     * 保存或者修改表别名列表
     *
     */
    void aliasSave(String id, VisualAliasForm form);
    
    /**
     * 获取全字段别名，系统字段自动驼峰
     *
     */
    Map<String, AliasModel> getAllFiledsAlias(String id);
    
    /**
     * 复制命名规范
     *
     */
    void copy(String visualId, String uuid);
    
    /**
     * 复制单个对象
     *
     */
    void copyEntity(VisualAliasEntity copy, String visualId);
    
    /**
     *
     */
    void removeByVisualId(String visualId);
}

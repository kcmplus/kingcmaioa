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

import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.entity.DataInterfaceVariateEntity;

import java.util.List;
import java.util.Map;

/**
 * 数据接口业务层
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-03-23
 */
public interface DataInterfaceVariateService extends SuperService<DataInterfaceVariateEntity> {
    
    /**
     * 列表
     */
    List<DataInterfaceVariateEntity> getList(String id, Page page);
    
    /**
     * 详情
     */
    DataInterfaceVariateEntity getInfo(String id);
    
    /**
     * 判断名称是否重复
     */
    boolean isExistByFullName(DataInterfaceVariateEntity entity);
    
    /**
     * 添加
     */
    boolean create(DataInterfaceVariateEntity entity);
    
    /**
     * 修改
     */
    boolean update(DataInterfaceVariateEntity entity);
    
    void update(Map<String, String> map, List<DataInterfaceVariateEntity> variateEntities);
    
    /**
     * 删除
     */
    boolean delete(DataInterfaceVariateEntity entity);
    
    /**
     * 通过id获取列表
     */
    List<DataInterfaceVariateEntity> getListByIds(List<String> ids);
    
    /**
     * 变量批量保存
     */
    void saveVariateOut(String itfId, String variateJson);
    
    /**
     * 变量批量新增
     */
    void saveList(List<DataInterfaceVariateEntity> list, String datasetId);
}

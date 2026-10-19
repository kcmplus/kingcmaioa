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
package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.TableExampleEntity;
import com.kingcmaioa.model.tableexample.PaginationTableExample;

import java.util.List;

/**
 * 表格示例数据
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
public interface TableExampleService extends SuperService<TableExampleEntity> {
    
    /**
     * 列表
     *
     */
    List<TableExampleEntity> getList();
    
    /**
     * 列表(带关键字)
     *
     * @param keyword 关键字
     */
    List<TableExampleEntity> getList(String keyword);
    
    /**
     * 列表
     *
     * @param typeId 类别主键
     */
    List<TableExampleEntity> getList(String typeId, PaginationTableExample paginationTableExample);
    
    /**
     * 列表
     *
     */
    List<TableExampleEntity> getList(PaginationTableExample paginationTableExample);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    TableExampleEntity getInfo(String id);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(TableExampleEntity entity);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(TableExampleEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, TableExampleEntity entity);
    
    /**
     * 行编辑
     *
     * @param entity 实体对象
     */
    boolean rowEditing(TableExampleEntity entity);
}

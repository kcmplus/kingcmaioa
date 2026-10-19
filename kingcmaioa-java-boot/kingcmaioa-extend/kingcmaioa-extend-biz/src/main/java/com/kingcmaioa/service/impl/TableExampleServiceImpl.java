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
package com.kingcmaioa.service.impl;

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.TableExampleEntity;
import com.kingcmaioa.mapper.TableExampleMapper;
import com.kingcmaioa.model.tableexample.PaginationTableExample;
import com.kingcmaioa.service.TableExampleService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 表格示例数据
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@Service
public class TableExampleServiceImpl extends SuperServiceImpl<TableExampleMapper, TableExampleEntity>
        implements TableExampleService {
    
    @Override
    public List<TableExampleEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public List<TableExampleEntity> getList(String keyword) {
        return this.baseMapper.getList(keyword);
    }
    
    @Override
    public List<TableExampleEntity> getList(String typeId, PaginationTableExample paginationTableExample) {
        return this.baseMapper.getList(typeId, paginationTableExample);
    }
    
    @Override
    public List<TableExampleEntity> getList(PaginationTableExample paginationTableExample) {
        return this.baseMapper.getList(paginationTableExample);
    }
    
    @Override
    public TableExampleEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void delete(TableExampleEntity entity) {
        this.baseMapper.delete(entity);
    }
    
    @Override
    public void create(TableExampleEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, TableExampleEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public boolean rowEditing(TableExampleEntity entity) {
        return this.baseMapper.rowEditing(entity);
    }
    
}

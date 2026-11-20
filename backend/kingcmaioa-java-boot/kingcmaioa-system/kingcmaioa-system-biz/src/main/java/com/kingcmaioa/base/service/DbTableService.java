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
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.model.dbtable.form.DbTableCopy;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbtable.DbTableFieldModel;
import com.kingcmaioa.database.model.page.DbTableDataForm;
import com.kingcmaioa.exception.DataException;

import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * 数据管理
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface DbTableService {
    
    /**
     * 1:表列表
     *
     * @param dbLinkId 连接Id
     * @return 表集合信息
     * @throws DataException ignore
     */
    List<DbTableFieldModel> getList(String dbLinkId, String methodName) throws Exception;
    
    /**
     * 1:表列表
     *
     * @param dbLinkId 连接Id
     * @param page     关键字
     * @return 表集合信息
     * @throws DataException ignore
     */
    List<DbTableFieldModel> getListPage(String dbLinkId, Page page) throws SQLException;
    
    /**
     * 1:表列表
     *
     * @param dbLinkId 连接Id
     * @return 表集合信息
     * @throws DataException ignore
     */
    List<DbTableFieldModel> getListPage(String dbLinkId, Pagination pagination) throws SQLException;
    
    /**
     * 2:单表信息
     *
     * @param dbLinkId 连接Id
     * @return 表集合信息
     * @throws DataException ignore
     */
    DbTableFieldModel getTable(String dbLinkId, String table) throws SQLException;
    
    /**
     * 3:表字段
     *
     * @param dbLinkId 连接Id
     * @param table    表名
     * @return 字段集合信息
     * @throws DataException ignore
     */
    List<DbFieldModel> getFieldList(String dbLinkId, String table) throws SQLException;
    
    /**
     * 4:表数据
     *
     * @param dbTableDataForm 分页
     * @param dbLinkId        连接Id
     * @param table           表名
     * @return 表数据集合
     */
    List<Map<String, Object>> getData(DbTableDataForm dbTableDataForm, String dbLinkId, String table)
            throws SQLException;
    
    /**
     * 5:校验：表名重名
     *
     * @param dbLinkId 连接Id
     * @return 重名标识
     */
    boolean isExistTable(String dbLinkId, String table) throws SQLException;
    
    /**
     * 6:删除存在表
     *
     * @param dbLinkId 连接ID
     * @param table    删除表
     */
    boolean dropExistsTable(String dbLinkId, String table) throws SQLException;
    
    /**
     * 7:删除表
     *
     * @param dbLinkId 连接Id
     * @param table    表名
     * @throws DataException ignore
     */
    void delete(String dbLinkId, String table) throws SQLException;
    
    /**
     * 删除全部表（慎用）
     *
     * @param dbLinkId 连接Id
     */
    void deleteAllTable(String dbLinkId, String dbType) throws SQLException;
    
    /**
     * 8:创建表
     *
     * @param dbTableFieldModel 前端创表表单信息
     * @return 执行状态（1：成功；0：重名）
     * @throws DataException ignore
     */
    int createTable(DbTableFieldModel dbTableFieldModel)
            throws SQLException, InvocationTargetException, NoSuchMethodException, IllegalAccessException;
    
    /**
     * 9:获取表模型
     *
     * @param dbLinkId  数据连接ID
     * @param tableName 表名
     * @return 表模板
     */
    DbTableFieldModel getDbTableModel(String dbLinkId, String tableName) throws SQLException;
    
    /**
     * 10:修改表
     *
     * @param dbTableFieldModel 修改表参数对象
     * @throws DataException ignore
     */
    void update(DbTableFieldModel dbTableFieldModel)
            throws SQLException, InvocationTargetException, NoSuchMethodException, IllegalAccessException;
    
    /**
     * 11:添加字段
     *
     * @param dbTableFieldModel 数据表字段模型
     * @throws DataException ignore
     */
    void addField(DbTableFieldModel dbTableFieldModel) throws SQLException;
    
    /**
     * 12:获取表数据行数
     *
     * @param dbLinkId 数据连接Id
     * @param table    表名
     * @return 数据行数
     * @throws DataException ignore
     */
    int getSum(String dbLinkId, String table) throws SQLException;
    
    /**
     * 复制表
     *
     * @param dbLinkId  连接id
     * @param table     原表名
     * @param tableCopy 新表名内容
     */
    void copyTable(String dbLinkId, String table, DbTableCopy tableCopy) throws SQLException;
}


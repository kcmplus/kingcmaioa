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
package com.kingcmaioa.database.sql.enums.base;

import com.kingcmaioa.database.model.dto.PrepSqlDTO;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.model.interfaces.DbSourceOrDbLink;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.sql.model.DbStruct;
import com.kingcmaioa.database.sql.util.SqlFrameUtil;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.StringUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16
 */
public interface SqlFrameBase {
    
    String SQL_KINGBASE = ",c.DESCRIPTION AS ";
    String SQLCOM_TABLE = "{table}";
    String SQLCOM_COLUMN = "{column}";
    String SQLCOM_SELECTSQL = "{selectSql}";
    String SQLCOM_DATATYPE = "{dataType}";
    String PARAM_SIGN = "?";
    
    /**
     * 获取SQL框架
     *
     * @return ignore
     */
    String getSqlFrame();
    
    /**
     * 获取数据库编码
     *
     * @return ignore
     */
    String getDbEncode();
    
    /**
     * 获取枚举名
     *
     * @return ignore
     */
    String name();
    
    /**
     * 设置结构性参数
     *
     * @param table    表
     * @param dbStruct 结构模型
     * @param list     参数
     */
    default void setStructParams(String table, DbStruct dbStruct, List<String> list) {
    }
    
    /**
     * 获取数据库结构性参数
     *
     * @param table 表
     * @return 结构参数
     */
    default PrepSqlDTO getPrepSqlDto(DbSourceOrDbLink dataSourceMod, String table) {
        List<String> list = new ArrayList<>();
        TenantDataSourceUtil.initDataSourceTenantDbName(dataSourceMod);
        setStructParams(table, dataSourceMod.getDbStruct(), list);
        return new PrepSqlDTO(getSqlFrame(), list).withConn((DbLinkEntity) dataSourceMod);
    }
    
    /**
     * 自动获取数据库SQL框架处理 下标（在SQL框架枚举里面找对应关系）
     *
     * @param params 参数集
     * @return ignore
     */
    default String getOutSql(String... params) throws DataException {
        return getOutSqlByDb(null, params);
    }
    
    /**
     * 指定数据库SQL框架处理
     *
     * @param params SQL参数
     * @return SQL语句
     * @throws DataException 枚举使用限制
     */
    default String getOutSqlByDb(String dbEncode, String... params) throws DataException {
        SqlComEnum sqlComEnum = null;
        SqlFrameBase sqlFrameBase = null;
        /* 确定SQL框架枚举 */
        // 第一种：未明确引用枚举，提供数据库类型
        DbBase dbBase;
        try {
            dbBase = DbTypeUtil.getEncodeDb(dbEncode);
        } catch (Exception e) {
            dbBase = null;
        }
        if (this instanceof SqlComEnum) {
            sqlComEnum = ((SqlComEnum) this);
            if (dbBase != null) {
                sqlFrameBase = sqlComEnum.getSqlFrameEnum(dbEncode);
            }
            if (sqlFrameBase == null) {
                sqlFrameBase = sqlComEnum.getBaseSqlEnum();
            }
            // 第二种：明确引用枚举
        } else if (dbBase == null) {
            for (SqlComEnum conEnum : SqlComEnum.values()) {
                sqlFrameBase = conEnum.getSqlFrameEnum(this);
                if (sqlFrameBase != null) {
                    sqlComEnum = conEnum;
                    break;
                }
            }
            // 当引用枚举明确指出时，不允许引用其他枚举
            if (sqlFrameBase == null) {
                throw new DataException("此枚举SQL框架未被引用");
            }
            // 第三种：明确引用枚举，提供数据库类型（冲突）
        } else {
            throw new DataException("请使用SqlComEnum来做引用");
        }
        return SqlFrameUtil.outSqlCommon(sqlFrameBase, sqlComEnum.getFrameParamList(), params);
    }
    
    /**
     * SQL框架的一些各自的特殊处理
     *
     * @param sqlFrame  SQL框架
     * @param paramsMap 对应提供参数集合
     * @return SQL语句
     */
    default String createIncrement(String sqlFrame, Map<String, String> paramsMap) {
        if (StringUtil.isNotEmpty(paramsMap.get("[AUTO_INCREMENT]"))) {
            // 当自增时，字段非空且不需要默认值
            sqlFrame = sqlFrame.replace("[[NOT] [NULL]]", "").replace("[<DEFAULT> {defaultValue}]", "");
        }
        return sqlFrame;
    }
    
    default String createPrimaryKeys(String sqlFrame, Map<String, String> paramsMap) {
        String primaryStr = "";
        if (StringUtil.isNotEmpty(paramsMap.get("{primarykeys}"))) {
            primaryStr = "\n, PRIMARY KEY (" + paramsMap.get("{primarykeys}") + ")";
        }
        return sqlFrame.replace("{primarykeys}", primaryStr);
    }
    
    default String createIndex() {
        return "";
    }
    
}

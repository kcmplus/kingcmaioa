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
package com.kingcmaioa.database.util;

import com.baomidou.mybatisplus.annotation.DbType;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.model.interfaces.DbSourceOrDbLink;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.source.impl.DbDM;
import com.kingcmaioa.database.source.impl.DbKingbase;
import com.kingcmaioa.database.source.impl.DbMySQL;
import com.kingcmaioa.database.source.impl.DbOracle;
import com.kingcmaioa.database.source.impl.DbPostgre;
import com.kingcmaioa.database.source.impl.DbSQLServer;
import com.kingcmaioa.exception.DataException;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 处理判断数据库类型有关工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/6
 */
public class DbTypeUtil {
    
    public static final List<DbBase> DB_BASES = ImmutableList.of(new DbMySQL(), new DbSQLServer(), new DbDM(),
            new DbOracle(), new DbKingbase(), new DbPostgre());
    
    private DbTypeUtil() {
    }
    
    /*===========================数据库对象（重载）=====================================*/
    
    /**
     * 根据数据库名获取数据库对象 Case insensitive 大小写不敏感
     *
     * @param dbSourceOrDbLink 数据源
     * @return DbTableEnum2 数据表枚举类
     */
    public static DbBase getDb(DbSourceOrDbLink dbSourceOrDbLink) {
        String dbSourceOrDbLinkEncode = getEncode(dbSourceOrDbLink.init());
        return getDbCommon(dbSourceOrDbLinkEncode);
    }
    
    public static DbBase getDb(Connection conn) throws DataException {
        try {
            return getDb(conn.getMetaData().getURL());
        } catch (SQLException | DataException e) {
            throw new DataException(MsgCode.DB005.get());
        }
    }
    
    public static DbBase getDb(String url) throws DataException {
        String dbType = url.split(":")[1];
        for (DbBase dbBase : DB_BASES) {
            if (dbType.equals(dbBase.getConnUrlEncode())) {
                return dbBase;
            }
        }
        throw new DataException(MsgCode.DB003.get());
    }
    
    public static DbBase getEncodeDb(String dbEncode) throws DataException {
        for (DbBase dbBase : DB_BASES) {
            if (dbEncode.equals(dbBase.getKingcmaioaDbEncode())) {
                return dbBase;
            }
        }
        throw new DataException(MsgCode.DB003.get());
    }
    
    public static DbBase getDriver(String dbType) throws DataException {
        for (DbBase dbBase : DB_BASES) {
            if (dbBase.getKingcmaioaDbEncode().contains(dbType)) {
                return dbBase;
            }
        }
        throw new DataException(MsgCode.DB003.get());
    }
    
    /*===========================校验数据库类型=============================*/
    
    /**
     * IOC思想
     *
     * @return 是否匹配
     */
    private static boolean checkDb(DbSourceOrDbLink dataSourceMod, String encode) {
        DbLinkEntity dataSourceDTO = dataSourceMod.init();
        String dataSourDbEncode = null;
        try {
            dataSourDbEncode = getEncode(dataSourceDTO);
        } catch (DataException e) {
            e.printStackTrace();
        }
        return encode.equals(dataSourDbEncode);
    }
    
    public static boolean checkOracle(DbSourceOrDbLink dataSourceMod) {
        return checkDb(dataSourceMod, DbBase.ORACLE);
    }
    
    public static boolean checkMySQL(DbSourceOrDbLink dataSourceMod) {
        return checkDb(dataSourceMod, DbBase.MYSQL);
    }
    
    public static boolean checkSQLServer(DbSourceOrDbLink dataSourceMod) {
        return checkDb(dataSourceMod, DbBase.SQL_SERVER);
    }
    
    public static boolean checkDM(DbSourceOrDbLink dataSourceMod) {
        return checkDb(dataSourceMod, DbBase.DM);
    }
    
    public static boolean checkKingbase(DbSourceOrDbLink dataSourceMod) {
        return checkDb(dataSourceMod, DbBase.KINGBASE_ES);
    }
    
    public static boolean checkPostgre(DbSourceOrDbLink dataSourceMod) {
        return checkDb(dataSourceMod, DbBase.POSTGRE_SQL);
    }
    
    /*============================专用代码区域=========================*/
    
    /**
     * MybatisPlusConfig
     */
    public static <T extends DataSourceUtil> DbType getMybatisEnum(T dataSourceUtil) {
        DbBase db = getDb(dataSourceUtil);
        if (db == null) {
            return null;
        }
        return db.getMpDbType();
    }
    
    /**
     * 默认数据库与数据连接判断
     */
    public static Boolean compare(String dbType1, String dbType2) throws DataException {
        dbType1 = checkDbTypeExist(dbType1, false);
        dbType2 = checkDbTypeExist(dbType2, false);
        if (dbType1 != null && dbType2 != null) {
            return dbType1.equals(dbType2);
        } else {
            return false;
        }
    }
    
    /*=========================内部复用代码================================*/
    
    /*====标准类型（重载）==*/
    
    /**
     * 获取标准类型编码 根据DbType
     *
     * @param dataSourceDTO 数据源
     * @return String
     */
    private static String getEncode(DbLinkEntity dataSourceDTO) throws DataException {
        return checkDbTypeExist(dataSourceDTO.getDbType(), true);
    }
    
    /**
     * ============**
     * <p>
     * /** 获取数据库对象
     *
     * @param encode 数据标准编码
     * @return 数据库基类
     */
    private static DbBase getDbCommon(String encode) {
        for (DbBase db : DB_BASES) {
            if (db.getKingcmaioaDbEncode().equalsIgnoreCase(encode)) {
                return db;
            }
        }
        return null;
    }
    
    /**
     * 0、校验数据类型是否符合编码标准（包含即可）
     *
     * @param dbType         数据类型
     * @param exceptionOnOff 无匹配是否抛异常
     * @return 数据标准编码
     * @throws DataException 数据库类型不符合编码
     */
    private static String checkDbTypeExist(String dbType, Boolean exceptionOnOff) throws DataException {
        for (String enEncode : DbBase.DB_ENCODES) {
            if (enEncode.equals(dbType)) {
                return enEncode;
            }
        }
        if (Boolean.TRUE.equals(exceptionOnOff)) {
            throw new DataException(MsgCode.DB001.get());
        }
        return null;
    }
    
    /**
     * 根据数据库连接获取的产品名称获取数据库类型编码
     *
     * @param databaseProductName
     * @return
     */
    public static String getDbEncodeByProductName(String databaseProductName) {
        switch (databaseProductName.toUpperCase()) {
            case "MYSQL":
                return DbBase.MYSQL;
            case "ORACLE":
                return DbBase.ORACLE;
            case "POSTGRESQL":
                return DbBase.POSTGRE_SQL;
            case "KINGBASEES":
                return DbBase.KINGBASE_ES;
            case "MICROSOFT SQL SERVER":
                return DbBase.SQL_SERVER;
            case "DM DBMS":
                return DbBase.DM;
            default:
                return databaseProductName.toUpperCase();
        }
    }
    
    /**
     * 数据库字段是否转小写
     *
     * @param dbType （getDbEncodeByProductName转换后值）
     * @return
     */
    public static boolean needToLowerCase(String dbType) {
        List<String> lowerDb = new ArrayList<>();
        lowerDb.add(DbBase.POSTGRE_SQL);
        lowerDb.add(DbBase.KINGBASE_ES);
        return lowerDb.contains(dbType);
    }
    
    /**
     * 数据库字段是否转大写
     *
     * @param databaseProductName
     * @return
     */
    public static boolean needToUpperCase(String databaseProductName) {
        return databaseProductName.contains(DbBase.ORACLE) || databaseProductName.contains(DbBase.DM);
    }
}

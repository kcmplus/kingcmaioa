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
package com.kingcmaioa.database.source;

import com.baomidou.mybatisplus.annotation.DbType;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.database.constant.DbConst;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.datatype.model.DtModelDTO;
import com.kingcmaioa.database.enums.DbAliasEnum;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.model.interfaces.DbSourceOrDbLink;
import com.kingcmaioa.database.sql.model.DbStruct;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.metadata.model.CustomerDtInterface;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据库基础模型表
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/6/21
 */
@Data
@Slf4j
public abstract class DbBase {
    
    /**
     * KINGCMAIOA数据库编码标准
     */
    public static final String MYSQL = "MySQL";
    
    public static final String DM = "DM";
    
    public static final String KINGBASE_ES = "KingbaseES";
    
    public static final String ORACLE = "Oracle";
    
    public static final String POSTGRE_SQL = "PostgreSQL";
    
    public static final String SQL_SERVER = "SQLServer";
    
    public static final String DORIS = "Doris";
    
    public static final List<String> DB_ENCODES = ImmutableList.of(MYSQL, ORACLE, SQL_SERVER, DM, KINGBASE_ES,
            POSTGRE_SQL, DORIS);
    
    private static List<String> dynamicAllTableName = Collections.emptyList();
    
    /**
     * KINGCMAIOA数据库编码
     */
    protected String kingcmaioaDbEncode;
    
    /**
     * MybatisPlus数据库编码
     */
    protected DbType mpDbType;
    
    /**
     * DruidDbType
     */
    protected com.alibaba.druid.DbType druidDbType;
    
    /**
     * url里数据库标识
     */
    protected String connUrlEncode;
    
    /**
     * 数据库驱动
     */
    protected String driver;
    
    /**
     * 默认端口
     */
    protected String defaultPort;
    
    /**
     * 管理员用户名
     */
    protected String dbaUsername;
    
    /**
     * 默认预备url
     */
    protected String defaultPrepareUrl;
    
    /**
     * oracle连接扩展参数
     */
    protected String oracleParam;
    
    /**
     * 基础-当前映射
     */
    private Map<String, CustomerDtInterface> baseCurrent = new HashMap<>();
    
    /**
     * 当前-基础映射
     */
    private Map<String, CustomerDtInterface> currentBase = new HashMap<>();
    
    /**
     * 无参构造
     */
    protected DbBase() {
        init();
    }
    
    public static void setDynamicAllTableName(List<String> dynamicAllTableName) {
        DbBase.dynamicAllTableName = dynamicAllTableName;
    }
    
    /**
     * 初始赋值
     */
    protected abstract void init();
    
    /**
     * 数据库对象初始化 指定子类被创建时，需要提供的参数
     */
    protected void setInstance(String kingcmaioaDbEncode, DbType mpDbType, com.alibaba.druid.DbType druidDbType,
            String defaultPort, String dbaUsername, String connUrlEncode, String driver, String defaultPrepareUrl) {
        // 绑定：KINGCMAIOA数据库编码
        this.kingcmaioaDbEncode = kingcmaioaDbEncode;
        // 绑定：MybatisPlus数据库编码
        this.mpDbType = mpDbType;
        this.druidDbType = druidDbType;
        // 绑定：Url数据库标识
        this.connUrlEncode = connUrlEncode;
        this.driver = driver;
        this.defaultPrepareUrl = defaultPrepareUrl;
        // 默认端口
        this.defaultPort = defaultPort;
        this.dbaUsername = dbaUsername;
    }
    
    /**
     * 获取动态组合表名
     *
     * @param tableName
     * @return
     */
    public String getDynamicTableName(String tableName) {
        return TenantHolder.getDatasourceName() + "." + tableName;
    }
    
    /**
     * 不同库间设置字段信息
     *
     * @param model  字段模型
     * @param result 结果集
     * @return 表字段模型
     * @throws DataException ignore
     */
    public void setPartFieldModel(DbFieldModel model, ResultSet result) throws Exception {
        model.setDtModelDTO(new DtModelDTO(DtInterface.newInstanceByDt(model.getDataType(), this.getKingcmaioaDbEncode()),
                result.getLong(DbAliasEnum.CHAR_LENGTH.getAlias(kingcmaioaDbEncode)),
                result.getInt(DbAliasEnum.NUM_PRECISION.getAlias(kingcmaioaDbEncode)),
                result.getInt(DbAliasEnum.NUM_SCALE.getAlias(kingcmaioaDbEncode))));
    }
    
    /**
     * 获取数据库连接Url   关键参数： 1、地址 2、端口 3、数据库名 4、模式 （参数：?currentSchema = schema） 5、jdbc-url自定义参数
     * <p>
     * 此方法对DbTypeUtil与内部开放，对外关闭。外部调用url，用DbTypeUtil.getUrl()方法
     *
     * @return String 连接
     */
    protected String getConnUrl(String prepareUrl, String host, Integer port, DbStruct struct) {
        // 配置文件是否存在自定义数据连接url
        prepareUrl = StringUtil.isNotEmpty(prepareUrl) ? prepareUrl : defaultPrepareUrl;
        // 当地址为空，用本地回环地址
        prepareUrl = prepareUrl.replace(DbConst.HOST, StringUtil.isNotEmpty(host) ? host : "127.0.0.1");
        // 当端口为空，用数据库一般默认端口
        prepareUrl = prepareUrl.replace(DbConst.PORT, port != null ? port.toString() : defaultPort);
        return prepareUrl;
    }
    
    public CustomerDtInterface getDbDataType(String kingcmaioaDataType) {
        if (!baseCurrent.isEmpty() && baseCurrent.containsKey(kingcmaioaDataType)) {
            return baseCurrent.get(kingcmaioaDataType);
        }
        return null;
    }
    
    // 获取kingcmaioa基准数据类型（包含精度和默认值）
    public CustomerDtInterface getKingcmaioaDataType(String dbDataType) {
        if (!currentBase.isEmpty() && currentBase.containsKey(dbDataType)) {
            return currentBase.get(dbDataType);
        }
        return null;
    }
    
    /*
     * 提供内部封装方法所独有的方法调用
     * 保持全局只有一处显性getUrl,getConn的方法（即在ConnUtil里）======================================
     */
    
    public static class BaseCommon {
        
        private BaseCommon() {
        }
        
        public static String getDbBaseConnUrl(DbSourceOrDbLink dbSourceOrDbLink, String dbName) {
            DbLinkEntity dsd = dbSourceOrDbLink.init(dbName);
            try {
                return DbTypeUtil.getDb(dbSourceOrDbLink)
                        .getConnUrl(dsd.getPrepareUrl(), dsd.getHost(), dsd.getPort(), dsd.getDbStruct());
            } catch (DataException e) {
                e.printStackTrace();
            }
            return "";
        }
    }
}

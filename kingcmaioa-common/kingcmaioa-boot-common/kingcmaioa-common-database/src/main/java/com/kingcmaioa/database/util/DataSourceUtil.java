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

import com.baomidou.mybatisplus.annotation.TableField;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.model.interfaces.DbSourceOrDbLink;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.source.impl.DbKingbase;
import com.kingcmaioa.database.source.impl.DbPostgre;
import com.kingcmaioa.database.sql.model.DbStruct;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.StringUtil;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 数据源基础工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:49
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Component
@ConfigurationProperties(prefix = "spring.datasource")
public class DataSourceUtil extends SuperExtendEntity.SuperExtendDescriptionEntity<String> implements DbSourceOrDbLink {
    
    /**
     * 数据库类型
     */
    @TableField("f_db_type")
    private String dbType;
    
    /**
     * 主机ip
     */
    @TableField("f_host")
    private String host;
    
    /**
     * 端口
     */
    @TableField("f_port")
    private Integer port;
    
    /**
     * 库名
     */
    @TableField("f_service_name")
    private String dbName;
    
    /**
     * 用户
     */
    @TableField("f_user_name")
    private String userName;
    
    /**
     * 密码
     */
    @TableField("f_password")
    private String password;
    
    /**
     * 表空间
     */
    @TableField(value = "f_table_space")
    private String dbTableSpace;
    
    /**
     * 模式
     */
    @TableField(value = "f_db_schema")
    private String dbSchema;
    
    /**
     * 数据连接jdbc-url参数
     */
    @TableField(exist = false)
    private String urlParams;
    
    /**
     * url地址
     */
    @TableField(exist = false)
    private String url;
    
    /**
     * 数据连接jdbc-url参数
     */
    @TableField(exist = false)
    private String prepareUrl;
    
    /**
     * 驱动包
     */
    @TableField(exist = false)
    private String driver;
    
    /**
     * oracle多方式登录参数
     */
    @TableField(value = "f_oracle_param")
    private String oracleParam;
    
    public String getAutoUsername() throws DataException {
        if (StringUtil.isEmpty(this.userName)) {
            return DbTypeUtil.getEncodeDb(this.dbType).getDbaUsername();
        } else {
            return this.userName;
        }
    }
    
    public String getAutoPassword() throws DataException {
        if (StringUtil.isEmpty(this.password)) {
            return getAutoUsername();
        } else {
            return this.password;
        }
    }
    
    /**
     * -- 这里的参数dataSourceUtil是spring托管的全局唯一变量， New对象防止数据源互串，防止Bean覆盖 获取数据源参数传参对象 注意：此处方法不能命名为 get开头的名字， 会出现copy
     * bean转换时候的错误
     */
    @Override
    public DbLinkEntity init() {
        return init(null);
    }
    
    /**
     * 多租户：获取数据源参数传参对象
     *
     * @param dbName 库名
     * @return ignore
     */
    @Override
    public DbLinkEntity init(String dbName) {
        DbLinkEntity dbLinkEntity = new DbLinkEntity();
        BeanUtils.copyProperties(this, dbLinkEntity);
        if (StringUtil.isNotEmpty(dbName)) {
            dbLinkEntity.setDbName(dbName);
        }
        return dbLinkEntity;
    }
    
    /**
     * 数据基础结构信息
     */
    @Override
    public DbStruct getDbStruct() {
        DbStruct dbStruct = new DbStruct();
        // 用户名对应 (当数据库为Oracle与DM的时，schema默认与用户同名)
        dbStruct.setUserName(getUserName());
        dbStruct.setOracleDbSchema(getUserName());
        dbStruct.setDmDbSchema(getUserName());
        // 表空间
        dbStruct.setDbTableSpace(getDbTableSpace());
        //库名
        dbStruct.setMysqlDbName(getDbName());
        dbStruct.setSqlServerDbName(getDbName());
        dbStruct.setKingBaseDbName(getDbName());
        dbStruct.setPostGreDbName(getDbName());
        // 模式
        if (StringUtil.isNotEmpty(getDbSchema())) {
            dbStruct.setOracleDbSchema(getDbSchema());
            dbStruct.setDmDbSchema(getDbSchema());
            dbStruct.setSqlServerDbSchema(getDbSchema());
            dbStruct.setKingBaseDbSchema(getDbSchema());
            dbStruct.setPostGreDbSchema(getDbSchema());
        }
        dbStruct.setOracleParam(getOracleParam());
        return dbStruct;
    }
    
    /**
     * 获取数据库库名 Mysql、SqlServer、Kingbase、Postgre返回库名 Oracle、DM返回用户名转大写
     *
     * @return
     */
    @Override
    public String getDbName() {
        switch (dbType) {
            case DbBase.MYSQL:
            case DbBase.SQL_SERVER:
            case DbBase.KINGBASE_ES:
            case DbBase.POSTGRE_SQL:
                return dbName;
            case DbBase.ORACLE:
            case DbBase.DM:
                return userName.toUpperCase();
            default:
                return null;
        }
    }
    
    /**
     * 获取多租户切换库名 Mysql、SqlServer返回库名 Oracle、DM返回用户名转大写 Kingbase、Postgre返回模式名
     *
     * @return
     */
    @Override
    public String getTenantDbName() {
        switch (dbType) {
            case DbBase.MYSQL:
            case DbBase.SQL_SERVER:
                return dbName;
            case DbBase.ORACLE:
            case DbBase.DM:
                return userName.toUpperCase();
            case DbBase.KINGBASE_ES:
                return (dbSchema == null || dbSchema.trim().isEmpty()) ? DbKingbase.DEF_SCHEMA : dbSchema;
            case DbBase.POSTGRE_SQL:
                return (dbSchema == null || dbSchema.trim().isEmpty()) ? DbPostgre.DEF_SCHEMA : dbSchema;
            default:
                return null;
        }
    }
    
}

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
package com.kingcmaioa.base.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.druid.proxy.jdbc.NClobProxyImpl;
import com.kingcmaioa.base.service.DbLinkService;
import com.kingcmaioa.base.service.DbSyncService;
import com.kingcmaioa.base.service.DbTableService;
import com.kingcmaioa.constant.TableFieldsNameConst;
import com.kingcmaioa.database.datatype.model.DtModelDTO;
import com.kingcmaioa.database.datatype.sync.util.DtSyncUtil;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbfield.JdbcColumnModel;
import com.kingcmaioa.database.model.dbtable.DbTableFieldModel;
import com.kingcmaioa.database.model.dbtable.JdbcTableModel;
import com.kingcmaioa.database.model.dto.PrepSqlDTO;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.sql.enums.base.SqlComEnum;
import com.kingcmaioa.database.sql.model.SqlPrintHandler;
import com.kingcmaioa.database.sql.param.FormatSqlDM;
import com.kingcmaioa.database.sql.param.FormatSqlKingbaseES;
import com.kingcmaioa.database.sql.param.FormatSqlMySQL;
import com.kingcmaioa.database.sql.param.FormatSqlOracle;
import com.kingcmaioa.database.sql.util.SqlFastUtil;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.database.util.JdbcUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.exception.DataTypeException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 数据同步
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DbSyncServiceImpl implements DbSyncService {
    
    private static Properties props;
    
    static {
        Properties props = new Properties();
        //设置可以获取remarks信息
        props.setProperty("remarks", "true");
        //设置可以获取tables remarks信息
        props.setProperty("useInformationSchema", "true");
        DbSyncServiceImpl.props = props;
    }
    
    private final DbLinkService dblinkService;
    
    private final DbTableService dbTableService;
    
    private final SqlPrintHandler sqlPrintHandler;
    
    private final DataSourceUtil dataSourceUtil;
    
    /**
     * 多租户创库
     */
    public static String creTenant(List<String> tableNameList, String dbEncode) {
        List<String> ignoreTables = Collections.singletonList("undo_log");
        StringBuilder insertTenant = new StringBuilder();
        for (String table : tableNameList) {
            if (ignoreTables.contains(table.toLowerCase())) {
                continue;
            }
            String fromTable = "${dbName}." + table;
            switch (dbEncode) {
                case DbBase.SQL_SERVER:
                    fromTable = "${dbName}.dbo." + table;
                    break;
                case DbBase.ORACLE:
                    fromTable = "{initSchema}." + table;
                    break;
                case DbBase.DM:
                case DbBase.KINGBASE_ES:
                case DbBase.MYSQL:
                default:
                    break;
            }
            insertTenant.append("INSERT INTO ")
                    .append(table)
                    .append(" SELECT * FROM ")
                    .append(fromTable)
                    .append(" where ")
                    .append(TableFieldsNameConst.F_TENANT_ID)
                    .append(" = '0'")
                    .append(";")
                    .append("\n");
        }
        return insertTenant.toString();
    }
    
    @Override
    public Integer executeCheck(String fromId, String toId, Map<String, String> convertRuleMap, String table)
            throws SQLException {
        DbLinkEntity dbLinkFrom;
        DbLinkEntity dbLinkTo;
        if ("0".equals(fromId)) {
            dbLinkFrom = dataSourceUtil.init();
        } else {
            dbLinkFrom = DbLinkEntity.newInstance(fromId);
        }
        if ("0".equals(toId)) {
            dbLinkTo = dataSourceUtil.init();
        } else {
            dbLinkTo = DbLinkEntity.newInstance(toId);
        }
        //验证一（同库无法同步数据）
        if (fromId.equals(toId) || (Objects.equals(dbLinkFrom.getHost(), dbLinkTo.getHost()) && (
                Objects.equals(dbLinkFrom.getPort(), dbLinkTo.getPort()) && (Objects.equals(dbLinkFrom.getDbName(),
                        dbLinkTo.getDbName()))))) {
            if (DbBase.ORACLE.equals(dbLinkFrom.getDbType()) || DbBase.DM.equals(dbLinkFrom.getDbType())) {
                if (dbLinkFrom.getUserName().equals(dbLinkTo.getUserName())) {
                    return -1;
                }
            } else {
                return -1;
            }
        }
        //验证二（表存在）
        if (dbTableService.isExistTable(toId, table) && Boolean.TRUE.equals(SqlFastUtil.tableDataExist(toId, table))) {
            //被同步表存在数据
            return 3;
        }
        
        // 表不存在
        if (!dbTableService.isExistTable(toId, table)) {
            return 2;
        }
        return 0;
    }
    
    @Override
    public void execute(String dbLinkIdFrom, String dbLinkIdTo, Map<String, String> convertRuleMap, String table)
            throws SQLException {
        executeTableCommon(dbLinkIdFrom, dbLinkIdTo, convertRuleMap, table);
    }
    
    private void logSuccess(List<String> tableList, String table, int i) {
        log.info("表：（{}）同步成功！({}/{})", table, i + 1, tableList.size());
    }
    
    private void logFail(List<String> tableList, String table, int i) {
        log.info("表：（{}）同步失败！({}/{})", table, i + 1, tableList.size());
    }
    
    @Override
    public Map<String, Integer> executeBatch(String dbLinkIdFrom, String dbLinkIdTo, Map<String, String> convertRuleMap,
            List<String> tableList) {
        Map<String, Integer> messageMap = new HashMap<>(16);
        for (int i = 0; i < tableList.size(); i++) {
            String table = tableList.get(i);
            try {
                executeTableCommon(dbLinkIdFrom, dbLinkIdTo, convertRuleMap, table);
                messageMap.put(table, 1);
                logSuccess(tableList, table, i);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                messageMap.put(table, 0);
                logFail(tableList, table, i);
            }
        }
        return messageMap;
    }
    
    /**
     * 【主要】同步建表操作
     */
    public void executeTableCommon(String fromLinkId, String toLinkId, Map<String, String> convertRuleMap, String table)
            throws SQLException {
        sqlPrintHandler.tableInfo(table);
        DbLinkEntity dbLinkFrom = dblinkService.getResource(fromLinkId);
        DbLinkEntity dbLinkTo = dblinkService.getResource(toLinkId);
        // 1、删除To表
        try {
            // 2、创建To表
            DbTableFieldModel tableMod = convertFileDataType(dbTableService.getDbTableModel(fromLinkId, table),
                    convertRuleMap, dbLinkFrom.getDbType(), dbLinkTo.getDbType());
            if (Boolean.FALSE.equals(sqlPrintHandler.getPrintFlag())) {
                SqlFastUtil.dropTable(dbLinkTo, table);
            }
            SqlFastUtil.creTable(dbLinkTo, tableMod);
            // 3、同步数据 From -> To
            SqlFastUtil.batchInsert(table, dbLinkTo, getInsertMapList(dbLinkFrom, dbLinkTo.getDbType(), table));
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }
    
    /**
     * 打印初始脚本
     *
     * @param dbLinkIdFrom 数据连接ID
     * @param printType    dbInit:初始脚本、dbStruct:表结构、dbData:数据、tenant:多租户
     */
    @Override
    public Map<String, Integer> printDbInit(String dbLinkIdFrom, String dbTypeTo, List<String> tableList,
            Map<String, String> convertRuleMap, String printType)
            throws SQLException, IOException, ClassNotFoundException, DataTypeException, InvocationTargetException,
            IllegalAccessException, NoSuchMethodException {
        DbLinkEntity dbLinkEntity = DbLinkEntity.newInstance(dbLinkIdFrom);
        if (CollUtil.isEmpty(tableList)) {
            tableList = SqlFastUtil.getTableList(dbLinkEntity)
                    .stream()
                    .map(DbTableFieldModel::getTable)
                    .collect(Collectors.toList());
        }
        List<String> tableNameList = new ArrayList<>();
        Map<String, Integer> messageMap = new HashMap<>(16);
        for (int i = 0; i < tableList.size(); i++) {
            String table = tableList.get(i);
            sqlPrintHandler.tableInfo(table);
            tableNameList.add(table);
            DbTableFieldModel dbTableFieldModel;
            if (true) {
                // 方式一：通过JDBC查询表字段信息
                dbTableFieldModel = convertFileDataType(
                        new JdbcTableModel(dbLinkEntity, table).convertDbTableFieldModel(), convertRuleMap,
                        dbLinkEntity.getDbType(), dbTypeTo);
            } else {
                // 方式二：通过SQL语句获取的表字段信息
                dbTableFieldModel = convertFileDataType(dbTableService.getDbTableModel(dbLinkIdFrom, table),
                        convertRuleMap, dbLinkEntity.getDbType(), dbTypeTo);
            }
            List<Map<String, Object>> tableData = getInsertMapList(dbLinkEntity, dbTypeTo, table);
            DbLinkEntity dbLink = new DbLinkEntity(dbTypeTo);
            try {
                switch (printType) {
                    case "dbInit":
                    case "dbNull":
                        SqlFastUtil.creTable(dbLink, dbTableFieldModel);
                        SqlFastUtil.batchInsert(table, dbLink, tableData);
                        break;
                    case "tenantCre":
                        SqlFastUtil.creTable(dbLink, dbTableFieldModel);
                        break;
                    case "dbStruct":
                        SqlFastUtil.creTable(dbLink, dbTableFieldModel);
                        break;
                    case "dbData":
                        SqlFastUtil.batchInsert(table, dbLink, tableData);
                        break;
                    default:
                        break;
                }
                messageMap.put(table, 1);
                logSuccess(tableList, table, i);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                messageMap.put(table, 0);
                logFail(tableList, table, i);
            }
        }
        if ("tenantCreNoTab".equals(printType) || "tenantCre".equals(printType)) {
            sqlPrintHandler.append("\n\n").append(creTenant(tableNameList, dbTypeTo));
        }
        return messageMap;
    }
    
    /**
     * 获取插入数据map
     */
    public List<Map<String, Object>> getInsertMapList(DbLinkEntity dbLinkFrom, String toDbType, String table)
            throws SQLException, IOException {
        List<List<JdbcColumnModel>> modelList = JdbcUtil.queryJdbcColumns(
                new PrepSqlDTO(SqlComEnum.SELECT_TABLE.getOutSql(table)).withConn(dbLinkFrom)).get();
        List<Map<String, Object>> insertMapList = new ArrayList<>();
        for (List<JdbcColumnModel> jdbcColumnModels : modelList) {
            Map<String, Object> map = new HashMap<>();
            for (JdbcColumnModel jdbcColumnModel : jdbcColumnModels) {
                map.put(jdbcColumnModel.getField(), checkValue(jdbcColumnModel, dbLinkFrom.getDbType()));
                // Oracle空串处理
                FormatSqlOracle.nullValue(toDbType, jdbcColumnModel, map);
                // KingbaseES空串处理
                FormatSqlKingbaseES.nullValue(toDbType, jdbcColumnModel, map);
            }
            insertMapList.add(map);
        }
        return insertMapList;
    }
    
    // 不同数据库之间，特殊数据类型与值校验
    private Object checkValue(JdbcColumnModel model, String dbType) throws SQLException, IOException {
        Function<String, Boolean> checkVal = (dataType) -> model.getDataType().equalsIgnoreCase(dataType)
                && model.getValue() != null;
        switch (dbType) {
            case DbBase.MYSQL:
                /* MySQL设置tinyint类型且长度为1时，JDBC读取时会变成BIT类型，java类型为Boolean类型。
                   1:true , 0:false */
                if (Boolean.TRUE.equals(checkVal.apply("BIT"))) {
                    return String.valueOf(model.getValue());
                }
                return FormatSqlOracle.timestamp(model.getValue());
            case DbBase.ORACLE:
                if (Boolean.TRUE.equals(checkVal.apply("NCLOB"))) {
                    return String.valueOf(model.getValue());
                }
                return FormatSqlOracle.timestamp(model.getValue());
            case DbBase.SQL_SERVER:
            
            case DbBase.KINGBASE_ES:
            case DbBase.DM:
                if (Boolean.TRUE.equals(checkVal.apply("CLOB")) && model.getValue() instanceof NClobProxyImpl) {
                    FormatSqlDM.getClob((NClobProxyImpl) (model.getValue()));
                }
                return model.getValue();
            case DbBase.POSTGRE_SQL:
                return model.getValue();
            default:
                return model.getValue();
        }
    }
    
    /**
     * 【处理字段类型】
     */
    private DbTableFieldModel convertFileDataType(DbTableFieldModel dbTableFieldModel,
            Map<String, String> convertRuleMap, String fromDbEncode, String toDbEncode)
            throws DataTypeException, ClassNotFoundException, InvocationTargetException, IllegalAccessException,
            NoSuchMethodException {
        String table = dbTableFieldModel.getTable();
        List<DbFieldModel> fields = dbTableFieldModel.getDbFieldModelList();
        // 规则Map里的（默认）去除
        if (convertRuleMap != null) {
            convertRuleMap.forEach((key, val) -> convertRuleMap.put(key, val.replace(" (默认)", "")));
        }
        for (DbFieldModel field : fields) {
            try {
                // 设置转换数据类型
                field.getDtModelDTO()
                        .setConvertTargetDtEnum(
                                DtSyncUtil.getToCovert(fromDbEncode, toDbEncode, field.getDataType(), convertRuleMap));
                if (toDbEncode.equals(DbBase.MYSQL)) {
                    FormatSqlMySQL.checkMysqlFieldPrimary(field, table);
                }
            } catch (DataException exception) {
                log.info("表_{}:{}", table, exception.getMessage());
                DataException dataException = new DataException(
                        "目前还未支持数据类型" + toDbEncode + "." + table + "（" + field.getDataType() + "）");
                log.error(exception.getMessage(), exception);
                // 类型寻找失败转换成字符串
                field.setDataType(DtModelDTO.getStringFixedDt(toDbEncode));
                throw dataException;
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                if (e instanceof DataTypeException) {
                    throw e;
                }
                log.info(e.getMessage());
            }
        }
        return dbTableFieldModel;
    }
    
}

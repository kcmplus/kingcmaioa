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
package com.kingcmaioa.database.sql.util;

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.constant.DbAliasConst;
import com.kingcmaioa.database.enums.DbAliasEnum;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbtable.DbTableFieldModel;
import com.kingcmaioa.database.model.dto.PrepSqlDTO;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.sql.enums.base.SqlComEnum;
import com.kingcmaioa.database.sql.model.SqlPrintHandler;
import com.kingcmaioa.database.sql.param.FormatSqlOracle;
import com.kingcmaioa.database.sql.param.base.FormatSql;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.database.util.JdbcUtil;
import com.kingcmaioa.database.util.NotTenantPluginHolder;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 常用SQL快捷使用工具
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-11
 */
@Slf4j
public class SqlFastUtil {
    
    private static final SqlPrintHandler SQL_PRINT_HANDLER = SpringContext.getBean(SqlPrintHandler.class);
    
    private SqlFastUtil() {
    }
    
    /**
     * 添加表
     */
    public static void creTable(DbLinkEntity dbLinkEntity, DbTableFieldModel dbTableFieldModel) throws SQLException {
        List<DbFieldModel> dbFieldModelList = dbTableFieldModel.getDbFieldModelList();
        // 生成表
        List<String> fieldSqlList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(dbFieldModelList)) {
            List<String> primaryKeys = new ArrayList<>();
            for (DbFieldModel fieldModel : dbFieldModelList) {
                String fieldSql = SqlComEnum.CREATE_TABLE.getOutSqlByDb(dbLinkEntity.getDbType(),
                        // 表
                        "",
                        // 字段
                        FormatSql.getFieldName(fieldModel.getField(), dbLinkEntity.getDbType()),
                        // 数据类型
                        fieldModel.formatDataTypeByView(dbLinkEntity.getDbType()),
                        // 默认值
                        FormatSql.defaultCheck(fieldModel, dbLinkEntity.getDbType()),
                        // 非空（默认允空NULL）
                        fieldModel.getNullSign().equals(DbAliasConst.NOT_NULL) ? fieldModel.getNullSign() : "",
                        // 主键
                        //fieldModel.getIsPrimaryKey() != null && fieldModel.getIsPrimaryKey() ? "PRIMARY KEY" : "",
                        // 自增
                        fieldModel.getIsAutoIncrement() != null && fieldModel.getIsAutoIncrement() ? "AUTO_INCREMENT"
                                : "",
                        // 注释
                        "COMMENT '" + fieldModel.getComment() + "'");
                if (Boolean.TRUE.equals(fieldModel.getIsPrimaryKey())) {
                    primaryKeys.add(fieldModel.getField());
                }
                Matcher matcher = Pattern.compile("【([\\s\\S]+)】").matcher(fieldSql);
                if (matcher.find()) {
                    String fieldSqlFragment = matcher.group(1);
                    fieldSqlList.add("\t" + (fieldSqlFragment.replaceAll("\\s+", " ").trim()));
                } else {
                    throw new DataException(MsgCode.DB015.get());
                }
            }
            String sql = SqlComEnum.CREATE_TABLE.getOutSqlByDb(dbLinkEntity.getDbType(),
                    SqlFrameUtil.htmlE(dbTableFieldModel.getTable()), null, null, null, null, null, null,
                    StringUtils.join(primaryKeys, ",")).replaceAll("【.+】", StringUtils.join(fieldSqlList, ",\n"));
            NotTenantPluginHolder.setNotSwitchFlag();
            // 打印或生成
            if (Boolean.FALSE.equals(SQL_PRINT_HANDLER.cretable(sql))) {
                JdbcUtil.creUpDe(new PrepSqlDTO(sql).withConn(dbLinkEntity));
            }
            // ORACLE特殊自增方式
            FormatSqlOracle.autoIncrement(dbLinkEntity, dbTableFieldModel);
        } else {
            throw new DataException(MsgCode.DB016.get());
        }
        // 生成注释
        commentTable(dbLinkEntity, dbTableFieldModel.getTable(), dbTableFieldModel.getComment());
        if (!DbTypeUtil.checkMySQL(dbLinkEntity)) {
            creTableCommentFiled(dbLinkEntity, dbTableFieldModel.getTable(), dbFieldModelList);
        }
    }
    
    /**
     * 添加字段
     */
    public static List<Boolean> addField(DbLinkEntity dbLinkEntity, String table, List<DbFieldModel> dbFieldModelList)
            throws SQLException {
        // 原表字段集合
        List<DbFieldModel> originFieldList = getFieldList(dbLinkEntity, table);
        List<Boolean> existsFieldFlagList = new ArrayList<>();
        for (DbFieldModel dbFieldModel : dbFieldModelList) {
            boolean existsFieldFlag = false;
            // 查询表添加这个的字段是否已存在，不存在则执行添加
            for (DbFieldModel originFile : originFieldList) {
                if (originFile.getField().equalsIgnoreCase(dbFieldModel.getField())) {
                    existsFieldFlag = true;
                    break;
                }
            }
            existsFieldFlagList.add(existsFieldFlag);
            if (existsFieldFlag) {
                continue;
            }
            String sql = SqlComEnum.ADD_COLUMN.getOutSqlByDb(dbLinkEntity.getDbType(), "ADD", table,
                    dbFieldModel.getField(), dbFieldModel.formatDataTypeByView(dbLinkEntity.getDbType()),
                    dbFieldModel.getNullSign(), FormatSql.defaultCheck(dbFieldModel, dbLinkEntity.getDbType()),
                    "'" + dbFieldModel.getComment() + "'");
            NotTenantPluginHolder.setNotSwitchFlag();
            JdbcUtil.creUpDe(new PrepSqlDTO(sql).withConn(dbLinkEntity));
            // 字段注释
            if (!DbTypeUtil.checkMySQL(dbLinkEntity)) {
                commentFiled(dbLinkEntity, table, dbFieldModel.getField(), dbFieldModel.getDataType(),
                        dbFieldModel.getComment());
            }
        }
        return existsFieldFlagList;
    }
    
    /**
     * 删表
     */
    public static Boolean dropTable(DbLinkEntity dbLinkEntity, String table) throws SQLException {
        NotTenantPluginHolder.setNotSwitchFlag();
        String sql = SqlComEnum.DROP_TABLE.getOutSql(SqlFrameUtil.htmlE(table));
        int flag = 0;
        if (Boolean.FALSE.equals(SQL_PRINT_HANDLER.cretable(sql))) {
            flag = JdbcUtil.delete(new PrepSqlDTO(sql).withConn(dbLinkEntity));
        }
        return flag > 0;
    }
    
    /**
     * 表重命名
     */
    public static Boolean reTableName(DbLinkEntity dbLinkEntity, String oldTable, String newTable) throws SQLException {
        NotTenantPluginHolder.setNotSwitchFlag();
        int i = JdbcUtil.creUpDe(new PrepSqlDTO(
                SqlComEnum.RE_TABLE_NAME.getOutSqlByDb(dbLinkEntity.getDbType(), oldTable, newTable)).withConn(
                dbLinkEntity));
        return i > 0;
    }
    
    /**
     * 表注释
     */
    public static Boolean commentTable(DbLinkEntity dbLinkEntity, String table, String comment) throws SQLException {
        String sql = SqlComEnum.COMMENT_TABLE.getOutSqlByDb(dbLinkEntity.getDbType(), SqlFrameUtil.htmlE(table),
                "'" + SqlFrameUtil.htmlE(comment) + "'");
        NotTenantPluginHolder.setNotSwitchFlag();
        if (Boolean.FALSE.equals(SQL_PRINT_HANDLER.comment(sql))) {
            JdbcUtil.creUpDe(new PrepSqlDTO(sql).withConn(dbLinkEntity));
        }
        return true;
    }
    
    /**
     * 批量字段注释
     */
    private static Boolean creTableCommentFiled(DbLinkEntity dbLinkEntity, String table,
            List<DbFieldModel> dbFieldModelList) throws SQLException {
        String dbEncode = dbLinkEntity.getDbType();
        for (DbFieldModel dbFieldModel : dbFieldModelList) {
            String sql = SqlComEnum.COMMENT_COLUMN.getOutSqlByDb(dbEncode, table,
                    FormatSql.getFieldName(dbFieldModel.getField(), dbEncode), "'" + dbFieldModel.getComment() + "'",
                    dbFieldModel.formatDataTypeByView(dbEncode), null);
            if (Boolean.FALSE.equals(SQL_PRINT_HANDLER.comment(sql))) {
                JdbcUtil.update(new PrepSqlDTO(sql).withConn(dbLinkEntity));
            }
        }
        return true;
    }
    
    /**
     * 字段注释
     */
    public static Boolean commentFiled(DbLinkEntity dbLinkEntity, String table, String column, String dataType,
            String comment) throws SQLException {
        String sql = SqlComEnum.COMMENT_COLUMN.getOutSqlByDb(dbLinkEntity.getDbType(), table, column,
                "'" + comment + "'", dataType, null);
        NotTenantPluginHolder.setNotSwitchFlag();
        int i = JdbcUtil.creUpDe(new PrepSqlDTO(sql).withConn(dbLinkEntity));
        return i > 0;
    }
    
    /**
     * 获取分页SQL语句
     *
     * @param selectSql   查询SQL语句
     * @param orderColumn 排序字段
     * @param orderSign   ASC（ascend）：升序 1234 放空默认 DESC（descend）：降序 4321batchInsert
     * @param currentPage 当前页
     * @param pageSize    页面大小
     * @return String[] 0：分页查询语句 1：统计条数语句
     */
    public static String[] getPageSql(String dbEncode, String selectSql, String orderColumn, String orderSign,
            Integer currentPage, Integer pageSize) throws DataException {
        // 排序
        if (StringUtil.isEmpty(orderColumn)) {
            throw new DataException("分页查询缺少排序字段");
        }
        orderSign = StringUtil.isEmpty(orderSign) ? "" : orderSign;
        // 起始下标
        String beginIndex = Integer.toString((currentPage - 1) * pageSize);
        // 结束下标
        String endIndex = Integer.toString(currentPage * pageSize);
        return new String[] {SqlComEnum.ORDER_PAGE.getOutSqlByDb(dbEncode, selectSql, orderColumn, beginIndex, endIndex,
                pageSize.toString(), orderSign),
                SqlComEnum.COUNT_SIZE.getOutSqlByDb(dbEncode, DbAliasEnum.TOTAL_RECORD.getAlias(dbEncode), selectSql)};
    }
    
    public static String[] getPageSql(String dbEncode, String selectSql, Pagination pagination) throws DataException {
        return getPageSql(dbEncode, selectSql, pagination.getSidx(), pagination.getSort(),
                (int) pagination.getCurrentPage(), (int) pagination.getPageSize());
    }
    
    /**
     * 批量添加
     */
    public static void batchInsert(String table, DbLinkEntity dbLinkEntity, List<Map<String, Object>> multiDataMapList)
            throws SQLException {
        // 表数据清空语句打印
        if (Boolean.TRUE.equals(SQL_PRINT_HANDLER.getPrintFlag()) && !multiDataMapList.isEmpty()) {
            SQL_PRINT_HANDLER.deleteAllInfo(SqlComEnum.DELETE_ALL.getOutSqlByDb(dbLinkEntity.getDbType(), table));
        }
        
        int total = multiDataMapList.size();
        int start = 1;
        for (Map<String, Object> dataMap : multiDataMapList) {
            if (total > 100) {
                log.info("表:" + table + "_数据：(" + start + "/" + total + ")");
                start++;
            }
            insert(dbLinkEntity, table, dataMap);
        }
    }
    
    /**
     * 单条插入
     */
    public static void insert(DbLinkEntity dbLinkEntity, String table, Map<String, Object> dataMap)
            throws SQLException {
        String dbEncode = dbLinkEntity.getDbType();
        // 插入语句打印
        if (Boolean.TRUE.equals(SQL_PRINT_HANDLER.getPrintFlag())) {
            SQL_PRINT_HANDLER.insert(formatInsertSql(dataMap, table, dbEncode));
        } else {
            List<String> formatFieldList = new ArrayList<>();
            List<String> signList = new ArrayList<>();
            List<Object> valueList = new ArrayList<>();
            for (Map.Entry<String, Object> map : dataMap.entrySet()) {
                signList.add("?");
                valueList.add(map.getValue());
                formatFieldList.add(FormatSql.getFieldName(map.getKey(), dbEncode));
            }
            PrepSqlDTO prepSqlDTO = new PrepSqlDTO(
                    SqlComEnum.INSERT.getOutSqlByDb(dbEncode, table, String.join(",", formatFieldList),
                            String.join(",", signList)), valueList).withConn(dbLinkEntity);
            JdbcUtil.insert(prepSqlDTO);
        }
    }
    
    private static String formatInsertSql(Map<String, Object> dataMap, String table, String dbEncode) {
        List<String> fieldList = new ArrayList<>();
        List<String> valueList = new ArrayList<>();
        StringBuilder oracleClobUpdate = new StringBuilder();
        for (Map.Entry<String, Object> field : dataMap.entrySet()) {
            String column = field.getKey();
            Object columnValue = field.getValue();
            // 特殊处理：存在值超过2000的字符
            columnValue = FormatSqlOracle.clobExecute(dbEncode, columnValue, dataMap, oracleClobUpdate);
            columnValue = FormatSqlOracle.blobExecute(dbEncode, columnValue, dataMap, oracleClobUpdate);
            // 字段处理
            fieldList.add(FormatSql.getFieldName(column, dbEncode));
            // 值处理
            valueList.add(FormatSql.formatValue(columnValue, dbEncode));
        }
        return SqlComEnum.INSERT.getOutSqlByDb(dbEncode, table, String.join(",", fieldList),
                String.join(",", valueList)) + ";\n" + (StringUtils.isNotEmpty(oracleClobUpdate)
                ? oracleClobUpdate.toString() : "");
    }
    
    /**
     * 模糊查询
     */
    public static String getFuzzyQuerySql(String selectSql, String column, String keyWord) throws DataException {
        if (StringUtil.isNotEmpty(keyWord)) {
            return SqlComEnum.LIKE.getOutSql(selectSql, column, "%" + keyWord + "%");
        }
        return selectSql;
    }
    
    /**
     * 判断表数据存在
     */
    public static Boolean tableDataExist(String dbLinkId, String table) {
        DbLinkEntity dbLinkEntity = PrepSqlDTO.getDbLinkFun().apply(dbLinkId);
        String sql = SqlComEnum.COUNT_SIZE_TABLE.getOutSqlByDb(dbLinkEntity.getDbType(), "F_COUNT", table);
        NotTenantPluginHolder.setNotSwitchFlag();
        return JdbcUtil.queryOneInt(new PrepSqlDTO(sql).withConn(dbLinkId), "F_COUNT") > 0;
    }
    
    /**
     * 统计表数据行数
     */
    public static int getSum(DbLinkEntity dbLinkEntity, String table) {
        PrepSqlDTO dto = new PrepSqlDTO(SqlComEnum.COUNT_SIZE.getOutSql("COUNT_SUM",
                "SELECT * FROM " + FormatSql.getFieldName(table, dbLinkEntity.getDbType()))).withConn(dbLinkEntity);
        NotTenantPluginHolder.setNotSwitchFlag();
        return JdbcUtil.queryOneInt(dto, "COUNT_SUM");
    }
    
    public static List<DbFieldModel> getFieldList(DbLinkEntity dbLinkEntity, String table) throws SQLException {
        NotTenantPluginHolder.setNotSwitchFlag();
        return JdbcUtil.queryCustomMods(SqlComEnum.FIELDS.getPrepSqlDto(dbLinkEntity, table), DbFieldModel.class);
    }
    
    public static boolean isExistTable(DbLinkEntity dbLinkEntity, String table) {
        NotTenantPluginHolder.setNotSwitchFlag();
        Integer total = JdbcUtil.queryOneInt(SqlComEnum.EXISTS_TABLE.getPrepSqlDto(dbLinkEntity, table),
                DbAliasEnum.TOTAL.getAlias());
        return total > 0;
    }
    
    public static List<DbTableFieldModel> getTableList(DbLinkEntity dbLinkEntity, String methodName)
            throws SQLException {
        NotTenantPluginHolder.setNotSwitchFlag();
        List<DbTableFieldModel> list;
        if (StringUtil.isNotEmpty(methodName) && DbAliasEnum.TABLE_TYPE.getAlias().equals(methodName)) {
            list = JdbcUtil.queryCustomMods(SqlComEnum.TABLESANDVIEW.getPrepSqlDto(dbLinkEntity, ""),
                    DbTableFieldModel.class);
            return list.stream()
                    .sorted(Comparator.comparing(DbTableFieldModel::getType).thenComparing(DbTableFieldModel::getTable))
                    .collect(Collectors.toList());
        } else {
            list = JdbcUtil.queryCustomMods(SqlComEnum.TABLES.getPrepSqlDto(dbLinkEntity, ""), DbTableFieldModel.class);
        }
        // 排序
        return list.stream().sorted(Comparator.comparing(DbTableFieldModel::getTable)).collect(Collectors.toList());
    }
    
    public static List<DbTableFieldModel> getTableList(DbLinkEntity dbLinkEntity) throws SQLException {
        return getTableList(dbLinkEntity, null);
    }
    
    public static DbTableFieldModel getTable(DbLinkEntity dbLinkEntity, String table) throws SQLException {
        NotTenantPluginHolder.setNotSwitchFlag();
        List<DbTableFieldModel> dbTableFieldModelList = JdbcUtil.queryCustomMods(
                SqlComEnum.TABLE.getPrepSqlDto(dbLinkEntity, table), DbTableFieldModel.class);
        if (dbTableFieldModelList.isEmpty()) {
            throw new DataException(MsgCode.DB010.get(dbLinkEntity.getDbName(), table));
        }
        DbTableFieldModel dbTableFieldModel = dbTableFieldModelList.get(0);
        dbTableFieldModel.setDbEncode(dbLinkEntity.getDbType());
        return dbTableFieldModel;
    }
    
}

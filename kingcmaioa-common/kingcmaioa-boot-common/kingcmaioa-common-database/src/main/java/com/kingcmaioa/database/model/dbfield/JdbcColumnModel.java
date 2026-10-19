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
package com.kingcmaioa.database.model.dbfield;

import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.database.constant.DbAliasConst;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.datatype.model.DtModelDTO;
import com.kingcmaioa.database.model.dbfield.base.DbFieldModelBase;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.util.DbTypeUtil;
import lombok.Cleanup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC元数据表模型类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/06
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class JdbcColumnModel extends DbFieldModelBase {
    
    /**
     * 字段别名
     */
    private String label;
    
    /**
     * 字段类型jdbc编码
     */
    private Integer dtJdbcEncode;
    
    /**
     * 字段值
     */
    private Object value;
    
    /**
     * 所属表名
     */
    private String table;
    
    /**
     * 字段长度
     */
    private String size;
    
    /**
     * 字符长度 (charLength)
     */
    private Long columnSize;
    
    /**
     * 标度 (precision)
     */
    private Integer numPrecRadix;
    
    /**
     * 精度 (scale)
     */
    private Integer decimalDigits;
    
    /**
     * 字段位置
     */
    private String ordinalPosition;
    
    /**
     * 自增
     */
    private String autoIncrement;
    
    /**
     * java对应数据类型
     */
    private String javaDataType;
    
    /* ================== 内部方法 ================= */
    
    /**
     * 自增判断
     */
    private static Boolean convertIsAutoIncrement(String dbEncode, String sign) {
        switch (dbEncode) {
            case DbBase.MYSQL:
                return "YES".equalsIgnoreCase(sign);
            case DbBase.ORACLE:
            case DbBase.SQL_SERVER:
            case DbBase.KINGBASE_ES:
            case DbBase.DM:
            case DbBase.POSTGRE_SQL:
            default:
                return false;
        }
    }
    
    /**
     * 获取字段元数据对象集合(所有字段) 注意：只能获取结构，无法获取值
     *
     * @param conn  数据连接
     * @param table 表名
     * @return ignore
     * @throws SQLException ignore
     */
    public static List<JdbcColumnModel> getList(Connection conn, String table, List<String> primaryFields)
            throws SQLException {
        @Cleanup ResultSet rs = getColumnMetaDateRs(conn, table);
        List<JdbcColumnModel> list = new ArrayList<>();
        while (rs.next()) {
            JdbcColumnModel column = new JdbcColumnModel();
            // 表名
            column.setTable(rs.getString(KeyConst.TABLE_NAME));
            // 列名称：
            column.setField(rs.getString(KeyConst.COLUMN_NAME));
            // java.sql.Types
            column.setJavaDataType(rs.getString(KeyConst.DATA_TYPE));
            // 字段类型：
            column.setDataType(rs.getString(KeyConst.TYPE_NAME));
            // 列的大小(标度)：当字符类型表示CharLength，数字类型表示Precision
            column.setColumnSize(rs.getLong(KeyConst.COLUMN_SIZE));
            // 小数部分的位数(精度)：
            column.setDecimalDigits(rs.getInt(KeyConst.DECIMAL_DIGITS));
            // 描述列的注释：
            column.setComment(rs.getString(KeyConst.REMARKS));
            // 该列的默认值：
            column.setDefaultValue(rs.getString(KeyConst.COLUMN_DEF));
            // 列中的最大字节数：
            column.setLength(rs.getString(KeyConst.CHAR_OCTET_LENGTH));
            // 列的索引：
            column.setOrdinalPosition(rs.getString(KeyConst.ORDINAL_POSITION));
            // 是否允许使用 NULL：
            String isNull = rs.getString(KeyConst.IS_NULLABLE);
            column.setNullSign("YES".equalsIgnoreCase(isNull) ? DbAliasConst.NULL : DbAliasConst.NOT_NULL);
            // 指示此列是否自动增加：（部分数据库不支持）
            try {
                column.setAutoIncrement(rs.getString(KeyConst.IS_AUTOINCREMENT));
            } catch (Exception ignore) {
                // 忽略异常 不同来源的查询结果没有这个字段
            }
            // 是否是主键主键
            column.setIsPrimaryKey(primaryFields.stream().anyMatch(o -> o.equalsIgnoreCase(column.getField())));
            list.add(column);
        }
        return list;
    }
    
    /* ================== 静态方法 ================= */
    
    /**
     * 获取字段值相对元数据结果集
     *
     * @param rs          结果集
     * @param isLowercase 别名大小写
     * @param isValue     是否取值
     * @return 字段集合
     * @throws SQLException ignore
     */
    public static List<JdbcColumnModel> getList(ResultSet rs, Boolean isLowercase, Boolean isValue)
            throws SQLException {
        ResultSetMetaData md = rs.getMetaData();
        List<JdbcColumnModel> dbColumnModelList = new ArrayList<>();
        for (int i = 1; i <= md.getColumnCount(); i++) {
            JdbcColumnModel model = new JdbcColumnModel();
            model.setTable(md.getTableName(i));
            model.setField(md.getColumnName(i));
            // 非空判断
            model.setNullSign(md.isNullable(i) == 1 ? DbAliasConst.NULL : DbAliasConst.NOT_NULL);
            model.setLabel(
                    Boolean.TRUE.equals(isLowercase) ? md.getColumnLabel(i).toLowerCase() : md.getColumnLabel(i));
            model.setDataType(md.getColumnTypeName(i));
            model.setValue(Boolean.TRUE.equals(isValue) ? rs.getObject(i) : null);
            dbColumnModelList.add(model);
        }
        return dbColumnModelList;
    }
    
    /**
     * 从conn中获取数据库的表元数据
     *
     * @param conn 数据连接
     * @return 返回表元数据
     * @throws SQLException ignore
     */
    public static ResultSet getColumnMetaDateRs(Connection conn, String table) throws SQLException {
        DatabaseMetaData dbMetaData = conn.getMetaData();
        switch (DbTypeUtil.getDb(conn).getKingcmaioaDbEncode()) {
            case DbBase.SQL_SERVER:
                return dbMetaData.getColumns(conn.getCatalog(), "dbo", table, null);
            case DbBase.POSTGRE_SQL:
                return dbMetaData.getColumns(conn.getCatalog(), "public", table, null);
            case DbBase.KINGBASE_ES:
                return dbMetaData.getColumns(conn.getCatalog(), conn.getSchema(), table, null);
            case DbBase.MYSQL:
            default:
                return dbMetaData.getColumns(conn.getCatalog(), dbMetaData.getUserName(), table, null);
        }
        
    }
    
    /* ================================== 结果集 ================================== */
    
    /**
     * 字段结构
     */
    public DbFieldModel convertDbFieldModel(String dbEncode) throws ClassNotFoundException {
        DbFieldModel dbFieldModel = new DbFieldModel();
        dbFieldModel.setField(getField());
        dbFieldModel.setComment(getComment());
        dbFieldModel.setDataType(getDataType());
        dbFieldModel.setIsPrimaryKey(getIsPrimaryKey());
        dbFieldModel.setIsAutoIncrement(convertIsAutoIncrement(dbEncode, getAutoIncrement()));
        dbFieldModel.setNullSign(getNullSign());
        dbFieldModel.setDefaultValue(getDefaultValue());
        DtInterface dtEnum = DtInterface.newInstanceByDt(getDataType(), dbEncode);
        assert dtEnum != null;
        dbFieldModel.setDtModelDTO(new DtModelDTO(dtEnum, this.columnSize, Integer.parseInt(this.columnSize.toString()),
                this.decimalDigits));
        return dbFieldModel;
    }
    
}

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

import com.google.common.collect.ImmutableMap;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.model.dbtable.form.DbTableCopy;
import com.kingcmaioa.base.service.DbLinkService;
import com.kingcmaioa.base.service.DbTableService;
import com.kingcmaioa.constant.GenerateConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.datatype.db.DtDMEnum;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.datatype.viewshow.ViewDataTypeEnum;
import com.kingcmaioa.database.datatype.viewshow.constant.DtViewConst;
import com.kingcmaioa.database.enums.DbAliasEnum;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbtable.DbTableFieldModel;
import com.kingcmaioa.database.model.dto.PrepSqlDTO;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.model.page.DbTableDataForm;
import com.kingcmaioa.database.model.page.JdbcPageMod;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.source.impl.DbPostgre;
import com.kingcmaioa.database.sql.enums.base.SqlComEnum;
import com.kingcmaioa.database.sql.util.SqlFastUtil;
import com.kingcmaioa.database.sql.util.SqlFrameUtil;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.database.util.JdbcUtil;
import com.kingcmaioa.database.util.NotTenantPluginHolder;
import com.kingcmaioa.database.util.TableUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 数据管理
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DbTableServiceImpl implements DbTableService {
    
    private final DbLinkService dblinkService;
    
    // 表名验证及规范
    private static String getTableName(String tableName, boolean isUpperCase, boolean isLowerCase) {
        if (StringUtil.isEmpty(tableName) || !tableName.matches("^[a-zA-Z]\\w*$") || tableName.contains("__")) {
            throw new DataException(MsgCode.VS021.get(tableName));
        }
        if (isUpperCase) {
            tableName = tableName.toUpperCase();
        } else {
            tableName = isLowerCase ? tableName.toLowerCase() : tableName;
        }
        return tableName;
    }
    
    @Override
    public List<DbTableFieldModel> getList(String dbLinkId, String methodName) throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbLinkId);
        return SqlFastUtil.getTableList(dbLinkEntity, methodName);
    }
    
    @Override
    public List<DbTableFieldModel> getListPage(String dbLinkId, Page page) throws SQLException {
        List<DbTableFieldModel> list = getList(dbLinkId, DbAliasEnum.TABLE_TYPE.getAlias());
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            // 过滤不符条件的元素
            String keyWord = SqlFrameUtil.keyWordTrim(page.getKeyword()).toLowerCase();
            list = list.stream()
                    .filter(t ->
                            (StringUtil.isNotEmpty(t.getComment()) && t.getComment().toLowerCase().contains(keyWord))
                                    || t.getTable().toLowerCase().contains(keyWord))
                    .collect(Collectors.toList());
        }
        return list;
    }
    
    @Override
    public List<DbTableFieldModel> getListPage(String dbLinkId, Pagination pagination) throws SQLException {
        List<DbTableFieldModel> list = getList(dbLinkId, null);
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            // 过滤不符条件的元素
            String keyWord = SqlFrameUtil.keyWordTrim(pagination.getKeyword()).toLowerCase();
            list = list.stream()
                    .filter(t ->
                            (StringUtil.isNotEmpty(t.getComment()) && t.getComment().toLowerCase().contains(keyWord))
                                    || t.getTable().toLowerCase().contains(keyWord))
                    .collect(Collectors.toList());
        }
        long beginIndex = (pagination.getCurrentPage() - 1) * pagination.getPageSize();
        long endIndex = beginIndex + pagination.getPageSize();
        List<DbTableFieldModel> listVO = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (beginIndex <= i && i < endIndex) {
                listVO.add(list.get(i));
            }
        }
        pagination.setTotal(list.size());
        return listVO;
    }
    
    @Override
    public DbTableFieldModel getTable(String dbLinkId, String table) throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbLinkId);
        DbTableFieldModel dbTableFieldModel = SqlFastUtil.getTable(dbLinkEntity, table);
        dbTableFieldModel.setHasTableData(getSum(dbLinkId, table) > 0);
        return dbTableFieldModel;
    }
    
    @Override
    public List<DbFieldModel> getFieldList(String dbLinkId, String table) throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbLinkId);
        return SqlFastUtil.getFieldList(dbLinkEntity, table);
    }
    
    @Override
    public boolean isExistTable(String dbLinkId, String table) throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbLinkId);
        return SqlFastUtil.isExistTable(dbLinkEntity, table);
    }
    
    @Override
    public boolean dropExistsTable(String dbLinkId, String table) throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbLinkId);
        if (isExistTable(dbLinkId, table)) {
            return SqlFastUtil.dropTable(dbLinkEntity, table);
        }
        return true;
    }
    
    @Override
    public List<Map<String, Object>> getData(DbTableDataForm dbTableDataForm, String dbLinkId, String table)
            throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbLinkId);
        JdbcPageMod result = new JdbcPageMod();
        String orderKey = dbTableDataForm.getField();
        // 防止SQL注入
        String finalOrderKey = orderKey;
        if (getFieldList(dbLinkId, table).stream().noneMatch(field -> field.getField().equals(finalOrderKey))) {
            throw new DataException("排序字段不存在");
        }
        if (dbLinkEntity != null) {
            List<Object> dataList = new ArrayList<>();
            if (DbTypeUtil.checkPostgre(dbLinkEntity)) {
                table = DbPostgre.getTable(table);
                orderKey = DbPostgre.getTable(orderKey);
            }
            StringBuilder sql = new StringBuilder(SqlComEnum.SELECT_TABLE.getOutSql(table));
            //模糊查询
            if (!StringUtil.isEmpty(dbTableDataForm.getKeyword()) && !StringUtil.isEmpty(orderKey)) {
                sql.append(" where ").append(orderKey).append(" like ?");
                dataList.add("%" + SqlFrameUtil.keyWordTrim(dbTableDataForm.getKeyword()) + "%");
            }
            result = JdbcUtil.queryPage(new PrepSqlDTO(sql.toString(), dataList).withConn(dbLinkEntity),
                            checkOrderKey(orderKey, dbLinkId, table, dbLinkEntity.getDbType()),
                            (int) dbTableDataForm.getCurrentPage(), (int) dbTableDataForm.getPageSize())
                    .setIsLowerCase(true)
                    .setIsAlias(true)
                    .get();
        }
        dbTableDataForm.setTotal(result.getTotalRecord());
        return (List<Map<String, Object>>) result.getDataList();
    }
    
    private String checkOrderKey(String orderKey, String dbLinkId, String table, String dbEncode) {
        try {
            if (DbBase.DM.equals(dbEncode)) {
                List<DbFieldModel> fieldList = getFieldList(dbLinkId, table);
                Optional<DbFieldModel> first = fieldList.stream()
                        .filter(field -> field.getField().equals(orderKey))
                        .findFirst();
                if (first.isPresent()) {
                    String dataType = first.get().getDataType();
                    if (dataType.equals(DtDMEnum.CLOB.getDataType()) || dataType.equals(DtDMEnum.TEXT.getDataType())) {
                        Optional<DbFieldModel> first1 = fieldList.stream()
                                .filter(field -> field.getField().toLowerCase().contains("id"))
                                .findFirst();
                        if (first1.isPresent()) {
                            return first1.get().getField();
                        }
                        
                    }
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return orderKey;
    }
    
    @Override
    public int getSum(String dbLinkId, String table) throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbLinkId);
        return SqlFastUtil.getSum(dbLinkEntity, table);
    }
    
    /**
     * =====================增删改========================
     **/
    
    @Override
    public void delete(String dbLinkId, String table) throws SQLException {
        // 校验
        checkTab(table, dbLinkId, 1);
        SqlFastUtil.dropTable(dblinkService.getResource(dbLinkId), table);
    }
    
    @Override
    public void deleteAllTable(String dbLinkId, String dbType) throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbLinkId);
        if (!dbLinkEntity.getDbType().equals(dbType)) {
            throw new SQLException("数据库类型不符");
        }
        for (DbTableFieldModel dbTableFieldModel : SqlFastUtil.getTableList(dbLinkEntity)) {
            SqlFastUtil.dropTable(dbLinkEntity, dbTableFieldModel.getTable());
        }
    }
    
    @Override
    public int createTable(DbTableFieldModel dbTableFieldModel)
            throws SQLException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbTableFieldModel.getDbLinkId());
        // 数据库编码查询校验 (打印模板校验)
        String opeDb = dbLinkEntity.getDbType();
        String creDb = dbTableFieldModel.getDbEncode();
        if (StringUtil.isNotEmpty(creDb) && !creDb.equals(opeDb)) {
            throw new DataException(MsgCode.DB008.get() + "：" + creDb + " -> " + opeDb);
        }
        // 强转表名
        boolean isUpperCase = (DbBase.DM.equals(opeDb) || DbBase.ORACLE.equals(opeDb));
        boolean isLowerCase = (DbBase.POSTGRE_SQL.equals(opeDb) || DbBase.KINGBASE_ES.equals(opeDb));
        String newTable = getTableName(dbTableFieldModel.getTable(), isUpperCase, isLowerCase);
        dbTableFieldModel.setTable(newTable);
        // 表重名判断
        if (isExistTable(dbTableFieldModel.getDbLinkId(), dbTableFieldModel.getTable())) {
            return 0;
        }
        // 表主键检验
        checkPrimary(dbTableFieldModel.getDbFieldModelList(), dbLinkEntity.getDbType());
        // 创建表
        SqlFastUtil.creTable(dbLinkEntity, dbTableFieldModel);
        return 1;
    }
    
    @Override
    public void update(DbTableFieldModel dbTableFieldModel)
            throws SQLException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        // 校验
        checkTab(dbTableFieldModel.getUpdateOldTable(), dbTableFieldModel.getDbLinkId(), 2);
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbTableFieldModel.getDbLinkId());
        //临时表名
        String oldTable = dbTableFieldModel.getUpdateOldTable();
        String newTable = dbTableFieldModel.getUpdateNewTable();
        String tempTabName = "Temp_" + TableUtil.getStringRandom(5);
        // 第一步：创建新表 (成功则删除旧表，失败则回滚)
        checkPrimary(dbTableFieldModel.getDbFieldModelList(), dbLinkEntity.getDbType());
        SqlFastUtil.creTable(dbLinkEntity, new DbTableFieldModel(tempTabName, dbTableFieldModel.getComment(),
                dbTableFieldModel.getDbFieldModelList()));
        // 第二步：删除旧表
        SqlFastUtil.dropTable(dbLinkEntity, oldTable);
        // 第三步：新表改名
        SqlFastUtil.reTableName(dbLinkEntity, tempTabName, newTable);
    }
    
    @Override
    public void addField(DbTableFieldModel dbTableFieldModel) throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbTableFieldModel.getDbLinkId());
        SqlFastUtil.addField(dbLinkEntity, dbTableFieldModel.getUpdateNewTable(),
                dbTableFieldModel.getDbFieldModelList());
    }
    
    /* ================复用代码================== */
    
    @Override
    public DbTableFieldModel getDbTableModel(String dbLinkId, String tableName) throws SQLException {
        NotTenantPluginHolder.setNotSwitchFlag();
        DbTableFieldModel dbTableModel = getList(dbLinkId, null).stream()
                .filter(m -> m.getTable().equals(tableName))
                .findFirst()
                .orElse(null);
        if (dbTableModel != null) {
            dbTableModel.setDbFieldModelList(getFieldList(dbLinkId, tableName));
            return dbTableModel;
        } else {
            throw new DataException("请在数据库中添加对应的数据表");
        }
    }
    
    /**
     * 校验表可操作
     *
     * @param table    表
     * @param dbLinkId 数据连接ID
     * @param type     1:删除 2:编辑
     */
    private void checkTab(String table, String dbLinkId, Integer type) throws SQLException {
        if (Boolean.TRUE.equals(TableUtil.checkByoTable(table))) {
            throw new DataException(type == 1 ? MsgCode.DB101.get() : MsgCode.DB102.get());
        }
        if (getSum(dbLinkId, table) > 0) {
            throw new DataException(type == 1 ? MsgCode.DB201.get() : MsgCode.DB202.get());
        }
    }
    
    /**
     * 检查主键
     *
     * @param tableFieldList 表字段集合
     * @throws DataException ignore
     */
    private void checkPrimary(List<DbFieldModel> tableFieldList, String dbEncode)
            throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        // 默认主键为字符串类型
        // 主键会自动添加"非空"限制，所以不用做判断。(为空不加语句，且数据库默认字段可为空)
        int autoIncrementNum = 0;
        for (DbFieldModel field : tableFieldList) {
            if (field.getIsAutoIncrement() != null && field.getIsAutoIncrement()) {
                field.setNullSign("NOT NULL");
                // 一张表最多只有一个自增主键，且此字段必须为primary key或者unique key。
                autoIncrementNum += 1;
                if (autoIncrementNum > 1) {
                    throw new DataException("一张表最多只运行有一个自增主键");
                }
                if (!(field.getDataType().equals(DtViewConst.INT) || field.getDataType().equals(DtViewConst.BIGINT))) {
                    throw new DataException("自增字段类型必须为数字类型");
                }
                if (Boolean.FALSE.equals(field.getIsPrimaryKey())) {
                    throw new DataException("自增字段类型必须为主键");
                }
            } else {
                if (Boolean.TRUE.equals(field.getIsPrimaryKey())) {
                    field.setNullSign("NOT NULL");
                    Method method = ViewDataTypeEnum.class.getMethod("getDt" + dbEncode + "Enum");
                    Map<ViewDataTypeEnum, String> allowDtMap = ImmutableMap.of(ViewDataTypeEnum.VARCHAR,
                            DtViewConst.VARCHAR, ViewDataTypeEnum.INT, DtViewConst.INT, ViewDataTypeEnum.BIGINT,
                            DtViewConst.BIGINT);
                    boolean primaryFlag = false;
                    for (Map.Entry<ViewDataTypeEnum, String> mapEntity : allowDtMap.entrySet()) {
                        DtInterface primaryVarcharEnum = (DtInterface) (method.invoke(mapEntity.getKey()));
                        boolean enumFlag = field.getDataType().equalsIgnoreCase(primaryVarcharEnum.getDataType());
                        boolean viewFlag = field.getDataType().equalsIgnoreCase(mapEntity.getValue());
                        if (enumFlag || viewFlag) {
                            primaryFlag = true;
                        }
                    }
                    if (!primaryFlag) {
                        throw new DataException("主键必须为字符串或整型、长整型");
                    }
                }
            }
        }
    }
    
    @Override
    public void copyTable(String dbLinkId, String table, DbTableCopy tableCopy) throws SQLException {
        DbLinkEntity dbLinkEntity = dblinkService.getResource(dbLinkId);
        String dbType = dbLinkEntity.getDbType();
        boolean isUpperCase = (DbBase.DM.equals(dbType) || DbBase.ORACLE.equals(dbType));
        boolean isLowerCase = (DbBase.POSTGRE_SQL.equals(dbType) || DbBase.KINGBASE_ES.equals(dbType));
        String newTable = getTableName(tableCopy.getTable(), isUpperCase, isLowerCase);
        
        // 验证原表存在
        if (!SqlFastUtil.isExistTable(dbLinkEntity, table)) {
            throw new DataException(MsgCode.FA001.get());
        }
        // 验证是否与其他表名重名
        if (SqlFastUtil.isExistTable(dbLinkEntity, newTable)) {
            throw new DataException(MsgCode.VS032.get());
        }
        // 表名验证关键字
        List<String> javaSql = new ArrayList<>();
        javaSql.addAll(GenerateConstant.getJavaKeyword());
        javaSql.addAll(GenerateConstant.getSqlKeyword());
        if (javaSql.contains(newTable.toLowerCase())) {
            throw new DataException(MsgCode.SYS128.get("表名称" + tableCopy.getTable()));
        }
        
        try {
            DbTableFieldModel dbTable = this.getDbTableModel(dbLinkId, table);
            dbTable.setDbLinkId(dbLinkId);
            dbTable.setTable(newTable);
            dbTable.setTableName(tableCopy.getTableName());
            this.createTable(dbTable);
            
            //复制数据
            if (Objects.equals(tableCopy.getType(), 1)) {
                String sql = "INSERT INTO " + newTable + " SELECT * FROM " + table;
                JdbcUtil.creUpDe(new PrepSqlDTO(sql).withConn(dbLinkEntity));
            }
        } catch (Exception e) {
            log.debug("表复制失败：{}", e.getMessage(), e);
            try {
                SqlFastUtil.dropTable(dbLinkEntity, newTable);
            } catch (Exception err) {
                log.debug("回滚删除表失败：{}", err.getMessage(), err);
            }
            throw new DataException(MsgCode.FA059.get());
        }
    }
}

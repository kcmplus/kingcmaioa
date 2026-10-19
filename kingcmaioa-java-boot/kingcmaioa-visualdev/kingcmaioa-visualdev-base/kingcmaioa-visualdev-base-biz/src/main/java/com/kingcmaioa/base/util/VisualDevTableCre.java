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
package com.kingcmaioa.base.util;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.dbtable.vo.DbFieldVO;
import com.kingcmaioa.base.model.form.VisualTableModel;
import com.kingcmaioa.base.util.common.GenerateCommon;
import com.kingcmaioa.constant.GenerateConstant;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.constant.DbFieldConst;
import com.kingcmaioa.database.datatype.viewshow.constant.DtViewConst;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbtable.DbTableFieldModel;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.TableFields;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import com.kingcmaioa.model.visualjson.analysis.FormColumnModel;
import com.kingcmaioa.model.visualjson.analysis.FormColumnTableModel;
import com.kingcmaioa.model.visualjson.analysis.FormEnum;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.RegexUtils;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/25 9:30
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class VisualDevTableCre {
    
    private final ServiceBaseUtil serviceUtil;
    
    /**
     * 替换列表字段表名
     */
    public static void setFieldTable(VisualdevEntity entity, List<TableModel> tableModels,
            Map<String, String> modelTableName) {
        if (StringUtil.isEmpty(entity.getColumnData())) {
            return;
        }
        Map<String, Object> columnData = JsonUtil.stringToMap(entity.getColumnData());
        if (columnData.get(KeyConst.DEFAULT_COLUMN_LIST) == null) {
            return;
        }
        JSONArray columnDataArr = JsonUtil.getJsonToJsonArray(
                String.valueOf(columnData.get(KeyConst.DEFAULT_COLUMN_LIST)));
        for (Object o : columnDataArr) {
            JSONObject jsonObject = (JSONObject) o;
            String fieldId = jsonObject.getString("id");
            JSONObject config = jsonObject.getJSONObject(GenerateCommon.CONFIG);
            TableModel mainTableModel = tableModels.stream()
                    .filter(t -> "1".equals(t.getTypeId()))
                    .findFirst()
                    .orElse(null);
            if (mainTableModel == null) {
                throw new DataException("主表不存在");
            }
            String tableName = mainTableModel.getTable();
            String relationTable = "";
            if (fieldId.toLowerCase().startsWith(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX)) {
                String tableModelName = fieldId.split("-")[0];
                relationTable = modelTableName.get(tableModelName);
            }
            if (StringUtil.isNotEmpty(tableName)) {
                config.put(KeyConst.TABLE_NAME_HUMP, tableName);
            }
            if (StringUtil.isNotEmpty(relationTable)) {
                config.put(KeyConst.RELATION_TABLE, relationTable);
            }
        }
        columnData.put(KeyConst.DEFAULT_COLUMN_LIST, columnDataArr);
        entity.setColumnData(JsonUtil.getObjectToString(columnData));
        //app
        if (StringUtil.isNotEmpty(entity.getAppColumnData())) {
            Map<String, Object> appColumnData = JsonUtil.stringToMap(entity.getAppColumnData());
            appColumnData.put(KeyConst.DEFAULT_COLUMN_LIST, columnDataArr);
            entity.setAppColumnData(JsonUtil.getObjectToString(appColumnData));
        }
    }
    
    /**
     * 表单赋值tableName
     */
    private void fieldsTableName(JSONArray jsonArray, List<TableModel> tableModels, Map<String, String> tableNameList) {
        for (Object o : jsonArray) {
            JSONObject jsonObject = (JSONObject) o;
            String kingcmaioakey = jsonObject.getJSONObject(GenerateCommon.CONFIG).getString(KeyConst.KINGCMAIOA_KEY);
            List<String> childrenListAll = ImmutableList.of(FormEnum.CARD.getMessage(), FormEnum.ROW.getMessage(),
                    FormEnum.TAB.getMessage(), FormEnum.COLLAPSE.getMessage(), FormEnum.COLLAPSE_ITEM.getMessage(),
                    FormEnum.TAB_ITEM.getMessage(), FormEnum.TABLE_GRID.getMessage(),
                    FormEnum.TABLE_GRID_TR.getMessage(), FormEnum.TABLE_GRID_TD.getMessage(),
                    FormEnum.STEPS.getMessage(), FormEnum.STEP_ITEM.getMessage());
            if (childrenListAll.contains(kingcmaioakey) || StringUtil.isEmpty(kingcmaioakey)) {
                JSONArray childArray = jsonObject.getJSONObject(GenerateCommon.CONFIG).getJSONArray(KeyConst.CHILDREN);
                this.fieldsTableName(childArray, tableModels, tableNameList);
                jsonObject.getJSONObject(GenerateCommon.CONFIG).put(KeyConst.CHILDREN, childArray);
            } else if (FormEnum.TABLE.getMessage().equals(kingcmaioakey)) {
                JSONArray childrenList = new JSONArray();
                JSONArray children = jsonObject.getJSONObject(GenerateCommon.CONFIG).getJSONArray(KeyConst.CHILDREN);
                String tableModel = tableNameList.get(jsonObject.getString("__vModel__"));
                for (Object child : children) {
                    JSONObject childrenObject = (JSONObject) child;
                    this.fieldsModel(childrenObject, tableModels);
                    if (StringUtil.isEmpty(tableModel)) {
                        tableModel = childrenObject.getJSONObject(GenerateCommon.CONFIG)
                                .getString(KeyConst.RELATION_TABLE);
                    }
                    childrenList.add(childrenObject);
                }
                jsonObject.getJSONObject(GenerateCommon.CONFIG).put(KeyConst.TABLE_NAME_HUMP, tableModel);
                jsonObject.getJSONObject(GenerateCommon.CONFIG).put(KeyConst.CHILDREN, childrenList);
            } else {
                this.fieldsModel(jsonObject, tableModels);
            }
        }
    }
    
    /**
     * 赋值table
     */
    private TableModel fieldsModel(JSONObject jsonObject, List<TableModel> tableModels) {
        String vModel = jsonObject.getString("__vModel__");
        String relationField =
                StringUtil.isNotEmpty(jsonObject.getString(KeyConst.RELATION_FIELD)) ? jsonObject.getString(
                        KeyConst.RELATION_FIELD) : "";
        String kingcmaioakey = jsonObject.getJSONObject(GenerateCommon.CONFIG).getString(KeyConst.KINGCMAIOA_KEY);
        TableModel tableName = tableModels.stream().filter(t -> "1".equals(t.getTypeId())).findFirst().orElse(null);
        if (tableName == null) {
            throw new DataException("主表不存在");
        }
        jsonObject.getJSONObject(GenerateCommon.CONFIG).put(KeyConst.TABLE_NAME_HUMP, tableName.getTable());
        List<TableModel> childTableAll = tableModels.stream()
                .filter(t -> "0".equals(t.getTypeId()))
                .collect(Collectors.toList());
        TableModel childTableaa = childTableAll.stream()
                .filter(t -> t.getFields().stream().anyMatch(k -> k.getField().equals(vModel)))
                .findFirst()
                .orElse(null);
        if (childTableaa != null) {
            jsonObject.getJSONObject(GenerateCommon.CONFIG).put(KeyConst.RELATION_TABLE, childTableaa.getTable());
        }
        if ((FormEnum.RELATION_FORM_ATTR.getMessage().equals(kingcmaioakey) || FormEnum.POPUP_ATTR.getMessage()
                .equals(kingcmaioakey)) && StringUtil.isNotEmpty(relationField)) {
            boolean isSubTable = jsonObject.getJSONObject(GenerateCommon.CONFIG).getBooleanValue("isSubTable");
            String model = relationField.split(KeyConst.KINGCMAIOA_TABLE)[0];
            jsonObject.put(KeyConst.RELATION_FIELD,
                    model + KeyConst.KINGCMAIOA_TABLE + tableName.getTable() + (isSubTable ? "0" : "1"));
        }
        if (KingcmaioaKeyConsts.BILLRULE.equals(kingcmaioakey) && StringUtil.isNotEmpty(relationField)) {
            boolean isSubTable = jsonObject.getJSONObject(GenerateCommon.CONFIG).getBooleanValue("isSubTable");
            String model = relationField.split(KeyConst.KINGCMAIOA_TABLE)[0];
            jsonObject.put(KeyConst.RELATION_FIELD,
                    model + KeyConst.KINGCMAIOA_TABLE + tableName.getTable() + (isSubTable ? "0" : "1"));
        }
        return childTableaa;
    }
    
    /**
     * 验证表名合规性
     */
    public void checkName(String tableName, String dbLinkId) {
        if (!RegexUtils.checkName(tableName)) {
            throw new DataException(MsgCode.VS030.get());
        }
        if (tableName.length() > 30) {
            throw new DataException(MsgCode.VS031.get());
        }
        boolean existTable;
        try {
            existTable = serviceUtil.isExistTable(dbLinkId, tableName);
        } catch (Exception e) {
            throw new DataException(MsgCode.LOG110.get());
        }
        if (existTable) {
            throw new DataException(MsgCode.VS032.get());
        }
        if (GenerateConstant.containKeyword(tableName)) {
            throw new DataException(MsgCode.SYS128.get(tableName));
        }
    }
    
    /**
     * 创建表
     */
    public List<TableModel> tableList(VisualTableModel visualTableModel) throws WorkFlowException {
        // 控件映射基础字段
        Map<String, String> mappingList = serviceUtil.getMappingList();
        JSONArray jsonArray = visualTableModel.getJsonArray();
        List<FormAllModel> formAllModel = visualTableModel.getFormAllModel();
        String table = visualTableModel.getTable();
        String linkId = visualTableModel.getLinkId();
        String fullName = visualTableModel.getFullName();
        int primaryKey = visualTableModel.getPrimaryKey();
        List<TableModel> tableModelList = new LinkedList<>();
        Map<String, String> tableNameList = new HashMap<>();
        DbLinkEntity dbLink = serviceUtil.getDbLink(linkId);
        String type = dbLink.getDbType();
        boolean isUpperCase = (DbBase.DM.equals(type) || DbBase.ORACLE.equals(type));
        boolean isLowerCase = (DbBase.POSTGRE_SQL.equals(type) || DbBase.KINGBASE_ES.equals(type));
        table = tableName(table, isUpperCase, isLowerCase);
        
        String relationField = tableName(TableFeildsEnum.FID.getField(), isUpperCase, isLowerCase);
        String tableField = tableName(TableFeildsEnum.FOREIGN.getField(), isUpperCase, isLowerCase);
        List<String> checkNameList = new ArrayList<>();
        checkNameList.add(table);
        try {
            List<DbFieldModel> fieldList = new ArrayList<>();
            Map<String, List<DbFieldModel>> tableListAll = new HashMap<>();
            for (FormAllModel model : formAllModel) {
                if (FormEnum.MAST.getMessage().equals(model.getKingcmaioaKey())) {
                    FieLdsModel fieLdsModel = model.getFormColumnModel().getFieLdsModel();
                    this.fieldList(fieLdsModel, table, fieldList, mappingList);
                } else if (FormEnum.TABLE.getMessage().equals(model.getKingcmaioaKey())) {
                    String tableName = "ct" + RandomUtil.uuId();
                    tableName = tableName(tableName, isUpperCase, isLowerCase);
                    
                    FormColumnTableModel fieLdsModel = model.getChildList();
                    if (StringUtil.isNotEmpty(fieLdsModel.getTableName())) {
                        tableName = fieLdsModel.getTableName();
                        checkName(tableName, linkId);
                        if (checkNameList.contains(tableName)) {
                            throw new DataException(MsgCode.VS032.get());
                        } else {
                            checkNameList.add(tableName);
                        }
                    }
                    List<DbFieldModel> tableList = new ArrayList<>();
                    String tableModel = fieLdsModel.getTableModel();
                    List<FieLdsModel> fieldsList = fieLdsModel.getChildList()
                            .stream()
                            .map(FormColumnModel::getFieLdsModel)
                            .collect(Collectors.toList());
                    for (FieLdsModel tableFieLdsModel : fieldsList) {
                        this.fieldList(tableFieLdsModel, tableName, tableList, mappingList);
                    }
                    this.dbTableField(tableList, true, primaryKey, isLowerCase, tableField, relationField);
                    tableNameList.put(tableModel, tableName);
                    tableListAll.put(tableModel, tableList);
                }
            }
            
            this.dbTableField(fieldList, false, primaryKey, isLowerCase, tableField, relationField);
            fieldList.add(ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.TENANTID, isUpperCase, isLowerCase));
            fieldList.add(ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.FLOWID, isUpperCase, isLowerCase));
            fieldList.add(ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.VERSION, isUpperCase, isLowerCase));
            fieldList.add(ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.FLOWTASKID, isUpperCase, isLowerCase));
            fieldList.add(ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.FLOWSTATE, isUpperCase, isLowerCase));
            if (Boolean.TRUE.equals(visualTableModel.getLogicalDelete())) {
                fieldList.add(ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.DELETEMARK, isUpperCase, isLowerCase));
                fieldList.add(ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.DELETETIME, isUpperCase, isLowerCase));
                fieldList.add(ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.DELETEUSERID, isUpperCase, isLowerCase));
            }
            List<DbTableFieldModel> dbTableList = new ArrayList<>();
            //创建子表
            for (Map.Entry<String, List<DbFieldModel>> keyItem : tableListAll.entrySet()) {
                String key = keyItem.getKey();
                List<DbFieldModel> datableList = keyItem.getValue();
                String tableName = tableName(tableNameList.get(key), isUpperCase, isLowerCase);
                datableList.add(ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.TENANTID, isUpperCase, isLowerCase));
                if (Boolean.TRUE.equals(visualTableModel.getLogicalDelete())) {
                    datableList.add(
                            ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.DELETEMARK, isUpperCase, isLowerCase));
                    datableList.add(
                            ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.DELETETIME, isUpperCase, isLowerCase));
                    datableList.add(
                            ConcurrencyUtils.getDbFieldModel(TableFeildsEnum.DELETEUSERID, isUpperCase, isLowerCase));
                }
                DbTableFieldModel dbTable = this.dbTable(linkId, tableName, datableList, true, fullName);
                dbTableList.add(dbTable);
                this.tableModel(tableModelList, datableList, tableName, table, true, tableField, relationField);
            }
            this.tableModel(tableModelList, fieldList, table, table, false, tableField, relationField);
            DbTableFieldModel dbTable = this.dbTable(linkId, table, fieldList, false, fullName);
            dbTableList.add(dbTable);
            serviceUtil.createTable(dbTableList);
            this.fieldsTableName(jsonArray, tableModelList, tableNameList);
            visualTableModel.setTableNameList(tableNameList);
        } catch (DataException e) {
            logTableAddFail(e);
            throw new DataException(e.getMessage());
        } catch (Exception e) {
            logTableAddFail(e);
            throw new WorkFlowException(MsgCode.FM013.get(e.getMessage()), e);
        }
        return tableModelList;
    }
    
    private void logTableAddFail(Exception e) {
        log.error("表新增错误:{}", e.getMessage());
    }
    
    /**
     * 表名
     */
    private String tableName(String tableName, boolean isUpperCase, boolean isLowerCase) {
        String resultName;
        if (isUpperCase) {
            resultName = tableName.toUpperCase();
        } else {
            resultName = isLowerCase ? tableName.toLowerCase() : tableName;
        }
        return resultName;
    }
    
    /**
     * 获取表单字段
     */
    private void fieldList(FieLdsModel fieLdsModel, String table, List<DbFieldModel> tableList,
            Map<String, String> mappingList) {
        String vmodel = fieLdsModel.getVModel();
        String lable = fieLdsModel.getConfig().getLabel();
        String kingcmaioakey = fieLdsModel.getConfig().getKingcmaioaKey();
        fieLdsModel.getConfig().setTableName(table);
        if (StringUtil.isNotEmpty(vmodel)) {
            DbFieldModel fieldForm = new DbFieldModel();
            fieldForm.setNullSign(DbFieldConst.NULL);
            fieldForm.setDataType(DtViewConst.VARCHAR);
            fieldForm.setLength("255");
            fieldForm.setIsPrimaryKey(false);
            if (StringUtil.isNotEmpty(fieLdsModel.getVModel())) {
                if (KingcmaioaKeyConsts.getTextField().contains(kingcmaioakey)) {
                    fieldForm.setDataType(DtViewConst.TEXT);
                }
                List<String> date = Arrays.asList(KingcmaioaKeyConsts.MODIFYTIME, KingcmaioaKeyConsts.CREATETIME,
                        KingcmaioaKeyConsts.DATE, KingcmaioaKeyConsts.DATE_CALCULATE);
                if (date.contains(kingcmaioakey)) {
                    fieldForm.setDataType(DtViewConst.DATE_TIME);
                }
                if (KingcmaioaKeyConsts.NUM_INPUT.equals(kingcmaioakey) || KingcmaioaKeyConsts.CALCULATE.equals(kingcmaioakey)
                        || KingcmaioaKeyConsts.SLIDER.equals(kingcmaioakey)) {
                    fieldForm.setDataType(DtViewConst.DECIMAL);
                    String precision = "15";
                    if (fieLdsModel.getPrecision() != null) {
                        precision = String.valueOf(fieLdsModel.getPrecision());
                    }
                    fieldForm.setLength("38," + precision);
                    //mysql 最大长度65，Oracle和postgresql最大长度38，精度0-最大长度内取值，当前系统默认给15最大
                }
                
                if (KingcmaioaKeyConsts.RATE.equals(kingcmaioakey)) {
                    fieldForm.setDataType(DtViewConst.DECIMAL);
                    fieldForm.setLength("38,1");
                }
                
                if (KingcmaioaKeyConsts.LOCATION.equals(kingcmaioakey)) {
                    fieldForm.setLength("500");
                }
                fieldForm.setField(vmodel);
                fieldForm.setComment(lable);
                
                // 控件映射基础字段
                if (mappingList.containsKey(kingcmaioakey)) {
                    fieldForm.setDataType(mappingList.get(kingcmaioakey));
                }
                tableList.add(fieldForm);
            }
        }
    }
    
    /**
     * 创建主外键字段
     */
    private void dbTableField(List<DbFieldModel> tableList, boolean isforeign, int primaryKey,
            boolean isPostgreOrKingbase, String tableField, String relationField) {
        //是否自增 true自增
        boolean autoPrimaryKey = primaryKey == 2;
        String dataType;
        if (autoPrimaryKey) {
            dataType = isPostgreOrKingbase ? DtViewConst.INT : DtViewConst.BIGINT;
        } else {
            dataType = DtViewConst.VARCHAR;
        }
        DbFieldModel tableKey = new DbFieldModel();
        tableKey.setNullSign(DbFieldConst.NOT_NULL);
        tableKey.setDataType(dataType);
        tableKey.setLength(TableFeildsEnum.FID.getLength());
        tableKey.setIsPrimaryKey(true);
        tableKey.setField(relationField);
        tableKey.setIsAutoIncrement(autoPrimaryKey);
        tableKey.setComment(TableFeildsEnum.FID.getComment());
        tableList.add(tableKey);
        if (isforeign) {
            DbFieldModel tableForeignKey = new DbFieldModel();
            tableForeignKey.setNullSign(DbFieldConst.NULL);
            tableForeignKey.setDataType(dataType);
            tableForeignKey.setLength(TableFeildsEnum.FOREIGN.getLength());
            tableForeignKey.setIsPrimaryKey(false);
            tableForeignKey.setField(tableField);
            tableForeignKey.setComment(TableFeildsEnum.FOREIGN.getComment());
            tableList.add(tableForeignKey);
        }
    }
    
    /**
     * 组装字段list
     */
    private void tableModel(List<TableModel> tableModelList, List<DbFieldModel> dbtable, String table, String mastTable,
            boolean isforeign, String tableField, String relationField) {
        TableModel tableModel = new TableModel();
        tableModel.setRelationField(isforeign ? relationField : "");
        tableModel.setRelationTable(isforeign ? mastTable : "");
        tableModel.setTable(table);
        tableModel.setComment(isforeign ? "子表" : "主表");
        tableModel.setTableField(isforeign ? tableField : "");
        tableModel.setTypeId(isforeign ? "0" : "1");
        List<DbFieldVO> voList = dbtable.stream().map(DbFieldVO::new).collect(Collectors.toList());
        tableModel.setFields(JsonUtil.getJsonToList(voList, TableFields.class));
        tableModelList.add(tableModel);
    }
    
    /**
     * 组装创表字段
     */
    private DbTableFieldModel dbTable(String linkId, String tableName, List<DbFieldModel> tableFieldList,
            boolean isforeign, String fullName) {
        DbTableFieldModel dbTable = new DbTableFieldModel();
        dbTable.setDbLinkId(linkId);
        dbTable.setTable(tableName);
        dbTable.setDbFieldModelList(tableFieldList);
        String s = isforeign ? "子表" : "主表";
        //自动生成表备注的时候带&符号创建不成功问题
        if (fullName.contains("&")) {
            fullName = fullName.replace("&", " ");
        }
        dbTable.setComment(String.format("%s-%s", fullName, s));
        return dbTable;
    }
}

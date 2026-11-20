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
package com.kingcmaioa.onlinedev.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.CaseInsensitiveMap;
import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.mapper.FlowFormDataMapper;
import com.kingcmaioa.base.model.ColumnDataModel;
import com.kingcmaioa.base.model.VisualConst;
import com.kingcmaioa.base.model.form.ModuleFormModel;
import com.kingcmaioa.base.model.online.VisualdevModelDataInfoVO;
import com.kingcmaioa.base.service.DbLinkService;
import com.kingcmaioa.base.util.FlowFormDataUtil;
import com.kingcmaioa.base.util.FormPublicUtils;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.FormCloumnUtil;
import com.kingcmaioa.model.visualjson.FormDataModel;
import com.kingcmaioa.model.visualjson.TableFields;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import com.kingcmaioa.model.visualjson.analysis.FormColumnModel;
import com.kingcmaioa.model.visualjson.analysis.FormEnum;
import com.kingcmaioa.model.visualjson.analysis.FormMastTableModel;
import com.kingcmaioa.model.visualjson.analysis.RecursionForm;
import com.kingcmaioa.onlinedev.model.OnlineInfoModel;
import com.kingcmaioa.onlinedev.service.VisualDevInfoService;
import com.kingcmaioa.onlinedev.util.OnlinePublicUtils;
import com.kingcmaioa.onlinedev.util.OnlineSwapDataUtils;
import com.kingcmaioa.permissions.PermissionInterfaceImpl;
import com.kingcmaioa.util.FlowFormConstant;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.context.RequestContext;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.Cleanup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.SqlBuilder;
import org.mybatis.dynamic.sql.SqlColumn;
import org.mybatis.dynamic.sql.SqlTable;
import org.mybatis.dynamic.sql.render.RenderingStrategies;
import org.mybatis.dynamic.sql.select.QueryExpressionDSL;
import org.mybatis.dynamic.sql.select.SelectModel;
import org.mybatis.dynamic.sql.select.join.EqualTo;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/10/26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VisualDevInfoServiceImpl implements VisualDevInfoService {
    
    private final OnlineSwapDataUtils onlineSwapDataUtils;
    
    private final FlowFormDataUtil flowDataUtil;
    
    private final DbLinkService dblinkService;
    
    private final FlowFormDataMapper flowFormDataMapper;
    
    @Override
    public VisualdevModelDataInfoVO getEditDataInfo(String id, VisualdevEntity visualdevEntity, OnlineInfoModel model) {
        VisualdevModelDataInfoVO vo = new VisualdevModelDataInfoVO();
        Map<String, Object> editDataInfo = flowDataUtil.getEditDataInfo(visualdevEntity, id, model);
        if (editDataInfo != null && !editDataInfo.isEmpty()) {
            vo.setId(editDataInfo.get(FlowFormConstant.ID));
            vo.setData(JsonUtil.getObjectToString(editDataInfo));
        }
        return vo;
    }
    
    @Override
    public VisualdevModelDataInfoVO getDetailsDataInfo(String id, VisualdevEntity visualdevEntity) {
        return this.getDetailsData(id, visualdevEntity,
                OnlineInfoModel.builder().needRlationFiled(true).needSwap(true).build());
    }
    
    @Override
    public VisualdevModelDataInfoVO getDetailsDataInfo(String id, VisualdevEntity visualdevEntity,
            OnlineInfoModel infoModel) {
        return this.getDetailsData(id, visualdevEntity, infoModel);
    }
    
    /**
     * 根据指定字段查询主表数据
     */
    private Map<String, Object> searchMainData(String id, OnlineInfoModel model, TableModel mainTable,
            List<TableModel> tableModelList) {
        SqlTable mainSqlTable = SqlTable.of(mainTable.getTable());
        TableFields mainKeyModel = mainTable.getFields()
                .stream()
                .filter(t -> Objects.equals(t.getPrimaryKey(), 1) && !t.getField()
                        .toLowerCase()
                        .contains(TableFeildsEnum.TENANTID.getField()))
                .findFirst()
                .orElse(null);
        if (mainKeyModel == null) {
            throw new DataException("表不存在");
        }
        String propsValue = model.getPropsValue();
        SqlColumn<Object> column;
        TableFields storedFieldModel;
        TableModel hasLeft = null;
        if (StringUtil.isNotEmpty(propsValue)) {
            if (propsValue.contains(KingcmaioaConst.SIDE_MARK)) {
                String[] split = propsValue.split(KingcmaioaConst.SIDE_MARK);
                String thisTable = split[0].substring(5);
                String thisField = split[1];
                TableModel thisTableModel = tableModelList.stream()
                        .filter(t -> t.getTable().equalsIgnoreCase(thisTable))
                        .findFirst()
                        .orElse(null);
                if (thisTableModel == null) {
                    throw new DataException("表不存在");
                }
                storedFieldModel = thisTableModel.getFields()
                        .stream()
                        .filter(t -> t.getField().equalsIgnoreCase(thisField))
                        .findFirst()
                        .orElse(null);
                if (storedFieldModel == null) {
                    throw new DataException("字段不存在");
                }
                SqlTable sqlTable = SqlTable.of(split[0].substring(5));
                column = sqlTable.column(storedFieldModel.getField());
                hasLeft = thisTableModel;
            } else {
                storedFieldModel = mainTable.getFields()
                        .stream()
                        .filter(t -> t.getField().equalsIgnoreCase(propsValue))
                        .findFirst()
                        .orElse(null);
                if (storedFieldModel == null) {
                    throw new DataException("字段不存在");
                }
                column = mainSqlTable.column(storedFieldModel.getField());
            }
        } else {
            storedFieldModel = mainKeyModel;
            column = mainSqlTable.column(storedFieldModel.getField());
        }
        //查询的字段-字段类型转换
        Object idObj = id;
        if (VisualConst.DB_INT_ALL.contains(storedFieldModel.getDataType().toLowerCase())) {
            idObj = Long.parseLong(id);
        }
        
        QueryExpressionDSL<SelectModel> from = SqlBuilder.select(mainSqlTable.allColumns()).from(mainSqlTable);
        //存储如果是副表字段需要连表
        if (hasLeft != null) {
            SqlTable sqlTable = SqlTable.of(hasLeft.getTable());
            from.leftJoin(sqlTable)
                    .on(sqlTable.column(hasLeft.getTableField()),
                            new EqualTo(mainSqlTable.column(hasLeft.getRelationField())));
        }
        QueryExpressionDSL<SelectModel>.QueryExpressionWhereBuilder where = from.where(column,
                SqlBuilder.isEqualTo(idObj));
        SelectStatementProvider render = where.build().render(RenderingStrategies.MYBATIS3);
        List<Map<String, Object>> maps = flowFormDataMapper.selectManyMappedRows(render);
        if (CollUtil.isNotEmpty(maps)) {
            return maps.get(0);
        }
        return new HashMap<>();
    }
    
    private VisualdevModelDataInfoVO getDetailsData(String id, VisualdevEntity visualdevEntity,
            OnlineInfoModel infoModel) {
        VisualdevModelDataInfoVO vo = new VisualdevModelDataInfoVO();
        Map<String, Object> allDataMap = new HashMap<>();
        Map<String, Object> allDataResMap;
        FormDataModel formData = JsonUtil.getJsonToBean(visualdevEntity.getFormData(), FormDataModel.class);
        boolean logicalDelete = formData.getLogicalDelete();
        //判断请求客户端来源
        if (!RequestContext.isOrignPc()) {
            visualdevEntity.setColumnData(visualdevEntity.getAppColumnData());
        }
        //权限参数
        ColumnDataModel columnDataModel = JsonUtil.getJsonToBean(visualdevEntity.getColumnData(),
                ColumnDataModel.class);
        boolean needP = false;
        List<String> formPerList = new ArrayList<>();
        if (columnDataModel != null && StringUtil.isNotEmpty(infoModel.getMenuId())) {
            needP = columnDataModel.getUseFormPermission();
            Map<String, Object> pMap = PermissionInterfaceImpl.getFormMap();
            if (pMap.get(infoModel.getMenuId()) != null) {
                formPerList = JsonUtil.getJsonToList(pMap.get(infoModel.getMenuId()), ModuleFormModel.class)
                        .stream()
                        .map(ModuleFormModel::getEnCode)
                        .collect(Collectors.toList());
            }
        }
        
        List<FieLdsModel> list = JsonUtil.getJsonToList(formData.getFields(), FieLdsModel.class);
        List<TableModel> tableModelList = JsonUtil.getJsonToList(visualdevEntity.getVisualTables(), TableModel.class);
        List<FormAllModel> formAllModel = new ArrayList<>();
        if (CollUtil.isNotEmpty(infoModel.getFormAllModel())) {
            formAllModel = infoModel.getFormAllModel();
        } else {
            RecursionForm recursionForm = new RecursionForm(list, tableModelList);
            FormCloumnUtil.recursionForm(recursionForm, formAllModel);
        }
        //form的属性
        List<FormAllModel> mast = formAllModel.stream()
                .filter(t -> FormEnum.MAST.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        List<FormAllModel> table = formAllModel.stream()
                .filter(t -> FormEnum.TABLE.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        List<FormAllModel> mastTable = formAllModel.stream()
                .filter(t -> FormEnum.MAST_TABLE.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        
        List<String> relationFiled = Arrays.asList(KingcmaioaKeyConsts.RELATIONFORM, KingcmaioaKeyConsts.RELATIONFORM_ATTR);
        
        TableModel mainTable = tableModelList.stream().filter(t -> "1".equals(t.getTypeId())).findFirst().orElse(null);
        
        DbLinkEntity linkEntity =
                "0".equals(visualdevEntity.getDbLinkId()) ? null : dblinkService.getInfo(visualdevEntity.getDbLinkId());
        try {
            DynamicDataSourceUtil.switchToDataSource(linkEntity);
            @Cleanup Connection conn = ConnUtil.getConnOrDefault(linkEntity);
            String databaseProductName = conn.getMetaData().getDatabaseProductName();
            String dbType = conn.getMetaData().getDatabaseProductName().trim();
            boolean toUpperCase =
                    "oracle".equalsIgnoreCase(databaseProductName) || "DM DBMS".equalsIgnoreCase(databaseProductName);
            //获取主键
            TableFields tableFields = mainTable.getFields()
                    .stream()
                    .filter(t -> Objects.equals(t.getPrimaryKey(), 1) && !t.getField()
                            .toLowerCase()
                            .contains(TableFeildsEnum.TENANTID.getField()))
                    .findFirst()
                    .orElse(null);
            String pKeyName;
            if (Objects.nonNull(tableFields)) {
                pKeyName = tableFields.getField();
            } else {
                pKeyName = toUpperCase ? TableFeildsEnum.FID.getField().toUpperCase() : TableFeildsEnum.FID.getField();
            }
            SqlTable mainSqlTable = SqlTable.of(mainTable.getTable());
            //查询主表数据
            Map<String, Object> mainAllMap = searchMainData(id, infoModel, mainTable, tableModelList);
            if (mainAllMap.isEmpty()) {
                return vo;
            }
            //是否去除关联表单及关联表单字段
            if (!infoModel.isNeedRlationFiled()) {
                mast = mast.stream()
                        .filter(t -> !relationFiled.contains(
                                t.getFormColumnModel().getFieLdsModel().getConfig().getKingcmaioaKey()))
                        .collect(Collectors.toList());
            }
            //主表
            List<String> mainTableFields = mast.stream()
                    .filter(m -> StringUtil.isNotEmpty(m.getFormColumnModel().getFieLdsModel().getVModel()))
                    .map(s -> s.getFormColumnModel().getFieLdsModel().getVModel())
                    .collect(Collectors.toList());
            //开启权限移除字段
            if (needP) {
                if (CollUtil.isEmpty(formPerList)) {
                    mainTableFields = Collections.emptyList();
                } else {
                    List<String> newList = new ArrayList<>();
                    for (String item : mainTableFields) {
                        if (formPerList.contains(item)) {
                            newList.add(item);
                        }
                    }
                    mainTableFields = newList;
                }
            }
            List<BasicColumn> mainTableBasicColumn = mainTableFields.stream()
                    .map(m -> SqlTable.of(mainTable.getTable()).column(m))
                    .collect(Collectors.toList());
            //无字段时查询主键
            mainTableBasicColumn.add(SqlTable.of(mainTable.getTable()).column(pKeyName));
            
            SelectStatementProvider mainRender = SqlBuilder.select(mainTableBasicColumn)
                    .from(mainSqlTable)
                    .where(mainSqlTable.column(pKeyName), SqlBuilder.isEqualTo(mainAllMap.get(pKeyName)))
                    .build()
                    .render(RenderingStrategies.MYBATIS3);
            List<Map<String, Object>> mapList = flowFormDataMapper.selectManyMappedRows(mainRender);
            
            if (ObjectUtil.isNotEmpty(mapList) && !mapList.isEmpty()) {
                allDataMap.putAll(mapList.get(0));
            }
            
            //列表子表
            Map<String, List<FormMastTableModel>> groupByTableNames = mastTable.stream()
                    .map(FormAllModel::getFormMastTableModel)
                    .collect(Collectors.groupingBy(FormMastTableModel::getTable));
            for (Map.Entry<String, List<FormMastTableModel>> next : groupByTableNames.entrySet()) {
                String childTableName = next.getKey();
                List<FormMastTableModel> childMastTableList = next.getValue();
                //是否去除关联表单及关联表单字段
                if (!infoModel.isNeedRlationFiled()) {
                    childMastTableList = childMastTableList.stream()
                            .filter(t -> !relationFiled.contains(
                                    t.getMastTable().getFieLdsModel().getConfig().getKingcmaioaKey()))
                            .collect(Collectors.toList());
                }
                //开启权限移除字段
                if (needP) {
                    if (CollUtil.isEmpty(formPerList)) {
                        childMastTableList = Collections.emptyList();
                    } else {
                        List<FormMastTableModel> newList = new ArrayList<>();
                        for (FormMastTableModel item : childMastTableList) {
                            if (formPerList.contains(item.getVModel())) {
                                newList.add(item);
                            }
                        }
                        childMastTableList = newList;
                    }
                }
                TableModel childTableModel = tableModelList.stream()
                        .filter(t -> t.getTable().equals(childTableName))
                        .findFirst()
                        .orElse(null);
                SqlTable mastSqlTable = SqlTable.of(childTableName);
                List<BasicColumn> mastTableBasicColumn = childMastTableList.stream()
                        .filter(m -> StringUtil.isNotEmpty(m.getField()))
                        .map(m -> mastSqlTable.column(m.getField()))
                        .collect(Collectors.toList());
                //添加副表关联字段，不然数据会空没有字段名称
                mastTableBasicColumn.add(mastSqlTable.column(childTableModel.getTableField()));
                
                //主表主键
                String mainField = childTableModel.getRelationField();
                Object mainValue = new CaseInsensitiveMap<>(mainAllMap).get(mainField);
                //子表外键
                String childFoIdFiled = childTableModel.getTableField();
                //外键字段是否varchar转换
                TableFields fogIdField = childTableModel.getFields()
                        .stream()
                        .filter(t -> t.getField().equals(childFoIdFiled))
                        .findFirst()
                        .orElse(null);
                boolean fogIdTypeString =
                        Objects.nonNull(fogIdField) && fogIdField.getDataType().toLowerCase().contains("varchar");
                if (fogIdTypeString) {
                    mainValue = mainValue.toString();
                }
                
                SelectStatementProvider mastRender = SqlBuilder.select(mastTableBasicColumn)
                        .from(mastSqlTable)
                        .where(mastSqlTable.column(childFoIdFiled), SqlBuilder.isEqualTo(mainValue))
                        .build()
                        .render(RenderingStrategies.MYBATIS3);
                List<Map<String, Object>> childMapList = flowFormDataMapper.selectManyMappedRows(mastRender);
                if (CollUtil.isNotEmpty(childMapList)) {
                    Map<String, Object> soloDataMap = childMapList.get(0);
                    Map<String, Object> renameKeyMap = new HashMap<>();
                    for (Map.Entry<String, Object> entry : soloDataMap.entrySet()) {
                        FormMastTableModel model = childMastTableList.stream()
                                .filter(child -> child.getField().equalsIgnoreCase(String.valueOf(entry.getKey())))
                                .findFirst()
                                .orElse(null);
                        if (model != null) {
                            renameKeyMap.put(model.getVModel(), entry.getValue());
                        }
                    }
                    List<Map<String, Object>> mapList1 = new ArrayList<>();
                    mapList1.add(renameKeyMap);
                    allDataMap.putAll(mapList1.get(0));
                }
            }
            
            //设计子表
            boolean finalNeedP = needP;
            List<String> finalFormPerList = formPerList;
            table.stream().map(FormAllModel::getChildList).forEach(t1 -> {
                String childTableName = t1.getTableName();
                TableModel tableModel = tableModelList.stream()
                        .filter(tm -> tm.getTable().equals(childTableName))
                        .findFirst()
                        .orElse(null);
                SqlTable childSqlTable = SqlTable.of(childTableName);
                List<FormColumnModel> chilFieldList = t1.getChildList()
                        .stream()
                        .filter(t2 -> StringUtil.isNotEmpty(t2.getFieLdsModel().getVModel()))
                        .collect(Collectors.toList());
                String tableModelName = t1.getTableModel();
                //开启权限移除字段
                if (finalNeedP) {
                    if (CollUtil.isEmpty(finalFormPerList)) {
                        chilFieldList = Collections.emptyList();
                    } else {
                        List<FormColumnModel> newList = new ArrayList<>();
                        for (FormColumnModel item : chilFieldList) {
                            if (finalFormPerList.contains(tableModelName + "-" + item.getFieLdsModel().getVModel())) {
                                newList.add(item);
                            }
                        }
                        chilFieldList = newList;
                    }
                }
                List<BasicColumn> childFields = chilFieldList.stream()
                        .map(t2 -> childSqlTable.column(t2.getFieLdsModel().getVModel()))
                        .collect(Collectors.toList());
                
                childFields.add(childSqlTable.column(tableModel.getTableField()));
                String childKeyName = flowDataUtil.getKey(tableModel, dbType);
                childFields.add(childSqlTable.column(childKeyName));
                //主表主键
                String mainField = tableModel.getRelationField();
                Object mainValue = new CaseInsensitiveMap<>(mainAllMap).get(mainField);
                //子表外键
                String childFoIdFiled = tableModel.getTableField();
                //外键字段是否varchar转换
                TableFields fogIdField = tableModel.getFields()
                        .stream()
                        .filter(t -> t.getField().equals(childFoIdFiled))
                        .findFirst()
                        .orElse(null);
                boolean fogIdTypeString =
                        Objects.nonNull(fogIdField) && fogIdField.getDataType().toLowerCase().contains("varchar");
                if (fogIdTypeString) {
                    mainValue = mainValue.toString();
                }
                
                QueryExpressionDSL<SelectModel>.QueryExpressionWhereBuilder childWhere = SqlBuilder.select(childFields)
                        .from(childSqlTable)
                        .where();
                childWhere.and(childSqlTable.column(tableModel.getTableField()), SqlBuilder.isEqualTo(mainValue));
                //逻辑删除不展示
                if (logicalDelete) {
                    childWhere.and(childSqlTable.column(TableFeildsEnum.DELETEMARK.getField()), SqlBuilder.isNull());
                }
                SelectStatementProvider childRender = childWhere.build().render(RenderingStrategies.MYBATIS3);
                List<Map<String, Object>> childMapList = flowFormDataMapper.selectManyMappedRows(childRender);
                if (ObjectUtil.isNotEmpty(childMapList)) {
                    Map<String, Object> childMap = new HashMap<>(1);
                    childMap.put(t1.getTableModel(), childMapList);
                    allDataMap.putAll(childMap);
                }
            });
            //数据转换
            List<FieLdsModel> fields = new ArrayList<>();
            OnlinePublicUtils.recursionFields(fields, list);
            
            //添加id属性
            List<Map<String, Object>> dataList = FormPublicUtils.addIdToList(Collections.singletonList(allDataMap),
                    pKeyName);
            //详情没有区分行内编辑
            if (infoModel.isNeedSwap()) {
                allDataResMap = onlineSwapDataUtils.getSwapInfo(dataList, fields, visualdevEntity.getId()).get(0);
            } else {
                allDataResMap = allDataMap;
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new DataException(e.getMessage());
        } finally {
            DynamicDataSourceUtil.clearSwitchDataSource();
        }
        vo.setId(allDataResMap.get(FlowFormConstant.ID));
        vo.setData(JsonUtil.getObjectToString(allDataResMap));
        return vo;
    }
}

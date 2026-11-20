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
package com.kingcmaioa.onlinedev.util;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson2.JSON;
import com.kingcmaioa.base.model.ColumnDataModel;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.base.util.FlowFormDataUtil;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.model.query.SuperJsonModel;
import com.kingcmaioa.database.model.query.SuperQueryJsonModel;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.emnus.SearchMethodEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.SystemParamModel;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import com.kingcmaioa.model.visualjson.analysis.FormColumnModel;
import com.kingcmaioa.model.visualjson.analysis.FormEnum;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.model.visualjson.config.TabConfigModel;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import com.kingcmaioa.onlinedev.model.online.OnlineColumnChildFieldModel;
import com.kingcmaioa.onlinedev.model.online.OnlineColumnFieldModel;
import com.kingcmaioa.permission.model.authorize.OnlineDynamicSqlModel;
import com.kingcmaioa.permission.service.AuthorizeService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.context.RequestContext;
import com.kingcmaioa.util.context.SpringContext;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.mybatis.dynamic.sql.AndOrCriteriaGroup;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.DerivedColumn;
import org.mybatis.dynamic.sql.SqlBuilder;
import org.mybatis.dynamic.sql.SqlTable;
import org.mybatis.dynamic.sql.select.QueryExpressionDSL;
import org.mybatis.dynamic.sql.select.SelectModel;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 生成在线sql语句
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.8
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/11/8
 */
@Slf4j
public class OnlineProductSqlUtils {
    
    private static final String LABEL_PANEL = "标签面板字段";
    
    private static final FlowFormDataUtil FLOW_FORM_DATA_UTIL = SpringContext.getBean(FlowFormDataUtil.class);
    
    private static final UserService USER_API = SpringContext.getBean(UserService.class);
    
    private static final AuthorizeService AUTHORIZE_UTIL = SpringContext.getBean(AuthorizeService.class);
    
    OnlineProductSqlUtils() {
    }
    
    /**
     * 生成列表查询sql
     *
     */
    public static void getColumnListSql(List<OnlineDynamicSqlModel> sqlModels, VisualDevJsonModel visualDevJsonModel,
            List<String> columnFieldList, DbLinkEntity linkEntity) {
        List<OnlineColumnFieldModel> childFieldList;
        try {
            columnFieldList = columnFieldList.stream().distinct().collect(Collectors.toList());
            ColumnDataModel columnData = visualDevJsonModel.getColumnData();
            
            @Cleanup Connection conn = ConnUtil.getConnOrDefault(linkEntity);
            List<TableModel> tableModelList = visualDevJsonModel.getVisualTables();
            String databaseProductName = conn.getMetaData().getDatabaseProductName().trim();
            boolean isClobDbType = DbTypeUtil.needToUpperCase(databaseProductName);
            //主表
            TableModel mainTable = tableModelList.stream()
                    .filter(model -> "1".equals(model.getTypeId()))
                    .findFirst()
                    .orElse(null);
            //获取主键
            String pKeyName = FLOW_FORM_DATA_UTIL.getKey(mainTable, databaseProductName);
            //列表中区别子表正则
            String reg = "^[kingcmaioa_]\\S*_kingcmaioa\\S*";
            
            //列表主表字段
            List<String> mainTableFields = columnFieldList.stream()
                    .filter(s -> !s.matches(reg) && !s.toLowerCase().contains(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX))
                    .collect(Collectors.toList());
            mainTableFields.add(pKeyName);
            for (TableModel tableModel : tableModelList) {
                String relationField = tableModel.getRelationField();
                if (StringUtil.isNotEmpty(relationField) && !mainTableFields.contains(relationField)) {
                    mainTableFields.add(relationField);
                }
            }
            
            if (Boolean.TRUE.equals(visualDevJsonModel.getFormData().getConcurrencyLock())) {
                mainTableFields.add(TableFeildsEnum.VERSION.getField());
            }
            String flowidField = TableFeildsEnum.FLOWID.getField();
            String flowTaskId = TableFeildsEnum.FLOWTASKID.getField();
            if (isClobDbType) {
                flowidField = TableFeildsEnum.FLOWID.getField().toUpperCase();
                flowTaskId = TableFeildsEnum.FLOWTASKID.getField().toUpperCase();
            }
            mainTableFields.add(flowidField);
            mainTableFields.add(flowTaskId);
            
            if (columnData != null && ObjectUtil.isNotEmpty(columnData.getType()) && columnData.getType() == 3) {
                String groupField = visualDevJsonModel.getColumnData().getGroupField();
                boolean contains = columnFieldList.contains(groupField);
                if (!contains) {
                    if (groupField.startsWith(KingcmaioaConst.SIDE_MARK_PRE)) {
                        columnFieldList.add(groupField);
                    } else {
                        mainTableFields.add(groupField);
                    }
                }
            }
            
            //列表子表字段
            childFieldList = columnFieldList.stream().filter(s -> s.matches(reg)).map(child -> {
                OnlineColumnFieldModel fieldModel = new OnlineColumnFieldModel();
                String[] split = child.split(KingcmaioaConst.SIDE_MARK);
                String s1 = split[1];
                String s2 = split[0].substring(5);
                fieldModel.setTableName(s2);
                fieldModel.setField(s1);
                fieldModel.setOriginallyField(child);
                return fieldModel;
            }).collect(Collectors.toList());
            
            //取列表用到的表
            List<String> columnTableNameList = childFieldList.stream()
                    .map(t -> t.getTableName().toLowerCase())
                    .collect(Collectors.toList());
            List<TableModel> tableModelList1 = tableModelList.stream()
                    .filter(t -> columnTableNameList.contains(t.getTable().toLowerCase()))
                    .collect(Collectors.toList());
            List<OnlineColumnChildFieldModel> classifyFieldList = new ArrayList<>(10);
            for (TableModel t : tableModelList1) {
                OnlineColumnChildFieldModel childFieldModel = new OnlineColumnChildFieldModel();
                childFieldModel.setTable(t.getTable());
                childFieldModel.setRelationField(t.getRelationField());
                childFieldModel.setTableField(t.getTableField());
                classifyFieldList.add(childFieldModel);
            }
            
            for (OnlineDynamicSqlModel dycModel : sqlModels) {
                if (dycModel.isMain()) {
                    List<BasicColumn> mainSqlColumns = getBasicColumns(mainTableFields, dycModel);
                    dycModel.setColumns(mainSqlColumns);
                } else {
                    if (!classifyFieldList.isEmpty()) {
                        Map<String, List<OnlineColumnFieldModel>> mastTableCols = childFieldList.stream()
                                .collect(Collectors.groupingBy(OnlineColumnFieldModel::getTableName));
                        List<OnlineColumnFieldModel> onlineColumnFieldModels = Optional.ofNullable(
                                mastTableCols.get(dycModel.getTableName())).orElse(new ArrayList<>());
                        List<BasicColumn> mastSqlCols = getBasicColumnsChild(dycModel, onlineColumnFieldModels);
                        dycModel.setColumns(mastSqlCols);
                    }
                }
            }
        } catch (SQLException | DataException exception) {
            log.error(exception.getMessage(), exception);
        }
    }
    
    /**
     * 封装搜索数据
     */
    public static void queryList(List<FormAllModel> formAllModel, VisualDevJsonModel visualDevJsonModel,
            PaginationModel paginationModel) {
        String moduleId = paginationModel.getMenuId();
        boolean isApp = false;
        //集成助手过来没有request，默认走pc
        try {
            isApp = !RequestContext.isOrignPc();
        } catch (Exception e) {
            isApp = false;
        }
        ColumnDataModel columnData = !Boolean.TRUE.equals(visualDevJsonModel.getIsLinkList()) && isApp
                ? visualDevJsonModel.getAppColumnData() : visualDevJsonModel.getColumnData();
        
        if (columnData == null) {
            return;
        }
        
        List<SuperJsonModel> authorizeListAll = null;
        SuperJsonModel ruleJsonModel;
        String superQueryJson = paginationModel.getSuperQueryJson();
        
        //检测是否有系统字段
        List<String> jsonStr = new ArrayList<>();
        //数据过滤
        SuperJsonModel ruleList = isApp ? columnData.getRuleListApp() : columnData.getRuleList();
        ruleJsonModel = ruleList != null ? ruleList : new SuperJsonModel();
        jsonStr.add(JsonUtil.getObjectToString(ruleJsonModel));
        
        //高级查询
        if (StringUtil.isNotEmpty(superQueryJson)) {
            jsonStr.add(superQueryJson);
        }
        
        //数据权限
        if (StringUtil.isNotEmpty(moduleId) && Boolean.TRUE.equals(columnData.getUseDataPermission())) {
            authorizeListAll = AUTHORIZE_UTIL.getConditionSql(moduleId, paginationModel.getSystemCode());
            jsonStr.add(JsonUtil.getObjectToString(authorizeListAll));
        }
        
        Map<String, String> systemParam = USER_API.getSystemFieldValue(new SystemParamModel(jsonStr));
        
        //数据权限
        if (StringUtil.isNotEmpty(moduleId) && Boolean.TRUE.equals(columnData.getUseDataPermission())) {
            for (SuperJsonModel superJsonModel : authorizeListAll) {
                List<SuperQueryJsonModel> conditionList = superJsonModel.getConditionList();
                for (SuperQueryJsonModel superQueryJsonModel : conditionList) {
                    List<FieLdsModel> fieLdsModelList = superQueryJsonModel.getGroups();
                    for (FieLdsModel fieLdsModel : fieLdsModelList) {
                        tabelName(fieLdsModel, formAllModel);
                        replaceSystemParam(systemParam, fieLdsModel);
                    }
                }
            }
            visualDevJsonModel.setAuthorize(authorizeListAll);
        }
        
        //数据过滤
        List<SuperQueryJsonModel> ruleJsonModelList = ruleJsonModel.getConditionList();
        for (SuperQueryJsonModel ruleQueryModel : ruleJsonModelList) {
            List<FieLdsModel> fieLdsModelList = ruleQueryModel.getGroups();
            for (FieLdsModel fieLdsModel : fieLdsModelList) {
                fieLdsModel.setVModel(fieLdsModel.getId());
                tabelName(fieLdsModel, formAllModel);
                replaceSystemParam(systemParam, fieLdsModel);
            }
        }
        visualDevJsonModel.setRuleQuery(ruleJsonModel);
        
        //高级搜索
        if (StringUtil.isNotEmpty(superQueryJson)) {
            SuperJsonModel queryJsonModel = JsonUtil.getJsonToBean(superQueryJson, SuperJsonModel.class);
            List<SuperQueryJsonModel> superQueryListAll = queryJsonModel.getConditionList();
            for (SuperQueryJsonModel superQueryJsonModel : superQueryListAll) {
                List<FieLdsModel> fieLdsModelList = superQueryJsonModel.getGroups();
                for (FieLdsModel fieLdsModel : fieLdsModelList) {
                    fieLdsModel.setVModel(fieLdsModel.getId());
                    tabelName(fieLdsModel, formAllModel);
                    replaceSystemParam(systemParam, fieLdsModel);
                }
            }
            visualDevJsonModel.setSuperQuery(queryJsonModel);
        }
        
        //列表搜索
        String queryJson = paginationModel.getQueryJson();
        if (StringUtil.isNotEmpty(queryJson)) {
            Map<String, Object> keyJsonMap = JsonUtil.stringToMap(queryJson);
            if (keyJsonMap.containsKey("kingcmaioaFlowState")) {
                visualDevJsonModel.setKingcmaioaFlowState((Integer) keyJsonMap.get("kingcmaioaFlowState"));
            } else {
                visualDevJsonModel.setKingcmaioaFlowState(null);
            }
            List<FieLdsModel> searchVOListAll = JsonUtil.getJsonToList(columnData.getSearchList(), FieLdsModel.class);
            if (!Boolean.TRUE.equals(visualDevJsonModel.getIsLinkList())) {
                searchVOListAll.addAll(treeRelation(columnData, formAllModel));
            }
            List<FieLdsModel> searchVOList = new ArrayList<>();
            for (Map.Entry<String, Object> modelKey : keyJsonMap.entrySet()) {
                Object object = modelKey.getValue();
                FieLdsModel fieLdsModel = searchVOListAll.stream()
                        .filter(t -> modelKey.getKey().equals(t.getId()))
                        .findFirst()
                        .orElse(null);
                
                if (fieLdsModel != null) {
                    if (LABEL_PANEL.equals(fieLdsModel.getLabel()) && ObjectUtil.isEmpty(object)) {
                        continue;
                    }
                    ConfigModel config = fieLdsModel.getConfig();
                    Integer searchType = fieLdsModel.getSearchType();
                    String kingcmaioaKey = config.getKingcmaioaKey();
                    //模糊搜索
                    boolean isMultiple = fieLdsModel.getSearchMultiple() || fieLdsModel.getMultiple();
                    List<String> type = KingcmaioaKeyConsts.SELECT_IGNORE;
                    //文本框搜索
                    List<String> base = KingcmaioaKeyConsts.BASE_SELECT;
                    if (isMultiple || type.contains(kingcmaioaKey)) {
                        if (object instanceof String) {
                            object = Collections.singletonList(String.valueOf(object));
                        }
                        searchType = 4;
                    }
                    if (base.contains(kingcmaioaKey) && searchType == 3) {
                        searchType = 2;
                    }
                    String symbol;
                    if (searchType == 1) {
                        symbol = SearchMethodEnum.EQUAL.getSymbol();
                    } else if (searchType == 2) {
                        symbol = SearchMethodEnum.LIKE.getSymbol();
                    } else if (searchType == 3) {
                        symbol = SearchMethodEnum.BETWEEN.getSymbol();
                    } else {
                        symbol = SearchMethodEnum.INCLUDED.getSymbol();
                    }
                    fieLdsModel.setSymbol(symbol);
                    if (object instanceof List) {
                        fieLdsModel.setFieldValue(JsonUtil.getObjectToString(object));
                    } else {
                        fieLdsModel.setFieldValue(String.valueOf(object));
                    }
                    tabelName(fieLdsModel, formAllModel);
                    searchVOList.add(fieLdsModel);
                }
            }
            SuperQueryJsonModel queryJsonModel = new SuperQueryJsonModel();
            queryJsonModel.setGroups(searchVOList);
            
            SuperJsonModel superJsonModel = new SuperJsonModel();
            superJsonModel.setConditionList(Collections.singletonList(queryJsonModel));
            visualDevJsonModel.setQuery(superJsonModel);
        }
        
        //keyword 关键词搜索
        if (StringUtil.isNotEmpty(queryJson)) {
            Map<String, Object> keyJsonMap = JsonUtil.stringToMap(queryJson);
            if (keyJsonMap.get(KingcmaioaKeyConsts.KINGCMAIOAKEYWORD) != null) {
                String keyWord = String.valueOf(keyJsonMap.get(KingcmaioaKeyConsts.KINGCMAIOAKEYWORD));
                List<FieLdsModel> searchVOListAll = JsonUtil.getJsonToList(columnData.getSearchList(),
                        FieLdsModel.class);
                List<FieLdsModel> collect = searchVOListAll.stream()
                        .filter(FieLdsModel::getIsKeyword)
                        .collect(Collectors.toList());
                List<FieLdsModel> searchVOList = new ArrayList<>();
                for (FieLdsModel fieLdsModel : collect) {
                    fieLdsModel.setFieldValue(keyWord);
                    fieLdsModel.setSymbol(SearchMethodEnum.LIKE.getSymbol());
                    tabelName(fieLdsModel, formAllModel);
                    searchVOList.add(fieLdsModel);
                }
                SuperQueryJsonModel queryJsonModel = new SuperQueryJsonModel();
                queryJsonModel.setLogic(SearchMethodEnum.OR.getSymbol());
                queryJsonModel.setGroups(searchVOList);
                SuperJsonModel superJsonModel = new SuperJsonModel();
                superJsonModel.setConditionList(Collections.singletonList(queryJsonModel));
                visualDevJsonModel.setKeyQuery(superJsonModel);
            }
        }
        
        //页签查询
        String extraQueryJson = paginationModel.getExtraQueryJson();
        if (StringUtil.isNotEmpty(extraQueryJson)) {
            Map<String, Object> keyJsonMap = JsonUtil.stringToMap(extraQueryJson);
            if (MapUtils.isNotEmpty(keyJsonMap)) {
                SuperJsonModel superJsonModel = new SuperJsonModel();
                List<FieLdsModel> extraQueryList = extraQueryList(keyJsonMap, formAllModel);
                SuperQueryJsonModel queryJsonModel = new SuperQueryJsonModel();
                queryJsonModel.setGroups(extraQueryList);
                superJsonModel.setConditionList(Collections.singletonList(queryJsonModel));
                visualDevJsonModel.setExtraQuery(superJsonModel);
            }
        }
    }
    
    /**
     * 赋值表名
     *
     */
    public static void tabelName(FieLdsModel fieLdsModel, List<FormAllModel> formAllModel) {
        //主表数据
        List<FormAllModel> mast = formAllModel.stream()
                .filter(t -> FormEnum.MAST.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        //列表子表数据
        List<FormAllModel> mastTable = formAllModel.stream()
                .filter(t -> FormEnum.MAST_TABLE.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        //子表
        List<FormAllModel> childTable = formAllModel.stream()
                .filter(t -> FormEnum.TABLE.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        if (fieLdsModel != null) {
            String vModel = fieLdsModel.getId().split("-")[0];
            FormAllModel mastModel = mast.stream()
                    .filter(t -> vModel.equals(t.getFormColumnModel().getFieLdsModel().getVModel()))
                    .findFirst()
                    .orElse(null);
            if (mastModel != null) {
                fieLdsModel.getConfig()
                        .setTableName(mastModel.getFormColumnModel().getFieLdsModel().getConfig().getTableName());
            }
            FormAllModel mastTableModel = mastTable.stream()
                    .filter(t -> vModel.equals(t.getFormMastTableModel().getVModel()))
                    .findFirst()
                    .orElse(null);
            if (mastTableModel != null) {
                fieLdsModel.getConfig()
                        .setTableName(mastTableModel.getFormMastTableModel()
                                .getMastTable()
                                .getFieLdsModel()
                                .getConfig()
                                .getTableName());
            }
            FormAllModel childTableModel = childTable.stream()
                    .filter(t -> vModel.equals(t.getChildList().getTableModel()))
                    .findFirst()
                    .orElse(null);
            if (childTableModel != null) {
                fieLdsModel.getConfig().setTableName(childTableModel.getChildList().getTableName());
            }
        }
    }
    
    /**
     * 高级搜索
     *
     */
    public static void superList(List<SuperQueryJsonModel> conditionList) {
        List<String> dateControl = KingcmaioaKeyConsts.DATE_SELECT;
        List<String> numControl = KingcmaioaKeyConsts.NUM_SELECT;
        for (SuperQueryJsonModel queryJsonModel : conditionList) {
            List<FieLdsModel> fieLdsModelList = queryJsonModel.getGroups();
            for (FieLdsModel fieLdsModel : fieLdsModelList) {
                List<String> dataList = new ArrayList<>();
                ConfigModel config = fieLdsModel.getConfig();
                String vModel = fieLdsModel.getVModel().trim();
                String kingcmaioaKey = config.getKingcmaioaKey();
                if (vModel.split(KingcmaioaConst.SIDE_MARK).length > 1) {
                    vModel = vModel.split(KingcmaioaConst.SIDE_MARK)[1];
                }
                if (vModel.split("-").length > 1) {
                    vModel = vModel.split("-")[1];
                }
                String value = fieLdsModel.getFieldValue();
                Object fieldValue = fieLdsModel.getFieldValue();
                Object fieldValueTwo = fieLdsModel.getFieldValue();
                if (fieLdsModel.getFieldValue() == null) {
                    fieldValue = "";
                }
                List<String> controlList = new ArrayList<>();
                controlList.addAll(numControl);
                controlList.addAll(dateControl);
                controlList.add(KingcmaioaKeyConsts.TIME);
                //处理数据
                if (controlList.contains(kingcmaioaKey) && StringUtil.isNotEmpty(value) && !SearchMethodEnum.LIKE.getSymbol()
                        .equals(fieLdsModel.getSymbol())) {
                    int num = 0;
                    List<String> data = new ArrayList<>();
                    try {
                        data.addAll(JsonUtil.getJsonToList(value, String.class));
                    } catch (Exception e) {
                        data.add(value);
                        data.add(value);
                    }
                    String valueOne = data.get(0);
                    String valueTwo = data.get(1);
                    //数字
                    if (numControl.contains(kingcmaioaKey)) {
                        fieldValue = valueOne != null ? new BigDecimal(valueOne) : valueOne;
                        fieldValueTwo = valueTwo != null ? new BigDecimal(valueTwo) : valueTwo;
                        // 精度处理
                        Integer precision = fieLdsModel.getPrecision();
                        if (ObjectUtil.isNotEmpty(precision)) {
                            String zeroNum = "0." + StringUtils.repeat("0", precision);
                            DecimalFormat numFormat = new DecimalFormat(zeroNum);
                            fieldValue = new BigDecimal(numFormat.format(new BigDecimal(valueOne)));
                            if (valueTwo != null) {
                                fieldValueTwo = new BigDecimal(numFormat.format(new BigDecimal(valueTwo)));
                            }
                        }
                        num++;
                    }
                    //日期
                    if (dateControl.contains(kingcmaioaKey)) {
                        fieldValue = new Date();
                        fieldValueTwo = new Date();
                        if (ObjectUtil.isNotEmpty(valueOne)) {
                            fieldValue = new Date(Long.parseLong(valueOne));
                        }
                        if (ObjectUtil.isNotEmpty(valueTwo)) {
                            fieldValueTwo = new Date(Long.parseLong(valueTwo));
                        }
                        num++;
                    }
                    if (num == 0) {
                        fieldValue = valueOne;
                        fieldValueTwo = valueTwo;
                    }
                }
                try {
                    List<List<String>> list = JsonUtil.getJsonToBean(value, List.class);
                    Set<String> dataAll = new HashSet<>();
                    for (List<String> strings : list) {
                        List<String> list1 = new ArrayList<>(strings);
                        dataAll.add(JSON.toJSONString(list1));
                    }
                    dataList = new ArrayList<>(dataAll);
                } catch (Exception e) {
                    try {
                        Set<String> dataAll = new HashSet<>();
                        List<String> list = JsonUtil.getJsonToList(value, String.class);
                        List<String> mast = Arrays.asList(KingcmaioaKeyConsts.CASCADER, KingcmaioaKeyConsts.ADDRESS);
                        if (mast.contains(kingcmaioaKey)) {
                            dataAll.add(JSON.toJSONString(list));
                        } else {
                            dataAll.addAll(list);
                        }
                        dataList.addAll(new ArrayList<>(dataAll));
                    } catch (Exception exception) {
                        dataList.add(value);
                    }
                }
                if (dataList.isEmpty()) {
                    dataList.add("kingcmaioaNullList");
                }
                fieLdsModel.setVModel(vModel);
                fieLdsModel.setFieldValueOne(fieldValue);
                fieLdsModel.setFieldValueTwo(fieldValueTwo);
                fieLdsModel.setDataList(dataList);
            }
        }
    }
    
    /**
     * 树形查询
     *
     */
    private static List<FieLdsModel> treeRelation(ColumnDataModel columnData, List<FormAllModel> formAllModel) {
        //主表数据
        List<FormAllModel> mast = formAllModel.stream()
                .filter(t -> FormEnum.MAST.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        //列表子表数据
        List<FormAllModel> mastTable = formAllModel.stream()
                .filter(t -> FormEnum.MAST_TABLE.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        //子表
        List<FormAllModel> childTable = formAllModel.stream()
                .filter(t -> FormEnum.TABLE.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        List<FieLdsModel> fieLdsModelList = new ArrayList<>();
        List<FieLdsModel> searchVOListAll = JsonUtil.getJsonToList(columnData.getSearchList(), FieLdsModel.class);
        String treeDataSource = columnData.getTreeDataSource();
        String treeRelation = columnData.getTreeRelation();
        boolean isTree = searchVOListAll.stream().noneMatch(t -> t.getId().equals(treeRelation));
        if (isTree && StringUtil.isNotEmpty(treeRelation)) {
            String vModel = treeRelation.split("-")[0];
            FormAllModel mastModel = mast.stream()
                    .filter(t -> vModel.equals(t.getFormColumnModel().getFieLdsModel().getVModel()))
                    .findFirst()
                    .orElse(null);
            if (mastModel != null) {
                FieLdsModel fieLdsModel = mastModel.getFormColumnModel().getFieLdsModel();
                fieLdsModel.setId(vModel);
                fieLdsModel.setSearchType(1);
                boolean multiple = fieLdsModel.getMultiple();
                fieLdsModel.setSymbol(
                        multiple && !KeyConst.ORGANIZE.equals(treeDataSource) ? SearchMethodEnum.LIKE.getSymbol()
                                : SearchMethodEnum.EQUAL.getSymbol());
                fieLdsModelList.add(fieLdsModel);
            }
            FormAllModel mastTableModel = mastTable.stream()
                    .filter(t -> vModel.equals(t.getFormMastTableModel().getVModel()))
                    .findFirst()
                    .orElse(null);
            if (mastTableModel != null) {
                FieLdsModel fieLdsModel = mastTableModel.getFormMastTableModel().getMastTable().getFieLdsModel();
                fieLdsModel.setId(vModel);
                fieLdsModel.setSearchType(1);
                boolean multiple = fieLdsModel.getMultiple();
                fieLdsModel.setSymbol(
                        multiple && !KeyConst.ORGANIZE.equals(treeDataSource) ? SearchMethodEnum.LIKE.getSymbol()
                                : SearchMethodEnum.EQUAL.getSymbol());
                fieLdsModelList.add(fieLdsModel);
            }
            FormAllModel childTableModel = childTable.stream()
                    .filter(t -> vModel.equals(t.getChildList().getTableModel()))
                    .findFirst()
                    .orElse(null);
            if (childTableModel != null) {
                List<FormColumnModel> childList = childTableModel.getChildList().getChildList();
                for (FormColumnModel formColumnModel : childList) {
                    FieLdsModel fieLdsModel = formColumnModel.getFieLdsModel();
                    boolean multiple = fieLdsModel.getMultiple();
                    if (treeRelation.equals(vModel + "-" + fieLdsModel.getVModel())) {
                        fieLdsModel.setSymbol(multiple && !KeyConst.ORGANIZE.equals(treeDataSource)
                                ? SearchMethodEnum.LIKE.getSymbol() : SearchMethodEnum.EQUAL.getSymbol());
                        fieLdsModel.setId(vModel + "-" + fieLdsModel.getVModel());
                        fieLdsModel.setSearchType(1);
                        fieLdsModelList.add(fieLdsModel);
                    }
                }
            }
        }
        // 标签面板-在线开发查询字段添加
        if (Objects.equals(columnData.getType(), 1) || Objects.equals(columnData.getType(), 4) || Objects.equals(
                columnData.getType(), 6) || columnData.getType() == null) {
            TabConfigModel tabConfig = columnData.getTabConfig();
            if (tabConfig != null && tabConfig.isOn() && StringUtil.isNotEmpty(tabConfig.getRelationField())) {
                String relationField = tabConfig.getRelationField();
                FormAllModel mastModel = mast.stream()
                        .filter(t -> relationField.equals(t.getFormColumnModel().getFieLdsModel().getVModel()))
                        .findFirst()
                        .orElse(null);
                if (mastModel != null) {
                    FieLdsModel fieLdsModel = mastModel.getFormColumnModel().getFieLdsModel();
                    fieLdsModel.setId(relationField);
                    fieLdsModel.setSearchType(1);
                    fieLdsModel.setLabel(LABEL_PANEL);
                    fieLdsModel.setSymbol(SearchMethodEnum.EQUAL.getSymbol());
                    fieLdsModelList.add(fieLdsModel);
                }
                FormAllModel mastTableModel = mastTable.stream()
                        .filter(t -> relationField.equals(t.getFormMastTableModel().getVModel()))
                        .findFirst()
                        .orElse(null);
                if (mastTableModel != null) {
                    FieLdsModel fieLdsModel = mastTableModel.getFormMastTableModel().getMastTable().getFieLdsModel();
                    fieLdsModel.setId(relationField);
                    fieLdsModel.setSearchType(1);
                    fieLdsModel.setLabel(LABEL_PANEL);
                    fieLdsModel.setSymbol(SearchMethodEnum.EQUAL.getSymbol());
                    fieLdsModelList.add(fieLdsModel);
                    
                }
                
            }
        }
        
        return fieLdsModelList;
    }
    
    /**
     * 查询
     *
     */
    public static void getSuperSql(QueryExpressionDSL<SelectModel>.QueryExpressionWhereBuilder where,
            List<SuperJsonModel> superJsonModelList, List<OnlineDynamicSqlModel> sqlModelList,
            String databaseProductName, String tableName) {
        List<AndOrCriteriaGroup> groupQueryList = new ArrayList<>();
        for (SuperJsonModel superJsonModel : superJsonModelList) {
            List<AndOrCriteriaGroup> groupList = getSuperSql(where, superJsonModel, sqlModelList, databaseProductName,
                    tableName, true);
            boolean and = superJsonModel.getAuthorizeLogic();
            String matchLogic = superJsonModel.getMatchLogic();
            boolean isAddMatchLogic = SearchMethodEnum.AND.getSymbol().equalsIgnoreCase(matchLogic);
            if (!groupList.isEmpty()) {
                AndOrCriteriaGroup andGroup = SqlBuilder.and(DerivedColumn.of("1"),
                        SqlBuilder.isEqualTo(isAddMatchLogic ? 1 : 2), groupList.toArray(new AndOrCriteriaGroup[0]));
                AndOrCriteriaGroup orGroup = SqlBuilder.or(DerivedColumn.of("1"),
                        SqlBuilder.isEqualTo(isAddMatchLogic ? 1 : 2), groupList.toArray(new AndOrCriteriaGroup[0]));
                groupQueryList.add(and ? andGroup : orGroup);
            }
        }
        if (!groupQueryList.isEmpty()) {
            where.and(DerivedColumn.of("1"), SqlBuilder.isEqualTo(1), groupQueryList);
        }
    }
    
    /**
     * 查询
     *
     */
    public static List<AndOrCriteriaGroup> getSuperSql(
            QueryExpressionDSL<SelectModel>.QueryExpressionWhereBuilder where, SuperJsonModel superJsonModel,
            List<OnlineDynamicSqlModel> sqlModelList, String databaseProductName, String tableName,
            boolean authorizeLogic) {
        List<AndOrCriteriaGroup> groupList = new ArrayList<>();
        OnlineQuerySqlUtils onlineQuerySqlUtils = new OnlineQuerySqlUtils();
        List<SuperQueryJsonModel> conditionList = new ArrayList<>();
        List<SuperQueryJsonModel> conditionListAll = superJsonModel.getConditionList();
        String matchLogic = superJsonModel.getMatchLogic();
        for (SuperQueryJsonModel queryJsonModel : conditionListAll) {
            List<FieLdsModel> fieLdsModelList = new ArrayList<>();
            List<FieLdsModel> groupsList = queryJsonModel.getGroups();
            for (FieLdsModel fieLdsModel : groupsList) {
                String table =
                        StringUtil.isNotEmpty(fieLdsModel.getConfig().getRelationTable()) ? fieLdsModel.getConfig()
                                                                                            .getRelationTable()
                                : fieLdsModel.getConfig().getTableName();
                if (StringUtil.isEmpty(tableName) || table.equals(tableName)) {
                    fieLdsModelList.add(fieLdsModel);
                }
            }
            SuperQueryJsonModel queryModel = new SuperQueryJsonModel();
            queryModel.setLogic(queryJsonModel.getLogic());
            queryModel.setGroups(fieLdsModelList);
            if (!fieLdsModelList.isEmpty()) {
                conditionList.add(queryModel);
            }
        }
        if (!conditionList.isEmpty()) {
            groupList.addAll(
                    onlineQuerySqlUtils.getSuperSql(conditionList, sqlModelList, databaseProductName, matchLogic));
        }
        if (!authorizeLogic && !groupList.isEmpty()) {
            where.and(DerivedColumn.of("1"),
                    SqlBuilder.isEqualTo(SearchMethodEnum.AND.getSymbol().equalsIgnoreCase(matchLogic) ? 1 : 2),
                    groupList);
        }
        return groupList;
    }
    
    public static List<BasicColumn> getBasicColumns(List<String> mainTableFields, OnlineDynamicSqlModel dycModel) {
        return mainTableFields.stream().map(m -> dycModel.getSqlTable().column(m)).collect(Collectors.toList());
    }
    
    private static List<BasicColumn> getBasicColumnsChild(OnlineDynamicSqlModel dycModel,
            List<OnlineColumnFieldModel> onlineColumnFieldModels) {
        SqlTable mastSqlTable = dycModel.getSqlTable();
        return onlineColumnFieldModels.stream()
                .map(m -> mastSqlTable.column(m.getField()).as(m.getOriginallyField()))
                .collect(Collectors.toList());
    }
    
    /**
     * 替换系统参数
     *
     */
    public static void replaceSystemParam(Map<String, String> systemParam, FieLdsModel fieLdsModel) {
        String fieldValue = fieLdsModel.getFieldValue();
        if (systemParam.containsKey(fieldValue)) {
            fieLdsModel.setFieldValue(systemParam.get(fieldValue));
        }
    }
    
    /**
     * 页签查询字段组装
     *
     */
    private static List<FieLdsModel> extraQueryList(Map<String, Object> map, List<FormAllModel> formAllModel) {
        List<FieLdsModel> fieLdsModelList = new ArrayList<>();
        //主表数据
        List<FormAllModel> mast = formAllModel.stream()
                .filter(t -> FormEnum.MAST.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        //列表子表数据
        List<FormAllModel> mastTable = formAllModel.stream()
                .filter(t -> FormEnum.MAST_TABLE.getMessage().equals(t.getKingcmaioaKey()))
                .collect(Collectors.toList());
        for (Map.Entry<String, Object> keyItem : map.entrySet()) {
            String key = keyItem.getKey();
            Object value = keyItem.getValue();
            FieLdsModel fieLdsModel = null;
            FormAllModel mastModel = mast.stream()
                    .filter(t -> key.equals(t.getFormColumnModel().getFieLdsModel().getVModel()))
                    .findFirst()
                    .orElse(null);
            if (mastModel != null) {
                fieLdsModel = BeanUtil.copyProperties(mastModel.getFormColumnModel().getFieLdsModel(),
                        FieLdsModel.class);
            }
            FormAllModel mastTableModel = mastTable.stream()
                    .filter(t -> key.equals(t.getFormMastTableModel().getVModel()))
                    .findFirst()
                    .orElse(null);
            if (mastTableModel != null) {
                fieLdsModel = BeanUtil.copyProperties(
                        mastTableModel.getFormMastTableModel().getMastTable().getFieLdsModel(), FieLdsModel.class);
            }
            if (fieLdsModel == null) {
                continue;
            }
            fieLdsModel.setId(key);
            fieLdsModel.setSearchType(1);
            fieLdsModel.setLabel(fieLdsModel.getConfig().getLabel());
            fieLdsModel.setSymbol(SearchMethodEnum.EQUAL.getSymbol());
            if (Objects.nonNull(value)) {
                if (value instanceof List) {
                    fieLdsModel.setFieldValue(JsonUtil.getObjectToString(value));
                } else {
                    fieLdsModel.setFieldValue(String.valueOf(value));
                }
            } else {
                fieLdsModel.setSymbol(SearchMethodEnum.IS_NULL.getSymbol());
            }
            fieLdsModelList.add(fieLdsModel);
        }
        return fieLdsModelList;
    }
}

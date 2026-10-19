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

import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.entity.VisualdevReleaseEntity;
import com.kingcmaioa.base.model.ColumnDataModel;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.base.model.VisualWebTypeEnum;
import com.kingcmaioa.base.model.template.ColumnListField;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.model.query.SuperJsonModel;
import com.kingcmaioa.database.model.query.SuperQueryJsonModel;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.FormDataModel;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.onlinedev.model.enums.MultipleControlEnum;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.XSSEscape;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 在线开发公用
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/7/28
 */
public class OnlinePublicUtils {
    
    OnlinePublicUtils() {
    }
    
    /**
     * 递归控件
     */
    public static void recursionFields(List<FieLdsModel> allFields, List<FieLdsModel> fieLdsModelList) {
        for (FieLdsModel fieLdsModel : fieLdsModelList) {
            ConfigModel config = fieLdsModel.getConfig();
            String kingcmaioaKey = config.getKingcmaioaKey();
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(kingcmaioaKey)) {
                allFields.add(fieLdsModel);
            } else {
                if (config.getChildren() != null) {
                    recursionFields(allFields, config.getChildren());
                } else {
                    if (kingcmaioaKey != null) {
                        allFields.add(fieLdsModel);
                    }
                }
            }
        }
    }
    
    /**
     * 判断字符串是否有某个字符存在
     *
     * @param var1 完整字符串
     * @param var2 统计字符
     */
    public static boolean getMultiple(String var1, String var2) {
        if (var1 == null) {
            return false;
        }
        return var1.startsWith(var2);
    }
    
    /**
     * 递归控件
     */
    public static void recursionFormFields(List<FieLdsModel> allFields, List<FieLdsModel> fieLdsModelList) {
        for (FieLdsModel fieLdsModel : fieLdsModelList) {
            ConfigModel config = fieLdsModel.getConfig();
            String kingcmaioaKey = config.getKingcmaioaKey();
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(kingcmaioaKey)) {
                allFields.add(fieLdsModel);
            } else {
                if (config.getChildren() != null) {
                    recursionFormFields(allFields, config.getChildren());
                } else {
                    allFields.add(fieLdsModel);
                }
            }
        }
    }
    
    /**
     * 递归控件(取出所有子集)
     */
    public static void recursionFormChildFields(List<FieLdsModel> allFields, List<FieLdsModel> fieLdsModelList) {
        for (FieLdsModel fieLdsModel : fieLdsModelList) {
            ConfigModel config = fieLdsModel.getConfig();
            String kingcmaioaKey = config.getKingcmaioaKey();
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(kingcmaioaKey)) {
                String childVmodel = fieLdsModel.getVModel();
                String childLabel = fieLdsModel.getConfig().getLabel();
                for (FieLdsModel child : Optional.ofNullable(fieLdsModel.getConfig().getChildren())
                        .orElse(new ArrayList<>())) {
                    if (child.getVModel() != null) {
                        child.setVModel(childVmodel + "-" + child.getVModel());
                        child.getConfig().setLabel(childLabel + "-" + child.getConfig().getLabel());
                        allFields.add(child);
                    }
                }
            } else {
                if (config.getChildren() != null) {
                    recursionFormChildFields(allFields, config.getChildren());
                } else {
                    if (StringUtil.isNotEmpty(fieLdsModel.getVModel())) {
                        allFields.add(fieLdsModel);
                    }
                }
            }
        }
    }
    
    /**
     * @param redisMap   缓存集合
     * @param modelData  数据
     * @param isMultiple 是否多选
     */
    public static String getDataInMethod(Map<String, Object> redisMap, Object modelData, boolean isMultiple) {
        if (redisMap == null || redisMap.isEmpty()) {
            return modelData.toString();
        }
        String separator = isMultiple ? ";" : "/";
        String s2;
        if (OnlinePublicUtils.getMultiple(String.valueOf(modelData),
                MultipleControlEnum.MULTIPLE_JSON_TWO.getMultipleChar())) {
            String[][] data = JsonUtil.getJsonToBean(String.valueOf(modelData), String[][].class);
            List<String> addList = new ArrayList<>();
            for (String[] addressData : data) {
                List<String> adList = new ArrayList<>();
                for (String s : addressData) {
                    adList.add(String.valueOf(redisMap.get(s)));
                }
                addList.add(String.join("/", adList));
            }
            s2 = String.join(";", addList);
        } else if (OnlinePublicUtils.getMultiple(String.valueOf(modelData),
                MultipleControlEnum.MULTIPLE_JSON_ONE.getMultipleChar())) {
            List<String> modelDataList = JsonUtil.getJsonToList(String.valueOf(modelData), String.class);
            modelDataList = modelDataList.stream()
                    .map(s -> String.valueOf(redisMap.get(s)))
                    .collect(Collectors.toList());
            s2 = String.join(separator, modelDataList);
        } else {
            String[] modelDatas = String.valueOf(modelData).split(",");
            StringBuilder dynamicData = new StringBuilder();
            for (int i = 0; i < modelDatas.length; i++) {
                modelDatas[i] = String.valueOf(
                        Objects.nonNull(redisMap.get(modelDatas[i])) ? redisMap.get(modelDatas[i]) : "");
                dynamicData.append(modelDatas[i]);
                dynamicData.append(separator);
            }
            s2 = dynamicData.deleteCharAt(dynamicData.length() - 1).toString();
        }
        return StringUtil.isEmpty(s2) ? modelData.toString() : s2;
    }
    
    public static List<String> getDataNoSwapInMethod(Object modelData) {
        List<String> dataValueList;
        if (OnlinePublicUtils.getMultiple(String.valueOf(modelData),
                MultipleControlEnum.MULTIPLE_JSON_ONE.getMultipleChar())) {
            dataValueList = JsonUtil.getJsonToList(String.valueOf(modelData), String.class);
        } else {
            dataValueList = new ArrayList<>(Arrays.asList(String.valueOf(modelData).split(",")));
        }
        return dataValueList;
    }
    
    public static VisualDevJsonModel getVisualJsonModel(VisualdevEntity entity) {
        VisualDevJsonModel jsonModel = new VisualDevJsonModel();
        if (entity.getColumnData() != null) {
            jsonModel.setColumnData(JsonUtil.getJsonToBean(entity.getColumnData(), ColumnDataModel.class));
        }
        if (entity.getAppColumnData() != null) {
            jsonModel.setAppColumnData(JsonUtil.getJsonToBean(entity.getAppColumnData(), ColumnDataModel.class));
        }
        FormDataModel formDataModel = JsonUtil.getJsonToBean(entity.getFormData(), FormDataModel.class);
        jsonModel.setFormData(formDataModel);
        if (!VisualWebTypeEnum.DATA_VIEW.getType().equals(entity.getWebType())) {
            jsonModel.setFormListModels(JsonUtil.getJsonToList(formDataModel.getFields(), FieLdsModel.class));
        }
        jsonModel.setVisualTables(JsonUtil.getJsonToList(entity.getVisualTables(), TableModel.class));
        jsonModel.setId(entity.getId());
        jsonModel.setDbLinkId(entity.getDbLinkId());
        jsonModel.setFullName(entity.getFullName());
        jsonModel.setType(entity.getType());
        jsonModel.setWebType(entity.getWebType());
        return jsonModel;
    }
    
    public static VisualDevJsonModel getVisualJsonModel(VisualdevReleaseEntity entity) throws WorkFlowException {
        if (entity == null) {
            throw new WorkFlowException(MsgCode.VS412.get());
        }
        VisualDevJsonModel jsonModel = new VisualDevJsonModel();
        if (entity.getColumnData() != null) {
            jsonModel.setColumnData(JsonUtil.getJsonToBean(entity.getColumnData(), ColumnDataModel.class));
        }
        if (entity.getAppColumnData() != null) {
            jsonModel.setAppColumnData(JsonUtil.getJsonToBean(entity.getAppColumnData(), ColumnDataModel.class));
        }
        FormDataModel formDataModel = JsonUtil.getJsonToBean(entity.getFormData(), FormDataModel.class);
        jsonModel.setFormData(formDataModel);
        if (!VisualWebTypeEnum.DATA_VIEW.getType().equals(entity.getWebType())) {
            jsonModel.setFormListModels(JsonUtil.getJsonToList(formDataModel.getFields(), FieLdsModel.class));
        }
        jsonModel.setVisualTables(JsonUtil.getJsonToList(entity.getVisualTables(), TableModel.class));
        jsonModel.setId(entity.getId());
        jsonModel.setDbLinkId(entity.getDbLinkId());
        jsonModel.setFullName(entity.getFullName());
        jsonModel.setType(entity.getType());
        jsonModel.setWebType(entity.getWebType());
        return jsonModel;
    }
    
    /**
     * 视图sql条件拼接
     *
     * @param type 类型(1-sql，2-静态数据，3-api)
     */
    public static void getViewQuerySql(Integer type, List<FieLdsModel> queryCondition, Map<String, Object> parameterMap,
            Map<String, Object> extraMap) {
        if (!Objects.equals(type, 1) || queryCondition.isEmpty()) {
            return;
        }
        
        List<String> conditions = new ArrayList<>();
        List<String> values = new ArrayList<>();
        // 处理查询条件
        for (FieLdsModel item : queryCondition) {
            String condition = buildSearchCondition(item, values);
            if (StringUtil.isNotEmpty(condition)) {
                conditions.add(condition);
            }
        }
        
        // 处理额外条件
        if (MapUtils.isNotEmpty(extraMap)) {
            for (Map.Entry<String, Object> entry : extraMap.entrySet()) {
                String fieldName = "kingcmaioas." + entry.getKey();
                Object fieldValue = entry.getValue();
                if (fieldValue != null && StringUtil.isNotEmpty(fieldValue.toString())) {
                    values.add(XSSEscape.escape(fieldValue.toString()));
                    conditions.add(fieldName + " = ?");
                }
            }
        }
        
        // 构建最终SQL
        if (!conditions.isEmpty()) {
            String searchSqlStr = String.join(" and ", conditions);
            parameterMap.put("searchSqlStr", searchSqlStr);
            parameterMap.put("searchValues", JsonUtil.getObjectToString(values));
        }
    }
    
    /**
     * 构建查询条件 - 合并所有搜索类型的处理逻辑
     */
    private static String buildSearchCondition(FieLdsModel item, List<String> values) {
        if (item == null) {
            return null;
        }
        
        String fieldName = "kingcmaioas." + item.getVModel();
        String escapedValue;
        Object fieldValue;
        switch (item.getSearchType()) {
            // 等于
            case 1:
                fieldValue = item.getFieldValue();
                if (fieldValue == null || StringUtil.isEmpty(fieldValue.toString())) {
                    return null;
                }
                escapedValue = XSSEscape.escape(fieldValue.toString());
                values.add(escapedValue);
                return fieldName + " = ?";
            // 模糊查询
            case 2:
                fieldValue = item.getFieldValue();
                if (fieldValue == null || StringUtil.isEmpty(fieldValue.toString())) {
                    return null;
                }
                escapedValue = XSSEscape.escape(fieldValue.toString());
                values.add("%" + escapedValue + "%");
                return fieldName + " like ?";
            // BETWEEN
            case 3:
                Object valueOne = item.getFieldValueOne();
                Object valueTwo = item.getFieldValueTwo();
                if (valueOne == null || valueTwo == null) {
                    return null;
                }
                String escapedOne = XSSEscape.escape(String.valueOf(valueOne));
                String escapedTwo = XSSEscape.escape(String.valueOf(valueTwo));
                values.add(escapedOne);
                values.add(escapedTwo);
                return fieldName + " between ? and ?";
            // 包含（多个值的模糊查询）
            case 4:
                List<String> dataList = item.getDataList();
                if (dataList == null || dataList.isEmpty()) {
                    return null;
                }
                
                List<String> likeConditions = new ArrayList<>();
                for (String value : dataList) {
                    if (StringUtil.isNotEmpty(value)) {
                        escapedValue = XSSEscape.escape(value);
                        values.add("%" + escapedValue + "%");
                        likeConditions.add(fieldName + " like ?");
                    }
                }
                
                if (likeConditions.isEmpty()) {
                    return null;
                }
                return "(" + String.join(" or ", likeConditions) + ")";
            
            default:
                return null;
        }
    }
    
    /**
     * 视图非sql条件过滤
     */
    public static List<Map<String, Object>> getViewQueryNotSql(Integer type, List<FieLdsModel> queryCondition,
            List<Map<String, Object>> dataRes, Map<String, Object> extraMap) {
        //是否包含页签参数
        boolean hasExtra = false;
        String key = "";
        if (MapUtils.isNotEmpty(extraMap)) {
            hasExtra = true;
            List<String> keyList = new ArrayList<>(extraMap.keySet());
            key = keyList.get(0);
        }
        List<Map<String, Object>> dataInterfaceList = new ArrayList<>();
        if (!Objects.equals(type, 1) && !queryCondition.isEmpty()) {
            for (Map<String, Object> map : dataRes) {
                if (OnlinePublicUtils.mapCompar(queryCondition, map)) {
                    if (hasExtra) {
                        if (Objects.equals(map.get(key), extraMap.get(key))) {
                            dataInterfaceList.add(map);
                        }
                    } else {
                        dataInterfaceList.add(map);
                    }
                }
            }
        } else {
            for (Map<String, Object> map : dataRes) {
                if (hasExtra) {
                    if (Objects.equals(map.get(key), extraMap.get(key))) {
                        dataInterfaceList.add(map);
                    }
                } else {
                    dataInterfaceList.add(map);
                }
            }
        }
        return dataInterfaceList;
    }
    
    /**
     * 判断两个map有相同key-value
     *
     * @copyright 高玥贸易有限公司
     * @date 2023/1/5
     */
    public static boolean mapCompar(List<FieLdsModel> searchList, Map<String, Object> hashMap2) {
        boolean isChange = false;
        for (FieLdsModel item : searchList) {
            String realValue = hashMap2.get(item.getVModel()) == null ? "" : (String) hashMap2.get(item.getVModel());
            switch (item.getSearchType()) {
                case 2:
                    if (realValue.contains(item.getFieldValue())) {
                        isChange = true;
                    }
                    break;
                //between
                case 3:
                    List<String> longList = Arrays.asList(KingcmaioaKeyConsts.NUM_INPUT, KingcmaioaKeyConsts.DATE,
                            KingcmaioaKeyConsts.DATE_CALCULATE);
                    if (longList.contains(item.getConfig().getKingcmaioaKey())) {
                        Long valueLong = Long.parseLong(realValue);
                        Long valueLongOne = (Long) item.getFieldValueOne();
                        Long valueLongTwo = (Long) item.getFieldValueTwo();
                        if (valueLong >= valueLongOne && valueLong <= valueLongTwo) {
                            isChange = true;
                        }
                    } else {
                        String valueLongOne = (String) item.getFieldValueOne();
                        String valueLongTwo = (String) item.getFieldValueTwo();
                        if (realValue.compareTo(valueLongOne) >= 0 && realValue.compareTo(valueLongTwo) <= 0) {
                            isChange = true;
                        }
                    }
                    break;
                //包含
                case 4:
                    List<String> dataList = item.getDataList();
                    for (String value : dataList) {
                        isChange = value.contains(realValue);
                    }
                    if (isChange) {
                        return true;
                    }
                    break;
                default://1,其他条件都按等于查询
                    isChange = item.getFieldValue().equals(realValue);
                    break;
            }
        }
        return isChange;
    }
    
    /**
     * 获取所有有使用的表
     */
    public static List<String> getAllTableName(List<ColumnListField> modelList, List<SuperJsonModel> listQuery,
            Map<String, String> fieldTableMap) {
        List<String> list = new ArrayList<>();
        
        for (ColumnListField item : modelList) {
            String table =
                    StringUtil.isNotEmpty(item.getConfig().getRelationTable()) ? item.getConfig().getRelationTable()
                            : item.getConfig().getTableName();
            if (StringUtils.isBlank(table)) {
                table = fieldTableMap.get(item.getConfig().getParentVModel());
            }
            list.add(table);
        }
        for (SuperJsonModel superJsonModel : listQuery) {
            if (superJsonModel.getConditionList() != null && !superJsonModel.getConditionList().isEmpty()) {
                List<SuperQueryJsonModel> conditionList = superJsonModel.getConditionList();
                for (SuperQueryJsonModel sqj : conditionList) {
                    if (sqj.getGroups() != null && !sqj.getGroups().isEmpty()) {
                        List<FieLdsModel> groups = sqj.getGroups();
                        for (FieLdsModel item : groups) {
                            String table = StringUtil.isNotEmpty(item.getConfig().getRelationTable()) ? item.getConfig()
                                                                                                        .getRelationTable()
                                    : item.getConfig().getTableName();
                            list.add(table);
                        }
                    }
                }
            }
        }
        return list.stream().distinct().collect(Collectors.toList());
    }
    
    /**
     * 递归控件(取出所有子集=-字段不变)
     */
    public static void getAllFields(List<FieLdsModel> allFields, List<FieLdsModel> fieLdsModelList) {
        for (FieLdsModel fieLdsModel : fieLdsModelList) {
            ConfigModel config = fieLdsModel.getConfig();
            String kingcmaioaKey = config.getKingcmaioaKey();
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(kingcmaioaKey)) {
                allFields.addAll(config.getChildren());
            } else {
                if (config.getChildren() != null) {
                    getAllFields(allFields, config.getChildren());
                } else {
                    if (StringUtil.isNotEmpty(fieLdsModel.getVModel())) {
                        allFields.add(fieLdsModel);
                    }
                }
            }
        }
    }
}


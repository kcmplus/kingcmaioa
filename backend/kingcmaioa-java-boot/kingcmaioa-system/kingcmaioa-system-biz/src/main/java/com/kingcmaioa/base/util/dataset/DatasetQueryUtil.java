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
package com.kingcmaioa.base.util.dataset;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateException;
import com.kingcmaioa.base.model.variate.SystemVariateEnum;
import com.kingcmaioa.base.util.interfaceutil.InterfacePramUtil;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.UserRelationService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.XSSEscape;
import com.kingcmaioa.util.context.SpringContext;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 数据集查询 json组装工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/4/15 11:40:52
 */
@Slf4j
public class DatasetQueryUtil {
    
    private static final UserRelationService USER_RELATION_SERVICE = SpringContext.getBean(UserRelationService.class);
    
    private static final PositionService POSITION_SERVICE = SpringContext.getBean(PositionService.class);
    
    private static final OrganizeService ORGANIZE_SERVICE = SpringContext.getBean(OrganizeService.class);
    
    DatasetQueryUtil() {
    }
    
    /**
     * 组装打印的参数
     */
    public static void buildPrintParam(List<FieLdsModel> searchVOList, String formId, Map<String, Object> params) {
        Map<String, String> sysValueMap = InterfacePramUtil.getSysValueMap(JsonUtil.getObjectToString(searchVOList));
        sysValueMap.put(SystemVariateEnum.FORM_ID.getName(), formId);
        // 拼接不同条件（及值）
        List<String> conditions = new ArrayList<>();
        List<Object> values = new ArrayList<>();
        for (FieLdsModel item : searchVOList) {
            String value = item.getRelationField();
            if (item.getField().contains(".")) {
                String[] split = item.getField().split("\\.");
                String field = split[1];
                String fieldName = "kingcmaioas." + field;
                conditions.add(fieldName + " = ?");
                // 系统参数替换成指定值
                if (Objects.equals(item.getSourceType(), 4)) {
                    values.add(sysValueMap.get(value));
                } else {
                    values.add(value);
                }
            }
        }
        // 构建最终SQL
        searchSqlPut(params, conditions, values);
    }
    
    /**
     * 组装报表的参数
     */
    public static void buildReportParam(List<FieLdsModel> searchVOList, Map<String, Object> params) {
        // 拼接不同条件（及值）
        List<String> conditions = new ArrayList<>();
        List<Object> values = new ArrayList<>();
        if (params == null) {
            return;
        }
        Map<String, Object> map = new HashMap<>(params);
        for (Map.Entry<String, Object> keyItem : map.entrySet()) {
            String key = keyItem.getKey();
            Object keyValue = keyItem.getValue();
            if (keyValue == null || ((keyValue) instanceof List && ((List<?>) keyValue).isEmpty())) {
                continue;
            }
            String vModel = key.replace("-", ".");
            
            //数据集编码
            FieLdsModel fieLdsModel = searchVOList.stream()
                    .filter(t -> Objects.equals(t.getVModel(), vModel))
                    .findFirst()
                    .orElse(null);
            if (fieLdsModel != null) {
                FieLdsModel item = BeanUtil.copyProperties(fieLdsModel, FieLdsModel.class);
                if (item.getConfig() == null) {
                    item.setConfig(new ConfigModel());
                }
                item.getConfig().setKingcmaioaKey(fieLdsModel.getType());
                // 控件条件调整及值处理
                itemConfig(item, keyValue);
                // 条件拼接
                buildCondition(item, conditions, values);
            }
        }
        // 构建最终SQL
        searchSqlPut(params, conditions, values);
    }
    
    /**
     * 构建最终SQL
     */
    private static void searchSqlPut(Map<String, Object> params, List<String> conditions, List<Object> values) {
        if (!conditions.isEmpty()) {
            String searchSqlStr = String.join(" AND ", conditions);
            params.put("searchSqlStr", searchSqlStr);
            params.put("searchValues", JsonUtil.getObjectToString(values));
        }
    }
    
    /**
     * 控件配置调整（及值提前处理）
     *
     * @param item     配置
     * @param keyValue 值
     */
    private static void itemConfig(FieLdsModel item, Object keyValue) {
        String kingcmaioaKey = item.getConfig().getKingcmaioaKey();
        switch (kingcmaioaKey) {
            case KingcmaioaKeyConsts.COM_INPUT:
                if (Objects.equals(item.getSearchType(), 3)) {
                    //单行输入范围调整为模糊
                    item.setSearchType(2);
                }
                item.setFieldValue(String.valueOf(keyValue));
                break;
            case KingcmaioaKeyConsts.NUM_INPUT:
                //定义为between
                item.setSearchType(3);
                List<Long> integerList = JsonUtil.getJsonToList(keyValue, Long.class);
                item.setFieldValueOne(integerList.get(0));
                item.setFieldValueTwo(integerList.get(1));
                break;
            case "date":
            case KingcmaioaKeyConsts.DATE:
            case KingcmaioaKeyConsts.DATE_CALCULATE:
                //定义为between
                item.setSearchType(3);
                List<Long> dateList = JsonUtil.getJsonToList(keyValue, Long.class);
                String timeOne = getTimeFormat(
                        com.kingcmaioa.util.DateUtil.dateToString(new Date(dateList.get(0)), item.getConfig().getFormat()));
                String timeTwo = getTimeFormat(
                        com.kingcmaioa.util.DateUtil.dateToString(new Date(dateList.get(1)), item.getConfig().getFormat()));
                item.setFieldValueOne(timeOne);
                item.setFieldValueTwo(timeTwo);
                break;
            case "time":
            case KingcmaioaKeyConsts.TIME:
                //定义为between
                item.setSearchType(3);
                List<String> stringList = JsonUtil.getJsonToList(keyValue, String.class);
                item.setFieldValueOne(stringList.get(0));
                item.setFieldValueTwo(stringList.get(1));
                break;
            case KingcmaioaKeyConsts.SELECT:
            case KingcmaioaKeyConsts.ROLESELECT:
            case KingcmaioaKeyConsts.GROUPSELECT:
                item.setSearchType(4);
                List<String> dataList = new ArrayList<>();
                try {
                    List<String> list = JsonUtil.getJsonToList(keyValue, String.class);
                    dataList.addAll(list);
                } catch (Exception e) {
                    dataList.add(String.valueOf(keyValue));
                }
                item.setDataList(dataList);
                break;
            case KingcmaioaKeyConsts.POSSELECT:
                item.setSearchType(4);
                List<String> listPos = new ArrayList<>();
                if (Boolean.TRUE.equals(item.getSearchMultiple())) {
                    listPos = JsonUtil.getJsonToBean(keyValue, List.class);
                } else {
                    String posId = JsonUtil.getJsonToBean(keyValue, String.class);
                    listPos.add(posId);
                }
                //包含子岗位
                if (Objects.equals(item.getSelectRange(), "2")) {
                    List<PositionEntity> childList = POSITION_SERVICE.getListByParentIds(listPos);
                    listPos.addAll(childList.stream().map(PositionEntity::getId).collect(Collectors.toList()));
                    //包含子孙岗位
                } else if (Objects.equals(item.getSelectRange(), "3")) {
                    List<PositionEntity> childList = POSITION_SERVICE.getProgeny(listPos, 1);
                    listPos.addAll(childList.stream().map(PositionEntity::getId).collect(Collectors.toList()));
                }
                item.setDataList(listPos);
                break;
            case KingcmaioaKeyConsts.COMSELECT:
                item.setSearchType(4);
                List<String> listOrg = new ArrayList<>();
                if (Boolean.TRUE.equals(item.getSearchMultiple())) {
                    listOrg = JsonUtil.getJsonToBean(keyValue, List.class);
                } else {
                    String orgId = JsonUtil.getJsonToBean(keyValue, String.class);
                    listOrg.add(orgId);
                }
                //包含子组织
                if (Objects.equals(item.getSelectRange(), "2")) {
                    List<OrganizeEntity> childList = ORGANIZE_SERVICE.getListByParentIds(listOrg);
                    listOrg.addAll(childList.stream().map(OrganizeEntity::getId).collect(Collectors.toList()));
                    //包含子孙组织
                } else if (Objects.equals(item.getSelectRange(), "3")) {
                    List<OrganizeEntity> childList = ORGANIZE_SERVICE.getProgeny(listOrg, 1);
                    listOrg.addAll(childList.stream().map(OrganizeEntity::getId).collect(Collectors.toList()));
                }
                item.setDataList(listOrg);
                break;
            case KingcmaioaKeyConsts.USERSELECT:
                setUserSelect(item, keyValue);
                break;
            default:
                item.setFieldValue(String.valueOf(keyValue));
                break;
        }
    }
    
    /**
     * 用户选择控件条件组装
     *
     * @param item     配置
     * @param keyValue 值
     */
    private static void setUserSelect(FieLdsModel item, Object keyValue) {
        item.setSearchType(4);
        List<String> listUser = new ArrayList<>();
        if (Boolean.TRUE.equals(item.getSearchMultiple())) {
            List<String> list = JsonUtil.getJsonToBean(keyValue, List.class);
            listUser.addAll(list);
        } else {
            listUser.add(String.valueOf(keyValue));
        }
        //包含当前用户及下属
        if (CollUtil.isNotEmpty(listUser)) {
            List<String> posIds = USER_RELATION_SERVICE.getListByUserIdAll(listUser)
                    .stream()
                    .filter(t -> PermissionConst.POSITION.equals(t.getObjectType()))
                    .map(UserRelationEntity::getObjectId)
                    .collect(Collectors.toList());
            if (Objects.equals(item.getSelectRange(), "2")) {
                List<UserEntity> childList = USER_RELATION_SERVICE.getUserAndSub(posIds, null);
                listUser.addAll(childList.stream().map(UserEntity::getId).collect(Collectors.toList()));
                //包含子孙用户
            } else if (Objects.equals(item.getSelectRange(), "3")) {
                List<UserEntity> childList = USER_RELATION_SERVICE.getUserProgeny(posIds, null);
                listUser.addAll(childList.stream().map(UserEntity::getId).collect(Collectors.toList()));
            }
        }
        
        item.setDataList(listUser);
    }
    
    /**
     * 构建查询条件 - 合并所有搜索类型的处理逻辑
     */
    private static void buildCondition(FieLdsModel item, List<String> conditions, List<Object> values) {
        if (item != null) {
            String[] name = item.getVModel().split("\\.");
            String fieldName = "kingcmaioas." + name[1];
            String escapedValue;
            Object fieldValue;
            switch (item.getSearchType()) {
                case 1: // 等于
                    fieldValue = item.getFieldValue();
                    if (fieldValue == null || StringUtil.isEmpty(fieldValue.toString())) {
                        return;
                    }
                    escapedValue = XSSEscape.escape(fieldValue.toString());
                    values.add(escapedValue);
                    conditions.add(fieldName + " = ?");
                    break;
                
                case 2: // 模糊查询
                    fieldValue = item.getFieldValue();
                    if (fieldValue == null || StringUtil.isEmpty(fieldValue.toString())) {
                        return;
                    }
                    escapedValue = XSSEscape.escape(fieldValue.toString());
                    values.add("%" + escapedValue + "%");
                    conditions.add(fieldName + " like ?");
                    break;
                
                case 3: // BETWEEN
                    Object valueOne = item.getFieldValueOne();
                    Object valueTwo = item.getFieldValueTwo();
                    if (valueOne == null || valueTwo == null) {
                        return;
                    }
                    if (valueOne instanceof String) {
                        String escapedOne = XSSEscape.escape(String.valueOf(valueOne));
                        String escapedTwo = XSSEscape.escape(String.valueOf(valueTwo));
                        values.add(escapedOne);
                        values.add(escapedTwo);
                    } else {
                        values.add(valueOne);
                        values.add(valueTwo);
                    }
                    conditions.add(fieldName + " between ? and ?");
                    break;
                
                case 4: // 包含（多个值的模糊查询）
                    List<String> dataList = item.getDataList();
                    if (dataList == null || dataList.isEmpty()) {
                        return;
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
                        return;
                    }
                    conditions.add("(" + String.join(" or ", likeConditions) + ")");
                    break;
                
                default:
                    break;
            }
        }
    }
    
    public static String getTime(String s) {
        try {
            s = cn.hutool.core.date.DateUtil.parse(s).getTime() + "";
        } catch (DateException e) {
            log.error(e.getMessage());
        }
        
        return s;
        
    }
    
    /**
     * 报表对比数据
     */
    public static boolean mapCompar(List<FieLdsModel> searchList, Map<String, Object> dataMap) {
        boolean isChange = false;
        for (FieLdsModel item : searchList) {
            String[] split = item.getVModel().split("\\.");
            String model = split.length > 1 ? split[1] : split[0];
            String realValue = dataMap.get(model) == null ? "" : dataMap.get(model).toString();
            switch (item.getSearchType()) {
                case 2:
                    isChange = realValue.contains(item.getFieldValue());
                    break;
                //between
                case 3:
                    List<String> longList = new ArrayList<>();
                    longList.add(KingcmaioaKeyConsts.NUM_INPUT);
                    longList.add(KingcmaioaKeyConsts.DATE);
                    longList.add(KingcmaioaKeyConsts.DATE_CALCULATE);
                    if (longList.contains(item.getConfig().getKingcmaioaKey())) {
                        BigDecimal valueLong = new BigDecimal(realValue);
                        BigDecimal valueLongOne = new BigDecimal(String.valueOf(item.getFieldValueOne()));
                        BigDecimal valueLongTwo = new BigDecimal(String.valueOf(item.getFieldValueTwo()));
                        isChange = (valueLong.compareTo(valueLongOne) >= 0) && (valueLong.compareTo(valueLongTwo) <= 0);
                    } else if ("time".equals(item.getConfig().getKingcmaioaKey())) {
                        BigDecimal valueLong = new BigDecimal(realValue);
                        String one = getTime((String) item.getFieldValueOne());
                        String two = getTime((String) item.getFieldValueOne());
                        BigDecimal valueLongOne = new BigDecimal(one);
                        BigDecimal valueLongTwo = new BigDecimal(two);
                        isChange = (valueLong.compareTo(valueLongOne) >= 0) && (valueLong.compareTo(valueLongTwo) <= 0);
                    } else {
                        String valueLongOne = (String) item.getFieldValueOne();
                        String valueLongTwo = (String) item.getFieldValueTwo();
                        realValue = getTime(realValue);
                        isChange = realValue.compareTo(valueLongOne) >= 0 && realValue.compareTo(valueLongTwo) <= 0;
                    }
                    break;
                //包含
                case 4:
                    List<String> dataList = item.getDataList();
                    for (String value : dataList) {
                        isChange = value.contains(realValue);
                    }
                    break;
                default://1,其他条件都按等于查询
                    isChange = item.getFieldValue().equals(realValue);
                    break;
            }
            if (!isChange) {
                return false;
            }
        }
        return isChange;
    }
    
    /**
     * 打印对比数据
     */
    public static boolean mapComparPrint(List<FieLdsModel> queryList, Map<String, Object> dataMap, String formId) {
        Map<String, String> sysValueMap = InterfacePramUtil.getSysValueMap(JsonUtil.getObjectToString(queryList));
        sysValueMap.put(SystemVariateEnum.FORM_ID.getName(), formId);
        
        boolean isChange = false;
        for (FieLdsModel t : queryList) {
            if (t.getField().contains(".")) {
                String[] split = t.getField().split("\\.");
                String realValue = dataMap.get(split[1]) == null ? "" : (String) dataMap.get(split[1]);
                if (Objects.equals(t.getSourceType(), 4)) {
                    isChange = Objects.equals(realValue, sysValueMap.get(t.getRelationField()));
                } else {
                    isChange = Objects.equals(realValue, t.getRelationField());
                }
            }
            if (!isChange) {
                return false;
            }
        }
        return isChange;
    }
    
    /**
     * 时间格式转换
     */
    public static String getTimeFormat(String time) {
        String result;
        switch (time.length()) {
            case 16:
                result = time + ":00";
                break;
            case 19:
                result = time;
                break;
            case 21:
                result = time.substring(0, time.length() - 2);
                break;
            case 10:
                result = time + " 00:00:00";
                break;
            case 8:
                result = "2000-01-01 " + time;
                break;
            case 7:
                result = time + "-01 00:00:00";
                break;
            case 4:
                result = time + "-01-01 00:00:00";
                break;
            default:
                result = "";
                break;
        }
        return result;
    }
}

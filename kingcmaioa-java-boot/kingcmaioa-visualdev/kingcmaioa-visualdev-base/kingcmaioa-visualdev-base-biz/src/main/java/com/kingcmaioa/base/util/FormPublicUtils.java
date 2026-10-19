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

import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.FlowFormConstant;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/**
 * 在线开发公用
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/7/28
 */
@Slf4j
public class FormPublicUtils {
    
    FormPublicUtils() {
    }
    
    /**
     * 递归控件，除子表外控件全部提到同级 取子集，子表不外提
     */
    public static void recursionFieldsExceptChild(List<FieLdsModel> allFields, List<FieLdsModel> fieLdsModelList) {
        for (FieLdsModel fieLdsModel : fieLdsModelList) {
            ConfigModel config = fieLdsModel.getConfig();
            String kingcmaioaKey = config.getKingcmaioaKey();
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(kingcmaioaKey)) {
                allFields.add(fieLdsModel);
            } else {
                if (config.getChildren() != null) {
                    recursionFieldsExceptChild(allFields, config.getChildren());
                } else if (StringUtil.isNotEmpty(kingcmaioaKey)) {
                    allFields.add(fieLdsModel);
                }
            }
        }
    }
    
    /**
     * 转换时间格式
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
    
    //获取时间格式化
    public static long getTimeFormat(String format, Date date) {
        String completionStr = "";
        switch (format) {
            case "yyyy":
                completionStr = "-01-01 00:00:00";
                break;
            case "yyyy-MM":
                completionStr = "-01 00:00:00";
                break;
            case "yyyy-MM-dd":
                completionStr = " 00:00:00";
                break;
            case "yyyy-MM-dd HH":
                completionStr = ":00:00";
                break;
            case "yyyy-MM-dd HH:mm":
                completionStr = ":00";
                break;
            default:
                break;
        }
        String datestr = com.kingcmaioa.util.DateUtil.dateToString(date, format);
        return com.kingcmaioa.util.DateUtil.stringToDate(datestr + completionStr).getTime();
    }
    
    public static String getLastTimeFormat(String time) {
        String result;
        switch (time.length()) {
            case 16:
                result = time + ":00";
                break;
            case 19:
                result = time;
                break;
            case 10:
                result = time + " 23:59:59";
                break;
            case 8:
                result = "2000-01-01 " + time;
                break;
            case 7:
                //获取月份最后一天
                String[] split = time.split("-");
                Calendar cale = Calendar.getInstance();
                //赋值年份
                cale.set(Calendar.YEAR, Integer.parseInt(split[0]));
                //赋值月份
                cale.set(Calendar.MONTH, Integer.parseInt(split[1]) - 1);
                //获取月最大天数
                int lastDay = cale.getActualMaximum(Calendar.DAY_OF_MONTH);
                //设置日历中月份的最大天数
                cale.set(Calendar.DAY_OF_MONTH, lastDay);
                cale.set(Calendar.HOUR_OF_DAY, 23);
                cale.set(Calendar.SECOND, 59);
                cale.set(Calendar.MINUTE, 59);
                result = DateUtil.daFormatHHMMSS(cale.getTime().getTime());
                break;
            case 4:
                result = time + "-12-31 23:59:59";
                break;
            default:
                result = "";
                break;
        }
        return result;
    }
    
    /**
     * 判断时间是否在设置范围内
     */
    public static boolean dateTimeCondition(FieLdsModel swapDataVo, String format, Object value,
            Map<String, Object> data, String kingcmaioaKey) {
        long valueTimeLong;
        //输入值转long
        if (value instanceof String) {
            valueTimeLong = cn.hutool.core.date.DateUtil.parse(String.valueOf(value), format).getTime();
        } else {
            //输入值按格式补充完整
            String timeFormat = getTimeFormat(String.valueOf(value));
            valueTimeLong = DateUtil.stringToDate(timeFormat).getTime();
        }
        boolean timeHasRangeError = false;
        //开始时间判断
        if (Boolean.TRUE.equals(swapDataVo.getConfig().getStartTimeRule())) {
            String startTimeValue = swapDataVo.getConfig().getStartTimeValue();
            String startTimeType = swapDataVo.getConfig().getStartTimeType();
            String startTimeTarget = swapDataVo.getConfig().getStartTimeTarget();
            String startTimeRelationField = swapDataVo.getConfig().getStartRelationField();
            //根据类型获取开始时间戳
            long startTimeLong = getDateTimeLong(data, kingcmaioaKey, startTimeValue, startTimeType, startTimeTarget,
                    startTimeRelationField, format);
            if (startTimeLong != 0 && valueTimeLong < startTimeLong) {
                timeHasRangeError = true;
            }
        }
        //结束时间判断
        if (Boolean.TRUE.equals(swapDataVo.getConfig().getEndTimeRule())) {
            String endTimeValue = swapDataVo.getConfig().getEndTimeValue();
            String endTimeType = swapDataVo.getConfig().getEndTimeType();
            String endTimeTarget = swapDataVo.getConfig().getEndTimeTarget();
            String endTimeRelationField = swapDataVo.getConfig().getEndRelationField();
            //根据类型获取开始时间戳
            long endTimeLong = getDateTimeLong(data, kingcmaioaKey, endTimeValue, endTimeType, endTimeTarget,
                    endTimeRelationField, format);
            if (endTimeLong != 0 && valueTimeLong > endTimeLong) {
                timeHasRangeError = true;
            }
        }
        return timeHasRangeError;
    }
    
    /**
     * 根据类型获取时间戳
     */
    public static long getDateTimeLong(Map<String, Object> data, String kingcmaioaKey, String timeValue, String timeType,
            String timeTarget, String stringimeRelationField, String format) {
        if (StringUtil.isEmpty(timeValue)) {
            timeValue = "0";
        }
        long startTimeLong = 0;
        //当前格式的当前时间戳
        long timestampInMillis = new Date().getTime();
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            String s = sdf.format(new Date());
            timestampInMillis = sdf.parse(s).getTime();
        } catch (ParseException e) {
            log.debug(e.getMessage(), e);
        }
        switch (timeType) {
            //特定时间
            case "1":
                if (KingcmaioaKeyConsts.DATE.equals(kingcmaioaKey)) {
                    startTimeLong = Long.parseLong(timeValue);
                } else {
                    String newDateStr =
                            DateUtil.daFormat(new Date()) + " " + timeValue + (timeValue.length() > 6 ? "" : ":00");
                    startTimeLong = DateUtil.stringToDate(newDateStr).getTime();
                }
                break;
            //表单字段
            case "2":
                startTimeLong = setFormFiled(data, stringimeRelationField, startTimeLong);
                break;
            //填写当前时间
            case "3":
                startTimeLong = timestampInMillis;
                break;
            //当前时间前
            case "4":
                Calendar caledel = Calendar.getInstance();
                caledel.setTimeInMillis(timestampInMillis);
                if (KingcmaioaKeyConsts.DATE.equals(kingcmaioaKey)) {
                    getDate1(timeValue, timeTarget, caledel);
                } else {
                    getTime1(timeValue, timeTarget, caledel);
                }
                startTimeLong = caledel.getTime().getTime();
                break;
            //当前时间后
            case "5":
                Calendar cale = Calendar.getInstance();
                cale.setTimeInMillis(timestampInMillis);
                if (KingcmaioaKeyConsts.DATE.equals(kingcmaioaKey)) {
                    getDate2(timeValue, timeTarget, cale);
                } else {
                    getTime2(timeValue, timeTarget, cale);
                }
                startTimeLong = cale.getTime().getTime();
                break;
            default:
                break;
        }
        return startTimeLong;
    }
    
    private static long setFormFiled(Map<String, Object> data, String stringimeRelationField, long startTimeLong) {
        if (stringimeRelationField != null) {
            String fieldValue = "";
            if (stringimeRelationField.toLowerCase().contains(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX)) {
                String[] split = stringimeRelationField.split("-");
                fieldValue = data.get(split[1]) != null ? data.get(split[1]).toString() : "";
            } else {
                Map<String, Object> mainAndMast =
                        data.get("mainAndMast") != null ? JsonUtil.entityToMap(data.get("mainAndMast")) : data;
                fieldValue = mainAndMast.get(stringimeRelationField) != null ? mainAndMast.get(stringimeRelationField)
                                                                               .toString() : "";
            }
            if (StringUtil.isNotEmpty(fieldValue)) {
                String timeFormat = getTimeFormat(fieldValue);
                startTimeLong = cn.hutool.core.date.DateUtil.parse(timeFormat, "yyyy-MM-dd HH:mm:ss").getTime();
            }
        }
        return startTimeLong;
    }
    
    private static void getDate1(String timeValue, String timeTarget, Calendar caledel) {
        switch (timeTarget) {
            case "1":
                caledel.set(Calendar.YEAR, caledel.get(Calendar.YEAR) - Integer.parseInt(timeValue));
                break;
            case "2":
                caledel.set(Calendar.MONTH, caledel.get(Calendar.MONTH) - Integer.parseInt(timeValue));
                break;
            case "3":
                caledel.set(Calendar.DAY_OF_MONTH, caledel.get(Calendar.DAY_OF_MONTH) - Integer.parseInt(timeValue));
                break;
            default:
                break;
        }
    }
    
    private static void getTime1(String timeValue, String timeTarget, Calendar caledel) {
        switch (timeTarget) {
            case "1":
                caledel.set(Calendar.HOUR_OF_DAY, caledel.get(Calendar.HOUR_OF_DAY) - Integer.parseInt(timeValue));
                break;
            case "2":
                caledel.set(Calendar.MINUTE, caledel.get(Calendar.MINUTE) - Integer.parseInt(timeValue));
                break;
            case "3":
                caledel.set(Calendar.SECOND, caledel.get(Calendar.SECOND) - Integer.parseInt(timeValue));
                break;
            default:
                break;
        }
    }
    
    private static void getDate2(String timeValue, String timeTarget, Calendar cale) {
        switch (timeTarget) {
            case "1":
                cale.set(Calendar.YEAR, cale.get(Calendar.YEAR) + Integer.parseInt(timeValue));
                break;
            case "2":
                cale.set(Calendar.MONTH, cale.get(Calendar.MONTH) + Integer.parseInt(timeValue));
                break;
            case "3":
                cale.set(Calendar.DAY_OF_MONTH, cale.get(Calendar.DAY_OF_MONTH) + Integer.parseInt(timeValue));
                break;
            default:
                break;
        }
    }
    
    private static void getTime2(String timeValue, String timeTarget, Calendar cale) {
        switch (timeTarget) {
            case "1":
                cale.set(Calendar.HOUR_OF_DAY, cale.get(Calendar.HOUR_OF_DAY) + Integer.parseInt(timeValue));
                break;
            case "2":
                cale.set(Calendar.MINUTE, cale.get(Calendar.MINUTE) + Integer.parseInt(timeValue));
                break;
            case "3":
                cale.set(Calendar.SECOND, cale.get(Calendar.SECOND) + Integer.parseInt(timeValue));
                break;
            default:
                break;
        }
    }
    
    /**
     * 字符串转数组
     *
     * @param value 值
     */
    public static Object getDataConversion(Object value) {
        if (value instanceof Integer || value instanceof Long || value instanceof Float || value instanceof Double
                || value instanceof BigDecimal) {
            return value;
        }
        return getDataConversion(null, value, false, "/");
    }
    
    /**
     * 字符串转数组
     *
     * @param redis 转换对象
     * @param value 值
     */
    public static Object getDataConversion(Map<String, Object> redis, Object value, boolean isMultiple,
            String separator) {
        Object dataValue = value;
        boolean iszhuanhuan = redis != null;
        try {
            List<List<Object>> list = (List<List<Object>>) (List<?>) JsonUtil.getJsonToList(String.valueOf(value),
                    List.class);
            dataValue = list;
            if (iszhuanhuan) {
                //一级分隔符
                StringJoiner joiner = new StringJoiner(",");
                for (List<Object> listChild : list) {
                    StringJoiner aa = new StringJoiner(separator);
                    for (Object object : listChild) {
                        String value1 = redis.get(String.valueOf(object)) != null ? String.valueOf(
                                redis.get(String.valueOf(object))) : "";
                        if (StringUtil.isNotEmpty(value1)) {
                            aa.add(value1);
                        }
                    }
                    joiner.add(aa.toString());
                }
                dataValue = joiner.toString();
            }
        } catch (Exception e) {
            try {
                List<String> list = JsonUtil.getJsonToList(String.valueOf(value), String.class);
                dataValue = list;
                if (iszhuanhuan) {
                    if (isMultiple) {
                        separator = ",";
                    }
                    StringJoiner joiner = new StringJoiner(separator);
                    for (Object listChild : list) {
                        String value1 = redis.get(String.valueOf(listChild)) != null ? String.valueOf(
                                redis.get(String.valueOf(listChild))) : "";
                        if (StringUtil.isNotEmpty(value1)) {
                            joiner.add(value1);
                        }
                    }
                    dataValue = joiner.toString();
                }
            } catch (Exception exception) {
                dataValue = String.valueOf(value);
                if (iszhuanhuan) {
                    dataValue =
                            redis.get(String.valueOf(value)) != null ? String.valueOf(redis.get(String.valueOf(value)))
                                    : "";
                }
            }
        }
        return dataValue;
    }
    
    /**
     * 给列表数据添加id
     */
    public static List<Map<String, Object>> addIdToList(List<Map<String, Object>> dataList, String key) {
        return dataList.stream().map(data -> {
            data.put(FlowFormConstant.ID, data.get(key));
            String flwoId = null;
            if (data.get(TableFeildsEnum.FLOWID.getField()) != null) {
                flwoId = String.valueOf(data.get(TableFeildsEnum.FLOWID.getField()));
            }
            if (data.get(TableFeildsEnum.FLOWID.getField().toUpperCase()) != null) {
                flwoId = String.valueOf(data.get(TableFeildsEnum.FLOWID.getField().toUpperCase()));
            }
            data.put(FlowFormConstant.FLOWID, flwoId);
            String flowTaskId = null;
            if (data.get(TableFeildsEnum.FLOWTASKID.getField()) != null) {
                flowTaskId = String.valueOf(data.get(TableFeildsEnum.FLOWTASKID.getField()));
            }
            if (data.get(TableFeildsEnum.FLOWTASKID.getField().toUpperCase()) != null) {
                flowTaskId = String.valueOf(data.get(TableFeildsEnum.FLOWTASKID.getField().toUpperCase()));
            }
            data.put(FlowFormConstant.FLOWTASKID, flowTaskId);
            
            return data;
        }).collect(Collectors.toList());
    }
    
    /**
     * 关联表单获取原字段数据（数据类型也要转换）
     */
    public static void relationGetKingcmaioaId(Map<String, Object> dataMap, String kingcmaioaKey, Object obj, String vModel) {
        String vModelkingcmaioaId = vModel + "_kingcmaioaId";
        switch (kingcmaioaKey) {
            case KingcmaioaKeyConsts.CREATETIME:
            case KingcmaioaKeyConsts.MODIFYTIME:
            case KingcmaioaKeyConsts.DATE:
            case KingcmaioaKeyConsts.DATE_CALCULATE:
                Long dateTime = DateTimeFormatConstant.getDateObjToLong(dataMap.get(vModel));
                dataMap.put(vModelkingcmaioaId, dateTime != null ? dateTime : dataMap.get(vModel));
                break;
            case KingcmaioaKeyConsts.CHILD_TABLE:
                break;
            case KingcmaioaKeyConsts.SWITCH:
            case KingcmaioaKeyConsts.SLIDER:
            case KingcmaioaKeyConsts.RATE:
            case KingcmaioaKeyConsts.CALCULATE:
            case KingcmaioaKeyConsts.NUM_INPUT:
                dataMap.put(vModelkingcmaioaId, ObjectUtil.isNotEmpty(obj) ? new BigDecimal(
                        new BigDecimal(String.valueOf(obj)).stripTrailingZeros().toPlainString())
                        : dataMap.get(vModel));
                break;
            default:
                dataMap.put(vModelkingcmaioaId, obj);
                break;
        }
        if (KingcmaioaKeyConsts.getArraysKey().contains(kingcmaioaKey) && obj != null) {
            String o = String.valueOf(obj);
            try {
                if (o.contains("[")) {
                    List<List<Object>> jsonToList = (List<List<Object>>) (List<?>) JsonUtil.getJsonToList(o,
                            List.class);
                    List<Object> res = new ArrayList<>();
                    for (List<Object> listChild : jsonToList) {
                        List<Object> res2 = new ArrayList<>();
                        for (Object object : listChild) {
                            if (object != null && StringUtil.isNotEmpty(String.valueOf(object))) {
                                res2.add(object);
                            }
                        }
                        res.add(res2);
                    }
                    dataMap.put(vModelkingcmaioaId, res);
                }
            } catch (Exception e) {
                try {
                    if (o.contains("{")) {
                        List<Object> jsonToList = JsonUtil.getJsonToList(o, Object.class);
                        dataMap.put(vModelkingcmaioaId, jsonToList);
                    }
                } catch (Exception exception) {
                    // 尝试转换其他结果, 忽略所有错误
                }
            }
        }
    }
    
    public static List<String> getDataConvtList(Object value) {
        String str = value.toString();
        List<String> result = new ArrayList<>();
        // 去掉首尾的括号
        String cleaned = str.replace("[", "").replace("]", "").replace("\"", "");
        // 按逗号切割
        String[] parts = cleaned.split(",");
        Collections.addAll(result, parts);
        return result;
    }
}


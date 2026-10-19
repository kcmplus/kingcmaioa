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
package com.kingcmaioa.util;

import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class GenUtil {
    
    public static final String NOT_NULL = "notNull";
    
    public static final String BETWEEN = "between";
    
    /**
     * 字段说明
     */
    private String fieldName;
    
    /**
     * 运算符
     */
    private String operator;
    
    /**
     * 逻辑拼接符号
     */
    private String logic;
    
    /**
     * 组件标识
     */
    private String kingcmaioaKey;
    
    /**
     * 字段key
     */
    private String field;
    
    /**
     * 自定义的值
     */
    private String fieldValue;
    
    /**
     * 自定义的值2
     */
    private String fieldValue2;
    
    private List<String> selectIgnore;
    
    /**
     * 数据库类型
     */
    private String dbType;
    
    /**
     * 日期格式
     */
    private String format;
    
    /**
     * 数字精度
     */
    private String precision;
    
    /**
     * @param wrapper wrapper对象
     * @param fieldDb 数据库字段名实际包括前缀
     */
    public QueryWrapper solveValue(QueryWrapper<?> wrapper, String fieldDb) {
        MyType myType = myControl(kingcmaioaKey);
        if ("||".equals(logic)) {
            wrapper.or();
        }
        if (fieldValue == null) {
            fieldValue = "";
        }
        try {
            ArrayList<String> splitKey = new ArrayList<>();
            splitKey.add(KingcmaioaKeyConsts.DATE);
            splitKey.add(KingcmaioaKeyConsts.DATE_CALCULATE);
            splitKey.add(KingcmaioaKeyConsts.TIME);
            splitKey.add(KingcmaioaKeyConsts.NUM_INPUT);
            splitKey.add(KingcmaioaKeyConsts.CREATETIME);
            splitKey.add(KingcmaioaKeyConsts.MODIFYTIME);
            if (splitKey.contains(kingcmaioaKey) && BETWEEN.equals(operator)) {
                List<String> data = JsonUtil.getJsonToList(fieldValue, String.class);
                fieldValue = data.get(0);
                fieldValue2 = data.get(1);
            }
            
            selectIgnore = new ArrayList<>();
            selectIgnore.add(KingcmaioaKeyConsts.ADDRESS);
            selectIgnore.add(KingcmaioaKeyConsts.CASCADER);
            selectIgnore.add(KingcmaioaKeyConsts.CHECKBOX);
            myType.judge(wrapper, fieldDb);
            return wrapper;
        } catch (Exception e) {
            return wrapper;
        }
        
    }
    
    /**
     * 判断控件的所属类型
     *
     * @param kingcmaioaKey 控件标识
     * @return 控件类型
     */
    public MyType myControl(String kingcmaioaKey) {
        MyType myType = null;
        switch (kingcmaioaKey) {
            /* 基础 */
            case KingcmaioaKeyConsts.COM_INPUT:
            case KingcmaioaKeyConsts.TEXTAREA:
            case KingcmaioaKeyConsts.BILLRULE:
            case KingcmaioaKeyConsts.POPUPTABLESELECT:
            case KingcmaioaKeyConsts.RELATIONFORM:
            case KingcmaioaKeyConsts.RELATIONFORM_ATTR:
            case KingcmaioaKeyConsts.POPUPSELECT:
            case KingcmaioaKeyConsts.POPUPSELECT_ATTR:
                myType = new BasicControl();
                break;
            // 数字类型
            case KingcmaioaKeyConsts.CALCULATE:
            case KingcmaioaKeyConsts.NUM_INPUT:
                myType = new NumControl();
                break;
            // 日期类型
            case KingcmaioaKeyConsts.DATE:
            case KingcmaioaKeyConsts.DATE_CALCULATE:
            case KingcmaioaKeyConsts.CREATETIME:
            case KingcmaioaKeyConsts.MODIFYTIME:
                myType = new DateControl();
                break;
            // 时间类型
            case KingcmaioaKeyConsts.TIME:
                myType = new TimeControl();
                break;
            // 下拉类型
            default:
                myType = new SelectControl();
        }
        return myType;
    }
    
    public void getNullWrapper(QueryWrapper<?> wrapper, String fieldDb) {
        if ("||".equals(logic)) {
            wrapper.or(t -> {
                t.isNull(fieldDb);
                t.or().eq(fieldDb, "");
                t.or().eq(fieldDb, "[]");
            });
        } else {
            wrapper.and(t -> {
                t.isNull(fieldDb);
                t.or().eq(fieldDb, "");
                t.or().eq(fieldDb, "[]");
            });
        }
    }
    
    private void getNotNullWrapper(QueryWrapper<?> wrapper, String fieldDb) {
        if ("||".equals(logic)) {
            wrapper.or(t -> {
                t.isNotNull(fieldDb);
                t.ne(fieldDb, "");
                t.ne(fieldDb, "[]");
            });
        } else {
            wrapper.and(t -> {
                t.isNotNull(fieldDb);
                t.ne(fieldDb, "");
                t.ne(fieldDb, "[]");
            });
        }
    }
    
    public List<String> solveListValue(String fieldValue) {
        ArrayList<String> result = new ArrayList<>();
        try {
            List<List> list = JsonUtil.getJsonToList(fieldValue, List.class);
            for (List listSub : list) {
                result.add(JSON.toJSONString(listSub));
                // 组织选择需要取最后每个数组最后一个
                String value = (String) listSub.get(listSub.size() - 1);
                result.add(value);
            }
            
        } catch (Exception e) {
            List<String> list = JsonUtil.getJsonToList(fieldValue, String.class);
            result.add(JSON.toJSONString(list));
            String value = list.get(list.size() - 1);
            result.add(value);
        }
        return result;
    }
    
    abstract static class MyType {
        
        abstract void judge(QueryWrapper<?> wrapper, String fieldDb);
    }
    
    /**
     * 基础类型
     */
    class BasicControl extends MyType {
        
        @Override
        void judge(QueryWrapper<?> wrapper, String fieldDb) {
            switch (operator) {
                case "null":
                    getNullWrapper(wrapper, fieldDb);
                    break;
                case BETWEEN:
                    getNotNullWrapper(wrapper, fieldDb);
                    break;
                case "==":
                    wrapper.eq(fieldDb, fieldValue);
                    break;
                case "<>":
                    wrapper.ne(fieldDb, fieldValue);
                    break;
                case "like":
                    wrapper.like(fieldDb, fieldValue);
                    break;
                case "notLike":
                    wrapper.notLike(fieldDb, fieldValue);
                    break;
                
                default:
                    break;
                
            }
        }
    }
    
    class NumControl extends MyType {
        
        @Override
        void judge(QueryWrapper<?> wrapper, String fieldDb) {
            BigDecimal num1 = new BigDecimal(fieldValue);
            BigDecimal num2 = null;
            if (fieldValue2 != null) {
                num2 = new BigDecimal(fieldValue2);
            }
            // 精度处理
            String fieldPrecisionValue;
            String fieldPrecisionValue2;
            if (StringUtils.isNotBlank(precision)) {
                String zeroNum = "0." + StringUtils.repeat("0", Integer.parseInt(precision));
                DecimalFormat numFormat = new DecimalFormat(zeroNum);
                fieldPrecisionValue = numFormat.format(new BigDecimal(fieldValue));
                num1 = new BigDecimal(fieldPrecisionValue);
                if (fieldValue2 != null) {
                    fieldPrecisionValue2 = numFormat.format(new BigDecimal(fieldValue2));
                    num2 = new BigDecimal(fieldPrecisionValue2);
                }
            }
            
            switch (operator) {
                case "null":
                    getNullWrapper(wrapper, fieldDb);
                    break;
                case NOT_NULL:
                    getNotNullWrapper(wrapper, fieldDb);
                    break;
                case "==":
                    wrapper.eq(fieldDb, num1);
                    break;
                case "<>":
                    wrapper.ne(fieldDb, num1);
                    break;
                case ">":
                    wrapper.gt(fieldDb, num1);
                    
                    break;
                case "<":
                    wrapper.lt(fieldDb, num1);
                    break;
                case ">=":
                    wrapper.ge(fieldDb, num1);
                    break;
                case "<=":
                    wrapper.le(fieldDb, num1);
                    break;
                case BETWEEN:
                    wrapper.between(fieldDb, num1, num2);
                    break;
                
                default:
                    break;
            }
        }
    }
    
    class DateControl extends MyType {
        
        @Override
        void judge(QueryWrapper<?> wrapper, String fieldDb) {
            
            Long time = null;
            Long time2 = null;
            Date date = new Date();
            Date date2 = new Date();
            if (StringUtils.isNoneBlank(fieldValue)) {
                time = Long.valueOf(fieldValue);
                date = new Date(time);
            }
            if (StringUtils.isNoneBlank(fieldValue2)) {
                time2 = Long.valueOf(fieldValue2);
                // 日期类型的要加上当天的23:59:59
                if (KingcmaioaKeyConsts.DATE.equals(kingcmaioaKey) || KingcmaioaKeyConsts.DATE_CALCULATE.equals(kingcmaioaKey)) {
                    date2 = new Date(time2 + 60 * 60 * 24 * 1000 - 1000);
                } else {
                    date2 = new Date(time2);
                }
                
            }
            
            switch (operator) {
                case "null":
                    getNullWrapper(wrapper, fieldDb);
                    break;
                case NOT_NULL:
                    getNotNullWrapper(wrapper, fieldDb);
                    break;
                case "==":
                    if ((KingcmaioaKeyConsts.DATE.equals(kingcmaioaKey) || KingcmaioaKeyConsts.DATE_CALCULATE.equals(kingcmaioaKey))
                            && null != time) {
                        wrapper.between(fieldDb, date, new Date(time + 60 * 60 * 24 * 1000));
                    } else {
                        wrapper.eq(fieldDb, date);
                    }
                    
                    break;
                case "<>":
                    wrapper.ne(fieldDb, date);
                    break;
                case ">":
                    wrapper.gt(fieldDb, date);
                    break;
                case "<":
                    wrapper.lt(fieldDb, date);
                    break;
                case ">=":
                    wrapper.ge(fieldDb, date);
                    break;
                case "<=":
                    wrapper.le(fieldDb, date);
                    break;
                case BETWEEN:
                    wrapper.between(fieldDb, date, date2);
                    break;
                
                default:
                    break;
            }
        }
        
    }
    
    class TimeControl extends MyType {
        
        @Override
        void judge(QueryWrapper<?> wrapper, String fieldDb) {
            switch (operator) {
                case "null":
                    getNullWrapper(wrapper, fieldDb);
                    
                    break;
                case NOT_NULL:
                    getNotNullWrapper(wrapper, fieldDb);
                    break;
                case "==":
                    wrapper.eq(fieldDb, fieldValue);
                    break;
                case "<>":
                    wrapper.ne(fieldDb, fieldValue);
                    break;
                case ">":
                    wrapper.gt(fieldDb, fieldValue);
                    break;
                case "<":
                    wrapper.lt(fieldDb, fieldValue);
                    break;
                case ">=":
                    wrapper.ge(fieldDb, fieldValue);
                    break;
                case "<=":
                    wrapper.le(fieldDb, fieldValue);
                    break;
                case BETWEEN:
                    wrapper.between(fieldDb, fieldValue, fieldValue2);
                    break;
                
                default:
                    break;
            }
        }
    }
    
    /**
     * 下拉控件类型
     */
    class SelectControl extends MyType {
        
        @Override
        void judge(QueryWrapper<?> wrapper, String fieldDb) {
            List<String> list = solveListValue(fieldValue);
            if (StringUtils.isNoneBlank(fieldValue) && fieldValue.charAt(0) == '[' && !selectIgnore.contains(kingcmaioaKey)) {
                list = JSONUtil.toList(fieldValue, String.class);
            }
            if (selectIgnore.contains(kingcmaioaKey) && StringUtils.isBlank(fieldValue)) {
                fieldValue = "[]";
            }
            
            switch (operator) {
                case "null":
                    getNullWrapper(wrapper, fieldDb);
                    
                    break;
                case BETWEEN:
                    getNotNullWrapper(wrapper, fieldDb);
                    break;
                case "==":
                    wrapper.eq(fieldDb, fieldValue);
                    break;
                case "<>":
                    wrapper.ne(fieldDb, fieldValue);
                    break;
                case "like":
                    wrapper.like(fieldDb, fieldValue);
                    break;
                case "notLike":
                    wrapper.notLike(fieldDb, fieldValue);
                    break;
                case "in":
                    if (!list.isEmpty()) {
                        List<String> finalList = list;
                        if ("||".equals(logic)) {
                            wrapper.or(t -> {
                                if (!finalList.isEmpty()) {
                                    for (int i = 0; i < finalList.size(); i++) {
                                        String value = finalList.get(i);
                                        if (i == 0) {
                                            t.like(fieldDb, value);
                                        } else {
                                            t.or().like(fieldDb, value);
                                        }
                                    }
                                }
                            });
                        } else {
                            wrapper.and(t -> {
                                if (!finalList.isEmpty()) {
                                    for (int i = 0; i < finalList.size(); i++) {
                                        String value = finalList.get(i);
                                        if (i == 0) {
                                            t.like(fieldDb, value);
                                        } else {
                                            t.or().like(fieldDb, value);
                                        }
                                    }
                                }
                            });
                        }
                        if (KingcmaioaKeyConsts.CASCADER.equals(kingcmaioaKey) || KingcmaioaKeyConsts.ADDRESS.equals(kingcmaioaKey)) {
                            getNotNullWrapper(wrapper, fieldDb);
                        }
                        
                    }
                    break;
                case "notIn":
                    if (!list.isEmpty()) {
                        List<String> finalList1 = list;
                        if ("||".equals(logic)) {
                            wrapper.or(t -> {
                                if (!finalList1.isEmpty()) {
                                    for (String value : finalList1) {
                                        t.notLike(fieldDb, value);
                                    }
                                }
                            });
                        } else {
                            wrapper.and(t -> {
                                if (!finalList1.isEmpty()) {
                                    for (String value : finalList1) {
                                        t.notLike(fieldDb, value);
                                        
                                    }
                                }
                            });
                        }
                        if (KingcmaioaKeyConsts.CASCADER.equals(kingcmaioaKey) || KingcmaioaKeyConsts.ADDRESS.equals(kingcmaioaKey)) {
                            getNotNullWrapper(wrapper, fieldDb);
                        }
                        
                    }
                    break;
                default:
                    break;
            }
        }
    }
}

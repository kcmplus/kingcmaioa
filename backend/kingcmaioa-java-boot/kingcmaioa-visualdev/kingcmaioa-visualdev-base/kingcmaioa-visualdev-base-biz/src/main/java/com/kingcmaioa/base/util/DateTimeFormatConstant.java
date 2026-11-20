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

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.util.DateUtil;
import oracle.sql.TIMESTAMP;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;

/**
 * 时间格式 常量
 */
public class DateTimeFormatConstant {
    
    public static final String YEAR = "yyyy";
    
    public static final String YEAR_MONTH = "yyyy-MM";
    
    public static final String YEAR_MONTH_DATE = "yyyy-MM-dd";
    
    public static final String YEAR_MONTH_DHM = "yyyy-MM-dd HH:mm";
    
    public static final String YEAR_MONTH_DHMS = "yyyy-MM-dd HH:mm:ss";
    
    public static final String HOUR_MINUTE = "HH:mm";
    
    public static final String HOUR_MINUTE_SECOND = "HH:mm:ss";
    
    private static final Logger log = LoggerFactory.getLogger(DateTimeFormatConstant.class);
    
    DateTimeFormatConstant() {
    }
    
    /**
     * 时间格式忽略大小写
     *
     * @return 返回固定格式
     */
    public static String getFormat(String otherFormat) {
        if (YEAR.equalsIgnoreCase(otherFormat)) {
            return YEAR;
        }
        if (YEAR_MONTH.equalsIgnoreCase(otherFormat)) {
            return YEAR_MONTH;
        }
        if (YEAR_MONTH_DATE.equalsIgnoreCase(otherFormat)) {
            return YEAR_MONTH_DATE;
        }
        if (YEAR_MONTH_DHM.equalsIgnoreCase(otherFormat)) {
            return YEAR_MONTH_DHM;
        }
        if (YEAR_MONTH_DHMS.equalsIgnoreCase(otherFormat)) {
            return YEAR_MONTH_DHMS;
        }
        if (HOUR_MINUTE.equalsIgnoreCase(otherFormat)) {
            return HOUR_MINUTE;
        }
        if (HOUR_MINUTE_SECOND.equalsIgnoreCase(otherFormat)) {
            return HOUR_MINUTE_SECOND;
        }
        return otherFormat;
    }
    
    /**
     * 数据库查询时间字段-转换成long 不同数据库查询结果的对象不同
     *
     * @return long
     */
    public static Long getDateObjToLong(Object dateObj) {
        LocalDateTime dateTime = null;
        if (ObjectUtil.isNotEmpty(dateObj)) {
            if (dateObj instanceof LocalDateTime) {
                dateTime = (LocalDateTime) dateObj;
            } else if (dateObj instanceof Timestamp) {
                dateTime = ((Timestamp) dateObj).toLocalDateTime();
            } else if (dateObj instanceof Long) {
                dateTime = LocalDateTimeUtil.of(new Date(Long.parseLong(dateObj.toString())));
            } else {
                dateTime = LocalDateTimeUtil.of(cn.hutool.core.date.DateUtil.parse(dateObj.toString()));
            }
        }
        return dateTime != null ? DateUtil.localDateTime2Millis(dateTime) : null;
    }
    
    /**
     * 数据库查询时间字段-转换成long 不同数据库查询结果的对象不同
     *
     * @return long
     */
    public static Map<String, Object> setDateObjToLong(Map<String, Object> map) {
        for (Map.Entry<String, Object> item : map.entrySet()) {
            Object dateObj = item.getValue();
            if (ObjectUtil.isNotEmpty(dateObj)) {
                LocalDateTime dateTime = null;
                try {
                    if (dateObj instanceof LocalDateTime) {
                        dateTime = (LocalDateTime) dateObj;
                    }
                    if (dateObj instanceof Timestamp) {
                        dateTime = ((Timestamp) dateObj).toLocalDateTime();
                    }
                    if (dateObj instanceof TIMESTAMP) {
                        dateTime = ((TIMESTAMP) dateObj).toLocalDateTime();
                    }
                } catch (Exception e) {
                    log.debug(e.getMessage());
                }
                if (dateTime != null) {
                    item.setValue(DateUtil.localDateTime2Millis(dateTime));
                }
            }
        }
        return map;
    }
}

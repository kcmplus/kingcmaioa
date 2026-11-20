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
package com.kingcmaioa.base.model.enums;

import com.alibaba.fastjson2.JSON;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.extern.slf4j.Slf4j;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 数据接口的数据类型枚举
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/30 11:10:00
 */
@Slf4j
public enum DataItfTypeEnum {
    
    VARCHAR("varchar", "字符串"),
    
    INT("int", "整型"),
    
    DATETIME("datetime", "日期时间"),
    
    DECIMAL("decimal", "浮点"),
    
    OBJECT("object", "对象"),
    
    LIST("list", "数组");
    
    private final String code;
    
    private final String name;
    
    DataItfTypeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }
    
    /**
     * 根据编码获取枚举
     *
     * @param code 编码
     */
    public static DataItfTypeEnum get(String code) {
        for (DataItfTypeEnum status : DataItfTypeEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return VARCHAR;
    }
    
    /**
     * 根据数据库基准类型获取接口参数类型
     *
     * @param code
     * @return
     */
    public static DataItfTypeEnum getByDbDataType(String code) {
        switch (code) {
            case "int":
            case "int2":
            case "int4":
            case "long":
                return INT;
            case "datetime":
                return DATETIME;
            case "float":
            case "decimal":
                return DECIMAL;
            default:
                return VARCHAR;
        }
    }
    
    public String getCode() {
        return code;
    }
    
    public String getName() {
        return name;
    }
    
    /**
     * 入参转换 及类型判断
     *
     * @param map 参数
     * @param key key
     */
    public boolean checkParam(Map<String, Object> map, String key, boolean isApi) {
        Object value = map.get(key);
        String valueStr = String.valueOf(value);
        if (StringUtil.isEmpty(valueStr)) {
            map.put(key, null);
            return true;
        }
        if (LIST.getCode().equals(code)) {
            if (value instanceof List) {
                return true;
            } else {
                try {
                    map.put(key, JsonUtil.getJsonToJsonArray(valueStr));
                    return true;
                } catch (Exception e) {
                    log.debug(e.getMessage());
                }
            }
        } else if (OBJECT.getCode().equals(code)) {
            try {
                map.put(key, JSON.parse(valueStr));
                return true;
            } catch (Exception e) {
                log.debug(e.getMessage());
            }
        } else if (INT.getCode().equals(code)) {
            try {
                map.put(key, Integer.parseInt(valueStr));
                return true;
            } catch (Exception e) {
                log.debug(e.getMessage());
            }
        } else if (DATETIME.getCode().equals(code)) {
            try {
                if (isApi) {
                    map.put(key, Long.valueOf(valueStr));
                } else {
                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    map.put(key, DateUtil.dateFormat(formatter.parse(valueStr)));
                }
                return true;
            } catch (Exception e) {
                try {
                    map.put(key, DateUtil.dateFormat(new Date(Long.valueOf(valueStr))));
                    return true;
                } catch (Exception ex) {
                    log.debug(e.getMessage());
                }
            }
        } else if (DECIMAL.getCode().equals(code)) {
            try {
                map.put(key, Double.valueOf(valueStr));
                return true;
            } catch (Exception e) {
                log.debug(e.getMessage());
            }
        } else if (VARCHAR.getCode().equals(code)) {
            if (!(value instanceof String)) {
                map.put(key, valueStr);
            }
            return true;
        }
        return false;
    }
}

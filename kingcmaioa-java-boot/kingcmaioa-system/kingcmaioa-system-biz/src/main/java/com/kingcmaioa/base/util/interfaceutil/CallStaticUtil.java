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
package com.kingcmaioa.base.util.interfaceutil;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lombok.extern.slf4j.Slf4j;

/**
 * 静态数据调用方法
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/31 9:38:03
 */
@Slf4j
public class CallStaticUtil {
    
    CallStaticUtil() {
    }
    
    /**
     * 根据返回类型转换JSON字符串
     *
     * @param jsonStr JSON字符串（可以是对象或数组）
     * @return 转换后的JSON字符串
     */
    public static Object callStaticData(String jsonStr) {
        if (jsonStr == null || jsonStr.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON字符串不能为空");
        }
        try {
            if (jsonStr.startsWith("[")) {
                JSONObject resObj = new JSONObject();
                JSONArray resArr = new JSONArray();
                // 输入是数组
                JSONArray jsonArray = JSON.parseArray(jsonStr);
                resArr.addAll(jsonArray);
                resObj.put("list", resArr);
                return resObj;
            } else if (jsonStr.startsWith("{")) {
                return JSON.parseObject(jsonStr);
            } else {
                return jsonStr;
            }
        } catch (Exception e) {
            log.debug("静态数据转换错误：{}", e.getMessage());
        }
        return null;
    }
}

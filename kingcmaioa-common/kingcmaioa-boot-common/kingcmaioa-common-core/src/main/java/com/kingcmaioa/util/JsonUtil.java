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

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.TypeReference;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;

import java.util.List;
import java.util.Map;

/**
 * JSON转换工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-09-26 上午9:18
 */
public class JsonUtil {
    
    private JsonUtil() {
    }
    
    /**
     * list转成JSONField
     *
     * @param lists
     * @return
     */
    public static <T> List<T> listToJsonField(List<T> lists) {
        //空的也显示
        String jsonStr = JSON.toJSONString(lists, JSONWriter.Feature.WriteMapNullValue);
        //空的不显示
        return JSON.parseObject(jsonStr, List.class);
    }
    
    /**
     * 对象转成Map
     *
     * @param object
     * @return
     */
    public static Map<String, Object> entityToMap(Object object) {
        String jsonStr = JSON.toJSONString(object);
        return JSON.parseObject(jsonStr, new TypeReference<Map<String, Object>>() {
        });
    }
    
    /**
     * 对象转成Map
     *
     * @param object
     * @return
     */
    public static Map<String, Object> entityToMapNull(Object object) {
        String jsonStr = JSON.toJSONString(object, JSONWriter.Feature.WriteMapNullValue);
        return JSON.parseObject(jsonStr, new TypeReference<Map<String, Object>>() {
        });
    }
    
    public static Map<String, String> entityToMaps(Object object) {
        String jsonStr = JSON.toJSONString(object);
        return JSON.parseObject(jsonStr, new TypeReference<Map<String, String>>() {
        });
    }
    
    /**
     * String转成Map
     *
     * @param object
     * @return
     */
    public static Map<String, Object> stringToMap(String object) {
        return JSON.parseObject(object, new TypeReference<Map<String, Object>>() {
        });
    }
    
    /**
     * 功能描述：把JSON数据转换成指定的java对象
     *
     * @param jsonData JSON数据
     * @param clazz    指定的java对象
     * @return 指定的java对象
     */
    public static <T> T getJsonToBean(String jsonData, Class<T> clazz) {
        return JSON.parseObject(jsonData, clazz);
    }
    
    /**
     * 功能描述：把JSON数据转换成JSONArray数据
     *
     * @param json
     * @return
     */
    public static JSONArray getJsonToJsonArray(String json) {
        return JSON.parseArray(json);
    }
    
    /**
     * 功能描述：把List数据转换成JSONArray数据
     *
     * @param list
     * @param <T>
     * @return
     */
    public static <T> JSONArray getListToJsonArray(List<T> list) {
        return JSON.parseArray(JsonUtil.getObjectToString(list));
    }
    
    /**
     * 功能描述：把java对象转换成JSON数据
     *
     * @param object java对象
     * @return JSON数据
     */
    public static String getObjectToString(Object object) {
        return JSON.toJSONString(object, JSONWriter.Feature.WriteMapNullValue);
    }
    
    /**
     * 功能描述：把java对象转换成JSON数据
     *
     * @param object java对象
     * @return JSON数据
     */
    public static String getObjectToStringAsDate(Object object) {
        return JSON.toJSONString(object, "yyy-MM-dd HH:mm:ss");
    }
    
    /**
     * 功能描述：把java对象转换成JSON数据,时间格式化
     *
     * @param object java对象
     * @return JSON数据
     */
    public static String getObjectToStringDateFormat(Object object, String dateFormat) {
        return JSON.toJSONString(object, dateFormat, JSONWriter.Feature.WriteMapNullValue);
    }
    
    /**
     * 功能描述：把JSON数据转换成指定的java对象
     *
     * @param dto   dto对象
     * @param clazz 指定的java对象
     * @return 指定的java对象
     */
    public static <T> T getJsonToBeanEx(Object dto, Class<T> clazz) throws DataException {
        if (dto == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        return JSON.parseObject(getObjectToString(dto), clazz);
    }
    
    /**
     * 功能描述：把JSON数据转换成指定的java对象列表
     *
     * @param jsonData JSON数据
     * @param clazz    指定的java对象
     * @return List<T>
     */
    public static <T> List<T> getJsonToList(String jsonData, Class<T> clazz) {
        return JSON.parseArray(jsonData, clazz);
    }
    
    /**
     * 功能描述：把JSON数据转换成较为复杂的List<Map<String, Object>>
     *
     * @param jsonData JSON数据
     * @return List<Map < String, Object>>
     */
    public static List<Map<String, Object>> getJsonToListMap(String jsonData) {
        return JSON.parseObject(jsonData, new TypeReference<List<Map<String, Object>>>() {
        });
    }
    
    /**
     * 功能描述：把JSONArray数据转换成较为复杂的List<Map<String, Object>>
     *
     * @param jsonArray JSONArray数据
     * @return List<Map < String, Object>>
     */
    public static List<Map<String, Object>> getJsonToList(JSONArray jsonArray) {
        return JSON.parseObject(JSON.toJSONString(jsonArray), new TypeReference<List<Map<String, Object>>>() {
        });
    }
    
    /**
     * 功能描述：把JSON数据转换成指定的java对象
     *
     * @param dto   dto对象
     * @param clazz 指定的java对象
     * @return 指定的java对象
     */
    public static <T> T getJsonToBean(Object dto, Class<T> clazz) {
        return JSON.parseObject(getObjectToString(dto), clazz);
    }
    
    /**
     * 功能描述：把JSON数据转换成指定的java对象列表
     *
     * @param dto   dto对象
     * @param clazz 指定的java对象
     * @return List<T>
     */
    public static <T> List<T> getJsonToList(Object dto, Class<T> clazz) {
        return JSON.parseArray(getObjectToString(dto), clazz);
    }
    
}

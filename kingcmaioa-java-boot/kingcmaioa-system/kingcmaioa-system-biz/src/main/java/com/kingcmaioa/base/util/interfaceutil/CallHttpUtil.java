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

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.StringPool;
import com.kingcmaioa.base.entity.DataInterfaceVariateEntity;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.model.datainterface.ApiDateModel;
import com.kingcmaioa.base.model.datainterface.DataConfigJsonModel;
import com.kingcmaioa.base.model.datainterface.HeadModel;
import com.kingcmaioa.base.model.dataset.fieldmodel.FieldJsonModel;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.DataInterfaceVarConst;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.wxutil.HttpUtil;
import lombok.extern.slf4j.Slf4j;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 数据接口调用http
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/24 10:55:45
 */
@Slf4j
public class CallHttpUtil {
    
    CallHttpUtil() {
    }
    
    /**
     * 调用api接口
     *
     * @param configStr http配置字符串
     * @param map       参数map
     */
    public static Object callHttp(String configStr, Map<String, Object> map) {
        Object result;
        try {
            Map<String, Object> mapData = new HashMap<>(map);
            //配置
            DataConfigJsonModel config = JsonUtil.getJsonToBean(configStr, DataConfigJsonModel.class);
            ApiDateModel apiDateModel = config.getApiData();
            // 请求路径
            StringBuilder path = new StringBuilder(replaceUrlShowName(apiDateModel.getUrl(), map));
            // 替换url上的回显参数
            // 请求路径参数
            String pathParam = assembleQurey(apiDateModel.getQuery(), mapData);
            // 请求方法
            String requestMethod = apiDateModel.getMethod() == 1 ? KeyConst.GET : KeyConst.POST;
            // 请求头参数
            String headerJson = assembleHeader(apiDateModel.getHeader(), mapData);
            // 请求body类型
            String bodyType = String.valueOf(apiDateModel.getBodyType());
            // body参数
            String body = apiDateModel.getMethod() == 1 ? "" : assembleBody(apiDateModel.getBody(), bodyType, mapData);
            // token参数
            String token = UserProvider.getUser().getToken();
            // 判断是否内部接口
            if (StringUtil.isNotEmpty(path.toString()) && path.toString().startsWith("/")) {
                path.insert(0, InterfacePramUtil.getApiDomain());
            } else {
                token = null;
            }
            // 判断是否为http或https
            if (!path.toString().startsWith("http")) {
                throw new DataException(MsgCode.SYS121.get());
            }
            if (StringUtil.isNotEmpty(pathParam)) {
                path.append("?");
                path.append(pathParam);
            }
            String resStr = HttpUtil.resString(path.toString(), requestMethod, body, token, headerJson, bodyType);
            if (StringUtil.isNotEmpty(resStr) && resStr.startsWith("[") && resStr.endsWith("]")) {
                result = JSON.parseArray(resStr);
            } else {
                result = JSON.parseObject(resStr);
            }
            return result;
        } catch (Exception e) {
            log.error("接口请求异常：{}", e.getMessage(), e);
            throw new DataException("接口请求异常：" + e.getMessage());
        }
    }
    
    /**
     * 替换路径回显参数
     *
     * @param url 接口路径
     * @param map 参数map
     */
    private static String replaceUrlShowName(String url, Map<String, Object> map) {
        if (StringUtil.isNotEmpty(url)) {
            String showKey = DataInterfaceVarConst.SHOWKEY.replace("@", "");
            String showValue = DataInterfaceVarConst.SHOWVALUE.replace("@", "");
            String showAll = DataInterfaceVarConst.SHOWALL.replace("@", "");
            Object showKeyV = map.get(DataInterfaceVarConst.SHOWKEY);
            Object showValueV = map.get(DataInterfaceVarConst.SHOWVALUE);
            Object showAllV = map.get(DataInterfaceVarConst.SHOWALL);
            // 替换url上的回显参数
            if (url.contains(showKey)) {
                try {
                    url = url.replace("{" + showKey + "}",
                            showKeyV != null ? URLEncoder.encode(String.valueOf(showKeyV),
                                    GlobalConst.DEFAULT_CHARSET_STR) : "");
                } catch (UnsupportedEncodingException e) {
                    throw new DataException(e.getMessage());
                }
            }
            if (url.contains(showValue)) {
                try {
                    url = url.replace("{" + showValue + "}",
                            showValueV != null ? URLEncoder.encode(String.valueOf(showValueV),
                                    GlobalConst.DEFAULT_CHARSET_STR) : "");
                } catch (UnsupportedEncodingException e) {
                    throw new DataException(e.getMessage());
                }
            }
            if (url.contains(showAll)) {
                try {
                    url = url.replace("{" + showAll + "}",
                            showAllV != null ? URLEncoder.encode(String.valueOf(showAllV),
                                    GlobalConst.DEFAULT_CHARSET_STR) : "");
                } catch (UnsupportedEncodingException e) {
                    throw new DataException(e.getMessage());
                }
            }
        }
        return url;
    }
    
    /**
     * @param query 查询参数
     * @param map   参数map
     */
    private static String assembleQurey(List<HeadModel> query, Map<String, Object> map) {
        //参数值替换
        List<HeadModel> result = replaceParamList(query, map);
        //参数json组装
        return assembleUrlEncoded(result);
    }
    
    /**
     * @param header 请求头数组
     * @param map    参数map
     */
    private static String assembleHeader(List<HeadModel> header, Map<String, Object> map) {
        //参数值替换
        List<HeadModel> result = replaceParamList(header, map);
        //参数json组装
        return assembleJsonStr(result);
    }
    
    /**
     * @param body     body参数
     * @param bodyType body类型：0none，1form-data，2x-www-form-urlencoded,3json,4xml
     * @param map      参数map
     */
    public static String assembleBody(String body, String bodyType, Map<String, Object> map) {
        if (body == null || "5".equals(bodyType)) {
            return null;
        }
        //参数值替换
        List<HeadModel> bodyJson = new ArrayList<>();
        if (Arrays.asList("1", "2").contains(bodyType)) {
            bodyJson = replaceParamList(JsonUtil.getJsonToList(body, HeadModel.class), map);
        } else {
            body = replaceParamStr(body, map);
        }
        //参数对象组装
        if ("1".equals(bodyType)) {
            // form-data
            return assembleJsonStr(bodyJson);
        } else if ("2".equals(bodyType)) {
            // x-www-form-urlencoded
            return assembleUrlEncoded(bodyJson);
        }
        return body;
    }
    
    /**
     * 替换bodystr内的变量值
     *
     * @param body 请求body
     * @param map  参数map
     */
    private static String replaceParamStr(String body, Map<String, Object> map) {
        // 优先替换变量
        Pattern compile = Pattern.compile(InterfacePramUtil.REX_VAR_PARAM_FULL);
        Matcher matcher = compile.matcher(body);
        StringBuffer result = new StringBuffer();
        while (matcher.find()) {
            // 得到参数
            String key = matcher.group(1);
            DataInterfaceVariateEntity variateEntity = InterfacePramUtil.getVariateByFullCode(key);
            if (variateEntity != null) {
                matcher.appendReplacement(result, variateEntity.getValue());
            }
        }
        matcher.appendTail(result);
        body = result.toString();
        Pattern compile1 = Pattern.compile(InterfacePramUtil.REX_IN_PARAM);
        Matcher matcher1 = compile1.matcher(body);
        StringBuffer result2 = new StringBuffer();
        while (matcher1.find()) {
            // 得到参数
            String group = matcher1.group(1);
            String resValue = "";
            if (map != null) {
                Object value = map.get(group);
                if (value != null) {
                    resValue = value instanceof String ? (String) value : JsonUtil.getObjectToString(value);
                }
            }
            matcher1.appendReplacement(result2, resValue);
        }
        matcher1.appendTail(result2);
        log.debug("body参数替换：{}", result2);
        return result2.toString();
    }
    
    /**
     * 替换list内的变量值：来源:1接口参数（服务入场），2变量（服务出参），3自定义，4分页参数，5回显参数
     *
     * @param bodyJson body对象
     * @param map      参数
     */
    private static List<HeadModel> replaceParamList(List<HeadModel> bodyJson, Map<String, Object> map) {
        List<HeadModel> result = new ArrayList<>();
        if (!bodyJson.isEmpty()) {
            for (HeadModel item : bodyJson) {
                HeadModel headModel = BeanUtil.copyProperties(item, HeadModel.class);
                if ("1".equals(headModel.getSource())) {
                    if (map != null) {
                        Object value = map.get(headModel.getDefaultValue());
                        headModel.setDefaultValue(Objects.isNull(value) ? null : value);
                    }
                } else if ("4".equals(headModel.getSource()) || "5".equals(headModel.getSource())) {
                    if (map != null && headModel.getDefaultValue() != null) {
                        String showName = headModel.getDefaultValue().toString();
                        if (showName.startsWith("@")) {
                            showName = showName.substring(1);
                        }
                        Object value = map.get("@" + showName);
                        headModel.setDefaultValue(Objects.isNull(value) ? null : value);
                    }
                } else if ("2".equals(headModel.getSource())) {
                    DataInterfaceVariateEntity variateEntity = InterfacePramUtil.getVariateById(
                            headModel.getDefaultValue().toString());
                    if (variateEntity != null) {
                        headModel.setDefaultValue(variateEntity.getValue());
                    }
                }
                result.add(headModel);
            }
        }
        return result;
    }
    
    /**
     * 组装json字符串
     *
     * @param list 请求头对象数组
     */
    private static String assembleJsonStr(List<HeadModel> list) {
        JSONObject itemObj = new JSONObject();
        list.forEach(t -> itemObj.put(t.getField(), t.getDefaultValue()));
        return itemObj.toJSONString();
    }
    
    /**
     * 组装参数UrlEncoded
     *
     * @return String 返回字符串:username=张三&password=123456&age=25
     */
    private static String assembleUrlEncoded(List<HeadModel> list) {
        try {
            if (!list.isEmpty()) {
                StringJoiner sj = new StringJoiner("&");
                for (HeadModel headModel : list) {
                    String value = Objects.isNull(headModel.getDefaultValue()) ? ""
                            : String.valueOf(headModel.getDefaultValue());
                    String sb =
                            URLEncoder.encode(headModel.getField(), StringPool.UTF_8) + "=" + URLEncoder.encode(value,
                                    StringPool.UTF_8);
                    sj.add(sb);
                }
                return sj.toString();
            }
        } catch (Exception e) {
            log.debug(e.getMessage());
        }
        return "";
    }
    
    /**
     * 根据配置获取映射结果
     *
     * @param obj    api请求结果
     * @param entity 数据集信息
     * @return 返回映射结果
     */
    public static Object getMappingData(Object obj, DataSetEntity entity, PaginationVO page) {
        try {
            if (entity.getReturnType() == null || obj instanceof List) {
                return obj;
            }
            JSONObject res = (JSONObject) obj;
            FieldJsonModel fieldJsonModel = JsonUtil.getJsonToBean(entity.getFieldJson(), FieldJsonModel.class);
            Object dataRes;
            int total = 0;
            //取数据
            if (fieldJsonModel != null && StringUtil.isNotEmpty(fieldJsonModel.getDataKey())) {
                dataRes = getValueByPath(res, fieldJsonModel.getDataKey());
            } else {
                dataRes = res;
                // 系统内接口，data强取，没有直接返回
                if (isInternal(res)) {
                    dataRes = res.get(KeyConst.DATA);
                }
            }
            //取总数
            if (fieldJsonModel != null && StringUtil.isNotEmpty(fieldJsonModel.getTotalKey())) {
                Object valueByPath = getValueByPath(res, fieldJsonModel.getTotalKey());
                if (valueByPath != null) {
                    total = Integer.parseInt(valueByPath.toString());
                }
            }
            if (Objects.equals(entity.getReturnType(), 1)) {
                JSONObject result = new JSONObject();
                result.put(KeyConst.LIST, dataRes);
                if (Objects.equals(entity.getHasPage(), 1)) {
                    page.setTotal(total);
                    result.put(KeyConst.PAGINATION, page);
                }
                return result;
            } else {
                return dataRes;
            }
        } catch (Exception e) {
            log.debug("api数据接口-返回结果字段配置异常：{}", e.getMessage(), e);
            throw new DataException("api数据接口-返回结果字段配置异常");
        }
    }
    
    /**
     * 根据索引获取json里的数据
     *
     * @param jsonObject json
     * @param path       索引
     */
    public static Object getValueByPath(JSONObject jsonObject, String path) {
        String[] keys = path.split(",");
        Object current = jsonObject;
        for (String key : keys) {
            if (current == null) {
                return null;
            }
            // 普通 key
            if (current instanceof JSONObject) {
                current = ((JSONObject) current).get(key);
            } else {
                // 当前不是对象，无法用 key 访问
                return null;
            }
        }
        return current;
    }
    
    /**
     * 判断是不是内部接口
     */
    private static boolean isInternal(JSONObject jsonObject) {
        return jsonObject != null && jsonObject.size() >= 2 && jsonObject.get(KeyConst.CODE) != null
                && jsonObject.get(KeyConst.MSG) != null;
    }
    
}

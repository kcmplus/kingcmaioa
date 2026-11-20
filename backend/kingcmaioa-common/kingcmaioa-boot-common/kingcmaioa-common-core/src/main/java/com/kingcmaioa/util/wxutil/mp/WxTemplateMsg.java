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
package com.kingcmaioa.util.wxutil.mp;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

@Data
public class WxTemplateMsg {
    
    /**
     * 接收者openId
     */
    private String touser;
    
    /**
     * 模板ID（微信接口字段名为 template_id）
     */
    @JSONField(name = "template_id")
    private String templateId;
    
    /**
     * 模板跳转链接
     */
    private String url;
    
    /**
     * 跳转app
     */
    private JSONObject miniprogram;
    
    // "miniprogram":{ 未加入
    // "appid":"xiaochengxuappid12345",
    // "pagepath":"index?foo=bar"
    // },
    
    /**
     * data数据
     */
    private TreeMap<String, Map<String, String>> data = new TreeMap<>();
    
    /**
     * 参数
     *
     * @param value 值
     * @param color 颜色 可不填
     * @return params
     */
    public static Map<String, String> item(String value, String color) {
        Map<String, String> params = new LinkedHashMap<>();
        params.put("value", value);
        params.put("color", color);
        return params;
    }
    
    public static JSONObject miniprogramData(String appid, String pagepath) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("appid", appid);
        jsonObject.put("pagepath", pagepath);
        return jsonObject;
    }
}

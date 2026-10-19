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
package com.kingcmaioa.model.generater;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Data
public class GenerParamConst implements Serializable {
    
    /**
     * 数据库连接
     */
    private String dbLinkId = "0";
    
    /**
     * 列表类型
     */
    private Integer columnType = 0;
    
    /**
     * 树形列表，父级字段
     */
    private String columnParentField;
    
    /**
     * 分组字段
     */
    private String groupField;
    
    /**
     * 分组外第一个字段
     */
    private String firstField;
    
    /**
     * 自增：1-雪花，2自增
     */
    private Integer primaryKeyPolicy = 1;
    
    /**
     * 逻辑删除
     */
    private Boolean logicalDelete = false;
    
    /**
     * 表单字段
     */
    private JSONArray fields = new JSONArray();
    
    /**
     * 数据过滤
     */
    private JSONObject ruleList = new JSONObject();
    
    /**
     * app数据过滤
     */
    private JSONObject ruleListApp = new JSONObject();
    
    /**
     * 复杂表头
     */
    private JSONArray complexHeaderList = new JSONArray();
    
    /**
     * 表列表
     */
    private JSONArray tableList = new JSONArray();
    
    /**
     * 表重命名
     */
    private Map<String, String> tableRenames = new HashMap<>();
    
    /**
     * 子表model名
     */
    private Map<String, String> tableFieldKey = new HashMap<>();
}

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
import lombok.Data;

import java.io.Serializable;

@Data
public class GenerViewConst implements Serializable {
    
    /**
     * 列表类型
     */
    private Integer columnType = 0;
    
    /**
     * 分组字段
     */
    private String groupField;
    
    /**
     * 分组外第一个字段
     */
    private String firstField;
    
    /**
     * 视图接口id
     */
    private String interfaceId;
    
    /**
     * 视图接口参数
     */
    private JSONArray interfaceParam = new JSONArray();
    
    /**
     * 视图普通查询
     */
    private JSONArray searchList = new JSONArray();
    
    /**
     * 视图普通查询app
     */
    private JSONArray searchListApp = new JSONArray();
    
    /**
     * 视图列表字段
     */
    private JSONArray columnData = new JSONArray();
    
    /**
     * 视图列表字段app
     */
    private JSONArray columnDataApp = new JSONArray();
    
    /**
     * 复杂表头
     */
    private JSONArray complexHeaderList = new JSONArray();
}

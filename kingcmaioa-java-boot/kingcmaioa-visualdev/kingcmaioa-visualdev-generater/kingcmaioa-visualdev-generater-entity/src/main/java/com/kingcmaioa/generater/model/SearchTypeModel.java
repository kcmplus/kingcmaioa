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
package com.kingcmaioa.generater.model;

import com.alibaba.fastjson2.annotation.JSONField;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import lombok.Data;

/**
 * 代码生成器查询条件
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/8/9
 */
@Data
public class SearchTypeModel {
    
    @JSONField(name = "vModel", alternateNames = {"__vModel__"})
    private String vModel;
    
    private String dataType;
    
    private Integer searchType;
    
    private String label;
    
    private String kingcmaioaKey;
    
    private String format;
    
    private String multiple;
    
    /**
     * 搜索框显示
     */
    private String placeholder;
    
    @JSONField(name = "config", alternateNames = {"__config__"})
    private ConfigModel config;
    
    private String tableName;
    
    //表别名
    private String tableAliasName;
    
    //字段别名
    private String afterVModel;
    
    private String showLevel;
    
    //新增  拼接之后的vmodel和label
    
    /**
     * vmodel 子表副表拼接后得名称
     */
    private String id;
    
    /**
     * label 子表副表拼接后得名称
     */
    private String fullName;
    
    /**
     * 查询是否多选
     */
    private String searchMultiple;
    
    /**
     * 是否关键词
     */
    private Boolean isKeyword;
}

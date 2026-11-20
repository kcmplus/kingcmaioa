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

import com.kingcmaioa.model.visualjson.TemplateJsonModel;
import com.kingcmaioa.model.visualjson.config.RegListModel;
import lombok.Data;

import java.util.List;

@Data
public class GenerConfig {
    
    /**
     * 子字段
     */
    private List<GenerField> children;
    
    /**
     * 字段名称
     */
    private String label;
    
    /**
     * 控件类型编码
     */
    private String kingcmaioaKey;
    
    /**
     * 表名（主表表名）
     */
    private String tableName;
    
    /**
     * 关联表（副表，子表字段）
     */
    private String relationTable;
    
    /**
     * 数据类型
     */
    private String dataType;
    
    /**
     * 数据接口id(部分控件接口是config里)
     */
    private String propsUrl;
    
    /**
     * 字典id
     */
    private String dictionaryType;
    
    /**
     * 是否缓存
     */
    private Boolean useCache;
    
    /**
     * 接口参数
     */
    private List<TemplateJsonModel> templateJson;
    
    /**
     * 是否必填
     */
    private boolean required;
    
    /**
     * 谁否唯一
     */
    private Boolean unique;
    
    /**
     * 正则规则列表
     */
    private List<RegListModel> regList;
    
    /**
     * 是否参数（视图）
     */
    private Boolean isFromParam;
}

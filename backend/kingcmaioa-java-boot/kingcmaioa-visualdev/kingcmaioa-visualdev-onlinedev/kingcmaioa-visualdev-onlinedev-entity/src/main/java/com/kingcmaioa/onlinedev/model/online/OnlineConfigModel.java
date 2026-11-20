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
package com.kingcmaioa.onlinedev.model.online;

import com.kingcmaioa.model.visualjson.config.RegListModel;
import lombok.Data;

import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/8/5
 */
@Data
public class OnlineConfigModel {
    
    private String label;
    
    private String labelWidth;
    
    private Boolean showLabel;
    
    private Boolean changeTag;
    
    private Boolean border;
    
    private String tag;
    
    private String tagIcon;
    
    private Boolean required;
    
    private String layout;
    
    private String dataType;
    
    private Integer span;
    
    private String kingcmaioaKey;
    
    private String dictionaryType;
    
    private Integer formId;
    
    private Long renderKey;
    
    private Integer columnWidth;
    
    private List<RegListModel> regList;
    
    private Object defaultValue;
    
    /**
     * app静态数据
     */
    private String options;
    
    /**
     * 判断defaultValue类型
     */
    private String valueType;
    
    private String propsUrl;
    
    private String optionType;
    
    /**
     * 子表添加字段
     */
    private String showTitle;
    
    private String tableName;
    
    private List<OnlineFieldsModel> children;
    
    /**
     * 单据规则使用
     */
    private String rule;
    
    /**
     * 验证规则触发方式
     */
    private String trigger = "blur";
    
    /**
     * 隐藏
     */
    private Boolean noShow = false;
    
    private String kingcmaioaKeyName;
}

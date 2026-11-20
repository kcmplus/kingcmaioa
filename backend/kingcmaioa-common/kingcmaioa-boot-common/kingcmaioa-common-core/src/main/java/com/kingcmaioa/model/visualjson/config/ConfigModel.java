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
package com.kingcmaioa.model.visualjson.config;

import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.TemplateJsonModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ConfigModel {
    
    private String label;
    
    private String labelWidth;
    
    private Boolean showLabel;
    
    private Boolean changeTag;
    
    private Boolean border;
    
    private String tag;
    
    private String tagIcon;
    
    //是否必填
    private boolean required = false;
    
    //是否唯一
    private Boolean unique = false;
    
    private String layout;
    
    private String dataType;
    
    private Integer span = 24;
    
    private String kingcmaioaKey;
    
    private String dictionaryType;
    
    private String formId;
    
    private String relationTable;
    
    private Long renderKey;
    
    private Integer columnWidth;
    
    private List<RegListModel> regList;
    
    private String reg;
    
    private Object defaultValue;
    
    private Boolean defaultCurrent;
    
    private String active;
    
    /**
     * 提示语
     */
    private String title;
    
    private String type;
    
    private Boolean showIcon;
    
    private Boolean closable;
    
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
    private Boolean showTitle;
    
    private String tableName;
    
    private String aliasClassName;
    
    private List<FieLdsModel> children;
    
    private List<HeaderModel> complexHeaderList = new ArrayList<>();
    
    /**
     * 多端显示
     */
    private String visibility = "[\"app\",\"pc\"]";
    
    private List<TemplateJsonModel> templateJson = new ArrayList<>();
    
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
    
    /**
     * app代码生成器
     */
    private int childNum;
    
    private String model;
    
    /**
     * 代码生成器多端显示
     */
    private boolean app = true;
    
    private boolean pc = true;
    
    /**
     * 高级查询
     */
    private String parentVModel;
    
    private Boolean merged = false;
    
    private String colspan;
    
    private String rowspan;
    
    private String rowType;
    
    private String tipLabel = "";
    
    private String startRelationField;
    
    private String endRelationField;
    
    private Boolean startChild = false;
    
    private Boolean endRChild = false;
    
    /**
     * 开始时间开关
     */
    private Boolean startTimeRule = false;
    
    /**
     * 开始时间类型：1-特定时间,2-表单字段,3-填写当前时间,4-当前时间前,5-当前时间后
     */
    private String startTimeType;
    
    /**
     * 开始时间单位：1-年,2-月,3-日/1-时,2-分,3-秒
     */
    private String startTimeTarget;
    
    /**
     * 开始时间值
     */
    private String startTimeValue;
    
    private Boolean endTimeRule = false;
    
    private String endTimeType;
    
    private String endTimeTarget;
    
    private String endTimeValue;
    
    /**
     * 取表格td配置中的backgroundColor
     */
    private String backgroundColor;
    
    /**
     * table属性 borderType 边框  ，borderColor  边框颜色 ， borderWidth边框宽度
     */
    private String borderType;
    
    private String borderColor;
    
    private Integer borderWidth;
    
    /**
     * 是否参数（视图）
     */
    private Boolean isFromParam = false;
    
    /**
     * 对齐方式
     */
    private String tableAlign;
    
    /**
     * 冻结方式
     */
    private String tableFixed;
    
    /**
     * 多语言字段
     */
    private String labelI18nCode;
    
    private String tipLabelI18nCode;
    
    /**
     * 是否缓存： “单选框组”、“多选框组”、“下拉选择”、“级联选择”、“下拉树形”、“下拉表格”、“弹窗选择”
     */
    private Boolean useCache = false;
    
    /**
     * 单据规则类型：1-单据模板2-单据规则
     */
    private Integer ruleType;
    
    /**
     * 单据规则配置
     */
    private RuleConfig ruleConfig;
    
    private String propsValue;
    
    private String propsLabel;
    
    private String format;
}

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
package com.kingcmaioa.model.visualjson.analysis;

import com.kingcmaioa.model.visualjson.FooterBtnsModel;
import com.kingcmaioa.model.visualjson.config.HeaderModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 解析引擎
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 9:19
 */
@Data
public class FormColumnTableModel {
    
    /**
     * json原始名称
     **/
    private String tableModel;
    
    /**
     * 表名称
     **/
    private String tableName;
    
    /**
     * 标题
     **/
    private String label;
    
    private String tipLabel;
    
    /**
     * 宽度
     **/
    private Integer span;
    
    /**
     * 是否显示标题
     **/
    private boolean showTitle;
    
    /**
     * 按钮名称
     **/
    private String actionText;
    
    /**
     * 子表的属性
     **/
    private List<FormColumnModel> childList;
    
    private List<HeaderModel> complexHeaderList;
    
    private List<FormColumnModel> childFieldList;
    
    /**
     * app子表属性
     **/
    private String fieLdsModel;
    
    /**
     * 子表是否合计
     */
    private Boolean showSummary;
    
    /**
     * 子表合计字段
     */
    private String summaryField;
    
    /**
     * app子表合计名称
     */
    private String summaryFieldName;
    
    /**
     * 代码生成器多端显示
     */
    private boolean app = true;
    
    private boolean pc = true;
    
    private String visibility;
    
    private boolean required = false;
    
    /**
     * 别名
     */
    private String aliasClassName;
    
    /**
     * 别名首字母小写
     */
    private String aliasLowName;
    
    /**
     * 别名首字母大写
     */
    private String aliasUpName;
    
    /**
     * 千分位开关
     */
    private boolean thousands = false;
    
    /**
     * 千分位字段列表
     */
    private List<String> thousandsField = new ArrayList<>();
    
    /**
     * 设计子表底部按钮
     */
    private List<FooterBtnsModel> footerBtnsList = new ArrayList<>();
    
    private String footerBtnsListStr;
    
    /**
     * 设计子表顶部按钮
     */
    private List<FooterBtnsModel> columnBtnsList = new ArrayList<>();
    
    private String layoutType;
    
    private Boolean defaultExpandAll;
    
    /**
     * 多语言字段
     */
    private String labelI18nCode;
    
    private String tipLabelI18nCode;
    
    /**
     * 子表仅展示
     */
    private Boolean disabled;
    
    private Boolean hasPage;
    
    private Integer pageSize;
    
    private Integer numLimit = 0;
    
    private Boolean isNumLimit = false;
}

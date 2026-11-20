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
package com.kingcmaioa.base.model;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.model.template.BtnData;
import com.kingcmaioa.database.model.query.SuperJsonModel;
import com.kingcmaioa.model.visualjson.config.HeaderModel;
import com.kingcmaioa.model.visualjson.config.TabConfigModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:47
 */
@Data
@Schema(description = "")
public class ColumnDataModel {
    
    private String searchList;
    
    private String printIds;
    
    private Boolean hasDefaultValue = false;
    
    private Boolean hasSuperQuery = false;
    
    /**
     * 合计配置
     */
    private boolean showSummary;
    
    /**
     * 合计字段
     */
    private List<String> summaryField = new ArrayList<>();
    
    /**
     * 子表展示样式
     */
    private Integer childTableStyle = 1;
    
    private String columnOptions;
    
    private String columnList;
    
    private String defaultColumnList;
    
    private String sortList;
    
    /**
     * 1普通，2左侧树，3分组，4编辑，5树形
     */
    private Integer type;
    
    private String defaultSidx;
    
    private String sort;
    
    private Boolean hasPage;
    
    private Integer pageSize;
    
    private String treeTitle;
    
    private String treeDataSource;
    
    private String treeDictionary;
    
    private String treeRelation;
    
    private String treePropsUrl;
    
    private String treePropsValue;
    
    private String treePropsChildren;
    
    private String treePropsLabel;
    
    private String isLeaf;
    
    private String groupField;
    
    private List<BtnData> btnsList = new ArrayList<>();
    
    private List<BtnData> columnBtnsList = new ArrayList<>();
    
    private String uploaderTemplateJson;
    
    /**
     * 自定义按钮区
     */
    private String customBtnsList;
    
    /**
     * 列表权限
     */
    private Boolean useColumnPermission;
    
    /**
     * 表单权限
     */
    private Boolean useFormPermission;
    
    /**
     * 按钮权限
     */
    private Boolean useBtnPermission;
    
    /**
     * 数据权限
     */
    private Boolean useDataPermission;
    
    //以下树形列表属性，type=5的情况
    
    /**
     * 同步异步（0：同步，1：异步）
     */
    private Integer treeLazyType = 0;
    
    /**
     * 父级字段
     */
    private String parentField;
    
    /**
     * 子级字段
     */
    private String subField;
    
    /**
     * 左侧树同步异步
     */
    private Integer treeSynType;
    
    /**
     * 左侧树查询
     */
    private Boolean hasTreeQuery;
    
    private String treeInterfaceId;
    
    private String treeTemplateJson;
    
    private SuperJsonModel ruleList = new SuperJsonModel();
    
    private SuperJsonModel ruleListApp = new SuperJsonModel();
    
    private List<HeaderModel> complexHeaderList = new ArrayList<>();
    
    /**
     * 千分位开关
     */
    private boolean thousands = false;
    
    /**
     * 千分位字段列表
     */
    private List<String> thousandsField = new ArrayList<>();
    
    /**
     * 默认排序列表
     */
    private Object defaultSortConfig;
    
    /**
     * 标签面板属性
     */
    private TabConfigModel tabConfig;
    
    /**
     * 视图主键
     */
    private String viewKey;
}

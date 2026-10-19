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
package com.kingcmaioa.base.model.template;

import com.kingcmaioa.model.visualjson.TableModel;
import lombok.Data;

import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
@Data
public class Template7Model {
    
    /**
     * 版本
     */
    private String version = "V5.2.0";
    
    /**
     * 版权
     */
    private String copyright;
    
    /**
     * 创建人员
     */
    private String createUser;
    
    /**
     * 创建日期
     */
    private String createDate;
    
    /**
     * 功能描述
     */
    private String description;
    
    /**
     * 子类功能名称
     */
    private String subClassName;
    
    /**
     * 主类功能名称
     */
    private String className;
    
    /**
     * 表
     */
    private String tableName;
    
    /**
     * 表单页名
     */
    private String formPageName;
    
    /**
     * 列表页名
     */
    private String indexPageName;
    
    /**
     * 后端目录
     */
    private String serviceDirectory;
    
    /**
     * 前端目录
     */
    private String webDirectory;
    
    /**
     * 表单标题
     */
    private String formTitle;
    
    /**
     * 弹窗类型
     */
    private String formDialog;
    
    /**
     * 表单宽度
     */
    private int formWidth;
    
    /**
     * 表单高度
     */
    private int formHeight;
    
    /**
     * 表单Tabs
     */
    private String[] formTabs;
    
    /**
     * 列表左边树 - 是否显示
     */
    private int treeIsShow;
    
    /**
     * 列表左边树 - 树形标题
     */
    private String treeTitle;
    
    /**
     * 列表左边树 - 数据来源
     */
    private String treeDataSource;
    
    /**
     * 列表左边树 - 数据字典
     */
    private String treeDictionary;
    
    /**
     * 列表左边树 - 数据选择
     */
    private String treePropsUrl;
    
    /**
     * 列表左边树 - 主键字段
     */
    private String treePropsValue;
    
    /**
     * 列表左边树 - 父级字段
     */
    private String treePropsChildren;
    
    /**
     * 列表左边树 - 显示字段
     */
    private String treePropsLabel;
    
    /**
     * 列表左边树 - 关联字段
     */
    private String treeRelation;
    
    /**
     * 按钮 - 新建
     */
    private String indexBtnAddName;
    
    /**
     * 按钮 - 编辑
     */
    private String indexBtnEditName;
    
    /**
     * 按钮 - 删除
     */
    private String indexBtnRemoveName;
    
    /**
     * 列表 - 标题
     */
    private String indexListTitle;
    
    /**
     * 列表 - 分页
     */
    private int indexGridIsPage;
    
    /**
     * 数据关联 - 集合
     */
    private List<TableModel> dbTableRelation;
}

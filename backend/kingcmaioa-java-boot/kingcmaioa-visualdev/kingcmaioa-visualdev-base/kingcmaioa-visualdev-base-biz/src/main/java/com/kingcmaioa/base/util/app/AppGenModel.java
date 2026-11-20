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
package com.kingcmaioa.base.util.app;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.DownloadCodeForm;
import com.kingcmaioa.base.model.template.Template7Model;
import com.kingcmaioa.base.util.common.AliasModel;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.model.visualjson.FormDataModel;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/10/25
 */
@Data
public class AppGenModel {
    
    /**
     * 文件夹名字
     */
    private String fileName;
    
    /**
     * 实体对象
     */
    private VisualdevEntity entity;
    
    /**
     * 下载对象
     */
    private DownloadCodeForm downloadCodeForm;
    
    /**
     * 表单对象
     */
    private FormDataModel model;
    
    /**
     * 模板文件
     */
    private String templatePath;
    
    /**
     * 主键
     */
    private String pKeyName;
    
    /**
     * 本地数据源
     */
    private DataSourceUtil dataSourceUtil;
    
    /**
     * 数据连接
     */
    private DbLinkEntity linkEntity;
    
    /**
     * 个人信息
     */
    private UserInfo userInfo;
    
    /**
     * 生成文件名字
     */
    private String className;
    
    /**
     * 数据库表
     */
    private String table;
    
    /**
     * 生成路径
     */
    private String serviceDirectory;
    
    /**
     * 模板路径
     */
    private String templateCodePath;
    
    private Boolean groupTable;
    
    private String type;
    
    /**
     * 代码生成基础信息
     */
    private Template7Model template7Model;
    
    /**
     * 命名规范映射
     */
    private Map<String, AliasModel> tableAliseMap = new HashMap<>();
}

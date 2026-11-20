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
package com.kingcmaioa.base.util.common;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.DownloadCodeForm;
import com.kingcmaioa.base.model.template.Template7Model;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.5.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/5/31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GenerateParamModel {
    
    private DataSourceUtil dataSourceUtil;
    
    private String path;
    
    private String fileName;
    
    private String templatesPath;
    
    private DownloadCodeForm downloadCodeForm;
    
    private VisualdevEntity entity;
    
    private UserInfo userInfo;
    
    private ConfigValueUtil configValueUtil;
    
    private DbLinkEntity linkEntity;
    
    /**
     * 当前表名
     */
    private String table;
    
    /**
     * 主表主键：映射字段
     */
    private String pKeyName;
    
    /**
     * 主表主键:原字段
     */
    private String pKeyNameOriginal;
    
    /**
     * 当前表类名
     */
    private String className;
    
    /**
     * 代码生成基础信息
     */
    private Template7Model template7Model;
    
    /**
     * 乐观锁
     */
    private boolean concurrencyLock;
    
    /**
     * 是否自增
     */
    private boolean autoIncrement;
    
    /**
     * 是否主表
     */
    private boolean isMainTable;
    
    /**
     * 命名规范映射
     */
    private Map<String, AliasModel> tableAliseMap = new HashMap<>();
    
    /**
     * 表信息，只解析一遍传参通用
     */
    private List<TableModel> tableModelList;
    
    /**
     * 所有控件，只解析一遍传参通用
     */
    private List<FormAllModel> formAllModel;
}

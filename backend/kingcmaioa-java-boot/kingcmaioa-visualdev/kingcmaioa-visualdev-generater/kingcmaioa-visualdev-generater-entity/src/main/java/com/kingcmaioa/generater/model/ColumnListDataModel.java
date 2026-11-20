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

import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.analysis.FormMastTableModel;
import lombok.Data;

import java.util.List;

/**
 * 列表字段
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/10/20
 */
@Data
public class ColumnListDataModel {
    
    /**
     * model别名
     */
    private String modelName;
    
    /**
     * 外键
     */
    private String relationField;
    
    /**
     * 外键首字母大写
     */
    private String relationUpField;
    
    /**
     * 关联主键
     */
    private String mainKey;
    
    /**
     * 关联主键首字母大写
     */
    private String mainUpKey;
    
    /**
     * 所拥有字段
     */
    private List<String> fieldList;
    
    /**
     * 控件属性
     */
    private List<FormMastTableModel> fieLdsModelList;
    
    /**
     * 表名
     */
    private String tableName;
    
    /**
     * 首字母小写
     */
    private String modelLowName;
    
    /**
     * 首字母大写
     */
    private String modelUpName;
    
    /**
     * 当前表主键
     */
    private String mainField;
    
    /**
     * 对应控件(去除kingcmaioa)
     */
    private List<FieLdsModel> fieLdsModels;
}

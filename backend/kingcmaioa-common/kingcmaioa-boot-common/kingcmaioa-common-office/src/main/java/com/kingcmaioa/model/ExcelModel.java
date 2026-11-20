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
package com.kingcmaioa.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 表工具通用参数
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/18 11:46:16
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExcelModel {
    
    /**
     * 选中得字段key
     */
    List<String> selectKey;
    
    /**
     * 控件信息
     */
    List<ExcelColumnAttr> models;
    
    /**
     * 一条数据
     */
    Map<String, Object> dataMap;
    
    /**
     * 下拉数据
     */
    private Map<String, String[]> optionMap;
    
    /**
     * excel抬头
     */
    private boolean hasHeader = false;
    
    /**
     * excel抬头-内容
     */
    private List<String> headerContent = new ArrayList<>();
}

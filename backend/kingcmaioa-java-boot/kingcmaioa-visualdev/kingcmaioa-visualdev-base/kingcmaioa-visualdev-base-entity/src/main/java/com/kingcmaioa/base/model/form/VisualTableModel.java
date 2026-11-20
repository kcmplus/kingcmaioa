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
package com.kingcmaioa.base.model.form;

import com.alibaba.fastjson2.JSONArray;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisualTableModel {
    
    private JSONArray jsonArray;
    
    private List<FormAllModel> formAllModel = new ArrayList<>();
    
    private String table;
    
    private String linkId;
    
    private String fullName;
    
    private boolean concurrency = false;
    
    private Integer primaryKey = 1;
    
    //逻辑删除
    private Boolean logicalDelete = false;
    
    //子表表名映射（tableModel-tableName）
    private Map<String, String> tableNameList = new HashMap<>();
}

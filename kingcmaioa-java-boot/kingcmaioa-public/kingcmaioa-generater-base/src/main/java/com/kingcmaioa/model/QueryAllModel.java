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

import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.database.model.query.SuperJsonModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class QueryAllModel {
    
    private MPJLambdaWrapper wrapper;
    
    private Map<String, Class> classMap;
    
    /**
     * 数据过滤
     */
    private String ruleJson;
    
    /**
     * 高级查询
     */
    private String superJson;
    
    /**
     * 数据权限-通过菜单id查询
     */
    private String moduleId;
    
    private String dbLink;
    
    private String dbType;
    
    /**
     * 所有分组都放进来统一处理
     */
    private List<List<SuperJsonModel>> queryList;
    
    private String systemCode;
}

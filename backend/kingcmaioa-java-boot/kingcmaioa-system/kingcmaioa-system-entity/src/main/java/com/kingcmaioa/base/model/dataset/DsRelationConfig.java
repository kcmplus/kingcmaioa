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
package com.kingcmaioa.base.model.dataset;

import com.kingcmaioa.database.model.query.SuperQueryJsonModel;
import lombok.Data;

import java.util.List;

/**
 * 连接属性
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/9/9 17:22:53
 */
@Data
public class DsRelationConfig {
    
    /**
     * 关联关系：1-左连接，2-右连接，3-内连接，4-全连接
     */
    private Integer type;
    
    /**
     * 关联字段列表
     */
    private List<DsRelationModel> relationList;
    
    /**
     * 条件筛选：且或
     */
    private String matchLogic;
    
    /**
     * 条件组
     */
    private List<SuperQueryJsonModel> ruleList;
}

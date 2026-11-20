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
package com.kingcmaioa.base.model.dbsync;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.database.model.dbtable.DbTableFieldModel;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-01
 */
@Data
public class DbSyncVo {
    
    /**
     * 验证结果
     */
    @Schema(description = "验证结果")
    private Boolean checkDbFlag;
    
    /**
     * 表集合
     */
    @Schema(description = "表集合")
    private List<DbTableFieldModel> tableList;
    
    /**
     * 转换规则
     */
    @Schema(description = "转换规则")
    private Map<String, List<String>> convertRuleMap;
    
}

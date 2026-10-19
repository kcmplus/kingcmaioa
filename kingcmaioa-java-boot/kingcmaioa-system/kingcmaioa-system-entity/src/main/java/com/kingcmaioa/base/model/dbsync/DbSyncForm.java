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
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class DbSyncForm {
    
    @NotBlank(message = "必填")
    @Schema(description = "被同步库连接")
    private String dbConnectionFrom;
    
    @NotBlank(message = "必填")
    @Schema(description = "同步至库连接")
    private String dbConnectionTo;
    
    @NotBlank(message = "必填")
    @Schema(description = "单个同步表名")
    private String dbTable;
    
    @Schema(description = "批量同步表名集合")
    private List<String> dbTableList;
    
    @Schema(description = "被转换库名")
    private String dbNameFrom;
    
    @Schema(description = "转换库名")
    private String dbNameTo;
    
    @Schema(description = "转换规则")
    private Map<String, String> convertRuleMap;
    
}

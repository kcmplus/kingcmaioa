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
import lombok.experimental.Accessors;

import java.util.List;
import java.util.Map;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.5
 * @copyrignt 高玥贸易有限公司
 * @date 2023-01-05
 */
@Data
@Accessors(chain = true)
public class DbSyncPrintForm {
    
    @NotBlank
    @Schema(description = "被同步库连接")
    private String dbLinkFrom;
    
    @Schema(description = "同步至库类型")
    private String dbTypeTo;
    
    @Schema(description = "批量同步表名集合")
    private List<String> dbTableList;
    
    @Schema(description = "转换规则")
    private Map<String, String> convertRuleMap;
    
    @Schema(description = "输出路径")
    private String outPath;
    
    @Schema(description = "输出路径")
    private String outFileName;
    
    @Schema(description = "打印类型")
    private String printType;
    
    @Schema(description = "多表开关")
    private Boolean multiTabFlag;
    
}

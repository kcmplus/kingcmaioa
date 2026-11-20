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
package com.kingcmaioa.model.ai;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * ai模型列表
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/12/2 16:09:38
 */
@Data
@Schema(description = "ai模型列表")
public class FlowAiModel {
    
    @Schema(description = "xml")
    private String flowXml;
    
    @Schema(description = "流程编码")
    private String enCode;
    
    @Schema(description = "模型名称")
    private String fullName;
    
    @Schema(description = "模型分类")
    private String category;
    
    private String icon;
    
    @Schema(description = "模型分类")
    private Integer showType = 0;
    
    private Integer status = 0;
    
    private Integer type = 0;
    
    private Long sortCode = 0L;

}

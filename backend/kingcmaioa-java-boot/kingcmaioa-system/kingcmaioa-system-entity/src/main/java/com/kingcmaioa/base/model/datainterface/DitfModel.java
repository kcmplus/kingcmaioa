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
package com.kingcmaioa.base.model.datainterface;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 新的接口参数模型
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/5/14 15:18:55
 */
@Data
@Schema(description = "新的接口参数模型")
public class DitfModel {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "参数名称")
    private String field;
    
    @Schema(description = "默认值")
    private String defaultValue;
    
    @Schema(description = "数据类型")
    private String dataType;
    
    @Schema(description = "名称")
    private String description;
    
    @Schema(description = "是否必填")
    private Integer required;
    
    @Schema(description = "是否系统")
    private Integer isSystem;
}

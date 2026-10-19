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
package com.kingcmaioa.flowable.model.templatenode.nodejson;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.flowable.enums.FieldEnum;
import lombok.Data;

import java.io.Serializable;

/**
 * 解析引擎
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 */
@Data
public class TemplateJsonModel implements Serializable {
    
    @Schema(description = "接口字段")
    public String field;
    
    @Schema(description = "名称")
    public String fieldName;
    
    @Schema(description = "数据源字段")
    public String relationField;
    
    @Schema(description = "目标字段")
    private String targetField;
    
    @Schema(description = "名称")
    private String targetFieldLabel;
    
    @Schema(description = "数据源字段")
    private String sourceValue;
    
    @Schema(description = "消息主键")
    private String msgTemplateId;
    
    @Schema(description = "参数来源")
    private Integer sourceType = FieldEnum.FIELD.getCode();
    
}

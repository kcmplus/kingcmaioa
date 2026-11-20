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

@Data
public class GroupsModel {
    
    //1.字段 2.公式
    @Schema(description = "类型")
    private int fieldType = FieldEnum.FIELD.getCode();
    
    @Schema(description = "类型")
    //1.数据里面获取 //2.解析表达式
    private String field;
    
    @Schema(description = "类型")
    //1.字段 2.自定义 3.系统参数 4.流程参数
    private int fieldValueType = FieldEnum.CUSTOM.getCode();
    
    @Schema(description = "类型")
    //1.数据里面获取 2.直接获取
    private Object fieldValue;
    
    @Schema(description = "属性")
    private String symbol;
    
    @Schema(description = "类型")
    private String kingcmaioaKey;
    
    @Schema(description = "类型")
    private String fieldValueKingcmaioaKey;
    
    @Schema(description = "值")
    private String fraction;
}

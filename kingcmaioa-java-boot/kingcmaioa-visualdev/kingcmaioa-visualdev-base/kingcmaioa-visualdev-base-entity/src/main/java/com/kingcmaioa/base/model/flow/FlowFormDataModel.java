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
package com.kingcmaioa.base.model.flow;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.permission.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "流程表单数据模型")
public class FlowFormDataModel {
    
    @Schema(description = "表单id")
    private String formId;
    
    @Schema(description = "主键id")
    private String id;
    
    @Schema(description = "流程小版本id")
    private String flowId;
    
    @Schema(description = "数据map对象")
    private Map<String, Object> map;
    
    @Schema(description = "数据权限")
    private List<Map<String, Object>> formOperates;
    
    @Schema(description = "委托人信息")
    private UserEntity delegateUser;
    
    @Schema(description = "是否数据传递")
    @Builder.Default
    private Boolean isTransfer = false;
    
    //删除接口参数
    @Schema(description = "表名")
    private String tableName;
    
    @Schema(description = "分组间关系")
    private String ruleMatchLogic;
    
    @Schema(description = "数据过滤分组")
    private List<Map<String, Object>> ruleList;
}

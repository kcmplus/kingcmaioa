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
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DataInterfaceVo {
    
    @Schema(description = "主键id")
    private String id;
    
    @Schema(description = "编码")
    @NotNull(message = "接口编码不能为空")
    private String enCode;
    
    @Schema(description = "接口名称")
    @NotNull(message = "接口名称不能为空")
    private String fullName;
    
    @Schema(description = "分类id")
    @NotNull(message = "分类id不能为空")
    private String category;
    
    @Schema(description = "数据类型(1-sql，2-静态数据，3-api)")
    @NotNull(message = "数据类型不能为空")
    private Integer type;
    
    @Schema(description = "动作(1-增加，2-修改，3-查询，4-删除)")
    @NotNull(message = "动作不能为空")
    private Integer action;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "状态(0-默认，禁用，1-启用)")
    private Integer enabledMark;
    
    @Schema(description = "是否分页")
    private Integer hasPage;
    
    @Schema(description = "说明备注")
    private String description;
    
    @Schema(description = "字段JSON")
    private String fieldJson;
    
    @Schema(description = "参数json")
    private String parameterJson;
    
    @Schema(description = "后置接口")
    private Integer isPostPosition;
    
    @Schema(description = "数据配置json")
    private String dataConfigJson;
    
    @Schema(description = "数据统计json")
    private String dataCountJson;
    
    @Schema(description = "数据回显json")
    private String dataEchoJson;
    
    @Schema(description = "数据处理json")
    private String dataJsJson;
    
    @Schema(description = "异常验证json")
    private String dataExceptionJson;
    
    @Schema(description = "接口路径")
    private String interfaceUrl;
    
    @Schema(description = "接口类型：0-数据集，1-数据服务")
    private Integer interfaceType;
}

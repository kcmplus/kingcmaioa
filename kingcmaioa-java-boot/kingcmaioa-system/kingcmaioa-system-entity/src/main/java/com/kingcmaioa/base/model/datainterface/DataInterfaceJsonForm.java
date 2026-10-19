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
 * 接口服务设计模型
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/23 18:31:10
 */
@Data
public class DataInterfaceJsonForm {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "类型")
    private Integer type;
    
    @Schema(description = "是否分页")
    private Integer hasPage;
    
    @Schema(description = "请求方式")
    private Integer action;
    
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
}

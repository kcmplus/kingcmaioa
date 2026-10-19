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
package com.kingcmaioa.base.model.dataset;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;

/**
 * 数据集合设计表单
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/30 11:16:38
 */
@Slf4j
@Data
@Schema(description = "数据集合设计表单")
public class DataSetDesModel implements Serializable {
    
    @Schema(description = "主键")
    private String id;
    
    @NotNull
    @Schema(description = "类型：1-sql语句，2-api,3-静态数据")
    private Integer type;
    
    @Schema(description = "分页字段")
    private Integer hasPage;
    
    @Schema(description = "输出类型（1-列表，2-键值对）")
    private Integer returnType;
    
    @Schema(description = "变量输出（服务出参：0-否，1-是）")
    private Integer variateOut;
    
    @Schema(description = "变量列表json")
    private String variateJson;
    
    @Schema(description = "数据sql语句")
    private String dataConfigJson;
    
    @Schema(description = "参数json")
    private String parameterJson;
    
    @Schema(description = "字段json")
    private String fieldJson;
    
    @Schema(description = "数据回显json")
    private String dataEchoJson;
    
    @Schema(description = "异常验证json")
    private String dataExceptionJson;
    
    @Schema(description = "数据处理json")
    private String dataJsJson;
}

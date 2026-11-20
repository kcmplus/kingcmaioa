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
package com.kingcmaioa.flowable.model.templatejson;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 版本导出
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/17 10:48
 */
@Data
public class TemplateJsonExportModel implements Serializable {
    
    /**
     * 流程模板id
     */
    @Schema(description = "流程模板id")
    private String templateId;
    
    /**
     * 可见类型 1.公开 2.权限设置
     */
    @Schema(description = "可见类型 1.公开 2.权限设置")
    private Integer visibleType;
    
    /**
     * 流程版本
     */
    @Schema(description = "流程版本")
    private String flowVersion;
    
    /**
     * 状态(0.设计,1.启用,2.历史)
     */
    @Schema(description = "状态(0.设计,1.启用,2.历史)")
    private Integer state;
    
    /**
     * 流程模板
     */
    @Schema(description = "流程模板")
    private String flowXml;
    
    /**
     * 消息配置id
     */
    @Schema(description = "消息配置id")
    private String sendConfigIds;
}

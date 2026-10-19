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
package com.kingcmaioa.workflow.common.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 流程定义VO
 *
 * @author KINGCMAIOA FlowableKINGCMAIOA开发组
 * @version 1.0.0
 * @since 2024/4/3 14:26
 */
@Data
public class DefinitionVo implements Serializable {
    /**
     * 定义ID
     */
    @Schema(name = "id", description = "定义ID")
    String definitionId;
    /**
     * 定义名称
     */
    @Schema(name = "name", description = "定义名称")
    String definitionName;
    /**
     * 定义Key
     */
    @Schema(name = "key", description = "定义Key")
    String definitionKey;
    /**
     * 定义版本
     */
    @Schema(name = "version", description = "定义版本")
    Integer definitionVersion;
    /**
     * 定义部署ID
     */
    @Schema(name = "deploymentId", description = "定义部署ID")
    String deploymentId;
}

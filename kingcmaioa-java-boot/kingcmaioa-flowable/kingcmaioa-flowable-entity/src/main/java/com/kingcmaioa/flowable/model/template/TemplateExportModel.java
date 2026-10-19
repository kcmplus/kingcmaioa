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
package com.kingcmaioa.flowable.model.template;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.model.templatejson.TemplateJsonExportModel;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 定义导出
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/17 10:38
 */
@Data
public class TemplateExportModel implements Serializable {
    
    @Schema(description = "流程定义")
    private TemplateEntity template;
    
    @Schema(description = "流程定义版本")
    private TemplateJsonExportModel flowVersion;
    
    @Schema(description = "流程节点")
    private List<TemplateNodeEntity> nodeList;
}

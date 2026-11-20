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
import com.kingcmaioa.flowable.model.util.FlowNature;
import lombok.Data;

@Data
public class FileConfig {
    
    /**
     * 流程归档配置
     */
    @Schema(description = "流程归档配置")
    private Boolean on = false;
    
    /**
     * 1：当前流程所有人  2：流程发起人  3：最后节点审批人
     */
    @Schema(description = "查看权限")
    private Integer permissionType = FlowNature.FLOW_ALL;
    
    /**
     * 归档路径
     */
    @Schema(description = "归档路径")
    private String parentId;
    
    /**
     * 归档模板
     */
    @Schema(description = "归档模板")
    private String templateId;
}

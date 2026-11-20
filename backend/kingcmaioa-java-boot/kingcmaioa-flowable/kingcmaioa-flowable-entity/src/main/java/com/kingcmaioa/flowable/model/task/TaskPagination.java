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
package com.kingcmaioa.flowable.model.task;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.PaginationTime;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/22 9:06
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class TaskPagination extends PaginationTime {
    
    @Schema(description = "所属名称")
    private String flowId;
    
    @Schema(description = "分类")
    private String flowCategory;
    
    @Schema(description = "紧急程度")
    private Integer flowUrgent;
    
    @Schema(description = "所属流程")
    private String templateId;
    
    /**
     * 0.待提交 1.进行中 2.已完成
     */
    @Schema(description = "状态")
    private Integer status;
    
    @Schema(description = "用户主键")
    private String creatorUserId;
    
    @Schema(description = "编码")
    private String nodeCode;
    
    @Schema(description = "应用主键")
    private String systemId;
    
    /**
     * 待签、待办、在办、已办、批量在办
     */
    private String category;
    
    @JsonIgnore
    private Boolean delegateType = false;
    
    @JsonIgnore
    private String userId;
}

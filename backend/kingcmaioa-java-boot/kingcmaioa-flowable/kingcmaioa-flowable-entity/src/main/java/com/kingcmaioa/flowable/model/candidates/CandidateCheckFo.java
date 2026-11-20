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
package com.kingcmaioa.flowable.model.candidates;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.flowable.model.util.FlowNature;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.HashMap;
import java.util.Map;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 21:17
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateCheckFo extends Pagination {
    
    /**
     * 版本主键
     */
    @Schema(description = "版本主键")
    private String flowId;
    
    /**
     * 表单数据
     */
    @Schema(description = "表单数据")
    private Map<String, Object> formData = new HashMap<>();
    
    /**
     * 审批类型 1.同意 0.拒绝
     */
    @Schema(description = "审批类型")
    private Integer handleStatus = FlowNature.AUDIT_COMPLETION;
    
    /**
     * 任务主键
     */
    private String id;
    
    /**
     * 节点编码
     */
    @Schema(description = "节点编码")
    private String nodeCode;
    
    /**
     * 委托人
     */
    @Schema(description = "委托人")
    private String delegateUser;
}

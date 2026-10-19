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
package com.kingcmaioa.base.model;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "列表查询参数")
public class PaginationVisualdev extends Pagination {
    
    @Schema(description = "类型")
    private Integer type;
    
    @Schema(description = "关键字")
    private String keyword;
    
    @Schema(description = "表单类型：1-表单，2-列表，4-视图")
    private Integer webType;
    
    @Schema(description = "表单类型：0-普通表单，1-流程表单")
    private Integer enableFlow;
    
    @Schema(description = "类别：字典分类")
    private String category;
    
    @Schema(description = "状态：0-未发布，1-已发布，2-已修改")
    private String isRelease;
    
    @Schema(description = "是否流程启用节点调用")
    private Boolean flowStart = false;
    
    @Schema(description = "系统id")
    private String systemId;
}

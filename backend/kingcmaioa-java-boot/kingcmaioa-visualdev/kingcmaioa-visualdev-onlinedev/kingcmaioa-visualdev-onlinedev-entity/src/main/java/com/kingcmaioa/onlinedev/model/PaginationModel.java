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
package com.kingcmaioa.onlinedev.model;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "查询条件模型")
public class PaginationModel extends Pagination {
    
    @Schema(description = "查询条件json")
    private String queryJson;
    
    @Schema(description = "菜单id")
    private String menuId;
    
    @Schema(description = "关联字段")
    private String relationField;
    
    @Schema(description = "字段对象")
    private String columnOptions;
    
    @Schema(description = "数据类型")
    private String dataType;
    
    @Schema(description = "高级查询条件json")
    private String superQueryJson;
    
    @Schema(description = "异步查询父id")
    private String parentId;
    
    @Schema(description = "关联表单查询类型：0-简易查询（单行，多行，数字，下拉补全），1-全部字段")
    private Integer queryType = 1;
    
    @Schema(description = "页签查询")
    private String extraQueryJson;
    
    @Schema(description = "应用编码")
    private String systemCode;
}

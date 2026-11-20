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
package com.kingcmaioa.permission.model.position;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.permission.model.permission.PermissionVoBase;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PositionInfoVO extends PermissionVoBase {
    
    @Schema(description = "id")
    private String id;
    
    @Schema(description = "上级id")
    private String organizeId;
    
    @Schema(description = "上级组织名称")
    private String organizeName;
    
    @Schema(description = "岗位名称")
    private String fullName;
    
    @Schema(description = "岗位编码")
    private String enCode;
    
    @Schema(description = "岗位类型")
    private String type;
    
    @Schema(description = "岗位状态")
    private Integer enabledMark;
    
    @Schema(description = "岗位说明")
    private String description;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "父级岗位")
    private String parentId;
    
    @Schema(description = "岗位约束(0-关闭，1启用)")
    private Integer isCondition;
    
    @Schema(description = "约束内容")
    private String conditionJson;
    
    @Schema(description = "是先决岗位")
    private Boolean isPrePosition = false;
}

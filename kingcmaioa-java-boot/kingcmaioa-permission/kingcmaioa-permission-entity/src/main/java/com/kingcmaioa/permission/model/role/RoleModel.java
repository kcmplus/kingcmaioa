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
package com.kingcmaioa.permission.model.role;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.util.treeutil.SumTree;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RoleModel extends SumTree<RoleModel> {
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "角色类型")
    private String type;
    
    @Schema(description = "备注")
    private String description;
    
    @Schema(description = "状态")
    private Integer enabledMark;
    
    @Schema(description = "创建时间")
    private Date creatorTime;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "数量")
    private Long num;
    
    @Schema(description = "前端解析唯一标识")
    private String onlyId;
    
    @Schema(description = "图标")
    private String icon;
    
    private String organize;
    
    @Schema(description = "组织id树")
    private List<String> organizeIds;
    
    @Schema(description = "岗位约束(0-关闭，1启用)")
    private Integer isCondition;
    
    @Schema(description = "约束内容")
    private String conditionJson;
}

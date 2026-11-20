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
import lombok.Data;

/**
 * 个人信息设置 我的组织/我的岗位/（我的角色：暂无）
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/1/25
 */
@Data
public class PosistionCurrentModel {
    
    @Schema(description = "id")
    private String id;
    
    @Schema(description = "所属组织id")
    private String organizeId;
    
    @Schema(description = "所属组织名称")
    private String orgTreeName;
    
    @Schema(description = "岗位id")
    private String positionId;
    
    @Schema(description = "岗位名称")
    private String fullName;
    
    @Schema(description = "是否为默认")
    private Boolean isDefault;
    
    @Schema(description = "上级岗位id")
    private String parentId;
    
    @Schema(description = "上级岗位名称")
    private String parentName;
    
    @Schema(description = "上级责任人")
    private String managerName;
    
    @Schema(description = "上级责任人id")
    private String managerId;
    
}

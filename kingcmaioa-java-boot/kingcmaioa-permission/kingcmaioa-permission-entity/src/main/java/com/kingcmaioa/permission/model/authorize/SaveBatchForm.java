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
package com.kingcmaioa.permission.model.authorize;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class SaveBatchForm {
    
    @Schema(description = "角色id集合")
    private String[] roleIds;
    
    @Schema(description = "岗位id集合")
    private String[] positionIds;
    
    @Schema(description = "用户id集合")
    private String[] userIds;
    
    @Schema(description = "组织id集合")
    private String[] orgIds;
    
    @Schema(description = "菜单id集合")
    private String[] module;
    
    @Schema(description = "按钮id集合")
    private String[] button;
    
    @Schema(description = "列表id集合")
    private String[] column;
    
    @Schema(description = "数据权限方案id集合")
    private String[] resource;
    
    @Schema(description = "表单id集合")
    private String[] form;
    
    @Schema(description = "系统id集合")
    private String[] systemIds;
}

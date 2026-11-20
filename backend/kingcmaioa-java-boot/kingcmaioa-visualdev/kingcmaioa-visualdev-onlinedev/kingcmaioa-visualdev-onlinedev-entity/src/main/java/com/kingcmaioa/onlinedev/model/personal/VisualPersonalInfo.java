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
package com.kingcmaioa.onlinedev.model.personal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 个性列表设置详情
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/11/5 18:01:45
 */
@Data
@Schema(description = "列表视图详情")
public class VisualPersonalInfo {
    
    @Schema(description = "列表视图")
    private String id;
    
    @Schema(description = "菜单id")
    private String menuId;
    
    @Schema(description = "列表视图")
    private String fullName;
    
    @Schema(description = "视图状态：0-其他，1-默认")
    private Integer status;
    
    @Schema(description = "视图状态：0-系统，1-其他")
    private Integer type;
    
    @Schema(description = "查询字段")
    private String searchList;
    
    @Schema(description = "列表字段")
    private String columnList;
    
}

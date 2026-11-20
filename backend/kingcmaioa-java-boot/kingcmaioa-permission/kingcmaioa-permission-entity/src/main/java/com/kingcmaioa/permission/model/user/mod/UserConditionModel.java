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
package com.kingcmaioa.permission.model.user.mod;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.Pagination;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/6/6 17:33
 */
@Data
public class UserConditionModel implements Serializable {
    
    /**
     * 部门id
     */
    @Schema(description = "部门id")
    private List<String> departIds;
    
    /**
     * 岗位id
     */
    @Schema(description = "岗位id")
    private List<String> positionIds;
    
    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private List<String> userIds;
    
    /**
     * 角色Id
     */
    @Schema(description = "角色Id")
    private List<String> roleIds;
    
    /**
     * 分组Id
     */
    @Schema(description = "分组Id")
    private List<String> groupIds;
    
    /**
     * 类型
     */
    @Schema(description = "类型")
    private String type;
    
    @Schema(description = "分页参数")
    private Pagination pagination;
    
}

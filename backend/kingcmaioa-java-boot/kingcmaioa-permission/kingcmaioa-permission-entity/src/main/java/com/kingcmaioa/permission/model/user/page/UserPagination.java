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
package com.kingcmaioa.permission.model.user.page;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "用户查询参数")
public class UserPagination extends Pagination {
    
    @Schema(description = "性别")
    private String gender;
    
    @Schema(description = "状态：0禁用，1启用，2锁定，12启用和锁定")
    private Integer enabledMark;
    
    @Schema(description = "分组id")
    private String groupId;
    
    @Schema(description = "组织id")
    private String organizeId;
    
    @Schema(description = "岗位id")
    private String positionId;
    
    @Schema(description = "角色id")
    private String roleId;
    
    @Schema(description = "是否子组织用户")
    private Integer showSubOrganize;
    
    @Schema(description = "1-全部数据")
    private Integer dataType;
}

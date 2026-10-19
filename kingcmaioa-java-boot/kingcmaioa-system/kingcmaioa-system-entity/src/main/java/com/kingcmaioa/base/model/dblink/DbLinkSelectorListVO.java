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
package com.kingcmaioa.base.model.dblink;

import com.alibaba.fastjson2.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class DbLinkSelectorListVO {
    
    @Schema(description = "连接名称")
    private String fullName;
    
    @Schema(description = "连接驱动")
    private String dbType;
    
    @Schema(description = "主机名称")
    private String host;
    
    @Schema(description = "端口")
    private String port;
    
    @Schema(description = "创建时间", example = "1")
    private Long creatorTime;
    
    @Schema(description = "创建人")
    @JSONField(name = "creatorUserId")
    private String creatorUser;
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "修改时间")
    private Long lastModifyTime;
    
    @Schema(description = "修改用户")
    @JSONField(name = "lastModifyUserId")
    private String lastModifyUser;
    
    @Schema(description = "有效标志")
    private Integer enabledMark;
    
    @Schema(description = "排序码")
    private Long sortCode;
    
    @Schema(description = "数量")
    private Long num;
    
    @Schema(description = "子节点")
    private List<DbLinkListVO> children;
}

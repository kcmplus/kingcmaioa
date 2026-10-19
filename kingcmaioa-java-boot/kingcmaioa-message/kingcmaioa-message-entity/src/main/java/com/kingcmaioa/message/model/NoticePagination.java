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
package com.kingcmaioa.message.model;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 分页模型
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class NoticePagination extends Pagination {
    
    @Schema(description = "类型")
    private List<String> type;
    
    @Schema(description = "状态")
    private List<Integer> enabledMark;
    
    @Schema(description = "创建人")
    private List<String> creatorUser;
    
    @Schema(description = "发布人")
    private List<String> releaseUser;
    
    @Schema(description = "发布时间")
    private List<Long> releaseTime;
    
    @Schema(description = "创建时间")
    private List<Long> creatorTime;
    
    @Schema(description = "过期时间")
    private List<Long> expirationTime;
}

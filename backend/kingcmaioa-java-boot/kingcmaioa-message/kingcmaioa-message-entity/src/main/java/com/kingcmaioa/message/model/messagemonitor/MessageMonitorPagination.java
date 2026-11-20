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
package com.kingcmaioa.message.model.messagemonitor;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2022-08-22
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MessageMonitorPagination extends Pagination {
    
    @Schema(description = "selectKey")
    private String selectKey;
    
    @Schema(description = "json")
    private String json;
    
    @Schema(description = "数据类型")
    private String dataType;
    
    @Schema(description = "特殊查询json")
    private String superQueryJson;
    
    /**
     * 消息来源
     */
    @Schema(description = "消息来源")
    private String messageSource;
    
    /**
     * 消息类型
     */
    @Schema(description = "消息类型")
    private String messageType;
    
    /**
     * 关键词
     */
    @Schema(description = "关键词")
    private String keyword;
    
    /**
     * 发送时间（开始时间）
     */
    @Schema(description = "发送时间")
    private String startTime;
    
    /**
     * 接收时间
     */
    @Schema(description = "接收时间")
    private String endTime;
    
    /**
     * 菜单id
     */
    @Schema(description = "菜单id")
    private String menuId;
    
    @Schema(description = "业务类别")
    private String category;
    
    @Schema(description = "发送方式")
    private Integer sendType;
    
    @Schema(description = "状态")
    private Integer status;
    
}

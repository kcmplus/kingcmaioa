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
package com.kingcmaioa.base.model.synthird;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 同步统计信息模型
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/5/10 11:21
 */
@Data
public class SynThirdTotal {
    
    /**
     * 同步类型
     */
    @Schema(description = "同步类型")
    private String synType;
    
    /**
     * 记录总数
     */
    @Schema(description = "记录总数")
    private Integer recordTotal;
    
    /**
     * 同步成功记录数
     */
    @Schema(description = "同步成功记录数")
    private Long synSuccessCount;
    
    /**
     * 同步失败记录数
     */
    @Schema(description = "同步失败记录数")
    private Long synFailCount;
    
    /**
     * 未同步记录数
     */
    @Schema(description = "未同步记录数")
    private Long unSynCount;
    
    /**
     * 最后同步时间
     */
    @Schema(description = "最后同步时间")
    private Date synDate;
    
}

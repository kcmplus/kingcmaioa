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
package com.kingcmaioa.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author KINGCMAIOA开发平台组
 * @version v5.2.0
 * @copyright 高玥贸易有限公司
 * @date 2025/2/21 9:49:27
 */
@Data
@Schema(description = "对话记录")
public class AiHisVo {
    
    @Schema(description = "记录id")
    private String id;
    
    @Schema(description = "问题内容")
    private String questionText;
    
    @Schema(description = "对话内容")
    private String content;
    
    @Schema(description = "类型：0-ai，1-用户")
    private Integer type;
    
    @Schema(description = "创建时间")
    private Long creatorTime;
}

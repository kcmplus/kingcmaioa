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
package com.kingcmaioa.onlinedev.model.log;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 数据日志查询参数
 *
 * @author 开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/29 14:51:39
 */
@Data
@Schema(description = "数据日志查询参数")
public class VisualLogVo {
    
    @Schema(description = "模板id")
    private String modelId;
    
    @Schema(description = "数据id")
    private String dataId;
    
    @Schema(description = "日志类型：0-新建，1-编辑")
    private Integer type;
    
    @Schema(description = "日志内容")
    private String dataLog;
    
    @Schema(description = "创建时间")
    private String creatorTime;
    
    @Schema(description = "创建人名称")
    private String creatorUserName;
    
    @Schema(description = "创建人id")
    private String creatorUserId;
    
    @Schema(description = "创建人头像")
    private String headIcon;
}

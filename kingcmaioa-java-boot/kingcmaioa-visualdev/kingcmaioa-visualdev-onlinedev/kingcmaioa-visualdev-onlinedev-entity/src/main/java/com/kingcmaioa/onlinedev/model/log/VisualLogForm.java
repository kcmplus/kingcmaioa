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
import com.kingcmaioa.base.model.VisualLogModel;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 日志存储模型
 *
 * @author 开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/27 16:05:28
 */
@Data
@Schema(description = "控件类型")
@Builder
public class VisualLogForm {
    
    @Schema(description = "修改内容")
    List<VisualLogModel> listLog;
    
    @Schema(description = "功能id")
    private String modelId;
    
    @Schema(description = "数据id")
    private String dataId;
    
    @Schema(description = "旧数据")
    private Map<String, Object> oldData;
    
    @Schema(description = "新数据")
    private Map<String, Object> newData;
    
    @Schema(description = "动作类型：0-新增，1-修改")
    private Integer type;
}

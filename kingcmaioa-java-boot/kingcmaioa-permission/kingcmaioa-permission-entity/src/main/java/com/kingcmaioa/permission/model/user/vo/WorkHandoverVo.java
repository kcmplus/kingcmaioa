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
package com.kingcmaioa.permission.model.user.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.model.FlowWorkModel;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 工作交接展示
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/4/3 11:48:33
 */
@Data
@Schema(description = "工作交接")
@AllArgsConstructor
public class WorkHandoverVo {
    
    @Schema(description = "流程列表")
    private List<FlowWorkModel> flow = new ArrayList<>();
    
    @Schema(description = "流程实例")
    private List<FlowWorkModel> flowTask = new ArrayList<>();
    
    @Schema(description = "流程列表")
    private List<FlowWorkModel> app = new ArrayList<>();
    
    @Schema(description = "是否有应用交接权限")
    private Boolean isAppShow = false;
}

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
package com.kingcmaioa.base.model.flow;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.model.TransferModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "自定义按钮发起审批参数对象")
public class FlowLaunchModel {
    
    @Schema(description = "流程大id")
    private String template;
    
    @Schema(description = "按钮编码")
    private String btnCode;
    
    @Schema(description = "是否当前用户")
    private Integer currentUser;
    
    @Schema(description = "是否自定义用户")
    private Integer customUser;
    
    @Schema(description = "是否校验发起杈限")
    private Boolean hasPermission = false;
    
    @Schema(description = "自定义列表")
    private List<String> initiator;
    
    @Schema(description = "数据列表")
    private List<List<TransferModel>> dataList;
}

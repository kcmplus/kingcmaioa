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
package com.kingcmaioa.onlinedev.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
@Data
@Schema(description = "功能数据创建表单")
public class VisualdevModelDataCrForm {
    
    @Schema(description = "判断新增")
    private String id;
    
    @Schema(description = "引擎主键")
    private String flowId;
    
    @Schema(description = "数据内容")
    private String data;
    
    @Schema(description = "状态")
    private String status;
    
    @Schema(description = "流程候选人列表")
    private Map<String, List<String>> candidateList;
    
    @Schema(description = "流程紧急度")
    private Integer flowUrgent = 1;
    
    @Schema(description = "是否外链")
    private Boolean isLink = false;
    
    @Schema(description = "菜单id")
    private String menuId;
}

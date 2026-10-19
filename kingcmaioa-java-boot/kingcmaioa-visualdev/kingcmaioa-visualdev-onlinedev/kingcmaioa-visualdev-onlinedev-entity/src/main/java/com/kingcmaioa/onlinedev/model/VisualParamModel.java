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
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
@Schema(description = "在线方法接口变量")
public class VisualParamModel {
    
    private String menuId;
    
    private VisualDevJsonModel visualDevJsonModel;
    
    private PaginationModel pagination;
    
    private UserInfo userInfo;
    
    private VisualdevEntity visualdevEntity;
    
    private Map<String, Object> data;
    
    private List<Map<String, Object>> dataList;
    
    private String id;
    
    @Schema(description = "是否外链")
    @Builder.Default
    private Boolean isLink = false;
    
    @Schema(description = "子表仅修改")
    @Builder.Default
    private Boolean isUpload = false;
    
    @Schema(description = "子表仅修改")
    @Builder.Default
    private Boolean onlyUpdate = false;
}

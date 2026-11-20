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
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OnlineInfoModel {
    
    /**
     * 是否需要关联表单字段
     */
    private boolean needRlationFiled = false;
    
    /**
     * 是否转换
     */
    private boolean needSwap = false;
    
    /**
     * 存储字段
     */
    private String propsValue;
    
    @Schema(description = "解析后字段")
    private List<FormAllModel> formAllModel;
    
    @Schema(description = "菜单id")
    private String menuId;
}

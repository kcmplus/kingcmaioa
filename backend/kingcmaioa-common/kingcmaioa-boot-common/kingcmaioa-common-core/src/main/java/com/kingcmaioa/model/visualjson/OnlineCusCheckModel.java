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
package com.kingcmaioa.model.visualjson;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OnlineCusCheckModel {
    
    private List<String> ableDepIds = new ArrayList<>();
    
    private List<String> ableComIds = new ArrayList<>();
    
    private List<String> ableComIdsStr = new ArrayList<>();
    
    private List<String> ableGroupIds = new ArrayList<>();
    
    private List<String> ablePosIds = new ArrayList<>();
    
    private List<String> ableRoleIds = new ArrayList<>();
    
    private List<String> ableUserIds = new ArrayList<>();
    
    private List<String> ableSystemIds = new ArrayList<>();
    
    private List<String> ableIds = new ArrayList<>();
    
    /**
     * 数据
     */
    private List<String> dataList = new ArrayList<>();
    
    /**
     * 控件类型
     */
    private String controlType;
}

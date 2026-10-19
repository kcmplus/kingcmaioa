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
package com.kingcmaioa.base.model.online;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 可视化菜单对象
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/4/6
 */
@Data
public class VisualMenuModel {
    
    /**
     * 功能id
     */
    private String id;
    
    /**
     * pc 按钮配置
     */
    private PerColModels pcPerCols;
    
    /**
     * app 按钮配置
     */
    private PerColModels appPerCols;
    
    /**
     * 功能名
     */
    private String fullName;
    
    /**
     * 功能编码
     */
    private String enCode;
    
    private Integer pc;
    
    private Integer app;
    
    private List<String> pcModuleParentId;
    
    private List<String> appModuleParentId;
    
    private String pcSystemId;
    
    private String appSystemId;
    
    private Integer type;
    
    /**
     * 参考 visualdevEntity 页面类型（1、纯表单，2、表单加列表，4、数据视图）
     */
    private Integer webType;
    
    /**
     * 按钮权限
     */
    private List<Integer> pcAuth = new ArrayList<>();
    
    /**
     * 列表权限
     */
    private List<Integer> appAuth = new ArrayList<>();
    
    @Schema(description = "web页面地址")
    private String webAddress;
    
    @Schema(description = "app页面地址")
    private String appAddress;
}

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
import com.kingcmaioa.model.visualjson.TableFields;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalInfo;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalVo;
import lombok.Data;

import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
@Data
public class DataInfoVO {
    
    private String id;
    
    private String formData;
    
    private String columnData;
    
    private String appColumnData;
    
    private String webType;
    
    private String flowTemplateJson;
    
    private String flowEnCode;
    
    private String flowId;
    
    private String fullName;
    
    private Integer enableFlow;
    
    private Integer type;
    
    private String urlAddress;
    
    private String enCode;
    
    private String appUrlAddress;
    
    private String interfaceId;
    
    @Schema(description = "个性化视图列表")
    private List<VisualPersonalVo> personalList;
    
    @Schema(description = "个性化视图默认视图")
    private VisualPersonalInfo defaultView;
    
    @Schema(description = "存字段列表")
    private List<TableFields> propsValueList;
}

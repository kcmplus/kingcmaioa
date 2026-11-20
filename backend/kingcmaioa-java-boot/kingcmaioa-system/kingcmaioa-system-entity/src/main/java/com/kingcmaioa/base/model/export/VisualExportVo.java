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
package com.kingcmaioa.base.model.export;

import lombok.Data;

/**
 * 功能设计导入导出模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/7/15
 */
@Data
public class VisualExportVo {
    
    private String id;
    
    private String description;
    
    private String sortCode;
    
    private String enabledMark;
    
    private String creatorTime;
    
    private String creatorUser;
    
    private String lastModifyTime;
    
    private String lastModifyUser;
    
    private String deleteMark;
    
    private String deleteTime;
    
    private String deleteUserId;
    
    private String fullName;
    
    private String enCode;
    
    private String state;
    
    private String type;
    
    private String tables;
    
    private String category;
    
    private String formData;
    
    private String columnData;
    
    private String appColumnData;
    
    private String dbLinkId;
    
    private String webType;
    
    private String flowTemplateJson;
    
    private String modelType;
    
    private String enableFlow;
    
    private String interfaceId;
    
    private String interfaceParam;
    
    //以下系统表单属性
    private String urlAddress;
    
    private String appUrlAddress;
    
    private String interfaceUrl;
    
    private String webAddress;
    
    private String appAddress;
    
    private String buttonData;
    
    private String appButtonData;
    
    private String systemId;
    
    //别名
    private String aliasListJson;
}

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

import java.util.Date;

/**
 * 门户导入导出
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/7/15
 */
@Data
public class PortalExportDataVo {
    
    private String id;
    
    private String description;
    
    private Long sortCode;
    
    private Integer enabledMark;
    
    private Date creatorTime;
    
    private String creatorUser;
    
    private Date lastModifyTime;
    
    private String lastModifyUser;
    
    private Integer deleteMark;
    
    private Date deleteTime;
    
    private String deleteUserId;
    
    private String fullName;
    
    private String enCode;
    
    private String category;
    
    private String formData;
    
    private Integer type;
    
    private String customUrl;
    
    private Integer linkType;
    
    private String modelType;
    
    private Integer enabledLock;
    
    private String systemId;
}

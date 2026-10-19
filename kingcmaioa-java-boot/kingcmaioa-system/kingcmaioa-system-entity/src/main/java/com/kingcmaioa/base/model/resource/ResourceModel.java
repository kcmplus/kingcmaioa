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
package com.kingcmaioa.base.model.resource;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 资源
 */
@Data
public class ResourceModel implements Serializable {
    
    private String id;
    
    private String fullName;
    
    private String enCode;
    
    private String conditionJson;
    
    private String conditionText;
    
    private Integer allData;
    
    private String moduleId;
    
    private String matchLogic;
    
    private String objectId;
    
    private String icon;
    
    private String parentId;
    
    private String systemId;
    
    private Long sortCode = 999999L;
    
    private Long creatorTime;
    
    private Date creatorTimes;
    
    public void setCreatorTimes(Date creatorTimes) {
        this.creatorTimes = creatorTimes;
        if (creatorTimes != null && this.creatorTime == null) {
            this.creatorTime = creatorTimes.getTime();
        }
    }
    
    public void setCreatorTime(Long creatorTime) {
        this.creatorTime = creatorTime;
        if (creatorTime != null && this.creatorTimes == null) {
            this.creatorTimes = new Date(creatorTime);
        }
    }
}

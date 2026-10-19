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
package com.kingcmaioa.model;

import lombok.Data;

import java.util.Date;

@Data
public class AppDataInfoModel {
    
    /**
     * 单据主键
     */
    private String id;
    
    /**
     * 对象类型
     */
    private String objectType;
    
    /**
     * 对象主键
     */
    private String objectId;
    
    /**
     * 数据
     */
    private String objectData;
    
    /**
     * 描述
     */
    private String description;
    
    /**
     * 有效标志
     */
    private Integer enabledMark;
    
    /**
     * 创建时间
     */
    private Date creatorTime;
    
    /**
     * 创建用户
     */
    private String creatorUserId;
    
    /**
     * 删除时间
     */
    private Date deleteTime;
    
    /**
     * 删除用户
     */
    private String deleteUserId;
    
    /**
     * 删除标志
     */
    private Integer deleteMark;
    
    /**
     * 关联系统id
     */
    private String systemId;
}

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
package com.kingcmaioa.permission.model.socails;

import lombok.Data;

import java.util.Date;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/7/14 11:02:42
 */
@Data
public class SocialsUserModel {
    
    /**
     * 主键
     */
    private String id;
    
    /**
     * 系统用户id
     */
    private String userId;
    
    /**
     * 第三方类型
     */
    private String socialType;
    
    /**
     * 第三方uuid
     */
    private String socialId;
    
    /**
     * 第三方账号
     */
    private String socialName;
    
    /**
     * 创建时间
     */
    private Date creatorTime;
    
    /**
     * 描述
     */
    private String description;
}

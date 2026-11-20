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
package com.kingcmaioa.base.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 应用置顶Entity
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2025-09-05
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_system_top")
public class SystemTopEntity extends SuperEntity<String> {
    
    /**
     * 用户id
     */
    @TableField("F_USER_ID")
    private String userId;
    
    /**
     * 用户身份id
     */
    @TableField("F_STAND_ID")
    private String standId;
    
    /**
     * 对象主键
     */
    @TableField("F_OBJECT_ID")
    private String objectId;
    
    /**
     * 置顶类型（home-首页，appCenter-应用中心）
     */
    @TableField("F_TYPE")
    private String type;
}

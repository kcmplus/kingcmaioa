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
 * 系统
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_system")
public class SystemEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 系统名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 系统编号
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 门户数组
     */
    @TableField("F_PORTAL_ID")
    private String portalId;
    
    /**
     * app门户数组
     */
    @TableField("F_APP_PORTAL_ID")
    private String appPortalId;
    
    /**
     * 系统图标
     */
    @TableField("F_ICON")
    private String icon;
    
    /**
     * 是否是主系统（0-不是，1-是）
     */
    @TableField("F_IS_MAIN")
    private Integer isMain;
    
    /**
     * 扩展属性
     */
    @TableField("F_PROPERTY_JSON")
    private String propertyJson;
    
    /**
     * 偏好配置
     */
    @TableField("F_PREFERENCE_JSON")
    private String preferenceJson;
    
    /**
     * 图标背景色
     */
    @TableField("F_BACKGROUND_COLOR")
    private String backgroundColor;
    
    /**
     * 所属用户
     */
    @TableField("F_USER_ID")
    private String userId;
    
    /**
     * 授权id列表
     */
    @TableField("F_AUTHORIZE_ID")
    private String authorizeId;
    
    @TableField("F_TAG_ID")
    private String tagId;
    
}

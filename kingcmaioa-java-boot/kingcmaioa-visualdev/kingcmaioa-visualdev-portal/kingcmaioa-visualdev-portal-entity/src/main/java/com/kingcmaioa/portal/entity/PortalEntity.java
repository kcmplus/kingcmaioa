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
package com.kingcmaioa.portal.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 门户
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_portal")
public class PortalEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    @Schema(description = "名称")
    @TableField("F_FULL_NAME")
    private String fullName;
    
    @Schema(description = "编码")
    @TableField("F_EN_CODE")
    private String enCode;
    
    @Schema(description = "分类(数据字典维护)")
    @TableField("F_CATEGORY")
    private String category;
    
    @Schema(description = "类型(0-页面设计,1-自定义路径)")
    @TableField("F_TYPE")
    private Integer type;
    
    @Schema(description = "静态页面路径")
    @TableField("F_CUSTOM_URL")
    private String customUrl;
    
    @Schema(description = "类型(0-页面,1-外链)")
    @TableField("F_LINK_TYPE")
    private Integer linkType;
    
    @TableField("F_STATE")
    private Integer state;
    
    @Schema(description = "移动锁定(0-未锁定,1-锁定)")
    @TableField("F_ENABLED_LOCK")
    private Integer enabledLock;
    
    /**
     * 发布时勾选平台类型
     */
    @TableField("F_PLATFORM_RELEASE")
    private String platformRelease;
    
    @TableField("F_SYSTEM_ID")
    private String systemId;
}

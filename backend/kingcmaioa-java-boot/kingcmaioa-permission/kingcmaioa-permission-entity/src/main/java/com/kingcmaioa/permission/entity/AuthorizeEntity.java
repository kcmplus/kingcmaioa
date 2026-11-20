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
package com.kingcmaioa.permission.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 操作权限
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright KINGCMAIOA信息技AuthorizeController术有限公司
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_authorize")
public class AuthorizeEntity extends SuperExtendEntity<String> {
    
    /**
     * 项目类型: 角色、岗位：module、column、button、resource、portal 身份：role、position
     */
    @TableField("f_item_type")
    private String itemType;
    
    /**
     * 项目主键
     */
    @TableField("f_item_id")
    private String itemId;
    
    /**
     * 对象类型： 角色、岗位、身份 role、position、standing
     */
    @TableField("f_object_type")
    private String objectType;
    
    /**
     * 对象主键
     */
    @TableField("f_object_id")
    private String objectId;
    
}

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

import java.io.Serializable;

/**
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/6/20 10:02:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_language")
public class BaseLangEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {
    
    /**
     * 翻译标记id
     */
    @TableField("f_group_id")
    private String groupId;
    
    /**
     * 翻译标记
     */
    @TableField("f_en_code")
    private String enCode;
    
    /**
     * 语种翻译内容
     */
    @TableField("f_full_name")
    private String fullName;
    
    /**
     * 语种
     */
    @TableField("f_language")
    private String language;
    
    /**
     * 类别:0-客户端，1-java服务端，2-net服务端，
     */
    @TableField("f_type")
    private Integer type;
}

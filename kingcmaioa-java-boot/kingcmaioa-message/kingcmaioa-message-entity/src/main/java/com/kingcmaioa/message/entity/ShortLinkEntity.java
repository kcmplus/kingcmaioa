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
package com.kingcmaioa.message.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 *
 * 短信变量表
 *
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2022-08-18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_msg_short_link")
public class ShortLinkEntity extends SuperExtendEntity.SuperExtendEnabledEntity<String> {
    
    /**
     * 短链接
     **/
    @TableField("f_short_link")
    private String shortLink;
    
    /**
     * PC端链接
     **/
    @TableField("f_real_pc_link")
    private String realPcLink;
    
    /**
     * App端链接
     **/
    @TableField("f_real_app_link")
    private String realAppLink;
    
    /**
     * 流程内容
     **/
    @TableField("f_body_text")
    private String bodyText;
    
    /**
     * 是否点击后失效
     **/
    @TableField("f_is_used")
    private Integer isUsed;
    
    /**
     * 点击次数
     **/
    @TableField("f_click_num")
    private Integer clickNum;
    
    /**
     * 失效次数
     **/
    @TableField("f_unable_num")
    private Integer unableNum;
    
    /**
     * 失效时间
     **/
    @TableField("f_unable_time")
    private Date unableTime;
    
    /**
     * 用户id
     **/
    @TableField("f_user_id")
    private String userId;
}

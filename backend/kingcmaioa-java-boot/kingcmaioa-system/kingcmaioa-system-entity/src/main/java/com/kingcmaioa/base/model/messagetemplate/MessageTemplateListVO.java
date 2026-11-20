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
package com.kingcmaioa.base.model.messagetemplate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 消息模板
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-12-09
 */
@Data
public class MessageTemplateListVO implements Serializable {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "消息类型")
    private String category;
    
    @Schema(description = "模板名称")
    private String fullName;
    
    @Schema(description = "创建人")
    private String creatorUser;
    
    @Schema(description = "创建时间")
    private Date creatorTime;
    
    @Schema(description = "修改时间")
    private Date lastModifyTime;
    
    /**
     * 通知方式
     */
    @Schema(description = "通知方式")
    private String noticeMethod;
    
    /**
     * 标题
     */
    @Schema(description = "标题")
    private String title;
    
    /**
     * 内容
     */
    @Schema(description = "内容")
    private String content;
    
    /**
     * 有效标志
     */
    @Schema(description = "有效标志")
    private Integer enabledMark;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "是否站内信")
    @JsonIgnore
    private Integer isStationLetter;
    
    @Schema(description = "是否邮件")
    @JsonIgnore
    private Integer isEmail;
    
    @Schema(description = "是否微信")
    @JsonIgnore
    private Integer isWecom;
    
    @Schema(description = "是否钉钉")
    @JsonIgnore
    private Integer isDingTalk;
    
    @Schema(description = "是否短信")
    @JsonIgnore
    private Integer isSms;
    
    @Schema(description = "创建用户")
    @JsonIgnore
    private String creatorUserId;
}

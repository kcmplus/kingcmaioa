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
package com.kingcmaioa.message.model.messagetemplateconfig;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.message.entity.MsgVariableEntity;
import com.kingcmaioa.message.entity.TemplateParamEntity;
import lombok.Data;

import java.util.List;

/**
 *
 *
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2022-08-18
 */
@Data
public class MessageTemplateConfigInfoVO {
    
    /**
     * 主键
     **/
    @Schema(description = "主键")
    @JsonProperty("id")
    private String id;
    
    /**
     * 名称
     **/
    @Schema(description = "名称")
    @JsonProperty("fullName")
    private String fullName;
    
    /**
     * 编码
     **/
    @Schema(description = "编码")
    @JsonProperty("enCode")
    private String enCode;
    
    /**
     * 模板类型
     **/
    @Schema(description = "模板类型")
    @JsonProperty("templateType")
    private String templateType;
    
    /**
     * 业务类别
     **/
    @Schema(description = "业务类别")
    @JsonProperty("category")
    private List<String> category;
    
    /**
     * 消息类型
     **/
    @Schema(description = "消息类型")
    @JsonProperty("messageType")
    private String messageType;
    
    /**
     * 排序
     **/
    @Schema(description = "排序")
    @JsonProperty("sortCode")
    private Integer sortCode;
    
    /**
     * 状态
     **/
    @Schema(description = "状态")
    @JsonProperty("enabledMark")
    private Integer enabledMark;
    
    /**
     * 说明
     **/
    @Schema(description = "说明")
    @JsonProperty("description")
    private String description;
    
    /**
     * 消息标题
     **/
    @Schema(description = "消息标题")
    @JsonProperty("title")
    private String title;
    
    /**
     * 消息内容
     **/
    @Schema(description = "消息内容")
    @JsonProperty("content")
    private String content;
    
    /**
     * 模板编号
     **/
    @Schema(description = "模板编号")
    @JsonProperty("templateCode")
    private String templateCode;
    
    /**
     * 跳转方式 （1：小程序，2：页面）
     **/
    @Schema(description = "跳转方式 （1：小程序，2：页面）")
    @JsonProperty("wxSkip")
    private String wxSkip;
    
    /**
     * 关联小程序id
     **/
    @Schema(description = "关联小程序id")
    @JsonProperty("xcxAppId")
    private String xcxAppId;
    
    /**
     * 创建时间
     **/
    @Schema(description = "创建时间")
    @JsonProperty("creatorTime")
    private Long creatorTime;
    
    /**
     * 创建人员
     **/
    @Schema(description = "创建人员")
    @JsonProperty("creatorUserId")
    private String creatorUserId;
    
    /**
     * 修改时间
     **/
    @Schema(description = "修改时间")
    @JsonProperty("lastModifyTime")
    private Long lastModifyTime;
    
    /**
     * 修改人员
     **/
    @Schema(description = "修改人员")
    @JsonProperty("lastModifyUserId")
    private String lastModifyUserId;
    
    /**
     * 子表数据
     **/
    @Schema(description = "子表数据")
    @JsonProperty("templateParamList")
    private List<TemplateParamEntity> templateParamList;
    
    /**
     * 子表数据
     **/
    @Schema(description = "子表数据")
    @JsonProperty("msgVariableEntityList")
    private List<MsgVariableEntity> msgVariableEntityList;
    
    @Schema(description = "邮件类型 0-模板，1-自定义")
    private Integer emailType;
    
    @Schema(description = "模版名称")
    private String templateName;
    
    @Schema(description = "模版id")
    private String templateId;
    
    private String categoryName;
    
    private List variableList;
    
    private Boolean disabled;
    
}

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
package com.kingcmaioa.model.document;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.model.tag.TagInfoVo;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class DocumentListVO {
    
    @Schema(description = "主键id")
    private String id;
    
    @Schema(description = "文件夹名称")
    private String fullName;
    
    @Schema(description = "文档分类(0-文件夹，1-文件)")
    private Integer type;
    
    @Schema(description = "创建日期")
    private Date creatorTime;
    
    @Schema(description = "是否分享")
    private Integer isShare;
    
    @Schema(description = "大小")
    private String fileSize;
    
    @Schema(description = "父级Id")
    private String parentId;
    
    @Schema(description = "后缀名")
    private String fileExtension;
    
    @Schema(description = "文档下载地址")
    private String uploaderUrl;
    
    @Schema(description = "文件路径")
    private String filePath;
    
    @Schema(description = "是否支持预览")
    private String isPreview;
    
    @Schema(description = "创建用户Id")
    private String creatorUserId;
    
    @Schema(description = "创建用户名称")
    private String creatorUserName;
    
    @Schema(description = "创建用户账户")
    private String creatorUserAccount;
    
    @Schema(description = "共享时间")
    private Date shareTime;
    
    @Schema(description = "标签信息")
    private List<TagInfoVo> tags;
    
    @Schema(description = "文件位置")
    private String fileLocation;
    
    @Schema(description = "排序码")
    private Long sortCode;
}

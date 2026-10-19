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
package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 知识文档
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_document")
public class DocumentEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 文档父级
     */
    @TableField("F_PARENT_ID")
    private String parentId;
    
    /**
     * 文档分类
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 文件名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 文件路径
     */
    @TableField("F_FILE_PATH")
    private String filePath;
    
    /**
     * 文件大小
     */
    @TableField("F_FILE_SIZE")
    private String fileSize;
    
    /**
     * 文件后缀
     */
    @TableField("F_FILE_EXTENSION")
    private String fileExtension;
    
    /**
     * 阅读数量
     */
    @TableField("F_READ_COUNT")
    private Integer readCount;
    
    /**
     * 是否共享
     */
    @TableField("F_IS_SHARE")
    private Integer isShare;
    
    /**
     * 共享时间
     */
    @TableField("F_SHARE_TIME")
    private Date shareTime;
    
    /**
     * 文档下载地址
     */
    @TableField("F_UPLOAD_URL")
    private String uploaderUrl;
    
    @TableField("F_TAG_ID")
    private String tagId;
}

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

/**
 * @author KINGCMAIOA
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_file")
public class FileEntity extends SuperExtendEntity<String> {
    
    /**
     * 文件编辑版本
     */
    @TableField("f_file_version")
    private String fileVersionId;
    
    /**
     * 文件名
     */
    @TableField("f_file_name")
    private String fileName;
    
    /**
     * 文件上传方式
     */
    @TableField("f_type")
    private String type;
    
    /**
     * 上传的url
     */
    @TableField("f_url")
    private String url;
    
    /**
     * 上次文件版本
     */
    @TableField("f_old_file_version_id")
    private String oldFileVersionId;
}

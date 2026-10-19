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
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
@Data
@TableName("report_template")
public class ReportEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {

    /**
     * 主版本
     */
    @TableField("f_version_id")
    private String versionId;

    /**
     * 名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;

    /**
     * 编码
     */
    @TableField("F_EN_CODE")
    private String enCode;

    /**
     * 分类
     */
    @TableField("F_CATEGORY")
    private String category;

    /**
     * 导出
     */
    @TableField("F_ALLOW_EXPORT")
    private Integer allowExport;

    /**
     * 打印
     */
    @TableField("F_ALLOW_PRINT")
    private Integer allowPrint;

    /**
     * 水印印
     */
    @TableField("F_ALLOW_WATERMARK")
    private Integer allowWatermark;

    /**
     * 水印配置
     */
    @TableField("F_WATERMARK_CONFIG")
    private String watermarkConfig;

    /**
     * 发布时勾选平台类型
     */
    @TableField("F_PLATFORM_RELEASE")
    private String platformRelease;

    @TableField("F_SYSTEM_ID")
    private String systemId;

}

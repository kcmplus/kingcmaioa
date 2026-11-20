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
package com.kingcmaioa.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/31 17:41
 */
@Data
public class TenantLinkModel implements Serializable {
    /**
     * id
     */
    @Schema(description ="主键")
    public String id;

    /**
     * 数据库名
     */
    @Schema(description ="数据库名")
    public String serviceName;

    /**
     * 用户名
     */
    @Schema(description ="用户名")
    public String userName;

    /**
     * 端口
     */
    @Schema(description ="端口")
    public String port;

    /**
     * 连接名称
     */
    @Schema(description ="连接名称")
    public String fullName;

    /**
     * 主机地址
     */
    @Schema(description ="主机地址")
    public String host;

    /**
     * 密码
     */
    @Schema(description ="密码")
    public String password;


    /**
     * 模式
     */
    @Schema(description ="模式")
    public String dbSchema;


    /**
     * 连接配置（0：主，1：从）
     */
    @Schema(description ="连接配置")
    public Integer configType;

    /**
     * 自定义连接语句
     */
    @Schema(description ="自定义连接语句")
    public String connectionStr;

    /**
     * 数据库类型
     */
    @Schema(description ="数据库类型")
    public String dbType;
}

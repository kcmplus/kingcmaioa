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

import java.io.Serializable;

/**
 * 租户数据连接
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/4/1 9:31
 */
@Data
@TableName("base_tenant_link")
public class TenantLinkEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {

    @TableField("f_full_name")
    private String fullName;

    @TableField("f_config_type")
    private Integer configType;

    @TableField("f_host")
    private String host;

    @TableField("f_port")
    private Integer port;

    @TableField("f_user_name")
    private String userName;

    @TableField("f_password")
    private String password;

    @TableField("f_service_name")
    private String serviceName;

    @TableField("f_db_schema")
    private String dbSchema;

    @TableField("f_table_space")
    private String tableSpace;

    @TableField("f_oracle_param")
    private String oracleParam;

    @TableField("f_connection_str")
    private String connectionStr;

    @TableField("f_db_type")
    private String dbType;

}

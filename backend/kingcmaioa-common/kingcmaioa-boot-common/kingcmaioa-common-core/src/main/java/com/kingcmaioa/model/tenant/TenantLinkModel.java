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
package com.kingcmaioa.model.tenant;

import cn.hutool.core.annotation.Alias;
import cn.hutool.core.bean.BeanUtil;
import lombok.Data;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/31 17:41
 */
@Data
public class TenantLinkModel {
    
    /**
     * id
     */
    private String id;
    
    /**
     * 数据库名
     */
    @Alias("dbName")
    private String serviceName;
    
    /**
     * 用户名
     */
    private String userName;
    
    /**
     * 端口
     */
    private String port;
    
    /**
     * 连接名称
     */
    private String fullName;
    
    /**
     * 主机地址
     */
    private String host;
    
    /**
     * 密码
     */
    private String password;
    
    /**
     * 模式
     */
    private String dbSchema;
    
    /**
     * 连接配置（0：主，1：从）
     */
    private Integer configType;
    
    /**
     * 数据库类型
     */
    private String dbType;
    
    /**
     * 自定义连接语句
     */
    @Alias("prepareUrl")
    private String connectionStr;
    
    /**
     * 扩展参数
     */
    private String oracleParam;
    
    public <T> T toDbLink(T obj) {
        BeanUtil.copyProperties(this, obj);
        return obj;
    }
}

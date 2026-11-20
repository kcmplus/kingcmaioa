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
package com.kingcmaioa.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

@ConfigurationProperties(prefix = RegisterAddressProperty.PREFIX)
@Getter
@Component
public class RegisterAddressProperty {
    
    public static final String PREFIX = "xxl.job.admin";
    
    /**
     * 获取执行器列表
     */
    @Setter
    private String accessToken;
    
    /**
     * 调度服务器地址
     */
    private String addresses;
    
    /**
     * 获取执行器列表
     */
    private String handleQueryAddress;
    
    /**
     * 通过任务日志列表
     */
    private String logQueryAddress;
    
    /**
     * 获取任务列表数据
     */
    private String taskListAddress;
    
    /**
     * 获取任务详情
     */
    private String taskInfoAddress;
    
    /**
     * 保存任务调度
     */
    private String taskSaveAddress;
    
    /**
     * 修改任务调度
     */
    private String taskUpdateAddress;
    
    /**
     * 删除任务调度
     */
    private String taskRemoveAddress;
    
    public void setAddresses(String addresses) {
        Assert.hasText(addresses, "adminAddress must not be null or empty");
        this.addresses = addresses.endsWith("/") ? addresses : addresses + "/";
        String baseApi = this.addresses + "api/extend/";
        this.handleQueryAddress = baseApi + "queryHandlerList";
        this.logQueryAddress = baseApi + "queryLogList";
        this.taskListAddress = baseApi + "queryTaskList";
        this.taskInfoAddress = baseApi;
        this.taskSaveAddress = this.taskInfoAddress;
        this.taskUpdateAddress = this.taskInfoAddress;
        this.taskRemoveAddress = this.taskInfoAddress;
    }
}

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
package com.kingcmaioa.base.service;

import com.kingcmaioa.base.entity.EmailConfigEntity;
import com.kingcmaioa.base.entity.SysConfigEntity;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.model.SocialsSysConfig;

import java.util.List;

/**
 * 系统配置
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface SysconfigService extends SuperService<SysConfigEntity> {
    
    /**
     * 列表
     *
     * @param type 类型
     * @return ignore
     */
    List<SysConfigEntity> getList(String type);
    
    /**
     * 信息
     *
     * @return ignore
     */
    BaseSystemInfo getWeChatInfo();
    
    /**
     * 获取系统配置信息
     *
     * @return ignore
     */
    BaseSystemInfo getSysInfo();
    
    /**
     * 保存系统配置
     *
     * @param entitys 实体对象
     */
    void save(List<SysConfigEntity> entitys);
    
    /**
     * 保存公众号配置
     *
     * @param entitys 实体对象
     * @return ignore
     */
    boolean saveMp(List<SysConfigEntity> entitys);
    
    /**
     * 保存企业号配置
     *
     * @param entitys 实体对象
     */
    void saveQyh(List<SysConfigEntity> entitys);
    
    /**
     * 邮箱验证
     *
     * @param configEntity ignore
     * @return ignore
     */
    String checkLogin(EmailConfigEntity configEntity);
    
    /**
     * 根据key获取value
     *
     */
    String getValueByKey(String keyStr);
    
    /**
     * 获取第三方同步配置
     *
     */
    SocialsSysConfig getSocialsConfig();
    
    /**
     * 保存第三方同步配置
     *
     */
    void saveSocials(List<SysConfigEntity> entitys);
    
    void saveDepartment(String type, String department);
    
    SocialsSysConfig getSysConfig();
    
}

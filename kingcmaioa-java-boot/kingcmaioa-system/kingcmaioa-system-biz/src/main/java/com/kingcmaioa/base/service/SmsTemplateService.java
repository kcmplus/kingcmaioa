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

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.SmsModel;
import com.kingcmaioa.base.entity.SmsTemplateEntity;

import java.util.List;

/**
 * @author Administrator
 * @description 针对表【base_sms_template】的数据库操作Service
 * @createDate 2021-12-09 10:12:52
 */
public interface SmsTemplateService extends SuperService<SmsTemplateEntity> {
    
    /**
     * 列表（不分页）
     *
     */
    List<SmsTemplateEntity> getList(String keyword);
    
    /**
     * 列表
     *
     * @param pagination 条件
     * @return 单据规则列表
     */
    List<SmsTemplateEntity> getList(Pagination pagination);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return 单据规则
     */
    SmsTemplateEntity getInfo(String id);
    
    /**
     * 创建
     *
     * @param entity 实体
     */
    void create(SmsTemplateEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, SmsTemplateEntity entity);
    
    /**
     * 删除
     *
     * @param entity 实体
     */
    void delete(SmsTemplateEntity entity);
    
    /**
     * 判断模板编号是否重复
     *
     */
    boolean isExistByTemplateName(String templateName, String id);
    
    /**
     * 判断模板编号是否重复
     *
     */
    boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 获取短信配置
     *
     */
    SmsModel getSmsConfig();
}

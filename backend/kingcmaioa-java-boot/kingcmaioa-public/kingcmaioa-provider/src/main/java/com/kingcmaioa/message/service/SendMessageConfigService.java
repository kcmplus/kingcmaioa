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
package com.kingcmaioa.message.service;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.SendConfigTemplateEntity;
import com.kingcmaioa.message.entity.SendMessageConfigEntity;
import com.kingcmaioa.message.model.sendmessageconfig.SendMessageConfigForm;
import com.kingcmaioa.message.model.sendmessageconfig.SendMessageConfigPagination;

import java.util.List;

/**
 * 消息发送配置 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-19
 */
public interface SendMessageConfigService extends SuperService<SendMessageConfigEntity> {
    
    List<SendMessageConfigEntity> getList(SendMessageConfigPagination sendMessageConfigPagination, String dataType);
    
    List<SendMessageConfigEntity> getList(List<String> idList);
    
    List<SendMessageConfigEntity> getSelectorList(SendMessageConfigPagination sendMessageConfigPagination);
    
    SendMessageConfigEntity getInfo(String id);
    
    SendMessageConfigEntity getInfoByEnCode(String enCode);
    
    void delete(SendMessageConfigEntity entity);
    
    void create(SendMessageConfigEntity entity);
    
    boolean update(String id, SendMessageConfigEntity entity);
    
    List<SendConfigTemplateEntity> getSendConfigTemplateList(String id);
    
    boolean checkForm(SendMessageConfigForm form, int i, String id);
    
    boolean isExistByFullName(String fullName, String id);
    
    boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 消息发送配置导入
     *
     * @param entity 实体对象
     * @return ignore
     * @throws DataException ignore
     */
    ActionResult<Object> importData(SendMessageConfigEntity entity) throws DataException;
    
    boolean idUsed(String id);
    
}

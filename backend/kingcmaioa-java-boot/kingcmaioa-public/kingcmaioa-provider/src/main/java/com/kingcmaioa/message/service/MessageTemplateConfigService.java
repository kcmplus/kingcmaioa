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
import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.entity.MsgVariableEntity;
import com.kingcmaioa.message.entity.TemplateParamEntity;
import com.kingcmaioa.message.model.messagetemplateconfig.MessageTemplateConfigForm;
import com.kingcmaioa.message.model.messagetemplateconfig.MessageTemplateConfigPagination;
import com.kingcmaioa.message.model.messagetemplateconfig.TemplateParamModel;

import java.util.List;

/**
 * 消息模板（新） 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
public interface MessageTemplateConfigService extends SuperService<MessageTemplateConfigEntity> {
    
    List<MessageTemplateConfigEntity> getList(MessageTemplateConfigPagination pagination);
    
    List<MessageTemplateConfigEntity> getTypeList(MessageTemplateConfigPagination pagination, String dataType);
    
    MessageTemplateConfigEntity getInfo(String id);
    
    MessageTemplateConfigEntity getInfoByEnCode(String enCode, String messageType);
    
    void delete(MessageTemplateConfigEntity entity);
    
    void create(MessageTemplateConfigEntity entity);
    
    boolean update(String id, MessageTemplateConfigEntity entity);
    
    List<TemplateParamEntity> getTemplateParamList(String id);
    
    List<MsgVariableEntity> getMsgVariableList(String id);
    
    boolean checkForm(MessageTemplateConfigForm form, int i, String id);
    
    /**
     * 验证名称
     *
     * @param fullName 名称
     * @param id       主键值
     * @return ignore
     */
    boolean isExistByFullName(String fullName, String id);
    
    /**
     * 验证编码
     *
     * @param enCode 编码
     * @param id     主键值
     * @return ignore
     */
    boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 消息模板导入
     *
     * @param entity 实体对象
     * @return ignore
     * @throws DataException ignore
     */
    ActionResult<Object> importData(MessageTemplateConfigEntity entity) throws DataException;
    
    /**
     * 获取模板被引用的参数（消息模板参数数据用子表保存）
     *
     * @param id 模板id
     */
    List<TemplateParamModel> getParamJson(String id);
}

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
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.model.accountconfig.AccountConfigCrModel;
import com.kingcmaioa.message.model.accountconfig.AccountConfigPagination;
import com.kingcmaioa.message.model.accountconfig.AccountConfigVo;
import com.kingcmaioa.message.model.accountconfig.AccountModel;
import com.kingcmaioa.message.model.message.SyncTemplateResult;

import java.util.List;

/**
 * 账号配置功能 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
public interface AccountService extends SuperService<AccountEntity> {
    
    List<AccountEntity> getList(AccountConfigPagination accountConfigPagination);
    
    List<AccountEntity> getTypeList(AccountConfigPagination accountConfigPagination, String dataType);
    
    AccountEntity getInfo(String id);
    
    void delete(AccountEntity entity);
    
    void create(AccountEntity entity);
    
    boolean update(String id, AccountEntity entity);
    
    List<AccountEntity> getListByType(String type);
    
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
    boolean isExistByEnCode(String enCode, String id, String type);
    
    /**
     * 账号配置导入
     *
     * @param entity 实体对象
     * @return ignore
     * @throws DataException ignore
     */
    ActionResult<Object> importData(AccountEntity entity) throws DataException;
    
    //  子表方法
    
    //列表子表数据方法
    
    //验证表单
    boolean checkForm(AccountConfigCrModel model, int i, String type, String id);
    
    /**
     * 验证微信公众号原始id唯一性
     *
     * @param gzhId 微信公众号原始id
     */
    boolean checkGzhId(String gzhId, int i, String type, String id);
    
    AccountEntity getInfoByType(String appKey, String type);
    
    AccountEntity getInfoByEnCode(String enCode, String type);
    
    List<AccountConfigVo> getListByCategory(String category);
    
    /**
     * 同步配置
     *
     * @param msgType 消息类型
     */
    List<SyncTemplateResult> synThird(String msgType) throws Exception;
    
    void setDefault(AccountModel model);
    
    List<AccountEntity> getListBySupplierId(String id);
    
    List<AccountEntity> getInfoBySupplierId(String supplierId, String code);
    
    List<AccountEntity> getListByMessageType(String messageType);
    
    AccountEntity getDefaultByMessageType(String code);
}

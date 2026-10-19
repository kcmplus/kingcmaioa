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
import com.kingcmaioa.message.entity.IntgSupplierEntity;
import com.kingcmaioa.message.entity.PaginationSupplier;
import com.kingcmaioa.message.model.supplier.IntgSupplierCrModel;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.model.supplier.IntgSupplierSelectorVo;
import com.kingcmaioa.message.model.supplier.IntgSupplierUrModel;

import java.util.List;

public interface IntgSupplierService extends SuperService<IntgSupplierEntity> {
    
    List<IntgSupplierEntity> getList(PaginationSupplier page);
    
    ActionResult<Object> checkFullName(String id, String fullName);
    
    ActionResult<Object> checkEnCode(String id, String enCode);
    
    void create(IntgSupplierCrModel model);
    
    void update(IntgSupplierUrModel model);
    
    List<IntgSupplierSelectorVo> getSelectorList(String messageType);
    
    IntgSupplierInfoVo getInfo(String id);
    
    boolean copy(String id);
    
    boolean delete(String id);
    
    boolean aLiTokenCheck(String aliKey, String aliSecret);
    
    boolean tecentTokenCheck(String tecentKey, String tecentSecret);
    
    boolean checkSecret(String id, String secretId, String secretKey);
    
    boolean isActivated(String id, String secretId, String secretKey);
}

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
package com.kingcmaioa.base.controller.strategy;

import cn.hutool.core.bean.BeanUtil;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.model.synthird.SynModel;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.SynThirdLarkService;
import com.kingcmaioa.model.SocialsSysConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SysToLarkOrgStrategy implements SynThirdStrategy {
    
    private final IntgSupplierService intgSupplierService;
    
    private final SynThirdLarkService synThirdLarkService;
    
    private final SysconfigService sysconfigService;
    
    @Override
    public boolean verificate(Integer dataType, Integer thirdType, Integer type) {
        return dataType == 1 && thirdType == 3 && type == 0;
    }
    
    @Override
    public ActionResult<Object> execute(SocialsSysConfig socialsConfig, SynModel model) {
        String departmentId = model.getDepartmentId();
        if (!departmentId.equals(socialsConfig.getFsDepartment())) {
            sysconfigService.saveDepartment(MessageEnum.LARK.getCode(), departmentId);
        }
        String fsSupplierId = socialsConfig.getFsSupplierId();
        IntgSupplierInfoVo info = intgSupplierService.getInfo(fsSupplierId);
        if (BeanUtil.isEmpty(info)) {
            return ActionResult.fail(MsgCode.SYS028.get());
        }
        try {
            synThirdLarkService.synHomeOrgToLark(info.getSecretId(), info.getSecretKey(), departmentId);
        } catch (Exception e) {
            return ActionResult.fail("本地组织同步飞书失败");
        }
        return ActionResult.success(MsgCode.SU005.get());
    }
}

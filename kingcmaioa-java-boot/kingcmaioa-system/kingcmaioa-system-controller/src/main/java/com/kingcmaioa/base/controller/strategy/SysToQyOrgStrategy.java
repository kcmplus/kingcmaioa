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

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.model.synthird.SynModel;
import com.kingcmaioa.base.model.synthird.SynThirdTotal;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.util.SynQyWebChatUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.message.service.SynThirdQyService;
import com.kingcmaioa.message.util.SynThirdConsts;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SysToQyOrgStrategy implements SynThirdStrategy {
    
    public static final String ACCESS_TOKEN = "access_token";
    
    public static final String SYNCHRONOUS = "同步组织配置未保存";
    
    private final SynThirdInfoService synThirdInfoService;
    
    private final SynThirdQyService synThirdQyService;
    
    private final IntgSupplierService intgSupplierService;
    
    private final SysconfigService sysconfigService;
    
    @Override
    public boolean verificate(Integer dataType, Integer thirdType, Integer type) {
        return dataType == 1 && thirdType == 1 && type == 0;
    }
    
    @Override
    public ActionResult<Object> execute(SocialsSysConfig socialsConfig, SynModel model) {
        String departmentId = model.getDepartmentId();
        
        if (!socialsConfig.getQyhDepartment().equals(departmentId)) {
            sysconfigService.saveDepartment(MessageEnum.WECHAT_MESSAGE.getCode(), departmentId);
        }
        if (StringUtils.isEmpty(departmentId)) {
            return ActionResult.fail(MsgCode.FA057.get());
        }
        IntgSupplierInfoVo info = intgSupplierService.getInfo(socialsConfig.getQyhSupplierId());
        String qyhDepartment = socialsConfig.getQyhDepartment();
        
        String corpId = info.getSecretId();
        // 向企业微信插入数据需要另外token（凭证密钥）
        String corpSecret = info.getSecretKey();
        
        if (StringUtil.isEmpty(qyhDepartment)) {
            return ActionResult.fail(SYNCHRONOUS);
        }
        String accessToken;
        try {
            // 获取Token值
            JSONObject tokenObject = SynQyWebChatUtil.getAccessToken(corpId, corpSecret);
            if (Boolean.FALSE.equals(tokenObject.getBoolean("code"))) {
                return ActionResult.fail(MsgCode.SYS025.get());
            }
            accessToken = tokenObject.getString(ACCESS_TOKEN);
            // 获取同步表、部门表的信息
            List<SynThirdInfoEntity> synThirdInfoList = synThirdInfoService.getList(SynThirdConsts.THIRD_TYPE_QY,
                    SynThirdConsts.DATA_TYPE_ORG);
            List<OrganizeEntity> organizeEntitiesBind = synThirdInfoService.getOrganizeEntitiesBind(qyhDepartment);
            List<String> collect = organizeEntitiesBind.stream()
                    .map(OrganizeEntity::getId)
                    .distinct()
                    .collect(Collectors.toList());
            List<SynThirdInfoEntity> collected = synThirdInfoList.stream()
                    .filter(t -> !collect.contains(t.getSysObjId()))
                    .collect(Collectors.toList());
            synThirdInfoList.removeAll(collected);
            // 根据公司表、同步表进行比较，决定执行创建、还是更新
            for (OrganizeEntity organizeEntity : organizeEntitiesBind) {
                if (synThirdInfoList.stream().anyMatch(t -> t.getSysObjId().equals(organizeEntity.getId()))) {
                    // 执行更新功能,token取应用密钥
                    synThirdQyService.updateDepartmentSysToQy(true, organizeEntity, accessToken);
                } else {
                    // 执行创建功能,token取应用密钥
                    synThirdQyService.createDepartmentSysToQy(true, organizeEntity, accessToken);
                }
            }
        } catch (Exception e) {
            ActionResult.fail(e.toString());
        }
        //获取结果
        SynThirdTotal synThirdTotal = synThirdInfoService.getSynTotal(SynThirdConsts.THIRD_TYPE_QY,
                SynThirdConsts.DATA_TYPE_ORG);
        return ActionResult.success(synThirdTotal);
    }
}

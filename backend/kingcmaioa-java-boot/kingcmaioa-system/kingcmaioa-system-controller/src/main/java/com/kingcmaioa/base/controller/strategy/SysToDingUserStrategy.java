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
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.model.synthird.SynModel;
import com.kingcmaioa.base.model.synthird.SynThirdTotal;
import com.kingcmaioa.base.util.SynDingTalkUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.SynThirdDingTalkService;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.message.util.SynThirdConsts;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SysToDingUserStrategy implements SynThirdStrategy {
    
    public static final String ACCESS_TOKEN = "access_token";
    
    private final SynThirdInfoService synThirdInfoService;
    
    private final SynThirdDingTalkService synThirdDingTalkService;
    
    private final UserService userService;
    
    private final IntgSupplierService intgSupplierService;
    
    @Override
    public boolean verificate(Integer dataType, Integer thirdType, Integer type) {
        return dataType == 2 && thirdType == 2 && type == 0;
    }
    
    @Override
    public ActionResult<Object> execute(SocialsSysConfig socialsConfig, SynModel model) {
        
        IntgSupplierInfoVo info = intgSupplierService.getInfo(socialsConfig.getDingSupplierId());
        String corpId = info.getSecretId();
        String corpSecret = info.getSecretKey();
        String dingDepartment = model.getDepartmentId();
        
        try {
            // 获取Token值
            JSONObject tokenObject = SynDingTalkUtil.getAccessToken(corpId, corpSecret);
            if (Boolean.FALSE.equals(tokenObject.getBoolean("code"))) {
                return ActionResult.success(MsgCode.SYS053.get());
            }
            String accessToken = tokenObject.getString(ACCESS_TOKEN);
            // 获取同步表、用户表的信息
            List<SynThirdInfoEntity> synThirdInfoList = synThirdInfoService.getList(SynThirdConsts.THIRD_TYPE_DING,
                    SynThirdConsts.DATA_TYPE_USER);
            List<OrganizeEntity> organizeEntitiesBind = synThirdInfoService.getOrganizeEntitiesBind(dingDepartment);
            
            List<UserEntity> userEntities = userService.getList(
                    organizeEntitiesBind.stream().map(OrganizeEntity::getId).collect(Collectors.toList()), "");
            // 根据同步表、公司表进行比较，判断不存的执行删除
            for (SynThirdInfoEntity synThirdInfoEntity : synThirdInfoList) {
                if (userEntities.stream().noneMatch(t -> t.getId().equals(synThirdInfoEntity.getSysObjId()))) {
                    // 执行删除操作
                    synThirdDingTalkService.deleteUserSysToDing(true, synThirdInfoEntity.getSysObjId(), accessToken);
                }
            }
            
            // 根据公司表、同步表进行比较，决定执行创建、还是更新
            for (UserEntity userEntity : userEntities) {
                if (synThirdInfoList.stream().noneMatch(t -> t.getSysObjId().equals(userEntity.getId()))) {
                    // 执行创建功能
                    synThirdDingTalkService.createUserSysToDing(true, userEntity, accessToken);
                } else {
                    // 执行更新功能
                    synThirdDingTalkService.updateUserSysToDing(true, userEntity, accessToken);
                }
            }
        } catch (Exception e) {
            ActionResult.fail(e.toString());
        }
        
        //获取结果
        SynThirdTotal synThirdTotal = synThirdInfoService.getSynTotal(SynThirdConsts.THIRD_TYPE_DING,
                SynThirdConsts.DATA_TYPE_USER);
        return ActionResult.success(synThirdTotal);
    }
}

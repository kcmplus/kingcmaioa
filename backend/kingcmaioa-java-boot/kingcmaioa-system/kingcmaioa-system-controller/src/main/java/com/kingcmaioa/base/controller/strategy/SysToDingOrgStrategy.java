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

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.model.synthird.SynModel;
import com.kingcmaioa.base.model.synthird.SynThirdTotal;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.util.SynDingTalkUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.SynThirdDingTalkService;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.message.util.SynThirdConsts;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class SysToDingOrgStrategy implements SynThirdStrategy {
    
    public static final String ACCESS_TOKEN = "access_token";
    
    public static final String SYNCHRONOUS = "同步组织配置未保存";
    
    private final SynThirdInfoService synThirdInfoService;
    
    private final SynThirdDingTalkService synThirdDingTalkService;
    
    private final SysconfigService sysconfigService;
    
    private final IntgSupplierService intgSupplierService;
    
    @Override
    public boolean verificate(Integer dataType, Integer thirdType, Integer type) {
        return dataType == 1 && thirdType == 2 && type == 0;
    }
    
    @Override
    public ActionResult<Object> execute(SocialsSysConfig socialsConfig, SynModel model) {
        String departmentId = model.getDepartmentId();
        
        if (!departmentId.equals(socialsConfig.getDingDepartment())) {
            sysconfigService.saveDepartment(MessageEnum.DING.getCode(), departmentId);
        }
        if (StringUtils.isEmpty(departmentId)) {
            return ActionResult.fail(MsgCode.FA057.get());
        }
        IntgSupplierInfoVo info = intgSupplierService.getInfo(socialsConfig.getDingSupplierId());
        String dingDepartment = model.getDepartmentId();
        //获取配置
        
        String corpId = info.getSecretId();
        String corpSecret = info.getSecretKey();
        // 获取Token值
        JSONObject tokenObject = SynDingTalkUtil.getAccessToken(corpId, corpSecret);
        if (Boolean.FALSE.equals(tokenObject.getBoolean("code"))) {
            return ActionResult.fail(MsgCode.SYS053.get());
        }
        String accessToken = tokenObject.getString(ACCESS_TOKEN);
        //获取绑定部门的下级有序组织
        List<OrganizeEntity> listByOrder = synThirdInfoService.getOrganizeEntitiesBind(dingDepartment);
        
        try {
            
            List<SynThirdInfoEntity> synThirdInfoList = synThirdInfoService.getList(SynThirdConsts.THIRD_TYPE_DING,
                    SynThirdConsts.DATA_TYPE_ORG);
            List<String> collect = listByOrder.stream()
                    .map(OrganizeEntity::getId)
                    .distinct()
                    .collect(Collectors.toList());
            //筛选同步表有，但是公司表没有的数据
            List<SynThirdInfoEntity> collected = synThirdInfoList.stream()
                    .filter(t -> !collect.contains(t.getSysObjId()))
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(collected)) {
                for (SynThirdInfoEntity synThirdInfoEntity : collected) {
                    //如果系统中组织不存在同步表，那将钉钉上的数据也删除
                    synThirdDingTalkService.deleteDepartmentSysToDing(true, synThirdInfoEntity.getId(), accessToken);
                }
            }
            synThirdInfoList.removeAll(collected);
            
            // 根据公司表、同步表进行比较，决定执行创建、还是更新
            for (OrganizeEntity organizeEntity : listByOrder) {
                if (synThirdInfoList.stream().anyMatch(t -> t.getSysObjId().equals(organizeEntity.getId()))) {
                    // 执行更新功能
                    synThirdDingTalkService.updateDepartmentSysToDing(true, organizeEntity, accessToken);
                } else {
                    // 执行创建功能
                    synThirdDingTalkService.createDepartmentSysToDing(true, organizeEntity, accessToken);
                }
            }
        } catch (Exception e) {
            ActionResult.fail(e.toString());
        }
        
        //获取结果
        SynThirdTotal synThirdTotal = synThirdInfoService.getSynTotal(SynThirdConsts.THIRD_TYPE_DING,
                SynThirdConsts.DATA_TYPE_ORG);
        return ActionResult.success(synThirdTotal);
    }
}

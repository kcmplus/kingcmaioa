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
import com.dingtalk.api.response.OapiV2UserListResponse;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.model.synthird.SynModel;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.util.SynDingTalkUtil;
import com.kingcmaioa.base.util.SyncThirdMessageUtil;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.enums.MsgConfigCodeEnum;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.SendMsgService;
import com.kingcmaioa.message.service.SynThirdDingTalkService;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.message.util.SynThirdConsts;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class DingToSysUserStrategy implements SynThirdStrategy {
    
    public static final String ACCESS_TOKEN = "access_token";
    
    private final SynThirdInfoService synThirdInfoService;
    
    private final SynThirdDingTalkService synThirdDingTalkService;
    
    private final RedisUtil redisUtil;
    
    private final ConfigValueUtil configValueUtil;
    
    private final SysconfigService sysconfigService;
    
    private final IntgSupplierService intgSupplierService;
    
    private final SendMsgService sendMsgService;
    
    private final SyncThirdMessageUtil syncThirdMessageUtil;
    
    @Override
    public boolean verificate(Integer dataType, Integer thirdType, Integer type) {
        return dataType == 2 && thirdType == 2 && type == 1;
    }
    
    @Override
    public ActionResult<Object> execute(SocialsSysConfig socialsConfig, SynModel model) {
        String departmentId = socialsConfig.getDingDepartment();
        IntgSupplierInfoVo supplierServiceInfo = intgSupplierService.getInfo(socialsConfig.getDingSupplierId());
        
        if (!departmentId.equals(socialsConfig.getDingDepartment())) {
            sysconfigService.saveDepartment(MessageEnum.DING.getCode(), departmentId);
        }
        // 设置redis的key
        String synDing = "";
        UserInfo userInfo = UserProvider.getUser();
        if (configValueUtil.isMultiTenancy()) {
            synDing = userInfo.getTenantId() + "_" + userInfo.getUserId() + "_synAllUserDingToSys";
        } else {
            synDing = userInfo.getUserId() + "_synAllUserDingToSys";
        }
        // 如果redis中存在key说明同步正在进行
        if (redisUtil.hasKey(synDing)) {
            return ActionResult.fail(MsgCode.SYS026.get());
        }
        // 获取已同步的部门信息
        List<SynThirdInfoEntity> synThirdOrgList = synThirdInfoService.getListByDepartment(
                SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_ORG, departmentId);
        List<String> dingDeptIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(synThirdOrgList)) {
            dingDeptIdList = synThirdOrgList.stream()
                    .map(SynThirdInfoEntity::getThirdObjId)
                    .filter(StringUtils::isNotBlank)
                    .distinct()
                    .collect(Collectors.toList());
        } else {
            return ActionResult.fail(MsgCode.SYS028.get());
        }
        
        // 获取Token值
        JSONObject tokenObject = SynDingTalkUtil.getAccessToken(supplierServiceInfo.getSecretId(),
                supplierServiceInfo.getSecretKey());
        if (Boolean.FALSE.equals(tokenObject.getBoolean("code"))) {
            return ActionResult.fail(MsgCode.SYS053.get());
        }
        // 异步执行
        List<String> finalDingDeptIdList = dingDeptIdList;
        String finalSynDing = synDing;
        AtomicBoolean isSuccess = new AtomicBoolean(false);
        ThreadPoolExecutorUtil.getExecutor().execute(() -> {
            
            try {
                redisUtil.set(finalSynDing, "true");
                List<OapiV2UserListResponse.ListUserResponse> dingUserList = new ArrayList<>();
                String accessToken = tokenObject.getString(ACCESS_TOKEN);
                
                // 获取钉钉的用户列表
                JSONObject retMsg = SynDingTalkUtil.getUserDingList(finalDingDeptIdList, accessToken);
                
                dingUserList = (List<OapiV2UserListResponse.ListUserResponse>) retMsg.get("userlist");
                
                // 获取同步表、用户表的信息
                List<SynThirdInfoEntity> synThirdInfoList = synThirdInfoService.syncThirdInfoByType(
                        SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_USER, SynThirdConsts.THIRD_TYPE_DING);
                // 根据公司表、同步表进行比较，决定执行创建、还是更新
                for (OapiV2UserListResponse.ListUserResponse dingUserModel : dingUserList) {
                    if (synThirdInfoList.stream().noneMatch(t -> t.getThirdObjId().equals(dingUserModel.getUserid()))) {
                        // 执行创建功能
                        synThirdDingTalkService.createUserDingToSys(true, dingUserModel, accessToken);
                    } else {
                        // 执行更新功能
                        synThirdDingTalkService.updateUserDingToSystem(true, dingUserModel);
                    }
                }
                isSuccess.set(true);
            } catch (Exception e) {
                log.error("{}，钉钉所有用户信息同步到本系统失败：{}", finalSynDing, e.getMessage());
            } finally {
                redisUtil.del(finalSynDing);
                sendMsgService.sendMessage(
                        syncThirdMessageUtil.getSentMessageForm(ImmutableList.of(UserProvider.getUser().getUserId()),
                                MsgConfigCodeEnum.SYNC.get(), MessageEnum.DING.getCategoryName(), SynThirdConsts.USER,
                                isSuccess.get() ? SynThirdConsts.SUCCESS : SynThirdConsts.FAIL));
            }
        });
        return ActionResult.success(MsgCode.SYS026.get());
    }
}

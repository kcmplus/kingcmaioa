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
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.model.synthird.SynModel;
import com.kingcmaioa.base.util.SynQyWebChatUtil;
import com.kingcmaioa.base.util.SyncThirdMessageUtil;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.enums.MsgConfigCodeEnum;
import com.kingcmaioa.message.model.message.QyWebChatUserModel;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.SendMsgService;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.message.service.SynThirdQyService;
import com.kingcmaioa.message.util.SynThirdConsts;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@Component
@RequiredArgsConstructor
@Slf4j
public class QyToSysUserStrategy implements SynThirdStrategy {
    
    public static final String ACCESS_TOKEN = "access_token";
    
    private final SynThirdInfoService synThirdInfoService;
    
    private final SynThirdQyService synThirdQyService;
    
    private final RedisUtil redisUtil;
    
    private final ConfigValueUtil configValueUtil;
    
    private final IntgSupplierService intgSupplierService;
    
    private final SendMsgService sendMsgService;
    
    private final SyncThirdMessageUtil syncThirdMessageUtil;
    
    @Override
    public boolean verificate(Integer dataType, Integer thirdType, Integer type) {
        return dataType == 2 && thirdType == 1 && type == 1;
    }
    
    @Override
    public ActionResult<Object> execute(SocialsSysConfig socialsConfig, SynModel model) {
        String qyhDepartment = socialsConfig.getQyhDepartment();
        
        IntgSupplierInfoVo supplierInfo = intgSupplierService.getInfo(socialsConfig.getQyhSupplierId());
        // 设置redis的key
        String synDing;
        UserInfo userInfo = UserProvider.getUser();
        if (configValueUtil.isMultiTenancy()) {
            synDing = userInfo.getTenantId() + "_" + userInfo.getUserId() + "_synAllUserQyToSys";
        } else {
            synDing = userInfo.getUserId() + "_synAllUserQyToSys";
        }
        // 如果redis中存在key说明同步正在进行
        if (redisUtil.hasKey(synDing)) {
            return ActionResult.fail(MsgCode.SYS026.get());
        }
        // 获取已同步的部门信息
        List<SynThirdInfoEntity> synThirdOrgList = synThirdInfoService.getListByDepartment(SynThirdConsts.THIRD_TYPE_QY,
                SynThirdConsts.DATA_TYPE_ORG, qyhDepartment);
        if (CollUtil.isEmpty(synThirdOrgList)) {
            return ActionResult.fail(MsgCode.SYS027.get());
        }
        
        // 获取Token值
        JSONObject tokenObject = SynQyWebChatUtil.getAccessToken(supplierInfo.getSecretId(),
                socialsConfig.getQyhSyncSecret());
        if (Boolean.FALSE.equals(tokenObject.getBoolean("code"))) {
            return ActionResult.fail(MsgCode.SYS025.get());
        }
        // 异步执行
        String finalSynDing = synDing;
        AtomicBoolean isSuccess = new AtomicBoolean(false);
        ThreadPoolExecutorUtil.getExecutor().execute(() -> {
            try {
                redisUtil.set(finalSynDing, "true");
                List<QyWebChatUserModel> qyUserAllList;
                String accessToken = tokenObject.getString(ACCESS_TOKEN);
                
                // 获取企业微信的用户列表
                JSONObject retMsg = SynQyWebChatUtil.getUserList("1", "1", accessToken);
                qyUserAllList = JsonUtil.getJsonToList(retMsg.get("userlist"), QyWebChatUserModel.class);
                // 得到企业微信信息
                List<SynThirdInfoEntity> synThirdInfoEntityList = synThirdInfoService.syncThirdInfoByType(
                        SynThirdConsts.THIRD_TYPE_QY, SynThirdConsts.DATA_TYPE_USER, SynThirdConsts.THIRD_TYPE_QY);
                String qyhSupplierId = socialsConfig.getQyhSupplierId();
                IntgSupplierInfoVo intgSupplierInfoVo = intgSupplierService.getInfo(qyhSupplierId);
                // 根据公司表、同步表进行比较，决定执行创建、还是更新
                for (QyWebChatUserModel qyWebChatUserModel : qyUserAllList) {
                    SynQyWebChatUtil.getDetailUserById(qyWebChatUserModel, accessToken,
                            intgSupplierInfoVo.getSecretId());
                    if (synThirdInfoEntityList.stream()
                            .noneMatch(t -> t.getThirdObjId().equals(qyWebChatUserModel.getUserid()))) {
                        // 执行创建功能
                        synThirdQyService.createUserQyToSys(true, qyWebChatUserModel, accessToken);
                    } else {
                        // 执行更新功能
                        synThirdQyService.updateUserQyToSystem(true, qyWebChatUserModel, accessToken);
                    }
                }
                isSuccess.set(true);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                log.error("{}，企业微信所有用户信息同步到本系统失败：{}", finalSynDing, e.getMessage());
            } finally {
                redisUtil.del(finalSynDing);
                sendMsgService.sendMessage(
                        syncThirdMessageUtil.getSentMessageForm(ImmutableList.of(UserProvider.getUser().getUserId()),
                                MsgConfigCodeEnum.SYNC.get(), MessageEnum.QY.getCategoryName(), SynThirdConsts.USER,
                                isSuccess.get() ? SynThirdConsts.SUCCESS : SynThirdConsts.FAIL));
                
            }
        });
        return ActionResult.success(MsgCode.SYS026.get());
    }
}

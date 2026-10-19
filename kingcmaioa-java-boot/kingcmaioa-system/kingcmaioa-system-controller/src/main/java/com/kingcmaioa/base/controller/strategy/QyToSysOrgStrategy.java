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
import com.kingcmaioa.base.mapper.BusinessCategoryMapper;
import com.kingcmaioa.base.model.synthird.SynModel;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.util.SynQyWebChatUtil;
import com.kingcmaioa.base.util.SyncThirdMessageUtil;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.enums.MsgConfigCodeEnum;
import com.kingcmaioa.message.model.message.OrganizeListVO;
import com.kingcmaioa.message.model.message.QyWebChatDeptModel;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.NoticeService;
import com.kingcmaioa.message.service.SendMsgService;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.message.service.SynThirdQyService;
import com.kingcmaioa.message.util.SynThirdConsts;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.model.organize.OrganizeModel;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.util.CacheKeyUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.treeutil.SumTree;
import com.kingcmaioa.util.treeutil.newtreeutil.TreeDotUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class QyToSysOrgStrategy implements SynThirdStrategy {
    
    public static final String ACCESS_TOKEN = "access_token";
    
    public static final String SYNCHRONOUS = "同步组织配置未保存";
    
    private final SynThirdInfoService synThirdInfoService;
    
    private final SynThirdQyService synThirdQyService;
    
    private final OrganizeService organizeService;
    
    private final RedisUtil redisUtil;
    
    private final ConfigValueUtil configValueUtil;
    
    private final NoticeService noticeService;
    
    private final IntgSupplierService intgSupplierService;
    
    private final SysconfigService sysconfigService;
    
    private final BusinessCategoryMapper businessCategoryMapper;
    
    private final SendMsgService sendMsgService;
    
    private final SyncThirdMessageUtil syncThirdMessageUtil;
    
    @Override
    public boolean verificate(Integer dataType, Integer thirdType, Integer type) {
        return dataType == 1 && thirdType == 1 && type == 1;
    }
    
    @Override
    public ActionResult<Object> execute(SocialsSysConfig socialsConfig, SynModel model) {
        String departmentId = model.getDepartmentId();
        
        if (!socialsConfig.getQyhDepartment().equals(departmentId)) {
            sysconfigService.saveDepartment(MessageEnum.WECHAT_MESSAGE.getCode(), departmentId);
        }
        // 设置redis的key
        String synDing;
        UserInfo userInfo = UserProvider.getUser();
        IntgSupplierInfoVo supplierInfo = intgSupplierService.getInfo(socialsConfig.getQyhSupplierId());
        if (configValueUtil.isMultiTenancy()) {
            synDing = userInfo.getTenantId() + "_" + userInfo.getUserId() + "_synAllOrganizeQyToSys";
        } else {
            synDing = userInfo.getUserId() + "_synAllOrganizeQyToSys";
        }
        // 如果redis中存在key说明同步正在进行
        if (redisUtil.hasKey(synDing)) {
            return ActionResult.fail(MsgCode.SYS026.get());
        }
        if (StringUtil.isEmpty(departmentId)) {
            return ActionResult.fail(SYNCHRONOUS);
        }
        OrganizeEntity info = organizeService.getInfo(departmentId);
        if (info == null) {
            return ActionResult.fail("同步组织数据不存在");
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
                String accessToken = tokenObject.getString(ACCESS_TOKEN);
                
                List<QyWebChatDeptModel> qyWebChatDeptModels = new ArrayList<>();
                
                // 获取同步表的信息
                List<SynThirdInfoEntity> synThirdInfoList = synThirdInfoService.getListByDepartment(
                        SynThirdConsts.THIRD_TYPE_QY, SynThirdConsts.DATA_TYPE_ORG, socialsConfig.getQyhDepartment());
                // 获取企业微信上的根目录部门(本系统的组织)
                String departId = SynThirdConsts.QY_ROOT_DEPT_ID;
                
                //  获取企业微信上的部门列表,需要通讯录密钥
                JSONObject retMsg = SynQyWebChatUtil.getDepartmentList(departId, accessToken);
                if (Boolean.FALSE.equals(retMsg.getBoolean("code"))) {
                    log.error(retMsg.getString("error"));
                }
                qyWebChatDeptModels = JsonUtil.getJsonToList(retMsg.get("department").toString(),
                        QyWebChatDeptModel.class);
                
                Map<String, QyWebChatDeptModel> deptModelMap = qyWebChatDeptModels.stream()
                        .collect(Collectors.toMap(t -> String.valueOf(t.getId()), dept -> dept));
                // 部门进行树结构化,固化上下层级序列化
                List<OrganizeModel> organizeModelList = qyWebChatDeptModels.stream().map(t -> {
                    OrganizeModel organizeModel = JsonUtil.getJsonToBean(t, OrganizeModel.class);
                    organizeModel.setFullName(t.getName());
                    organizeModel.setParentId(t.getParentid() + "");
                    return organizeModel;
                }).collect(Collectors.toList());
                List<SumTree<OrganizeModel>> trees = TreeDotUtils.convertListToTreeDot(organizeModelList);
                List<OrganizeListVO> listVO = JsonUtil.getJsonToList(trees, OrganizeListVO.class);
                
                // 转化成为按上下层级顺序排序的列表数据
                List<QyWebChatDeptModel> listByOrder = new ArrayList<>();
                for (OrganizeListVO organizeVo : listVO) {
                    QyWebChatDeptModel entity = deptModelMap.get(organizeVo.getId());
                    listByOrder.add(entity);
                    SynQyWebChatUtil.getOrganizeTreeToList(organizeVo, deptModelMap, listByOrder);
                }
                List<OrganizeEntity> organizeEntitiesBind = synThirdInfoService.getOrganizeEntitiesBind(departmentId);
                List<String> collect = organizeEntitiesBind.stream()
                        .map(OrganizeEntity::getId)
                        .distinct()
                        .collect(Collectors.toList());
                List<SynThirdInfoEntity> list = synThirdInfoService.getList(SynThirdConsts.THIRD_TYPE_QY,
                        SynThirdConsts.DATA_TYPE_ORG);
                List<SynThirdInfoEntity> synThirdInfoEntities = list.stream()
                        .filter(t -> !collect.contains(t.getSysObjId()))
                        .distinct()
                        .collect(Collectors.toList());
                //如果不存在在最高组织下，就删除
                if (CollUtil.isNotEmpty(synThirdInfoEntities)) {
                    synThirdInfoService.removeBatchByIds(synThirdInfoEntities);
                }
                // 根据公司表、同步表进行比较，决定执行创建、还是更新
                for (QyWebChatDeptModel qyWebChatDeptModel : listByOrder) {
                    if (synThirdInfoList.stream()
                            .anyMatch(t -> t.getThirdObjId().equals(String.valueOf(qyWebChatDeptModel.getId())))) {
                        // 执行本地更新功能
                        synThirdQyService.updateDepartmentQyToSys(true, qyWebChatDeptModel, accessToken);
                    } else {
                        // 执行本的创建功能
                        synThirdQyService.createDepartmentQyToSys(true, qyWebChatDeptModel, accessToken);
                    }
                }
                isSuccess.set(true);
            } catch (Exception e) {
                log.error("{}，企业微信所有组织信息同步到本系统失败：{}", finalSynDing, e.getMessage());
            } finally {
                redisUtil.del(finalSynDing);
                redisUtil.del(CacheKeyUtil.getOrganizeList());
                sendMsgService.sendMessage(
                        syncThirdMessageUtil.getSentMessageForm(ImmutableList.of(UserProvider.getUser().getUserId()),
                                MsgConfigCodeEnum.SYNC.get(), MessageEnum.QY.getCategoryName(), SynThirdConsts.ORG,
                                isSuccess.get() ? SynThirdConsts.SUCCESS : SynThirdConsts.FAIL));
                
                redisUtil.del(CacheKeyUtil.getOrganizeInfoList());
            }
        });
        return ActionResult.success(MsgCode.SYS026.get());
    }
}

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
import com.dingtalk.api.response.OapiV2DepartmentListsubResponse;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.model.synthird.SynModel;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.util.SynDingTalkUtil;
import com.kingcmaioa.base.util.SyncThirdMessageUtil;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.enums.MsgConfigCodeEnum;
import com.kingcmaioa.message.model.message.DingTalkDeptModel;
import com.kingcmaioa.message.model.message.OrganizeListVO;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.SendMsgService;
import com.kingcmaioa.message.service.SynThirdDingTalkService;
import com.kingcmaioa.message.service.SynThirdInfoService;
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
public class DingToSysOrgStrategy implements SynThirdStrategy {
    
    public static final String ACCESS_TOKEN = "access_token";
    
    public static final String SYNCHRONOUS = "同步组织配置未保存";
    
    private final ConfigValueUtil configValueUtil;
    
    private final RedisUtil redisUtil;
    
    private final IntgSupplierService intgSupplierService;
    
    private final SynThirdDingTalkService synThirdDingTalkService;
    
    private final OrganizeService organizeService;
    
    private final SynThirdInfoService synThirdInfoService;
    
    private final SysconfigService sysconfigService;
    
    private final SendMsgService sendMsgService;
    
    private final SyncThirdMessageUtil syncThirdMessageUtil;
    
    @Override
    public boolean verificate(Integer dataType, Integer thirdType, Integer type) {
        return dataType == 1 && thirdType == 2 && type == 1;
    }
    
    @Override
    public ActionResult<Object> execute(SocialsSysConfig socialsConfig, SynModel model) {
        
        String departmentId = model.getDepartmentId();
        IntgSupplierInfoVo supplierServiceInfo = intgSupplierService.getInfo(socialsConfig.getDingSupplierId());
        if (!departmentId.equals(socialsConfig.getDingDepartment())) {
            sysconfigService.saveDepartment(MessageEnum.DING.getCode(), departmentId);
        }
        // 设置redis的key
        String synDing = "";
        UserInfo userInfo = UserProvider.getUser();
        if (configValueUtil.isMultiTenancy()) {
            synDing = userInfo.getTenantId() + "_" + userInfo.getUserId() + "_synAllOrganizeDingToSys";
        } else {
            synDing = userInfo.getUserId() + "_synAllOrganizeDingToSys";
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
        JSONObject tokenObject = SynDingTalkUtil.getAccessToken(supplierServiceInfo.getSecretId(),
                supplierServiceInfo.getSecretKey());
        if (Boolean.FALSE.equals(tokenObject.getBoolean("code"))) {
            return ActionResult.fail(MsgCode.SYS053.get());
        }
        AtomicBoolean isSuccess = new AtomicBoolean(false);
        // 异步执行
        String finalSynDing = synDing;
        ThreadPoolExecutorUtil.getExecutor().execute(() -> {
            try {
                redisUtil.set(finalSynDing, "true");
                
                List<OapiV2DepartmentListsubResponse.DeptBaseResponse> deptBaseResponses = new ArrayList<>();
                
                String accessToken = tokenObject.getString(ACCESS_TOKEN);
                //  获取钉钉上的部门列表
                JSONObject retMsg = SynDingTalkUtil.getDepartmentList(SynThirdConsts.DING_ROOT_DEPT_ID, accessToken);
                if (Boolean.FALSE.equals(retMsg.getBoolean("code"))) {
                    throw new DataException(retMsg.getString("msg"));
                }
                deptBaseResponses = (List<OapiV2DepartmentListsubResponse.DeptBaseResponse>) retMsg.get("department");
                List<DingTalkDeptModel> dingDeptListVo = JsonUtil.getJsonToList(deptBaseResponses,
                        DingTalkDeptModel.class);
                List<DingTalkDeptModel> dingTalkDeptModels = new ArrayList<>(dingDeptListVo);
                
                Map<String, DingTalkDeptModel> deptModelMap = dingTalkDeptModels.stream()
                        .collect(Collectors.toMap(t -> String.valueOf(t.getDeptId()), dept -> dept));
                // 部门进行树结构化,固化上下层级序列化
                List<OrganizeModel> organizeModelList = dingTalkDeptModels.stream().map(t -> {
                    OrganizeModel organizeModel = JsonUtil.getJsonToBean(t, OrganizeModel.class);
                    organizeModel.setFullName(t.getName());
                    organizeModel.setCategory(t.getSourceIdentifier());
                    organizeModel.setParentId(t.getParentId() + "");
                    organizeModel.setDeptId(t.getDeptId() + "");
                    organizeModel.setId(t.getDeptId() + "");
                    organizeModel.setParentId(t.getParentId() + "");
                    return organizeModel;
                }).collect(Collectors.toList());
                List<SumTree<OrganizeModel>> trees = TreeDotUtils.convertListToTreeDot(organizeModelList);
                List<OrganizeListVO> listVO = JsonUtil.getJsonToList(trees, OrganizeListVO.class);
                
                // 转化成为按上下层级顺序排序的列表数据
                List<DingTalkDeptModel> listByOrder = new ArrayList<>();
                for (OrganizeListVO organizeVo : listVO) {
                    DingTalkDeptModel entity = deptModelMap.get(organizeVo.getId());
                    listByOrder.add(entity);
                    SynDingTalkUtil.getOrganizeTreeToList(organizeVo, deptModelMap, listByOrder);
                }
                
                // 钉钉没有最高级得先插入一条最高级
                synThirdInfoService.initBaseDept(SynThirdConsts.DING_ROOT_DEPT_ID, accessToken,
                        SynThirdConsts.THIRD_TYPE_DING);
                // 获取同步表的信息
                List<SynThirdInfoEntity> synThirdInfoList = synThirdInfoService.getListByDepartment(
                        SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_ORG, departmentId);
                List<String> sysDeptIds = synThirdInfoList.stream()
                        .map(SynThirdInfoEntity::getThirdObjId)
                        .collect(Collectors.toList());
                
                // 根据公司表、同步表进行比较，决定执行创建、还是更新
                for (DingTalkDeptModel dingDeptEntity : listByOrder) {
                    if (sysDeptIds.contains(String.valueOf(dingDeptEntity.getDeptId()))) {
                        // 执行本地更新功能
                        synThirdDingTalkService.updateDepartmentDingToSys(true, dingDeptEntity, accessToken);
                    } else {
                        // 执行本的创建功能
                        synThirdDingTalkService.createDepartmentDingToSys(true, dingDeptEntity, accessToken);
                    }
                }
                isSuccess.set(true);
            } catch (Exception e) {
                log.error("{}，钉钉所有组织信息同步到本系统失败：{}", finalSynDing, e.getMessage());
            } finally {
                redisUtil.del(finalSynDing);
                redisUtil.del(CacheKeyUtil.getOrganizeList());
                sendMsgService.sendMessage(
                        syncThirdMessageUtil.getSentMessageForm(ImmutableList.of(UserProvider.getUser().getUserId()),
                                MsgConfigCodeEnum.SYNC.get(), MessageEnum.DING.getCategoryName(), SynThirdConsts.ORG,
                                isSuccess.get() ? SynThirdConsts.SUCCESS : SynThirdConsts.FAIL));
            }
        });
        return ActionResult.success(MsgCode.SYS026.get());
        
    }
}

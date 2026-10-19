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
package com.kingcmaioa.message.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lark.oapi.Client;
import com.lark.oapi.core.request.RequestOptions;
import com.lark.oapi.service.contact.v3.model.CreateDepartmentReq;
import com.lark.oapi.service.contact.v3.model.CreateDepartmentResp;
import com.lark.oapi.service.contact.v3.model.CreateUserReq;
import com.lark.oapi.service.contact.v3.model.CreateUserResp;
import com.lark.oapi.service.contact.v3.model.DeleteDepartmentReq;
import com.lark.oapi.service.contact.v3.model.DeleteDepartmentResp;
import com.lark.oapi.service.contact.v3.model.DeleteUserReq;
import com.lark.oapi.service.contact.v3.model.Department;
import com.lark.oapi.service.contact.v3.model.ListDepartmentReq;
import com.lark.oapi.service.contact.v3.model.ListDepartmentResp;
import com.lark.oapi.service.contact.v3.model.ListUserReq;
import com.lark.oapi.service.contact.v3.model.ListUserResp;
import com.lark.oapi.service.contact.v3.model.UpdateDepartmentReq;
import com.lark.oapi.service.contact.v3.model.UpdateDepartmentResp;
import com.lark.oapi.service.contact.v3.model.UpdateUserReq;
import com.lark.oapi.service.contact.v3.model.UpdateUserResp;
import com.lark.oapi.service.contact.v3.model.User;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.mapper.SynThirdInfoMapper;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.SynThirdLarkService;
import com.kingcmaioa.message.util.SynThirdConsts;
import com.kingcmaioa.message.util.SynThirdUtil;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.UserRelationService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.RegexUtils;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class SynThirdLarkServiceImpl implements SynThirdLarkService {
    
    public static final String DEPARTMENT_TYPE = "department_id";
    
    public static final String SUCCESS = "success";
    
    private static final String TOKEN_NULL = "access_token值为空,不能同步信息";
    
    private static final String TOP_DEFAULT = "顶级不同步，默认值id1";
    
    private static final String SYS_NO_SINGLE_SY = "系统未设置单条同步";
    
    private static final String DUPLICATE_DEPT_ID = "duplicateDeptId";
    
    private static final String DING_USER_OBJECT = "dingUserObject";
    
    private static final String RET_DEPT_ID = "retDeptId";
    
    private final OrganizeService organizeService;
    
    private final SysconfigService sysconfigService;
    
    private final UserService userService;
    
    private final SynThirdInfoMapper synThirdInfoMapper;
    
    private final SynThirdUtil synThirdUtil;
    
    private final PositionService positionService;
    
    private final UserRelationService userRelationService;
    
    private final IntgSupplierService intgSupplierService;
    
    @NotNull
    private static List<Department> getOrganizeFromLark(String appId, String appSecret) throws Exception {
        // 构建client
        Client client = Client.newBuilder(appId, appSecret).build();
        // 创建请求对象
        ListDepartmentReq req = ListDepartmentReq.newBuilder()
                .parentDepartmentId("0")
                .fetchChild(true)
                .departmentIdType(DEPARTMENT_TYPE)
                .build();
        
        // 发起请求
        ListDepartmentResp resp = client.contact().v3().department().list(req);
        Department[] items = resp.getData().getItems();
        return getSortList(items);
    }
    
    private static List<Department> getSortList(Department[] items) {
        Map<String, List<Department>> parentMap = Arrays.stream(items)
                .collect(Collectors.groupingBy(Department::getParentDepartmentId));
        List<Department> rootList = Arrays.stream(items)
                .filter(t -> "0".equals(t.getParentDepartmentId()))
                .collect(Collectors.toList());
        List<Department> newDepartments = new ArrayList<>(rootList);
        for (Department department : rootList) {
            getSonList(department, parentMap, newDepartments);
        }
        return newDepartments;
    }
    
    private static void getSonList(Department department, Map<String, List<Department>> parentMap,
            List<Department> newDepartments) {
        List<Department> departmentList = parentMap.get(department.getDepartmentId());
        if (CollUtil.isNotEmpty(departmentList)) {
            newDepartments.addAll(departmentList);
            for (Department son : departmentList) {
                getSonList(son, parentMap, newDepartments);
            }
        }
    }
    
    @Override
    public JSONObject deleteOrgSysToLark(String secretId, String secretKey, String departmentId) {
        try {
            SynThirdInfoEntity infoByThirdObjId = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                    SynThirdConsts.DATA_TYPE_ORG, departmentId);
            
            Client client = Client.newBuilder(secretId, secretKey).build();
            // 创建请求对象
            DeleteDepartmentReq req = DeleteDepartmentReq.newBuilder()
                    .departmentIdType(SynThirdConsts.LARK_DEP_ID_TYPE)
                    .departmentId(infoByThirdObjId.getThirdObjId())
                    .build();
            
            // 发起请求
            DeleteDepartmentResp resp = client.contact().v3().department().delete(req);
            log.info(resp.getMsg());
            synThirdInfoMapper.deleteById(infoByThirdObjId.getId());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        
        return null;
    }
    
    @Override
    public JSONObject synHomeToLarkOrg(String appId, String appSecret, String homeOrg) throws Exception {
        List<OrganizeEntity> allOrganizations = organizeService.getDepartmentAll(homeOrg);
        //对组织进行排序
        allOrganizations.sort(Comparator.comparingInt(
                t -> t.getOrganizeIdTree() == null ? 0 : t.getOrganizeIdTree().split(",").length));
        Client client = Client.newBuilder(appId, appSecret).build();
        synThirdInfoMapper.getListByThird(SynThirdConsts.THIRD_TYPE_LARK, SynThirdConsts.DATA_TYPE_ORG);
        for (OrganizeEntity organization : allOrganizations) {
            //如果是顶级组织，就不进行创建
            if ("-1".equals(organization.getParentId())) {
                continue;
            }
            CreateDepartmentReq req = CreateDepartmentReq.newBuilder()
                    .departmentIdType(SynThirdConsts.LARK_DEP_ID_TYPE)
                    .clientToken(UUID.randomUUID().toString())
                    .department(Department.newBuilder()
                            .name(organization.getFullName())
                            .parentDepartmentId(
                                    homeOrg.equals(organization.getParentId()) ? "0" : organization.getParentId())
                            .departmentId(organization.getId())
                            .order(organization.getSortCode().toString())
                            .groupChatEmployeeTypes(new Integer[] {1})
                            .build())
                    .build();
            
            // 发起请求
            CreateDepartmentResp resp = client.contact().v3().department().create(req);
            log.info(resp.getData().toString());
        }
        return null;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void synLarkOrgToHome(String appId, String appSecret, String homeOrg) throws Exception {
        //获取部门数据
        OrganizeEntity info = organizeService.getInfo(homeOrg);
        if (BeanUtil.isEmpty(info)) {
            return;
        }
        List<Department> departments = getOrganizeFromLark(appId, appSecret);
        //获取同步表数据
        List<SynThirdInfoEntity> synThirdInfoEntities = synThirdInfoMapper.getListByThird(
                SynThirdConsts.THIRD_TYPE_LARK, SynThirdConsts.DATA_TYPE_ORG);
        //本地id集合
        Map<String, SynThirdInfoEntity> collect = synThirdInfoEntities.stream()
                .collect(Collectors.toMap(SynThirdInfoEntity::getSysObjId, t -> t));
        if (!collect.containsKey(homeOrg)) {
            SynThirdInfoEntity baseEntity = new SynThirdInfoEntity();
            baseEntity.setThirdObjId("0");
            baseEntity.setSysObjId(homeOrg);
            baseEntity.setThirdType(Integer.valueOf(SynThirdConsts.THIRD_TYPE_LARK));
            baseEntity.setDataType(Integer.valueOf(SynThirdConsts.DATA_TYPE_ORG));
            synThirdInfoMapper.insert(baseEntity);
        }
        
        for (Department department : departments) {
            //组织数据填充
            OrganizeEntity organizeEntity = new OrganizeEntity();
            String sysObjId = RandomUtil.uuId();
            organizeEntity.setId(sysObjId);
            organizeEntity.setCategory("department");
            organizeEntity.setFullName(department.getName());
            
            if ("0".equals(department.getParentDepartmentId())) {
                organizeEntity.setParentId(homeOrg);
            } else {
                //找上级
                SynThirdInfoEntity parent = synThirdInfoMapper.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_LARK,
                        SynThirdConsts.DATA_TYPE_ORG, department.getParentDepartmentId());
                organizeEntity.setParentId(parent.getSysObjId());
            }
            //判断同步表中是否存在
            List<SynThirdInfoEntity> infoEntities = synThirdInfoEntities.stream()
                    .filter(t -> t.getThirdObjId().equals(department.getDepartmentId()))
                    .collect(Collectors.toList());
            if (CollUtil.isEmpty(infoEntities)) {
                organizeService.create(organizeEntity);
                
                SynThirdInfoEntity synThirdInfoEntity = new SynThirdInfoEntity();
                synThirdInfoEntity.setSysObjId(sysObjId);
                synThirdInfoEntity.setThirdType(Integer.valueOf(SynThirdConsts.THIRD_TYPE_LARK));
                synThirdInfoEntity.setDataType(Integer.valueOf(SynThirdConsts.DATA_TYPE_ORG));
                synThirdInfoEntity.setThirdName(department.getName());
                synThirdInfoEntity.setThirdObjId(department.getDepartmentId());
                synThirdInfoEntity.setLastModifyTime(DateUtil.getNowDate());
                synThirdInfoMapper.insert(synThirdInfoEntity);
            } else {
                SynThirdInfoEntity synThirdInfoEntity = infoEntities.get(0);
                synThirdInfoEntity.setThirdName(department.getName());
                synThirdInfoEntity.setThirdObjId(department.getDepartmentId());
                synThirdInfoEntity.setLastModifyTime(DateUtil.getNowDate());
                synThirdInfoMapper.updateById(synThirdInfoEntity);
            }
            
        }
        
    }
    
    private void synInfoUpdateOrg(int thirdType, int dataType, List<OrganizeEntity> list) {
        synThirdInfoMapper.deleteByType(thirdType, dataType);
        List<SynThirdInfoEntity> collect = list.stream().map(t -> {
            SynThirdInfoEntity synThirdInfoEntity = new SynThirdInfoEntity();
            synThirdInfoEntity.setThirdType(thirdType);
            synThirdInfoEntity.setDataType(dataType);
            synThirdInfoEntity.setSysObjId(t.getId());
            synThirdInfoEntity.setThirdObjId(t.getId());
            if ("-1".equals(t.getParentId())) {
                synThirdInfoEntity.setThirdObjId("0");
            }
            synThirdInfoEntity.setThirdName(t.getFullName());
            return synThirdInfoEntity;
        }).collect(Collectors.toList());
        synThirdInfoMapper.insert(collect);
    }
    
    @Override
    public List<User> getUserListFromLark(String appId, String appSecret) throws Exception {
        // 构建client
        Client client = Client.newBuilder(appId, appSecret).build();
        
        // 创建请求对象
        ListUserReq req = ListUserReq.newBuilder()
                .userIdType("open_id")
                .departmentIdType(SynThirdConsts.LARK_DEP_ID_TYPE)
                .build();
        
        // 发起请求
        ListUserResp resp = client.contact().v3().user().list(req);
        if (resp.getData() == null || resp.getData().getItems().length == 0) {
            return Collections.emptyList();
        }
        
        return Arrays.stream(resp.getData().getItems()).collect(Collectors.toList());
    }
    
    @Override
    public void deleteUserSysToLark(List<String> userIdList) throws Exception {
        SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
        String fsSupplierId = socialsConfig.getFsSupplierId();
        if (StringUtils.isEmpty(fsSupplierId) || socialsConfig.getFsIsSynUser() == null
                || socialsConfig.getFsIsSynUser() == 0) {
            return;
        }
        IntgSupplierInfoVo info = intgSupplierService.getInfo(fsSupplierId);
        Client client = Client.newBuilder(info.getSecretId(), info.getSecretKey()).build();
        for (String userId : userIdList) {
            SynThirdInfoEntity sysObjId = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                    SynThirdConsts.DATA_TYPE_USER, userId);
            if (sysObjId == null) {
                continue;
            }
            DeleteUserReq req = DeleteUserReq.newBuilder()
                    .userIdType(SynThirdConsts.LARK_USER_ID_TYPE)
                    .userId(sysObjId.getThirdObjId())
                    .build();
            client.contact().user().delete(req, RequestOptions.newBuilder().build());
        }
        
    }
    
    @Override
    public com.alibaba.fastjson2.JSONObject createUserSysToLark(List<String> departmentIds, UserEntity userEntity,
            Client client) throws Exception {
        CreateUserReq createUserReq = new CreateUserReq();
        String userId = UUID.randomUUID().toString();
        User user = User.newBuilder()
                .userId(userId)
                .departmentIds(departmentIds.toArray(new String[0]))
                .employeeType(1)
                .email(null != userEntity.getEmail() ? userEntity.getEmail() : "")
                .gender(Integer.valueOf(null != userEntity.getGender() ? userEntity.getGender() : "0"))
                .mobile(null != userEntity.getMobilePhone() ? userEntity.getMobilePhone() : "")
                .name(null != userEntity.getRealName() ? userEntity.getRealName() : "")
                .nickname(null != userEntity.getNickName() ? userEntity.getNickName() : "")
                .build();
        createUserReq.setUserIdType(SynThirdConsts.LARK_USER_ID_TYPE);
        createUserReq.setDepartmentIdType(SynThirdConsts.LARK_DEP_ID_TYPE);
        createUserReq.setUser(user);
        CreateUserResp resp = client.contact().v3().user().create(createUserReq);
        log.info(resp.getMsg());
        SynThirdInfoEntity synThirdInfoEntity = new SynThirdInfoEntity();
        synThirdInfoEntity.setThirdType(Integer.valueOf(SynThirdConsts.THIRD_TYPE_LARK));
        synThirdInfoEntity.setDataType(Integer.valueOf(SynThirdConsts.DATA_TYPE_USER));
        synThirdInfoEntity.setSysObjId(userEntity.getId());
        synThirdInfoEntity.setThirdObjId(userId);
        synThirdInfoEntity.setThirdName(userEntity.getRealName());
        synThirdInfoEntity.setDescription(resp.getMsg());
        if (SUCCESS.equals(resp.getMsg())) {
            synThirdInfoEntity.setEnabledMark(SynThirdConsts.SYN_STATE_OK);
        } else {
            synThirdInfoEntity.setEnabledMark(SynThirdConsts.SYN_STATE_FAIL);
        }
        
        synThirdInfoEntity.setLastModifyTime(DateUtil.getNowDate());
        synThirdInfoMapper.insert(synThirdInfoEntity);
        return null;
    }
    
    private JSONObject setLarkUser(UserEntity userEntity, User user) throws ParseException {
        JSONObject retMsg = new JSONObject();
        retMsg.put(KeyConst.CODE, true);
        retMsg.put(KeyConst.ERROR, "");
        
        // 验证邮箱格式的格式合法性、唯一性
        if (StringUtil.isNotEmpty(userEntity.getEmail()) && !RegexUtils.checkEmail(userEntity.getEmail())) {
            retMsg.put(KeyConst.CODE, false);
            retMsg.put(KeyConst.ERROR, "邮箱格式不合法！");
            retMsg.put(DING_USER_OBJECT, null);
            return retMsg;
        }
        
        // 判断手机号的合法性
        if (StringUtil.isNotEmpty(userEntity.getMobilePhone()) && !RegexUtils.checkMobile(
                userEntity.getMobilePhone())) {
            retMsg.put(KeyConst.CODE, false);
            retMsg.put(KeyConst.ERROR, "手机号不合法！");
            retMsg.put(DING_USER_OBJECT, null);
            return retMsg;
        }
        
        user.setUserId(userEntity.getId());
        user.setName(userEntity.getRealName());
        user.setMobile(userEntity.getMobilePhone());
        user.setEmployeeNo(userEntity.getAccount());
        
        user.setWorkStation(userEntity.getPostalAddress());
        
        if (userEntity.getEntryDate() != null) {
            String entryDate = DateUtil.daFormat(userEntity.getEntryDate());
            DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
            df.setTimeZone(TimeZone.getTimeZone("GMT"));
            if (df.parse(entryDate).getTime() > 0) {
                user.setJoinTime((int) df.parse(entryDate).getTime());
            }
        }
        List<UserRelationEntity> userRelationList = userRelationService.getListByObjectType(userEntity.getId(),
                "Organize");
        List<String> objectIdList = userRelationList.stream()
                .map(UserRelationEntity::getObjectId)
                .collect(Collectors.toList());
        retMsg = checkDepartmentSysToLark(objectIdList);
        if (retMsg.getBooleanValue(KeyConst.CODE)) {
            user.setDepartmentIds(retMsg.getString(KeyConst.FLAG).split(","));
        } else {
            retMsg.put(KeyConst.CODE, false);
            retMsg.put(KeyConst.ERROR, "部门找不到对应的飞书ID！");
            retMsg.put(DING_USER_OBJECT, null);
            return retMsg;
        }
        user.setEmail(userEntity.getEmail());
        
        retMsg.put(DING_USER_OBJECT, user);
        return retMsg;
    }
    
    private JSONObject checkDepartmentSysToLark(List<String> objectIdList) {
        JSONObject retMsg = new JSONObject();
        List<String> thirdIdList = new ArrayList<>();
        retMsg.put(KeyConst.CODE, true);
        retMsg.put(KeyConst.ERROR, "");
        
        for (int i = 0; i < objectIdList.size(); i++) {
            SynThirdInfoEntity synThirdInfoEntity = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                    SynThirdConsts.DATA_TYPE_ORG, objectIdList.get(i));
            if (synThirdInfoEntity != null) {
                if ("".equals(String.valueOf(synThirdInfoEntity.getThirdObjId())) || "null".equals(
                        String.valueOf(synThirdInfoEntity.getThirdObjId()))) {
                    retMsg.put(KeyConst.CODE, true);
                    retMsg.put(KeyConst.FLAG, "2");
                    retMsg.put(KeyConst.ERROR, "同步表中部门对应的飞书ID为空!");
                    thirdIdList.add(synThirdInfoEntity.getThirdObjId());
                } else {
                    retMsg.put(KeyConst.CODE, true);
                    retMsg.put(KeyConst.FLAG, "1");
                    thirdIdList.add(synThirdInfoEntity.getThirdObjId());
                }
            } else {
                if (i == objectIdList.size() - 1) {
                    boolean b = (boolean) retMsg.get(KeyConst.CODE);
                    if (!b) {
                        // 上级部门未同步
                        retMsg.put(KeyConst.CODE, false);
                        retMsg.put(KeyConst.FLAG, "3");
                        retMsg.put(KeyConst.ERROR, "部门未同步到飞书!");
                    }
                }
                
            }
            
        }
        retMsg.put(KeyConst.FLAG, String.join(",", thirdIdList));
        return retMsg;
    }
    
    @Override
    public void updateUserSysToLark(List<String> departmentIds, UserEntity userEntity, Client client,
            String thirdUserId) throws Exception {
        UpdateUserReq updateUserReq = new UpdateUserReq();
        updateUserReq.setUserId(thirdUserId);
        updateUserReq.setUserIdType(SynThirdConsts.LARK_USER_ID_TYPE);
        updateUserReq.setDepartmentIdType(SynThirdConsts.LARK_DEP_ID_TYPE);
        User user = User.newBuilder()
                .userId(thirdUserId)
                .departmentIds(departmentIds.toArray(new String[0]))
                .employeeType(1)
                .email(null != userEntity.getEmail() ? userEntity.getEmail() : "")
                .gender(Integer.valueOf(null != userEntity.getGender() ? userEntity.getGender() : "0"))
                .mobile(null != userEntity.getMobilePhone() ? userEntity.getMobilePhone() : "")
                .name(null != userEntity.getRealName() ? userEntity.getRealName() : "")
                .nickname(null != userEntity.getNickName() ? userEntity.getNickName() : "")
                .build();
        updateUserReq.setUser(user);
        UpdateUserResp resp = client.contact().v3().user().update(updateUserReq);
        log.info(resp.getMsg());
        SynThirdInfoEntity info = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_USER, userEntity.getId());
        info.setLastModifyTime(new Date());
        info.setDescription(resp.getMsg());
        synThirdInfoMapper.updateById(info);
    }
    
    @Override
    public void synHomeOrgToLark(String secretId, String secretKey, String departmentId) throws Exception {
        List<OrganizeEntity> departmentAll = new ArrayList<>();
        departmentAll = organizeService.getOrganizeDepartmentAll(departmentId, departmentAll);
        departmentAll = departmentAll.stream()
                .filter(t -> !t.getId().equals(departmentId))
                .sorted(Comparator.comparing(t -> {
                    String organizeIdTree = t.getOrganizeIdTree();
                    String[] split = organizeIdTree.split(",");
                    return split.length;
                }))
                .collect(Collectors.toList());
        List<SynThirdInfoEntity> synThirdInfoEntities = synThirdInfoMapper.getListByThird(
                SynThirdConsts.THIRD_TYPE_LARK, SynThirdConsts.DATA_TYPE_ORG);
        boolean b = synThirdInfoEntities.stream().anyMatch(t -> departmentId.equals(t.getSysObjId()));
        //如果为空，先创建顶级节点
        if (!b || CollUtil.isEmpty(synThirdInfoEntities)) {
            SynThirdInfoEntity synThirdInfoEntity = new SynThirdInfoEntity();
            synThirdInfoEntity.setThirdObjId("0");
            synThirdInfoEntity.setSysObjId(departmentId);
            synThirdInfoEntity.setThirdType(Integer.valueOf(SynThirdConsts.THIRD_TYPE_LARK));
            synThirdInfoEntity.setDataType(Integer.valueOf(SynThirdConsts.DATA_TYPE_ORG));
            synThirdInfoEntity.setLastModifyTime(new Date());
            synThirdInfoMapper.insert(synThirdInfoEntity);
        }
        List<String> collect = new ArrayList<>();
        if (CollUtil.isNotEmpty(synThirdInfoEntities)) {
            collect = synThirdInfoEntities.stream().map(SynThirdInfoEntity::getSysObjId).collect(Collectors.toList());
        }
        
        for (OrganizeEntity organizeEntity : departmentAll) {
            if (collect.contains(organizeEntity.getId())) {
                this.updateOrgToLark(secretId, secretKey, organizeEntity);
            } else {
                this.createOrgToLark(secretId, secretKey, organizeEntity);
            }
        }
    }
    
    @Override
    public void createOrgToLark(String secretId, String secretKey, OrganizeEntity organizeEntity) throws Exception {
        String parentId = organizeEntity.getParentId();
        //找上级
        SynThirdInfoEntity infoBySysObjId = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_ORG, parentId);
        Client client = Client.newBuilder(secretId, secretKey).build();
        String id = UUID.randomUUID().toString();
        CreateDepartmentReq req = CreateDepartmentReq.newBuilder()
                .departmentIdType(SynThirdConsts.LARK_DEP_ID_TYPE)
                .clientToken(UUID.randomUUID().toString())
                .department(Department.newBuilder()
                        .name(organizeEntity.getFullName())
                        .parentDepartmentId(infoBySysObjId.getThirdObjId().trim())
                        .departmentId(id)
                        .order(organizeEntity.getSortCode() == null ? "0" : organizeEntity.getSortCode().toString())
                        .groupChatEmployeeTypes(new Integer[] {1})
                        .build())
                .build();
        
        CreateDepartmentResp resp = client.contact().v3().department().create(req);
        
        SynThirdInfoEntity synThirdInfoEntity = new SynThirdInfoEntity();
        if (resp.getMsg().contains("department name duplicate")) {
            List<Department> organizeFromLark = getOrganizeFromLark(secretId, secretKey);
            List<Department> departmentList = organizeFromLark.stream()
                    .filter(t -> t.getName().equals(organizeEntity.getFullName()))
                    .collect(Collectors.toList());
            Department department = departmentList.get(0);
            synThirdInfoEntity.setThirdObjId(department.getDepartmentId());
        } else {
            synThirdInfoEntity.setThirdObjId(id);
        }
        
        synThirdInfoEntity.setSysObjId(organizeEntity.getId());
        synThirdInfoEntity.setThirdType(Integer.valueOf(SynThirdConsts.THIRD_TYPE_LARK));
        synThirdInfoEntity.setDataType(Integer.valueOf(SynThirdConsts.DATA_TYPE_ORG));
        synThirdInfoEntity.setThirdName(organizeEntity.getFullName());
        synThirdInfoEntity.setLastModifyTime(new Date());
        if (SUCCESS.equals(resp.getMsg().trim())) {
            synThirdInfoEntity.setEnabledMark(1);
        } else {
            synThirdInfoEntity.setEnabledMark(2);
            synThirdInfoEntity.setDescription(resp.getMsg());
        }
        synThirdInfoMapper.insert(synThirdInfoEntity);
        log.info(resp.getMsg());
    }
    
    @Override
    public void updateOrgToLark(String secretId, String secretKey, OrganizeEntity organizeEntity) throws Exception {
        String parentId = organizeEntity.getParentId();
        //找上级
        SynThirdInfoEntity parentSynInfo = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_ORG, parentId);
        Client client = Client.newBuilder(secretId, secretKey).build();
        
        SynThirdInfoEntity info = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_ORG, organizeEntity.getId());
        
        UpdateDepartmentReq req = UpdateDepartmentReq.newBuilder()
                .userIdType(SynThirdConsts.LARK_USER_ID_TYPE)
                .departmentIdType(SynThirdConsts.LARK_DEP_ID_TYPE)
                .departmentId(info.getThirdObjId())
                .department(Department.newBuilder()
                        .name(organizeEntity.getFullName())
                        .parentDepartmentId(parentSynInfo.getThirdObjId())
                        .order(organizeEntity.getSortCode() != null ? organizeEntity.getSortCode().toString() : "1")
                        .groupChatEmployeeTypes(new Integer[] {1})
                        .build())
                .build();
        
        UpdateDepartmentResp resp = client.contact().v3().department().update(req);
        //更新同步表
        if (SUCCESS.equals(resp.getMsg().trim())) {
            info.setThirdName(organizeEntity.getFullName());
            info.setEnabledMark(1);
        } else {
            info.setEnabledMark(2);
            info.setDescription(resp.getMsg());
        }
        synThirdInfoMapper.updateById(info);
        log.info(resp.getMsg());
    }
    
    @Override
    public void synLarkUserToHome(String secretId, String secretKey, String departmentId) throws Exception {
        // 构建client
        Client client = Client.newBuilder(secretId, secretKey).build();
        List<Department> departmentList = getOrganizeFromLark(secretId, secretKey);
        departmentList.add(Department.newBuilder().departmentId("0").build());
        List<User> all = new ArrayList<>();
        for (Department department : departmentList) {
            // 创建请求对象
            ListUserReq req = ListUserReq.newBuilder()
                    .userIdType(SynThirdConsts.LARK_USER_ID_TYPE)
                    .departmentIdType(SynThirdConsts.LARK_DEP_ID_TYPE)
                    .departmentId(department.getDepartmentId())
                    .build();
            ListUserResp resp = client.contact().v3().user().list(req);
            if (null != resp && null != resp.getData() && null != resp.getData().getItems()) {
                User[] items = resp.getData().getItems();
                all.addAll(Arrays.asList(items));
            }
        }
        for (User user : all) {
            SynThirdInfoEntity infoByThirdObjId = synThirdInfoMapper.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_LARK,
                    SynThirdConsts.DATA_TYPE_USER, user.getUserId());
            if (null != infoByThirdObjId) {
                this.updateUserLarkToSys(user);
            } else {
                this.createUserLarkToSys(user);
            }
        }
        
    }
    
    @Override
    public void createUserLarkToSys(User user) {
        String description = "";
        Integer synState = 0;
        String sysObjId = "";
        // 检测账户唯一
        UserEntity userAccount = userService.getUserByAccount(user.getUserId());
        String[] departmentIds = user.getDepartmentIds();
        List<String> deptIdStrList = Arrays.stream(departmentIds).collect(Collectors.toList());
        QueryWrapper<SynThirdInfoEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().in(SynThirdInfoEntity::getThirdObjId, deptIdStrList);
        wrapper.lambda().eq(SynThirdInfoEntity::getThirdType, Integer.valueOf(SynThirdConsts.THIRD_TYPE_LARK));
        List<SynThirdInfoEntity> synThirdInfoEntities = synThirdInfoMapper.selectList(wrapper);
        if (userAccount != null) {
            // 查询用户id在不在同步表
            boolean hasExist = synThirdInfoMapper.getBySysObjId(userAccount.getId(), SynThirdConsts.THIRD_TYPE_LARK);
            if (!hasExist) {
                description = "账户名重复:线上userId" + user.getUserId() + "自动合并为本地账号";
                synState = SynThirdConsts.SYN_STATE_OK;
                sysObjId = userAccount.getId();
            }
            
            List<String> orgList = synThirdInfoEntities.stream()
                    .map(SynThirdInfoEntity::getSysObjId)
                    .collect(Collectors.toList());
            List<String> posList = new ArrayList<>();
            for (String org : orgList) {
                UserRelationEntity orgRelation = new UserRelationEntity();
                orgRelation.setId(RandomUtil.uuId());
                orgRelation.setObjectType(PermissionConst.ORGANIZE);
                orgRelation.setObjectId(org);
                orgRelation.setUserId(userAccount.getId());
                userRelationService.save(orgRelation);
            }
            List<PositionEntity> listByOrganizeId = positionService.getListByOrgIds(orgList);
            List<PositionEntity> positionEntityList = listByOrganizeId.stream()
                    .filter(t -> t.getDefaultMark().equals(1))
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(positionEntityList)) {
                posList.addAll(positionEntityList.stream().map(SuperBaseEntity::getId).collect(Collectors.toList()));
            }
            List<UserRelationEntity> relationEntities = userRelationService.getListByUserId(userAccount.getId(),
                    PermissionConst.POSITION);
            for (String pos : posList) {
                if (relationEntities.stream().anyMatch(t -> t.getObjectId().equals(pos))) {
                    continue;
                }
                UserRelationEntity posRelation = new UserRelationEntity();
                posRelation.setId(RandomUtil.uuId());
                posRelation.setObjectType(PermissionConst.POSITION);
                posRelation.setObjectId(pos);
                posRelation.setUserId(userAccount.getId());
                userRelationService.save(posRelation);
            }
        } else {
            // 判断中间表用户组织是否存在
            UserEntity userEntity = new UserEntity();
            if (synThirdInfoEntities != null && !synThirdInfoEntities.isEmpty()) {
                // 返回值初始化
                userEntity.setId(RandomUtil.uuId());
                userEntity.setHeadIcon(FlowNature.SYSTEM_HEAD_ICON);
                userEntity.setAccount(user.getUserId());
                // 工号
                userEntity.setEmail(user.getEmail());
                userEntity.setGender(String.valueOf(user.getGender()));
                userEntity.setMobilePhone(user.getMobile());
                userEntity.setRealName(user.getName());
                userEntity.setEnabledMark(1);
                if (StringUtils.isBlank(userEntity.getOrganizeId())) {
                    String orgId = synThirdInfoMapper.getSysByThird(String.valueOf(deptIdStrList.get(0)));
                    userEntity.setOrganizeId(orgId);
                }
                
                sysObjId = userEntity.getId();
                List<String> orgIdList = new ArrayList<>();
                List<String> posIdList = new ArrayList<>();
                for (String deptIdStr : deptIdStrList) {
                    String orgId = synThirdInfoMapper.getSysByThird(deptIdStr);
                    List<String> ids = new ArrayList<>();
                    ids.add(orgId);
                    List<PositionEntity> listByOrganizeId = positionService.getListByOrgIds(ids);
                    List<PositionEntity> positionEntityList = listByOrganizeId.stream()
                            .filter(t -> t.getDefaultMark().equals(1))
                            .collect(Collectors.toList());
                    if (CollUtil.isNotEmpty(positionEntityList)) {
                        posIdList.add(positionEntityList.get(0).getId());
                    }
                    orgIdList.add(orgId);
                }
                userEntity.setPositionId(String.join(",", posIdList));
                userEntity.setOrganizeId(String.join(",", orgIdList));
                userEntity.setSortCode(0L);
                userService.create(userEntity);
                synState = SynThirdConsts.SYN_STATE_OK;
            }
        }
        SynThirdInfoEntity synThirdInfoEntity = new SynThirdInfoEntity();
        synThirdInfoEntity.setSysObjId(sysObjId);
        synThirdInfoEntity.setThirdObjId(user.getUserId());
        synThirdInfoEntity.setThirdType(Integer.valueOf(SynThirdConsts.THIRD_TYPE_LARK));
        synThirdInfoEntity.setThirdName(user.getName());
        synThirdInfoEntity.setDataType(Integer.valueOf(SynThirdConsts.DATA_TYPE_USER));
        synThirdInfoEntity.setDescription(description);
        synThirdInfoEntity.setEnabledMark(synState);
        synThirdInfoEntity.setLastModifyTime(new Date());
        synThirdInfoMapper.insert(synThirdInfoEntity);
        
    }
    
    @Override
    public void updateUserLarkToSys(User user) {
        String userId = user.getUserId();
        UserEntity userEntity = userService.getUserByAccount(userId);
        // 更新系统用户表
        String[] deptIdList = user.getDepartmentIds();
        
        List<String> deptIdStrList = Arrays.stream(deptIdList).collect(Collectors.toList());
        QueryWrapper<SynThirdInfoEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().in(SynThirdInfoEntity::getThirdObjId, deptIdStrList);
        wrapper.lambda().eq(SynThirdInfoEntity::getThirdType, Integer.valueOf(SynThirdConsts.THIRD_TYPE_LARK));
        List<SynThirdInfoEntity> synThirdInfoEntities = synThirdInfoMapper.selectList(wrapper);
        List<String> orgList = synThirdInfoEntities.stream()
                .map(SynThirdInfoEntity::getSysObjId)
                .collect(Collectors.toList());
        List<String> posList = new ArrayList<>();
        for (String org : orgList) {
            UserRelationEntity orgRelation = new UserRelationEntity();
            orgRelation.setId(RandomUtil.uuId());
            orgRelation.setObjectType(PermissionConst.ORGANIZE);
            orgRelation.setObjectId(org);
            orgRelation.setUserId(userEntity.getId());
            userRelationService.save(orgRelation);
        }
        List<PositionEntity> listByOrganizeId = positionService.getListByOrgIds(orgList);
        List<PositionEntity> positionEntityList = listByOrganizeId.stream()
                .filter(t -> t.getDefaultMark().equals(1))
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(positionEntityList)) {
            posList.addAll(positionEntityList.stream().map(SuperBaseEntity::getId).collect(Collectors.toList()));
        }
        List<UserRelationEntity> relationEntities = userRelationService.getListByUserId(userEntity.getId(),
                PermissionConst.POSITION);
        for (String pos : posList) {
            if (relationEntities.stream().anyMatch(t -> t.getObjectId().equals(pos))) {
                continue;
            }
            UserRelationEntity posRelation = new UserRelationEntity();
            posRelation.setId(RandomUtil.uuId());
            posRelation.setObjectType(PermissionConst.POSITION);
            posRelation.setObjectId(pos);
            posRelation.setUserId(userEntity.getId());
            userRelationService.save(posRelation);
        }
        userEntity.setRealName(null != user.getName() ? user.getName() : "");
        userEntity.setGender(null != user.getGender() ? user.getGender().toString() : "");
        userService.update(userEntity.getId(), userEntity);
        
        //更新同步表
        SynThirdInfoEntity entity = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_USER, userEntity.getId());
        if (entity != null) {
            entity.setEnabledMark(SynThirdConsts.SYN_STATE_OK);
            entity.setThirdName(user.getName());
            entity.setThirdObjId(user.getUserId());
            entity.setLastModifyTime(new Date());
            synThirdInfoMapper.updateById(entity);
        }
    }
    
    @Override
    public void synHomeUserToLark(String secretId, String secretKey) throws Exception {
        //同步过的组织
        List<SynThirdInfoEntity> synThirdInfoEntities = synThirdInfoMapper.getListByThird(
                SynThirdConsts.THIRD_TYPE_LARK, SynThirdConsts.DATA_TYPE_ORG);
        //本地第三方组织关系集合
        Map<String, String> sysToThirdMap = synThirdInfoEntities.stream()
                .collect(Collectors.toMap(SynThirdInfoEntity::getSysObjId, SynThirdInfoEntity::getThirdObjId,
                        (existing, replacement) -> existing));
        List<String> orgList = synThirdInfoEntities.stream()
                .map(SynThirdInfoEntity::getSysObjId)
                .collect(Collectors.toList());
        List<UserRelationEntity> listByObjectIdAll = userRelationService.getListByOrgId(orgList);
        //用户与本地组织关系集合
        Map<String, List<String>> userOrganizeMap = listByObjectIdAll.stream()
                .collect(Collectors.groupingBy(UserRelationEntity::getUserId,
                        Collectors.mapping(UserRelationEntity::getObjectId, Collectors.toList())));
        //获取用户所属部门id
        Map<String, List<String>> map = new HashMap<>();
        for (Map.Entry<String, List<String>> key : userOrganizeMap.entrySet()) {
            List<String> list = key.getValue();
            List<String> strings = new ArrayList<>();
            for (String s : list) {
                String thirdId = sysToThirdMap.get(s);
                strings.add(thirdId);
            }
            map.put(key.getKey(), strings);
        }
        
        List<SynThirdInfoEntity> synUserList = synThirdInfoMapper.getListByThird(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_USER);
        
        Client client = Client.newBuilder(secretId, secretKey).build();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            UserEntity info = userService.getInfo(key);
            if (synUserList.stream().noneMatch(t -> t.getSysObjId().equals(entry.getKey()))) {
                this.createUserSysToLark(entry.getValue(), info, client);
            } else {
                List<SynThirdInfoEntity> collect = synUserList.stream()
                        .filter(t -> t.getSysObjId().equals(key))
                        .collect(Collectors.toList());
                this.updateUserSysToLark(entry.getValue(), info, client, collect.get(0).getThirdObjId());
            }
        }
    }
    
    @Override
    public void unifyDepartmentSysToLark(OrganizeEntity entity, String creatDep) {
        SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
        Integer fsSynIsSynOrg = socialsConfig.getFsIsSynOrg();
        if (fsSynIsSynOrg == null || fsSynIsSynOrg != 1) {
            return;
        }
        //找上级
        SynThirdInfoEntity synThirdInfoEntity = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_ORG, entity.getParentId());
        if (BeanUtil.isEmpty(synThirdInfoEntity)) {
            return;
        }
        String fsSupplierId = socialsConfig.getFsSupplierId();
        IntgSupplierInfoVo intgSupplierInfoVo = intgSupplierService.getInfo(fsSupplierId);
        try {
            switch (creatDep) {
                case SynThirdConsts.CREAT_DEP:
                    this.createOrgToLark(intgSupplierInfoVo.getSecretId(), intgSupplierInfoVo.getSecretKey(), entity);
                    break;
                case SynThirdConsts.UPDATE_DEP:
                    this.updateOrgToLark(intgSupplierInfoVo.getSecretId(), intgSupplierInfoVo.getSecretKey(), entity);
                    break;
                case SynThirdConsts.DELETE_DEP:
                    this.deleteOrgSysToLark(intgSupplierInfoVo.getSecretId(), intgSupplierInfoVo.getSecretKey(),
                            entity.getId());
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        
    }
    
    @Override
    public void singleUserToLark(List<UserEntity> userList, String positionId) throws Exception {
        SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
        String fsSupplierId = socialsConfig.getFsSupplierId();
        Integer fsIsSynUser = socialsConfig.getFsIsSynUser();
        if (StringUtils.isBlank(fsSupplierId) || fsIsSynUser == null || fsIsSynUser != 1) {
            return;
        }
        PositionEntity positionEntity = positionService.getInfo(positionId);
        String organizeId = positionEntity.getOrganizeId();
        List<SynThirdInfoEntity> synThirdInfoOrg = synThirdInfoMapper.getListByThird(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_ORG);
        Map<String, SynThirdInfoEntity> map = synThirdInfoOrg.stream()
                .collect(Collectors.toMap(SynThirdInfoEntity::getSysObjId, t -> t));
        boolean b = synThirdInfoOrg.stream().anyMatch(t -> t.getSysObjId().equals(organizeId));
        if (!b) {
            return;
        }
        List<SynThirdInfoEntity> synThirdInfoUser = synThirdInfoMapper.getListByThird(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_USER);
        
        IntgSupplierInfoVo info = intgSupplierService.getInfo(fsSupplierId);
        Client client = Client.newBuilder(info.getSecretId(), info.getSecretKey()).build();
        for (UserEntity entity : userList) {
            List<UserRelationEntity> relationEntities = userRelationService.getListByUserId(entity.getId(),
                    PermissionConst.ORGANIZE);
            List<String> departmentIds = relationEntities.stream().map(t -> {
                String orgId = t.getObjectId();
                if (null != map.get(orgId)) {
                    SynThirdInfoEntity synThirdInfoEntity = map.get(orgId);
                    return synThirdInfoEntity.getThirdObjId();
                }
                return null;
            }).filter(Objects::nonNull).collect(Collectors.toList());
            List<SynThirdInfoEntity> isExist = synThirdInfoUser.stream()
                    .filter(t -> t.getSysObjId().equals(entity.getId()))
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(isExist)) {
                this.updateUserSysToLark(departmentIds, entity, client, isExist.get(0).getThirdObjId());
            } else {
                this.createUserSysToLark(departmentIds, entity, client);
            }
        }
        
    }
    
    @Override
    public void singleUserToLark(UserEntity userEntity, List<String> orgIds) throws Exception {
        SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
        String fsSupplierId = socialsConfig.getFsSupplierId();
        Integer fsIsSynUser = socialsConfig.getFsIsSynUser();
        if (StringUtils.isBlank(fsSupplierId) || fsIsSynUser == null || fsIsSynUser != 1) {
            return;
        }
        List<SynThirdInfoEntity> synThirdInfoOrg = synThirdInfoMapper.getListByThird(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_ORG);
        List<String> collect = synThirdInfoOrg.stream()
                .filter(t -> orgIds.contains(t.getSysObjId()))
                .map(SynThirdInfoEntity::getThirdObjId)
                .collect(Collectors.toList());
        SynThirdInfoEntity synThirdUserInfo = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_USER, userEntity.getId());
        IntgSupplierInfoVo info = intgSupplierService.getInfo(fsSupplierId);
        Client client = Client.newBuilder(info.getSecretId(), info.getSecretKey()).build();
        if (BeanUtil.isNotEmpty(synThirdUserInfo)) {
            this.updateUserSysToLark(collect, userEntity, client, synThirdUserInfo.getThirdObjId());
        } else {
            this.createUserSysToLark(collect, userEntity, client);
        }
        
    }
    
    @Override
    public void updateUserSysToLarkAlone(UserEntity entity) throws Exception {
        SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
        if (StringUtils.isEmpty(socialsConfig.getFsSupplierId()) || StringUtils.isEmpty(socialsConfig.getFsDepartment())
                || socialsConfig.getFsIsSynUser() != 1) {
            return;
        }
        String fsSupplierId = socialsConfig.getFsSupplierId();
        IntgSupplierInfoVo info = intgSupplierService.getInfo(fsSupplierId);
        Client client = Client.newBuilder(info.getSecretId(), info.getSecretKey()).build();
        SynThirdInfoEntity userSync = synThirdInfoMapper.getInfoBySysObjId(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_USER, entity.getId());
        List<UserRelationEntity> relationEntities = userRelationService.getListByUserId(entity.getId(),
                PermissionConst.ORGANIZE);
        List<String> orgIds = relationEntities.stream()
                .map(UserRelationEntity::getObjectId)
                .collect(Collectors.toList());
        List<SynThirdInfoEntity> synThirdInfoEntities = synThirdInfoMapper.getListByThird(
                SynThirdConsts.THIRD_TYPE_LARK, SynThirdConsts.DATA_TYPE_ORG);
        List<String> collect = synThirdInfoEntities.stream()
                .filter(t -> orgIds.contains(t.getSysObjId()))
                .map(SynThirdInfoEntity::getThirdObjId)
                .collect(Collectors.toList());
        updateUserSysToLark(collect, entity, client, userSync.getThirdObjId());
    }
}



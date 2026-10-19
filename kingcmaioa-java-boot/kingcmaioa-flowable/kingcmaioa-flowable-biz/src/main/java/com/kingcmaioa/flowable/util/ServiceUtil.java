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
package com.kingcmaioa.flowable.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.CommonVariate;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.base.model.flow.DataModel;
import com.kingcmaioa.base.model.flow.FlowFormDataModel;
import com.kingcmaioa.base.model.flow.FlowStateModel;
import com.kingcmaioa.base.model.schedule.ScheduleNewCrForm;
import com.kingcmaioa.base.model.systemconfig.SysConfigModel;
import com.kingcmaioa.base.service.BillRuleService;
import com.kingcmaioa.base.service.CommonVariateService;
import com.kingcmaioa.base.service.CommonWordsService;
import com.kingcmaioa.base.service.DataInterfaceService;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.ScheduleNewApi;
import com.kingcmaioa.base.service.SignService;
import com.kingcmaioa.base.service.SystemConfigApi;
import com.kingcmaioa.base.service.SystemService;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.constant.AuthorizeConst;
import com.kingcmaioa.constant.CodeConst;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.emnus.SysParamEnum;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.extend.service.DocumentApi;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.model.template.TemplateExportModel;
import com.kingcmaioa.flowable.model.util.FlowContextHolder;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.message.model.SentMessageForm;
import com.kingcmaioa.message.service.SendMsgService;
import com.kingcmaioa.model.SystemParamModel;
import com.kingcmaioa.model.document.FlowFileModel;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import com.kingcmaioa.onlinedev.model.VisualParamModel;
import com.kingcmaioa.permission.entity.AuthorizeEntity;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.RoleRelationEntity;
import com.kingcmaioa.permission.entity.SignEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.permission.model.authorize.AuthorizeVO;
import com.kingcmaioa.permission.service.AuthorizeService;
import com.kingcmaioa.permission.service.CodeNumService;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.RoleRelationService;
import com.kingcmaioa.permission.service.UserRelationService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.DataFileExport;
import com.kingcmaioa.util.enums.DictionaryDataEnum;
import com.kingcmaioa.visual.service.VisualdevApi;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.kingcmaioa.util.Constants.ADMIN_KEY;

@Component
@RequiredArgsConstructor
public class ServiceUtil {
    
    private final DictionaryDataService dictionaryDataApi;
    
    private final UserRelationService userRelationApi;
    
    private final UserService userApi;
    
    private final RoleRelationService roleRelationApi;
    
    private final OrganizeService organizeApi;
    
    private final PositionService positionApi;
    
    private final CodeNumService codeNumApi;
    
    private final DataSetService dataSetApi;
    
    private final DataInterfaceService dataInterfaceApi;
    
    private final SendMsgService sendMessageApi;
    
    private final DataFileExport fileExport;
    
    private final CommonWordsService commonWordsApi;
    
    private final SignService signApi;
    
    private final AuthorizeService authorizeApi;
    
    private final CommonVariateService commonVariateApi;
    
    private final VisualdevApi visualdevApi;
    
    private final DocumentApi documentApi;
    
    private final BillRuleService billRuleApi;
    
    private final SystemConfigApi systemConfigApi;
    
    private final SystemService systemApi;
    
    private final ScheduleNewApi scheduleNewApi;
    
    // 创建日程
    public void createSchedule(ScheduleNewCrForm fo) throws WorkFlowException {
        ActionResult<Object> result = scheduleNewApi.create(fo);
        if (!ObjectUtil.equals(Constants.SUCCESS, result.getCode())) {
            throw new WorkFlowException(result.getMsg());
        }
    }
    
    // 获取系统配置
    public SysConfigModel getSysConfig() {
        ActionResult<SysConfigModel> actionResult = systemConfigApi.list();
        return actionResult.getData();
    }
    
    // 获取系统配置，流程签收
    public boolean getFlowSign() {
        SysConfigModel data = getSysConfig();
        return data.getFlowSign() == 0;
    }
    
    // 获取系统配置，流程办理
    public boolean getFlowTodo() {
        SysConfigModel data = getSysConfig();
        return data.getFlowTodo() == 0;
    }
    
    // 流水号
    public String getBillNumber() {
        return billRuleApi.getBillNumber(FlowNature.REVOKE_BILL_CODE, false);
    }
    
    // -------------------------------签名-----------------------------
    public void updateSign(String signId, String signImg) {
        SignEntity signEntity = signApi.getById(signId);
        if (null != signEntity) {
            signApi.updateDefault(signId);
        } else {
            signEntity = new SignEntity();
            signEntity.setIsDefault(1);
            signEntity.setSignImg(signImg);
            signApi.create(signEntity);
        }
    }
    
    // -------------------------------流程编码-----------------------------
    public String getCode() {
        return codeNumApi.getCodeOnce(CodeConst.LC);
    }
    
    // -------------------------------常用语-----------------------------
    public void addCommonWordsNum(String handleOpinion) {
        commonWordsApi.addCommonWordsNum(handleOpinion);
    }
    
    // -------------------------------文件-----------------------------
    // 判断是否存在归档文件，不存在为true
    public Boolean checkFlowFile(String taskId) {
        return documentApi.checkFlowFile(taskId);
    }
    
    // 获取归档文件
    public List<Map<String, Object>> getFlowFile(FlowFileModel model) {
        return documentApi.getFlowFile(model);
    }
    
    // -------------------------------流程全部权限-----------------------------
    public List<String> getPermission(String userId) {
        return getPermission(userId, AuthorizeConst.FLOW);
    }
    
    public List<String> getPermission(String userId, String itmeType) {
        List<String> userIdList = ImmutableList.of(userId);
        List<String> objectIdList = getListByUserIdAll(userIdList).stream()
                .filter(e -> Objects.equals(PermissionConst.POSITION, e.getObjectType()))
                .map(UserRelationEntity::getObjectId)
                .collect(Collectors.toList());
        List<String> roleId = getRoleObjectId(userIdList).stream()
                .map(RoleRelationEntity::getRoleId)
                .collect(Collectors.toList());
        objectIdList.addAll(roleId);
        List<String> resList = new ArrayList<>();
        if (!objectIdList.isEmpty()) {
            resList = getAuthorizeObjectId(objectIdList).stream()
                    .filter(e -> e.getItemType().equals(itmeType))
                    .map(AuthorizeEntity::getItemId)
                    .collect(Collectors.toList());
        }
        return resList;
    }
    
    // -------------------------------发起权限-----------------------------
    public List<String> getLaunchPermission() {
        AuthorizeVO authorizeByUser = getAuthorizeByUser();
        return authorizeByUser.getFlowIdList();
    }
    
    // true是普通用户
    public boolean isCommonUser(String userId) {
        UserEntity userInfo = getUserInfo(userId);
        return userInfo == null || !Objects.equals(userInfo.getAccount(), ADMIN_KEY);
    }
    
    // 获取流程有发起权限的人员
    public List<UserEntity> getLaunchUserByTemplateId(TemplateEntity template, Pagination pagination) {
        if (ObjectUtil.equals(template.getVisibleType(), FlowNature.ALL)) {
            // 公开直接返回用户分页
            return userApi.getUserPage(pagination);
        }
        // 根据流程主键、权限为流程类型 获取权限关联
        List<String> userIdList = new ArrayList<>();
        List<AuthorizeEntity> authorizeList = getListByObjectAndItemIdAndType(template.getId()).stream()
                .filter(e -> !Objects.equals(PermissionConst.ORGANIZE, e.getObjectType()))
                .collect(Collectors.toList());
        for (AuthorizeEntity entity : authorizeList) {
            String objectType = PermissionConst.POSITION.equals(entity.getObjectType()) ? SysParamEnum.POS.getCode()
                    : SysParamEnum.ROLE.getCode();
            userIdList.add(entity.getObjectId() + "--" + objectType);
        }
        List<String> userListAll = this.getUserListAll(userIdList);
        return this.getUserName(userListAll, pagination);
    }
    
    //--------------------------------表单------------------------------
    public VisualdevEntity getFormInfo(String id) {
        return StringUtils.isNotEmpty(id) ? visualdevApi.getFormConfig(id) : null;
    }
    
    public List<VisualdevEntity> getFormList(List<String> formIds) {
        if (formIds.isEmpty()) {
            return new ArrayList<>();
        }
        return visualdevApi.getFormConfigList(formIds);
    }
    
    public void saveOrUpdateFormData(FlowFormDataModel model) throws WorkFlowException {
        ActionResult<Object> result = visualdevApi.saveOrUpdate(model);
        if (!ObjectUtil.equals(Constants.SUCCESS, result.getCode())) {
            throw new WorkFlowException(result.getMsg());
        }
    }
    
    public void deleteFormData(String formId, String id) {
        if (StringUtils.isBlank(formId) || StringUtils.isBlank(id)) {
            return;
        }
        visualdevApi.delete(formId, id);
    }
    
    public Map<String, Object> infoData(String formId, String id) {
        // 流程调用表单接口
        Map<String, Object> dataAll = new HashMap<>();
        if (StringUtils.isNotEmpty(formId) && StringUtils.isNotEmpty(id)) {
            ActionResult<Object> result = visualdevApi.info(formId, id);
            if (null != result && null != result.getData()) {
                dataAll = (Map<String, Object>) result.getData();
            }
        }
        return dataAll;
    }
    
    public void handleFormData(String flowId, Boolean isTransfer) throws WorkFlowException {
        try {
            Map<String, Map<String, Object>> allData = FlowContextHolder.getAllData();
            Map<String, List<Map<String, Object>>> formOperates = FlowContextHolder.getFormOperates();
            List<String> writeIdList = FlowContextHolder.getWriteIdList();
            for (String key : writeIdList) {
                String[] idList = key.split(KingcmaioaConst.SIDE_MARK);
                List<Map<String, Object>> operates = formOperates.get(key);
                Map<String, Object> formData = allData.get(key);
                formData = formData == null ? new HashMap<>() : formData;
                FlowFormDataModel model = new FlowFormDataModel();
                model.setFormId(idList[1]);
                model.setId(idList[0]);
                model.setMap(formData);
                model.setFormOperates(operates);
                model.setFlowId(flowId);
                model.setIsTransfer(isTransfer);
                this.saveOrUpdateFormData(model);
            }
        } finally {
            FlowContextHolder.clear();
        }
    }
    
    public List<Map<String, Object>> getListWithTableList(VisualDevJsonModel visualDevJsonModel,
            PaginationModel pagination, UserInfo userInfo) {
        return visualdevApi.getListWithTableList(visualDevJsonModel, pagination, userInfo);
    }
    
    public VisualdevEntity getReleaseInfo(String formId) {
        return visualdevApi.getReleaseInfo(formId);
    }
    
    public DataModel visualCreate(VisualdevEntity visualdevEntity, Map<String, Object> data) throws WorkFlowException {
        VisualParamModel visualParamModel = VisualParamModel.builder()
                .visualdevEntity(visualdevEntity)
                .data(data)
                .build();
        return visualdevApi.visualCreate(visualParamModel);
    }
    
    public DataModel visualUpdate(VisualdevEntity visualdevEntity, Map<String, Object> data, String id)
            throws WorkFlowException {
        VisualParamModel visualParamModel = VisualParamModel.builder()
                .visualdevEntity(visualdevEntity)
                .data(data)
                .id(id)
                .onlyUpdate(true)
                .build();
        return visualdevApi.visualUpdate(visualParamModel);
    }
    
    public void visualDelete(VisualdevEntity visualdevEntity, List<Map<String, Object>> dataList)
            throws WorkFlowException {
        VisualParamModel visualParamModel = VisualParamModel.builder()
                .visualdevEntity(visualdevEntity)
                .dataList(dataList)
                .build();
        visualdevApi.visualDelete(visualParamModel);
    }
    
    public void deleteSubTable(FlowFormDataModel model) throws SQLException, WorkFlowException {
        visualdevApi.deleteByTableName(model);
    }
    
    public void saveState(FlowStateModel stateModel) {
        visualdevApi.saveState(stateModel);
    }
    
    //--------------------------------数据字典------------------------------
    public List<DictionaryDataEntity> getDiList() {
        return dictionaryDataApi.getListByTypeDataCode(DictionaryDataEnum.BUSINESSTYPE.getDictionaryTypeId());
    }
    
    public List<DictionaryDataEntity> getDictionName(List<String> id) {
        return dictionaryDataApi.getDictionName(id);
    }
    
    //--------------------------------用户关系表------------------------------
    public List<UserRelationEntity> getListByUserIdAll(List<String> id) {
        return userRelationApi.getListByUserIdAll(id)
                .stream()
                .filter(t -> StringUtils.isNotEmpty(t.getObjectId()))
                .collect(Collectors.toList());
    }
    
    public List<UserRelationEntity> getListByObjectIdAll(List<String> id) {
        return userRelationApi.getListByObjectIdAll(id);
    }
    
    //--------------------------------用户权限------------------------------
    
    public List<AuthorizeEntity> getAuthorizeObjectId(List<String> objectIdList) {
        return authorizeApi.getListByObjectId(objectIdList);
    }
    
    public List<AuthorizeEntity> getListByObjectAndItemIdAndType(String templateId) {
        return authorizeApi.getListByObjectAndItemIdAndType(templateId, AuthorizeConst.FLOW);
    }
    
    public AuthorizeVO getAuthorizeByUser() {
        return authorizeApi.getAuthorizeByUser(false);
    }
    
    //--------------------------------用户------------------------------
    
    public String getAdmin() {
        UserEntity admin = userApi.getUserByAccount(ADMIN_KEY);
        return admin.getId();
    }
    
    public List<UserEntity> getUserByAccount(List<String> accountList) {
        List<UserEntity> list = new ArrayList<>();
        if (CollUtil.isEmpty(accountList)) {
            return list;
        }
        for (String account : accountList) {
            UserEntity user = userApi.getUserByAccount(account);
            if (null != user) {
                list.add(user);
            }
        }
        return list;
    }
    
    public List<UserEntity> getUserName(List<String> id) {
        return getUserName(id, false);
    }
    
    public List<UserEntity> getUserName(List<String> id, boolean enableMark) {
        if (id.isEmpty()) {
            return new ArrayList<>();
        }
        return userApi.getUserName(id, enableMark);
    }
    
    public List<UserEntity> getUserName(List<String> id, Pagination pagination) {
        if (id.isEmpty()) {
            return new ArrayList<>();
        }
        return userApi.getUserName(id, pagination);
    }
    
    public UserEntity getUserInfo(String id) {
        UserEntity entity = null;
        if (StringUtils.isNotEmpty(id)) {
            entity = id.equalsIgnoreCase(ADMIN_KEY) ? userApi.getUserByAccount(id) : userApi.getInfo(id);
        }
        return entity;
    }
    
    public List<String> getUserListAll(List<String> id) {
        if (id.isEmpty()) {
            return new ArrayList<>();
        }
        return userApi.getUserIdList(id);
    }
    
    //--------------------------------角色关系表------------------------------
    
    public List<RoleRelationEntity> getListByRoleId(List<String> roleIdList) {
        return roleRelationApi.getListByRoleId(roleIdList, PermissionConst.USER);
    }
    
    public List<RoleRelationEntity> getRoleObjectId(List<String> userId) {
        return roleRelationApi.getListByObjectId(userId, PermissionConst.USER);
    }
    
    //--------------------------------组织------------------------------
    
    public OrganizeEntity getOrganizeInfo(String id) {
        return StringUtils.isNotEmpty(id) ? organizeApi.getInfo(id) : null;
    }
    
    public List<OrganizeEntity> getDepartmentAll(String organizeId) {
        return organizeApi.getDepartmentAll(organizeId);
    }
    
    public List<OrganizeEntity> getOrganizeList(List<String> idList) {
        return organizeApi.getListByIds(idList);
    }
    
    //--------------------------------岗位------------------------------
    
    public PositionEntity getPositionInfo(String id) {
        return StringUtils.isNotEmpty(id) ? positionApi.getInfo(id) : null;
    }
    
    public List<PositionEntity> getChildPosition(String id) {
        return StringUtils.isNotEmpty(id) ? positionApi.getAllChild(id) : new ArrayList<>();
    }
    
    public List<PositionEntity> getListByOrgIds(List<String> orgIds) {
        return positionApi.getListByOrgIds(orgIds);
    }
    
    public List<PositionEntity> getPosList(List<String> idList) {
        return positionApi.getListByIds(idList);
    }
    
    //--------------------------------远端------------------------------
    public ActionResult<Object> infoToId(String interId, Map<String, String> parameterMap) {
        return dataSetApi.callData(interId, new HashMap<>(parameterMap));
    }
    
    public Map<String, String> getSystemFieldValue() {
        return userApi.getSystemFieldValue(new SystemParamModel());
    }
    
    //--------------------------------应用------------------------------
    
    public String getSystemCodeById(String systemCode) {
        List<String> systemIdList = ImmutableList.of(KingcmaioaConst.MAIN_SYSTEM_CODE, KingcmaioaConst.WORK_FLOW_CODE);
        String systemId = KingcmaioaConst.MAIN_SYSTEM_CODE;
        if (StringUtils.isEmpty(systemCode)) {
            return systemId;
        }
        if (systemIdList.contains(systemCode)) {
            return "";
        }
        SystemEntity entity = getInfoByEnCode(systemCode);
        if (entity != null) {
            systemId = entity.getId();
        }
        return systemId;
    }
    
    public SystemEntity getInfoByEnCode(String systemCode) {
        return systemApi.getInfoByEnCode(systemCode);
    }
    
    public List<SystemEntity> getSystemList(List<String> idList) {
        return systemApi.getListByIds(idList, new ArrayList<>());
    }
    
    //--------------------------------发送消息------------------------------
    public List<String> sendMessage(List<SentMessageForm> messageListAll) {
        List<String> list = new ArrayList<>();
        for (SentMessageForm messageForm : messageListAll) {
            List<String> errList = sendMessageApi.sendMessage(messageForm);
            list.addAll(errList);
        }
        return list;
    }
    
    //--------------------------------变量------------------------------
    public Map<String, Object> getVariableData(List<CommonVariate> list, Map<String, Object> data) {
        Map<String, Object> variable = new HashMap<>();
        if (CollUtil.isEmpty(list)) {
            return variable;
        }
        List<CommonVariate> variateList = commonVariateApi.getRealTimeResult(list, data);
        for (CommonVariate model : variateList) {
            variable.put(model.getField(), model.getValue());
        }
        return variable;
    }
    
    public Map<String, Object> getVariableList(List<String> list, Map<String, Object> data) {
        List<CommonVariate> variateList = new ArrayList<>();
        if (CollUtil.isNotEmpty(list)) {
            variateList.addAll(commonVariateApi.getByIds(list));
        }
        return getVariableData(variateList, data);
    }
    
    public void setVariableData(Map<String, String> variableData) {
        if (CollUtil.isNotEmpty(variableData)) {
            commonVariateApi.saveValueByMap(variableData);
        }
    }
    
    //------------------------------导出-------------------------------
    public DownloadVO exportData(TemplateExportModel model) {
        return fileExport.exportFile(model, FileTypeConstant.TEMPORARY, model.getTemplate().getFullName(),
                ModuleTypeEnum.FLOW_FLOWENGINE.getTableName());
    }
}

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
package com.kingcmaioa.onlinedev.util;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.CheckFormModel;
import com.kingcmaioa.base.model.VisualLogModel;
import com.kingcmaioa.base.model.flow.DataModel;
import com.kingcmaioa.base.model.flow.FlowFormDataModel;
import com.kingcmaioa.base.model.online.VisualdevModelDataInfoVO;
import com.kingcmaioa.base.util.FlowFormDataUtil;
import com.kingcmaioa.base.util.FormCheckUtils;
import com.kingcmaioa.base.util.ServiceBaseUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.FormCloumnUtil;
import com.kingcmaioa.model.visualjson.FormDataModel;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import com.kingcmaioa.model.visualjson.analysis.RecursionForm;
import com.kingcmaioa.onlinedev.model.OnlineInfoModel;
import com.kingcmaioa.onlinedev.model.log.VisualLogForm;
import com.kingcmaioa.onlinedev.service.VisualDevInfoService;
import com.kingcmaioa.onlinedev.service.VisualLogService;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.mybatis.dynamic.sql.SqlTable;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 自定义流程表单处理
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.5
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/10/21
 */
@Component
@RequiredArgsConstructor
public class FlowFormCustomUtils {
    
    private final FlowFormDataUtil flowDataUtil;
    
    private final FormCheckUtils formCheckUtils;
    
    private final ServiceBaseUtil serviceUtil;
    
    private final VisualLogService visualLogService;
    
    private final VisualDevInfoService visualDevInfoService;
    
    public void create(VisualdevEntity visualdevEntity, FlowFormDataModel flowFormDataModel) throws WorkFlowException {
        String id = flowFormDataModel.getId();
        Map<String, Object> map = flowFormDataModel.getMap();
        UserEntity delegateUser = flowFormDataModel.getDelegateUser();
        List<Map<String, Object>> listFlowOperate = flowFormDataModel.getFormOperates();
        FormDataModel formData = JsonUtil.getJsonToBean(visualdevEntity.getFormData(), FormDataModel.class);
        List<FieLdsModel> list = JsonUtil.getJsonToList(formData.getFields(), FieLdsModel.class);
        List<TableModel> tableModels = JsonUtil.getJsonToList(visualdevEntity.getVisualTables(), TableModel.class);
        DbLinkEntity linkEntity = serviceUtil.getDbLink(visualdevEntity.getDbLinkId());
        
        //递归遍历模板
        RecursionForm recursionForm = new RecursionForm(list, tableModels);
        List<FormAllModel> formAllModel = new ArrayList<>();
        FormCloumnUtil.recursionForm(recursionForm, formAllModel);
        //是否开启并发锁
        boolean concurrency = false;
        Integer primaryKeyPolicy = formData.getPrimaryKeyPolicy();
        if (Boolean.TRUE.equals(formData.getConcurrencyLock())) {
            //初始化version值
            map.put(TableFeildsEnum.VERSION.getField(), 0);
            concurrency = true;
        }
        //单行唯一校验
        CheckFormModel checkFormModel = CheckFormModel.builder()
                .formFieldList(list)
                .dataMap(map)
                .linkEntity(linkEntity)
                .tableModelList(tableModels)
                .visualdevEntity(visualdevEntity)
                .id(null)
                .isTransfer(flowFormDataModel.getIsTransfer())
                .build();
        String b = formCheckUtils.checkForm(checkFormModel);
        if (StringUtil.isNotEmpty(b)) {
            throw new WorkFlowException(b);
        }
        UserEntity userEntity;
        UserInfo userInfo = UserProvider.getUser();
        if (delegateUser != null) {
            delegateUser.setId(userInfo.getUserId());
            userEntity = delegateUser;
        } else {
            userEntity = serviceUtil.getUserInfo(userInfo.getUserId());
        }
        DataModel dataModel = DataModel.builder()
                .visualId(visualdevEntity.getId())
                .dataNewMap(map)
                .fieLdsModelList(list)
                .tableModelList(tableModels)
                .formAllModel(formAllModel)
                .mainId(id)
                .link(linkEntity)
                .userEntity(userEntity)
                .concurrencyLock(concurrency)
                .primaryKeyPolicy(primaryKeyPolicy)
                .flowFormOperates(listFlowOperate)
                .build();
        flowDataUtil.create(dataModel);
        
        //数据日志
        if (formData.isDataLog()) {
            visualLogService.createEventLog(VisualLogForm.builder()
                    .modelId(visualdevEntity.getId())
                    .dataId(dataModel.getMainId())
                    .newData(map)
                    .type(0)
                    .build());
        }
    }
    
    public DataModel update(VisualdevEntity visualdevEntity, FlowFormDataModel flowFormDataModel)
            throws WorkFlowException, DataException {
        Map<String, Object> map = flowFormDataModel.getMap();
        String id = flowFormDataModel.getId();
        List<Map<String, Object>> listFlowOperate = flowFormDataModel.getFormOperates();
        FormDataModel formData = JsonUtil.getJsonToBean(visualdevEntity.getFormData(), FormDataModel.class);
        List<TableModel> tableModels = JsonUtil.getJsonToList(visualdevEntity.getVisualTables(), TableModel.class);
        TableModel mainT = tableModels.stream()
                .filter(t -> "1".equals(t.getTypeId()))
                .findFirst()
                .orElse(new TableModel());
        DbLinkEntity linkEntity = serviceUtil.getDbLink(visualdevEntity.getDbLinkId());
        List<FieLdsModel> list = JsonUtil.getJsonToList(formData.getFields(), FieLdsModel.class);
        
        //递归遍历模板
        RecursionForm recursionForm = new RecursionForm(list, tableModels);
        List<FormAllModel> formAllModel = new ArrayList<>();
        FormCloumnUtil.recursionForm(recursionForm, formAllModel);
        //是否开启并发锁
        boolean isConcurrencyLock = false;
        Integer primaryKeyPolicy = formData.getPrimaryKeyPolicy();
        if (Boolean.TRUE.equals(formData.getConcurrencyLock())) {
            if (map.get(TableFeildsEnum.VERSION.getField()) == null) {
                map.put(TableFeildsEnum.VERSION.getField(), 0);
            } else {
                Object realId = id;
                if (Objects.equals(primaryKeyPolicy, 2)) {
                    realId = Long.parseLong(id);
                }
                boolean version = flowDataUtil.getVersion(mainT.getTable(), linkEntity, map, realId);
                if (!version) {
                    throw new WorkFlowException(MsgCode.VS405.get());
                } else {
                    Integer vs = Integer.valueOf(String.valueOf(map.get(TableFeildsEnum.VERSION.getField())));
                    map.put(TableFeildsEnum.VERSION.getField(), vs + 1);
                }
            }
            isConcurrencyLock = true;
        }
        
        CheckFormModel checkFormModel = CheckFormModel.builder()
                .formFieldList(list)
                .dataMap(map)
                .linkEntity(linkEntity)
                .tableModelList(tableModels)
                .visualdevEntity(visualdevEntity)
                .id(id)
                .isTransfer(flowFormDataModel.getIsTransfer())
                .build();
        String b = formCheckUtils.checkForm(checkFormModel);
        if (StringUtil.isNotEmpty(b)) {
            throw new WorkFlowException(b);
        }
        
        //数据日志
        VisualdevModelDataInfoVO resOld = visualDevInfoService.getDetailsDataInfo(id, visualdevEntity,
                OnlineInfoModel.builder().needRlationFiled(true).needSwap(false).formAllModel(formAllModel).build());
        Map<String, Object> oldData = JsonUtil.stringToMap(resOld.getData());
        
        UserInfo userInfo = UserProvider.getUser();
        UserEntity userEntity = serviceUtil.getUserInfo(userInfo.getUserId());
        DataModel dataModel = DataModel.builder()
                .visualId(visualdevEntity.getId())
                .dataNewMap(map)
                .fieLdsModelList(list)
                .formAllModel(formAllModel)
                .tableModelList(tableModels)
                .mainId(id)
                .link(linkEntity)
                .userEntity(userEntity)
                .concurrencyLock(isConcurrencyLock)
                .primaryKeyPolicy(primaryKeyPolicy)
                .flowFormOperates(listFlowOperate)
                .logicalDelete(formData.getLogicalDelete())
                .build();
        flowDataUtil.update(dataModel);
        
        VisualdevModelDataInfoVO res = visualDevInfoService.getDetailsDataInfo(id, visualdevEntity,
                OnlineInfoModel.builder().needRlationFiled(true).needSwap(false).formAllModel(formAllModel).build());
        Map<String, Object> newData = JsonUtil.stringToMap(res.getData());
        VisualLogForm form = VisualLogForm.builder()
                .modelId(visualdevEntity.getId())
                .dataId(id)
                .oldData(oldData)
                .newData(newData)
                .type(1)
                .build();
        
        //处理变更字段信息-任务流程用
        List<VisualLogModel> listLog = new ArrayList<>();
        visualLogService.addLog(form, listLog);
        dataModel.setListLog(listLog);
        //数据日志
        if (formData.isDataLog()) {
            form.setListLog(listLog);
            visualLogService.createEventLog(form);
        }
        return dataModel;
    }
    
    public DataModel saveOrUpdate(VisualdevEntity visualdevEntity, FlowFormDataModel flowFormDataModel)
            throws WorkFlowException, DataException {
        List<TableModel> tableModels = JsonUtil.getJsonToList(visualdevEntity.getVisualTables(), TableModel.class);
        TableModel mainT = tableModels.stream()
                .filter(t -> "1".equals(t.getTypeId()))
                .findFirst()
                .orElse(new TableModel());
        DbLinkEntity linkEntity = serviceUtil.getDbLink(visualdevEntity.getDbLinkId());
        FormDataModel formDataModel = JsonUtil.getJsonToBean(visualdevEntity.getFormData(), FormDataModel.class);
        boolean autoIncrement = Objects.equals(formDataModel.getPrimaryKeyPolicy(), 2);
        String id = flowFormDataModel.getId();
        Object mainId = id;
        if (autoIncrement) {
            mainId = Long.parseLong(id);
        }
        SqlTable sqlTable = SqlTable.of(mainT.getTable());
        String realId = formCheckUtils.getCount(mainId, sqlTable, mainT, linkEntity);
        
        if (StringUtil.isNotEmpty(realId)) {
            flowFormDataModel.setId(realId);
            return this.update(visualdevEntity, flowFormDataModel);
        } else {
            this.create(visualdevEntity, flowFormDataModel);
        }
        return null;
    }
    
    public Map<String, Object> info(VisualdevEntity visualdevEntity, String id) {
        return flowDataUtil.getEditDataInfo(visualdevEntity, id, OnlineInfoModel.builder().build());
    }
}

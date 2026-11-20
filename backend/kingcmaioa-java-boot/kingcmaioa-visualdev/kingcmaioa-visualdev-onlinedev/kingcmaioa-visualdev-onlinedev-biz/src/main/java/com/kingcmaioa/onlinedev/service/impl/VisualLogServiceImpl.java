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
package com.kingcmaioa.onlinedev.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.kingcmaioa.base.entity.VisualdevReleaseEntity;
import com.kingcmaioa.base.model.VisualLogModel;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.VisualdevReleaseService;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.event.ProjectEventListener;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.FormDataModel;
import com.kingcmaioa.model.visualjson.TableFields;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.module.ProjectEventBuilder;
import com.kingcmaioa.module.ProjectEventInstance;
import com.kingcmaioa.onlinedev.entity.VisualLogEntity;
import com.kingcmaioa.onlinedev.mapper.VisualLogMapper;
import com.kingcmaioa.onlinedev.model.enums.OnlineDataTypeEnum;
import com.kingcmaioa.onlinedev.model.log.VisualLogForm;
import com.kingcmaioa.onlinedev.model.log.VisualLogPage;
import com.kingcmaioa.onlinedev.service.VisualLogService;
import com.kingcmaioa.onlinedev.util.OnlinePublicUtils;
import com.kingcmaioa.onlinedev.util.OnlineSwapDataUtils;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.PublishEventUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.MapUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/**
 * 数据日志实现
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/27 18:24:42
 */
@Service
@RequiredArgsConstructor
public class VisualLogServiceImpl extends SuperServiceImpl<VisualLogMapper, VisualLogEntity>
        implements VisualLogService {
    
    private final VisualdevReleaseService visualdevReleaseService;
    
    private final OnlineSwapDataUtils onlineSwapDataUtils;
    
    /**
     * 创建日志事件
     *
     * @param form 数据id
     */
    @Override
    public void createEventLog(VisualLogForm form) {
        PublishEventUtil.publishLocalEvent(new ProjectEventBuilder(KingcmaioaConst.VSLOG_EVENT_KEY, form));
    }
    
    @Override
    public List<VisualLogEntity> getList(VisualLogPage pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    /**
     * 监听日志插入
     */
    @ProjectEventListener(channelRegex = KingcmaioaConst.VSLOG_EVENT_KEY + ".*")
    public void createLogByEvent(ProjectEventInstance redisEvent) {
        VisualLogForm form = (VisualLogForm) redisEvent.getSource();
        VisualLogEntity visualLogEntity = new VisualLogEntity();
        visualLogEntity.setType(form.getType());
        visualLogEntity.setModelId(form.getModelId());
        visualLogEntity.setDataId(form.getDataId());
        
        //修改数据
        if (Objects.equals(form.getType(), 1)) {
            List<VisualLogModel> listLog = new ArrayList<>();
            if (CollectionUtils.isNotEmpty(form.getListLog())) {
                listLog = form.getListLog();
            } else {
                addLog(form, listLog);
            }
            visualLogEntity.setDataLog(JsonUtil.getObjectToString(listLog));
            if (CollectionUtils.isNotEmpty(listLog)) {
                this.save(visualLogEntity);
            }
        } else {
            //新增数据
            this.save(visualLogEntity);
        }
    }
    
    @Override
    public void addLog(VisualLogForm formSource, List<VisualLogModel> listLog) {
        VisualLogForm form = BeanUtil.copyProperties(formSource, VisualLogForm.class);
        VisualdevReleaseEntity visualdevEntity = visualdevReleaseService.getById(form.getModelId());
        FormDataModel formData = JsonUtil.getJsonToBean(visualdevEntity.getFormData(), FormDataModel.class);
        List<FieLdsModel> fieLdsModels = JsonUtil.getJsonToList(formData.getFields(), FieLdsModel.class);
        List<TableModel> tableModels = JsonUtil.getJsonToList(visualdevEntity.getVisualTables(), TableModel.class);
        
        List<FieLdsModel> fields = new ArrayList<>();
        OnlinePublicUtils.recursionFields(fields, fieLdsModels);
        
        List<Map<String, Object>> swapInfoOld = onlineSwapDataUtils.getSwapInfo(
                new ArrayList<>(Collections.singletonList(form.getOldData())), fields, visualdevEntity.getId());
        Map<String, Object> oldData = swapInfoOld.get(0);
        List<Map<String, Object>> swapInfoNew = onlineSwapDataUtils.getSwapInfo(
                new ArrayList<>(Collections.singletonList(form.getNewData())), fields, visualdevEntity.getId());
        Map<String, Object> newData = swapInfoNew.get(0);
        
        for (FieLdsModel item : fields) {
            //移除系统字段
            if (isSkipFields(item)) {
                continue;
            }
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(item.getConfig().getKingcmaioaKey())) {
                //子表字段
                addChildTableLog(item, tableModels, listLog, oldData, newData);
            } else {
                addMainMastLog(item, listLog, oldData, newData);
            }
        }
    }
    
    /**
     * 添加主附表字段日志
     */
    private void addMainMastLog(FieLdsModel item, List<VisualLogModel> listLog, Map<String, Object> oldData,
            Map<String, Object> newData) {
        String vModel = item.getVModel();
        ConfigModel config = item.getConfig();
        String kingcmaioaKey = config.getKingcmaioaKey();
        String label = config.getLabel();
        String dataType = config.getDataType();
        if (!Objects.equals(oldData.get(vModel), newData.get(vModel))) {
            //0-新增，1-修改
            Integer actionType = 1;
            if (oldData.get(vModel) == null || oldData.get(vModel).toString().trim().isEmpty()) {
                actionType = 0;
            }
            boolean nameModified = KingcmaioaKeyConsts.getNameModified().contains(kingcmaioaKey) && (
                    KingcmaioaKeyConsts.getNameModifiedNotDynamic().contains(kingcmaioaKey) || OnlineDataTypeEnum.DYNAMIC.getType()
                            .equals(dataType));
            
            String newValue = getValueByType(newData, vModel, kingcmaioaKey);
            String oldValue = getValueByType(oldData, vModel, kingcmaioaKey);
            VisualLogModel vlogModel = new VisualLogModel();
            vlogModel.setField(vModel);
            vlogModel.setFieldName(label);
            vlogModel.setKingcmaioaKey(kingcmaioaKey);
            vlogModel.setNewData(newValue);
            vlogModel.setOldData(oldValue);
            vlogModel.setType(actionType);
            vlogModel.setNameModified(nameModified);
            listLog.add(vlogModel);
        }
    }
    
    /**
     * 添加子表字段日志
     */
    private void addChildTableLog(FieLdsModel item, List<TableModel> tableModels, List<VisualLogModel> listLog,
            Map<String, Object> oldData, Map<String, Object> newData) {
        ConfigModel config = item.getConfig();
        String kingcmaioaKey = config.getKingcmaioaKey();
        String label = config.getLabel();
        TableModel tableModel = tableModels.stream()
                .filter(t -> t.getTable().equals(config.getTableName()))
                .findFirst()
                .orElse(null);
        TableFields mainField = tableModel.getFields()
                .stream()
                .filter(t -> Objects.equals(t.getPrimaryKey(), 1) && !t.getField()
                        .equalsIgnoreCase(TableFeildsEnum.TENANTID.getField()))
                .findFirst()
                .orElse(null);
        String mainKey = mainField.getField();
        
        List<FieLdsModel> children = item.getConfig().getChildren();
        String vModel = item.getVModel();
        //子表数据
        List<Map<String, Object>> childData = new ArrayList<>();
        //子表表头
        List<Map<String, Object>> childField = new ArrayList<>();
        for (FieLdsModel childItem : children) {
            String kingcmaioaKeyChild = childItem.getConfig().getKingcmaioaKey();
            if (isSkipFields(childItem)) {
                continue;
            }
            Map<String, Object> childItemMap = new HashMap<>();
            childItemMap.put("prop", childItem.getVModel());
            childItemMap.put("label", childItem.getConfig().getLabel());
            childItemMap.put("kingcmaioaKey", kingcmaioaKeyChild);
            boolean nameModified = KingcmaioaKeyConsts.getNameModified().contains(kingcmaioaKeyChild) && (
                    KingcmaioaKeyConsts.getNameModifiedNotDynamic().contains(kingcmaioaKeyChild)
                            || OnlineDataTypeEnum.DYNAMIC.getType().equals(childItem.getConfig().getDataType()));
            childItemMap.put("nameModified", nameModified);
            childField.add(childItemMap);
        }
        
        List<Map<String, Object>> childOld =
                oldData.get(vModel) == null ? new ArrayList<>() : (List) oldData.get(vModel);
        List<Map<String, Object>> childNew =
                newData.get(vModel) == null ? new ArrayList<>() : (List) newData.get(vModel);
        List<Object> newIds = childNew.stream().map(t -> t.get(mainKey)).collect(Collectors.toList());
        List<Map<String, Object>> deleteMap = childOld.stream()
                .filter(t -> !newIds.contains(t.get(mainKey)))
                .collect(Collectors.toList());
        for (Map<String, Object> chilMap : deleteMap) {
            doDelData(chilMap, children, childData);
        }
        for (Map<String, Object> chilMap : childNew) {
            doNewData(chilMap, mainKey, childOld, children, childData);
        }
        if (CollectionUtils.isNotEmpty(childData)) {
            VisualLogModel vlogModel = new VisualLogModel();
            vlogModel.setField(vModel);
            vlogModel.setFieldName(label);
            vlogModel.setKingcmaioaKey(kingcmaioaKey);
            vlogModel.setChidData(childData);
            vlogModel.setChidField(childField);
            vlogModel.setType(1);
            listLog.add(vlogModel);
        }
    }
    
    private void doDelData(Map<String, Object> chilMap, List<FieLdsModel> children,
            List<Map<String, Object>> childData) {
        Map<String, Object> childDataMap = new HashMap<>();
        for (FieLdsModel childItem : children) {
            String childKingcmaioaKey = childItem.getConfig().getKingcmaioaKey();
            //移除系统字段
            if (isSkipFields(childItem)) {
                continue;
            }
            String childVmodel = childItem.getVModel();
            String childVmodelOld = "kingcmaioa_old_" + childItem.getVModel();
            String oldValue = getValueByType(chilMap, childVmodel, childKingcmaioaKey);
            childDataMap.put(childVmodel, null);
            childDataMap.put(childVmodelOld, oldValue);
            childDataMap.put("kingcmaioa_type", 2);
        }
        childData.add(childDataMap);
    }
    
    private void doNewData(Map<String, Object> chilMap, String mainKey, List<Map<String, Object>> childOld,
            List<FieLdsModel> children, List<Map<String, Object>> childData) {
        Object mainId = chilMap.get(mainKey);
        Map<String, Object> oldMap = childOld.stream()
                .filter(t -> t.get(mainKey).equals(mainId))
                .findFirst()
                .orElse(null);
        Integer kingcmaioaType = 1;
        if (oldMap == null) {
            kingcmaioaType = 0;
        }
        Map<String, Object> childDataMap = new HashMap<>();
        boolean hasChanged = false;
        for (FieLdsModel childItem : children) {
            String childKingcmaioaKey = childItem.getConfig().getKingcmaioaKey();
            //移除系统字段
            if (isSkipFields(childItem)) {
                continue;
            }
            String childVmodel = childItem.getVModel();
            String childVmodelOld = "kingcmaioa_old_" + childItem.getVModel();
            String newValue = getValueByType(chilMap, childVmodel, childKingcmaioaKey);
            String oldValue = getValueByType(oldMap, childVmodel, childKingcmaioaKey);
            if (!Objects.equals(newValue, oldValue)) {
                hasChanged = true;
            }
            childDataMap.put(childVmodel, newValue);
            childDataMap.put(childVmodelOld, oldValue);
            childDataMap.put("kingcmaioa_type", kingcmaioaType);
        }
        if (hasChanged) {
            childData.add(childDataMap);
        }
    }
    
    /**
     * 跳过字段不处理
     */
    private boolean isSkipFields(FieLdsModel childItem) {
        //字段不处理直接跳过 ：（KingcmaioaKeyConsts.CALCULATE 计算公式仅展示也跳过）
        List<String> skipFields = new ArrayList<>(KingcmaioaKeyConsts.getSystemKey());
        skipFields.add(KingcmaioaKeyConsts.POPUPSELECT_ATTR);
        skipFields.add(KingcmaioaKeyConsts.RELATIONFORM_ATTR);
        String kingcmaioaKey = childItem.getConfig().getKingcmaioaKey();
        return skipFields.contains(kingcmaioaKey) || (KingcmaioaKeyConsts.CALCULATE.equals(kingcmaioaKey) && Objects.equals(
                childItem.getIsStorage(), 0));
    }
    
    private String getValueByType(Map<String, Object> map, String vModel, String kingcmaioaKey) {
        if (map != null) {
            Object o = map.get(vModel);
            String value = o == null ? "" : o.toString();
            switch (kingcmaioaKey) {
                case KingcmaioaKeyConsts.UPLOADFZ:
                    List<Map<String, String>> listM = (List) o;
                    if (listM != null) {
                        StringJoiner sj = new StringJoiner(",");
                        listM.stream().forEach(t -> sj.add(t.get("name")));
                        value = sj.toString();
                    }
                    break;
                case KingcmaioaKeyConsts.LOCATION:
                    Map<String, Object> lcationMap = JsonUtil.stringToMap(value);
                    if (MapUtils.isNotEmpty(lcationMap)) {
                        value = lcationMap.get("fullAddress") != null ? lcationMap.get("fullAddress").toString() : "";
                    }
                    break;
                default:
                    break;
            }
            return value;
        }
        return null;
    }
}

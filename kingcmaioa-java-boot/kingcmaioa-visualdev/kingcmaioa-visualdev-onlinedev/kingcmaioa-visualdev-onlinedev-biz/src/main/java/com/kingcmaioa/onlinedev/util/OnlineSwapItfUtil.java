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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.google.common.collect.Lists;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.entity.VisualdevReleaseEntity;
import com.kingcmaioa.base.model.ColumnDataModel;
import com.kingcmaioa.base.model.datainterface.DataInterfaceModel;
import com.kingcmaioa.base.model.datainterface.DataInterfacePage;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.util.FormPublicUtils;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.model.SystemParamModel;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.TemplateJsonModel;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import com.kingcmaioa.onlinedev.model.online.InterefaceParamModel;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.permission.model.authorize.AuthorizeConditionEnum;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.UserRelationService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 视图工具类--数据接口的转换
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/5/29 11:00:24
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OnlineSwapItfUtil {
    
    private final DataSetService dataSetApi;
    
    private final UserService userApi;
    
    private final PositionService positionApi;
    
    private final OrganizeService organizeApi;
    
    private final UserRelationService userRelationService;
    
    /**
     * 获取接口api数据结果
     *
     * @copyright 高玥贸易有限公司
     * @date 2023/1/10
     */
    public List<Map<String, Object>> getInterfaceData(VisualdevReleaseEntity visualdevEntity,
            PaginationModel paginationModel, ColumnDataModel columnDataModel) {
        List<Map<String, Object>> realList = new ArrayList<>();
        try {
            Map<String, Object> queryMap = JsonUtil.stringToMap(paginationModel.getQueryJson());
            
            //页签搜索
            Map<String, Object> extraMap = JsonUtil.stringToMap(paginationModel.getExtraQueryJson());
            extraMap = extraMap == null ? new HashMap<>() : extraMap;
            DataSetEntity info = dataSetApi.getInfo(visualdevEntity.getInterfaceId());
            //接口真分页
            if (info != null && info.getHasPage() == 1) {
                DataInterfacePage page = new DataInterfacePage();
                page.setCurrentPage(paginationModel.getCurrentPage());
                page.setPageSize(paginationModel.getPageSize());
                if ("1".equals(paginationModel.getDataType())) {
                    page.setCurrentPage(1);
                    page.setPageSize(99999999);
                }
                List<DataInterfaceModel> jsonToList = JsonUtil.getJsonToList(visualdevEntity.getInterfaceParam(),
                        DataInterfaceModel.class);
                for (DataInterfaceModel df : jsonToList) {
                    if (queryMap != null && queryMap.containsKey(df.getField()) && queryMap.get(df.getField()) != null
                            && StringUtil.isNotEmpty(queryMap.get(df.getField()).toString())) {
                        String thisValue = queryMap.get(df.getField()).toString();
                        if (extraMap.containsKey(df.getField())) {
                            thisValue = extraMap.get(df.getField()).toString();
                        }
                        if (Objects.equals(df.getSourceType(), 2)) {
                            df.setRelationField(thisValue);
                        }
                        df.setDefaultValue(thisValue);
                    } else if (extraMap.containsKey(df.getField())) {
                        String thisValue = extraMap.get(df.getField()).toString();
                        if (Objects.equals(df.getSourceType(), 2)) {
                            df.setRelationField(thisValue);
                        }
                        df.setDefaultValue(thisValue);
                    }
                }
                page.setParamList(jsonToList);
                ActionResult<Object> actionResult = dataSetApi.actionsList(visualdevEntity.getInterfaceId(), page);
                if (actionResult.getCode() == 200 && actionResult.getData() != null) {
                    PageListVO<Map<String, Object>> data = JsonUtil.getJsonToBean(actionResult.getData(),
                            PageListVO.class);
                    realList = data.getList();
                    PaginationVO pagination = data.getPagination();
                    paginationModel.setTotal(pagination.getTotal());
                }
            } else {
                Map<String, Object> parameterMap = new HashMap<>();
                if (StringUtil.isNotEmpty(visualdevEntity.getInterfaceParam())) {
                    List<InterefaceParamModel> jsonToList = JsonUtil.getJsonToList(visualdevEntity.getInterfaceParam(),
                            InterefaceParamModel.class);
                    Map<String, String> systemFieldValue = userApi.getSystemFieldValue(
                            new SystemParamModel(visualdevEntity.getInterfaceParam()));
                    for (InterefaceParamModel mapStr : jsonToList) {
                        TemplateJsonModel jsonToBean = JsonUtil.getJsonToBean(mapStr, TemplateJsonModel.class);
                        String dataValue = paramSourceTypeReplaceValue(jsonToBean, systemFieldValue);
                        mapStr.setDefaultValue(dataValue);
                        if (mapStr.getUseSearch() != null && Objects.equals(mapStr.getUseSearch(), true)) {
                            if (queryMap != null && queryMap.get(mapStr.getField()) != null && StringUtil.isNotEmpty(
                                    queryMap.get(mapStr.getField()).toString())) {
                                parameterMap.put(mapStr.getField(), queryMap.get(mapStr.getField()).toString());
                            } else {
                                parameterMap.put(mapStr.getField(), null);
                            }
                        } else {
                            parameterMap.put(mapStr.getField(), mapStr.getDefaultValue());
                        }
                    }
                }
                
                //组装查询条件
                List<FieLdsModel> queryCondition = this.getQueryCondition(paginationModel, columnDataModel);
                //封装sql---sql普通查询塞参数到数据接口那边去组装sql
                OnlinePublicUtils.getViewQuerySql(info.getType(), queryCondition, parameterMap, extraMap);
                
                ActionResult<Object> actionResult = dataSetApi.callData(visualdevEntity.getInterfaceId(), parameterMap);
                if (actionResult != null) {
                    List<Map<String, Object>> dataRes = actionResult.getMapList();
                    
                    //假查询条件-不为sql时查询在此过滤
                    List<Map<String, Object>> dataInterfaceList = OnlinePublicUtils.getViewQueryNotSql(info.getType(),
                            queryCondition, dataRes, extraMap);
                    
                    //判断是否有id没有则随机
                    dataInterfaceList.forEach(item -> {
                        if (item.get("id") == null) {
                            item.put("id", RandomUtil.uuId());
                        }
                        if (item.get("f_id") != null) {
                            item.put("id", item.get("f_id"));
                        }
                        if (item.get(KeyConst.CHILDREN) != null) {
                            item.remove(KeyConst.CHILDREN);
                        }
                    });
                    
                    //排序
                    if (StringUtil.isNotEmpty(paginationModel.getSidx())) {
                        String[] split = paginationModel.getSidx().split(",");
                        dataInterfaceList.sort((a, b) -> {
                            for (String sidx : split) {
                                String key = sidx;
                                boolean asc = true;
                                if (sidx.startsWith("-")) {
                                    key = sidx.substring(1);
                                    asc = false;
                                }
                                if (a.get(key) == null) {
                                    if (b.get(key) == null) {
                                        return 0;
                                    }
                                    return 1;
                                }
                                if (b.get(key) == null) {
                                    return -1;
                                }
                                if (!a.get(key).equals(b.get(key))) {
                                    return asc ? String.valueOf(b.get(key)).compareTo(String.valueOf(a.get(key)))
                                            : String.valueOf(a.get(key)).compareTo(String.valueOf(b.get(key)));
                                }
                            }
                            return 0;
                        });
                    }
                    //导出全部数据用
                    if ("1".equals(paginationModel.getDataType())) {
                        return dataInterfaceList;
                    }
                    //假分页
                    if (Boolean.TRUE.equals(columnDataModel.getHasPage()) && CollUtil.isNotEmpty(dataInterfaceList)) {
                        List<List<Map<String, Object>>> partition = Lists.partition(dataInterfaceList,
                                (int) paginationModel.getPageSize());
                        int i = (int) paginationModel.getCurrentPage() - 1;
                        realList = partition.size() > i ? partition.get(i) : Collections.emptyList();
                        paginationModel.setTotal(dataInterfaceList.size());
                    } else {
                        realList = dataInterfaceList;
                    }
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            log.error("数据视图，接口请求失败!message={}", e.getMessage());
        }
        //数据添加随机id
        OnlineSwapDataUtils.dataId(realList, columnDataModel.getViewKey());
        return realList;
    }
    
    /**
     * 按sourceType替换数据接口参数
     */
    public String paramSourceTypeReplaceValue(TemplateJsonModel item, Map<String, String> systemFieldValue) {
        String defaultValue = "";
        if (item.getSourceType() != null) {
            switch (item.getSourceType()) {
                //字段
                case 1:
                    defaultValue = item.getDefaultValue();
                    break;
                //自定义
                case 2:
                    defaultValue = item.getRelationField();
                    break;
                //为空
                case 3:
                    defaultValue = "";
                    break;
                //系统参数
                case 4:
                    defaultValue = this.getSystemFieldValue(item, systemFieldValue);
                    break;
                default:
                    defaultValue = item.getDefaultValue();
                    break;
            }
        } else {
            defaultValue = item.getDefaultValue();
        }
        return defaultValue;
    }
    
    /**
     * 获取系统参数值
     */
    private String getSystemFieldValue(TemplateJsonModel templateJsonModel, Map<String, String> systemFieldValue) {
        String relationField = templateJsonModel.getRelationField();
        String dataValue;
        if (AuthorizeConditionEnum.getResListType().contains(relationField)) {
            List<String> strings = StringUtil.isNotEmpty(systemFieldValue.get(relationField)) ? JsonUtil.getJsonToList(
                    systemFieldValue.get(relationField), String.class) : Collections.emptyList();
            dataValue = CollUtil.isEmpty(strings) ? "" : String.join(",", strings);
        } else if (systemFieldValue.containsKey(relationField)) {
            dataValue = systemFieldValue.get(relationField);
        } else {
            dataValue = templateJsonModel.getDefaultValue();
        }
        return dataValue;
    }
    
    /**
     * 视图条件组装
     */
    public List<FieLdsModel> getQueryCondition(PaginationModel paginationModel, ColumnDataModel columnDataModel) {
        List<FieLdsModel> searchVOList = JsonUtil.getJsonToList(columnDataModel.getSearchList(), FieLdsModel.class);
        Map<String, Object> keyJsonMap = JsonUtil.stringToMap(paginationModel.getQueryJson());
        
        List<FieLdsModel> searchResList = new ArrayList<>();
        if (keyJsonMap == null) {
            return searchResList;
        }
        for (Map.Entry<String, Object> keyItem : keyJsonMap.entrySet()) {
            String key = keyItem.getKey();
            Object keyValue = keyItem.getValue();
            if (keyValue == null || ((keyValue) instanceof List && ((List<?>) keyValue).isEmpty())) {
                continue;
            }
            for (FieLdsModel item : searchVOList) {
                String vModel = item.getVModel();
                if (key.equals(vModel) && !Boolean.TRUE.equals(item.getConfig().getIsFromParam())) {
                    //非接口参数的条件
                    FieLdsModel model = BeanUtil.copyProperties(item, FieLdsModel.class);
                    String kingcmaioaKey = model.getConfig().getKingcmaioaKey();
                    switch (kingcmaioaKey) {
                        case KingcmaioaKeyConsts.COM_INPUT:
                            if (Objects.equals(model.getSearchType(), 3)) {
                                //单行输入范围调整为模糊
                                model.setSearchType(2);
                            }
                            model.setFieldValue(String.valueOf(keyValue));
                            break;
                        case KingcmaioaKeyConsts.NUM_INPUT:
                            //定义为between
                            model.setSearchType(3);
                            List<Long> integerList = JsonUtil.getJsonToList(keyValue, Long.class);
                            model.setFieldValueOne(integerList.get(0));
                            model.setFieldValueTwo(integerList.get(1));
                            break;
                        case KingcmaioaKeyConsts.DATE:
                        case KingcmaioaKeyConsts.DATE_CALCULATE:
                            //定义为between
                            model.setSearchType(3);
                            List<Long> dateList = JsonUtil.getJsonToList(keyValue, Long.class);
                            String timeOne = FormPublicUtils.getTimeFormat(
                                    com.kingcmaioa.util.DateUtil.dateToString(new Date(dateList.get(0)), model.getFormat()));
                            String timeTwo = FormPublicUtils.getTimeFormat(
                                    com.kingcmaioa.util.DateUtil.dateToString(new Date(dateList.get(1)), model.getFormat()));
                            model.setFieldValueOne(timeOne);
                            model.setFieldValueTwo(timeTwo);
                            break;
                        case KingcmaioaKeyConsts.TIME:
                            //定义为between
                            model.setSearchType(3);
                            List<String> stringList = JsonUtil.getJsonToList(keyValue, String.class);
                            model.setFieldValueOne(stringList.get(0));
                            model.setFieldValueTwo(stringList.get(1));
                            break;
                        case KingcmaioaKeyConsts.SELECT:
                        case KingcmaioaKeyConsts.ROLESELECT:
                        case KingcmaioaKeyConsts.GROUPSELECT:
                            model.setSearchType(4);
                            List<String> dataList = new ArrayList<>();
                            try {
                                List<String> list = JsonUtil.getJsonToList(keyValue, String.class);
                                dataList.addAll(list);
                            } catch (Exception exception) {
                                dataList.add(String.valueOf(keyValue));
                            }
                            model.setDataList(dataList);
                            break;
                        case KingcmaioaKeyConsts.POSSELECT:
                            model.setSearchType(4);
                            List<String> listPos = new ArrayList<>();
                            if (Boolean.TRUE.equals(model.getSearchMultiple())) {
                                listPos = JsonUtil.getJsonToBean(keyValue, List.class);
                            } else {
                                String posId = JsonUtil.getJsonToBean(keyValue, String.class);
                                listPos.add(posId);
                            }
                            //包含子岗位
                            if (Objects.equals(model.getSelectRange(), "2")) {
                                List<PositionEntity> childList = positionApi.getListByParentIds(listPos);
                                listPos.addAll(
                                        childList.stream().map(PositionEntity::getId).collect(Collectors.toList()));
                                //包含子孙岗位
                            } else if (Objects.equals(model.getSelectRange(), "3")) {
                                List<PositionEntity> childList = positionApi.getProgeny(listPos, 1);
                                listPos.addAll(
                                        childList.stream().map(PositionEntity::getId).collect(Collectors.toList()));
                            }
                            model.setDataList(listPos);
                            break;
                        case KingcmaioaKeyConsts.COMSELECT:
                            model.setSearchType(4);
                            List<String> listOrg = new ArrayList<>();
                            if (Boolean.TRUE.equals(model.getSearchMultiple())) {
                                listOrg = JsonUtil.getJsonToBean(keyValue, List.class);
                            } else {
                                String orgId = JsonUtil.getJsonToBean(keyValue, String.class);
                                listOrg.add(orgId);
                            }
                            //包含子组织
                            if (Objects.equals(model.getSelectRange(), "2")) {
                                List<OrganizeEntity> childList = organizeApi.getListByParentIds(listOrg);
                                listOrg.addAll(
                                        childList.stream().map(OrganizeEntity::getId).collect(Collectors.toList()));
                                //包含子孙组织
                            } else if (Objects.equals(model.getSelectRange(), "3")) {
                                List<OrganizeEntity> childList = organizeApi.getProgeny(listOrg, 1);
                                listOrg.addAll(
                                        childList.stream().map(OrganizeEntity::getId).collect(Collectors.toList()));
                            }
                            model.setDataList(listOrg);
                            break;
                        case KingcmaioaKeyConsts.USERSELECT:
                            model.setSearchType(4);
                            List<String> listUser = new ArrayList<>();
                            if (Boolean.TRUE.equals(model.getSearchMultiple())) {
                                List<String> list = JsonUtil.getJsonToBean(keyValue, List.class);
                                listUser.addAll(list);
                            } else {
                                listUser.add(String.valueOf(keyValue));
                            }
                            //包含当前用户及下属
                            if (CollUtil.isNotEmpty(listUser)) {
                                List<String> posIds = userRelationService.getListByUserIdAll(listUser)
                                        .stream()
                                        .filter(t -> PermissionConst.POSITION.equals(t.getObjectType()))
                                        .map(UserRelationEntity::getObjectId)
                                        .collect(Collectors.toList());
                                if (Objects.equals(model.getSelectRange(), "2")) {
                                    List<UserEntity> childList = userRelationService.getUserAndSub(posIds, null);
                                    listUser.addAll(
                                            childList.stream().map(UserEntity::getId).collect(Collectors.toList()));
                                    //包含子孙用户
                                } else if (Objects.equals(model.getSelectRange(), "3")) {
                                    List<UserEntity> childList = userRelationService.getUserProgeny(posIds, null);
                                    listUser.addAll(
                                            childList.stream().map(UserEntity::getId).collect(Collectors.toList()));
                                }
                            }
                            
                            model.setDataList(listUser);
                            break;
                        default:
                            model.setFieldValue(String.valueOf(keyValue));
                            break;
                    }
                    searchResList.add(model);
                }
            }
        }
        return searchResList;
    }
}

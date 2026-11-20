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
package com.kingcmaioa.base.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.dev33.satoken.stp.StpUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.model.dataset.DataForm;
import com.kingcmaioa.base.model.dataset.DataSetConfig;
import com.kingcmaioa.base.model.dataset.DataSetOptions;
import com.kingcmaioa.base.model.dataset.DataSetQuery;
import com.kingcmaioa.base.model.dataset.DataSetSwapModel;
import com.kingcmaioa.base.service.DataSetRelationService;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.util.dataset.DataSetConstant;
import com.kingcmaioa.base.util.dataset.DataSetSwapUtil;
import com.kingcmaioa.constant.DataInterfaceVarConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.model.SystemParamModel;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 数据集控制器
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/7 10:09:18
 */
@Tag(name = "数据集", description = "DataSet")
@RestController
@RequestMapping("/api/system/DataSet")
@RequiredArgsConstructor
@Slf4j
public class DataSetApiController {
    
    private final DataSetService dataSetService;
    
    private final UserService userApi;
    
    private final DataSetSwapUtil dataSetSwapUtil;
    
    private final DataSetRelationService dataSetRelationService;
    
    @Operation(summary = "参数转换")
    @PostMapping("/parameterData")
    public ActionResult<Object> getParameterData(@RequestBody DataSetQuery query) {
        String moduleId = query.getModuleId();
        StpUtil.checkPermissionOr(moduleId, "onlineDev.report");
        Map<String, Object> queryMap = query.getMap() != null ? query.getMap() : new HashMap<>();
        List<FieLdsModel> queryList =
                StringUtil.isNotEmpty(query.getQueryList()) ? JsonUtil.getJsonToList(query.getQueryList(),
                        FieLdsModel.class) : new ArrayList<>();
        Map<String, Map<String, Object>> dataMap = new HashMap<>();
        Map<String, List<String>> paramMap = ImmutableMap.of(DataSetConstant.KEY_USER,
                ImmutableList.of(DataInterfaceVarConst.USER, DataInterfaceVarConst.USERANDSUB,
                        DataInterfaceVarConst.USERANDPROGENY), DataSetConstant.KEY_ORG,
                ImmutableList.of(DataInterfaceVarConst.ORG, DataInterfaceVarConst.ORGANDSUB,
                        DataInterfaceVarConst.ORGANIZEANDPROGENY), DataSetConstant.KEY_POS,
                ImmutableList.of(DataInterfaceVarConst.POSITIONID, DataInterfaceVarConst.POSITIONANDSUB,
                        DataInterfaceVarConst.POSITIONANDPROGENY));
        Map<String, String> paramSystemMap = userApi.getSystemFieldValue(new SystemParamModel());
        List<DataSetSwapModel> convertList = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : paramMap.entrySet()) {
            String key = entry.getKey();
            List<String> list = paramMap.get(key) != null ? paramMap.get(key) : new ArrayList<>();
            for (String id : list) {
                DataSetSwapModel swapModel = new DataSetSwapModel();
                swapModel.setType(key);
                swapModel.setField(id + "." + id);
                swapModel.setConfig(new DataSetConfig());
                convertList.add(swapModel);
                Map<String, Object> systemMap = new HashMap<>();
                String systemValue = paramSystemMap.get(id);
                try {
                    List<String> value = JsonUtil.getJsonToList(systemValue, String.class);
                    systemMap.put(id, !value.isEmpty() ? value : "");
                } catch (Exception e) {
                    systemMap.put(id, systemValue);
                }
                dataMap.put(id, systemMap);
            }
            
        }
        for (Map.Entry<String, Object> entry : queryMap.entrySet()) {
            String key = entry.getKey();
            String vModel = key.replace("-", ".");
            String[] name = key.split("-");
            FieLdsModel fieLdsModel = queryList.stream()
                    .filter(t -> Objects.equals(t.getVModel(), vModel))
                    .findFirst()
                    .orElse(null);
            if (fieLdsModel != null) {
                //转换配置
                ConfigModel config = fieLdsModel.getConfig();
                String type = fieLdsModel.getType();
                DataSetConfig dataSetConfig = new DataSetConfig();
                dataSetConfig.setDataType(config.getDataType());
                dataSetConfig.setOptions(JsonUtil.getJsonToList(config.getOptions(), DataSetOptions.class));
                dataSetConfig.setDictionaryType(config.getDictionaryType());
                dataSetConfig.setPropsValue(config.getPropsValue());
                dataSetConfig.setPropsLabel(config.getPropsLabel());
                dataSetConfig.setPropsUrl(config.getPropsUrl());
                dataSetConfig.setFormat(config.getFormat());
                Object value = queryMap.get(key);
                switch (type) {
                    case KingcmaioaKeyConsts.NUM_INPUT:
                        type = DataSetConstant.KEY_NUMBER;
                        break;
                    case KingcmaioaKeyConsts.COMSELECT:
                        type = DataSetConstant.KEY_ORG;
                        if (value instanceof List) {
                            value = JsonUtil.getObjectToString(value);
                        }
                        break;
                    case KingcmaioaKeyConsts.DEPSELECT:
                        type = DataSetConstant.KEY_DEP;
                        if (value instanceof List) {
                            value = JsonUtil.getObjectToString(value);
                        }
                        break;
                    case KingcmaioaKeyConsts.ROLESELECT:
                        type = DataSetConstant.KEY_ROLE;
                        if (value instanceof List) {
                            value = JsonUtil.getObjectToString(value);
                        }
                        break;
                    case KingcmaioaKeyConsts.POSSELECT:
                        type = DataSetConstant.KEY_POS;
                        if (value instanceof List) {
                            value = JsonUtil.getObjectToString(value);
                        }
                        break;
                    case KingcmaioaKeyConsts.USERSELECT:
                        type = DataSetConstant.KEY_USERS;
                        if (value instanceof List) {
                            value = JsonUtil.getObjectToString(value);
                        }
                        break;
                    case KingcmaioaKeyConsts.GROUPSELECT:
                        type = DataSetConstant.KEY_GROUP;
                        if (value instanceof List) {
                            value = JsonUtil.getObjectToString(value);
                        }
                        break;
                    
                    default:
                        break;
                }
                
                DataSetSwapModel swapModel = new DataSetSwapModel();
                swapModel.setType(type);
                swapModel.setField(fieLdsModel.getVModel());
                swapModel.setConfig(dataSetConfig);
                convertList.add(swapModel);
                //数据
                String model = name[0];
                Map<String, Object> map = dataMap.get(model) != null ? dataMap.get(model) : new HashMap<>();
                map.put(name[1], value);
                dataMap.put(model, map);
            }
        }
        String convertConfig = JsonUtil.getObjectToString(convertList);
        Map<String, Object> dataMapOrList = new HashMap<>();
        for (Map.Entry<String, Map<String, Object>> entry : dataMap.entrySet()) {
            String key = entry.getKey();
            List<Map<String, Object>> dataList = new ArrayList<>();
            dataList.add(dataMap.get(key));
            dataMapOrList.put(key, dataList);
        }
        dataSetSwapUtil.swapData(RandomUtil.uuId(), convertConfig, dataMapOrList);
        return ActionResult.success(dataMap);
    }
    
    @Operation(summary = "批量保存")
    @Parameter(name = "form", description = "数据集表单")
    @SaCheckPermission(value = {"onlineDev.printDev", "onlineDev.report"}, mode = SaMode.OR)
    @PostMapping("/saveRelation")
    public ActionResult<Object> saveList(@RequestBody DataForm form) {
        dataSetRelationService.saveRelation(form);
        return ActionResult.success(MsgCode.SU002.get());
    }
    
    @Operation(summary = "获取当前数据的数据集列表")
    @SaCheckPermission(value = {"onlineDev.printDev", "onlineDev.report"}, mode = SaMode.OR)
    @GetMapping("/getListByObjectId")
    public ActionResult<List<String>> getListByObjectId(String objectId) {
        return ActionResult.success(MsgCode.SU019.get(), dataSetRelationService.getListByObjectId(objectId));
    }
    
    @Operation(summary = "获取数据")
    @PostMapping("/Data")
    public ActionResult<Object> getData(@RequestBody DataSetQuery query) {
        String moduleId = query.getModuleId();
        StpUtil.checkPermissionOr(moduleId, "onlineDev.report");
        Map<String, Object> dataMapOrList = dataSetService.getDataList(query);
        String id = query.getId();
        String convertConfig = query.getConvertConfig();
        Map<String, List<Map<String, Object>>> resultData = new HashMap<>();
        dataSetSwapUtil.swapData(id, convertConfig, dataMapOrList);
        for (Map.Entry<String, Object> entry : dataMapOrList.entrySet()) {
            String key = entry.getKey();
            if (dataMapOrList.get(key) instanceof List) {
                List<Map<String, Object>> list = (List<Map<String, Object>>) dataMapOrList.get(key);
                resultData.put(key, list);
            }
        }
        return ActionResult.success(resultData);
    }
}

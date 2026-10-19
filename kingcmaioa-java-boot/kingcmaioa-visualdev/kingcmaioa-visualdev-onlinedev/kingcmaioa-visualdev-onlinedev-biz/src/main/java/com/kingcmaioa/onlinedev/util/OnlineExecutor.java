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

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONArray;
import com.google.common.collect.Lists;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.entity.ProvinceEntity;
import com.kingcmaioa.base.entity.VisualdevReleaseEntity;
import com.kingcmaioa.base.mapper.VisualdevReleaseMapper;
import com.kingcmaioa.base.model.RelationParam;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.base.model.dataset.DataSetAllParam;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.ProvinceService;
import com.kingcmaioa.base.util.FormPublicUtils;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.options.ColumnOptionModel;
import com.kingcmaioa.model.visualjson.props.PropsModel;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import com.kingcmaioa.onlinedev.model.enums.CacheKeyEnum;
import com.kingcmaioa.onlinedev.model.enums.OnlineDataTypeEnum;
import com.kingcmaioa.permission.service.GroupService;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.RoleService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.AsyncTaskUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static com.kingcmaioa.onlinedev.util.OnlineSwapDataUtils.DEFAULT_CACHE_TIME;
import static com.kingcmaioa.onlinedev.util.OnlineSwapDataUtils.FORMAT_3;
import static com.kingcmaioa.onlinedev.util.OnlineSwapDataUtils.FORMAT_4;
import static com.kingcmaioa.onlinedev.util.OnlineSwapDataUtils.FORMAT_6;
import static com.kingcmaioa.onlinedev.util.OnlineSwapDataUtils.NEEDCACHE_REMOTE;

/**
 * 在线开发数据缓存获取，多线程
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.5.x
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2023/12/19
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OnlineExecutor {
    
    private static final String KEY_USER = "user";
    
    private static final String KEY_ORG = "org";
    
    private static final String KEY_POS = "pos";
    
    private static final String KEY_ROLE = "role";
    
    private static final String KEY_GROUP = "group";
    
    private static final String KEY_DATATYPE = "datatype";
    
    private static final String KEY_ORGTREE = "orgtree";
    
    private static final String KEY_RELATION = "relation";
    
    private static final String KEY_POPUPSELECT = "popupselect";
    
    private static final String KEY_ADDRESS = "address";
    
    private final RedisUtil redisUtil;
    
    private final UserService userApi;
    
    private final OrganizeService organizeApi;
    
    private final PositionService positionApi;
    
    private final RoleService roleApi;
    
    private final GroupService groupApi;
    
    private final DictionaryDataService dictionaryDataApi;
    
    private final DataSetService dataSetApi;
    
    private final ProvinceService areaApi;
    
    private final VisualdevReleaseMapper visualdevReleaseMapper;
    
    private OnlineSwapDataUtils onlineSwapDataUtils;
    
    // 获取关联表单显示全字段
    private static void getRelationAttr(Map<String, Set<Object>> valueMap, FieLdsModel fieLdsModel,
            Map<String, List<FieLdsModel>> attrMap) {
        Set<String> columnList = new HashSet<>();
        String fieldName = fieLdsModel.getPropsValue();
        // 处理 _kingcmaioaId 后缀
        if (fieldName.endsWith(KingcmaioaConst.FIELD_SUFFIX_KINGCMAIOAID)) {
            fieldName = fieldName.substring(0, fieldName.length() - KingcmaioaConst.FIELD_SUFFIX_KINGCMAIOAID.length());
        }
        columnList.add(fieldName);
        columnList.add(fieLdsModel.getRelationField());
        if (CollUtil.isNotEmpty(fieLdsModel.getColumnOptions())) {
            columnList.addAll(fieLdsModel.getColumnOptions()
                    .stream()
                    .map(ColumnOptionModel::getValue)
                    .collect(Collectors.toList()));
        }
        if (CollUtil.isNotEmpty(fieLdsModel.getExtraOptions())) {
            columnList.addAll(fieLdsModel.getExtraOptions()
                    .stream()
                    .map(ColumnOptionModel::getValue)
                    .collect(Collectors.toList()));
        }
        if (CollUtil.isNotEmpty(attrMap) && attrMap.containsKey(fieLdsModel.getVModel())) {
            List<FieLdsModel> fieLdsModel1 = attrMap.get(fieLdsModel.getVModel());
            columnList.addAll(fieLdsModel1.stream().map(FieLdsModel::getShowField).collect(Collectors.toList()));
        }
        valueMap.computeIfAbsent(KingcmaioaKeyConsts.RELATIONFORM_ATTR + fieLdsModel.getModelId(), k -> new HashSet<>())
                .addAll(columnList);
    }
    
    /**
     * 添加数据选项类的线程参数。（静态数据，数据字典，数据接口）
     */
    private static void addDataTypeExceutor(Map<String, Object> localCache, String visualDevId, FieLdsModel swapDataVo,
            Map<String, OnlineExecutorParam> listExecutor, String dsName) {
        String dataType = swapDataVo.getConfig().getDataType();
        String redisKey;
        //数据接口的数据存放
        String label = swapDataVo.getProps() != null && swapDataVo.getProps().getLabel() != null ? swapDataVo.getProps()
                                                                                                   .getLabel() : "";
        String value = swapDataVo.getProps() != null && swapDataVo.getProps().getValue() != null ? swapDataVo.getProps()
                                                                                                   .getValue() : "";
        String children =
                swapDataVo.getProps() != null && swapDataVo.getProps().getChildren() != null ? swapDataVo.getProps()
                                                                                               .getChildren() : "";
        String itfId = swapDataVo.getConfig().getPropsUrl();
        if (swapDataVo.getConfig().getKingcmaioaKey().equals(KingcmaioaKeyConsts.POPUPSELECT) || swapDataVo.getConfig()
                .getKingcmaioaKey()
                .equals(KingcmaioaKeyConsts.POPUPTABLESELECT)) {
            label = swapDataVo.getRelationField();
            value = swapDataVo.getPropsValue();
            dataType = OnlineDataTypeEnum.DYNAMIC.getType();
            itfId = swapDataVo.getInterfaceId();
        }
        if (dataType != null) {
            //静态数据
            if (dataType.equals(OnlineDataTypeEnum.STATIC.getType())) {
                redisKey = String.format(FORMAT_3, visualDevId,
                        swapDataVo.getConfig().getRelationTable() + swapDataVo.getVModel(),
                        OnlineDataTypeEnum.STATIC.getType());
                if (!localCache.containsKey(redisKey)) {
                    listExecutor.putIfAbsent(redisKey, new OnlineExecutorParam(redisKey, KEY_DATATYPE, swapDataVo));
                }
            }
            //数据字典
            if (dataType.equals(OnlineDataTypeEnum.DICTIONARY.getType())) {
                redisKey = String.format(FORMAT_4, dsName, OnlineDataTypeEnum.DICTIONARY.getType(),
                        swapDataVo.getConfig().getDictionaryType(), swapDataVo.getProps().getValue());
                if (!localCache.containsKey(redisKey)) {
                    listExecutor.putIfAbsent(redisKey, new OnlineExecutorParam(redisKey, KEY_DATATYPE, swapDataVo));
                }
            }
            //远端数据
            if (dataType.equals(OnlineDataTypeEnum.DYNAMIC.getType())) {
                //根据缓存按钮判断是否缓存
                redisKey = String.format(FORMAT_6, dsName, OnlineDataTypeEnum.DYNAMIC.getType(), itfId, value, label,
                        children);
                if (!localCache.containsKey(redisKey)) {
                    listExecutor.putIfAbsent(redisKey, new OnlineExecutorParam(redisKey, KEY_DATATYPE, swapDataVo,
                            swapDataVo.getConfig().getUseCache()));
                }
            }
        }
    }
    
    /**
     * 添加关联表单线程参数
     */
    private static void addPopOrRelationExceutor(Map<String, Object> localCache, FieLdsModel swapDataVo,
            Map<String, OnlineExecutorParam> listExecutor, String dsName) {
        // 关联表单存储字段不同，查询条件不同，结果数据不同
        String redisKey = OnlineSwapDataUtils.getPopRelationKey(swapDataVo, dsName);
        String key =
                KingcmaioaKeyConsts.RELATIONFORM.equals(swapDataVo.getConfig().getKingcmaioaKey()) ? KEY_RELATION : KEY_POPUPSELECT;
        if (!localCache.containsKey(redisKey)) {
            listExecutor.putIfAbsent(redisKey, new OnlineExecutorParam(redisKey, key, swapDataVo));
        }
    }
    
    /**
     * 添加省市区线程参数
     */
    private static void addAddressExceutor(Map<String, Object> localCache, String visualDevId, FieLdsModel swapDataVo,
            Map<String, OnlineExecutorParam> listExecutor, String dsName) {
        String redisKey = String.format(FORMAT_3, dsName, KingcmaioaKeyConsts.ADDRESS, visualDevId);
        if (!localCache.containsKey(redisKey)) {
            listExecutor.putIfAbsent(redisKey, new OnlineExecutorParam(redisKey, KEY_ADDRESS, swapDataVo));
        }
    }
    
    /**
     * 将list数据转换成map
     *
     * @param mapList    原数据
     * @param swapDataVo 配置，根据key转成map
     */
    private static Map<String, String> listToMap(List<Map<String, Object>> mapList, FieLdsModel swapDataVo) {
        Map<String, String> res = new HashMap<>();
        // 最终数据不带树形
        List<Map<String, Object>> options = new ArrayList<>();
        
        JSONArray dataAll = JsonUtil.getListToJsonArray(mapList);
        PropsModel props = swapDataVo.getProps();
        String label = props != null && props.getLabel() != null ? props.getLabel() : "";
        String value = props != null && props.getValue() != null ? props.getValue() : "";
        String children = props != null && props.getChildren() != null ? props.getChildren() : "";
        if (swapDataVo.getConfig().getKingcmaioaKey().equals(KingcmaioaKeyConsts.POPUPSELECT) || swapDataVo.getConfig()
                .getKingcmaioaKey()
                .equals(KingcmaioaKeyConsts.POPUPTABLESELECT)) {
            label = swapDataVo.getRelationField();
            value = swapDataVo.getPropsValue();
        }
        String finalValue = value;
        String finalLabel = label;
        OnlineSwapDataUtils.treeToList(label, value, children, dataAll, options);
        options.stream().forEach(o -> res.put(String.valueOf(o.get(finalValue)), String.valueOf(o.get(finalLabel))));
        return res;
    }
    
    /**
     * 遍历执行本地缓存数据（多线程）
     */
    public void executorRedis(Map<String, Object> localCache, List<FieLdsModel> swapDataVoList, String visualDevId,
            List<Map<String, Object>> list) {
        String dsName = Optional.ofNullable(TenantHolder.getDatasourceId()).orElse("");
        // 取出数据接口和关联表单的所有id
        Map<String, Set<Object>> valueMap = new ConcurrentHashMap<>();
        // 获取需要创建的线程
        Map<String, OnlineExecutorParam> listExecutor = new ConcurrentHashMap<>();
        AsyncTaskUtil.executeAsync(() -> getValueMap(swapDataVoList, list, valueMap),
                () -> addProcess(localCache, swapDataVoList, visualDevId, dsName, listExecutor));
        if (listExecutor.isEmpty()) {
            return;
        }
        List<OnlineExecutorParam> listParam = new ArrayList<>(listExecutor.values());
        // 执行异步线程
        AsyncTaskUtil.executeBatch(listParam, (OnlineExecutorParam t) -> setLocalCache(localCache, t, valueMap));
    }
    
    /**
     * 获取数据接口，关联表单的所有数据id
     */
    private void getValueMap(List<FieLdsModel> swapDataVoList, List<Map<String, Object>> list,
            Map<String, Set<Object>> valueMap) {
        // 主副表的 关联表单和数据接口控件
        Map<String, String> vModelAndItfId = getItfKeyId(swapDataVoList, valueMap);
        // 子表的 关联表单和数据接口控件
        Map<String, Map<String, String>> childItfKeyId = getChildItfKeyId(swapDataVoList, valueMap);
        for (Map<String, Object> item : list) {
            if (!vModelAndItfId.isEmpty()) {
                for (Map.Entry<String, String> keyItem : vModelAndItfId.entrySet()) {
                    if (item.get(keyItem.getKey()) != null) {
                        List<String> data = FormPublicUtils.getDataConvtList(item.get(keyItem.getKey()));
                        valueMap.computeIfAbsent(keyItem.getValue(), k -> new HashSet<>()).addAll(data);
                    }
                }
            }
            if (!childItfKeyId.isEmpty()) {
                for (Map.Entry<String, Map<String, String>> childItem : childItfKeyId.entrySet()) {
                    String childKey = childItem.getKey();
                    Map<String, String> childMap = childItem.getValue();
                    if (item.get(childKey) != null && CollUtil.isNotEmpty(childMap)) {
                        List<Map<String, Object>> childDataList = (List<Map<String, Object>>) item.get(childKey);
                        for (Map<String, Object> childDataMap : childDataList) {
                            for (Map.Entry<String, String> keyItem : childMap.entrySet()) {
                                if (childDataMap.get(keyItem.getKey()) != null) {
                                    List<String> data = FormPublicUtils.getDataConvtList(
                                            childDataMap.get(keyItem.getKey()));
                                    valueMap.computeIfAbsent(keyItem.getValue(), k -> new HashSet<>()).addAll(data);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    // 主副表的 关联表单和数据接口控件
    private Map<String, String> getItfKeyId(List<FieLdsModel> swapDataVoList, Map<String, Set<Object>> valueMap) {
        //字段key和数据接口id
        Map<String, String> vModelAndItfId = new HashMap<>();
        
        Map<String, List<FieLdsModel>> attrMap = swapDataVoList.stream()
                .filter(t -> KingcmaioaKeyConsts.RELATIONFORM_ATTR.equals(t.getConfig().getKingcmaioaKey())
                        && StringUtil.isNotEmpty(t.getRelationField()))
                .collect(Collectors.groupingBy(t -> t.getRelationField().split(KeyConst.KINGCMAIOA_TABLE)[0]));
        for (FieLdsModel fieLdsModel : swapDataVoList) {
            String kingcmaioaKey = fieLdsModel.getConfig().getKingcmaioaKey();
            if (KingcmaioaKeyConsts.RELATIONFORM.equals(kingcmaioaKey)) {
                // 关联表单
                vModelAndItfId.put(fieLdsModel.getVModel(), fieLdsModel.getModelId());
                // 关联表单属性添加-回显字段过滤
                getRelationAttr(valueMap, fieLdsModel, attrMap);
            } else if (KingcmaioaKeyConsts.ADDRESS.contains(kingcmaioaKey)) {
                // 省市区
                vModelAndItfId.put(fieLdsModel.getVModel(), KEY_ADDRESS);
            } else if (KingcmaioaKeyConsts.getItfList().contains(kingcmaioaKey)) {
                // 普通选择
                vModelAndItfId.put(fieLdsModel.getVModel(), fieLdsModel.getConfig().getPropsUrl());
            } else if (KingcmaioaKeyConsts.getItfList2().contains(kingcmaioaKey)) {
                // 弹窗选择
                vModelAndItfId.put(fieLdsModel.getVModel(), fieLdsModel.getInterfaceId());
            }
        }
        return vModelAndItfId;
    }
    
    // 子表的 关联表单和数据接口控件
    private Map<String, Map<String, String>> getChildItfKeyId(List<FieLdsModel> swapDataVoList,
            Map<String, Set<Object>> valueMap) {
        Map<String, Map<String, String>> res = new HashMap<>();
        for (FieLdsModel fieLdsModel : swapDataVoList) {
            String kingcmaioaKey = fieLdsModel.getConfig().getKingcmaioaKey();
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(kingcmaioaKey)) {
                // 子表
                Map<String, String> childMap = getItfKeyId(fieLdsModel.getConfig().getChildren(), valueMap);
                res.put(fieLdsModel.getVModel(), childMap);
            }
        }
        return res;
    }
    
    // 创建线程
    private void addProcess(Map<String, Object> localCache, List<FieLdsModel> swapDataVoList, String visualDevId,
            String dsName, Map<String, OnlineExecutorParam> listExecutor) {
        List<String> dataTypeKeyList = new ArrayList<>(KingcmaioaKeyConsts.getItfList());
        dataTypeKeyList.addAll(KingcmaioaKeyConsts.getItfList2());
        //编辑控件
        for (FieLdsModel swapDataVo : swapDataVoList) {
            if (StringUtil.isEmpty(swapDataVo.getVModel())) {
                continue;
            }
            String kingcmaioaKey = swapDataVo.getConfig().getKingcmaioaKey();
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(kingcmaioaKey)) {
                // 子表也添加
                addProcess(localCache, swapDataVo.getConfig().getChildren(), visualDevId, dsName, listExecutor);
            } else if (KingcmaioaKeyConsts.RELATIONFORM.equals(kingcmaioaKey) || KingcmaioaKeyConsts.POPUPSELECT.equals(kingcmaioaKey)) {
                // 创建弹窗或者关联表单缓存
                addPopOrRelationExceutor(localCache, swapDataVo, listExecutor, dsName);
            } else if (KingcmaioaKeyConsts.ADDRESS.equals(kingcmaioaKey)) {
                // 创建省市区缓存
                addAddressExceutor(localCache, visualDevId, swapDataVo, listExecutor, dsName);
            } else if (dataTypeKeyList.contains(kingcmaioaKey)) {
                // 创建数据类线程
                addDataTypeExceutor(localCache, visualDevId, swapDataVo, listExecutor, dsName);
            } else {
                NeedFlags needFlags = determineNeedFlags(kingcmaioaKey);
                // 创建用户组织等系统控件类
                addToExecutorIfNeeded(localCache, dsName, listExecutor, needFlags);
            }
        }
    }
    
    /**
     * 判断是否有相关控件
     */
    private NeedFlags determineNeedFlags(String kingcmaioaKey) {
        NeedFlags flags = new NeedFlags();
        
        switch (kingcmaioaKey) {
            case KingcmaioaKeyConsts.USERSELECT:
            case KingcmaioaKeyConsts.CREATEUSER:
            case KingcmaioaKeyConsts.MODIFYUSER:
                flags.needUser = true;
                break;
            case KingcmaioaKeyConsts.COMSELECT:
            case KingcmaioaKeyConsts.DEPSELECT:
            case KingcmaioaKeyConsts.CURRDEPT:
            case KingcmaioaKeyConsts.CURRORGANIZE:
                flags.needOrg = true;
                flags.needOrgTree = true;
                break;
            case KingcmaioaKeyConsts.POSSELECT:
            case KingcmaioaKeyConsts.CURRPOSITION:
                flags.needPos = true;
                break;
            case KingcmaioaKeyConsts.ROLESELECT:
                flags.needRole = true;
                break;
            case KingcmaioaKeyConsts.GROUPSELECT:
                flags.needGroup = true;
                break;
            case KingcmaioaKeyConsts.CUSTOMUSERSELECT:
                flags.needUser = flags.needOrg = flags.needPos = flags.needGroup = flags.needRole = true;
                break;
            default:
                break;
        }
        return flags;
    }
    
    /**
     * 根据标识添加需要的线程
     */
    private void addToExecutorIfNeeded(Map<String, Object> localCache, String dsName,
            Map<String, OnlineExecutorParam> listExecutor, NeedFlags flags) {
        if (flags.needUser) {
            addToExecutor(localCache, dsName, listExecutor, CacheKeyEnum.USER, KEY_USER);
        }
        if (flags.needOrg) {
            addToExecutor(localCache, dsName, listExecutor, CacheKeyEnum.ORG, KEY_ORG);
        }
        if (flags.needPos) {
            addToExecutor(localCache, dsName, listExecutor, CacheKeyEnum.POS, KEY_POS);
        }
        if (flags.needRole) {
            addToExecutor(localCache, dsName, listExecutor, CacheKeyEnum.ROLE, KEY_ROLE);
        }
        if (flags.needGroup) {
            addToExecutor(localCache, dsName, listExecutor, CacheKeyEnum.GROUP, KEY_GROUP);
        }
        if (flags.needOrgTree) {
            addToExecutor(localCache, dsName, listExecutor, CacheKeyEnum.ORGTREE, KEY_ORGTREE);
        }
    }
    
    /**
     * 添加线程参数
     */
    private void addToExecutor(Map<String, Object> localCache, String dsName,
            Map<String, OnlineExecutorParam> listExecutor, CacheKeyEnum cacheKey, String keyType) {
        String redisKey = dsName + cacheKey.getName();
        if (!localCache.containsKey(redisKey)) {
            listExecutor.putIfAbsent(redisKey, new OnlineExecutorParam(redisKey, keyType, null));
        }
    }
    
    /**
     * 获取缓存通用方法
     */
    private void putCacheCom(Map<String, Object> localCache, String cacheKey, String redisKey,
            Supplier<Map<String, Object>> dataSupplier) {
        Map<String, Object> data;
        if (redisUtil.hasKey(redisKey)) {
            data = redisUtil.hmGet(redisKey);
            data = Optional.ofNullable(data).orElseGet(() -> new HashMap<>(20));
        } else {
            data = dataSupplier.get();
            if (OnlineSwapDataUtils.NEEDCACHE_SYS) {
                redisUtil.hmSet(redisKey, data, DEFAULT_CACHE_TIME);
            }
        }
        localCache.put(cacheKey, data);
    }
    
    /**
     * 设置组织用户信息控件的缓存
     */
    private void setLocalCache(Map<String, Object> localCache, OnlineExecutorParam item,
            Map<String, Set<Object>> valueMap) {
        String redisKey = item.getRedisKey();
        switch (item.getType()) {
            case KEY_USER:
                putCacheCom(localCache, "__user_map", redisKey, userApi::getUserMap);
                break;
            case KEY_ORG:
                putCacheCom(localCache, "__org_map", redisKey, organizeApi::getOrgMap);
                break;
            case KEY_POS:
                putCacheCom(localCache, "__pos_map", redisKey, () -> new HashMap<>(positionApi.getPosFullNameMap()));
                break;
            case KEY_ROLE:
                putCacheCom(localCache, "__role_map", redisKey, roleApi::getRoleMap);
                break;
            case KEY_GROUP:
                putCacheCom(localCache, "__group_map", redisKey, groupApi::getGroupMap);
                break;
            case KEY_ORGTREE:
                putCacheCom(localCache, "__orgTree_map", redisKey, organizeApi::getAllOrgsTreeName);
                break;
            case KEY_ADDRESS:
                setAddressCache(localCache, item, valueMap);
                break;
            case KEY_RELATION:
                setRlationCache(localCache, item, valueMap);
                break;
            case KEY_POPUPSELECT:
                setPopupCache(localCache, item, valueMap);
                break;
            case KEY_DATATYPE:
                setDataTypeCache(localCache, item, valueMap);
                break;
            default:
                break;
        }
    }
    
    /**
     * 设置数据接口控件的缓存
     */
    private void setDataTypeCache(Map<String, Object> localCache, OnlineExecutorParam item,
            Map<String, Set<Object>> valueMap) {
        String redisKey = item.getRedisKey();
        if (localCache.containsKey(redisKey)) {
            return;
        }
        FieLdsModel swapDataVo = (FieLdsModel) item.getParam();
        String dataType = swapDataVo.getConfig().getDataType();
        if (swapDataVo.getConfig().getKingcmaioaKey().equals(KingcmaioaKeyConsts.POPUPSELECT) || swapDataVo.getConfig()
                .getKingcmaioaKey()
                .equals(KingcmaioaKeyConsts.POPUPTABLESELECT)) {
            dataType = OnlineDataTypeEnum.DYNAMIC.getType();
        }
        // 原数据，带树形
        List<Map<String, Object>> mapList = new ArrayList<>();
        
        //静态数据
        if (dataType.equals(OnlineDataTypeEnum.STATIC.getType())) {
            if (!redisUtil.hasKey(redisKey)) {
                if (swapDataVo.getOptions() != null) {
                    mapList = JsonUtil.getJsonToListMap(swapDataVo.getOptions());
                }
                if (NEEDCACHE_REMOTE) {
                    redisUtil.lSet(redisKey, mapList, DEFAULT_CACHE_TIME);
                }
            } else {
                mapList = redisUtil.lGet(redisKey);
            }
        } else if (dataType.equals(OnlineDataTypeEnum.DICTIONARY.getType())) {
            String redisReal = redisKey.substring(0, redisKey.lastIndexOf("-"));
            //数据字典
            if (!redisUtil.hasKey(redisReal)) {
                List<DictionaryDataEntity> list = dictionaryDataApi.getDicList(
                        swapDataVo.getConfig().getDictionaryType());
                mapList = list.stream().map(dic -> {
                    Map<String, Object> dictionaryMap = new HashMap<>(16);
                    dictionaryMap.put("id", dic.getId());
                    dictionaryMap.put("enCode", dic.getEnCode());
                    dictionaryMap.put("fullName", dic.getFullName());
                    return dictionaryMap;
                }).collect(Collectors.toList());
                if (NEEDCACHE_REMOTE) {
                    redisUtil.lSet(redisReal, mapList, DEFAULT_CACHE_TIME);
                }
            } else {
                mapList = redisUtil.lGet(redisReal);
            }
        } else if (dataType.equals(OnlineDataTypeEnum.DYNAMIC.getType())) {
            //远端数据 -优化成查询全部数据（回显转换不存在联动）
            mapList = getItfDataList(item, valueMap, swapDataVo);
        }
        localCache.put(redisKey, listToMap(mapList, swapDataVo));
    }
    
    /**
     * 获取数据接口数据
     */
    private List<Map<String, Object>> getItfDataList(OnlineExecutorParam item, Map<String, Set<Object>> valueMap,
            FieLdsModel swapDataVo) {
        List<Map<String, Object>> mapList = new ArrayList<>();
        String itfId = swapDataVo.getConfig().getPropsUrl();
        String showKey =
                swapDataVo.getProps() != null && swapDataVo.getProps().getValue() != null ? swapDataVo.getProps()
                                                                                            .getValue() : "";
        if (swapDataVo.getConfig().getKingcmaioaKey().equals(KingcmaioaKeyConsts.POPUPSELECT) || swapDataVo.getConfig()
                .getKingcmaioaKey()
                .equals(KingcmaioaKeyConsts.POPUPTABLESELECT)) {
            itfId = swapDataVo.getInterfaceId();
            showKey = swapDataVo.getPropsValue();
        }
        // localCache本地缓存key带存储显示字段，数据库缓存接口返回数据
        String redisKeyReal = String.join("-", Arrays.copyOf(item.getRedisKey().split("-"), 3));
        if (Boolean.TRUE.equals(item.getUseCache())) {
            if (!redisUtil.hasKey(redisKeyReal)) {
                ActionResult<Object> actionResult = dataSetApi.callDataAll(
                        new DataSetAllParam(itfId, true, null, null));
                if (actionResult != null) {
                    mapList = actionResult.getMapList();
                    if (mapList.isEmpty()) {
                        redisUtil.set(redisKeyReal, null, DEFAULT_CACHE_TIME);
                    } else {
                        redisUtil.lSet(redisKeyReal, mapList, DEFAULT_CACHE_TIME);
                    }
                }
            } else {
                if (KeyConst.LIST.equals(redisUtil.type(redisKeyReal))) {
                    mapList = redisUtil.lGet(redisKeyReal);
                }
            }
        } else {
            ActionResult<Object> actionResult = dataSetApi.callDataAll(new DataSetAllParam(itfId, false, showKey,
                    valueMap.get(itfId) != null ? new ArrayList<>(valueMap.get(itfId)) : Collections.emptyList()));
            if (actionResult != null) {
                mapList = actionResult.getMapList();
            }
        }
        return mapList;
    }
    
    /**
     * 设置关联表单缓存
     */
    private void setRlationCache(Map<String, Object> localCache, OnlineExecutorParam item,
            Map<String, Set<Object>> valueMap) {
        String redisKey = item.getRedisKey();
        if (!localCache.containsKey(redisKey)) {
            try {
                FieLdsModel swapDataVo = (FieLdsModel) item.getParam();
                VisualdevReleaseEntity entity = visualdevReleaseMapper.selectById(swapDataVo.getModelId());
                if (entity != null && CollUtil.isNotEmpty(valueMap.get(swapDataVo.getModelId()))) {
                    VisualDevJsonModel visualJsonModel = OnlinePublicUtils.getVisualJsonModel(entity);
                    // 存储值列表
                    List<Object> idList = new ArrayList<>(valueMap.get(swapDataVo.getModelId()));
                    // 存储字段key
                    String propsValue = swapDataVo.getPropsValue();
                    // 显示字段
                    Set<Object> fields = valueMap.get(KingcmaioaKeyConsts.RELATIONFORM_ATTR + swapDataVo.getModelId());
                    
                    List<Map<String, Object>> res = new CopyOnWriteArrayList<>();
                    List<List<Object>> lists = Lists.partition(idList, 1000);
                    AsyncTaskUtil.executeBatch(lists, (List<Object> itemList) -> {
                        PaginationModel page = new PaginationModel();
                        page.setQueryType(1);
                        page.setPageSize(9999);
                        String tableName = "";
                        String fieldName = propsValue;
                        // 过滤显示字段
                        if (CollUtil.isNotEmpty(fields)) {
                            page.setColumnOptions(StringUtils.join(fields, ","));
                        }
                        // 处理 _kingcmaioaId 后缀
                        if (fieldName.endsWith(KingcmaioaConst.FIELD_SUFFIX_KINGCMAIOAID)) {
                            fieldName = fieldName.substring(0,
                                    fieldName.length() - KingcmaioaConst.FIELD_SUFFIX_KINGCMAIOAID.length());
                        }
                        if (fieldName.contains(KingcmaioaConst.SIDE_MARK)) {
                            String[] split = fieldName.split(KingcmaioaConst.SIDE_MARK);
                            tableName = split[0];
                            fieldName = split[1];
                        }
                        res.addAll(onlineSwapDataUtils.getRelationFormList(visualJsonModel, page,
                                new RelationParam(tableName, fieldName, itemList)));
                    });
                    Map<String, Map<String, Object>> collect = res.stream()
                            .filter(Objects::nonNull)
                            .filter(t -> t.get(propsValue) != null)
                            .collect(Collectors.toMap(t -> t.get(propsValue).toString(), t -> t,
                                    (existing, replacement) -> existing  // 遇到重复 key 保留第一个
                            ));
                    localCache.put(redisKey, collect);
                }
            } catch (Exception e) {
                log.error("关联表单缓存获取失败：{}", e.getMessage(), e);
            }
        }
    }
    
    private void setPopupCache(Map<String, Object> localCache, OnlineExecutorParam item,
            Map<String, Set<Object>> valueMap) {
        String redisKey = item.getRedisKey();
        if (!localCache.containsKey(redisKey)) {
            try {
                FieLdsModel swapDataVo = (FieLdsModel) item.getParam();
                String itfId = swapDataVo.getInterfaceId();
                String showKey = swapDataVo.getPropsValue();
                List<Map<String, Object>> res = new ArrayList<>();
                ActionResult<Object> actionResult = dataSetApi.callDataAll(new DataSetAllParam(itfId, false, showKey,
                        valueMap.get(itfId) != null ? new ArrayList<>(valueMap.get(itfId)) : Collections.emptyList()));
                if (actionResult != null) {
                    res = actionResult.getMapList();
                }
                Map<String, Map<String, Object>> collect = res.stream()
                        .filter(Objects::nonNull)
                        .filter(t -> t.get(showKey) != null)
                        .collect(Collectors.toMap(t -> t.get(showKey).toString(), t -> t,
                                (existing, replacement) -> existing  // 遇到重复 key 保留第一个
                        ));
                localCache.put(redisKey, collect);
            } catch (Exception e) {
                log.error("弹窗选择缓存获取失败：{}", e.getMessage(), e);
            }
        }
    }
    
    /**
     * 设置省市区缓存
     */
    private void setAddressCache(Map<String, Object> localCache, OnlineExecutorParam item,
            Map<String, Set<Object>> valueMap) {
        String redisKey = item.getRedisKey();
        if (!localCache.containsKey(redisKey) && valueMap.containsKey(KEY_ADDRESS)) {
            List<String> areaIdList = valueMap.getOrDefault(KEY_ADDRESS, Collections.emptySet())
                    .stream()
                    .filter(Objects::nonNull)
                    .map(String::valueOf)
                    .collect(Collectors.toList());
            
            Map<String, String> provinceMap = areaApi.getProList(areaIdList)
                    .stream()
                    .collect(Collectors.toMap(ProvinceEntity::getId, ProvinceEntity::getFullName, (k1, k2) -> k2,
                            () -> new LinkedHashMap<>(areaIdList.size(), 1.0F)));
            localCache.put(redisKey, provinceMap);
        }
    }
    
    @Lazy
    @Autowired
    public void setOnlineSwapDataUtils(OnlineSwapDataUtils onlineSwapDataUtils) {
        this.onlineSwapDataUtils = onlineSwapDataUtils;
    }
}

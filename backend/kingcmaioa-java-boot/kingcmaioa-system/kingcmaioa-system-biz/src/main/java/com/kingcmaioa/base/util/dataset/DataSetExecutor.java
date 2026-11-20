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
package com.kingcmaioa.base.util.dataset;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.model.dataset.DataSetAllParam;
import com.kingcmaioa.base.model.dataset.DataSetConfig;
import com.kingcmaioa.base.model.dataset.DataSetOptions;
import com.kingcmaioa.base.model.dataset.DataSetSwapModel;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.permission.service.GroupService;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.RoleService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.AsyncTaskUtil;
import com.kingcmaioa.util.CacheKeyUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.visiual.DataTypeConst;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 数据集数据转换多线程
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/7/15 16:45:09
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataSetExecutor {
    
    public static final String S_S_S = "%s-%s-%s";
    
    // 缓存超时时间
    private static final long TIMEOUT = 300;
    
    private final RedisUtil redisUtil;
    
    private final UserService userApi;
    
    private final OrganizeService organizeApi;
    
    private final PositionService positionApi;
    
    private final RoleService roleApi;
    
    private final GroupService groupApi;
    
    private final DictionaryDataService dictionaryDataApi;
    
    private final DataSetService dataSetApi;
    
    /**
     * 添加多线程
     */
    public void executorRedis(Map<String, Object> localCache, String printId, List<DataSetSwapModel> swapList,
            Map<String, Object> map) {
        String tenantId = Optional.ofNullable(TenantHolder.getDatasourceId()).orElse("");
        Map<String, OateSetExParam> listExecutor = new HashMap<>();
        if (MapUtils.isNotEmpty(map)) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                List<Map<String, Object>> list = (List<Map<String, Object>>) entry.getValue();
                if (list == null || list.isEmpty()) {
                    continue;
                }
                boolean needOrg = false;
                boolean needDep = false;
                boolean needPos = false;
                boolean needUser = false;
                boolean needRole = false;
                boolean needGroup = false;
                for (Map<String, Object> item : list) {
                    for (DataSetSwapModel model : swapList) {
                        String field = model.getField();
                        String type = model.getType();
                        if (StringUtils.isNotEmpty(field) && StringUtils.isNotEmpty(type)) {
                            String[] fields = field.split("\\.");
                            
                            DataSetConfig config = model.getConfig();
                            if (!key.equals(fields[0]) || item.get(fields[1]) == null || "".equals(
                                    item.get(fields[1]))) {
                                continue;
                            }
                            String redisKey;
                            switch (type) {
                                case DataSetConstant.KEY_ORG:
                                    needOrg = true;
                                    break;
                                case DataSetConstant.KEY_DEP:
                                    needDep = true;
                                    break;
                                case DataSetConstant.KEY_POS:
                                    needPos = true;
                                    break;
                                case DataSetConstant.KEY_USER:
                                    needUser = true;
                                    break;
                                case DataSetConstant.KEY_ROLE:
                                    needRole = true;
                                    break;
                                case DataSetConstant.KEY_GROUP:
                                    needGroup = true;
                                    break;
                                case DataSetConstant.KEY_USERS:
                                    needOrg = true;
                                    needDep = true;
                                    needPos = true;
                                    needUser = true;
                                    needRole = true;
                                    needGroup = true;
                                    break;
                                case DataSetConstant.KEY_SELECT:
                                    if (DataTypeConst.STATIC.equals(config.getDataType())) {
                                        redisKey = String.format(S_S_S, printId, field, DataTypeConst.STATIC);
                                        if (!localCache.containsKey(redisKey)) {
                                            listExecutor.putIfAbsent(redisKey,
                                                    new OateSetExParam(redisKey, DataSetConstant.KEY_SELECT, null,
                                                            config));
                                        }
                                    }
                                    if (DataTypeConst.DICTIONARY.equals(config.getDataType())) {
                                        redisKey = String.format(S_S_S, tenantId, DataTypeConst.DICTIONARY,
                                                model.getConfig().getDictionaryType());
                                        if (!localCache.containsKey(redisKey)) {
                                            listExecutor.putIfAbsent(redisKey,
                                                    new OateSetExParam(redisKey, DataSetConstant.KEY_SELECT, null,
                                                            config));
                                        }
                                    }
                                    if (DataTypeConst.DYNAMIC.equals(config.getDataType())) {
                                        redisKey = String.format(S_S_S, tenantId, DataTypeConst.DYNAMIC,
                                                model.getConfig().getPropsUrl());
                                        if (!localCache.containsKey(redisKey)) {
                                            listExecutor.putIfAbsent(redisKey,
                                                    new OateSetExParam(redisKey, DataSetConstant.KEY_SELECT, null,
                                                            config));
                                        }
                                    }
                                    needGroup = true;
                                    break;
                                default:
                                    break;
                            }
                        }
                        
                    }
                }
                //添加系统缓存
                Map<String, String> reidsKeyMap = new LinkedHashMap<>();
                if (needOrg) {
                    reidsKeyMap.put(tenantId + CacheKeyUtil.SYS_ORG_TREE, DataSetConstant.KEY_ORG);
                }
                if (needDep) {
                    reidsKeyMap.put(tenantId + CacheKeyUtil.SYS_DEP, DataSetConstant.KEY_DEP);
                }
                if (needPos) {
                    reidsKeyMap.put(tenantId + CacheKeyUtil.SYS_POS, DataSetConstant.KEY_POS);
                }
                if (needUser) {
                    reidsKeyMap.put(tenantId + CacheKeyUtil.SYS_USER, DataSetConstant.KEY_USER);
                }
                if (needRole) {
                    reidsKeyMap.put(tenantId + CacheKeyUtil.SYS_ROLE, DataSetConstant.KEY_ROLE);
                }
                if (needGroup) {
                    reidsKeyMap.put(tenantId + CacheKeyUtil.SYS_GROUP, DataSetConstant.KEY_GROUP);
                }
                for (Map.Entry<String, String> stringEntry : reidsKeyMap.entrySet()) {
                    String redisKey = stringEntry.getKey();
                    if (!localCache.containsKey(redisKey)) {
                        listExecutor.putIfAbsent(redisKey,
                                new OateSetExParam(redisKey, stringEntry.getValue(), null, null));
                    }
                }
            }
            
            //执行多线程方法
            if (!listExecutor.isEmpty()) {
                List<OateSetExParam> listParam = new ArrayList<>(listExecutor.values());
                AsyncTaskUtil.executeBatch(listParam, (OateSetExParam itemParam) -> eachExecute(localCache, itemParam));
            }
        }
    }
    
    /**
     * 执行每个线程
     */
    private void eachExecute(Map<String, Object> localCache, OateSetExParam item) {
        String redisKey = item.getRedisKey();
        switch (item.getType()) {
            case DataSetConstant.KEY_USER:
                //人员
                Map<String, Object> userMap;
                if (redisUtil.hasKey(redisKey)) {
                    userMap = redisUtil.hmGet(redisKey);
                    userMap = Optional.ofNullable(userMap).orElse(new HashMap<>(20));
                } else {
                    userMap = userApi.getUserMap();
                    if (DataSetSwapUtil.NEEDCACHE_SYS) {
                        redisUtil.hmSet(redisKey, userMap, TIMEOUT);
                    }
                }
                localCache.put(CacheKeyUtil.SYS_USER, userMap);
                break;
            case DataSetConstant.KEY_ORG:
                Map<String, Object> orgMap;
                if (redisUtil.hasKey(redisKey)) {
                    orgMap = redisUtil.hmGet(redisKey);
                    orgMap = Optional.ofNullable(orgMap).orElse(new HashMap<>(20));
                } else {
                    orgMap = organizeApi.getAllOrgsTreeName();
                    if (DataSetSwapUtil.NEEDCACHE_SYS) {
                        redisUtil.hmSet(redisKey, orgMap, TIMEOUT);
                    }
                }
                localCache.put(CacheKeyUtil.SYS_ORG_TREE, orgMap);
                break;
            case DataSetConstant.KEY_DEP:
                Map<String, Object> depMap;
                if (redisUtil.hasKey(redisKey)) {
                    depMap = redisUtil.hmGet(redisKey);
                    depMap = Optional.ofNullable(depMap).orElse(new HashMap<>(20));
                } else {
                    depMap = organizeApi.getOrgMap();
                    if (DataSetSwapUtil.NEEDCACHE_SYS) {
                        redisUtil.hmSet(redisKey, depMap, TIMEOUT);
                    }
                }
                localCache.put(CacheKeyUtil.SYS_DEP, depMap);
                break;
            case DataSetConstant.KEY_POS:
                Map<String, String> posMap;
                if (redisUtil.hasKey(redisKey)) {
                    posMap = redisUtil.hmGet(redisKey);
                    posMap = Optional.ofNullable(posMap).orElse(new HashMap<>(20));
                } else {
                    posMap = positionApi.getPosFullNameMap();
                    if (DataSetSwapUtil.NEEDCACHE_SYS) {
                        redisUtil.hmSet(redisKey, posMap, TIMEOUT);
                    }
                }
                localCache.put(CacheKeyUtil.SYS_POS, posMap);
                break;
            case DataSetConstant.KEY_ROLE:
                Map<String, Object> roleMap;
                if (redisUtil.hasKey(redisKey)) {
                    roleMap = redisUtil.hmGet(redisKey);
                    roleMap = Optional.ofNullable(roleMap).orElse(new HashMap<>(20));
                } else {
                    roleMap = roleApi.getRoleMap();
                    if (DataSetSwapUtil.NEEDCACHE_SYS) {
                        redisUtil.hmSet(redisKey, roleMap, TIMEOUT);
                    }
                }
                localCache.put(CacheKeyUtil.SYS_ROLE, roleMap);
                break;
            case DataSetConstant.KEY_GROUP:
                Map<String, Object> groupMap;
                if (redisUtil.hasKey(redisKey)) {
                    groupMap = redisUtil.hmGet(redisKey);
                    groupMap = Optional.ofNullable(groupMap).orElse(new HashMap<>(20));
                } else {
                    groupMap = groupApi.getGroupMap();
                    if (DataSetSwapUtil.NEEDCACHE_SYS) {
                        redisUtil.hmSet(redisKey, groupMap, TIMEOUT);
                    }
                }
                localCache.put(CacheKeyUtil.SYS_GROUP, groupMap);
                break;
            case DataSetConstant.KEY_SELECT:
                DataSetConfig config = (DataSetConfig) item.getParam();
                //静态数据
                if (DataTypeConst.STATIC.equals(config.getDataType()) && !localCache.containsKey(redisKey)) {
                    Map<String, String> selectMap = new HashMap<>(16);
                    if (!redisUtil.hasKey(redisKey)) {
                        if (config.getOptions() != null) {
                            List<DataSetOptions> configOptions = config.getOptions();
                            for (DataSetOptions dso : configOptions) {
                                selectMap.put(dso.getId(), dso.getFullName());
                            }
                        }
                        redisUtil.hmSet(redisKey, selectMap, TIMEOUT);
                        localCache.put(redisKey, selectMap);
                    } else {
                        selectMap = redisUtil.hmGet(redisKey);
                        localCache.put(redisKey, selectMap);
                    }
                    break;
                }
                //数据字典
                if (DataTypeConst.DICTIONARY.equals(config.getDataType()) && !localCache.containsKey(redisKey)) {
                    List<Map<String, Object>> options;
                    if (!redisUtil.hasKey(redisKey)) {
                        List<DictionaryDataEntity> list = dictionaryDataApi.getDicList(config.getDictionaryType());
                        options = list.stream().map(dic -> {
                            Map<String, Object> dictionaryMap = new HashMap<>(16);
                            dictionaryMap.put("id", dic.getId());
                            dictionaryMap.put("enCode", dic.getEnCode());
                            dictionaryMap.put("fullName", dic.getFullName());
                            return dictionaryMap;
                        }).collect(Collectors.toList());
                        redisUtil.lSet(redisKey, options, TIMEOUT);
                        localCache.put(redisKey, options);
                    } else {
                        options = redisUtil.lGet(redisKey);
                        localCache.put(redisKey, options);
                    }
                    break;
                }
                //数据接口
                if (DataTypeConst.DYNAMIC.equals(config.getDataType()) && !localCache.containsKey(redisKey)) {
                    List<Map<String, Object>> dataList = new ArrayList<>();
                    if (!redisUtil.hasKey(redisKey)) {
                        ActionResult<Object> actionResult = dataSetApi.callDataAll(
                                new DataSetAllParam(config.getPropsUrl(), true, null, null));
                        if (actionResult != null) {
                            dataList = actionResult.getMapList();
                        }
                        
                        redisUtil.lSet(redisKey, dataList, TIMEOUT);
                        localCache.put(redisKey, dataList);
                    } else {
                        dataList = redisUtil.lGet(redisKey);
                        localCache.put(redisKey, dataList);
                    }
                }
                break;
            default:
                break;
        }
    }
}

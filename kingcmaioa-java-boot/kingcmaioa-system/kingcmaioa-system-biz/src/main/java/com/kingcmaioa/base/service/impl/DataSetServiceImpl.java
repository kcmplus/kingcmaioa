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
package com.kingcmaioa.base.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.google.common.collect.Lists;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DataInterfaceEntity;
import com.kingcmaioa.base.entity.DataInterfaceVariateEntity;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.entity.DataSetRelationEntity;
import com.kingcmaioa.base.mapper.DataInterfaceMapper;
import com.kingcmaioa.base.mapper.DataInterfaceVariateMapper;
import com.kingcmaioa.base.mapper.DataSetMapper;
import com.kingcmaioa.base.mapper.DataSetRelationMapper;
import com.kingcmaioa.base.model.datainterface.ApiDateModel;
import com.kingcmaioa.base.model.datainterface.DataConfigJsonModel;
import com.kingcmaioa.base.model.datainterface.DataInterfacePage;
import com.kingcmaioa.base.model.datainterface.HeadModel;
import com.kingcmaioa.base.model.datainterface.SqlDateModel;
import com.kingcmaioa.base.model.dataset.DataSetAllParam;
import com.kingcmaioa.base.model.dataset.DataSetDesModel;
import com.kingcmaioa.base.model.dataset.DataSetFieldsForm;
import com.kingcmaioa.base.model.dataset.DataSetPagination;
import com.kingcmaioa.base.model.dataset.DataSetQuery;
import com.kingcmaioa.base.model.dataset.TableTreeModel;
import com.kingcmaioa.base.model.dataset.fieldmodel.DataFieldModel;
import com.kingcmaioa.base.model.dataset.fieldmodel.FieldJsonModel;
import com.kingcmaioa.base.model.enums.DataTypeEnum;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.util.dataset.DatasetQueryUtil;
import com.kingcmaioa.base.util.interfaceutil.CallAssembleUtil;
import com.kingcmaioa.base.util.interfaceutil.CallHttpUtil;
import com.kingcmaioa.base.util.interfaceutil.CallSqlUtil;
import com.kingcmaioa.base.util.interfaceutil.CallStaticUtil;
import com.kingcmaioa.base.util.interfaceutil.InterfacePramUtil;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.DataInterfaceVarConst;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.DataSetTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.util.AsyncTaskUtil;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JScriptUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.PageUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.treeutil.SumTree;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 数据集合
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/6 14:07:11
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class DataSetServiceImpl extends SuperServiceImpl<DataSetMapper, DataSetEntity> implements DataSetService {
    
    private final DataInterfaceVariateMapper dataInterfaceVariateMapper;
    
    private final DataSetRelationMapper dataSetRelationMapper;
    
    private final DataInterfaceMapper dataInterfaceMapper;
    
    // 获取分页默认数据
    private static PaginationVO getPaginationVO(Map<String, Object> map) {
        PaginationVO page = JsonUtil.getJsonToBean(map, PaginationVO.class);
        if (page == null) {
            page = new PaginationVO();
        }
        if (page.getCurrentPage() == null || page.getCurrentPage() < 1) {
            page.setCurrentPage(1L);
        }
        if (page.getPageSize() == null || page.getPageSize() < 1) {
            page.setPageSize(20L);
        }
        return page;
    }
    
    /**
     * 获取通用结果
     */
    private static void getResCom(Object resData, List<Map<String, Object>> list) {
        if (resData instanceof Map) {
            Map resJson = (Map) resData;
            if (resJson.containsKey(KeyConst.LIST)) {
                addList(list, resJson.get(KeyConst.LIST));
            } else {
                list.add(resJson);
            }
        } else if (resData instanceof List) {
            addList(list, resData);
        }
    }
    
    private static void addList(List<Map<String, Object>> list, Object obj) {
        try {
            List<Object> listMap = (List<Object>) obj;
            if (CollUtil.isNotEmpty(listMap)) {
                listMap.forEach(t -> list.add((Map<String, Object>) t));
            }
        } catch (Exception e) {
            log.debug(e.getMessage());
        }
    }
    
    @Override
    public List<DataSetEntity> getList(DataSetPagination pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public List<DataSetEntity> getList(List<String> ids) {
        return this.baseMapper.getList(ids);
    }
    
    @Override
    public List<DataSetEntity> getList(boolean enabled) {
        return this.baseMapper.getList(enabled);
    }
    
    @Override
    public boolean create(DataSetEntity entity) {
        entity.setId(RandomUtil.uuId());
        entity.setAction(3);
        entity.setCreatorUserId(UserProvider.getUser().getUserId());
        entity.setCreatorTime(DateUtil.getNowDate());
        entity.setLastModifyTime(null);
        entity.setLastModifyUserId(null);
        return this.save(entity);
    }
    
    @Override
    public boolean update(String id, DataSetEntity entity) {
        entity.setId(id);
        return this.updateById(entity);
    }
    
    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<DataInterfaceVariateEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DataInterfaceVariateEntity::getInterfaceId, id);
        dataInterfaceVariateMapper.deleteByIds(dataInterfaceVariateMapper.selectList(wrapper));
        return this.removeById(id);
    }
    
    @Override
    public DataSetEntity getInfo(String id) {
        return this.getById(id);
    }
    
    @Override
    public DataSetEntity getByEnCode(String enCode) {
        return this.baseMapper.getByEnCode(enCode);
    }
    
    @Override
    public boolean isExist(String id, String fullName, String enCode) {
        if (StringUtil.isNotEmpty(enCode) && !enCode.matches("^[a-zA-Z0-9]+$")) {
            throw new DataException(MsgCode.SYS022.get());
        }
        return this.baseMapper.isExist(id, fullName, enCode);
    }
    
    @Override
    public List<TableTreeModel> getFields(DataSetFieldsForm form) {
        List<DataSetEntity> list = this.getList(form.getDataSetList());
        List<TableTreeModel> resList = new ArrayList<>();
        for (DataSetEntity item : list) {
            TableTreeModel model = new TableTreeModel();
            model.setId(item.getEnCode());
            model.setInterfaceId(item.getId());
            model.setLabel(item.getFullName());
            model.setFullName(item.getEnCode() + "(" + item.getFullName() + ")");
            // 数据接口字段列表
            FieldJsonModel fieldJsonModel = JsonUtil.getJsonToBean(item.getFieldJson(), FieldJsonModel.class);
            if (fieldJsonModel != null && CollUtil.isNotEmpty(fieldJsonModel.getFields())) {
                List<SumTree<TableTreeModel>> children = new ArrayList<>();
                for (DataFieldModel field : fieldJsonModel.getFields()) {
                    TableTreeModel child = new TableTreeModel();
                    child.setId(field.getField());
                    String fullName = StringUtil.isEmpty(field.getFieldName()) ? field.getField()
                            : field.getField() + "(" + field.getFieldName() + ")";
                    child.setLabel(field.getFieldName());
                    child.setFullName(fullName);
                    children.add(child);
                    model.setChildren(children);
                }
            }
            resList.add(model);
        }
        return resList;
    }
    
    @Override
    public Map<String, Object> getDataList(DataSetQuery query) {
        Map<String, Object> res = new HashMap<>();
        Map<String, Object> map = query.getMap();
        
        // 数据调用
        List<DataSetRelationEntity> listByObjectId = dataSetRelationMapper.getListByObjectId(query.getId());
        for (DataSetRelationEntity item : listByObjectId) {
            DataSetEntity entity = this.getInfo(item.getInterfaceId());
            if (entity == null || !Objects.equals(entity.getEnabledMark(), 1) || StringUtil.isEmpty(
                    query.getQueryList())) {
                return res;
            }
            List<FieLdsModel> searchVOList = JsonUtil.getJsonToList(query.getQueryList(), FieLdsModel.class);
            List<FieLdsModel> queryList = searchVOList.stream()
                    .filter(t ->
                            (StringUtil.isNotEmpty(t.getField()) && t.getField().startsWith(entity.getEnCode() + "."))
                                    || (StringUtil.isNotEmpty(t.getVModel()) && t.getVModel()
                                    .startsWith(entity.getEnCode() + ".")))
                    .collect(Collectors.toList());
            Map<String, Object> params = new HashMap<>(map);
            if (DataTypeEnum.SQL.getCode().equals(entity.getType())) {
                if (DataSetTypeEnum.PRINT_VER.getCode().equals(query.getType())) {
                    // 打印：调用查询条件，组装
                    DatasetQueryUtil.buildPrintParam(queryList, query.getFormId(), params);
                } else {
                    // 报表：当为sql查询，组装sql参数条件
                    DatasetQueryUtil.buildReportParam(queryList, params);
                }
            }
            
            Object resData = this.callData(entity, params);
            List<Map<String, Object>> newList = new ArrayList<>();
            // 获取通用结果
            getResCom(resData, newList);
            List<Map<String, Object>> resList = new ArrayList<>();
            // api假查询
            if (DataTypeEnum.API.getCode().equals(entity.getType())) {
                for (Map<String, Object> dataMap : newList) {
                    boolean hasExtra;
                    if (DataSetTypeEnum.PRINT_VER.getCode().equals(query.getType())) {
                        hasExtra = DatasetQueryUtil.mapComparPrint(queryList, dataMap, query.getFormId());
                    } else {
                        hasExtra = DatasetQueryUtil.mapCompar(queryList, dataMap);
                    }
                    if (hasExtra) {
                        resList.add(dataMap);
                    }
                }
            } else {
                resList.addAll(newList);
            }
            res.put(entity.getEnCode(), resList);
        }
        return res;
    }
    
    @Override
    public ActionResult<Object> callData(String id, Map<String, Object> map) {
        DataSetEntity entity = this.getInfo(id);
        try {
            if (entity == null) {
                DataInterfaceEntity ditf = dataInterfaceMapper.getInfo(id);
                if (ditf != null) {
                    entity = JsonUtil.getJsonToBean(ditf, DataSetEntity.class);
                }
            }
            if (entity == null || !Objects.equals(entity.getEnabledMark(), 1)) {
                throw new DataException(MsgCode.SYS147.get());
            }
            return ActionResult.success(MsgCode.SYS007.get(), callData(entity, map));
        } catch (Exception e) {
            return ActionResult.fail(e.getMessage());
        }
    }
    
    /**
     * 数据执行调用
     *
     * @param entity 实体信息
     * @param map    参数信息
     */
    @Override
    public Object callData(DataSetEntity entity, Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>(16);
        }
        // 一、参数默认值填入和验证必填
        InterfacePramUtil.checkRequestParams(entity.getParameterJson(), map, Objects.equals(entity.getType(), 2));
        // 执行内容
        try {
            PaginationVO page = getPaginationVO(map);
            DataConfigJsonModel config = JsonUtil.getJsonToBean(entity.getDataConfigJson(), DataConfigJsonModel.class);
            
            //  二、执行返回内容（最终返回格式data里的数据）
            Object res = null;
            if (entity.getType() == 1) {
                // 1-SQL调用
                SqlDateModel sqlData = config.getSqlData();
                if (Objects.equals(sqlData.getSqlType(), 2)) {
                    //配置式
                    res = CallAssembleUtil.callSearchSql(entity, map, page);
                } else {
                    // 普通sql
                    res = CallSqlUtil.callSearchSql(entity, map, page);
                }
            } else if (entity.getType() == 2) {
                // 2-HTTP调用
                Object httpRes = CallHttpUtil.callHttp(entity.getDataConfigJson(), map);
                res = CallHttpUtil.getMappingData(httpRes, entity, page);
                // 异常验证-调用前置变量接口
                Object js = JScriptUtil.callJs(entity.getDataExceptionJson(), res);
                if ((js instanceof Boolean && !BooleanUtil.toBoolean(String.valueOf(js)))) {
                    handlerVariate(config.getApiData());
                    Object httpRes2 = CallHttpUtil.callHttp(entity.getDataConfigJson(), map);
                    res = CallHttpUtil.getMappingData(httpRes2, entity, page);
                }
            } else if (entity.getType() == 3) {
                // 3-静态数据--静态数据当前版本只有list
                res = CallStaticUtil.callStaticData(config.getStaticData());
            }
            // 三、服务出参
            handleVariateOut(entity, res);
            // 四、js处理
            return JScriptUtil.callJs(entity.getDataJsJson(), res);
        } catch (DataException dataE) {
            log.error(dataE.getMessage(), dataE);
            throw new DataException(dataE.getMessage());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new DataException(MsgCode.SYS122.get());
        }
    }
    
    /**
     * 预览时赋值变量(服务出参)
     *
     * @param entity 数据集信息
     * @param res    结果json
     */
    private void handleVariateOut(DataSetEntity entity, Object res) {
        // 如果是鉴权的话，需要赋值value
        if (Objects.equals(entity.getReturnType(), 2) && Objects.equals(entity.getVariateOut(), 1)) {
            List<DataInterfaceVariateEntity> list = dataInterfaceVariateMapper.getList(entity.getId(), null);
            list.forEach(t -> {
                try {
                    if (res instanceof Map) {
                        Map res1 = (Map) res;
                        if (!res1.isEmpty() && res1.containsKey(t.getField())) {
                            Object o = res1.get(t.getField());
                            if (o != null) {
                                t.setValue(o instanceof String ? o.toString() : JsonUtil.getObjectToString(o));
                                dataInterfaceVariateMapper.updateById(t);
                            }
                        }
                    }
                } catch (Exception e) {
                    log.error(e.getMessage());
                }
            });
        }
    }
    
    /**
     * 调用变量接口
     *
     * @param apiDateModel
     */
    public void handlerVariate(ApiDateModel apiDateModel) {
        Set<String> variate = new HashSet<>();
        // 获取请求头参数
        List<HeadModel> header = apiDateModel.getHeader();
        header.forEach(headModel -> {
            if ("2".equals(headModel.getSource())) {
                variate.add(headModel.getDefaultValue().toString());
            }
        });
        // 自定义参数
        List<HeadModel> query = apiDateModel.getQuery();
        query.forEach(headModel -> {
            if ("2".equals(headModel.getSource())) {
                variate.add(headModel.getDefaultValue().toString());
            }
        });
        if (ObjectUtil.equal(apiDateModel.getBodyType(), 1) || ObjectUtil.equal(apiDateModel.getBodyType(), 2)) {
            List<HeadModel> bodyJson = JsonUtil.getJsonToList(apiDateModel.getBody(), HeadModel.class);
            if (bodyJson != null) {
                bodyJson.forEach(headModel -> {
                    if ("2".equals(headModel.getSource())) {
                        variate.add(headModel.getDefaultValue().toString());
                    }
                });
            }
        }
        if (ObjectUtil.equal(apiDateModel.getBodyType(), 3) || ObjectUtil.equal(apiDateModel.getBodyType(), 4)) {
            Pattern compile = Pattern.compile(InterfacePramUtil.REX_VAR_PARAM_FULL);
            Matcher matcher = compile.matcher(apiDateModel.getBody());
            while (matcher.find()) {
                // 得到参数
                String variateName = matcher.group(1);
                DataInterfaceVariateEntity itfVEntity = InterfacePramUtil.getVariateByFullCode(variateName);
                if (itfVEntity != null) {
                    variate.add(itfVEntity.getId());
                }
            }
        }
        
        List<DataInterfaceVariateEntity> variateEntities = dataInterfaceVariateMapper.getListByIds(
                new ArrayList<>(variate));
        List<String> collect = variateEntities.stream()
                .map(DataInterfaceVariateEntity::getInterfaceId)
                .distinct()
                .collect(Collectors.toList());
        List<DataSetEntity> list = this.getList(collect);
        // 调用接口-触发服务出参更新
        list.forEach(t -> {
            try {
                this.callData(t, new HashMap<>());
            } catch (Exception e) {
                log.error(e.getMessage());
            }
        });
    }
    
    @Override
    public ActionResult<Object> actionsList(String id, DataInterfacePage page) {
        DataSetEntity entity = this.getInfo(id);
        if (entity == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        Map<String, Object> paramMap = JsonUtil.entityToMap(page);
        paramMap.put(DataInterfaceVarConst.KEYWORD, page.getKeyword());
        //组装参数
        InterfacePramUtil.paramValue(paramMap);
        //调用数据
        ActionResult<Object> result = this.callData(id, paramMap);
        if (entity.getHasPage() == 1) {
            return result;
        } else {
            PageListVO pageListVO = JsonUtil.getJsonToBean(result.getData(), PageListVO.class);
            List<Map<String, Object>> dataList = pageListVO.getList();
            
            PaginationVO pagination;
            page.setTotal(dataList.size());
            if (StringUtil.isNotEmpty(page.getKeyword()) && StringUtil.isNotEmpty(page.getColumnOptions())) {
                String[] colOptions = page.getColumnOptions().split(",");
                dataList = dataList.stream().filter(t -> {
                    boolean isFit = false;
                    for (String c : colOptions) {
                        if (String.valueOf(t.get(c)).contains(page.getKeyword())) {
                            isFit = true;
                            break;
                        }
                    }
                    return isFit;
                }).collect(Collectors.toList());
            }
            page.setTotal(dataList.size());
            dataList = PageUtil.getListPage((int) page.getCurrentPage(), (int) page.getPageSize(), dataList);
            pagination = JsonUtil.getJsonToBean(page, PaginationVO.class);
            pageListVO.setList(dataList);
            pageListVO.setPagination(pagination);
            return ActionResult.success(pageListVO);
        }
    }
    
    @Override
    public List<Map<String, Object>> infoByIds(String id, DataInterfacePage page) {
        List<Map<String, Object>> list = new ArrayList<>();
        try {
            DataSetEntity info = this.getInfo(id);
            if (info == null || Objects.isNull(page.getIds()) || !(page.getIds() instanceof List)) {
                return Collections.emptyList();
            }
            Map<String, Object> paramMap = JsonUtil.entityToMap(page);
            //组装参数
            InterfacePramUtil.paramValue(paramMap);
            //回显参数-KEY
            paramMap.put(DataInterfaceVarConst.SHOWKEY, page.getPropsValue());
            //调用数据
            List<Object> ids = (List<Object>) page.getIds();
            if (CollUtil.isEmpty(ids)) {
                return Collections.emptyList();
            }
            //真分页调用回显配置
            //构建调用实体--取回显配置
            DataSetEntity entity = new DataSetEntity();
            entity.setType(info.getType());
            entity.setHasPage(0);
            entity.setReturnType(1);
            entity.setDataConfigJson(info.getDataEchoJson());
            entity.setParameterJson(info.getParameterJson());
            entity.setDataJsJson(info.getDataJsJson());
            //回显参数-VALUE
            paramMap.put(DataInterfaceVarConst.SHOWVALUE, ids);
            Object resData = this.callData(entity, paramMap);
            List<Map<String, Object>> newList = new ArrayList<>();
            getResCom(resData, newList);
            for (Object t : ids) {
                list.add(newList.stream()
                        .filter(data -> t.equals(data.get(page.getPropsValue())))
                        .findFirst()
                        .orElse(new HashMap<>()));
            }
        } catch (Exception e) {
            log.debug(e.getMessage());
        }
        return list;
    }
    
    @Override
    public FieldJsonModel getRes(DataSetDesModel form) {
        DataSetEntity info = this.getInfo(form.getId());
        if (info == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        //参数
        Map<String, Object> map = new HashMap<>();
        // 参数默认值填入和验证必填
        InterfacePramUtil.checkRequestParams(form.getParameterJson(), map, Objects.equals(info.getType(), 2));
        // sql
        if (Objects.equals(info.getType(), 1)) {
            FieldJsonModel resListOrMap = FieldJsonModel.getInstance(Objects.equals(form.getReturnType(), 1),
                    Objects.equals(form.getHasPage(), 1));
            DataConfigJsonModel config = JsonUtil.getJsonToBean(form.getDataConfigJson(), DataConfigJsonModel.class);
            SqlDateModel sqlDateModel = config.getSqlData();
            if (Objects.equals(sqlDateModel.getSqlType(), 2)) {
                // 配置式有返回字段
                resListOrMap.setFields(CallAssembleUtil.getFields(sqlDateModel));
            } else {
                // 普通sql
                resListOrMap.setFields(CallSqlUtil.getFields(sqlDateModel, map));
            }
            return resListOrMap;
        }
        // api
        if (Objects.equals(info.getType(), 2)) {
            Object res = CallHttpUtil.callHttp(form.getDataConfigJson(), map);
            return FieldJsonModel.getApiRes(res);
        }
        return new FieldJsonModel();
    }
    
    @Override
    public ActionResult<Object> callDataAll(DataSetAllParam param) {
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put(DataInterfaceVarConst.SHOWALL, param.isShowAll());
        // id列表 id多的话需要分成多次请求
        List<Object> idList = param.getShowValue();
        
        String id = param.getId();
        //真分页调用回显配置
        DataSetEntity info = this.getInfo(id);
        if (info == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        DataSetEntity entity = new DataSetEntity();
        List<Map<String, Object>> result = new CopyOnWriteArrayList<>();
        if (Objects.equals(info.getType(), 3)) {
            // 静态数据直接取全部
            entity = info;
            Object resData = this.callData(entity, paramMap);
            getResCom(resData, result);
        } else {
            entity.setFullName(info.getFullName());
            entity.setEnCode(info.getEnCode());
            entity.setType(info.getType());
            entity.setHasPage(0);
            entity.setFieldJson(info.getFieldJson());
            entity.setDataConfigJson(info.getDataEchoJson());
            entity.setReturnType(1);
            if (param.isShowAll()) {
                Object resData = this.callData(entity, paramMap);
                getResCom(resData, result);
            } else {
                if (CollUtil.isNotEmpty(idList)) {
                    paramMap.put(DataInterfaceVarConst.SHOWKEY, param.getShowKey());
                    // 参数多于1000 的时候分多次请求
                    if (idList.size() > 1000) {
                        List<List<Object>> lists = Lists.partition(idList, 1000);
                        DataSetEntity finalEntity = entity;
                        AsyncTaskUtil.executeBatch(lists, (List<Object> itemList) -> {
                            paramMap.put(DataInterfaceVarConst.SHOWVALUE, itemList);
                            Object resData = this.callData(finalEntity, paramMap);
                            getResCom(resData, result);
                        });
                    } else {
                        paramMap.put(DataInterfaceVarConst.SHOWVALUE, idList);
                        Object resData = this.callData(entity, paramMap);
                        getResCom(resData, result);
                    }
                }
            }
        }
        return ActionResult.success(MsgCode.SYS007.get(), result);
    }
}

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
package com.kingcmaioa.util;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.enmus.ExcelType;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.annotation.KingcmaioaField;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.ModuleEntity;
import com.kingcmaioa.base.entity.VisualdevReleaseEntity;
import com.kingcmaioa.base.model.ColumnDataModel;
import com.kingcmaioa.base.model.online.ExcelImportModel;
import com.kingcmaioa.base.model.online.ImportDataModel;
import com.kingcmaioa.base.model.online.ImportFormCheckUniqueModel;
import com.kingcmaioa.base.service.BillRuleService;
import com.kingcmaioa.base.service.DbLinkService;
import com.kingcmaioa.base.service.ModuleService;
import com.kingcmaioa.base.util.DateTimeFormatConstant;
import com.kingcmaioa.base.util.FormCheckUtils;
import com.kingcmaioa.base.util.FormPublicUtils;
import com.kingcmaioa.base.util.VisualBillUtil;
import com.kingcmaioa.base.util.VisualUtils;
import com.kingcmaioa.base.util.common.DataControlUtils;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.model.query.SuperJsonModel;
import com.kingcmaioa.database.model.query.SuperQueryJsonModel;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.excel.ExcelExportStyler;
import com.kingcmaioa.excel.ExcelHelper;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.model.ExcelModel;
import com.kingcmaioa.model.OnlineDevData;
import com.kingcmaioa.model.QueryAllModel;
import com.kingcmaioa.model.SystemParamModel;
import com.kingcmaioa.model.generater.GenerParamConst;
import com.kingcmaioa.model.generater.GenerViewConst;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.FormDataModel;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.model.visualjson.config.HeaderModel;
import com.kingcmaioa.model.visualjson.config.RuleConfig;
import com.kingcmaioa.onlinedev.model.PaginationModelExport;
import com.kingcmaioa.onlinedev.model.VisualErrInfo;
import com.kingcmaioa.onlinedev.util.OnlineDevListUtils;
import com.kingcmaioa.onlinedev.util.OnlineExcelUtil;
import com.kingcmaioa.onlinedev.util.OnlineProductSqlUtils;
import com.kingcmaioa.onlinedev.util.OnlineSwapDataUtils;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.AuthorizeService;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.context.RequestContext;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import com.kingcmaioa.workflow.service.WorkFlowApi;
import lombok.Cleanup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.dromara.x.file.storage.core.FileInfo;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.stream.Collectors;

import static com.kingcmaioa.util.Constants.ADMIN_KEY;

/**
 * 数据转换(代码生成器用)
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class GeneraterSwapUtil {
    
    public static final String CHILDREN = "children";
    
    public static final String ERRORS_INFO = "errorsInfo";
    
    private final OrganizeService organizeService;
    
    private final PositionService positionService;
    
    private final UserService userService;
    
    private final BillRuleService billRuleService;
    
    private final VisualBillUtil visualBillUtil;
    
    private final DbLinkService linkService;
    
    private final OnlineSwapDataUtils swapDataUtils;
    
    private final OnlineExcelUtil onlineExcelUtil;
    
    private final AuthorizeService authorizeService;
    
    private final ModuleService moduleService;
    
    private final WorkFlowApi workFlowApi;
    
    private final FormCheckUtils formCheckUtils;
    
    private final UserService userApi;
    
    /**
     * 通过副表名取副表数据map
     */
    public static Map<String, Object> getMastTabelData(Object data, String tableName) {
        Map<String, Object> map = JsonUtil.entityToMap(data);
        Map<String, Object> mapRes = new HashMap<>();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            String[] kingcmaioaS = key.split(KingcmaioaConst.SIDE_MARK);
            if (kingcmaioaS.length == 2 && kingcmaioaS[0].contains(tableName)) {
                mapRes.put(kingcmaioaS[1], map.get(key));
            }
        }
        return mapRes;
    }
    
    /**
     * 输入时表单时间字段根据格式转换去尾巴
     */
    public static void swapDatetime(Object form) {
        Field[] declaredFields = form.getClass().getDeclaredFields();
        for (Field f : declaredFields) {
            try {
                //副表处理
                if (f.getType().getName().startsWith("com.kingcmaioa.model")) {
                    if (!f.isAccessible()) {
                        f.setAccessible(true);
                    }
                    Object o = f.get(form);
                    if (o == null) {
                        continue;
                    }
                    swapDatetime(o);
                    f.set(form, o);
                    continue;
                }
                //子表处理
                if (List.class.isAssignableFrom(f.getType())) {
                    Type type = f.getGenericType();
                    if (type instanceof ParameterizedType) {
                        if (!f.isAccessible()) {
                            f.setAccessible(true);
                        }
                        List<?> list = getList(f.get(form));
                        for (Object o : list) {
                            swapDatetime(o);
                        }
                        if (!list.isEmpty()) {
                            f.set(form, list);
                        }
                    }
                    continue;
                }
                //主表处理
                if (f.getAnnotation(KingcmaioaField.class) == null) {
                    continue;
                }
                KingcmaioaField annotation = f.getAnnotation(KingcmaioaField.class);
                if (!"date".equals(annotation.kingcmaioaKey()) || StringUtil.isEmpty(annotation.format())) {
                    continue;
                }
                String format = annotation.format();
                f.setAccessible(true);
                if (f.get(form) != null && Long.parseLong(String.valueOf(f.get(form))) > 0) {
                    Date date = new Date(Long.parseLong(String.valueOf(f.get(form))));
                    long time = FormPublicUtils.getTimeFormat(format, date);
                    f.set(form, String.valueOf(time));
                }
                
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
        }
        
    }
    
    /**
     * 输入时表单时间字段根据格式转换去尾巴
     *
     * @param obj 数据
     */
    public static String swapDatetime(JSONArray fieldsStr, Object obj, Map<String, String> tableRename) {
        List<FieLdsModel> fieLdsModels = JsonUtil.getJsonToList(fieldsStr, FieLdsModel.class);
        Map<String, Object> map = JsonUtil.entityToMap(obj);
        for (Map.Entry<String, String> entry : tableRename.entrySet()) {
            String tabelRealName = entry.getKey();
            String reName = DataControlUtils.initialLowercase(tableRename.get(tabelRealName));
            map.put(tabelRealName + "List", map.get(reName + "List"));
        }
        OnlineSwapDataUtils.swapDatetime(fieLdsModels, map);
        
        for (Map.Entry<String, String> entry : tableRename.entrySet()) {
            String tabelRealName = entry.getKey();
            if (map.get(tabelRealName + "List") != null) {
                String reName = DataControlUtils.initialLowercase(tableRename.get(tabelRealName));
                JSONArray listToJsonArray = JsonUtil.getListToJsonArray((List) map.get(tabelRealName + "List"));
                map.replace(reName + "List", listToJsonArray);
            }
        }
        
        return JsonUtil.getObjectToString(map);
    }
    
    /**
     * 列表分组方法
     *
     * @param groupField 分组字段
     * @param firstField 非分组第一个字段（用于展示分组数据）
     */
    public static List<Map<String, Object>> groupTable(List<Map<String, Object>> realList, String groupField,
            String firstField) {
        Map<String, List<Map<String, Object>>> twoMap = new LinkedHashMap<>(16);
        
        for (Map<String, Object> realMap : realList) {
            String value = String.valueOf(realMap.get(groupField));
            if (realMap.get(groupField) instanceof Double) {
                value = realMap.get(groupField).toString().replaceAll(".0+$", "").replaceAll("[.]$", "");
            }
            boolean isKey = twoMap.get(value) != null;
            if (isKey) {
                List<Map<String, Object>> maps = twoMap.get(value);
                maps.add(realMap);
                twoMap.put(value, maps);
            } else {
                List<Map<String, Object>> childrenList = new ArrayList<>();
                childrenList.add(realMap);
                twoMap.put(value, childrenList);
            }
        }
        
        List<Map<String, Object>> resultList = new ArrayList<>();
        for (Map.Entry<String, List<Map<String, Object>>> entry : twoMap.entrySet()) {
            String key = entry.getKey();
            Map<String, Object> thirdMap = new HashMap<>(16);
            thirdMap.put(firstField, !"null".equals(key) ? key : "");
            thirdMap.put("top", true);
            thirdMap.put("id", RandomUtil.uuId());
            thirdMap.put(CHILDREN, twoMap.get(key));
            resultList.add(thirdMap);
        }
        
        return resultList;
    }
    //#endregion
    //#region +++++++++++++++++++以下流程api+++++++++++++++++++
    
    public static List<Object> getList(Object object) {
        List<Object> resultList = new ArrayList<>();
        if (object != null) {
            try {
                Class<?> clzz = object.getClass();
                //反射调用获取到list的size方法来获取到集合的大小
                Method sizeMethod = clzz.getDeclaredMethod("size");
                if (!sizeMethod.isAccessible()) {
                    sizeMethod.setAccessible(true);
                }
                //集合长度
                int size = (int) sizeMethod.invoke(object);
                //循环遍历获取到数据
                for (int i = 0; i < size; i++) {
                    //反射获取到list的get方法
                    Method getMethod = clzz.getDeclaredMethod("get", int.class);
                    //调用get方法获取数据
                    if (!getMethod.isAccessible()) {
                        getMethod.setAccessible(true);
                    }
                    Object invoke = getMethod.invoke(object, i);
                    resultList.add(invoke);
                }
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
        }
        return resultList;
        
    }
    
    //#region +++++++++++++++++++以下基础方法+++++++++++++++++++
    @DS("")
    public UserEntity getUser(String userId) {
        return userService.getInfo(userId);
    }
    
    /**
     * 生成单据规则
     */
    @DS("")
    public String getBillNumber(String encode, Boolean isCache) throws DataException {
        return billRuleService.getBillNumber(encode, isCache);
    }
    //#endregion
    //#region +++++++++++++++++++以下数据查询或转换+++++++++++++++++++
    
    /**
     * 生成单据规则方法2（表单内单据配置）
     *
     * @param visualId 功能id
     * @param ruleId   规则id
     * @param ruleJson 规则josn
     * @param obj      表单数据（联动用）
     */
    @DS("")
    public String getBillNumber2(String visualId, String ruleId, String ruleJson, Object obj) throws DataException {
        Map<String, Object> dataMap = JsonUtil.entityToMap(obj);
        FieLdsModel fieLdsModel = new FieLdsModel();
        ConfigModel config = new ConfigModel();
        config.setRuleType(2);
        config.setKingcmaioaKey(KingcmaioaKeyConsts.BILLRULE);
        config.setFormId(ruleId);
        RuleConfig ruleConfig = JsonUtil.getJsonToBean(ruleJson, RuleConfig.class);
        config.setRuleConfig(ruleConfig);
        fieLdsModel.setConfig(config);
        Object billNumber = visualBillUtil.getBillNumber(visualId, fieLdsModel, dataMap, null);
        return billNumber.toString();
    }
    
    /**
     * 根据菜单ID获取菜单名称
     */
    @DS("")
    public String getMenuName(String menuId) {
        String name = "";
        if (StringUtil.isNotEmpty(menuId)) {
            ModuleEntity menuInfo = moduleService.getInfo(menuId);
            if (menuInfo != null && StringUtil.isNotEmpty(menuInfo.getFullName())) {
                name = menuInfo.getFullName();
            }
        }
        return name;
    }
    
    /**
     * 获取流程版本列表
     */
    @DS("")
    public List<String> getFlowIds(String templateId) {
        List<String> flowIds = new ArrayList<>();
        if (StringUtil.isNotEmpty(templateId)) {
            flowIds.addAll(workFlowApi.getFlowIdsByTemplateId(templateId));
            if (CollectionUtils.isNotEmpty(flowIds)) {
                return flowIds;
            }
            String templateByVersionId = workFlowApi.getTemplateByVersionId(templateId);
            if (StringUtil.isNotEmpty(templateByVersionId)) {
                flowIds.addAll(workFlowApi.getFlowIdsByTemplateId(templateByVersionId));
            }
        }
        if (CollectionUtils.isEmpty(flowIds)) {
            flowIds.add("noFlowVer");
        }
        return flowIds;
    }
    
    /**
     * 列表补充流程状态
     */
    @DS("")
    public void getFlowStatus(List<Map<String, Object>> realList) {
        try {
            swapDataUtils.getFlowStatus(realList);
        } catch (Exception e) {
            log.error("流程状态异常：{}", e.getMessage(), e);
            throw new DataException(e.getMessage());
        }
    }
    
    /**
     * 删除流程任务
     */
    @DS("")
    public String deleteFlowTask(String flowTaskId) {
        String errMsg = "";
        TaskEntity taskEntity = workFlowApi.getInfoSubmit(flowTaskId, TaskEntity::getId, TaskEntity::getParentId,
                TaskEntity::getFullName, TaskEntity::getStatus);
        if (taskEntity != null) {
            try {
                workFlowApi.delete(taskEntity);
            } catch (Exception e) {
                errMsg = e.getMessage();
            }
        }
        
        return errMsg;
    }
    
    /**
     * 三种搜索条件组合查询
     */
    @DS("")
    public MPJLambdaWrapper getConditionAllTable(QueryAllModel queryAllModel) {
        UserInfo userInfo = UserProvider.getUser();
        try {
            queryAllModel.setSystemCode(RequestContext.getAppCode());
            DbLinkEntity linkEntity =
                    queryAllModel.getDbLink() != null ? getDataSource(queryAllModel.getDbLink()) : null;
            DynamicDataSourceUtil.switchToDataSource(linkEntity);
            @Cleanup Connection connection = ConnUtil.getConnOrDefault(linkEntity);
            queryAllModel.setDbType(connection.getMetaData().getDatabaseProductName().trim());
        } catch (Exception e) {
            log.info(e.getMessage());
        } finally {
            DynamicDataSourceUtil.clearSwitchDataSource();
        }
        
        MPJLambdaWrapper wrapper = queryAllModel.getWrapper();
        List<List<SuperJsonModel>> superList = new ArrayList<>();
        
        //高级查询
        String superQuery = queryAllModel.getSuperJson();
        if (StringUtil.isNotEmpty(superQuery)) {
            List<SuperJsonModel> list = new ArrayList<>();
            SuperJsonModel jsonToBean = JsonUtil.getJsonToBean(queryAllModel.getSuperJson(), SuperJsonModel.class);
            list.add(jsonToBean);
            superList.add(list);
        }
        //数据过滤
        String ruleQuery = queryAllModel.getRuleJson();
        if (StringUtil.isNotEmpty(ruleQuery)) {
            List<SuperJsonModel> list = new ArrayList<>();
            SuperJsonModel jsonToBean = JsonUtil.getJsonToBean(queryAllModel.getRuleJson(), SuperJsonModel.class);
            list.add(jsonToBean);
            superList.add(list);
        }
        //数据权限  不为空有开启权限（存在多权限--权限方案之间用or，和其他条件之间用and）
        if (queryAllModel.getModuleId() != null && Boolean.FALSE.equals(userInfo.getIsAdministrator())) {
            List<SuperJsonModel> authorizeListAll = authorizeService.getConditionSql(queryAllModel.getModuleId(),
                    queryAllModel.getSystemCode());
            if (CollectionUtils.isNotEmpty(authorizeListAll)) {
                superList.add(authorizeListAll);
            } else {
                return null;
            }
        }
        
        //系统参数替换
        List<String> json = superList.stream()
                .flatMap(List::stream)
                .map(SuperJsonModel::toString)
                .collect(Collectors.toList());
        Map<String, String> systemFieldValue = userApi.getSystemFieldValue(new SystemParamModel(json));
        for (List<SuperJsonModel> superJsonModels : superList) {
            for (SuperJsonModel superJsonModel : superJsonModels) {
                for (SuperQueryJsonModel superQueryJsonModel : superJsonModel.getConditionList()) {
                    for (FieLdsModel fieLdsModel : superQueryJsonModel.getGroups()) {
                        OnlineProductSqlUtils.replaceSystemParam(systemFieldValue, fieLdsModel);
                    }
                }
            }
        }
        QueryUtil queryUtil = new QueryUtil();
        queryAllModel.setQueryList(superList);
        queryUtil.queryList(queryAllModel);
        return wrapper;
    }
    
    /**
     * 编辑form数据转换
     */
    public Map<String, Object> swapDataForm(Map<String, Object> dataMap, GenerParamConst paramConst) {
        List<FieLdsModel> fieLdsModels = JsonUtil.getJsonToList(paramConst.getFields(), FieLdsModel.class);
        List<FieLdsModel> fields = new ArrayList<>();
        VisualUtils.recursionFields(fieLdsModels, fields);
        //是流程添加流程相关字段
        swapDataUtils.getFLowFields(dataMap);
        //数据转换
        return this.swapDataForm(dataMap, fields, paramConst.getTableFieldKey(), paramConst.getTableRenames());
    }
    
    private Map<String, Object> swapDataForm(Map<String, Object> dataMap, List<FieLdsModel> fields,
            Map<String, String> tableField, Map<String, String> tableRename) {
        if (dataMap == null || dataMap.isEmpty()) {
            return new HashMap<>();
        }
        for (FieLdsModel item : fields) {
            String kingcmaioaKey = item.getConfig().getKingcmaioaKey();
            String vModel = item.getVModel();
            boolean isMultiple = Boolean.TRUE.equals(item.getMultiple());
            
            //获取原字段数据
            FormPublicUtils.relationGetKingcmaioaId(dataMap, kingcmaioaKey, dataMap.get(vModel), vModel);
            
            List<String> systemConditions = new ArrayList<>();
            systemConditions.add(KingcmaioaKeyConsts.CURRORGANIZE);
            systemConditions.add(KingcmaioaKeyConsts.CURRDEPT);
            systemConditions.add(KingcmaioaKeyConsts.CURRPOSITION);
            //多选二维数组
            List<String> multTow = new ArrayList<>();
            multTow.add(KingcmaioaKeyConsts.CASCADER);
            multTow.add(KingcmaioaKeyConsts.ADDRESS);
            //一维维数组
            List<String> multOne = new ArrayList<>();
            multOne.add(KingcmaioaKeyConsts.CHECKBOX);
            List<String> nullIsList = new ArrayList<>();
            nullIsList.add(KingcmaioaKeyConsts.UPLOADFZ);
            nullIsList.add(KingcmaioaKeyConsts.UPLOADIMG);
            if (Objects.nonNull(dataMap.get(vModel))) {
                if (multTow.contains(kingcmaioaKey) && isMultiple) {
                    //二维数据转换
                    dataMap.replace(vModel, JSON.parseArray(dataMap.get(vModel).toString(), List.class));
                } else if (multTow.contains(kingcmaioaKey) || isMultiple || multOne.contains(kingcmaioaKey)) {
                    //一维数据转换
                    dataMap.replace(vModel, JSON.parseArray(dataMap.get(vModel).toString(), String.class));
                }
            } else if (!KingcmaioaKeyConsts.CHILD_TABLE.equals(kingcmaioaKey)) {
                if (systemConditions.contains(kingcmaioaKey)) {
                    dataMap.put(vModel, " ");
                }
                if (nullIsList.contains(kingcmaioaKey)) {
                    dataMap.put(vModel, Collections.emptyList());
                }
                continue;
            }
            switch (kingcmaioaKey) {
                case KingcmaioaKeyConsts.RATE:
                case KingcmaioaKeyConsts.SLIDER:
                    BigDecimal value = new BigDecimal(0);
                    if (dataMap.get(vModel) != null) {
                        value = new BigDecimal(dataMap.get(vModel).toString());
                    }
                    dataMap.put(vModel, value);
                    break;
                case KingcmaioaKeyConsts.SWITCH:
                    dataMap.put(vModel,
                            dataMap.get(vModel) != null ? Integer.parseInt(String.valueOf(dataMap.get(vModel))) : null);
                    break;
                case KingcmaioaKeyConsts.DATE:
                case KingcmaioaKeyConsts.DATE_CALCULATE:
                    Long dateTime = DateTimeFormatConstant.getDateObjToLong(dataMap.get(vModel));
                    dataMap.put(vModel, dateTime != null ? dateTime : dataMap.get(vModel));
                    break;
                //编辑是的系统控件转换
                case KingcmaioaKeyConsts.CURRORGANIZE:
                case KingcmaioaKeyConsts.CURRDEPT:
                    String orgName = organizeService.getNameByIdStr(String.valueOf(dataMap.get(vModel)));
                    dataMap.put(vModel, StringUtil.isNotEmpty(orgName) ? orgName : " ");
                    break;
                case KingcmaioaKeyConsts.CREATEUSER:
                case KingcmaioaKeyConsts.MODIFYUSER:
                    UserEntity userEntity = userService.getInfo(String.valueOf(dataMap.get(vModel)));
                    String s = userEntity.getAccount().equalsIgnoreCase(ADMIN_KEY) ? "管理员/" + ADMIN_KEY
                            : userEntity.getRealName() + "/" + userEntity.getAccount();
                    dataMap.put(vModel, s);
                    break;
                case KingcmaioaKeyConsts.CURRPOSITION:
                    String posName = positionService.getNameByIdStr(String.valueOf(dataMap.get(vModel)));
                    dataMap.put(vModel, StringUtil.isNotEmpty(posName) ? posName : " ");
                    break;
                case KingcmaioaKeyConsts.CREATETIME:
                case KingcmaioaKeyConsts.MODIFYTIME:
                    try {
                        if (ObjectUtil.isNotEmpty(dataMap.get(vModel))) {
                            long dateLong = Long.parseLong(String.valueOf(dataMap.get(vModel)));
                            String dateStr = DateUtil.dateFormat(new Date(dateLong));
                            dataMap.put(vModel, dateStr);
                        }
                    } catch (Exception e) {
                        log.error("时间转换异常：{}", e.getMessage());
                    }
                    break;
                case KingcmaioaKeyConsts.UPLOADFZ:
                case KingcmaioaKeyConsts.UPLOADIMG:
                    //数据传递-乱塞有bug强行置空
                    if (ObjectUtil.isNotEmpty(dataMap.get(vModel))) {
                        List<Map<String, Object>> fileList = new ArrayList<>();
                        try {
                            fileList = JsonUtil.getJsonToListMap(dataMap.get(vModel).toString());
                        } catch (Exception e) {
                            log.error(e.getMessage(), e);
                        }
                        dataMap.put(vModel, fileList);
                    }
                    break;
                case KingcmaioaKeyConsts.CHILD_TABLE:
                    List<FieLdsModel> childrens = item.getConfig().getChildren();
                    String childTableRename = "";
                    try {
                        childTableRename = tableRename.get(tableField.get(vModel));
                    } catch (Exception e) {
                        log.info(e.getMessage());
                    }
                    String model = vModel;
                    if (StringUtil.isNotEmpty(childTableRename)) {
                        vModel = childTableRename + "List";
                    }
                    vModel = DataControlUtils.initialLowercase(vModel);
                    List<Map<String, Object>> childList = (List<Map<String, Object>>) dataMap.get(model);
                    if (CollectionUtils.isEmpty(childList)) {
                        break;
                    }
                    childList.replaceAll(map -> this.swapDataForm(map, childrens, tableField, tableRename));
                    dataMap.put(vModel, childList);
                    dataMap.put(model, childList);
                    break;
                default:
                    dataMap.put(vModel, dataMap.get(vModel));
                    break;
            }
        }
        return dataMap;
    }
    
    /**
     * 详情Detail数据转换
     */
    public Map<String, Object> swapDataDetail(Map<String, Object> map, JSONArray filedArray, String moduleId) {
        List<FieLdsModel> fieLdsModels = JsonUtil.getJsonToList(filedArray, FieLdsModel.class);
        List<FieLdsModel> fields = new ArrayList<>();
        VisualUtils.recursionFields(fieLdsModels, fields);
        //数据转换
        if (map != null) {
            Map<String, Object> finalMap = map;
            List<Map<String, Object>> realList = new ArrayList<>();
            realList.add(finalMap);
            realList = swapDataUtils.getSwapInfo(realList, fields, moduleId);
            map = realList.get(0);
        }
        return map;
    }
    
    /**
     * List数据转换
     */
    public List<Map<String, Object>> swapDataList(List<Map<String, Object>> realList, GenerParamConst paramConst,
            String moduleId, boolean inlineEdit) {
        
        List<FieLdsModel> fieLdsModels = JsonUtil.getJsonToList(paramConst.getFields(), FieLdsModel.class);
        List<FieLdsModel> fields = new ArrayList<>();
        VisualUtils.recursionFields(fieLdsModels, fields);
        //树形-添加父级字段+_id
        if (OnlineDevData.COLUMNTYPE_FIVE.equals(paramConst.getColumnType())) {
            realList.forEach(item -> item.put(paramConst.getColumnParentField() + "_id",
                    item.get(paramConst.getColumnParentField())));
        }
        //数据转换
        realList = swapDataUtils.getSwapList(realList, fields, moduleId, inlineEdit);
        return realList;
    }
    
    /**
     * List数据转树形和分组
     */
    public List<Map<String, Object>> swapDataList(List<Map<String, Object>> realList, String columnDataStr,
            String subField) {
        ColumnDataModel columnDataModel = JsonUtil.getJsonToBean(columnDataStr, ColumnDataModel.class);
        //判断数据是否分组
        if (OnlineDevData.COLUMNTYPE_THREE.equals(columnDataModel.getType())) {
            realList = OnlineDevListUtils.groupData(realList, columnDataModel);
        }
        //树形列表
        if (OnlineDevData.COLUMNTYPE_FIVE.equals(columnDataModel.getType())) {
            columnDataModel.setSubField(subField);
            realList = OnlineDevListUtils.treeListData(realList, columnDataModel);
        }
        return realList;
    }
    //#endregion
    //#region +++++++++++++++++++以下导入导出+++++++++++++++++++
    
    /**
     * 树形列表转换
     */
    public List<Map<String, Object>> treeTable(List<Map<String, Object>> realList, String parentField,
            String subField) {
        ColumnDataModel columnDataModel = new ColumnDataModel();
        columnDataModel.setSubField(subField);
        columnDataModel.setParentField(parentField);
        realList = OnlineDevListUtils.treeListData(realList, columnDataModel);
        return realList;
    }
    
    /**
     * 导入数据
     */
    public ExcelImportModel importData(GenerParamConst paramConst, List<Map<String, Object>> dataList,
            ImportFormCheckUniqueModel uniqueModel) throws WorkFlowException {
        FormDataModel formDataModel = new FormDataModel();
        formDataModel.setBusinessKeyList(new String[] {});
        formDataModel.setBusinessKeyTip("");
        ExcelImportModel importModel = new ExcelImportModel();
        Map<String, Object> localCache = onlineExcelUtil.getlocalCache();
        List<Map<String, Object>> failResult = new ArrayList<>();
        List<FieLdsModel> fieLdsModels = JsonUtil.getJsonToList(paramConst.getFields(), FieLdsModel.class);
        List<FieLdsModel> fields = new ArrayList<>();
        VisualUtils.recursionFields(fieLdsModels, fields);
        uniqueModel.setMain(true);
        uniqueModel.setTableModelList(JsonUtil.getJsonToList(paramConst.getTableList(), TableModel.class));
        DbLinkEntity linkEntity = linkService.getInfo(uniqueModel.getDbLinkId());
        uniqueModel.setLinkEntity(linkEntity);
        
        //流程表单导入，传流程小id查询，查询各个版本flowIds用于过滤数据
        String mainFlowID = null;
        if (StringUtil.isNotEmpty(uniqueModel.getFlowId())) {
            List<TemplateJsonEntity> flowVersionIds = workFlowApi.getFlowIdsByTemplate(uniqueModel.getFlowId());
            uniqueModel.setFlowId(uniqueModel.getFlowId());
            uniqueModel.setFlowIdList(
                    flowVersionIds.stream().map(TemplateJsonEntity::getId).distinct().collect(Collectors.toList()));
            mainFlowID = flowVersionIds.stream()
                    .filter(t -> Objects.equals(t.getState(), 1))
                    .findFirst()
                    .orElse(new TemplateJsonEntity())
                    .getId();
        }
        try {
            for (Map<String, Object> data : dataList) {
                //导入时默认第一个流程
                data.put(FlowFormConstant.FLOWID, mainFlowID);
                data.put(TableFeildsEnum.FLOWID.getField(), mainFlowID);
                Map<String, Object> resultMap = new HashMap<>(data);
                StringJoiner errInfo = new StringJoiner(",");
                Map<String, Object> errorMap = new HashMap<>(data);
                
                List<String> errList = onlineExcelUtil.checkExcelData(fields, data, localCache, resultMap, errorMap,
                        uniqueModel);
                //业务主键判断--导入新增或者跟新
                VisualErrInfo visualErrInfo;
                try {
                    DynamicDataSourceUtil.switchToDataSource(linkEntity);
                    visualErrInfo = formCheckUtils.checkBusinessKey(fields, resultMap, uniqueModel.getTableModelList(),
                            formDataModel, null);
                } finally {
                    DynamicDataSourceUtil.clearSwitchDataSource();
                }
                
                if (uniqueModel.isUpdate()) {
                    if (ObjectUtil.isNotEmpty(visualErrInfo) && StringUtil.isNotEmpty(visualErrInfo.getId())) {
                        uniqueModel.setId(visualErrInfo.getId());
                        //判断流程是否已发起
                        if (StringUtil.isNotEmpty(visualErrInfo.getFlowTaskId())) {
                            String finalTaskId = visualErrInfo.getFlowTaskId();
                            List<String> flowIdList = new ArrayList<>();
                            flowIdList.add(finalTaskId);
                            List<TaskEntity> tasks = workFlowApi.getInfosSubmit(flowIdList.toArray(new String[] {}),
                                    TaskEntity::getStatus, TaskEntity::getId);
                            if (!tasks.isEmpty()) {
                                boolean errorMsg = tasks.stream().noneMatch(t -> Objects.equals(t.getStatus(), 0));
                                String msg = "已发起流程，导入失败";
                                if (errorMsg) {
                                    errorMap.put(ERRORS_INFO, msg);
                                    failResult.add(errorMap);
                                    continue;
                                }
                            }
                        }
                    } else {
                        String excelHas = formCheckUtils.checkBusinessKeyExcel(formDataModel, resultMap, uniqueModel);
                        if (StringUtil.isNotEmpty(excelHas)) {
                            continue;
                        }
                    }
                } else {
                    if (ObjectUtil.isNotEmpty(visualErrInfo) && StringUtil.isNotEmpty(visualErrInfo.getErrMsg())) {
                        errorMap.put(ERRORS_INFO, visualErrInfo.getErrMsg());
                        failResult.add(errorMap);
                        continue;
                    }
                    String excelHas = formCheckUtils.checkBusinessKeyExcel(formDataModel, resultMap, uniqueModel);
                    if (StringUtil.isNotEmpty(excelHas)) {
                        errorMap.put(ERRORS_INFO, excelHas);
                        failResult.add(errorMap);
                        continue;
                    }
                }
                onlineExcelUtil.checkUnique(fields, data, errList, uniqueModel);
                
                errList.stream().forEach(t -> {
                    if (StringUtil.isNotEmpty(t)) {
                        errInfo.add(t);
                    }
                });
                if (errInfo.length() > 0) {
                    errorMap.put(ERRORS_INFO, errInfo.toString());
                    failResult.add(errorMap);
                } else {
                    List<ImportDataModel> importDataModel = uniqueModel.getImportDataModel();
                    ImportDataModel model = new ImportDataModel();
                    model.setId(uniqueModel.getId());
                    Map<String, Object> tableMap = new HashMap<>(16);
                    for (Object key : resultMap.keySet().toArray()) {
                        if (paramConst.getTableFieldKey().get(key) != null) {
                            tableMap.put(key.toString(), resultMap.get(key));
                            tableMap.put(paramConst.getTableFieldKey().get(key) + "List", resultMap.remove(key));
                        }
                    }
                    resultMap.putAll(tableMap);
                    model.setResultData(resultMap);
                    importDataModel.add(model);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new WorkFlowException("导入异常！");
        }
        importModel.setFnum(failResult.size());
        importModel.setSnum(dataList.size() - failResult.size());
        importModel.setResultType(!failResult.isEmpty() ? 1 : 0);
        importModel.setFailResult(failResult);
        return importModel;
    }
    
    /**
     * 根据表单获取所有字段
     */
    @DS("")
    public ExcelModel getExcelParams(String fieldStr, List<String> selectKey) {
        FormDataModel formJson = new FormDataModel();
        formJson.setFields(fieldStr);
        return swapDataUtils.getDefaultValue(JsonUtil.getObjectToString(formJson), selectKey);
    }
    
    /**
     * 导出Excel
     */
    @DS("")
    public DownloadVO creatModelExcel(List<ExcelExportEntity> entitys, List<Map<String, Object>> list, String[] keys,
            String menuId, String moduleId, GenerParamConst generParamConst, boolean inlineEdit) throws IOException {
        //数据转换
        list = this.swapDataList(list, generParamConst, moduleId, inlineEdit);
        
        String menuFullName = this.getMenuName(menuId);
        DownloadVO vo = DownloadVO.builder().build();
        ExportParams exportParams = new ExportParams(null, "表单信息");
        exportParams.setType(ExcelType.XSSF);
        try {
            if (!entitys.isEmpty()) {
                if (list.isEmpty()) {
                    list.add(new HashMap<>());
                }
                //去除空数据
                List<Map<String, Object>> dataList = new ArrayList<>();
                for (Map<String, Object> map : list) {
                    int i = 0;
                    for (String key : keys) {
                        //子表
                        if (key.toLowerCase().startsWith("tablefield")) {
                            String tableField = key.substring(0, key.indexOf("-"));
                            String field = key.substring(key.indexOf("-") + 1);
                            Object o = map.get(tableField);
                            if (o != null) {
                                List<Map<String, Object>> childList = (List<Map<String, Object>>) o;
                                for (Map<String, Object> childMap : childList) {
                                    if (childMap.get(field) != null) {
                                        i++;
                                    }
                                }
                            }
                        } else {
                            Object o = map.get(key);
                            if (o != null) {
                                i++;
                            }
                        }
                    }
                    if (i > 0) {
                        dataList.add(map);
                    }
                }
                List<ExcelExportEntity> mergerEntitys = new ArrayList<>(entitys);
                List<Map<String, Object>> mergerList = new ArrayList<>(dataList);
                //复杂表头-表头和数据处理
                List<HeaderModel> complexHeaderList = JsonUtil.getJsonToList(generParamConst.getComplexHeaderList(),
                        HeaderModel.class);
                if (!Objects.equals(generParamConst.getColumnType(), 3) && !Objects.equals(
                        generParamConst.getColumnType(), 5)) {
                    entitys = VisualUtils.complexHeaderHandel(entitys, complexHeaderList,
                            Objects.equals(generParamConst.getColumnType(), 4));
                    dataList = VisualUtils.complexHeaderDataHandel(dataList, complexHeaderList,
                            Objects.equals(generParamConst.getColumnType(), 4));
                }
                
                exportParams.setStyle(ExcelExportStyler.class);
                @Cleanup Workbook workbook = ExcelExportUtil.exportExcel(exportParams, entitys, dataList);
                VisualUtils.mergerVertical(workbook, mergerEntitys, mergerList);
                ExcelModel excelModel = this.getExcelParams(generParamConst.getFields().toJSONString(),
                        Arrays.asList(keys));
                ExcelHelper helper = new ExcelHelper();
                helper.init(workbook, exportParams, entitys, excelModel);
                helper.doPreHandle();
                helper.doPostHandle();
                
                String fileName = menuFullName + "_" + DateUtil.dateNow("yyyyMMddHHmmss") + ".xls";
                MultipartFile multipartFile = ExcelUtil.workbookToCommonsMultipartFile(workbook, fileName);
                FileInfo fileInfo = FileUploadUtils.uploadFile(new FileParameter(FileTypeConstant.TEMPORARY, fileName),
                        multipartFile);
                vo.setName(fileInfo.getFilename());
                vo.setUrl(
                        UploaderUtil.uploaderFile(fileInfo.getFilename() + "#" + FileTypeConstant.TEMPORARY) + "&name="
                                + fileName);
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        
        return vo;
    }
    
    /**
     * 获取数据连接
     */
    public DbLinkEntity getDataSource(String dbLink) {
        QueryWrapper<DbLinkEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DbLinkEntity::getFullName, dbLink);
        return linkService.getOne(queryWrapper);
    }
    //#endregion
    //#region +++++++++++++++++++以下视图接口+++++++++++++++++++
    
    /**
     * 视图代码生成数据接口调用在线开发
     *
     * @param hasPage 是否分页
     * @param viewKey 视图主键
     */
    @DS("")
    public PageListVO<Map<String, Object>> getInterfaceData(Object pagination, GenerViewConst paramConst,
            Boolean hasPage, String viewKey) {
        boolean isPc = "pc".equals(ServletUtil.getHeader("kingcmaioa-origin"));
        VisualdevReleaseEntity visualdevEntity = new VisualdevReleaseEntity();
        visualdevEntity.setInterfaceId(paramConst.getInterfaceId());
        visualdevEntity.setInterfaceParam(paramConst.getInterfaceParam().toJSONString());
        ColumnDataModel columnDataModel = new ColumnDataModel();
        columnDataModel.setType(paramConst.getColumnType());
        columnDataModel.setHasPage(hasPage);
        columnDataModel.setViewKey(viewKey);
        if (isPc) {
            columnDataModel.setSearchList(paramConst.getSearchList().toString());
        } else {
            columnDataModel.setSearchList(paramConst.getSearchListApp().toString());
        }
        PaginationModelExport jsonToBean = JsonUtil.getJsonToBean(pagination, PaginationModelExport.class);
        jsonToBean.setQueryJson(JsonUtil.getObjectToString(pagination));
        List<Map<String, Object>> interfaceData = swapDataUtils.getInterfaceData(visualdevEntity, jsonToBean,
                columnDataModel);
        if (isPc && columnDataModel.getType() == 3) {
            //分组数据转换
            interfaceData = groupTable(interfaceData, paramConst.getGroupField(), paramConst.getFirstField());
        }
        //返回对象
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(interfaceData);
        PaginationVO page = JsonUtil.getJsonToBean(jsonToBean, PaginationVO.class);
        vo.setPagination(page);
        return vo;
    }
    
    @DS("")
    public DownloadVO exportInterfaceData(Object pagination, GenerViewConst paramConst, Boolean hasPage,
            String viewKey) {
        boolean isPc = "pc".equals(ServletUtil.getHeader("kingcmaioa-origin"));
        VisualdevReleaseEntity visualdevEntity = new VisualdevReleaseEntity();
        visualdevEntity.setInterfaceId(paramConst.getInterfaceId());
        visualdevEntity.setInterfaceParam(paramConst.getInterfaceParam().toJSONString());
        ColumnDataModel columnDataModel = new ColumnDataModel();
        columnDataModel.setType(paramConst.getColumnType());
        columnDataModel.setHasPage(hasPage);
        columnDataModel.setViewKey(viewKey);
        columnDataModel.setComplexHeaderList(
                JsonUtil.getJsonToList(paramConst.getComplexHeaderList().toString(), HeaderModel.class));
        if (isPc) {
            columnDataModel.setSearchList(paramConst.getSearchList().toString());
            columnDataModel.setColumnList(paramConst.getColumnData().toString());
        } else {
            columnDataModel.setSearchList(paramConst.getSearchListApp().toString());
            columnDataModel.setColumnList(paramConst.getColumnDataApp().toString());
        }
        PaginationModelExport jsonToBean = JsonUtil.getJsonToBean(pagination, PaginationModelExport.class);
        jsonToBean.setQueryJson(JsonUtil.getObjectToString(pagination));
        List<Map<String, Object>> realList = swapDataUtils.getInterfaceData(visualdevEntity, jsonToBean,
                columnDataModel);
        
        ModuleEntity menuInfo = moduleService.getInfo(jsonToBean.getMenuId());
        String[] keys = jsonToBean.getSelectKey();
        List<Object> selectIds = Arrays.asList(jsonToBean.getSelectIds());
        realList = "2".equals(jsonToBean.getDataType()) ? realList.stream()
                                                          .filter(t -> selectIds.contains(
                                                                  t.get(columnDataModel.getViewKey())))
                                                          .collect(Collectors.toList()) : realList;
        return VisualUtils.createModelExcelApiData(JsonUtil.getObjectToString(columnDataModel), realList,
                Arrays.asList(keys), "表单信息", menuInfo.getFullName(), new ExcelModel());
    }
    //#endregion
}

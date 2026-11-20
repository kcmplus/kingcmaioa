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
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.map.CaseInsensitiveMap;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.github.pagehelper.page.PageMethod;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.entity.VisualdevReleaseEntity;
import com.kingcmaioa.base.mapper.FlowFormDataMapper;
import com.kingcmaioa.base.model.ColumnDataModel;
import com.kingcmaioa.base.model.RelationParam;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.service.DbLinkService;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.util.DateTimeFormatConstant;
import com.kingcmaioa.base.util.FlowFormDataUtil;
import com.kingcmaioa.base.util.FormInfoUtils;
import com.kingcmaioa.base.util.FormPublicUtils;
import com.kingcmaioa.base.util.VisualUtils;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.model.query.SuperJsonModel;
import com.kingcmaioa.database.model.query.SuperQueryJsonModel;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.emnus.SearchMethodEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ExcelColumnAttr;
import com.kingcmaioa.model.ExcelModel;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.FormCloumnUtil;
import com.kingcmaioa.model.visualjson.FormDataModel;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import com.kingcmaioa.model.visualjson.analysis.RecursionForm;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.model.visualjson.props.PropsModel;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import com.kingcmaioa.onlinedev.model.enums.MultipleControlEnum;
import com.kingcmaioa.onlinedev.model.enums.OnlineDataTypeEnum;
import com.kingcmaioa.onlinedev.model.online.VisualColumnSearchVO;
import com.kingcmaioa.permission.model.authorize.OnlineDynamicSqlModel;
import com.kingcmaioa.support.VtSafeMap;
import com.kingcmaioa.util.AsyncTaskUtil;
import com.kingcmaioa.util.FlowFormConstant;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TableFeildsEnum;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.XSSEscape;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.Cleanup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.SortSpecification;
import org.mybatis.dynamic.sql.SqlBuilder;
import org.mybatis.dynamic.sql.SqlColumn;
import org.mybatis.dynamic.sql.SqlTable;
import org.mybatis.dynamic.sql.render.RenderingStrategies;
import org.mybatis.dynamic.sql.select.QueryExpressionDSL;
import org.mybatis.dynamic.sql.select.SelectModel;
import org.mybatis.dynamic.sql.select.join.EqualTo;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * 数据解析
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/7/18
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OnlineSwapDataUtils {
    
    // 缓存超时时间
    public static final long DEFAULT_CACHE_TIME = 300L;
    
    public static final String FORMAT_3 = "%s-%s-%s";
    
    public static final String FORMAT_4 = "%s-%s-%s-%s";
    
    public static final String FORMAT_6 = "%s-%s-%s-%s-%s-%s";
    
    //缓存系统权限数据, 组织、岗位、分组、角色、用户
    public static final boolean NEEDCACHE_SYS = true;
    
    //缓存远端数据, 静态、字典、接口、弹窗选择
    public static final boolean NEEDCACHE_REMOTE = true;
    
    //存储数组json字段
    public static final List<String> ARR_KINGCMAIOA_KEY = Collections.unmodifiableList(
            Arrays.asList(KingcmaioaKeyConsts.UPLOADFZ, KingcmaioaKeyConsts.UPLOADIMG));
    
    private final DictionaryDataService dictionaryDataApi;
    
    private final DataSetService dataSetApi;
    
    private final FlowFormDataMapper flowFormDataMapper;
    
    private final FlowFormDataUtil flowDataUtil;
    
    private final OnlineExecutor executor;
    
    private final DbLinkService dblinkService;
    
    private final OnlineSwapItfUtil onlineSwapItfUtil;
    
    //图片和文件字段数据处理
    private static void uploadData(Map<String, Object> dataMap, String swapVModel, String vModel) {
        List<Map<String, Object>> fileList = new ArrayList<>();
        try {
            fileList = (List) dataMap.get(swapVModel);
        } catch (Exception e) {
            try {
                fileList = JsonUtil.getJsonToListMap(String.valueOf(dataMap.get(swapVModel)));
            } catch (Exception exception) {
                log.debug(exception.getMessage(), exception);
            }
            log.debug(e.getMessage(), e);
        }
        dataMap.put(vModel, fileList);
    }
    
    private static void getTreeName(Map<String, Object> dataMap, String swapVModel, Map<String, Object> posMap,
            String vModel) {
        String posIds = String.valueOf(dataMap.get(swapVModel));
        StringJoiner posName = new StringJoiner(",");
        List<String> posList = new ArrayList<>();
        try {
            posList = JsonUtil.getJsonToList(posIds, String.class);
        } catch (Exception e) {
            posList.add(posIds);
        }
        if (!posList.isEmpty()) {
            for (String t : posList) {
                if (posMap.get(t) != null) {
                    posName.add(posMap.get(t).toString());
                }
            }
        }
        if (posName.length() > 0) {
            dataMap.put(vModel, posName.toString());
        } else {
            dataMap.put(vModel, " ");
        }
    }
    
    /**
     * 级联递归
     */
    public static void treeToList(String value, String label, String children, JSONArray data,
            List<Map<String, Object>> result) {
        for (int i = 0; i < data.size(); i++) {
            JSONObject ob = data.getJSONObject(i);
            Map<String, Object> tree = new HashMap<>(16);
            tree.put(value, String.valueOf(ob.get(value)));
            tree.put(label, String.valueOf(ob.get(label)));
            result.add(tree);
            if (ob.get(children) != null) {
                JSONArray childArray = ob.getJSONArray(children);
                treeToList(value, label, children, childArray, result);
            }
        }
    }
    
    /**
     * 递归查询
     */
    public static void getOptions(String label, String value, String children, JSONArray data,
            List<Map<String, Object>> options) {
        for (int i = 0; i < data.size(); i++) {
            JSONObject ob = data.getJSONObject(i);
            Map<String, Object> tree = new HashMap<>(16);
            tree.put(value, String.valueOf(ob.get(value)));
            tree.put(label, String.valueOf(ob.get(label)));
            options.add(tree);
            if (ob.get(children) != null) {
                JSONArray childrenArray = ob.getJSONArray(children);
                getOptions(label, value, children, childrenArray, options);
            }
        }
    }
    
    /**
     * 生成关联属性（弹窗选择属性,关联表单属性）
     */
    private static void getDataAttr(List<FieLdsModel> fieLdsModelList, Map<String, Object> dataMap,
            Map<String, Map<String, Object>> dataDetailMap) {
        for (FieLdsModel fieLdsModel : fieLdsModelList) {
            if (ObjectUtil.isEmpty(fieLdsModel)) {
                continue;
            }
            ConfigModel config = fieLdsModel.getConfig();
            String kingcmaioaKey = config.getKingcmaioaKey();
            if (kingcmaioaKey.equals(KingcmaioaKeyConsts.RELATIONFORM_ATTR) || kingcmaioaKey.equals(KingcmaioaKeyConsts.POPUPSELECT_ATTR)) {
                //0展示数据 ? 1存储数据
                boolean isShow = fieLdsModel.getIsStorage() == 0;
                if (isShow) {
                    String relationField = fieLdsModel.getRelationField();
                    if (relationField.contains(KeyConst.KINGCMAIOA_TABLE)) {
                        relationField = relationField.split(KeyConst.KINGCMAIOA_TABLE)[0];
                    }
                    String showField = fieLdsModel.getShowField();
                    Map<String, Object> formDataMap = dataDetailMap.get(relationField);
                    if (formDataMap != null) {
                        dataMap.put(relationField + "_" + showField, formDataMap.get(showField));
                    }
                }
            }
        }
    }
    
    /**
     * 二维码 条形码详情数据
     *
     * @param codeList    控件集合
     * @param swapDataMap 转换后的数据
     * @param dataMap     转换前
     */
    public static void swapCodeDataInfo(List<FieLdsModel> codeList, Map<String, Object> swapDataMap,
            Map<String, Object> dataMap) {
        for (FieLdsModel formModel : codeList) {
            String kingcmaioaKey = formModel.getConfig().getKingcmaioaKey();
            if (kingcmaioaKey.equals(KingcmaioaKeyConsts.QR_CODE) || kingcmaioaKey.equals(KingcmaioaKeyConsts.BARCODE)) {
                String codeDataType = formModel.getDataType();
                if (OnlineDataTypeEnum.RELATION.getType().equals(codeDataType)) {
                    String relationFiled = formModel.getRelationField();
                    if (StringUtil.isNotEmpty(relationFiled)) {
                        Object relationValue = dataMap.get(relationFiled);
                        if (ObjectUtil.isNotEmpty(relationValue)) {
                            swapDataMap.put(relationFiled + "_id", relationValue);
                        }
                    }
                }
            }
        }
    }
    
    /**
     * 输入时表单时间字段根据格式转换去尾巴
     *
     * @param list 字段属性
     * @param map  数据
     */
    public static void swapDatetime(List<FieLdsModel> list, Map<String, Object> map) {
        List<FieLdsModel> fields = new ArrayList<>();
        FormPublicUtils.recursionFieldsExceptChild(fields, list);
        String dbType = "";
        try {
            @Cleanup Connection connection = DynamicDataSourceUtil.getCurrentConnection();
            dbType = connection.getMetaData().getDatabaseProductName().trim();
        } catch (Exception e) {
            log.error("建立数据库连接失败：{}", e.getMessage(), e);
        }
        //主副表
        for (FieLdsModel field : fields) {
            String vModel = field.getVModel();
            String format = DateTimeFormatConstant.getFormat(field.getFormat());
            ConfigModel config = field.getConfig();
            if (map.get(vModel) != null) {
                String s = map.get(vModel).toString();
                if (StringUtils.isBlank(s) || "[]".equals(s) || "[[]]".equals(s)) {
                    map.replace(vModel, null);
                }
            }
            
            //SQL Server text字段先这样处理。
            if (map.get(vModel) == null && KingcmaioaKeyConsts.getTextField().contains(config.getKingcmaioaKey())
                    && "Microsoft SQL Server".equals(dbType)) {
                map.put(vModel, "");
            }
            if ((KingcmaioaKeyConsts.DATE.equals(config.getKingcmaioaKey()) || KingcmaioaKeyConsts.DATE_CALCULATE.equals(
                    config.getKingcmaioaKey())) && map.get(vModel) != null) {
                Date date = new Date(Long.parseLong(String.valueOf(map.get(vModel))));
                String completionStr = "";
                switch (format) {
                    case "yyyy":
                        completionStr = "-01-01 00:00:00";
                        break;
                    case "yyyy-MM":
                        completionStr = "-01 00:00:00";
                        break;
                    case "yyyy-MM-dd":
                        completionStr = " 00:00:00";
                        break;
                    case "yyyy-MM-dd HH":
                        completionStr = ":00:00";
                        break;
                    case "yyyy-MM-dd HH:mm":
                        completionStr = ":00";
                        break;
                    default:
                        break;
                }
                String datestr = com.kingcmaioa.util.DateUtil.dateToString(date, format);
                long time = com.kingcmaioa.util.DateUtil.stringToDate(datestr + completionStr).getTime();
                map.replace(vModel, time);
            }
            if (KingcmaioaKeyConsts.EDITOR.equals(config.getKingcmaioaKey()) && map.get(vModel) != null) {
                map.replace(vModel, XSSEscape.escapeImgOnlyBase64(map.get(vModel).toString()));
            }
        }
        //子表
        for (FieLdsModel field : fields) {
            if (field.getVModel().toLowerCase().startsWith(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX)) {
                List<FieLdsModel> children = field.getConfig().getChildren();
                if (CollUtil.isNotEmpty(children)) {
                    String tableKey = field.getConfig().getTableName() + "List";
                    if (map.get(tableKey) != null) {
                        List<Object> listObj = (List) map.get(tableKey);
                        if (CollUtil.isNotEmpty(listObj)) {
                            List<Object> listObjNew = new ArrayList<>();
                            for (Object o : listObj) {
                                Map<String, Object> stringObjectMap = JsonUtil.entityToMap(o);
                                swapDatetime(children, stringObjectMap);
                                listObjNew.add(stringObjectMap);
                            }
                            if (CollUtil.isNotEmpty(listObjNew)) {
                                map.replace(tableKey, listObjNew);
                            }
                        }
                    }
                    String tableFieldKey = field.getVModel();
                    if (map.get(tableFieldKey) != null) {
                        List<Object> listObj = (List) map.get(tableFieldKey);
                        if (CollUtil.isNotEmpty(listObj)) {
                            List<Object> listObjNew = new ArrayList<>();
                            for (Object o : listObj) {
                                Map<String, Object> stringObjectMap = JsonUtil.entityToMap(o);
                                swapDatetime(children, stringObjectMap);
                                listObjNew.add(stringObjectMap);
                            }
                            if (CollUtil.isNotEmpty(listObjNew)) {
                                map.replace(tableFieldKey, listObjNew);
                            }
                        }
                    }
                }
            }
            
        }
    }
    
    // 根据线程数获取单线程执行条数
    private static int getThSize(int dataSize) {
        int thNum;
        if (dataSize <= 100) {
            thNum = Math.min(10, dataSize);
        } else if (dataSize <= 1000) {
            thNum = 20;
        } else {
            thNum = Math.min(40, dataSize / 50);
        }
        return (dataSize + thNum - 1) / thNum;
    }
    
    // 转换省市区
    private static void swapAddress(String visualDevId, Map<String, Object> localCache, Map<String, Object> dataMap,
            String swapVModel, String dsName, String vModel) {
        String addressValue = String.valueOf(dataMap.get(swapVModel));
        String redisKey = String.format(FORMAT_3, dsName, KingcmaioaKeyConsts.ADDRESS, visualDevId);
        Map<String, String> provinceNames = Optional.ofNullable((Map<String, String>) localCache.get(redisKey))
                .orElseGet(Collections::emptyMap);
        if (OnlinePublicUtils.getMultiple(addressValue, MultipleControlEnum.MULTIPLE_JSON_TWO.getMultipleChar())) {
            String[][] data = JsonUtil.getJsonToBean(addressValue, String[][].class);
            List<String> addList = new ArrayList<>();
            for (String[] addressData : data) {
                List<String> adList = new ArrayList<>();
                for (String addressDatum : addressData) {
                    String value = provinceNames.getOrDefault(addressDatum, "");
                    adList.add(value);
                }
                addList.add(String.join("/", adList));
            }
            dataMap.put(vModel, String.join(";", addList));
        } else if (OnlinePublicUtils.getMultiple(addressValue,
                MultipleControlEnum.MULTIPLE_JSON_ONE.getMultipleChar())) {
            List<String> proDataS = JsonUtil.getJsonToList(String.valueOf(dataMap.get(swapVModel)), String.class);
            List<String> adList = new ArrayList<>();
            for (String addressDatum : proDataS) {
                String value = provinceNames.getOrDefault(addressDatum, "");
                adList.add(value);
            }
            dataMap.put(vModel, String.join("/", adList));
        }
    }
    
    // 获取下拉类型的缓存数据
    private static Map<String, Object> getSelectData(String visualDevId, Map<String, Object> localCache,
            FieLdsModel swapDataVo, String dsName) {
        String redisKey;
        String dataType = swapDataVo.getConfig().getDataType();
        //数据接口的数据存放
        String label = swapDataVo.getProps() != null && swapDataVo.getProps().getLabel() != null ? swapDataVo.getProps()
                                                                                                   .getLabel() : "";
        String value = swapDataVo.getProps() != null && swapDataVo.getProps().getValue() != null ? swapDataVo.getProps()
                                                                                                   .getValue() : "";
        String children =
                swapDataVo.getProps() != null && swapDataVo.getProps().getChildren() != null ? swapDataVo.getProps()
                                                                                               .getChildren() : "";
        String iftId = swapDataVo.getConfig().getPropsUrl();
        if (swapDataVo.getConfig().getKingcmaioaKey().equals(KingcmaioaKeyConsts.POPUPSELECT) || swapDataVo.getConfig()
                .getKingcmaioaKey()
                .equals(KingcmaioaKeyConsts.POPUPTABLESELECT)) {
            label = swapDataVo.getRelationField();
            value = swapDataVo.getPropsValue();
            dataType = OnlineDataTypeEnum.DYNAMIC.getType();
            iftId = swapDataVo.getInterfaceId();
        }
        if (OnlineDataTypeEnum.DYNAMIC.getType().equals(dataType)) {
            redisKey = String.format(FORMAT_6, dsName, OnlineDataTypeEnum.DYNAMIC.getType(), iftId, value, label,
                    children);
        } else if (dataType.equals(OnlineDataTypeEnum.DICTIONARY.getType())) {
            redisKey = String.format(FORMAT_4, dsName, OnlineDataTypeEnum.DICTIONARY.getType(),
                    swapDataVo.getConfig().getDictionaryType(), swapDataVo.getProps().getValue());
        } else {
            redisKey = String.format(FORMAT_3, visualDevId,
                    swapDataVo.getConfig().getRelationTable() + swapDataVo.getVModel(),
                    OnlineDataTypeEnum.STATIC.getType());
        }
        Map<String, Object> selelctMap = (Map<String, Object>) localCache.get(redisKey);
        return CollUtil.isNotEmpty(selelctMap) ? selelctMap : Collections.emptyMap();
    }
    
    // 弹窗和关联表单共用取值（缓存格式一样）
    private static void swapPopAndRelation(String vModel, Map<String, Object> localCache, Map<String, Object> dataMap,
            Map<String, Map<String, Object>> dataDetailMap, FieLdsModel swapDataVo, String dsName) {
        String redisKey = getPopRelationKey(swapDataVo, dsName);
        
        try {
            String swapVModel = swapDataVo.getVModel();
            if (dataMap.get(swapVModel) != null) {
                Object thisValue = dataMap.get(swapVModel).toString();
                Map<String, Object> o = (Map<String, Object>) localCache.get(redisKey);
                if (o != null) {
                    Map<String, Object> formDataMap = (Map<String, Object>) o.get(thisValue);
                    String relationField = swapDataVo.getRelationField();
                    if (CollUtil.isNotEmpty(formDataMap)) {
                        dataMap.put(swapDataVo.getVModel() + "_id", dataMap.get(swapVModel));
                        dataMap.put(vModel, formDataMap.get(relationField));
                        dataDetailMap.put(vModel, formDataMap);
                    }
                }
            }
        } catch (Exception e) {
            log.error("关联表单获取数据转换异常");
        }
    }
    
    // 关联表单和弹窗选择缓存key
    public static String getPopRelationKey(FieLdsModel swapDataVo, String dsName) {
        String kingcmaioaKey = swapDataVo.getConfig().getKingcmaioaKey();
        String redisKey;
        if (KingcmaioaKeyConsts.RELATIONFORM.equals(kingcmaioaKey)) {
            redisKey = String.format(FORMAT_4, dsName, KingcmaioaKeyConsts.RELATIONFORM, swapDataVo.getModelId(),
                    swapDataVo.getPropsValue());
        } else {
            String value = swapDataVo.getPropsValue();
            String iftId = swapDataVo.getInterfaceId();
            redisKey = String.format(FORMAT_4, dsName, KingcmaioaKeyConsts.POPUPSELECT, iftId, value);
        }
        return redisKey;
    }
    
    /**
     * 数据添加随机id
     */
    public static void dataId(List<Map<String, Object>> data, String key) {
        for (Map<String, Object> item : data) {
            if (item.get("id") == null) {
                item.put("id", RandomUtil.uuId());
            }
            if (item.get("f_id") != null) {
                item.put("id", item.get("f_id"));
            }
            if (item.get(key) != null) {
                item.put("id", item.get(key));
            }
            
            if (item.get(KeyConst.CHILDREN) != null) {
                List<Map<String, Object>> children = new ArrayList<>();
                try {
                    children.addAll(JsonUtil.getJsonToListMap(String.valueOf(item.get(KeyConst.CHILDREN))));
                } catch (Exception e) {
                    log.debug("子数据转换失败:{}", e.getMessage());
                }
                if (!children.isEmpty()) {
                    dataId(children, null);
                    item.put(KeyConst.CHILDREN, children);
                }
            }
        }
    }
    
    /**
     * 根据配置获取下拉列表
     */
    public String[] getOptions(FieLdsModel model) {
        ConfigModel config = model.getConfig();
        String kingcmaioaKey = config.getKingcmaioaKey();
        String[] options = null;
        if (KingcmaioaKeyConsts.SWITCH.equals(kingcmaioaKey)) {
            options = new String[2];
            options[0] = model.getActiveTxt();
            options[1] = model.getInactiveTxt();
        }
        boolean multiple = model.getMultiple();
        if ((KingcmaioaKeyConsts.SELECT.equals(kingcmaioaKey) && !multiple) || KingcmaioaKeyConsts.RADIO.equals(kingcmaioaKey)) {
            String selectOptions = model.getOptions();
            PropsModel props = model.getProps();
            String labelkey = props.getLabel();
            String dataType = model.getConfig().getDataType();
            if (OnlineDataTypeEnum.STATIC.getType().equals(dataType)) {
                List<Map<String, Object>> list = JSON.parseObject(selectOptions,
                        new TypeReference<List<Map<String, Object>>>() {
                        });
                options = new String[list.size()];
                for (int i = 0; i < list.size(); i++) {
                    Map<String, Object> map = list.get(i);
                    String label = (String) map.get(props.getLabel());
                    options[i] = label;
                }
            } else if (OnlineDataTypeEnum.DICTIONARY.getType().equals(dataType)) {
                List<DictionaryDataEntity> list = dictionaryDataApi.getList(model.getConfig().getDictionaryType(),
                        true);
                options = list.stream().map(DictionaryDataEntity::getFullName).toArray(String[]::new);
            } else if (OnlineDataTypeEnum.DYNAMIC.getType().equals(dataType)) {
                ActionResult<Object> actionResult = dataSetApi.callData(model.getConfig().getPropsUrl(),
                        new HashMap<>());
                if (actionResult != null) {
                    List<Map<String, Object>> arr = actionResult.getMapList();
                    options = new String[arr.size()];
                    for (int i = 0; i < arr.size(); i++) {
                        Map<String, Object> data = arr.get(i);
                        options[i] = (String) data.get(labelkey);
                    }
                }
            }
        }
        return options;
    }
    
    public List<Map<String, Object>> getSwapList(List<Map<String, Object>> list, List<FieLdsModel> swapDataVoList,
            String visualDevId, boolean inlineEdit, boolean isList) {
        try {
            DynamicDataSourceUtil.switchToDataSource(null);
            if (list.isEmpty()) {
                return list;
            }
            // 缓存map-主子表共用
            Map<String, Object> localCache = new ConcurrentHashMap<>();
            // 初始化系统、接口缓存-多线程
            executor.executorRedis(localCache, swapDataVoList, visualDevId, list);
            // 数据替换-多线程
            writeRedisAndList(localCache, swapDataVoList, visualDevId, inlineEdit, list, isList);
        } catch (SQLException e) {
            log.error("数据转换，数据库异常：{}", e.getMessage(), e);
            throw new DataException(e.getMessage());
        } finally {
            DynamicDataSourceUtil.clearSwitchDataSource();
        }
        return list;
    }
    
    // 列表接口调用
    public List<Map<String, Object>> getSwapList(List<Map<String, Object>> list, List<FieLdsModel> swapDataVoList,
            String visualDevId, boolean inlineEdit) {
        if (list.isEmpty()) {
            return list;
        }
        return getSwapList(list, swapDataVoList, visualDevId, inlineEdit, true);
    }
    
    // 详情接口调用
    public List<Map<String, Object>> getSwapInfo(List<Map<String, Object>> list, List<FieLdsModel> swapDataVoList,
            String visualDevId) {
        if (list.isEmpty()) {
            return list;
        }
        return getSwapList(list, swapDataVoList, visualDevId, false, false);
    }
    
    /**
     * 转换数据e
     */
    private List<Map<String, Object>> writeRedisAndList(Map<String, Object> localCache,
            List<FieLdsModel> swapDataVoList, String visualDevId, boolean inlineEdit, List<Map<String, Object>> list,
            boolean isList) {
        
        List<FieLdsModel> fieldList = new ArrayList<>();
        List<FieLdsModel> codeList = new ArrayList<>();
        for (FieLdsModel item : swapDataVoList) {
            String kingcmaioaKey = item.getConfig().getKingcmaioaKey();
            if (kingcmaioaKey.equals(KingcmaioaKeyConsts.QR_CODE) || kingcmaioaKey.equals(KingcmaioaKeyConsts.BARCODE)) {
                codeList.add(item);
            } else {
                fieldList.add(item);
            }
        }
        int thSize = getThSize(list.size());
        List<List<Map<String, Object>>> partition = Lists.partition(list, thSize);
        AsyncTaskUtil.executeBatch(partition, (List<Map<String, Object>> itemList) -> {
            for (int x = 0; x < itemList.size(); x++) {
                Map<String, Object> dataCopyMap = new HashMap<>(itemList.get(x));
                Map<String, Object> dataMap = new VtSafeMap<>(dataCopyMap);
                //字段转换
                swapColumn(fieldList, visualDevId, inlineEdit, isList, localCache, dataMap);
                //二维码 条形码最后处理
                swapCodeDataInfo(codeList, dataMap, dataCopyMap);
                itemList.set(x, dataMap);
            }
        });
        if (inlineEdit && isList) {
            for (Map<String, Object> map : list) {
                //行内编辑过滤子表
                swapDataVoList = swapDataVoList.stream()
                        .filter(s -> !s.getVModel().toLowerCase().contains("tablefield"))
                        .collect(Collectors.toList());
                OnlineDevInfoUtils.getInitLineData(swapDataVoList, map, localCache);
            }
        }
        return list;
    }
    
    private void swapColumn(List<FieLdsModel> swapDataVoList, String visualDevId, boolean inlineEdit, boolean isList,
            Map<String, Object> localCache, Map<String, Object> dataMap) {
        
        Map<String, Object> dataCopyMap = new HashMap<>(dataMap);
        String dsName = Optional.ofNullable(TenantHolder.getDatasourceId()).orElse("");
        Map<String, Object> userMap = (Map<String, Object>) localCache.get("__user_map");
        Map<String, Object> orgMap = (Map<String, Object>) localCache.get("__org_map");
        Map<String, Object> posMap = (Map<String, Object>) localCache.get("__pos_map");
        Map<String, Object> orgTreeMap = (Map<String, Object>) localCache.get("__orgTree_map");
        Map<String, Object> roleMap = (Map<String, Object>) localCache.get("__role_map");
        Map<String, Object> groupMap = (Map<String, Object>) localCache.get("__group_map");
        
        for (FieLdsModel swapDataVo : swapDataVoList) {
            try {
                String kingcmaioaKey = swapDataVo.getConfig().getKingcmaioaKey();
                if (StringUtil.isEmpty(swapDataVo.getVModel())) {
                    continue;
                }
                String swapVModel = swapDataVo.getVModel();
                String vModel = inlineEdit && isList ? swapDataVo.getVModel() + "_name" : swapDataVo.getVModel();
                boolean isMultiple = Objects.nonNull(swapDataVo.getMultiple()) && swapDataVo.getMultiple();
                
                //clob字段转换
                FormInfoUtils.swapClob(dataMap, swapDataVo.getVModel());
                
                Map<String, Map<String, Object>> dataDetailMap = new HashMap<>();
                //关联表单获取原字段数据
                FormPublicUtils.relationGetKingcmaioaId(dataMap, kingcmaioaKey, dataMap.get(swapVModel), swapVModel);
                if (StringUtil.isEmpty(String.valueOf(dataMap.get(swapVModel))) || "[]".equals(
                        String.valueOf(dataMap.get(swapVModel))) || "null".equals(
                        String.valueOf(dataMap.get(swapVModel)))) {
                    if (kingcmaioaKey.equals(KingcmaioaKeyConsts.CHILD_TABLE)) {
                        dataMap.put(vModel, new ArrayList<>());
                    } else if (ARR_KINGCMAIOA_KEY.contains(kingcmaioaKey)) {
                        dataMap.put(swapVModel, new ArrayList<>());
                    } else {
                        if (inlineEdit) {
                            dataMap.put(swapVModel, null);
                        }
                        dataMap.put(vModel, null);
                    }
                } else {
                    switch (kingcmaioaKey) {
                        case KingcmaioaKeyConsts.CALCULATE:
                        case KingcmaioaKeyConsts.NUM_INPUT:
                            Object decimalValue = dataCopyMap.get(swapDataVo.getVModel());
                            Integer precision = swapDataVo.getPrecision();
                            if (decimalValue instanceof BigDecimal) {
                                BigDecimal bd = (BigDecimal) decimalValue;
                                String value;
                                List<Integer> integerType = ImmutableList.of(3, 4);
                                if (!integerType.contains(swapDataVo.getRoundType())) {
                                    if (precision != null && precision > 0) {
                                        String formatZ = "000000000000000";
                                        String format = formatZ.substring(0, precision);
                                        DecimalFormat decimalFormat = new DecimalFormat("0." + format);
                                        value = decimalFormat.format(bd);
                                    } else {
                                        value = bd.stripTrailingZeros().toPlainString();
                                    }
                                } else {
                                    //向上（下）取整，去掉末尾0
                                    value = bd.stripTrailingZeros().toPlainString();
                                }
                                dataMap.put(vModel, value);
                            } else {
                                dataMap.put(vModel, decimalValue);
                            }
                            break;
                        //公司组件
                        case KingcmaioaKeyConsts.COMSELECT:
                            //部门组件
                        case KingcmaioaKeyConsts.DEPSELECT:
                            //所属部门
                        case KingcmaioaKeyConsts.CURRDEPT:
                            dataMap.put(vModel,
                                    OnlinePublicUtils.getDataInMethod(orgTreeMap, dataMap.get(swapVModel), isMultiple));
                            break;
                        //所属组织
                        case KingcmaioaKeyConsts.CURRORGANIZE:
                            //多级组织
                            getTreeName(dataMap, swapVModel, orgTreeMap, vModel);
                            break;
                        //岗位组件
                        case KingcmaioaKeyConsts.POSSELECT:
                            //所属岗位
                        case KingcmaioaKeyConsts.CURRPOSITION:
                            //多级组织
                            getTreeName(dataMap, swapVModel, posMap, vModel);
                            break;
                        //用户组件
                        case KingcmaioaKeyConsts.USERSELECT:
                            //创建用户
                        case KingcmaioaKeyConsts.CREATEUSER:
                            //修改用户
                        case KingcmaioaKeyConsts.MODIFYUSER:
                            // 保留原始用户 id，供前端列表展示头像
                            if (dataMap.get(swapVModel + "_kingcmaioaId") == null) {
                                dataMap.put(swapVModel + "_kingcmaioaId", dataCopyMap.get(swapVModel));
                            }
                            String userData = OnlinePublicUtils.getDataInMethod(userMap, dataMap.get(swapVModel),
                                    isMultiple);
                            dataMap.put(vModel, userData);
                            break;
                        case KingcmaioaKeyConsts.CUSTOMUSERSELECT:
                            List<String> dataNoSwapInMethod = OnlinePublicUtils.getDataNoSwapInMethod(
                                    dataMap.get(swapVModel));
                            StringJoiner valueJoin = new StringJoiner(",");
                            for (String data : dataNoSwapInMethod) {
                                String id = data.contains("--") ? data.substring(0, data.lastIndexOf("--")) : data;
                                String type = data.contains("--") ? data.substring(data.lastIndexOf("--") + 2) : "";
                                Map<String, Object> cacheMap;
                                switch (type) {
                                    case "role":
                                        cacheMap = roleMap;
                                        break;
                                    case "position":
                                        cacheMap = posMap;
                                        break;
                                    case "company":
                                    case "department":
                                        cacheMap = orgMap;
                                        break;
                                    case "group":
                                        cacheMap = groupMap;
                                        break;
                                    case "user":
                                    default:
                                        cacheMap = userMap;
                                        break;
                                }
                                valueJoin.add(Optional.ofNullable(cacheMap.get(id)).orElse("").toString());
                            }
                            dataMap.put(vModel, valueJoin.toString());
                            break;
                        //角色选择
                        case KingcmaioaKeyConsts.ROLESELECT:
                            String roleData = OnlinePublicUtils.getDataInMethod(roleMap, dataMap.get(swapVModel),
                                    isMultiple);
                            dataMap.put(vModel, roleData);
                            break;
                        case KingcmaioaKeyConsts.GROUPSELECT:
                            String groupData = OnlinePublicUtils.getDataInMethod(groupMap, dataMap.get(swapVModel),
                                    isMultiple);
                            dataMap.put(vModel, groupData);
                            break;
                        //省市区联动
                        case KingcmaioaKeyConsts.ADDRESS:
                            swapAddress(visualDevId, localCache, dataMap, swapVModel, dsName, vModel);
                            break;
                        //开关
                        case KingcmaioaKeyConsts.SWITCH:
                            String switchValue =
                                    "1".equals(String.valueOf(dataMap.get(swapVModel))) ? swapDataVo.getActiveTxt()
                                            : swapDataVo.getInactiveTxt();
                            dataMap.put(vModel, switchValue);
                            break;
                        case KingcmaioaKeyConsts.CASCADER:
                        case KingcmaioaKeyConsts.RADIO:
                        case KingcmaioaKeyConsts.CHECKBOX:
                        case KingcmaioaKeyConsts.SELECT:
                        case KingcmaioaKeyConsts.TREESELECT:
                        case KingcmaioaKeyConsts.POPUPTABLESELECT:
                            String separator = swapDataVo.getSeparator();
                            if (StringUtil.isEmpty(separator)) {
                                separator = "/";
                            }
                            if (KingcmaioaKeyConsts.CHECKBOX.equals(kingcmaioaKey)) {
                                isMultiple = true;
                            }
                            // 获取数据
                            Map<String, Object> selelctMap = getSelectData(visualDevId, localCache, swapDataVo, dsName);
                            // 组装数据
                            dataMap.put(vModel,
                                    FormPublicUtils.getDataConversion(selelctMap, dataMap.get(swapVModel), isMultiple,
                                            separator));
                            break;
                        case KingcmaioaKeyConsts.POPUPSELECT:
                        case KingcmaioaKeyConsts.RELATIONFORM:
                            swapPopAndRelation(vModel, localCache, dataMap, dataDetailMap, swapDataVo, dsName);
                            break;
                        case KingcmaioaKeyConsts.MODIFYTIME:
                        case KingcmaioaKeyConsts.CREATETIME:
                        case KingcmaioaKeyConsts.DATE:
                        case KingcmaioaKeyConsts.DATE_CALCULATE:
                            //判断是否为时间戳格式
                            Object dateObj = dataMap.get(swapVModel);
                            LocalDateTime dateTime = LocalDateTimeUtil.of(
                                    new Date(DateTimeFormatConstant.getDateObjToLong(dateObj)));
                            String format = DateTimeFormatConstant.getFormat(swapDataVo.getFormat());
                            if (StringUtil.isEmpty(format)) {
                                format = DateTimeFormatConstant.YEAR_MONTH_DHMS;
                            }
                            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(format);
                            String date = dateTimeFormatter.format(dateTime);
                            dataMap.put(vModel, date);
                            if (KingcmaioaKeyConsts.MODIFYTIME.equals(kingcmaioaKey) || KingcmaioaKeyConsts.CREATETIME.equals(kingcmaioaKey)) {
                                dataMap.put(swapDataVo.getVModel(), date);
                            }
                            break;
                        case KingcmaioaKeyConsts.RATE:
                        case KingcmaioaKeyConsts.SLIDER:
                            //滑块评分不需要补零转浮点型
                            Double ratevalue = (double) 0;
                            if (dataMap.get(swapVModel) != null) {
                                ratevalue = Double.valueOf(dataMap.get(swapVModel).toString());
                            }
                            dataMap.put(vModel, ratevalue);
                            break;
                        case KingcmaioaKeyConsts.UPLOADFZ:
                        case KingcmaioaKeyConsts.UPLOADIMG:
                            //数据传递-乱塞有bug强行置空
                            uploadData(dataMap, swapVModel, vModel);
                            break;
                        case KingcmaioaKeyConsts.LOCATION:
                            //定位-列表取全名。
                            if (isList) {
                                Map<String, Object> omap = JsonUtil.stringToMap(
                                        String.valueOf(dataMap.get(swapVModel)));
                                dataMap.put(vModel, omap.get("fullAddress") != null ? omap.get("fullAddress") : "");
                            }
                            break;
                        case KingcmaioaKeyConsts.CHILD_TABLE:
                            List<FieLdsModel> childrens = swapDataVo.getConfig().getChildren();
                            List<Map<String, Object>> childList = (List<Map<String, Object>>) dataMap.get(
                                    swapDataVo.getVModel());
                            List<Map<String, Object>> swapList = writeRedisAndList(localCache, childrens, visualDevId,
                                    inlineEdit, childList, isList);
                            dataMap.put(swapDataVo.getVModel(), swapList);
                            break;
                        default:
                            dataMap.put(vModel, dataMap.get(swapVModel));
                            break;
                    }
                }
                //关联选择属性
                if (!dataDetailMap.isEmpty()) {
                    getDataAttr(swapDataVoList, dataMap, dataDetailMap);
                }
            } catch (Exception e) {
                log.error("在线开发转换数据错误: {}", e.getMessage(), e);
            }
        }
    }
    
    /**
     * 获取默认数据和下拉列表map
     *
     * @param formJson  表单设计json
     * @param selectKey 选中字段key
     */
    public ExcelModel getDefaultValue(String formJson, List<String> selectKey) {
        FormDataModel formDataModel = JsonUtil.getJsonToBean(formJson, FormDataModel.class);
        List<FieLdsModel> fieLdsModels = JsonUtil.getJsonToList(formDataModel.getFields(), FieLdsModel.class);
        List<FieLdsModel> allFieLds = new ArrayList<>();
        VisualUtils.recursionFields(fieLdsModels, allFieLds);
        Map<String, String[]> optionMap = new HashMap<>();
        Map<String, Object> dataMap = new HashMap<>();
        List<ExcelColumnAttr> models = new ArrayList<>();
        
        for (String s : selectKey.stream()
                .filter(s -> StringUtil.isNotEmpty(s) && !s.toLowerCase().startsWith(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX))
                .collect(Collectors.toList())) {
            FieLdsModel fieLdsModel = allFieLds.stream().filter(c -> s.equals(c.getVModel())).findFirst().orElse(null);
            assert fieLdsModel != null;
            fieLdsModel.setId(fieLdsModel.getVModel());
            models.add(ExcelColumnAttr.builder()
                    .key(fieLdsModel.getVModel())
                    .name(fieLdsModel.getLabel())
                    .require(fieLdsModel.getConfig().isRequired())
                    .fontColor(IndexedColors.RED.getIndex())
                    .build());
            
            dataMap.put(s, VisualUtils.exampleExcelMessage(fieLdsModel));
            String[] options = getOptions(fieLdsModel);
            if (options != null && options.length > 0) {
                optionMap.put(fieLdsModel.getVModel(), options);
            }
        }
        List<FieLdsModel> childFields = allFieLds.stream()
                .filter(f -> f.getConfig().getKingcmaioaKey().equals(KingcmaioaKeyConsts.CHILD_TABLE))
                .collect(Collectors.toList());
        for (FieLdsModel child : childFields) {
            List<String> childList = selectKey.stream()
                    .filter(s -> s.startsWith(child.getVModel()))
                    .collect(Collectors.toList());
            childList.forEach(c -> c.replace(child.getVModel() + "-", ""));
            List<FieLdsModel> children = child.getConfig().getChildren();
            List<Map<String, Object>> childData = new ArrayList<>();
            Map<String, Object> childMap = new HashMap<>();
            for (String cl : childList) {
                String substring = cl.substring(cl.indexOf("-") + 1);
                FieLdsModel fieLdsModel = children.stream()
                        .filter(c -> c.getVModel().equals(substring))
                        .findFirst()
                        .orElse(null);
                assert fieLdsModel != null;
                String tableModel =
                        fieLdsModel.getConfig().getParentVModel() != null ? fieLdsModel.getConfig().getParentVModel()
                                : child.getVModel();
                String id = tableModel + "-" + fieLdsModel.getVModel();
                fieLdsModel.setId(id);
                models.add(ExcelColumnAttr.builder()
                        .key(cl)
                        .name(fieLdsModel.getLabel())
                        .require(fieLdsModel.getConfig().isRequired())
                        .fontColor(IndexedColors.RED.getIndex())
                        .build());
                childMap.put(substring, VisualUtils.exampleExcelMessage(fieLdsModel));
                String[] options = getOptions(fieLdsModel);
                if (options != null && options.length > 0) {
                    optionMap.put(id, options);
                }
            }
            childData.add(childMap);
            dataMap.put(child.getVModel(), childData);
        }
        return ExcelModel.builder().selectKey(selectKey).models(models).dataMap(dataMap).optionMap(optionMap).build();
    }
    
    /**
     * 获取流程任务状态
     *
     * @param list 功能数据列表
     */
    public void getFlowStatus(List<Map<String, Object>> list) {
        for (Map<String, Object> item : list) {
            getFLowFields(item);
            //流程状态添加
            if (item != null && item.get(FlowFormConstant.FLOW_STATE) == null) {
                Object flowState = null;
                if (flowState == null && item.get(TableFeildsEnum.FLOWSTATE.getField()) != null) {
                    flowState = item.get(TableFeildsEnum.FLOWSTATE.getField());
                }
                if (flowState == null && item.get(TableFeildsEnum.FLOWSTATE.getField().toUpperCase()) != null) {
                    flowState = item.get(TableFeildsEnum.FLOWSTATE.getField().toUpperCase());
                }
                if (flowState == null && item.get(FlowFormConstant.FLOW_STATE.toUpperCase()) != null) {
                    flowState = item.get(FlowFormConstant.FLOW_STATE.toUpperCase());
                }
                if (flowState == null && item.get(FlowFormConstant.FLOW_STATE.toLowerCase()) != null) {
                    flowState = item.get(FlowFormConstant.FLOW_STATE.toLowerCase());
                }
                if (flowState == null) {
                    flowState = 0;
                } else {
                    flowState = flowState instanceof BigDecimal ? ((BigDecimal) flowState).intValue()
                            : Integer.parseInt(flowState.toString());
                }
                item.put(FlowFormConstant.FLOW_STATE, flowState);
            }
        }
    }
    
    /**
     * 获取流程相关字段
     */
    public void getFLowFields(Map<String, Object> item) {
        Map<String, Object> t = new CaseInsensitiveMap<>(item);
        String flowTaskId = "";
        if (t.get(FlowFormConstant.FLOWTASKID) != null) {
            flowTaskId = t.get(FlowFormConstant.FLOWTASKID).toString();
        }
        if (t.get(TableFeildsEnum.FLOWTASKID.getField()) != null) {
            flowTaskId = t.get(TableFeildsEnum.FLOWTASKID.getField()).toString();
        }
        item.put(FlowFormConstant.FLOWTASKID, flowTaskId);
        String flowId = "";
        if (t.get(FlowFormConstant.FLOWID) != null) {
            flowId = t.get(FlowFormConstant.FLOWID).toString();
        }
        if (t.get(TableFeildsEnum.FLOWID.getField()) != null) {
            flowId = t.get(TableFeildsEnum.FLOWID.getField()).toString();
        }
        item.put(FlowFormConstant.FLOWID, flowId);
    }
    
    /**
     * 获取接口api数据结果
     *
     * @copyright 高玥贸易有限公司
     * @date 2023/1/10
     */
    public List<Map<String, Object>> getInterfaceData(VisualdevReleaseEntity visualdevEntity,
            PaginationModel paginationModel, ColumnDataModel columnDataModel) {
        return onlineSwapItfUtil.getInterfaceData(visualdevEntity, paginationModel, columnDataModel);
    }
    
    /**
     * 关联表单查询
     */
    public List<Map<String, Object>> getRelationFormList(VisualDevJsonModel visualDevJsonModel,
            PaginationModel paginationModel, RelationParam param) {
        FormDataModel formData = visualDevJsonModel.getFormData();
        boolean logicalDelete = visualDevJsonModel.getFormData().getLogicalDelete();
        List<String> collect = StringUtil.isNotEmpty(paginationModel.getColumnOptions()) ? Arrays.asList(
                paginationModel.getColumnOptions().split(",")) : new ArrayList<>();
        List<FieLdsModel> fieLdsModels = JsonUtil.getJsonToList(formData.getFields(), FieLdsModel.class);
        List<FieLdsModel> mainFieldModelList = new ArrayList<>();
        List<Map<String, Object>> noSwapDataList = new ArrayList<>();
        List<VisualColumnSearchVO> searchVOList = new ArrayList<>();
        //查询的关键字
        String keyword = paginationModel.getKeyword();
        //判断有无表
        if (!visualDevJsonModel.getVisualTables().isEmpty()) {
            try {
                List<TableModel> tableModelList = JsonUtil.getJsonToList(visualDevJsonModel.getVisualTables(),
                        TableModel.class);
                OnlinePublicUtils.recursionFields(mainFieldModelList, fieLdsModels);
                //主表
                TableModel mainTable = tableModelList.stream()
                        .filter(t -> "1".equals(t.getTypeId()))
                        .findFirst()
                        .orElse(null);
                DbLinkEntity linkEntity = dblinkService.getInfo(visualDevJsonModel.getDbLinkId());
                List<OnlineDynamicSqlModel> sqlModelList = new ArrayList<>();
                //根据表字段创建sqltable
                for (TableModel model : tableModelList) {
                    OnlineDynamicSqlModel sqlModel = new OnlineDynamicSqlModel();
                    sqlModel.setSqlTable(SqlTable.of(model.getTable()));
                    sqlModel.setTableName(model.getTable());
                    if ("1".equals(model.getTypeId())) {
                        sqlModel.setMain(true);
                    } else {
                        sqlModel.setForeign(model.getTableField());
                        sqlModel.setRelationKey(model.getRelationField());
                        sqlModel.setMain(false);
                    }
                    sqlModelList.add(sqlModel);
                }
                
                //判断是否分页
                boolean isPage = paginationModel.getPageSize() < 1000;
                //获取表单主表副表全字段
                List<String> allFields = new ArrayList<>();
                for (FieLdsModel item : mainFieldModelList) {
                    if (StringUtil.isNotEmpty(item.getVModel()) && !item.getVModel()
                            .toLowerCase()
                            .startsWith(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX)) {
                        allFields.add(item.getVModel());
                    }
                }
                if (CollUtil.isEmpty(collect)) {
                    collect = allFields;
                }
                OnlineProductSqlUtils.getColumnListSql(sqlModelList, visualDevJsonModel, collect, linkEntity);
                
                //数据过滤
                List<TableModel> visualTables = visualDevJsonModel.getVisualTables();
                RecursionForm recursionForm = new RecursionForm(fieLdsModels, visualTables);
                List<FormAllModel> formAllModel = new ArrayList<>();
                FormCloumnUtil.recursionForm(recursionForm, formAllModel);
                OnlineProductSqlUtils.queryList(formAllModel, visualDevJsonModel, paginationModel);
                SuperJsonModel ruleQuery = visualDevJsonModel.getRuleQuery();
                List<SuperJsonModel> listquery = new ArrayList<>();
                listquery.add(ruleQuery);
                
                DynamicDataSourceUtil.switchToDataSource(linkEntity);
                @Cleanup Connection connection = ConnUtil.getConnOrDefault(linkEntity);
                String databaseProductName = connection.getMetaData().getDatabaseProductName().trim();
                //主表
                OnlineDynamicSqlModel mainSqlModel = sqlModelList.stream()
                        .filter(OnlineDynamicSqlModel::isMain)
                        .findFirst()
                        .orElse(null);
                
                String pkeyId = flowDataUtil.getKey(mainTable, databaseProductName);
                visualDevJsonModel.setPkeyId(pkeyId);
                
                Map<String, String> tableFieldAndTableName = new HashMap<>(8);
                Map<String, String> tableNameAndTableField = new HashMap<>(8);
                mainFieldModelList.stream()
                        .filter(f -> f.getConfig().getKingcmaioaKey().equals(KingcmaioaKeyConsts.CHILD_TABLE))
                        .forEach(f -> {
                            tableFieldAndTableName.put(f.getVModel(), f.getConfig().getTableName());
                            tableNameAndTableField.put(f.getConfig().getTableName(), f.getVModel());
                        });
                
                //非主表
                List<OnlineDynamicSqlModel> dycList = sqlModelList.stream()
                        .filter(dyc -> !dyc.isMain())
                        .collect(Collectors.toList());
                List<BasicColumn> sqlColumns = new ArrayList<>();
                for (OnlineDynamicSqlModel dynamicSqlModel : sqlModelList) {
                    if (tableNameAndTableField.containsKey(dynamicSqlModel.getTableName())) {
                        continue;
                    }
                    List<BasicColumn> basicColumns = Optional.ofNullable(dynamicSqlModel.getColumns())
                            .orElse(new ArrayList<>());
                    sqlColumns.addAll(basicColumns);
                }
                QueryExpressionDSL<SelectModel> from = SqlBuilder.select(sqlColumns).from(mainSqlModel.getSqlTable());
                QueryExpressionDSL<SelectModel> childFrom = SqlBuilder.select(mainSqlModel.getSqlTable().column(pkeyId))
                        .from(mainSqlModel.getSqlTable());
                
                SuperJsonModel keyWordQuery = new SuperJsonModel();
                if (Objects.equals(paginationModel.getQueryType(), 0) && StringUtil.isNotEmpty(keyword)) {
                    List<FieLdsModel> keywordFields = mainFieldModelList.stream()
                            .filter(t -> t.getConfig() != null && KingcmaioaKeyConsts.getKeyWordList()
                                    .contains(t.getConfig().getKingcmaioaKey()))
                            .collect(Collectors.toList());
                    List<FieLdsModel> keywordList = new ArrayList<>();
                    for (FieLdsModel fieLdsModel : keywordFields) {
                        fieLdsModel.setFieldValue(keyword);
                        fieLdsModel.setSymbol(SearchMethodEnum.LIKE.getSymbol());
                        fieLdsModel.setId(fieLdsModel.getVModel());
                        OnlineProductSqlUtils.tabelName(fieLdsModel, formAllModel);
                        keywordList.add(fieLdsModel);
                    }
                    SuperQueryJsonModel queryJsonModel = new SuperQueryJsonModel();
                    queryJsonModel.setLogic(SearchMethodEnum.OR.getSymbol());
                    queryJsonModel.setGroups(keywordList);
                    keyWordQuery.setConditionList(Collections.singletonList(queryJsonModel));
                    listquery.add(keyWordQuery);
                }
                //取出所有有用到的表-进行关联过滤
                List<String> allTableName = OnlinePublicUtils.getAllTableName(new ArrayList<>(), listquery,
                        tableFieldAndTableName);
                
                if (!dycList.isEmpty()) {
                    for (OnlineDynamicSqlModel sqlModel : dycList) {
                        if (tableNameAndTableField.containsKey(sqlModel.getTableName()) && !allTableName.contains(
                                sqlModel.getTableName())) {
                            continue;
                        }
                        //过滤数据连接所有表
                        childFrom.leftJoin(sqlModel.getSqlTable())
                                .on(sqlModel.getSqlTable().column(sqlModel.getForeign()),
                                        new EqualTo(mainSqlModel.getSqlTable().column(sqlModel.getRelationKey())));
                        //结果数据不连子表
                        if (!tableNameAndTableField.containsKey(sqlModel.getTableName())) {
                            from.leftJoin(sqlModel.getSqlTable())
                                    .on(sqlModel.getSqlTable().column(sqlModel.getForeign()),
                                            new EqualTo(mainSqlModel.getSqlTable().column(sqlModel.getRelationKey())));
                        }
                    }
                }
                QueryExpressionDSL<SelectModel>.QueryExpressionWhereBuilder childWhere = childFrom.where();
                
                OnlineProductSqlUtils.getSuperSql(childWhere, ruleQuery, sqlModelList, databaseProductName, null,
                        false);
                
                if (Objects.equals(paginationModel.getQueryType(), 0) && StringUtil.isNotEmpty(keyword)) {
                    OnlineProductSqlUtils.getSuperSql(childWhere, keyWordQuery, sqlModelList, databaseProductName, null,
                            false);
                }
                
                //逻辑删除不展示
                if (logicalDelete) {
                    childWhere.and(mainSqlModel.getSqlTable().column(TableFeildsEnum.DELETEMARK.getField()),
                            SqlBuilder.isNull());
                }
                
                // 关联表单列表转换条件
                if (param != null) {
                    SqlColumn<Object> column = mainSqlModel.getSqlTable().column(param.getFieldName());
                    if (StringUtil.isNotEmpty(param.getTableName())) {
                        column = SqlTable.of(param.getTableName()).column(param.getFieldName());
                    }
                    childWhere.and(column, SqlBuilder.isIn(param.getValueList()));
                }
                
                QueryExpressionDSL<SelectModel>.QueryExpressionWhereBuilder whereRes = from.where();
                whereRes.and(SqlTable.of(mainTable.getTable()).column(pkeyId), SqlBuilder.isIn(childWhere));
                
                //排序
                if (StringUtil.isNotEmpty(paginationModel.getSidx())) {
                    String[] split = paginationModel.getSidx().split(",");
                    List<SortSpecification> sidxList = new ArrayList<>();
                    for (String sidx : split) {
                        //目前只支持主表排序
                        if (sidx.toLowerCase().contains(KingcmaioaConst.SIDE_MARK) || sidx.toLowerCase()
                                .contains(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX)) {
                            continue;
                        }
                        SortSpecification sortSpecification;
                        if (sidx.startsWith("-")) {
                            sortSpecification = SqlBuilder.sortColumn(mainTable.getTable(),
                                    SqlTable.of(mainTable.getTable()).column(sidx.substring(1))).descending();
                        } else {
                            sortSpecification = SqlBuilder.sortColumn(mainTable.getTable(),
                                    SqlTable.of(mainTable.getTable()).column(sidx));
                        }
                        sidxList.add(sortSpecification);
                    }
                    whereRes.orderBy(sidxList);
                } else {
                    whereRes.orderBy(SqlBuilder.sortColumn(mainTable.getTable(),
                            SqlTable.of(mainTable.getTable()).column(pkeyId)).descending());
                }
                SelectStatementProvider renderRes = whereRes.build().render(RenderingStrategies.MYBATIS3);
                
                //真分页，查询类型：0-简易查询（单行，多行，数字，下拉），1-全部字段
                if (Objects.equals(paginationModel.getQueryType(), 0)) {
                    QueryExpressionDSL<SelectModel>.QueryExpressionWhereBuilder countSelect = SqlBuilder.select(
                                    SqlBuilder.countDistinct(mainSqlModel.getSqlTable().column(pkeyId)))
                            .from(mainSqlModel.getSqlTable())
                            .where()
                            .and(SqlTable.of(mainTable.getTable()).column(pkeyId), SqlBuilder.isIn(childWhere));
                    SelectStatementProvider renderCount = countSelect.build().render(RenderingStrategies.MYBATIS3);
                    long count = flowFormDataMapper.count(renderCount);
                    paginationModel.setTotal(count);
                    if (count == 0) {
                        return new ArrayList<>();
                    }
                    if (isPage) {
                        PageMethod.startPage((int) paginationModel.getCurrentPage(),
                                (int) paginationModel.getPageSize(), false);
                    }
                }
                
                //查询结果
                List<Map<String, Object>> dataList = flowFormDataMapper.selectManyMappedRows(renderRes);
                noSwapDataList = dataList.stream().map(data -> {
                    data.put(FlowFormConstant.ID, data.get(pkeyId));
                    return data;
                }).collect(Collectors.toList());
                
                //第二种 有关键字不分页
                if (Objects.equals(paginationModel.getQueryType(), 1) && StringUtil.isNotEmpty(keyword)) {
                    for (FieLdsModel fieldsModel : mainFieldModelList) {
                        if (fieldsModel.getVModel() != null) {
                            boolean b = collect.stream().anyMatch(c -> fieldsModel.getVModel().equalsIgnoreCase(c));
                            //组装为查询条件
                            if (b) {
                                VisualColumnSearchVO vo = new VisualColumnSearchVO();
                                vo.setSearchType("2");
                                vo.setVModel(fieldsModel.getVModel());
                                vo.setValue(keyword);
                                vo.setConfig(fieldsModel.getConfig());
                                boolean multiple = fieldsModel.getMultiple();
                                vo.setMultiple(multiple);
                                searchVOList.add(vo);
                            }
                        }
                    }
                    noSwapDataList = this.getSwapList(noSwapDataList, mainFieldModelList, visualDevJsonModel.getId(),
                            false);
                    
                    noSwapDataList = RelationFormUtils.getRelationListByKeyword(noSwapDataList, searchVOList);
                } else {
                    noSwapDataList = this.getSwapList(noSwapDataList, mainFieldModelList, visualDevJsonModel.getId(),
                            false);
                }
                //假分页
                if (Objects.equals(paginationModel.getQueryType(), 1) && isPage && CollectionUtils.isNotEmpty(
                        noSwapDataList)) {
                    paginationModel.setTotal(noSwapDataList.size());
                    List<List<Map<String, Object>>> partition = Lists.partition(noSwapDataList,
                            (int) paginationModel.getPageSize());
                    int i = (int) paginationModel.getCurrentPage() - 1;
                    noSwapDataList = partition.size() > i ? partition.get(i) : Collections.emptyList();
                }
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            } finally {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
        if (noSwapDataList.isEmpty()) {
            return new ArrayList<>();
        }
        return noSwapDataList;
    }
}

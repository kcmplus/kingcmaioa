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

import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.base.util.DateTimeFormatConstant;
import com.kingcmaioa.base.util.FormPublicUtils;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;

/**
 * 在线详情编辑工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/10/27
 */
@Slf4j
public class OnlineDevInfoUtils {
    
    OnlineDevInfoUtils() {
    }
    
    private static void getTreeName(Map<String, Object> dataMap, Map<String, Object> posMap, String vModel) {
        String posIds = String.valueOf(dataMap.get(vModel));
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
     * 转换数据格式(编辑页)
     *
     * @param modelList 控件
     * @param dataMap   数据
     */
    public static Map<String, Object> getInitLineData(List<FieLdsModel> modelList, Map<String, Object> dataMap,
            Map<String, Object> localCache) {
        Map<String, Object> posMap = (Map<String, Object>) localCache.get("__pos_map");
        Map<String, Object> orgTreeMap = (Map<String, Object>) localCache.get("__orgTree_map");
        Map<String, Object> userMap = (Map<String, Object>) localCache.get("__user_map");
        for (FieLdsModel swapDataVo : modelList) {
            String kingcmaioaKey = swapDataVo.getConfig().getKingcmaioaKey();
            String vModel = swapDataVo.getVModel();
            Object value = dataMap.get(vModel);
            if (value == null || ObjectUtil.isEmpty(value)) {
                continue;
            }
            switch (kingcmaioaKey) {
                case KingcmaioaKeyConsts.RATE:
                case KingcmaioaKeyConsts.SLIDER:
                    BigDecimal ratevalue = new BigDecimal(0);
                    if (dataMap.get(vModel) != null) {
                        ratevalue = new BigDecimal(dataMap.get(vModel).toString());
                    }
                    dataMap.put(vModel, ratevalue);
                    break;
                case KingcmaioaKeyConsts.UPLOADFZ:
                case KingcmaioaKeyConsts.UPLOADIMG:
                    List<Map<String, Object>> fileList = JsonUtil.getJsonToListMap(String.valueOf(value));
                    dataMap.put(vModel, fileList);
                    break;
                
                case KingcmaioaKeyConsts.DATE:
                case KingcmaioaKeyConsts.DATE_CALCULATE:
                    Long dateTime = DateTimeFormatConstant.getDateObjToLong(dataMap.get(vModel));
                    dataMap.put(vModel, dateTime != null ? dateTime : dataMap.get(vModel));
                    break;
                
                case KingcmaioaKeyConsts.SWITCH:
                    dataMap.put(vModel, value != null ? Integer.parseInt(String.valueOf(value)) : null);
                    break;
                //系统自动生成控件
                case KingcmaioaKeyConsts.CURRORGANIZE:
                case KingcmaioaKeyConsts.CURRDEPT:
                    getTreeName(dataMap, orgTreeMap, vModel);
                    break;
                case KingcmaioaKeyConsts.CURRPOSITION:
                    getTreeName(dataMap, posMap, vModel);
                    break;
                case KingcmaioaKeyConsts.CREATEUSER:
                case KingcmaioaKeyConsts.MODIFYUSER:
                    if (dataMap.get(vModel + "_kingcmaioaId") == null) {
                        dataMap.put(vModel + "_kingcmaioaId", value);
                    }
                    Object userO = userMap.get(String.valueOf(value));
                    dataMap.put(vModel, Objects.nonNull(userO) ? String.valueOf(userO) : String.valueOf(value));
                    break;
                default:
                    dataMap.put(vModel, FormPublicUtils.getDataConversion(value));
                    break;
            }
        }
        return dataMap;
    }
}

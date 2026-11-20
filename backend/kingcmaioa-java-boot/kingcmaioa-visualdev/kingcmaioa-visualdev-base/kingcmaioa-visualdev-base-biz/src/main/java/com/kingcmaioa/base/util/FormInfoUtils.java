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
package com.kingcmaioa.base.util;

import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.sql.Clob;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import static com.kingcmaioa.util.Constants.ADMIN_KEY;

/**
 * 在线详情编辑工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/10/27
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FormInfoUtils {
    
    private final ServiceBaseUtil serviceUtil;
    
    private static void setUploadList(Map<String, Object> dataMap, String vModel) {
        //数据传递-乱塞有bug强行置空
        List<Map<String, Object>> fileList = new ArrayList<>();
        try {
            fileList = JsonUtil.getJsonToListMap(dataMap.get(vModel).toString());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        dataMap.put(vModel, fileList);
    }
    
    public static void swapClob(Map<String, Object> map, String key) {
        if (map != null && map.get(key) != null && map.get(key) instanceof Clob) {
            Clob clob = (Clob) map.get(key);
            StringBuilder sb = new StringBuilder();
            // 获取CLOB字段的内容长度
            int length = 0;
            // 以流的形式读取CLOB字段的内容
            try (java.io.Reader reader = clob.getCharacterStream()) {
                length = (int) clob.length();
                char[] buffer = new char[length];
                int bytesRead;
                // 逐个字符读取并添加到字符串构建器中
                while ((bytesRead = reader.read(buffer)) != -1) {
                    sb.append(buffer, 0, bytesRead);
                }
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
            map.put(key, sb.toString());
        }
    }
    
    /**
     * 转换数据格式(编辑页)
     *
     * @param modelList 控件
     * @param dataMap   数据
     */
    public Map<String, Object> swapDataInfoType(List<FieLdsModel> modelList, Map<String, Object> dataMap) {
        dataMap = Optional.ofNullable(dataMap).orElse(new HashMap<>());
        try {
            DynamicDataSourceUtil.switchToDataSource(null);
            List<String> systemConditions = Arrays.asList(KingcmaioaKeyConsts.CURRORGANIZE, KingcmaioaKeyConsts.CURRDEPT,
                    KingcmaioaKeyConsts.CURRPOSITION);
            List<String> nullIsList = Arrays.asList(KingcmaioaKeyConsts.UPLOADFZ, KingcmaioaKeyConsts.UPLOADIMG);
            for (FieLdsModel swapDataVo : modelList) {
                String kingcmaioaKey = swapDataVo.getConfig().getKingcmaioaKey();
                String vModel = swapDataVo.getVModel();
                
                //clob字段转换
                FormInfoUtils.swapClob(dataMap, vModel);
                //获取原字段数据
                FormPublicUtils.relationGetKingcmaioaId(dataMap, kingcmaioaKey, dataMap.get(vModel), vModel);
                
                Object value = dataMap.get(vModel);
                if (value == null || ObjectUtil.isEmpty(value)) {
                    if (systemConditions.contains(kingcmaioaKey)) {
                        dataMap.put(vModel, " ");
                    }
                    if (nullIsList.contains(kingcmaioaKey)) {
                        dataMap.put(vModel, Collections.emptyList());
                    }
                    continue;
                }
                switch (kingcmaioaKey) {
                    case KingcmaioaKeyConsts.UPLOADFZ:
                    case KingcmaioaKeyConsts.UPLOADIMG:
                        setUploadList(dataMap, vModel);
                        break;
                    case KingcmaioaKeyConsts.DATE:
                    case KingcmaioaKeyConsts.DATE_CALCULATE:
                        Long dateTime = DateTimeFormatConstant.getDateObjToLong(dataMap.get(vModel));
                        dataMap.put(vModel, dateTime != null ? dateTime : dataMap.get(vModel));
                        break;
                    case KingcmaioaKeyConsts.CREATETIME:
                    case KingcmaioaKeyConsts.MODIFYTIME:
                        String pattern = DateTimeFormatConstant.YEAR_MONTH_DHMS;
                        Long time = DateTimeFormatConstant.getDateObjToLong(dataMap.get(vModel));
                        dataMap.put(vModel, time != null ? DateUtil.dateToString(new Date(time), pattern) : "");
                        break;
                    case KingcmaioaKeyConsts.SWITCH:
                    case KingcmaioaKeyConsts.SLIDER:
                    case KingcmaioaKeyConsts.RATE:
                    case KingcmaioaKeyConsts.CALCULATE:
                    case KingcmaioaKeyConsts.NUM_INPUT:
                        dataMap.put(vModel, value != null ? new BigDecimal(
                                new BigDecimal(String.valueOf(value)).stripTrailingZeros().toPlainString()) : null);
                        break;
                    case KingcmaioaKeyConsts.CURRPOSITION:
                        String posName = serviceUtil.getPositionName(String.valueOf(value));
                        dataMap.put(vModel, StringUtil.isNotEmpty(posName) ? posName : value);
                        break;
                    
                    case KingcmaioaKeyConsts.CREATEUSER:
                    case KingcmaioaKeyConsts.MODIFYUSER:
                        UserEntity userEntity = serviceUtil.getUserInfo(String.valueOf(value));
                        String userValue;
                        if (Objects.nonNull(userEntity)) {
                            userValue = userEntity.getAccount().equalsIgnoreCase(ADMIN_KEY) ? "管理员/" + ADMIN_KEY
                                    : userEntity.getRealName() + "/" + userEntity.getAccount();
                        } else {
                            userValue = String.valueOf(value);
                        }
                        dataMap.put(vModel, userValue);
                        break;
                    case KingcmaioaKeyConsts.CURRORGANIZE:
                        String orgName = serviceUtil.getOrganizeName(String.valueOf(value));
                        dataMap.put(vModel, StringUtil.isNotEmpty(orgName) ? orgName : value);
                        break;
                    case KingcmaioaKeyConsts.COM_INPUT:
                    case KingcmaioaKeyConsts.TEXTAREA:
                        if (dataMap.get(vModel) != null) {
                            dataMap.put(vModel, String.valueOf(dataMap.get(vModel)));
                        }
                        break;
                    default:
                        dataMap.put(vModel, FormPublicUtils.getDataConversion(value));
                        break;
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new DataException(e.getMessage());
        } finally {
            DynamicDataSourceUtil.clearSwitchDataSource();
        }
        return dataMap;
    }
}

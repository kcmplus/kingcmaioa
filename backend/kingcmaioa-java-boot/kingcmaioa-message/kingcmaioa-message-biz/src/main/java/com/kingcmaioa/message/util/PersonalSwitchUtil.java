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
package com.kingcmaioa.message.util;

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.base.model.businesscategory.ReceiveListVo;
import com.kingcmaioa.base.model.businesscategory.ReceiveVo;
import com.kingcmaioa.message.mapper.MsgReceiveMapper;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 个人开关信息获取
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/6/26 17:52:49
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PersonalSwitchUtil {
    
    private final MsgReceiveMapper receiveMapper;
    
    /**
     * 获取全局开关
     *
     * @param category
     * @return
     */
    public Map<String, Boolean> getGlobalSwitch(String category) {
        Map<String, Boolean> res = new HashMap<>();
        // 全局开关获取
        Map<String, ReceiveVo> globalSwitch = receiveMapper.getListByType(0)
                .stream()
                .collect(Collectors.toMap(ReceiveVo::getCategory, t -> t));
        if (StringUtil.isNotEmpty(category) && category.contains("[")) {
            List<String> jsonToList = JsonUtil.getJsonToList(category, String.class);
            if (CollUtil.isNotEmpty(jsonToList)) {
                category = jsonToList.get(jsonToList.size() - 1);
            }
        }
        // 全局配置这个开关（没有说明就是默认开）
        ReceiveVo thisSwitch = globalSwitch.get(category);
        Boolean value = true;
        if (thisSwitch != null) {
            // 业务类别开关被关闭
            if (!Objects.equals(thisSwitch.getEnabledMark(), 1)) {
                value = false;
            } else {
                List<ReceiveListVo> hasSaveList = JsonUtil.getJsonToList(thisSwitch.getChannels(), ReceiveListVo.class);
                for (ReceiveListVo receiveListVo : hasSaveList) {
                    res.put(receiveListVo.getEnCode(), receiveListVo.getIsCheck());
                }
            }
        }
        // 给默认值
        for (int i = 1; i <= 8; i++) {
            res.putIfAbsent("" + i, value);
        }
        return res;
    }
    
    public Map<String, Map<String, Boolean>> getPersonSwitch(String category, List<String> userIds) {
        Map<String, Map<String, Boolean>> map = new HashMap<>();
        for (String userId : userIds) {
            Map<String, Boolean> res = new HashMap<>();
            // 个人开关获取
            Map<String, ReceiveVo> personSwitch = receiveMapper.getListByCreateUser(userId)
                    .stream()
                    .collect(Collectors.toMap(ReceiveVo::getCategory, t -> t));
            if (StringUtil.isNotEmpty(category) && category.contains("[")) {
                List<String> jsonToList = JsonUtil.getJsonToList(category, String.class);
                if (CollUtil.isNotEmpty(jsonToList)) {
                    category = jsonToList.get(jsonToList.size() - 1);
                }
            }
            // 个人有配置这个开关（没有说明就是默认开）
            ReceiveVo thisSwitch = personSwitch.get(category);
            Boolean value = true;
            if (thisSwitch != null) {
                // 业务类别开关被关闭
                if (!Objects.equals(thisSwitch.getEnabledMark(), 1)) {
                    value = false;
                } else {
                    List<ReceiveListVo> hasSaveList = JsonUtil.getJsonToList(thisSwitch.getChannels(),
                            ReceiveListVo.class);
                    for (ReceiveListVo receiveListVo : hasSaveList) {
                        res.put(receiveListVo.getEnCode(), receiveListVo.getIsCheck());
                    }
                }
            }
            // 给默认值
            for (int i = 1; i <= 8; i++) {
                res.putIfAbsent("" + i, value);
            }
            map.put(userId, res);
        }
        return map;
    }
}

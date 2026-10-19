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
package com.kingcmaioa.permission.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.permission.entity.CodeNumEntity;
import com.kingcmaioa.permission.mapper.CodeNumMapper;
import com.kingcmaioa.permission.service.CodeNumService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.RandomUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * 编码获取服务
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/2/28 11:16:06
 */
@Service
public class CodeNumServiceImpl extends SuperServiceImpl<CodeNumMapper, CodeNumEntity> implements CodeNumService {
    
    private static final Lock REENTRANT_LOCK = new ReentrantLock();
    
    @Override
    public Integer getNumByType(String type, Integer times) {
        try {
            REENTRANT_LOCK.lock();
            CodeNumEntity codeNumEntity;
            Integer num = 1;
            Integer dateValue = Integer.parseInt(DateUtil.nowDateTime().substring(0, 8));
            
            QueryWrapper<CodeNumEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().eq(CodeNumEntity::getType, type);
            List<CodeNumEntity> list = this.list(wrapper);
            if (!list.isEmpty()) {
                codeNumEntity = list.get(0);
                if (Objects.equals(dateValue, codeNumEntity.getDateValue())) {
                    num = codeNumEntity.getNum();
                }
            } else {
                codeNumEntity = new CodeNumEntity();
                codeNumEntity.setId(RandomUtil.uuId());
                
            }
            codeNumEntity.setType(type);
            codeNumEntity.setDateValue(dateValue);
            codeNumEntity.setNum(num + times);
            this.saveOrUpdate(codeNumEntity);
            return num;
        } finally {
            REENTRANT_LOCK.unlock();
        }
    }
    
    @Override
    public List<String> getCode(String type, Integer num) {
        Integer value = this.getNumByType(type, num);
        List<String> list = new ArrayList<>();
        for (int n = 0; n < num; n++) {
            String numStr = String.format("%06d", value + n);
            String sb = type + DateUtil.nowDateTime().substring(0, 8) + numStr;
            list.add(sb);
        }
        return list;
    }
    
    @Override
    public String getCodeOnce(String type) {
        return this.getCode(type, 1).get(0);
    }
    
    @Override
    public String getCodeFunction(Supplier<String> getCode, Predicate<String> existCode) {
        return Stream.generate(getCode)
                .filter(code -> !existCode.test(code))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("无法获取唯一编码"));
    }
}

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
package com.kingcmaioa.scheduletask.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxl.job.admin.core.model.XxlJobRegistry;
import com.xxl.job.admin.dao.XxlJobRegistryDao;
import com.kingcmaioa.scheduletask.service.XxlJobRegistryService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class XxlJobRegistryServiceImpl extends ServiceImpl<XxlJobRegistryDao, XxlJobRegistry> implements XxlJobRegistryService {
    @Override
    public List<String> findDead(int timeout, Date nowTime) {
        QueryWrapper<XxlJobRegistry> queryWrapper = new QueryWrapper<>();
        // 计算时间
        Date date = new Date(nowTime.getTime() - timeout * 1000L);
        queryWrapper.lambda().lt(XxlJobRegistry::getUpdateTime, date);
        return this.list(queryWrapper).stream().map(XxlJobRegistry::getId).collect(Collectors.toList());
    }

    @Override
    public int removeDead(List<String> ids) {
        if (ids.size() > 0) {
            QueryWrapper<XxlJobRegistry> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(XxlJobRegistry::getId, ids);
            return this.remove(queryWrapper) ? 1 : 0;
        }
        return 0;
    }

    @Override
    public List<XxlJobRegistry> findAll(int timeout, Date nowTime) {
        QueryWrapper<XxlJobRegistry> queryWrapper = new QueryWrapper<>();
        // 计算时间
        Date date = new Date(nowTime.getTime() - timeout * 1000L);
        queryWrapper.lambda().gt(XxlJobRegistry::getUpdateTime, date);
        return this.list(queryWrapper);
    }

    @Override
    public int registryUpdate(String registryGroup, String registryKey, String registryValue, Date updateTime) {
        UpdateWrapper<XxlJobRegistry> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(XxlJobRegistry::getRegistryGroup, registryGroup);
        updateWrapper.lambda().eq(XxlJobRegistry::getRegistryKey, registryKey);
        updateWrapper.lambda().eq(XxlJobRegistry::getRegistryValue, registryValue);
        updateWrapper.lambda().set(XxlJobRegistry::getUpdateTime, updateTime);
        return this.update(updateWrapper) ? 1 : 0;
    }

    @Override
    public int registrySave(String registryGroup, String registryKey, String registryValue, Date updateTime) {
        XxlJobRegistry xxlJobRegistry = new XxlJobRegistry();
        xxlJobRegistry.setRegistryGroup(registryGroup);
        xxlJobRegistry.setRegistryKey(registryKey);
        xxlJobRegistry.setRegistryValue(registryValue);
        xxlJobRegistry.setUpdateTime(updateTime);
        return this.save(xxlJobRegistry) ? 1 : 0;
    }

    @Override
    public int registryDelete(String registryGroup, String registryKey, String registryValue) {
        QueryWrapper<XxlJobRegistry> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobRegistry::getRegistryGroup, registryGroup);
        queryWrapper.lambda().eq(XxlJobRegistry::getRegistryKey, registryKey);
        queryWrapper.lambda().eq(XxlJobRegistry::getRegistryValue, registryValue);
        return this.remove(queryWrapper) ? 1 : 0;
    }
}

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
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.entity.EmailConfigEntity;
import com.kingcmaioa.base.entity.SysConfigEntity;
import com.kingcmaioa.base.mapper.SysconfigMapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.model.mail.MailAccount;
import com.kingcmaioa.message.model.mail.Pop3Util;
import com.kingcmaioa.message.model.mail.SmtpUtil;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.util.CacheKeyUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 系统配置
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
@RequiredArgsConstructor
public class SysconfigServiceImpl extends SuperServiceImpl<SysconfigMapper, SysConfigEntity>
        implements SysconfigService {
    
    public static final String SYS_CONFIG = "SysConfig";
    
    public static final String MP_CONFIG = "MPConfig";
    
    public static final String QYH_CONFIG = "QYHConfig";
    
    private final RedisUtil redisUtil;
    
    private final Pop3Util pop3Util;
    
    @Override
    public List<SysConfigEntity> getList(String type) {
        return baseMapper.getList(type);
    }
    
    @Override
    public BaseSystemInfo getWeChatInfo() {
        Map<String, String> objModel = new HashMap<>(16);
        List<SysConfigEntity> list = this.getList("WeChat");
        for (SysConfigEntity entity : list) {
            objModel.put(entity.getFkey(), entity.getValue());
        }
        return JsonUtil.getJsonToBean(objModel, BaseSystemInfo.class);
    }
    
    @Override
    public BaseSystemInfo getSysInfo() {
        String cacheKey = CacheKeyUtil.getSystemInfo();
        if (redisUtil.hasKey(cacheKey)) {
            return redisUtil.get(cacheKey);
        }
        Map<String, String> objModel = new HashMap<>(16);
        List<SysConfigEntity> list = this.getList(SYS_CONFIG);
        for (SysConfigEntity entity : list) {
            objModel.put(entity.getFkey(), entity.getValue());
        }
        BaseSystemInfo baseSystemInfo = JsonUtil.getJsonToBean(objModel, BaseSystemInfo.class);
        redisUtil.set(cacheKey, baseSystemInfo);
        return baseSystemInfo;
    }
    
    @Override
    @DSTransactional
    public void save(List<SysConfigEntity> entitys) {
        String cacheKey = CacheKeyUtil.getSystemInfo();
        redisUtil.del(cacheKey);
        this.baseMapper.deleteFig();
        for (SysConfigEntity entity : entitys) {
            entity.setCategory(SYS_CONFIG);
            this.baseMapper.insert(entity);
        }
    }
    
    @Override
    @DSTransactional
    public boolean saveMp(List<SysConfigEntity> entitys) {
        String cacheKey = CacheKeyUtil.getWechatConfig();
        int flag = 0;
        redisUtil.del(cacheKey);
        this.baseMapper.deleteMpFig();
        for (SysConfigEntity entity : entitys) {
            entity.setCategory(MP_CONFIG);
            if (this.baseMapper.insert(entity) > 0) {
                flag++;
            }
        }
        return entitys.size() == flag;
    }
    
    @Override
    @DSTransactional
    public void saveQyh(List<SysConfigEntity> entitys) {
        String cacheKey = CacheKeyUtil.getWechatConfig();
        redisUtil.del(cacheKey);
        this.baseMapper.deleteQyhFig();
        for (SysConfigEntity entity : entitys) {
            entity.setCategory(QYH_CONFIG);
            this.baseMapper.insert(entity);
        }
    }
    
    @Override
    public String checkLogin(EmailConfigEntity configEntity) {
        MailAccount mailAccount = new MailAccount();
        mailAccount.setAccount(configEntity.getAccount());
        mailAccount.setPassword(configEntity.getPassword());
        mailAccount.setPop3Host(configEntity.getPop3Host());
        mailAccount.setPop3Port(configEntity.getPop3Port());
        mailAccount.setSmtpHost(configEntity.getSmtpHost());
        mailAccount.setSmtpPort(configEntity.getSmtpPort());
        mailAccount.setSsl("1".equals(String.valueOf(configEntity.getEmailSsl())));
        if (mailAccount.getSmtpHost() != null) {
            return SmtpUtil.checkConnected(mailAccount);
        }
        if (mailAccount.getPop3Host() != null) {
            return pop3Util.checkConnected(mailAccount);
        }
        return "false";
    }
    
    @Override
    public String getValueByKey(String keyStr) {
        QueryWrapper<SysConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysConfigEntity::getFkey, keyStr);
        List<SysConfigEntity> list = list(queryWrapper);
        if (CollUtil.isNotEmpty(list)) {
            return list.get(0).getValue();
        }
        return null;
    }
    
    @Override
    public SocialsSysConfig getSocialsConfig() {
        String cacheKey = CacheKeyUtil.getSocialsConfig();
        if (redisUtil.hasKey(cacheKey)) {
            return redisUtil.get(cacheKey);
        }
        Map<String, String> objModel = new HashMap<>();
        QueryWrapper<SysConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysConfigEntity::getCategory, "SocialsConfig");
        List<SysConfigEntity> configList = this.list(queryWrapper);
        for (SysConfigEntity entity : configList) {
            objModel.put(entity.getFkey(), entity.getValue());
        }
        SocialsSysConfig config = JsonUtil.getJsonToBean(objModel, SocialsSysConfig.class);
        redisUtil.set(cacheKey, config);
        return config;
    }
    
    @Override
    public void saveSocials(List<SysConfigEntity> entitys) {
        String cacheKey = CacheKeyUtil.getSocialsConfig();
        redisUtil.del(cacheKey);
        QueryWrapper<SysConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysConfigEntity::getCategory, "SocialsConfig");
        this.remove(queryWrapper);
        for (SysConfigEntity entity : entitys) {
            this.baseMapper.insert(entity);
        }
    }
    
    @Override
    public void saveDepartment(String type, String department) {
        SysConfigEntity sysConfigEntity = new SysConfigEntity();
        LambdaQueryWrapper<SysConfigEntity> wrapper = new LambdaQueryWrapper<>();
        if (type.equals(MessageEnum.DING.getCode())) {
            wrapper.eq(SysConfigEntity::getFkey, "dingDepartment");
            sysConfigEntity = baseMapper.selectOne(wrapper);
            sysConfigEntity.setValue(department);
        } else if (type.equals(MessageEnum.LARK.getCode())) {
            wrapper.eq(SysConfigEntity::getFkey, "qyhDepartment");
            sysConfigEntity = baseMapper.selectOne(wrapper);
            sysConfigEntity.setValue(department);
        } else if (type.equals(MessageEnum.WECHAT_MESSAGE.getCode())) {
            wrapper.eq(SysConfigEntity::getFkey, "fsDepartment");
            sysConfigEntity = baseMapper.selectOne(wrapper);
            sysConfigEntity.setValue(department);
        }
        this.saveSocials(ImmutableList.of(sysConfigEntity));
    }
    
    @Override
    public SocialsSysConfig getSysConfig() {
        Map<String, String> objModel = new HashMap<>();
        QueryWrapper<SysConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysConfigEntity::getCategory, "SysConfig");
        List<SysConfigEntity> configList = this.list(queryWrapper);
        for (SysConfigEntity entity : configList) {
            objModel.put(entity.getFkey(), entity.getValue());
        }
        return JsonUtil.getJsonToBean(objModel, SocialsSysConfig.class);
    }
}

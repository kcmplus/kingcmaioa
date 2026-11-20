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

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.SmsModel;
import com.kingcmaioa.base.entity.SmsTemplateEntity;
import com.kingcmaioa.base.entity.SysConfigEntity;
import com.kingcmaioa.base.mapper.SmsTemplateMapper;
import com.kingcmaioa.base.service.SmsTemplateService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 * @description 针对表【base_sms_template】的数据库操作Service实现
 * @createDate 2021-12-09 10:12:52
 */
@Service
@RequiredArgsConstructor
public class SmsTemplateServiceImpl extends SuperServiceImpl<SmsTemplateMapper, SmsTemplateEntity>
        implements SmsTemplateService {
    
    private final SysconfigService sysconfigService;
    
    @Override
    public List<SmsTemplateEntity> getList(String keyword) {
        return this.baseMapper.getList(keyword);
    }
    
    @Override
    public List<SmsTemplateEntity> getList(Pagination pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public SmsTemplateEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(SmsTemplateEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, SmsTemplateEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(SmsTemplateEntity entity) {
        this.removeById(entity.getId());
    }
    
    @Override
    public boolean isExistByTemplateName(String templateName, String id) {
        return this.baseMapper.isExistByTemplateName(templateName, id);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    public SmsModel getSmsConfig() {
        // 得到系统配置
        List<SysConfigEntity> configList = sysconfigService.getList("SysConfig");
        Map<String, String> objModel = new HashMap<>(16);
        for (SysConfigEntity entity : configList) {
            objModel.put(entity.getFkey(), entity.getValue());
        }
        return JsonUtil.getJsonToBean(objModel, SmsModel.class);
    }
    
}





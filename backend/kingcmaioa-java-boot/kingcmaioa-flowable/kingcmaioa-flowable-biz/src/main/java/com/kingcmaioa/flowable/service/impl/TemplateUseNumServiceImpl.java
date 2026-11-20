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
package com.kingcmaioa.flowable.service.impl;

import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.flowable.entity.TemplateUseNumEntity;
import com.kingcmaioa.flowable.mapper.TemplateUseNumMapper;
import com.kingcmaioa.flowable.model.template.TemplateUseNumVo;
import com.kingcmaioa.flowable.service.TemplateUseNumService;
import com.kingcmaioa.flowable.util.ServiceUtil;
import com.kingcmaioa.util.context.RequestContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TemplateUseNumServiceImpl extends SuperServiceImpl<TemplateUseNumMapper, TemplateUseNumEntity>
        implements TemplateUseNumService {
    
    private final ServiceUtil serviceUtil;
    
    @Override
    public Boolean insertOrUpdateUseNum(String templateId) {
        return this.baseMapper.insertOrUpdateUseNum(templateId);
    }
    
    @Override
    public void deleteUseNum(String templateId, String userId) {
        this.baseMapper.deleteUseNum(templateId, userId);
    }
    
    @Override
    public List<TemplateUseNumVo> getMenuUseNum(int i, List<String> authFlowList) {
        String systemId = serviceUtil.getSystemCodeById(RequestContext.getAppCode());
        List<TemplateUseNumVo> list = this.baseMapper.getMenuUseNum(i, authFlowList, systemId);
        List<String> sysIds = list.stream().map(TemplateUseNumVo::getSystemId).collect(Collectors.toList());
        Map<String, SystemEntity> sysMap = serviceUtil.getSystemList(sysIds)
                .stream()
                .collect(Collectors.toMap(SystemEntity::getId, t -> t));
        for (TemplateUseNumVo item : list) {
            SystemEntity sysInfo = sysMap.get(item.getSystemId());
            item.setSystemName(sysInfo != null ? sysInfo.getFullName() : "");
        }
        return list;
    }
    
}

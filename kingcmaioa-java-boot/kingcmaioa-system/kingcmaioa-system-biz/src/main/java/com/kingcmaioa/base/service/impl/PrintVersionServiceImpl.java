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

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.kingcmaioa.base.entity.DataSetRelationEntity;
import com.kingcmaioa.base.entity.PrintVersionEntity;
import com.kingcmaioa.base.mapper.DataSetRelationMapper;
import com.kingcmaioa.base.mapper.PrintVersionMapper;
import com.kingcmaioa.base.model.print.PrintDevFormDTO;
import com.kingcmaioa.base.service.PrintVersionService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.emnus.DataSetTypeEnum;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/6 14:07:11
 */
@Service
@RequiredArgsConstructor
public class PrintVersionServiceImpl extends SuperServiceImpl<PrintVersionMapper, PrintVersionEntity>
        implements PrintVersionService {
    
    private final DataSetRelationMapper dataSetRelationMapper;
    
    @Override
    @DSTransactional
    public void create(PrintDevFormDTO dto) {
        PrintVersionEntity entity = JsonUtil.getJsonToBean(dto, PrintVersionEntity.class);
        entity.setTemplateId(dto.getId());
        this.baseMapper.create(entity);
        //数据集创建
        dataSetRelationMapper.saveRelation(dto.getDataSetList(), entity.getId(), DataSetTypeEnum.PRINT_VER.getCode());
    }
    
    @Override
    public List<PrintVersionEntity> getList(String templateId) {
        return this.baseMapper.getList(templateId);
    }
    
    @Override
    public String copyVersion(String versionId) {
        PrintVersionEntity entity = this.getById(versionId);
        PrintVersionEntity versionEntity = BeanUtil.copyProperties(entity, PrintVersionEntity.class);
        String newVersionId = RandomUtil.uuId();
        versionEntity.setId(newVersionId);
        List<PrintVersionEntity> verList = getList(entity.getTemplateId());
        int version = verList.stream().map(PrintVersionEntity::getVersion).max(Comparator.naturalOrder()).orElse(0) + 1;
        versionEntity.setVersion(version);
        versionEntity.setState(0);
        versionEntity.setSortCode(0L);
        versionEntity.setCreatorTime(new Date());
        versionEntity.setCreatorUserId(UserProvider.getUser().getUserId());
        versionEntity.setLastModifyTime(null);
        versionEntity.setLastModifyUserId(null);
        //数据集查询
        List<DataSetRelationEntity> list = dataSetRelationMapper.getListByObjectId(versionId);
        //数据集创建
        dataSetRelationMapper.saveRelation(
                list.stream().map(DataSetRelationEntity::getInterfaceId).collect(Collectors.toList()), newVersionId,
                DataSetTypeEnum.PRINT_VER.getCode());
        this.save(versionEntity);
        return newVersionId;
    }
    
    @Override
    public void removeByTemplateId(String templateId) {
        List<PrintVersionEntity> list = this.getList(templateId);
        for (PrintVersionEntity item : list) {
            this.removeById(item);
        }
    }
}

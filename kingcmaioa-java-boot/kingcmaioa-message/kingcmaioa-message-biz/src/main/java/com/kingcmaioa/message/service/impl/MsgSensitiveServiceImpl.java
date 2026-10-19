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
package com.kingcmaioa.message.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.MsgSensitiveEntity;
import com.kingcmaioa.message.mapper.MsgSensitiveMapper;
import com.kingcmaioa.message.model.msgsensitive.MsgSensitiveCrModel;
import com.kingcmaioa.message.model.msgsensitive.MsgSensitiveVo;
import com.kingcmaioa.message.model.msgsensitive.PaginationSensitive;
import com.kingcmaioa.message.service.MsgSensitiveService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author YinMai
 */
@Service
public class MsgSensitiveServiceImpl extends SuperServiceImpl<MsgSensitiveMapper, MsgSensitiveEntity>
        implements MsgSensitiveService {
    
    @Override
    public List<MsgSensitiveVo> getList(PaginationSensitive pagination) {
        
        QueryWrapper<MsgSensitiveEntity> queryWrapper = new QueryWrapper<>();
        if (!StringUtil.isEmpty(pagination.getKeyword())) {
            
            queryWrapper.lambda()
                    .and(t -> t.like(MsgSensitiveEntity::getReplaceText, pagination.getKeyword())
                            .or()
                            .like(MsgSensitiveEntity::getSensitiveWord, pagination.getKeyword()));
        }
        if (pagination.getEnabledMark() != null) {
            
            queryWrapper.lambda().eq(MsgSensitiveEntity::getEnabledMark, pagination.getEnabledMark());
        }
        // 排序
        queryWrapper.lambda()
                .orderByAsc(SuperExtendEntity::getSortCode)
                .orderByDesc(MsgSensitiveEntity::getCreatorTime);
        
        Page<MsgSensitiveEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<MsgSensitiveEntity> userPage = baseMapper.selectPage(page, queryWrapper);
        return pagination.setData(userPage.getRecords(), userPage.getTotal())
                .stream()
                .map(t -> JsonUtil.getJsonToBean(t, MsgSensitiveVo.class))
                .collect(Collectors.toList());
    }
    
    @Override
    public MsgSensitiveVo getInfo(String id) {
        LambdaQueryWrapper<MsgSensitiveEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MsgSensitiveEntity::getId, id);
        MsgSensitiveEntity entity = baseMapper.selectOne(wrapper);
        return JsonUtil.getJsonToBean(entity, MsgSensitiveVo.class);
    }
    
    @Override
    public void deleteById(String id) {
        baseMapper.deleteById(id);
    }
    
    @Override
    public void updateByModel(MsgSensitiveCrModel model) {
        String id = model.getId();
        checkWord(model.getSensitiveWord(), model.getId());
        MsgSensitiveEntity entity = baseMapper.getById(id);
        BeanUtils.copyProperties(model, entity);
        baseMapper.updateById(entity);
    }
    
    @Override
    public void add(MsgSensitiveCrModel model) {
        MsgSensitiveEntity jsonToBean = JsonUtil.getJsonToBean(model, MsgSensitiveEntity.class);
        checkWord(model.getSensitiveWord(), null);
        jsonToBean.setId(RandomUtil.uuId());
        baseMapper.insert(jsonToBean);
    }
    
    private void checkWord(String sensitiveWord, String id) {
        LambdaQueryWrapper<MsgSensitiveEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MsgSensitiveEntity::getSensitiveWord, sensitiveWord);
        if (StringUtils.isNotEmpty(id)) {
            wrapper.ne(MsgSensitiveEntity::getId, id);
        }
        Long l = baseMapper.selectCount(wrapper);
        if (l > 0) {
            throw new DataException("敏感词内容已存在");
        }
    }
}

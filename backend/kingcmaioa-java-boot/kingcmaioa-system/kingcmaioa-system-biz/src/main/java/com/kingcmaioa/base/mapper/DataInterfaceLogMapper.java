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
package com.kingcmaioa.base.mapper;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.DataInterfaceLogEntity;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.model.interfaceoauth.PaginationIntrfaceLog;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.IpUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

/**
 * 数据接口调用日志
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-06-03
 */
@Mapper
public interface DataInterfaceLogMapper extends SuperMapper<DataInterfaceLogEntity> {
    
    default void create(DataSetEntity dataSetEntity, Integer invokWasteTime, String appId, String invokType) {
        DataInterfaceLogEntity entity = new DataInterfaceLogEntity();
        entity.setId(RandomUtil.uuId());
        entity.setInvokTime(DateUtil.getNowDate());
        UserInfo user = UserProvider.getUser();
        if (user != null && user.getUserName() != null) {
            entity.setUserId(user.getUserName() + "/" + user.getUserAccount());
        }
        if (dataSetEntity != null) {
            entity.setFullName(dataSetEntity.getFullName());
            entity.setEnCode(dataSetEntity.getEnCode());
        }
        entity.setInvokIp(IpUtil.getIpAddr());
        entity.setInvokType(invokType);
        entity.setInvokDevice(ServletUtil.getUserAgent());
        entity.setInvokWasteTime(invokWasteTime);
        entity.setInvokUrl(ServletUtil.getRequest().getRequestURI());
        entity.setOauthAppId(appId);
        this.insert(entity);
    }
    
    default List<DataInterfaceLogEntity> getList(String appId, PaginationIntrfaceLog pagination) {
        QueryWrapper<DataInterfaceLogEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DataInterfaceLogEntity::getOauthAppId, appId);
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            queryWrapper.lambda()
                    .and(t -> t.like(DataInterfaceLogEntity::getUserId, pagination.getKeyword())
                            .or()
                            .like(DataInterfaceLogEntity::getInvokIp, pagination.getKeyword())
                            .or()
                            .like(DataInterfaceLogEntity::getInvokUrl, pagination.getKeyword())
                            .or()
                            .like(DataInterfaceLogEntity::getFullName, pagination.getKeyword())
                            .or()
                            .like(DataInterfaceLogEntity::getEnCode, pagination.getKeyword()));
        }
        //日期范围（近7天、近1月、近3月、自定义）
        if (ObjectUtil.isNotEmpty(pagination.getStartTime()) && ObjectUtil.isNotEmpty(pagination.getEndTime())) {
            queryWrapper.lambda()
                    .between(DataInterfaceLogEntity::getInvokTime, new Date(pagination.getStartTime()),
                            new Date(pagination.getEndTime()));
        }
        // 排序
        queryWrapper.lambda().orderByDesc(DataInterfaceLogEntity::getInvokTime);
        Page<DataInterfaceLogEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<DataInterfaceLogEntity> iPage = this.selectPage(page, queryWrapper);
        return pagination.setData(iPage.getRecords(), page.getTotal());
    }
}

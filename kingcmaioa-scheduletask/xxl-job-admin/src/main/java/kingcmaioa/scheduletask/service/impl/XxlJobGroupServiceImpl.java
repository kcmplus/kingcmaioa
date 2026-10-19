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
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxl.job.admin.dao.XxlJobGroupDao;
import com.kingcmaioa.scheduletask.entity.XxlJobGroup;
import com.kingcmaioa.scheduletask.service.XxlJobGroupService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class XxlJobGroupServiceImpl extends ServiceImpl<XxlJobGroupDao, XxlJobGroup> implements XxlJobGroupService {

    @Override
    public List<XxlJobGroup> findAll() {
        QueryWrapper<XxlJobGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().orderByAsc(XxlJobGroup::getAppname)
                .orderByAsc(XxlJobGroup::getTitle)
                .orderByAsc(XxlJobGroup::getId);
        return this.list(queryWrapper);
    }

    @Override
    public List<XxlJobGroup> findByAddressType(int addressType) {
        QueryWrapper<XxlJobGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobGroup::getAddressType, addressType);
        queryWrapper.lambda().orderByAsc(XxlJobGroup::getAppname)
                .orderByAsc(XxlJobGroup::getTitle)
                .orderByAsc(XxlJobGroup::getId);
        return this.list(queryWrapper);
    }

    @Override
    public int create(XxlJobGroup xxlJobGroup) {
        return this.save(xxlJobGroup) ? 1 : 0;
    }

    @Override
    public int update(XxlJobGroup xxlJobGroup) {
        return this.updateById(xxlJobGroup) ? 1 : 0;
    }

    @Override
    public int remove(String id) {
        return this.removeById(id) ? 1 : 0;
    }

    @Override
    public XxlJobGroup load(String id) {
        QueryWrapper<XxlJobGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobGroup::getId, id);
        return this.getOne(queryWrapper);
    }

    @Override
    public List<XxlJobGroup> pageList(int offset, int pagesize, String appname, String title) {
        QueryWrapper<XxlJobGroup> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasLength(appname)) {
            queryWrapper.lambda().like(XxlJobGroup::getAppname, appname);
        }
        if (StringUtils.hasLength(title)) {
            queryWrapper.lambda().like(XxlJobGroup::getTitle, title);
        }
        queryWrapper.lambda().orderByAsc(XxlJobGroup::getAppname)
                .orderByAsc(XxlJobGroup::getTitle)
                .orderByAsc(XxlJobGroup::getId);
        Page<XxlJobGroup> page = new Page<>(offset/pagesize + 1, pagesize);
        IPage<XxlJobGroup> iPage = this.page(page, queryWrapper);
        return iPage.getRecords();
    }

    @Override
    public long pageListCount(int offset, int pagesize, String appname, String title) {
        QueryWrapper<XxlJobGroup> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasLength(appname)) {
            queryWrapper.lambda().like(XxlJobGroup::getAppname, appname);
        }
        if (StringUtils.hasLength(title)) {
            queryWrapper.lambda().like(XxlJobGroup::getTitle, title);
        }
        return this.count(queryWrapper);
    }

    @Override
    public List<XxlJobGroup> findByAppname(String appname) {
        QueryWrapper<XxlJobGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobGroup::getAppname, appname);
        return this.list(queryWrapper);
    }

    @Override
    public int updateByAppname(XxlJobGroup xxlJobGroup) {
        UpdateWrapper<XxlJobGroup> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(XxlJobGroup::getAppname, xxlJobGroup.getAppname());
        updateWrapper.lambda().set(XxlJobGroup::getTitle, xxlJobGroup.getTitle());
        updateWrapper.lambda().set(XxlJobGroup::getAddressType, xxlJobGroup.getAddressType());
        updateWrapper.lambda().set(XxlJobGroup::getAddressList, xxlJobGroup.getAddressList());
        updateWrapper.lambda().set(XxlJobGroup::getUpdateTime, xxlJobGroup.getUpdateTime());
        return this.update(updateWrapper) ? 1 : 0;
    }
}

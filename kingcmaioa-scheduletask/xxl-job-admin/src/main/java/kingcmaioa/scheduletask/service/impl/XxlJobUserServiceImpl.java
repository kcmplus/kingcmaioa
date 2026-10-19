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
import com.xxl.job.admin.core.model.XxlJobUser;
import com.xxl.job.admin.dao.XxlJobUserDao;
import com.kingcmaioa.scheduletask.service.XxlJobUserService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class XxlJobUserServiceImpl extends ServiceImpl<XxlJobUserDao, XxlJobUser> implements XxlJobUserService {
    
    @Override
    public List<XxlJobUser> pageList(int offset, int pagesize, String username, int role) {
        QueryWrapper<XxlJobUser> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasLength(username)) {
            queryWrapper.lambda().like(XxlJobUser::getUsername, username);
        }
        if (role > -1) {
            queryWrapper.lambda().eq(XxlJobUser::getRole, role);
        }
        queryWrapper.lambda().orderByAsc(XxlJobUser::getUsername);
        Page<XxlJobUser> page = new Page<>(offset / pagesize + 1, pagesize);
        IPage<XxlJobUser> iPage = this.page(page, queryWrapper);
        return iPage.getRecords();
    }
    
    @Override
    public int pageListCount(int offset, int pagesize, String username, int role) {
        QueryWrapper<XxlJobUser> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasLength(username)) {
            queryWrapper.lambda().like(XxlJobUser::getUsername, username);
        }
        if (role > -1) {
            queryWrapper.lambda().eq(XxlJobUser::getRole, role);
        }
        queryWrapper.lambda().orderByAsc(XxlJobUser::getUsername);
        return this.list(queryWrapper).size();
    }
    
    @Override
    public XxlJobUser loadByUserName(String username) {
        QueryWrapper<XxlJobUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobUser::getUsername, username);
        return this.getOne(queryWrapper);
    }
    
    @Override
    public int create(XxlJobUser xxlJobUser) {
        return this.save(xxlJobUser) ? 1 : 0;
    }
    
    @Override
    public int update(XxlJobUser xxlJobUser) {
        UpdateWrapper<XxlJobUser> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(XxlJobUser::getId, xxlJobUser.getId());
        if (StringUtils.hasLength(xxlJobUser.getPassword())) {
            updateWrapper.lambda().set(XxlJobUser::getPassword, xxlJobUser.getPassword());
        }
        updateWrapper.lambda().set(XxlJobUser::getRole, xxlJobUser.getRole());
        updateWrapper.lambda().set(XxlJobUser::getPermission, xxlJobUser.getPermission());
        return this.update(updateWrapper) ? 1 : 0;
    }
    
    @Override
    public int delete(String id) {
        return this.removeById(id) ? 1 : 0;
    }
}

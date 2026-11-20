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
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxl.job.admin.core.model.XxlJobLogGlue;
import com.xxl.job.admin.dao.XxlJobLogGlueDao;
import com.kingcmaioa.scheduletask.service.XxlJobLogGlueService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class XxlJobLogGlueServiceImpl extends ServiceImpl<XxlJobLogGlueDao, XxlJobLogGlue> implements XxlJobLogGlueService {

    @Override
    public int create(XxlJobLogGlue xxlJobLogGlue) {
        return this.save(xxlJobLogGlue) ? 1 : 0;
    }

    @Override
    public List<XxlJobLogGlue> findByJobId(String jobId) {
        QueryWrapper<XxlJobLogGlue> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobLogGlue::getJobId, jobId);
        queryWrapper.lambda().orderByDesc(XxlJobLogGlue::getId);
        return this.list(queryWrapper);
    }

    @Override
    public int removeOld(String jobId, int limit) {
        QueryWrapper<XxlJobLogGlue> queryWrapper1 = new QueryWrapper<>();
        queryWrapper1.lambda().eq(XxlJobLogGlue::getJobId, jobId);
        queryWrapper1.lambda().orderByDesc(XxlJobLogGlue::getUpdateTime);
        Page<XxlJobLogGlue> page = new Page<>(0, limit);
        IPage<XxlJobLogGlue> iPage = this.page(page, queryWrapper1);
        List<String> ids = iPage.getRecords().stream().map(XxlJobLogGlue::getId).collect(Collectors.toList());

        QueryWrapper<XxlJobLogGlue> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().notIn(XxlJobLogGlue::getId, ids);
        queryWrapper.lambda().eq(XxlJobLogGlue::getJobId, jobId);
        return this.remove(queryWrapper) ? 1 : 0;
    }

    @Override
    public int deleteByJobId(String jobId) {
        QueryWrapper<XxlJobLogGlue> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobLogGlue::getJobId, jobId);
        return this.remove(queryWrapper) ? 1 : 0;
    }
}

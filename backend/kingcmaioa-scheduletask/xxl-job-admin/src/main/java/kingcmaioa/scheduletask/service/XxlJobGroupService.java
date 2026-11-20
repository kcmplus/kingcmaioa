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
package com.kingcmaioa.scheduletask.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kingcmaioa.scheduletask.entity.XxlJobGroup;

import java.util.List;

public interface XxlJobGroupService extends IService<XxlJobGroup> {

    List<XxlJobGroup> findAll();

    List<XxlJobGroup> findByAddressType(int addressType);

    int create(XxlJobGroup xxlJobGroup);

    int update(XxlJobGroup xxlJobGroup);

    int remove(String id);

    XxlJobGroup load(String id);

    List<XxlJobGroup> pageList(int offset,
                               int pagesize,
                               String appname,
                               String title);

    long pageListCount(int offset,
                      int pagesize,
                      String appname,
                      String title);

    /**
     * 通过Appname查询分组
     *
     * @param appname
     * @return
     */
    List<XxlJobGroup> findByAppname(String appname);

    /**
     * 通过appname修改数据
     *
     * @param xxlJobGroup
     * @return
     */
    int updateByAppname(XxlJobGroup xxlJobGroup);

}

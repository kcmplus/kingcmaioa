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
package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.ReportEntity;
import com.kingcmaioa.model.report.ReportCrForm;
import com.kingcmaioa.model.report.ReportInfoVO;
import com.kingcmaioa.model.report.ReportPagination;
import com.kingcmaioa.model.report.ReportUpForm;

import java.util.List;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
public interface ReportService extends SuperService<ReportEntity> {

    /**
     * 列表
     *
     * @return 实体类
     */
    List<ReportEntity> getList(ReportPagination pagination);

    /**
     * 创建
     */
    void create(ReportCrForm form);

    /**
     * 更新
     */
    void update(String id, ReportEntity entity);

    /**
     * 获取详情
     *
     * @return ReportInfoVO
     */
    ReportInfoVO getVersionInfo(String versionId);

    /**
     * 保存或者发布 通过type：0-保存，1-发布
     *
     * @param form
     */
    void saveOrRelease(ReportUpForm form);

    /**
     * 下拉选择
     */
    List<ReportEntity> getTreeList();

    /**
     * 删除
     *
     * @param id
     */
    void delete(String id);

    /**
     * 导入模板
     *
     * @param infoVO
     * @param type
     * @return
     */
    String importData(ReportInfoVO infoVO, Integer type, Boolean idCheck);

    Boolean isEncodeExist(String encode);

    /**
     * 根据系统id获取列表
     *
     * @param systemId
     * @return
     */
    List<ReportEntity> getListBySystemId(String systemId);
}

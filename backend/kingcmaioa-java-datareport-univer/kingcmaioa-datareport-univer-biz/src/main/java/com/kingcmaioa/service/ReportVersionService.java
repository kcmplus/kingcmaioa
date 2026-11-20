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

import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.ReportVersionEntity;
import com.kingcmaioa.model.report.ReportCrForm;
import com.kingcmaioa.model.report.ReportPagination;
import com.kingcmaioa.model.report.UploaderVO;
import com.kingcmaioa.univer.model.UniverPreview;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
public interface ReportVersionService extends SuperService<ReportVersionEntity> {

    /**
     * 创建版本
     *
     * @param form
     */
    void create(ReportCrForm form);

    /**
     * 获取版本列表
     *
     * @param templateId
     * @return
     */
    List<ReportVersionEntity> getList(String templateId, SFunction<ReportVersionEntity, ?>... columns);

    /**
     * 复制版本（点击新增版本）
     *
     * @param versionId
     */
    String copyVersion(String versionId);

    /**
     * 根据id删除版本
     *
     * @param templateId
     * @return
     */
    void removeByTemplateId(String templateId);

    /**
     * 预览数据
     *
     * @return
     */
    UniverPreview preview(String id, ReportPagination pagination, Map<String, Object> params);

    /**
     * 预览数据
     *
     * @return
     */
    UniverPreview previewTemplate(String id, ReportPagination pagination, Map<String, Object> params);
    
    UniverPreview previewTemplateMini(String id);

    /**
     * 导入excel
     *
     * @param multipartFile
     */
    UniverPreview importExcel(MultipartFile multipartFile) throws IOException;

    /**
     * 导出excel
     *
     */
    UploaderVO downExcel(ReportPagination pagination, Map<String, Object> params);

    /**
     * 导出excel
     *
     * @param pagination
     */
    UploaderVO downExcel(ReportPagination pagination);
}

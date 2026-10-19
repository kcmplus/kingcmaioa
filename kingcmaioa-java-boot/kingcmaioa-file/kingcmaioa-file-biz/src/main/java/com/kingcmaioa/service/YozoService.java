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

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.FileEntity;
import com.kingcmaioa.model.YozoFileParams;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/5/13
 */
@Service
public interface YozoService extends SuperService<FileEntity> {
    
    /**
     * 生成文件预览url
     *
     */
    String getPreviewUrl(YozoFileParams params);
    
    /**
     * 新建文档保存versionId
     *
     */
    ActionResult<Object> saveFileId(String fileVersionId, String fileId, String fileName);
    
    /**
     * 根据文件名查询
     *
     */
    FileEntity selectByName(String fileNa);
    
    /**
     * 上传文件到永中
     *
     */
    ActionResult<Object> saveFileIdByHttp(String fileVersionId, String fileId, String fileUrl);
    
    /**
     * 删除文件
     *
     */
    ActionResult<Object> deleteFileByVersionId(String versionId);
    
    /**
     * 根据versionId查询文件
     *
     */
    FileEntity selectByVersionId(String fileVersionId);
    
    /**
     * 批量删除
     *
     */
    ActionResult<Object> deleteBatch(String[] versions);
    
    /**
     * 更新versionId
     *
     */
    void editFileVersion(String oldFileId, String newFileId);
    
    List<FileEntity> getAllList(PaginationVO pageModel);
}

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
import com.kingcmaioa.entity.DocumentEntity;
import com.kingcmaioa.entity.DocumentShareEntity;
import com.kingcmaioa.model.document.DocumentIdModel;
import com.kingcmaioa.model.document.DocumentListVO;
import com.kingcmaioa.model.document.DocumentShareForm;
import com.kingcmaioa.model.document.DocumentTrashListVO;
import com.kingcmaioa.model.document.FlowFileModel;

import java.util.List;
import java.util.Map;

/**
 * 知识文档
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
public interface DocumentService extends SuperService<DocumentEntity> {
    
    /**
     * 列表（全部文档）
     *
     */
    List<DocumentEntity> getFolderList(DocumentIdModel model);
    
    /**
     * 列表（全部文档）
     *
     * @param parentId 文档父级
     */
    List<DocumentEntity> getAllList(String parentId);
    
    /**
     * 列表（全部文档）
     *
     * @param parentId 文档父级
     * @param userId   用户主键
     */
    List<DocumentEntity> getAllList(String parentId, String userId);
    
    /**
     * 列表（全部文档）
     *
     * @param parentId 文档父级
     */
    List<DocumentEntity> getChildList(String parentId, boolean isShare);
    
    List<DocumentListVO> getChildListUserName(String parentId, boolean isShare);
    
    /**
     * 列表查询（全部文档）
     *
     * @param keyword 文档父级
     */
    List<DocumentEntity> getSearchAllList(String keyword);
    
    /**
     * 列表（回收站）
     *
     */
    List<DocumentTrashListVO> getTrashList(String keyword);
    
    /**
     * 列表（我的共享）
     *
     */
    List<DocumentEntity> getShareOutList();
    
    /**
     * 列表（共享给我）
     *
     */
    List<DocumentShareEntity> getShareTomeList();
    
    /**
     * 获取文件信息
     */
    List<DocumentEntity> getInfoByIds(List<String> ids);
    
    /**
     * 列表（共享人员）
     *
     * @param documentId 文档主键
     */
    List<DocumentShareEntity> getShareUserList(String documentId);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    DocumentEntity getInfo(String id);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(DocumentEntity entity);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     * @return
     */
    DocumentEntity create(DocumentEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, DocumentEntity entity);
    
    /**
     * 共享文件（创建）
     *
     */
    void sharecreate(DocumentShareForm documentShareForm);
    
    /**
     * 共享文件（取消）
     *
     */
    void shareCancel(List<String> documentIds);
    
    /**
     * 共享用户调整
     */
    void shareAdjustment(String id, List<String> userIds);
    
    /**
     * 回收站（删除）
     *
     * @param folderId 文件夹主键值
     */
    void trashdelete(List<String> folderId);
    
    /**
     * 回收站（还原，包含文件夹及内部数据还原）
     *
     * @param ids 主键值数组
     */
    void trashRecoveryConstainSrc(List<String> ids);
    
    /**
     * 回收站（还原）
     *
     * @param id 主键值
     */
    boolean trashRecovery(String id, boolean initParent);
    
    /**
     * 文件/夹移动到
     *
     * @param id   主键值
     * @param toId 将要移动到Id
     */
    boolean moveTo(String id, String toId);
    
    /**
     * 验证文件名是否重复
     *
     * @param id       主键值
     * @param fullName 文件夹名称
     */
    boolean isExistByFullName(String fullName, String id, String parentId);
    
    /**
     * 递归获取下级所有文件及文件夹
     *
     */
    void getChildSrcList(String pId, List<DocumentEntity> list, Integer enabledMark);
    
    DocumentShareEntity getShareByParentId(String parentId);
    
    List<Map<String, Object>> getFlowFile(FlowFileModel model);
    
    DocumentShareEntity getDocByParentId(String parentId, List<DocumentShareEntity> shareTomeList);
    
    void copyFile(String id, String destinationId);
    
    List<DocumentListVO> getRecent(String keyword);
    
    List<DocumentListVO> getPictureOrDocument(String keyword, String type, String tags);
    
    List<DocumentEntity> getListByIds(List<String> ids);
    
    List<DocumentEntity> getInfoByName(List<String> names);
    
    List<String> getSystemIcon(String tag);
    
    List<String> getIconListByTag(String tag);
    
    List<DocumentEntity> getListByTypeAndParentId(String parentId, Integer type);
    
    boolean checkName(String newFileName, String parentId);
    
    boolean checkRealName(String fileName, String parentId, long sortCode);
}

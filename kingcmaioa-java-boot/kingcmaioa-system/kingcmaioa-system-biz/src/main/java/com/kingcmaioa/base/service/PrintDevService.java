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
package com.kingcmaioa.base.service;

import com.kingcmaioa.base.entity.OperatorRecordEntity;
import com.kingcmaioa.base.entity.PrintDevEntity;
import com.kingcmaioa.base.model.export.PrintExportVo;
import com.kingcmaioa.base.model.print.PaginationPrint;
import com.kingcmaioa.base.model.print.PrintDevFormDTO;
import com.kingcmaioa.base.model.print.PrintDevInfoVO;
import com.kingcmaioa.base.model.print.PrintDevUpForm;
import com.kingcmaioa.base.model.print.PrintOption;
import com.kingcmaioa.base.model.vo.PrintDevVO;

import java.util.List;
import java.util.Map;

/**
 * 打印模板-服务类
 *
 * @author KINGCMAIOA开发平台组 YY
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-30
 */
public interface PrintDevService extends SuperService<PrintDevEntity> {
    
    /**
     * 列表
     *
     * @return 打印实体类
     */
    List<PrintDevEntity> getList(PaginationPrint paginationPrint);
    
    /**
     * 根据id列表获取数据
     *
     */
    List<PrintDevEntity> getListByIds(List<String> idList);
    
    /**
     * 获取用户创建的所有模板
     *
     */
    List<PrintDevEntity> getListByCreUser(String creUser);
    
    /**
     * 创建
     */
    void create(PrintDevFormDTO dto);
    
    /**
     * 获取详情
     *
     * @return PrintDevInfoVO
     */
    PrintDevInfoVO getVersionInfo(String versionId);
    
    /**
     * 保存或者发布 通过type：0-保存，1-发布
     *
     */
    void saveOrRelease(PrintDevUpForm form);
    
    /**
     * 获取打印模板对象树形模型(selector)
     *
     * @param category 打印模板类型
     * @return 打印模型树
     */
    List<PrintDevVO> getTreeModel(String category);
    
    /**
     * 新增更新校验
     *
     * @param printDevEntity 打印模板对象
     * @param fullNameCheck  重名校验开关
     * @param encodeCheck    重码校验开关
     */
    void creUpdateCheck(PrintDevEntity printDevEntity, Boolean fullNameCheck, Boolean encodeCheck);
    
    Boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 查询打印列表
     *
     */
    List<PrintOption> getPrintTemplateOptions(List<String> ids);
    
    /**
     * 导入打印模板
     *
     */
    String importData(PrintExportVo infoVO, Integer type);
    
    /**
     * 获取流程经办记录集合
     *
     * @param taskId 任务ID
     * @return 经办记录集合
     */
    List<OperatorRecordEntity> getFlowTaskOperatorRecordList(String taskId);
    
    /**
     * 根据sql获取数据
     *
     * @param templateId 打印模板id
     * @param formId     表达数据id
     * @param params     参数
     */
    Map<String, Object> getDataMap(String templateId, String formId, String flwoTaskId, Map<String, Object> params);
    
    /**
     * 复制打印模板
     *
     * @param templateId 打印模板id
     */
    void copyPrintdev(String templateId);
    
    /**
     * 获取打印业务列表
     *
     */
    List<PrintDevEntity> getWorkSelector(PaginationPrint pagination);
    
    /**
     * 获取打印业务列表
     *
     * @return 打印模型树
     */
    List<PrintDevEntity> getWorkSelector(List<String> id);
    
    List<PrintExportVo> getExportList(String systemId);
    
    /**
     * 应用-导入数据
     *
     */
    boolean importCopy(List<PrintExportVo> list, String systemId);
    
    void deleteBySystemId(String systemId);
}

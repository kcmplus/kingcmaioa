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
package com.kingcmaioa.generater.service.impl;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.mapper.VisualdevMapper;
import com.kingcmaioa.base.model.DownloadCodeForm;
import com.kingcmaioa.base.model.VisualWebTypeEnum;
import com.kingcmaioa.base.service.DbLinkService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.service.VisualAliasService;
import com.kingcmaioa.base.util.VisualUtils;
import com.kingcmaioa.base.util.common.AliasModel;
import com.kingcmaioa.base.util.common.GenerateCommon;
import com.kingcmaioa.base.util.common.GenerateParamModel;
import com.kingcmaioa.base.util.custom.VelocityEnum;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.GenerateConstant;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.generater.factory.CodeGenerateFactoryV3;
import com.kingcmaioa.generater.model.TemplateMethodEnum;
import com.kingcmaioa.generater.service.VisualdevGenService;
import com.kingcmaioa.model.FileListVO;
import com.kingcmaioa.model.OnlineDevData;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.FileUploadUtils;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.apache.velocity.app.Velocity;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 可视化开发功能表
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-04-02
 */
@Service
@RequiredArgsConstructor
public class VisualdevGenServiceImpl extends SuperServiceImpl<VisualdevMapper, VisualdevEntity>
        implements VisualdevGenService {
    
    private final DataSourceUtil dataSourceUtil;
    
    private final DbLinkService dataSourceApi;
    
    private final ConfigValueUtil configValueUtil;
    
    private final CodeGenerateFactoryV3 generateFactoryV3;
    
    private final SysconfigService sysconfigService;
    
    private final VisualAliasService aliasService;
    
    // 模板修改时间缓存
    private final Map<String, String> templateCache = new HashMap<>();
    
    /**
     * vue3代码生成
     *
     * @param entity           可视化开发功能
     * @param downloadCodeForm 下载相关信息
     */
    @Override
    public String codeGengerateV3(VisualdevEntity entity, DownloadCodeForm downloadCodeForm) {
        UserInfo userInfo = UserProvider.getUser();
        DbLinkEntity linkEntity = null;
        if (entity != null) {
            String localBasePath = GenerateCommon.getLocalBasePath() + configValueUtil.getTemplateCodePathVue3();
            //初始化模板
            Velocity.reset();
            VelocityEnum.INIT.initVelocity(localBasePath);
            
            //视图代码生成独立逻辑
            if (VisualWebTypeEnum.DATA_VIEW.getType().equals(entity.getWebType())) {
                return viewCode(entity, downloadCodeForm, localBasePath, userInfo);
            }
            // 是否存在关联数据库
            if (StringUtil.isNotEmpty(entity.getDbLinkId())) {
                linkEntity = dataSourceApi.getInfo(entity.getDbLinkId());
            }
            // 是否存在关联表
            if (StringUtil.isNotEmpty(entity.getVisualTables())) {
                String fileName = entity.getFullName() + "_" + DateUtil.nowDateTime();
                
                List<TableModel> list = JsonUtil.getJsonToList(entity.getVisualTables(), TableModel.class);
                Map<String, AliasModel> tableAliasMap = aliasService.getAllFiledsAlias(entity.getId());
                
                //获取主表
                String mainTable = list.stream()
                        .filter(t -> "1".equals(t.getTypeId()))
                        .findFirst()
                        .orElse(new TableModel())
                        .getTable();
                Map<String, String> fieldsMap = tableAliasMap.get(mainTable).getFieldsMap();
                //获取主键
                String pKeyName = VisualUtils.getpKey(linkEntity, mainTable);
                
                //自定义包名
                String modulePackageName = StringUtil.isNotEmpty(downloadCodeForm.getModulePackageName())
                        ? downloadCodeForm.getModulePackageName() : GenerateConstant.PACKAGE_NAME;
                downloadCodeForm.setModulePackageName(modulePackageName);
                downloadCodeForm.setMainClassName(tableAliasMap.get(mainTable).getAliasName());
                //获取其他子表的主键
                for (TableModel tableModel : list) {
                    String childKey = VisualUtils.getpKey(linkEntity, tableModel.getTable());
                    if (childKey.length() > 2 && "f_".equalsIgnoreCase(childKey.substring(0, 2))) {
                        childKey = childKey.substring(2);
                    }
                }
                
                String templatesPath = null;
                //功能表单
                if (OnlineDevData.FORM_TYPE_DEV.equals(entity.getType())) {
                    switch (entity.getWebType()) {
                        case 1:
                            templatesPath = downloadCodeForm.getEnableFlow() == 1 ? TemplateMethodEnum.T5.getMethod()
                                    : TemplateMethodEnum.T4.getMethod();
                            break;
                        case 2:
                            templatesPath = downloadCodeForm.getEnableFlow() == 1 ? TemplateMethodEnum.T3.getMethod()
                                    : TemplateMethodEnum.T2.getMethod();
                            break;
                        default:
                            break;
                    }
                }
                
                //模版下载到当前服务器
                downloadLocal();
                
                //执行代码生成器
                GenerateParamModel generateParamModel = GenerateParamModel.builder()
                        .dataSourceUtil(dataSourceUtil)
                        .path(localBasePath)
                        .fileName(fileName)
                        .templatesPath(templatesPath)
                        .downloadCodeForm(downloadCodeForm)
                        .entity(entity)
                        .userInfo(userInfo)
                        .configValueUtil(configValueUtil)
                        .linkEntity(linkEntity)
                        .pKeyNameOriginal(pKeyName)
                        .pKeyName(fieldsMap.get(pKeyName))
                        .template7Model(
                                GenerateCommon.getTemplate7Model(sysconfigService.getList(GenerateConstant.SYSCONFIG)))
                        .tableAliseMap(tableAliasMap)
                        .build();
                generateFactoryV3.runGenerator(templatesPath, generateParamModel);
                return fileName;
            }
        }
        return null;
    }
    
    //视图代码
    private @NotNull String viewCode(VisualdevEntity entity, DownloadCodeForm downloadCodeForm, String localBasePath,
            UserInfo userInfo) {
        String fileName = entity.getFullName() + "_" + DateUtil.nowDateTime();
        String mainClass = "St" + entity.getEnCode();
        downloadCodeForm.setMainClassName(mainClass);
        //执行代码生成器
        GenerateParamModel generateParamModel = GenerateParamModel.builder()
                .path(localBasePath)
                .fileName(fileName)
                .downloadCodeForm(downloadCodeForm)
                .entity(entity)
                .userInfo(userInfo)
                .configValueUtil(configValueUtil)
                .className(mainClass)
                .templatesPath(TemplateMethodEnum.T6.getMethod())
                .template7Model(GenerateCommon.getTemplate7Model(sysconfigService.getList(GenerateConstant.SYSCONFIG)))
                .build();
        generateFactoryV3.runGenerator(TemplateMethodEnum.T6.getMethod(), generateParamModel);
        return fileName;
    }
    
    //非本地模板需要下载-获取模板如下
    private void downloadLocal() {
        if (!FileUploadUtils.getDefaultPlatform().startsWith(GenerateConstant.LOCAL)) {
            List<FileListVO> fileList = new ArrayList<>(FileUploadUtils.getFileList(
                    new FileParameter().setRemotePath(FileTypeConstant.TEMPLATECODEPATHV3).setRecursive(true)));
            for (FileListVO fileListVO : fileList) {
                String fName = fileListVO.getFileName();
                String fPath = fileListVO.getFilePath();
                String cacheKey = fPath + fName;
                File localFile = new File(GenerateCommon.getLocalBasePath() + fPath + fName);
                String lastTime = templateCache.get(cacheKey);
                if (localFile.exists() && Objects.equals(lastTime, fileListVO.getFileTime())) {
                    continue;
                }
                templateCache.put(cacheKey, fileListVO.getFileTime());
                FileUploadUtils.downloadFileToLocal(new FileParameter(fPath, fName));
            }
        }
    }
}

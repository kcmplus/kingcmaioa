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
package com.kingcmaioa.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.enums.FilePreviewTypeEnum;
import com.kingcmaioa.model.FileListVO;
import com.kingcmaioa.model.YozoFileParams;
import com.kingcmaioa.model.YozoParams;
import com.kingcmaioa.util.FileUploadUtils;
import com.kingcmaioa.util.NoDataSourceBind;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.XSSEscape;
import com.kingcmaioa.utils.SplicingUrlUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 文档在线预览
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@NoDataSourceBind()
@Tag(name = "文档在线预览", description = "DocumentPreview")
@RestController
@RequestMapping("/api/extend/DocumentPreview")
@RequiredArgsConstructor
public class DocumentPreviewController {
    
    private final YozoParams yozoParams;
    
    /**
     * 永中文件预览
     *
     * @param fileId      文件主键
     * @param params      永中模型
     * @param previewType 类型
     */
    @Operation(summary = "文件预览")
    @GetMapping("/{fileId}/Preview")
    @Parameter(name = "fileId", description = "文件主键", required = true)
    @Parameter(name = "previewType", description = "类型")
    @SaCheckPermission("extend.documentPreview")
    public ActionResult<Object> filePreview(@PathVariable("fileId") String fileId, YozoFileParams params,
            @RequestParam("previewType") String previewType) {
        List<FileListVO> fileList = FileUploadUtils.getFileList(
                new FileParameter().setRemotePath(FileTypeConstant.DOCUMENTPREVIEW).setRecursive(true));
        if (fileList.isEmpty() || Integer.parseInt(fileId) >= fileList.size()) {
            return ActionResult.fail(MsgCode.ETD111.get());
        }
        FileListVO fileListVO = fileList.get(Integer.parseInt(fileId));
        String fileName = fileListVO.getFileName();
        if (fileName != null && fileName.contains("/")) {
            fileName = fileName.substring(fileName.lastIndexOf("/") + 1);
        }
        String url = yozoParams.getKingcmaioaDomain() + "/api/file/Image/" + FileTypeConstant.DOCUMENTPREVIEW + "/" + fileName
                + "?fullfilename=" + fileName + "&s=" + UserProvider.getUser().getSecurityKey();
        String urlPath;
        if (previewType.equals(FilePreviewTypeEnum.YOZO_ONLINE_PREVIEW.getType())) {
            params.setUrl(url);
            urlPath = SplicingUrlUtil.getPreviewUrl(params);
            return ActionResult.success("success", XSSEscape.escape(urlPath));
        }
        return ActionResult.success("success", url);
    }
    
    /**
     * 列表
     *
     * @param page 分页模型
     */
    @Operation(summary = "获取文档列表")
    @GetMapping
    @SaCheckPermission("extend.documentPreview")
    public ActionResult<List<FileListVO>> list(Page page) {
        List<FileListVO> fileList = FileUploadUtils.getFileList(
                new FileParameter().setRemotePath(FileTypeConstant.DOCUMENTPREVIEW).setRecursive(true));
        fileList.stream().forEach(t -> {
            if (t.getFileName() != null) {
                String[] split = t.getFileName().split("/");
                if (split.length > 0) {
                    t.setFileName(split[split.length - 1]);
                }
            }
        });
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            fileList = fileList.stream()
                    .filter(t -> t.getFileName().contains(page.getKeyword()))
                    .collect(Collectors.toList());
        }
        return ActionResult.success(fileList);
    }
    
}

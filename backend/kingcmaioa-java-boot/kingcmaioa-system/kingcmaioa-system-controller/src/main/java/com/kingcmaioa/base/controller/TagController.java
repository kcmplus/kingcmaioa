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
package com.kingcmaioa.base.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.TagEntity;
import com.kingcmaioa.base.model.tag.PaginationTag;
import com.kingcmaioa.base.model.tag.TagCrModel;
import com.kingcmaioa.base.model.tag.TagExportModel;
import com.kingcmaioa.base.model.tag.TagInfoVo;
import com.kingcmaioa.base.model.tag.TagListModel;
import com.kingcmaioa.base.model.tag.TagSelectorVo;
import com.kingcmaioa.base.model.tag.TagUrModel;
import com.kingcmaioa.base.service.TagService;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.FileExport;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Tag(name = "标签管理", description = "tag")
@RestController
@RequestMapping("/api/system/Tag")
@RequiredArgsConstructor
public class TagController {
    
    private final TagService tagService;
    
    private final FileExport fileExport;
    
    @Operation(summary = "标签列表")
    @GetMapping
    public ActionResult<Object> list(PaginationTag paginationTag) {
        
        List<TagListModel> listModel = tagService.getListModel(paginationTag);
        ListVO<TagListModel> listVO = new ListVO<>();
        listVO.setList(listModel);
        return ActionResult.success(listVO);
    }
    
    @Operation(summary = "新增标签")
    @PostMapping
    public ActionResult<Object> addTag(@RequestBody TagCrModel model) {
        if (StringUtils.isEmpty(model.getFullName())) {
            return ActionResult.fail("标签名称缺失");
        }
        if (tagService.checkFullName(model.getFullName(), null, model.getParentId())) {
            return ActionResult.fail("标签名称已存在");
        }
        if (StringUtils.isNotEmpty(model.getEnCode()) && tagService.checkEnCode(model.getEnCode(), null)) {
            return ActionResult.fail("标签编码已存在");
        }
        TagEntity entity = JsonUtil.getJsonToBean(model, TagEntity.class);
        entity.setType("1");
        tagService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    @Operation(summary = "更新标签")
    @PutMapping("/{id}")
    public ActionResult<Object> updateTag(@PathVariable String id, @RequestBody TagUrModel model) {
        if (StringUtils.isEmpty(model.getFullName())) {
            return ActionResult.fail("标签名称缺失");
        }
        if (tagService.checkFullName(model.getFullName(), model.getId(), model.getParentId())) {
            return ActionResult.fail("标签名称已存在");
        }
        
        if (StringUtils.isNotEmpty(model.getEnCode()) && tagService.checkEnCode(model.getEnCode(), model.getId())) {
            return ActionResult.fail("标签编码已存在");
        }
        TagEntity entity = JsonUtil.getJsonToBean(model, TagEntity.class);
        tagService.update(entity);
        return ActionResult.success("更新成功");
    }
    
    @Operation(summary = "删除标签")
    @DeleteMapping("/{id}")
    public ActionResult<Object> updateTag(@PathVariable String id) {
        tagService.deleteById(id);
        return ActionResult.success("删除成功");
    }
    
    @Operation(summary = "标签详情")
    @GetMapping("/{id}")
    public ActionResult<Object> tagInfo(@PathVariable String id) {
        TagInfoVo vo = tagService.getInfo(id);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "标签下拉框")
    @GetMapping("/selector")
    public ActionResult<Object> options(@RequestParam String enCode) {
        if (StringUtils.isEmpty(enCode)) {
            List<TagListModel> list = tagService.getModelList();
            ListVO<TagListModel> listVO = new ListVO<>();
            listVO.setList(list);
            return ActionResult.success(listVO);
        }
        List<TagEntity> list = tagService.getSelectorList(enCode);
        List<TagSelectorVo> collect = list.stream()
                .map(t -> JsonUtil.getJsonToBean(t, TagSelectorVo.class))
                .collect(Collectors.toList());
        ListVO<TagSelectorVo> listVO = new ListVO<>();
        listVO.setList(collect);
        return ActionResult.success(listVO);
    }
    
    /**
     * 系统菜单导入功能
     *
     * @param multipartFile 文件
     * @return ignore
     */
    @Operation(summary = "标签导入功能")
    @PostMapping(value = "/Actions/Import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ActionResult<Object> importFile(@RequestPart("file") MultipartFile multipartFile,
            @RequestParam("type") Integer type) throws DataException {
        
        //判断是否为.bq结尾
        if (FileUtil.existsSuffix(multipartFile, ModuleTypeEnum.TAG.getTableName())) {
            return ActionResult.fail(MsgCode.IMP002.get());
        }
        try {
            //读取文件内容
            String fileContent = FileUtil.getFileContent(multipartFile);
            //转model后导入
            TagExportModel exportModel = JsonUtil.getJsonToBean(fileContent, TagExportModel.class);
            if (null == exportModel || null == exportModel.getTagEntities()) {
                return ActionResult.fail(MsgCode.SYS019.get());
            }
            List<TagEntity> tagEntities = exportModel.getTagEntities();
            boolean b = tagEntities.stream().noneMatch(t -> "-1".equals(t.getParentId()));
            if (b) {
                return ActionResult.fail(MsgCode.SYS019.get());
            }
            
            return tagService.importData(tagEntities, type);
        } catch (Exception e) {
            throw new DataException(MsgCode.IMP004.get());
        }
    }
    
    @Operation(summary = "导出")
    @GetMapping("/{id}/Actions/Export")
    public ActionResult<DownloadVO> export(@PathVariable String id) {
        DownloadVO vo = new DownloadVO();
        List<TagEntity> list = tagService.getListById(id);
        if (CollectionUtils.isEmpty(list)) {
            throw new DataException(MsgCode.FA001.get());
        }
        TagInfoVo info = tagService.getInfo(id);
        TagExportModel exportModel = new TagExportModel();
        exportModel.setTagEntities(list);
        try {
            vo = fileExport.exportFile(exportModel, FileTypeConstant.TEMPORARY, info.getFullName(),
                    ModuleTypeEnum.TAG.getTableName());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "改变头像")
    @GetMapping("/changeIcon")
    public ActionResult<Object> changeIcon() {
        List<TagEntity> list = tagService.list();
        for (TagEntity tagEntity : list) {
            tagEntity.setIcon("icon-ym icon-ym-tag-" + tagEntity.getEnCode());
        }
        tagService.updateBatchById(list);
        return ActionResult.success();
    }
    
}

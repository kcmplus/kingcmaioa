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

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.entity.VisualKitEntity;
import com.kingcmaioa.base.model.print.PrintDevFormDTO;
import com.kingcmaioa.base.model.visualkit.KitPagination;
import com.kingcmaioa.base.model.visualkit.KitTreeVo;
import com.kingcmaioa.base.model.visualkit.VisualKitForm;
import com.kingcmaioa.base.model.visualkit.VisualKitInfoVo;
import com.kingcmaioa.base.model.visualkit.VisualKitVo;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.VisualKitService;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.FileExport;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.enums.DictionaryDataEnum;
import lombok.RequiredArgsConstructor;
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 表单套件
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/22 11:17:25
 */
@Tag(name = "表单套件", description = "VisualKit")
@RestController
@RequestMapping("/api/system/Kit")
@RequiredArgsConstructor
public class VisualKitController {
    
    private final VisualKitService visualKitService;
    
    private final UserService userService;
    
    private final DictionaryDataService dictionaryDataService;
    
    private final FileExport fileExport;
    
    private final ConfigValueUtil configValueUtil;
    
    @Operation(summary = "列表")
    @GetMapping
    public ActionResult<PageListVO<VisualKitVo>> list(KitPagination page) {
        List<VisualKitEntity> list = visualKitService.getList(page);
        List<String> userId = list.stream().map(VisualKitEntity::getCreatorUserId).collect(Collectors.toList());
        List<String> lastUserId = list.stream().map(VisualKitEntity::getLastModifyUserId).collect(Collectors.toList());
        lastUserId.removeAll(Collections.singleton(null));
        List<UserEntity> userEntities = userService.getUserName(userId);
        List<UserEntity> lastUserIdEntities = userService.getUserName(lastUserId);
        List<DictionaryDataEntity> typeList = dictionaryDataService.getListByTypeDataCode(
                DictionaryDataEnum.BUSINESSTYPE.getDictionaryTypeId());
        List<VisualKitVo> listVOS = new ArrayList<>();
        for (VisualKitEntity entity : list) {
            VisualKitVo vo = JsonUtil.getJsonToBean(entity, VisualKitVo.class);
            DictionaryDataEntity dataEntity = typeList.stream()
                    .filter(t -> t.getId().equals(entity.getCategory()))
                    .findFirst()
                    .orElse(null);
            if (dataEntity != null) {
                vo.setCategory(dataEntity.getFullName());
            } else {
                vo.setCategory("");
            }
            //创建者
            UserEntity creatorUser = userEntities.stream()
                    .filter(t -> t.getId().equals(entity.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUser(creatorUser != null ? creatorUser.getRealName() + "/" + creatorUser.getAccount()
                    : entity.getCreatorUserId());
            //修改人
            UserEntity lastModifyUser = lastUserIdEntities.stream()
                    .filter(t -> t.getId().equals(entity.getLastModifyUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setLastModifyUser(
                    lastModifyUser != null ? lastModifyUser.getRealName() + "/" + lastModifyUser.getAccount()
                            : entity.getLastModifyUserId());
            listVOS.add(vo);
        }
        PaginationVO paginationVO = JsonUtil.getJsonToBean(page, PaginationVO.class);
        return ActionResult.page(listVOS, paginationVO);
    }
    
    @Operation(summary = "新增")
    @Parameter(name = "VisualKitForm", description = "套件表单信息")
    @SaCheckPermission(value = {"templateCenter.kit", "onlineDev.formDesign"}, mode = SaMode.OR)
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid VisualKitForm form) {
        visualKitService.create(form);
        return ActionResult.success(MsgCode.SU001.get(), new VisualKitInfoVo(form.getId(), form.getEnCode()));
    }
    
    @Operation(summary = "详情")
    @Parameter(name = "id", description = "表单条件id")
    @SaCheckPermission("templateCenter.kit")
    @GetMapping("/{id}")
    public ActionResult<VisualKitInfoVo> info(@PathVariable("id") String id) {
        VisualKitEntity byId = visualKitService.getById(id);
        VisualKitInfoVo vo = JsonUtil.getJsonToBean(byId, VisualKitInfoVo.class);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "更新")
    @PutMapping("/{id}")
    @SaCheckPermission("templateCenter.kit")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "form", description = "套件表单信息", required = true)
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody @Valid VisualKitForm form) {
        boolean b = visualKitService.update(id, form);
        if (b) {
            return ActionResult.success(MsgCode.SU004.get(), new VisualKitInfoVo(form.getId(), form.getEnCode()));
        }
        return ActionResult.success(MsgCode.FA102.get());
    }
    
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "表单条件id")
    @SaCheckPermission("templateCenter.kit")
    @DeleteMapping("/{id}")
    public ActionResult<PrintDevFormDTO> delete(@PathVariable String id) {
        if (visualKitService.getById(id) != null) {
            visualKitService.removeById(id);
            return ActionResult.success(MsgCode.SU003.get());
        } else {
            return ActionResult.fail(MsgCode.FA003.get());
        }
    }
    
    @Operation(summary = "下拉列表")
    @GetMapping("/Selector")
    public ActionResult<List<KitTreeVo>> selectorList() {
        List<KitTreeVo> kitTreeVos = visualKitService.selectorList();
        return ActionResult.success(kitTreeVos);
    }
    
    //***************************动作*********************
    
    @Operation(summary = "复制")
    @Parameter(name = "id", description = "打印模板id")
    @SaCheckPermission("templateCenter.kit")
    @PostMapping("/{id}/Actions/Copy")
    public ActionResult<Object> copy(@PathVariable String id) {
        visualKitService.actionsCopy(id);
        return ActionResult.success(MsgCode.SU007.get());
    }
    
    @Operation(summary = "导出")
    @Parameter(name = "id", description = "打印模板id")
    @SaCheckPermission("templateCenter.kit")
    @GetMapping("/{id}/Actions/Export")
    public ActionResult<DownloadVO> export(@PathVariable String id) {
        VisualKitEntity entity = visualKitService.getById(id);
        //导出文件
        DownloadVO downloadVO = fileExport.exportFile(entity, FileTypeConstant.TEMPORARY, entity.getFullName(),
                ModuleTypeEnum.SYSTEM_KIT.getTableName());
        return ActionResult.success(downloadVO);
    }
    
    @Operation(summary = "导入")
    @Parameter(name = "type", description = "导入类型：0跳过，1追加")
    @SaCheckPermission("templateCenter.kit")
    @PostMapping(value = "/Actions/Import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ActionResult<Object> importData(@RequestPart("file") MultipartFile multipartFile,
            @RequestParam("type") Integer type) throws DataException {
        //判断是否为.json结尾
        if (FileUtil.existsSuffix(multipartFile, ModuleTypeEnum.SYSTEM_KIT.getTableName())) {
            return ActionResult.fail(MsgCode.IMP002.get());
        }
        //读取文件内容
        String fileContent = FileUtil.getFileContent(multipartFile);
        VisualKitEntity entity = JsonUtil.getJsonToBean(fileContent, VisualKitEntity.class);
        String str = visualKitService.importData(entity, type);
        if (StringUtil.isNotEmpty(str)) {
            return ActionResult.fail(str);
        }
        return ActionResult.success(MsgCode.IMP001.get());
    }
}

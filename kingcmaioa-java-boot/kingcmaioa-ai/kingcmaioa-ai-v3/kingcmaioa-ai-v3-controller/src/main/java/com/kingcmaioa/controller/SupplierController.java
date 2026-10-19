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

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.google.common.collect.ImmutableList;
import io.micrometer.common.util.StringUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.ModelTagConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.ModelEntity;
import com.kingcmaioa.entity.SupplierEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.chat.ChatMessage;
import com.kingcmaioa.model.ai.vector.EmbeddingModelBuilder;
import com.kingcmaioa.model.supplier.CheckForm;
import com.kingcmaioa.model.supplier.ModelForm;
import com.kingcmaioa.model.supplier.SupplierForm;
import com.kingcmaioa.model.supplier.SupplierInfo;
import com.kingcmaioa.model.supplier.SupplierListVO;
import com.kingcmaioa.model.supplier.SupplierPagination;
import com.kingcmaioa.model.supplier.SupplierSelectorVO;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.ModelService;
import com.kingcmaioa.service.SupplierService;
import com.kingcmaioa.util.AiLimitUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RerankUtil;
import com.kingcmaioa.util.SendAiMessage;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.content.Media;
import org.springframework.ai.document.Document;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 供应商
 *
 */
@Slf4j
@Tag(name = "供应商", description = "AiSupplier")
@RestController
@RequestMapping("/api/ai/AiSupplier")
@RequiredArgsConstructor
public class SupplierController extends SuperController<SupplierService, SupplierEntity> {
    
    private final ModelService modelService;
    
    private final UserService userService;
    
    private final SupplierService supplierService;
    
    /**
     * 列表
     *
     * @param pagination 分页模型
     */
    @GetMapping
    @Operation(summary = "列表")
    public ActionResult<ListVO<SupplierListVO>> list(SupplierPagination pagination) {
        List<SupplierEntity> list = supplierService.getList(pagination);
        List<String> userId = list.stream().map(SupplierEntity::getCreatorUserId).collect(Collectors.toList());
        List<UserEntity> userList = userService.getListByUserIds(userId);
        List<SupplierListVO> listVO = new ArrayList<>();
        for (SupplierEntity entity : list) {
            SupplierListVO vo = JsonUtil.getJsonToBean(entity, SupplierListVO.class);
            UserEntity user = userList.stream()
                    .filter(e -> e.getId().equals(vo.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUserId(user != null ? user.getRealName() + "/" + user.getAccount() : "");
            listVO.add(vo);
        }
        ListVO<SupplierListVO> vo = new ListVO<>();
        vo.setList(listVO);
        return ActionResult.success(vo);
    }
    
    /**
     * 下拉列表
     *
     * @param pagination 模型
     */
    @GetMapping("/Selector")
    @Operation(summary = "下拉")
    public ActionResult<ListVO<SupplierSelectorVO>> selector(SupplierPagination pagination) {
        pagination.setEnabledMark(1);
        List<SupplierEntity> list = supplierService.selector(pagination);
        List<String> idList = list.stream().map(SupplierEntity::getId).collect(Collectors.toList());
        SupplierPagination modelPage = new SupplierPagination();
        modelPage.setEnabledMark(1);
        modelPage.setSupplierIdList(idList);
        modelPage.setType(pagination.getType());
        List<ModelEntity> modelList = modelService.getList(modelPage);
        List<SupplierSelectorVO> supplierList = new ArrayList<>();
        for (SupplierEntity entity : list) {
            SupplierSelectorVO vo = JsonUtil.getJsonToBean(entity, SupplierSelectorVO.class);
            List<ModelEntity> collect = modelList.stream()
                    .filter(e -> Objects.equals(e.getSupplierId(), entity.getId()))
                    .collect(Collectors.toList());
            List<SupplierSelectorVO> childrenList = new ArrayList<>();
            for (ModelEntity model : collect) {
                SupplierSelectorVO selectorVO = JsonUtil.getJsonToBean(model, SupplierSelectorVO.class);
                if (ObjectUtil.isNotEmpty(pagination.getType())) {
                    List<String> typeList = new ArrayList<>();
                    if (StringUtils.isNotEmpty(model.getType())) {
                        typeList.addAll(Arrays.asList(model.getType().split(",")));
                    }
                    if (typeList.contains(pagination.getType())) {
                        childrenList.add(selectorVO);
                    }
                } else {
                    childrenList.add(selectorVO);
                }
            }
            if (childrenList.isEmpty()) {
                continue;
            }
            vo.setChildren(childrenList);
            vo.setHasChildren(true);
            supplierList.add(vo);
        }
        ListVO<SupplierSelectorVO> listVO = new ListVO<>();
        listVO.setList(supplierList);
        return ActionResult.success(listVO);
    }
    
    /**
     * 新建
     *
     * @param form 模型
     */
    @PostMapping
    @Operation(summary = "新建")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> update(@RequestBody SupplierForm form) {
        if (supplierService.isExistByFullName(form.getFullName(), null)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        if (supplierService.isExistByEnCode(form.getEnCode(), null)) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        supplierService.create(form);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 更新
     *
     * @param form 模型
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> create(@RequestBody SupplierForm form, @PathVariable("id") String id) {
        if (supplierService.isExistByFullName(form.getFullName(), id)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        if (supplierService.isExistByEnCode(form.getEnCode(), id)) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        supplierService.update(id, form);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 信息
     *
     * @param id 主键
     */
    @GetMapping("/{id}")
    @Operation(summary = "信息")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<SupplierInfo> info(@PathVariable("id") String id) {
        SupplierEntity entity = supplierService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        SupplierInfo info = JsonUtil.getJsonToBean(entity, SupplierInfo.class);
        UserEntity user = userService.getInfo(info.getCreatorUserId());
        info.setCreatorUserId(user != null ? user.getRealName() + "/" + user.getAccount() : "");
        List<ModelEntity> list = modelService.getList(ImmutableList.of(id));
        List<ModelForm> modelList = new ArrayList<>();
        for (ModelEntity modelEntity : list) {
            ModelForm form = new ModelForm();
            form.setId(modelEntity.getId());
            form.setSupplierId(modelEntity.getSupplierId());
            form.setFullName(modelEntity.getFullName());
            form.setModel(modelEntity.getModels());
            form.setEnabledMark(modelEntity.getEnabledMark());
            form.setType(modelEntity.getType() != null ? Arrays.asList(modelEntity.getType().split(","))
                    : new ArrayList<>());
            modelList.add(form);
        }
        info.setModelList(JsonUtil.getObjectToString(modelList));
        return ActionResult.success(info);
    }
    
    /**
     * 删除
     *
     * @param id 主键
     */
    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<String> delete(@PathVariable("id") String id) {
        supplierService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 测试
     *
     * @param form 模型
     */
    @Operation(summary = "测试")
    @PostMapping("/checkAi")
    public ActionResult<String> checkAi(@RequestBody CheckForm form) {
        List<String> type = form.getType();
        if (CollUtil.isEmpty(type)) {
            return ActionResult.fail(MsgCode.SYS187.get());
        }
        if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
            throw new DataException(MsgCode.SYS182.get());
        }
        String content = "Hello";
        try {
            for (String modelType : type) {
                AiModel aiModel = new AiModel();
                aiModel.setBaseUrl(form.getUrl());
                aiModel.setCredential(form.getCredential());
                aiModel.setModel(form.getModel());
                if (ModelTagConst.EMBED.equals(modelType)) {
                    EmbeddingModelBuilder.build(aiModel).dimensions();
                } else if (ModelTagConst.RERANK.equals(modelType)) {
                    List<Document> list = new ArrayList<>();
                    list.add(new Document(content));
                    RerankUtil.rerank(content, aiModel, list);
                } else if (ModelTagConst.MULTI_MODEL.equals(modelType)) {
                    aiModel.setMultiModel(true);
                    List<Message> messageList = new ArrayList<>();
                    List<Media> media = List.of(new Media(MimeTypeUtils.IMAGE_JPEG,
                            URI.create("https://img.alicdn.com/imgextra/i2/12345678.jpg")));
                    UserMessage userMsg = UserMessage.builder().text("请描述这张图片").media(media).build();
                    ChatMessage chatMessage = new ChatMessage();
                    messageList.add(userMsg);
                    chatMessage.setMessageList(messageList);
                    SendAiMessage.sendMessage(aiModel, chatMessage);
                } else {
                    List<Message> messageList = new ArrayList<>();
                    ChatMessage chatMessage = new ChatMessage();
                    messageList.add(new UserMessage(content));
                    chatMessage.setMessageList(messageList);
                    SendAiMessage.sendMessage(aiModel, chatMessage);
                }
            }
            return ActionResult.success(MsgCode.SU017.get());
        } catch (Exception e) {
            log.error("AI测试失败：{}", e.getMessage());
            return ActionResult.fail(MsgCode.SYS187.get());
        }
    }
}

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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.DefaultModelEntity;
import com.kingcmaioa.model.defaultmodel.DefaultModelForm;
import com.kingcmaioa.model.defaultmodel.DefaultModelInfo;
import com.kingcmaioa.model.defaultmodel.DefaultModelListVO;
import com.kingcmaioa.service.DefaultModelService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 默认模型
 *
 */
@Tag(name = "默认模型", description = "Model")
@RestController
@RequestMapping("/api/ai/Model")
@RequiredArgsConstructor
public class DefaultModelController extends SuperController<DefaultModelService, DefaultModelEntity> {
    
    private final DefaultModelService defaultModelService;
    
    /**
     * 列表
     *
     * @param page 模型
     */
    @GetMapping
    @Operation(summary = "列表")
    public ActionResult<ListVO<DefaultModelListVO>> list(Page page) {
        List<DefaultModelEntity> list = defaultModelService.getList(page);
        Map<String, List<DefaultModelEntity>> map = list.stream()
                .collect(Collectors.groupingBy(DefaultModelEntity::getType, LinkedHashMap::new, Collectors.toList()));
        List<DefaultModelListVO> listVO = new ArrayList<>();
        for (Map.Entry<String, List<DefaultModelEntity>> object : map.entrySet()) {
            List<DefaultModelListVO> childList = JsonUtil.getJsonToList(object.getValue(), DefaultModelListVO.class);
            String key = object.getKey();
            DefaultModelListVO model = new DefaultModelListVO();
            model.setId(RandomUtil.uuId());
            model.setFullName(key);
            model.setChildren(childList);
            if (childList.isEmpty()) {
                continue;
            }
            model.setHasChildren(true);
            listVO.add(model);
        }
        ListVO<DefaultModelListVO> vo = new ListVO<>();
        vo.setList(listVO);
        return ActionResult.success(vo);
    }
    
    /**
     * 更新
     *
     * @param form 模型
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> update(@RequestBody DefaultModelForm form, @PathVariable("id") String id) {
        DefaultModelEntity entity = JsonUtil.getJsonToBean(form, DefaultModelEntity.class);
        defaultModelService.update(id, entity);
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
    public ActionResult<DefaultModelInfo> info(@PathVariable("id") String id) {
        DefaultModelEntity entity = defaultModelService.getInfo(id);
        DefaultModelInfo info = JsonUtil.getJsonToBean(entity, DefaultModelInfo.class);
        return ActionResult.success(info);
    }
    
}

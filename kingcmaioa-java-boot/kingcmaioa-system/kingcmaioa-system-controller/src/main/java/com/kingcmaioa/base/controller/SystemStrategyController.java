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
import com.kingcmaioa.base.entity.SysConfigEntity;
import com.kingcmaioa.base.model.systemconfig.SystemStrategyModel;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Tag(name = "系统策略", description = "strategy")
@RestController
@RequestMapping("/api/system/strategy")
@RequiredArgsConstructor
public class SystemStrategyController {
    
    private final SysconfigService sysconfigService;
    
    @Operation(summary = "更新系统策略")
    @PostMapping
    public ActionResult<Object> saveSystemStrategy(@RequestBody SystemStrategyModel model) {
        if (Objects.nonNull(model.getVerificationCodeNumber())) {
            if (model.getVerificationCodeNumber() > 6) {
                return ActionResult.fail(MsgCode.SYS029.get());
            }
            if (model.getVerificationCodeNumber() < 3) {
                return ActionResult.fail(MsgCode.SYS030.get());
            }
        }
        
        List<SysConfigEntity> entitys = new ArrayList<>();
        Map<String, Object> map = JsonUtil.entityToMap(model);
        map.put("isLog", "1");
        map.put("sysTheme", "1");
        map.put("pageSize", "30");
        map.put("lastLoginTime", 1);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            SysConfigEntity entity = new SysConfigEntity();
            entity.setId(RandomUtil.uuId());
            entity.setFkey(entry.getKey());
            entity.setValue(String.valueOf(entry.getValue()));
            entitys.add(entity);
        }
        
        sysconfigService.save(entitys);
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    /**
     * 系统策略列表
     *
     * @return ignore
     */
    @Operation(summary = "系统策略")
    @GetMapping
    public ActionResult<SystemStrategyModel> list() {
        List<SysConfigEntity> list = sysconfigService.getList("SysConfig");
        Map<String, String> collect = list.stream()
                .collect(Collectors.toMap(SysConfigEntity::getFkey, SysConfigEntity::getValue));
        SystemStrategyModel systemStrategyModel = JsonUtil.getJsonToBean(collect, SystemStrategyModel.class);
        return ActionResult.success(systemStrategyModel);
    }
    
}

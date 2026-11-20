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
package com.kingcmaioa.message.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.IntgSupplierEntity;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.entity.PaginationSupplier;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.model.message.SyncTemplateResult;
import com.kingcmaioa.message.model.supplier.IntgSupplierCrModel;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.model.supplier.IntgSupplierListVo;
import com.kingcmaioa.message.model.supplier.IntgSupplierSelectorVo;
import com.kingcmaioa.message.model.supplier.IntgSupplierUrModel;
import com.kingcmaioa.message.model.supplier.SyncModel;
import com.kingcmaioa.message.model.tpl.PaginationTpl;
import com.kingcmaioa.message.service.AccountService;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.IntgSupplierTplService;
import com.kingcmaioa.message.util.QyWebChatUtil;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.third.DingTalkUtil;
import com.kingcmaioa.util.wxutil.HttpUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author YinMai
 */
@Tag(name = "供应商服务", description = "intgSupplier")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/message/Supplier")
public class IntgSupplierController {
    
    private final IntgSupplierService intgSupplierService;
    
    private final AccountService accountService;
    
    private final IntgSupplierTplService intgSupplierTplService;
    
    private final SysconfigService sysconfigService;
    
    public static boolean larkTokenCheck(String appId, String appSecret) {
        String tokenUrl = "https://open.feishu.cn/open-apis/auth/v3/tenant_access_token/internal";
        
        cn.hutool.json.JSONObject requestBody = new cn.hutool.json.JSONObject();
        requestBody.set("app_id", appId);
        requestBody.set("app_secret", appSecret);
        
        String responseBody = cn.hutool.http.HttpUtil.post(tokenUrl, requestBody.toString());
        cn.hutool.json.JSONObject responseJson = JSONUtil.parseObj(responseBody);
        
        return StringUtils.isNotEmpty(responseJson.getStr("tenant_access_token"));
    }
    
    @Operation(summary = "供应商列表")
    @GetMapping
    public ActionResult<ListVO<IntgSupplierListVo>> list(PaginationSupplier page) {
        List<IntgSupplierEntity> list = intgSupplierService.getList(page);
        List<IntgSupplierListVo> jsonToList = JsonUtil.getJsonToList(list, IntgSupplierListVo.class);
        return ActionResult.success(new ListVO<>(jsonToList));
    }
    
    @Operation(summary = "新增供应商")
    @PostMapping
    public ActionResult<Object> add(@RequestBody IntgSupplierCrModel model) {
        ActionResult<Object> fullNameResult = intgSupplierService.checkFullName(null, model.getFullName());
        if (fullNameResult.getCode().equals(400)) {
            return fullNameResult;
        }
        ActionResult<Object> enCodeResult = intgSupplierService.checkEnCode(null, model.getEnCode());
        if (enCodeResult.getCode().equals(400)) {
            return enCodeResult;
        }
        if (intgSupplierService.checkSecret(null, model.getSecretId(), model.getSecretKey())) {
            return ActionResult.fail(MsgCode.FA079.get());
        }
        
        testConnection(model);
        
        intgSupplierService.create(model);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    private void testConnection(IntgSupplierCrModel model) {
        String category = model.getCategory();
        String secretId = model.getSecretId();
        String secretKey = model.getSecretKey();
        JSONObject retMsg;
        MessageEnum byCode = MessageEnum.getByCode(category);
        switch (Objects.requireNonNull(byCode)) {
            case QY:
                
                retMsg = QyWebChatUtil.getAccessToken(secretId, secretKey);
                if (HttpUtil.isWxError(retMsg)) {
                    throw new DataException("测试连接失败");
                }
                break;
            case DING:
                
                // 测试钉钉的连接
                retMsg = DingTalkUtil.getAccessToken(secretId, secretKey);
                if (Boolean.FALSE.equals(retMsg.getBoolean("code"))) {
                    throw new DataException("测试连接失败");
                }
                break;
            case LARK:
                boolean b = larkTokenCheck(secretId, secretKey);
                if (!b) {
                    throw new DataException("测试连接失败");
                }
                break;
            case TENCENT:
                boolean tecentTokenCheck = intgSupplierService.tecentTokenCheck(secretId, secretKey);
                if (!tecentTokenCheck) {
                    throw new DataException("测试连接失败");
                }
                break;
            case ALI_YUN:
                boolean aLiTokenCheck = intgSupplierService.aLiTokenCheck(secretId, secretKey);
                if (!aLiTokenCheck) {
                    throw new DataException("测试连接失败");
                }
                break;
            default:
                break;
        }
    }
    
    @Operation(summary = "更新供应商")
    @PutMapping("{id}")
    public ActionResult<Object> put(@PathVariable("id") String id, @RequestBody IntgSupplierUrModel model) {
        ActionResult<Object> fullNameResult = intgSupplierService.checkFullName(model.getId(), model.getFullName());
        if (fullNameResult.getCode().equals(400)) {
            return fullNameResult;
        }
        ActionResult<Object> enCodeResult = intgSupplierService.checkEnCode(model.getId(), model.getEnCode());
        if (enCodeResult.getCode().equals(400)) {
            return enCodeResult;
        }
        
        if (model.getEnabledMark() == 1 && intgSupplierService.isActivated(id, model.getSecretId(),
                model.getSecretKey())) {
            return ActionResult.fail(MsgCode.FA080.get());
        }
        
        if (intgSupplierService.checkSecret(model.getId(), model.getSecretId(), model.getSecretKey())) {
            return ActionResult.fail(MsgCode.FA079.get());
        }
        
        testConnection(model);
        
        intgSupplierService.update(model);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "下拉框")
    @GetMapping("/Selector")
    public ActionResult<ListVO<IntgSupplierSelectorVo>> selector(@RequestParam("messageType") String messageType) {
        List<IntgSupplierSelectorVo> list = intgSupplierService.getSelectorList(messageType);
        
        return ActionResult.success(new ListVO<>(list));
    }
    
    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<IntgSupplierInfoVo> info(@PathVariable("id") String id) {
        IntgSupplierInfoVo info = intgSupplierService.getInfo(id);
        
        return ActionResult.success(info);
    }
    
    @Operation(summary = "复制")
    @PostMapping("/{id}/Actions/Copy")
    public ActionResult<IntgSupplierInfoVo> copy(@PathVariable("id") String id) {
        boolean b = intgSupplierService.copy(id);
        if (b) {
            return ActionResult.success(MsgCode.SU007.get());
        } else {
            return ActionResult.fail(MsgCode.FA059.get());
        }
        
    }
    
    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        IntgSupplierEntity byId = intgSupplierService.getById(id);
        //判断能不能删
        ActionResult<Object> actionResult = getIsRelated(id, byId, MsgCode.FA061.get());
        if (null != actionResult) {
            return actionResult;
        }
        boolean b = intgSupplierService.delete(id);
        if (b) {
            return ActionResult.success(MsgCode.SU003.get());
        } else {
            return ActionResult.fail(MsgCode.FA003.get());
        }
    }
    
    @Operation(summary = "配置列表")
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    @GetMapping("/TemplateList")
    public ActionResult<PageListVO<IntgSupplierListVo>> configurationList(PaginationTpl paginationTpl) {
        
        List<IntgSupplierListVo> list = intgSupplierTplService.getList(paginationTpl);
        if (paginationTpl.getType() != null && paginationTpl.getType() == 1) {
            List<AccountEntity> listByMessageType = accountService.getListByMessageType(paginationTpl.getMessageType());
            List<String> collect = listByMessageType.stream()
                    .filter(t -> t.getEnabledMark() == 0)
                    .map(AccountEntity::getSupplierId)
                    .collect(Collectors.toList());
            list = list.stream().filter(t -> !collect.contains(t.getSupplierId())).collect(Collectors.toList());
        }
        PageListVO<IntgSupplierListVo> vo = new PageListVO<>();
        vo.setList(list);
        PaginationVO page = JsonUtil.getJsonToBean(paginationTpl, PaginationVO.class);
        vo.setPagination(page);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "同步配置")
    @PostMapping("/SyncTemplate")
    public ActionResult<Object> synctemplate(@RequestBody SyncModel model) throws Exception {
        List<SyncTemplateResult> results = accountService.synThird(String.valueOf(model.getMessageType()));
        return ActionResult.success("同步成功", results);
    }
    
    @GetMapping("/{id}/VariableList")
    public ActionResult<Object> parse(@PathVariable String id) {
        List<String> list = intgSupplierTplService.parseVariable(id);
        ListVO<String> stringListVO = new ListVO<>();
        stringListVO.setList(list);
        return ActionResult.success(stringListVO);
    }
    
    @Operation(summary = "更改状态")
    @PutMapping("/{id}/Actions/State")
    public ActionResult<Object> state(@RequestBody IntgSupplierUrModel model, @PathVariable String id) {
        IntgSupplierEntity byId = intgSupplierService.getById(model.getId());
        if (model.getEnabledMark() == 1) {
            ActionResult<Object> actionResult = getIsRelated(id, byId, MsgCode.FA060.get());
            if (actionResult != null) {
                return actionResult;
            }
        }
        
        if (model.getEnabledMark() == 0 && intgSupplierService.isActivated(id, byId.getSecretId(),
                byId.getSecretKey())) {
            return ActionResult.fail(MsgCode.FA080.get());
        }
        
        byId.setEnabledMark(model.getEnabledMark() == 1 ? 0 : 1);
        intgSupplierService.updateById(byId);
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    @Nullable
    private ActionResult<Object> getIsRelated(String id, IntgSupplierEntity byId, String returnString) {
        String category = byId.getCategory();
        SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
        MessageEnum byCode = MessageEnum.getByCode(category);
        switch (Objects.requireNonNull(byCode)) {
            case DING:
                String dingSupplierId = socialsConfig.getDingSupplierId();
                if (StringUtils.isNotEmpty(dingSupplierId) && dingSupplierId.equals(byId.getId())) {
                    return ActionResult.fail(returnString);
                }
                break;
            case QY:
                String qyhSupplierId = socialsConfig.getQyhSupplierId();
                if (StringUtils.isNotEmpty(qyhSupplierId) && qyhSupplierId.equals(byId.getId())) {
                    return ActionResult.fail(returnString);
                }
                break;
            case LARK:
                String fsSupplierId = socialsConfig.getFsSupplierId();
                if (StringUtils.isNotEmpty(fsSupplierId) && fsSupplierId.equals(byId.getId())) {
                    return ActionResult.fail(returnString);
                }
                break;
            default:
                List<AccountEntity> accountEntities = accountService.getListBySupplierId(byId.getId());
                List<IntgSupplierTplEntity> tplEntities = intgSupplierTplService.getListBySupplierId(id, null);
                if (CollUtil.isNotEmpty(tplEntities) || CollUtil.isNotEmpty(accountEntities)) {
                    return ActionResult.fail(returnString);
                }
            
        }
        return null;
    }
}
